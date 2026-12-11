#!/usr/bin/env bash
set -euo pipefail

can="${EOI_CAN:-112233}"
pin="${EOI_PIN:-123456}"
puk="${EOI_PUK:-9876543210}"

instance_aid="${JEDI_INSTANCE_AID:-E828BD080F014E585030}"

if [[ ! "$can" =~ ^[0-9]{6}$ ]]; then
    echo "EOI_CAN must be exactly six decimal digits." >&2
    exit 2
fi
if [[ ! "$pin" =~ ^[0-9]{6}$ ]]; then
    echo "EOI_PIN must be exactly six decimal digits." >&2
    exit 2
fi
if [[ ! "$puk" =~ ^[0-9]{10}$ ]]; then
    echo "EOI_PUK must be exactly ten decimal digits." >&2
    exit 2
fi
if [[ "$instance_aid" != "E828BD080F014E585030" \
        && "$instance_aid" != "E828BD080F014E585031" \
        && "$instance_aid" != "A0000002471001" ]]; then
    echo "JEDI_INSTANCE_AID must be AID30, AID31, or A0000002471001 (hex, no separators)." >&2
    exit 2
fi

ascii_hex() {
    local value="$1" result="" i byte
    for ((i = 0; i < ${#value}; ++i)); do
        printf -v byte '%02X' "'${value:i:1}"
        result+="$byte"
    done
    printf '%s' "$result"
}

aid_length=$(printf '%02X' "$(( ${#instance_aid} / 2 ))")
printf 'C9%02XE1%s%sE001%s%s%s\n' "$(( (${#instance_aid} / 2) + 2 + 24 ))" "$aid_length" "$instance_aid" "$(ascii_hex "$can")" "$(ascii_hex "$pin")" "$(ascii_hex "$puk")"
