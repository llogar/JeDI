#!/usr/bin/env bash
#
# Run JeDI in a JCardEngine virtual smart card (vsmartcard / vpcd).
#
#   JeDI-jcardengine.sh start [T=1|T=CL]    start the simulator and install all three applet instances
#   JeDI-jcardengine.sh stop                stop the simulator
#   JeDI-jcardengine.sh restart [T=1|T=CL]  stop, then start
#   JeDI-jcardengine.sh connect-secondary   connect the secondary reader (start does it too)
#   JeDI-jcardengine.sh reset               warm-reset the card (the default applet AID30 is selected again)
#   JeDI-jcardengine.sh edit                edit the contact/contactless settings in this script
#   JeDI-jcardengine.sh                     show whether the simulator is running, and its PID
#
# T=1 runs the card on the contact interface, T=CL on the contactless one;
# each uses its own ATR below. Without it, the default protocol below is used.
#
# Unlike JeDI-vsmartcard.sh (jCardSim) there is no insert/remove: JCardEngine
# only offers that in its interactive console, and toggling the card there
# currently hangs the vpcd connection.
#
# How the instances are installed:
#   1. jcard.jar loads the compiled classes (build/classes) and installs
#      instance A0000002471001.
#   2. GlobalPlatformPro (gp.jar) creates AID30 with the CardReset (Default
#      Selected) privilege, and AID31, through the built-in security domain
#      with the default 404142...4F keys.
#   3. A warm reset selects AID30 again, as OpenSC's eoi driver expects.
#   4. Only then is the secondary reader (if any) connected, with
#      "jcard.jar --connect-secondary", so it never sees the card mid-setup.
#
# CAN, PIN and PUK default to the values in README.md; override them with
# EOI_CAN, EOI_PIN and EOI_PUK. Build the applet first with "ant cap".
#
# The applet runs from .class files, not from the CAP, so debug output works:
# with DEBUG = true in JeDIApplet.java, its System.out lines go to the log.
# Set JEDI_CLASSES to use another classes directory (or a .jar).
# JeDI is expected in $HOME/JeDI (JEDI_DIR), JCardEngine in $HOME/jcardengine
# (JCARDENGINE_DIR, built with "mvn install"). start downloads gp.jar
# (GP_URL) to build/jcardengine if it is missing; GP_JAR uses another one.
set -euo pipefail

JeDI_dir="${JEDI_DIR:-$HOME/JeDI}"
jcardengine_dir="${JCARDENGINE_DIR:-$HOME/jcardengine}"
jcard_jar="${JCARD_JAR:-$jcardengine_dir/tool/target/jcard.jar}"
gp_jar="${GP_JAR:-$JeDI_dir/build/jcardengine/gp.jar}"
gp_url="${GP_URL:-https://github.com/martinpaljak/GlobalPlatformPro/releases/download/v25.10.20/gp.jar}"
classes_dir="${JEDI_CLASSES:-$JeDI_dir/build/classes}"
params_script="${JEDI_INSTALL_PARAMS:-$JeDI_dir/tools/install-params.sh}"
state_dir="$JeDI_dir/build/jcardengine"
log_file="${JCARDENGINE_LOG:-$state_dir/jcardengine.log}"
pid_file="${JCARDENGINE_PID_FILE:-$state_dir/jcardengine.pid}"
reader="${JEDI_READER:-Virtual PCD 00 00}"
vpcd_host="${JEDI_VSMARTCARD_HOST:-127.0.0.1}"
vpcd_port="${JEDI_VSMARTCARD_PORT:-35963}"
# Optional second VPCD connection to the same card (for example the Windows
# VPCD reader). Set either to enable it; the host defaults to 127.0.0.1 and
# the port to 35963.
secondary_host="${JEDI_SECONDARY_VPCD_HOST:-}"
secondary_port="${JEDI_SECONDARY_VPCD_PORT:-}"
# Memory size in bytes reported to the applet (JCSystem.getAvailableMemory),
# for each of transient reset, transient deselect and persistent memory
memory_size="${JEDI_MEMORY_SIZE:-131072}"
# Local port on which JCardEngine takes the command to connect the secondary reader
control_port="${JEDI_CONTROL_PORT:-35990}"
aid30="E828BD080F014E585030"
aid31="E828BD080F014E585031"
aid_mrtd="A0000002471001"

# Contact
atr_contact="3BD518FF8191FE1FC38073C821100A"
# Contactless
atr_contactless="3B8580018073C821100E"
# Default protocol when start/restart is given none: T=1 or T=CL
protocol="${JEDI_PROTOCOL:-T=CL}"

usage() {
    echo "Usage: $0 [start [T=1|T=CL]|stop|restart [T=1|T=CL]|connect-secondary|reset|edit]" >&2
    echo "Without an argument, shows whether the simulator is running." >&2
    exit 2
}

# Print the PIDs of all running simulators (space-separated) and return 0 if
# there is any; return 1 otherwise. Besides the one in the PID file, this finds
# instances whose PID file is gone (for example after "ant clean" removed
# build/): every process of this user running "java -jar <jcard.jar> --vsmartcard".
# A PID file that no longer points to a running simulator is removed.
running_pid() {
    local pid args
    local -a pids=()
    if [[ -f "$pid_file" ]]; then
        pid="$(cat "$pid_file")"
        args=""
        [[ "$pid" =~ ^[0-9]+$ ]] && args="$(ps -p "$pid" -o args= 2>/dev/null || true)"
        [[ "$args" == *"$jcard_jar"* ]] || rm -f "$pid_file"
    fi
    while read -r pid args; do
        [[ "$args" == *"-jar $jcard_jar --vsmartcard"* ]] && pids+=("$pid")
    done < <(ps -u "$(id -u)" -o pid=,args=)
    [[ "${#pids[@]}" -gt 0 ]] || return 1
    printf '%s\n' "${pids[*]}"
}

# Return 0 if the reader reports a card.
card_present() {
    timeout 10 opensc-tool --list-readers 2>/dev/null | grep -qE "Yes +${reader}"
}

cmd_status() {
    local pid
    if pid="$(running_pid)"; then
        echo "JeDI virtual smart card (JCardEngine) is running, PID $pid (log: $log_file)."
        return 0
    fi
    echo "JeDI virtual smart card (JCardEngine) is not running."
    return 3
}

cmd_stop() {
    local pids pid alive
    if ! pids="$(running_pid)"; then
        echo "JeDI virtual smart card (JCardEngine) is not running."
        return 0
    fi
    # shellcheck disable=SC2086 # pids is a space-separated list
    kill -TERM $pids 2>/dev/null || true
    for _ in $(seq 1 50); do
        alive=""
        for pid in $pids; do
            kill -0 "$pid" 2>/dev/null && alive+=" $pid"
        done
        [[ -n "$alive" ]] || break
        sleep 0.1
    done
    if [[ -n "$alive" ]]; then
        echo "JCardEngine PID${alive} did not stop after SIGTERM; sending SIGKILL." >&2
        # shellcheck disable=SC2086
        kill -KILL $alive 2>/dev/null || true
    fi
    rm -f "$pid_file"
    # pcscd notices the card is gone only after a few seconds; wait for it,
    # or an immediate start would take the old card for the new one.
    for _ in $(seq 1 15); do
        card_present || break
        sleep 1
    done
    echo "Stopped the JeDI virtual smart card (JCardEngine)."
}

# Install data for one instance, without the outer C9 header: gp adds its own.
instance_params() {
    local params
    params="$(JEDI_INSTANCE_AID="$1" "$params_script")"
    printf '%s' "${params:4}"
}

# Create an applet instance through the security domain with gp, from the
# package of A0000002471001 (its AID without the last byte).
gp_create() {
    local instance_aid="$1"; shift
    local package_aid="${aid_mrtd:0:${#aid_mrtd}-2}"
    local out
    echo "Creating applet instance $instance_aid"
    if ! out="$(timeout 60 java -jar "$gp_jar" -r "$reader" \
            --package "$package_aid" --applet "$aid_mrtd" \
            --create "$instance_aid" --params "$(instance_params "$instance_aid")" "$@" 2>&1)" \
            || grep -q '^Error' <<< "$out"; then
        printf '%s\n' "$out" >&2
        echo "Creating $instance_aid failed; the simulator remains running for inspection." >&2
        return 1
    fi
}

secondary_configured() {
    [[ -n "$secondary_host" || -n "$secondary_port" ]]
}

cmd_connect_secondary() {
    if ! running_pid >/dev/null; then
        echo "JeDI virtual smart card (JCardEngine) is not running." >&2
        return 1
    fi
    "${JAVA:-java}" -jar "$jcard_jar" --connect-secondary --control-port "$control_port"
}

cmd_reset() {
    if ! running_pid >/dev/null; then
        echo "JeDI virtual smart card (JCardEngine) is not running." >&2
        return 1
    fi
    timeout 15 opensc-tool -r "$reader" -c default --reset warm >/dev/null
    echo "Card reset; default applet $aid30 selected."
}

# Choose the protocol (T=1 or T=CL, any case) and the ATR that goes with it.
# JEDI_ATR still overrides the ATR.
set_protocol() {
    case "${1^^}" in
        T=1) protocol="T=1"; atr="$atr_contact" ;;
        T=CL) protocol="T=CL"; atr="$atr_contactless" ;;
        *) echo "Unknown protocol \"$1\"; use T=1 (contact) or T=CL (contactless)." >&2; exit 2 ;;
    esac
    atr="${JEDI_ATR:-$atr}"
}

# Download gp.jar if it is missing. The download goes to a temporary file
# first, so a failed one leaves no broken gp.jar behind.
get_gp_jar() {
    local tmp
    [[ -f "$gp_jar" ]] && return 0
    echo "Downloading $gp_url to $gp_jar"
    mkdir -p "$(dirname "$gp_jar")"
    tmp="$(mktemp "$gp_jar.XXXXXX")"
    if ! curl -fsSL --retry 2 -o "$tmp" "$gp_url"; then
        rm -f "$tmp"
        echo "Downloading gp.jar failed; set GP_JAR to GlobalPlatformPro's gp.jar." >&2
        return 1
    fi
    chmod 644 "$tmp"   # mktemp creates it 0600
    mv "$tmp" "$gp_jar"
}

cmd_start() {
    local pid file ready

    if pid="$(running_pid)"; then
        echo "JeDI virtual smart card (JCardEngine) is already running, PID $pid."
        return 0
    fi
    get_gp_jar || return 1
    for file in "$jcard_jar" "$gp_jar" "$classes_dir" "$params_script"; do
        if [[ ! -e "$file" ]]; then
            echo "Required file not found: $file" >&2
            [[ "$file" == "$classes_dir" ]] && echo "Build the applet first with: ant cap" >&2
            [[ "$file" == "$gp_jar" ]] && echo "Set GP_JAR to GlobalPlatformPro's gp.jar." >&2
            [[ "$file" == "$jcard_jar" ]] && echo "Build JCardEngine with \"mvn install\", or set JCARDENGINE_DIR or JCARD_JAR." >&2
            return 1
        fi
    done
    if ! command -v opensc-tool >/dev/null 2>&1; then
        echo "opensc-tool is required." >&2
        return 1
    fi

    local -a secondary=()
    [[ -n "$secondary_host" ]] && secondary+=(--vsmartcard-secondary-host "$secondary_host")
    [[ -n "$secondary_port" ]] && secondary+=(--vsmartcard-secondary-port "$secondary_port")
    secondary_configured && secondary+=(--control-port "$control_port")

    mkdir -p "$(dirname "$log_file")" "$(dirname "$pid_file")"
    nohup "${JAVA:-java}" -jar "$jcard_jar" --vsmartcard \
        --vsmartcard-host "$vpcd_host" --vsmartcard-port "$vpcd_port" \
        --vsmartcard-atr "$atr" --vsmartcard-protocol "$protocol" "${secondary[@]}" \
        --memory-size "$memory_size" \
        --aid "$aid_mrtd" --params "$(JEDI_INSTANCE_AID="$aid_mrtd" "$params_script")" \
        "$classes_dir" > "$log_file" 2>&1 < /dev/null &
    pid=$!
    printf '%s\n' "$pid" > "$pid_file"

    # Ready when the reader reports a card.
    ready=0
    for _ in $(seq 1 30); do
        if ! kill -0 "$pid" 2>/dev/null; then
            rm -f "$pid_file"
            echo "JCardEngine exited during startup; see $log_file." >&2
            tail -40 "$log_file" >&2 || true
            return 1
        fi
        if card_present; then
            ready=1
            break
        fi
        sleep 1
    done
    if [[ "$ready" != 1 ]]; then
        echo "No card in reader \"$reader\" within 30 seconds; is pcscd running with vpcd? See $log_file." >&2
        tail -40 "$log_file" >&2 || true
        return 1
    fi

    echo "JCardEngine running as PID $pid; log: $log_file"
    echo "Installed applet instance $aid_mrtd"
    gp_create "$aid30" --privs CardReset
    gp_create "$aid31"
    # gp leaves the security domain selected; a reset selects AID30 (CardReset).
    timeout 15 opensc-tool -r "$reader" -c default --reset warm >/dev/null
    if secondary_configured; then
        cmd_connect_secondary
    fi
    echo "JeDI applet instances are installed. Stop the simulator with: $0 stop"
    print_card_profile
    print_motto
}

print_card_profile() {
    local interface
    if [[ "${protocol^^}" == T=CL* ]]; then
        interface="contactless"
    else
        interface="contact"
    fi
    echo "ATR: $atr ($interface)"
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

[[ "$#" -le 2 ]] || usage
if [[ "$#" == 2 ]]; then
    [[ "$1" == start || "$1" == restart ]] || usage
    set_protocol "$2"
else
    set_protocol "$protocol"
fi
case "${1:-}" in
    start) cmd_start ;;
    stop) cmd_stop ;;
    restart) cmd_stop && cmd_start ;;
    reset) cmd_reset ;;
    connect-secondary) cmd_connect_secondary ;;
    edit) nano +"$(grep -nxFm1 "# Contact" "${BASH_SOURCE[0]}" | cut -d: -f1)" "${BASH_SOURCE[0]}" ;;
    "") cmd_status ;;
    *) usage ;;
esac
