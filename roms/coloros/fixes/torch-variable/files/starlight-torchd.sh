#!/system/bin/sh
# Starlight variable-torch daemon (TASK-031)
# Channel: Settings.Global starlight_torch_on / starlight_torch_level
# Drives the sweet/sweetin qpnp-flash LED nodes:
#   led:torch_0/brightness  = torch current in mA (1..500)
#   led:switch_2/brightness = 0/1 master enable for the torch LED string
#
# We never write 0 to led:torch_0/brightness: that can detach the camera
# driver's LED trigger.  Off is done by writing 0 to led:switch_2 only.

export PATH=/system/bin:/system/xbin:/vendor/bin

XML=/data/system/users/0/settings_global.xml
TORCH=/sys/class/leds/led:torch_0/brightness
SWITCH=/sys/class/leds/led:switch_2/brightness
DEFAULT_LEVEL=200
MAX_LEVEL=500
POLL=0.4

last_sig=""
cur_on=-1
cur_lvl=-1

log_msg() {
    /system/bin/log -t starlight-torch -p i "$*" 2>/dev/null
}

apply() {
    on=$1
    lvl=$2
    if [ "$on" = "1" ]; then
        if [ "$cur_on" != "1" ] || [ "$cur_lvl" != "$lvl" ]; then
            echo "$lvl" > "$TORCH" 2>/dev/null
            echo 1 > "$SWITCH" 2>/dev/null
            log_msg "on level=$lvl"
        fi
        cur_on=1
        cur_lvl=$lvl
    else
        if [ "$cur_on" != "0" ]; then
            echo 0 > "$SWITCH" 2>/dev/null
            log_msg "off"
        fi
        cur_on=0
        cur_lvl=$lvl
    fi
}

while true; do
    if [ -r "$XML" ]; then
        sig=$(/system/bin/stat -c '%y:%s' "$XML" 2>/dev/null)
        if [ "$sig" != "$last_sig" ]; then
            last_sig=$sig
            out=$(/system/bin/abx2xml "$XML" - 2>/dev/null)
            if [ -z "$out" ]; then
                out=$(cat "$XML" 2>/dev/null)
            fi
            on=$(printf '%s\n' "$out" | sed -n 's/.*name="starlight_torch_on" value="\([0-9]*\)".*/\1/p' | head -n1)
            lvl=$(printf '%s\n' "$out" | sed -n 's/.*name="starlight_torch_level" value="\([0-9]*\)".*/\1/p' | head -n1)
            [ -n "$on" ] || on=0
            [ -n "$lvl" ] || lvl=$DEFAULT_LEVEL
            case "$lvl" in *[!0-9]*) lvl=$DEFAULT_LEVEL ;; esac
            [ "$lvl" -lt 1 ] 2>/dev/null && lvl=1
            [ "$lvl" -gt "$MAX_LEVEL" ] 2>/dev/null && lvl=$MAX_LEVEL
            apply "$on" "$lvl"
        fi
    else
        last_sig=""
    fi
    sleep "$POLL"
done
