#!/bin/bash
set -Eeuo pipefail

trap 'status=$?; printf "ERROR: command failed at line %s (exit %s): %s\n" "$LINENO" "$status" "$BASH_COMMAND" >&2; exit "$status"' ERR

install_packages()
{
  [ -f /usr/lib/$(uname -m)-linux-gnu/pkgconfig/libeac.pc ] && return 0
  sudo apt install -y git curl build-essential maven ant automake libtool-bin pkg-config \
     pcscd pcsc-tools help2man openjdk-17-jdk-headless opensc libengine-pkcs11-openssl \
     libpcsclite-dev libssl-dev libeac-dev
}

patch_system_configs()
{
  grep -q "\[engine_sect\]" /etc/ssl/openssl.cnf && return 0
  curl -fsSL https://raw.githubusercontent.com/llogar/JeDI/refs/heads/main/patches/ubuntu_sysconf.patch | sudo patch -d / -p 1
  system_configs_patched=1
}

make_vpcd()
{
  [ -f /etc/reader.conf.d/vpcd ] && return 0
  cd "$HOME"
  git clone -b JeDI https://github.com/llogar/vsmartcard.git
  cd vsmartcard/virtualsmartcard
  autoreconf -vis
  ./configure --prefix=/usr --enable-serialdropdir=/usr/lib/pcsc/drivers/vpcd --enable-serialconfdir=/etc/reader.conf.d
  make
  sudo make install
  vpcd_installed=1
}

make_JeDI()
{
  [ -f "$HOME/JeDI/build/jedi.cap" ] && return 0
  cd "$HOME"
  git clone https://github.com/llogar/JeDI.git
  cd JeDI
  ant -noinput < /dev/null
}

make_jcardsim()
{
  [ -d "$HOME/jcardsim" ] && [ ! -f "$HOME/jcardsim/target/jcardsim-3.0.5-SNAPSHOT.jar" ] && rm -rf "$HOME/jcardsim"
  [ -f "$HOME/jcardsim/target/jcardsim-3.0.5-SNAPSHOT.jar" ] && return 0
  cd "$HOME"
  git clone -b JeDI-jcardsim https://github.com/llogar/jcardsim.git
  cd jcardsim
  mvn initialize
  mvn install
}

echo "Installing packages"
install_packages

echo "Patching system configs"
patch_system_configs

echo "Reloading systemd"
[ -v system_configs_patched ] && sudo systemctl daemon-reload

echo "Compiling vpcd"
make_vpcd

echo "Restarting pcscd service"
[ -v vpcd_installed ] && sudo systemctl restart pcscd.service

echo "Checking if virtual reader was created"
opensc-tool --list-readers | grep -q "Virtual PCD 00 00"

export JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64
export JC_CLASSIC_HOME=$HOME/JeDI/tools/oracle_javacard_sdks/jc305u3_kit

echo "Compiling JeDI"
make_JeDI

echo "Compiling jcardsim"
make_jcardsim

export EOI_CAN=112233

echo "Starting JeDI"
[ ! -f $HOME/JeDI/build/jcardsim/jcardsim.pid ] && "$HOME/JeDI/tools/JeDI-vsmartcard.sh" start

echo "Testing 1/3"
atr_output="$(opensc-tool --atr 2>&1)"
printf '%s\n' "$atr_output"
if ! grep -Eiq '3b:85:80:01:80:73:c8:21:10:0e' <<< "$atr_output"; then
  echo "Card ATR was not detected; expected the JeDI contactless ATR." >&2
  exit 1
fi

echo "Testing 2/3"
slots_output="$(pkcs11-tool --list-slots 2>&1)"
printf '%s\n' "$slots_output"
if ! grep -q 'Slot 2 ' <<< "$slots_output"; then
  echo "Expected all three JeDI PKCS#11 slots, but slot 2 was not listed." >&2
  exit 1
fi

export web_server="${WEB_SERVER:-www.mtls.local}"

echo "Testing 3/3"

if getent hosts "$web_server" >/dev/null 2>&1; then
  tls_output="$(printf 'GET /mtls HTTP/1.0\r\nHost: %s\r\n\r\n' "$web_server" | openssl s_client -connect $web_server:443 -servername $web_server -engine pkcs11 -keyform ENGINE \
     -key "pkcs11:token=Podpis in prijava (Norm PIN)?pin-value=123456" -cert "$HOME/JeDI/certs/Podpis in prijava/Fran Novak (eOI - prijava).crt" -quiet -verify_quiet 2>&1)"
  printf '%s\n' "$tls_output"
  if ! grep -q 'HTTP/1.1 200 OK' <<< "$tls_output"; then
    echo "TLS authentication did not return HTTP 200" >&2
    exit 1
  fi
else
    echo "Hostname $web_server does not resolve, skipping test 3/3"
fi

printf "\nAll done and dusted\n"
