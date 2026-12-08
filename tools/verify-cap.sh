#!/usr/bin/env bash
#
# JeDI - open source Slovenian eOI javacard implementation
# Copyright (C) 2026 Luka Logar
#
# This program is free software: you can redistribute it and/or modify
# it under the terms of the GNU General Public License as published by
# the Free Software Foundation, either version 3 of the License, or
# (at your option) any later version.
#
# This program is distributed in the hope that it will be useful,
# but WITHOUT ANY WARRANTY; without even the implied warranty of
# MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
# GNU General Public License for more details.
#
# You should have received a copy of the GNU General Public License
# along with this program.  If not, see <https://www.gnu.org/licenses/>.
#
# SPDX-License-Identifier: GPL-3.0-or-later

set -euo pipefail

project_dir="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
jc_home="${JC_HOME:-}"
cap_file="${1:-$project_dir/build/jedi.cap}"
if [[ -z "$jc_home" || ! -d "$jc_home/api_export_files" ]]; then
  echo "Set JC_HOME to the Java Card 3.0.5 Classic SDK directory." >&2
  exit 1
fi
verifier_cp="$jc_home/lib/offcardverifier.jar:$jc_home/lib/converter.jar"
if [[ -f "$jc_home/lib/tools.jar" ]]; then
  verifier_cp="$verifier_cp:$jc_home/lib/tools.jar"
fi
own_exp="${2:-$(find "$project_dir/build/export" -type f -name 'jedi.exp' -print -quit)}"
if [[ ! -f "$own_exp" || ! -f "$cap_file" ]]; then
  echo "CAP or generated package export file is missing." >&2
  exit 1
fi
mapfile -t export_files < <(find "$jc_home/api_export_files" -type f -name '*.exp' -print | sort)
java_bin="${JAVA_HOME:+$JAVA_HOME/bin/}java"
"$java_bin" -cp "$verifier_cp" com.sun.javacard.offcardverifier.Verifier \
  -nobanner -target 3.0.5 "${export_files[@]}" "$own_exp" "$cap_file"
