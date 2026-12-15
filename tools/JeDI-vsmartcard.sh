#!/usr/bin/env bash
#
# Run JeDI in a jCardSim virtual smart card (vsmartcard / vpcd).
#
#   JeDI-vsmartcard.sh start   start the simulator and install both applet instances
#   JeDI-vsmartcard.sh stop    stop the simulator
#   JeDI-vsmartcard.sh insert  insert the simulated smart card
#   JeDI-vsmartcard.sh remove  remove the simulated smart card
#   JeDI-vsmartcard.sh         show whether the simulator is running, and its PID
#
# CAN, PIN and PUK default to the values in README.md; override them with
# EOI_CAN, EOI_PIN and EOI_PUK. Build the applet first with "ant cap".
# JeDI is expected in $HOME/JeDI (JEDI_DIR) and jCardSim in
# $HOME/jcardsim (JCARDSIM_DIR).
set -euo pipefail

JeDI_dir="${JEDI_DIR:-$HOME/JeDI}"
jcardsim_dir="${JCARDSIM_DIR:-$HOME/jcardsim}"
simulator_jar="${JCARDSIM_JAR:-$jcardsim_dir/target/jcardsim-3.0.5-SNAPSHOT.jar}"
applet_jar="${JEDI_APPLET_JAR:-$JeDI_dir/build/export/jedi.jar}"
params_script="${JEDI_INSTALL_PARAMS:-$JeDI_dir/tools/install-params.sh}"
state_dir="$JeDI_dir/build/jcardsim"
config_file="${JCARDSIM_CONFIG:-$state_dir/jcardsim_JeDI.cfg}"
log_file="${JCARDSIM_LOG:-$state_dir/jcardsim.log}"
pid_file="${JCARDSIM_PID_FILE:-$state_dir/jcardsim.pid}"
simulator_class="com.licel.jcardsim.remote.VSmartCard"
applet_class="si.llogar.jedi.JeDIApplet"
card_driver="${JEDI_CARD_DRIVER:-default}"
dump_level="${JCARDSIM_DUMP:-1}"
aid30="E828BD080F014E585030"
aid31="E828BD080F014E585031"

usage() {
    echo "Usage: $0 [start|stop|insert|remove]" >&2
    echo "Without an argument, shows whether the simulator is running." >&2
    exit 2
}

# Print the simulator PID and return 0 if it is running; return 1 otherwise.
# A PID file that no longer points to a running simulator is removed.
running_pid() {
    local pid args
    [[ -f "$pid_file" ]] || return 1
    pid="$(cat "$pid_file")"
    if [[ ! "$pid" =~ ^[0-9]+$ ]] || ! kill -0 "$pid" 2>/dev/null; then
        rm -f "$pid_file"
        return 1
    fi
    args="$(ps -p "$pid" -o args= 2>/dev/null || true)"
    if [[ "$args" != *"$simulator_class"* ]]; then
        rm -f "$pid_file"
        return 1
    fi
    printf '%s\n' "$pid"
}

# Find every VSmartCard process launched with this simulator config. The
# config path scopes the search so stopping JeDI doesn't affect other cards.
simulator_pids() {
    local pid args
    while read -r pid args; do
        [[ "$pid" =~ ^[0-9]+$ ]] || continue
        if [[ "$args" == *"$simulator_class"* && "$args" == *"$config_file"* ]]; then
            printf '%s\n' "$pid"
        fi
    done < <(ps -ww -eo pid=,args=)
}

cmd_status() {
    local pid
    if pid="$(running_pid)"; then
        echo "JeDI virtual smart card is running, PID $pid (log: $log_file)."
        return 0
    fi
    echo "JeDI virtual smart card is not running."
    return 3
}

cmd_stop() {
    local pid
    local -a pids=()
    mapfile -t pids < <(simulator_pids)
    if ((${#pids[@]} == 0)); then
        rm -f "$pid_file"
        echo "JeDI virtual smart card is not running."
        return 0
    fi

    for pid in "${pids[@]}"; do
        kill -TERM "$pid" 2>/dev/null || true
    done
    for _ in $(seq 1 50); do
        mapfile -t pids < <(simulator_pids)
        if ((${#pids[@]} == 0)); then
            rm -f "$pid_file"
            echo "Stopped all JeDI virtual smart card instances."
            return 0
        fi
        sleep 0.1
    done

    mapfile -t pids < <(simulator_pids)
    if ((${#pids[@]} > 0)); then
        echo "Some JeDI virtual smart card instances did not stop after SIGTERM; sending SIGKILL." >&2
        for pid in "${pids[@]}"; do
            kill -KILL "$pid" 2>/dev/null || true
        done
    fi
    rm -f "$pid_file"
    echo "Stopped all JeDI virtual smart card instances."
}

cmd_card_presence() {
    local desired="$1" current count observed pid
    if ! pid="$(running_pid)"; then
        echo "JeDI virtual smart card is not running." >&2
        return 1
    fi

    current="$(grep -oE 'Smartcard (removed|inserted)' "$log_file" 2>/dev/null | tail -n 1 | awk '{print $2}' || true)"
    # VSmartCard starts with the card present; SIGUSR2 toggles its presence.
    [[ -n "$current" ]] || current="inserted"
    if [[ "$current" == "$desired" ]]; then
        echo "JeDI virtual smart card is already $desired."
        return 0
    fi

    count="$(grep -cF "Smartcard $desired" "$log_file" 2>/dev/null || true)"
    count="${count:-0}"
    kill -USR2 "$pid"
    for _ in $(seq 1 50); do
        observed="$(grep -cF "Smartcard $desired" "$log_file" 2>/dev/null || true)"
        if (( ${observed:-0} > count )); then
            echo "JeDI virtual smart card $desired."
            return 0
        fi
        sleep 0.1
    done
    echo "Simulator did not report the card as $desired; see $log_file." >&2
    return 1
}

send_create_apdu() {
    local aid="$1" instance_aid="$2"
    local params app_data_length body lc hex apdu response

    params="$(JEDI_INSTANCE_AID="$instance_aid" "$params_script")"
    app_data_length=$(printf '%02X' "$(( ${#params} / 2 ))")
    # CREATE APPLET data: AID length + class AID + zero-length control data
    # + app-data length + the C9-wrapped parameters from install-params.sh.
    body="0A${aid}00${app_data_length}${params}"
    lc=$(printf '%02X' "$(( ${#body} / 2 ))")
    hex=$(printf '%s' "$body" | sed 's/../&:/g; s/:$//')
    apdu="80:B8:00:00:${lc}:${hex}:00"

    echo "Creating applet instance $instance_aid"
    if [[ -n "${JEDI_READER:-}" ]]; then
        response="$(opensc-tool -c "$card_driver" -r "$JEDI_READER" --send-apdu "$apdu" 2>&1)" || {
            printf '%s\n' "$response" >&2
            return 1
        }
    else
        response="$(opensc-tool -c "$card_driver" --send-apdu "$apdu" 2>&1)" || {
            printf '%s\n' "$response" >&2
            return 1
        }
    fi
    printf '%s\n' "$response"
    if ! grep -qi 'SW1=0x90, SW2=0x00' <<< "$response"; then
        echo "CREATE APPLET failed for $instance_aid; the simulator remains running for inspection." >&2
        return 1
    fi
}

cmd_start() {
    local pid file ready

    if pid="$(running_pid)"; then
        echo "JeDI virtual smart card is already running, PID $pid."
        return 0
    fi
    for file in "$simulator_jar" "$applet_jar" "$params_script"; do
        if [[ ! -f "$file" ]]; then
            echo "Required file not found: $file" >&2
            [[ "$file" == "$applet_jar" ]] && echo "Build the applet first with: ant cap" >&2
            [[ "$file" == "$simulator_jar" ]] && echo "Set JCARDSIM_DIR to the jCardSim folder, or JCARDSIM_JAR to the jar." >&2
            return 1
        fi
    done
    if ! command -v opensc-tool >/dev/null 2>&1; then
        echo "opensc-tool is required to install the applet instances." >&2
        return 1
    fi

    mkdir -p "$(dirname "$config_file")" "$(dirname "$log_file")" "$(dirname "$pid_file")"
    cat > "$config_file" <<EOF
com.licel.jcardsim.card.applet.0.AID=$aid30
com.licel.jcardsim.card.applet.0.Class=$applet_class
com.licel.jcardsim.card.applet.1.AID=$aid31
com.licel.jcardsim.card.applet.1.Class=$applet_class
# Contact
#com.licel.jcardsim.card.ATR=3BD518FF8191FE1FC38073C821100A
#com.licel.jcardsim.vsmartcard.protocol=T=1
# Contactless
com.licel.jcardsim.card.ATR=3B8580018073C821100E
com.licel.jcardsim.vsmartcard.protocol=T=CL
#
# Bit 1 logs APDUs; bit 2 logs applet exceptions and their stack traces.
com.licel.jcardsim.vsmartcard.dump=$dump_level
com.licel.jcardsim.vsmartcard.contactless.media.default=false
com.licel.jcardsim.debug.apdu.protocol=false
com.licel.jcardsim.vsmartcard.default.applet.aid=$aid30
com.licel.jcardsim.vsmartcard.host=${JEDI_VSMARTCARD_HOST:-localhost}
com.licel.jcardsim.vsmartcard.port=${JEDI_VSMARTCARD_PORT:-35963}
# Optional second VPCD connection (for example the Windows VPCD reader).
# Both VPCD transports share this process's Simulator.
com.licel.jcardsim.vsmartcard.secondary.host=${JEDI_SECONDARY_VPCD_HOST:-}
com.licel.jcardsim.vsmartcard.secondary.port=${JEDI_SECONDARY_VPCD_PORT:-}
EOF

    nohup "${JAVA:-java}" -cp "$simulator_jar:$applet_jar" "$simulator_class" "$config_file" \
        > "$log_file" 2>&1 < /dev/null &
    pid=$!
    printf '%s\n' "$pid" > "$pid_file"

    ready=0
    for _ in $(seq 1 30); do
        if grep -q 'Start reloader server on port' "$log_file"; then
            ready=1
            break
        fi
        if ! kill -0 "$pid" 2>/dev/null; then
            rm -f "$pid_file"
            echo "VSmartCard exited during startup; see $log_file." >&2
            tail -40 "$log_file" >&2 || true
            return 1
        fi
        sleep 1
    done
    if [[ "$ready" != 1 ]]; then
        echo "VSmartCard did not report startup within 30 seconds; see $log_file." >&2
        tail -40 "$log_file" >&2 || true
        return 1
    fi

    echo "VSmartCard running as PID $pid; config: $config_file; log: $log_file"
    opensc-tool --list-readers
    send_create_apdu "$aid30" "$aid30"
    send_create_apdu "$aid31" "$aid31"
    send_create_apdu "$aid30" "A0000002471001"
    # The card manager is still selected after the installation. OpenSC's
    # eoi driver sends GET DATA without SELECT, so power-cycle the card:
    # on insertion the simulator selects the default applet ($aid30).
    reinsert_card "$pid"
    echo "JeDI applet instances are installed. Stop the simulator with: $0 stop"
    print_card_profile
    print_motto
}

# Simulate card removal and insertion. VSmartCard toggles the card on
# every SIGUSR2 and logs "Smartcard removed" / "Smartcard inserted".
reinsert_card() {
    local pid="$1" msg count
    for msg in "Smartcard removed" "Smartcard inserted"; do
        count=$(grep -c "$msg" "$log_file" || true)
        kill -USR2 "$pid"
        for _ in $(seq 1 50); do
            (( $(grep -c "$msg" "$log_file" || true) > count )) && break
            sleep 0.1
        done
        (( $(grep -c "$msg" "$log_file" || true) > count )) || {
            echo "Simulator did not report \"$msg\"; see $log_file." >&2
            return 1
        }
        sleep 0.5   # let pcscd notice the change
    done
}

print_motto() {
    local mottos=(
        "May the card be with you."
        "The Force of Digital Identity."
        "One card. Two interfaces. One Force."
        "Trust the Force. Verify the Signature."
    )
    echo "${mottos[RANDOM % ${#mottos[@]}]}"
}

print_card_profile() {
    local atr protocol interface
    atr="$(sed -n 's/^com\.licel\.jcardsim\.card\.ATR=//p' "$config_file" | tail -n 1)"
    protocol="$(sed -n 's/^com\.licel\.jcardsim\.vsmartcard\.protocol=//p' "$config_file" | tail -n 1)"
    if [[ "${protocol^^}" == T=CL* ]]; then
        interface="contactless"
    else
        interface="contact"
    fi
    echo "ATR: ${atr:-unknown} ($interface)"
}

[[ "$#" -le 1 ]] || usage
case "${1:-}" in
    start) cmd_start ;;
    stop) cmd_stop ;;
    restart) cmd_stop && cmd_start ;;
    insert) cmd_card_presence inserted ;;
    remove|eject) cmd_card_presence removed ;;
    edit) nano +$(grep -nFm1 "# Contact" "${JeDI_dir}/tools/JeDI-vsmartcard.sh" | cut -d: -f1) "${JeDI_dir}/tools/JeDI-vsmartcard.sh" ;;
    "") cmd_status ;;
    *) usage ;;
esac
