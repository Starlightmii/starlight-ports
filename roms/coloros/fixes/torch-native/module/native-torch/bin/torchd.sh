#!/system/bin/sh
# Starlight Native Torch - root daemon (v2.3).
#
# The qpnp-flash-v2 driver only programs the LED current inside
# qpnp_flash_led_switch_set(): qpnp_flash_led_node_set() (torch_N/brightness)
# merely updates software state, and switch_set() early-returns when the switch
# is already on. A brightness change therefore REQUIRES a switch re-arm:
#     switch=0 -> torch_N=current -> switch=255
# The whole sequence runs back-to-back here (~1 ms off), instead of the old
# init triggers that left the LED off for 13-26 ms per slider tick (flicker).
#
# The LSPosed hook writes the requested level to LEVELFILE (SystemUI is a
# normal app uid and cannot touch the sysfs nodes); the blink slider writes
# BLINKFILE. Both are 0666 files created at boot.
#
#   level 1..20 -> 12, 15, 19, 24, 30, 37, 45, 55, 67, 82, 100, 122, 148,
#                  178, 213, 253, 300, 355, 420, 500 mA (12 mA is the driver
#                  minimum; the requested 5/8 mA is clamped to 12 by the hw)
#   blink 0     -> off (torch stays on at the current level)
#   blink 1..100-> period 1090..40 ms (50/50 duty)
#
# One inotifyd watches both files; the blink loop is generation-guarded, so a
# speed change never needs to kill a process (no stale-PID risk).

LEVELFILE=/data/local/tmp/native_torch.level
BLINKFILE=/data/local/tmp/native_torch.blink
GENFILE=/data/local/tmp/native_torch.blink.gen
ACTIVE=/data/local/tmp/native_torch.blink.active

LED0=/sys/class/leds/led:torch_0/brightness
LED1=/sys/class/leds/led:torch_1/brightness
SW=/sys/class/leds/led:switch_2/brightness

MAX_LEVEL=20
# mA for levels 1..20 (torch_0/1 max_brightness = 500; the driver clamps
# anything below 12 mA to 12 mA, so 12 is the dimmest useful level)
CUR_TABLE="12 15 19 24 30 37 45 55 67 82 100 122 148 178 213 253 300 355 420 500"

log_msg() {
    /system/bin/log -t starlight-torch-native -p i "$*" 2>/dev/null
}

cur_for_level() {
    lvl=$1
    [ "$lvl" -lt 1 ] && lvl=1
    [ "$lvl" -gt "$MAX_LEVEL" ] && lvl=$MAX_LEVEL
    set -- $CUR_TABLE
    i=1
    for c in "$@"; do
        if [ "$i" -eq "$lvl" ]; then
            echo "$c"
            return 0
        fi
        i=$((i + 1))
    done
    echo 500
}

# Program one level with the minimal switch re-arm.
apply_level() {
    lvl=$1
    case "$lvl" in ''|*[!0-9]*) return 0 ;; esac
    if [ "$lvl" -lt 1 ]; then
        read -r sw < "$SW" 2>/dev/null
        [ "$sw" = "0" ] && return 0
        echo 0 > "$SW" 2>/dev/null
        log_msg "off"
        return 0
    fi
    [ "$lvl" -gt "$MAX_LEVEL" ] && lvl=$MAX_LEVEL
    target=$(cur_for_level "$lvl")
    read -r sw < "$SW" 2>/dev/null
    read -r t0 < "$LED0" 2>/dev/null
    read -r t1 < "$LED1" 2>/dev/null
    if [ "${sw:-0}" -gt 0 ] && [ "$t0" = "$target" ] && [ "$t1" = "$target" ]; then
        return 0
    fi
    # Re-arm: the driver latches the current on the switch edge. All four
    # writes happen in this process with no init/property round trip.
    echo 0 > "$SW" 2>/dev/null
    echo "$target" > "$LED0" 2>/dev/null
    echo "$target" > "$LED1" 2>/dev/null
    echo 255 > "$SW" 2>/dev/null
    log_msg "level=$lvl current=$target"
}

# v=1..100 -> full blink period in ms (linear 1090 -> 40 ms).
blink_period() {
    v=$1
    [ "$v" -lt 1 ] && v=1
    [ "$v" -gt 100 ] && v=100
    echo $(( 1100 - 1060 * v / 100 ))
}

# Sleep in ms (toybox sleep accepts fractional seconds).
sleep_ms() {
    ms=$1
    [ "$ms" -lt 10 ] && ms=10
    sleep "0.$(printf '%03d' "$ms")"
}

# Blink loop: toggles switch_2 at the requested period. It exits as soon as
# the generation file changes or the active flag disappears - no kill needed.
# It re-reads LEVELFILE every on-cycle, so level changes still take effect.
blink_loop() {
    period_ms=$1
    gen=$2
    half=$(( period_ms / 2 ))
    [ "$half" -lt 20 ] && half=20
    while [ -e "$ACTIVE" ]; do
        read -r cur < "$GENFILE" 2>/dev/null
        [ "$cur" = "$gen" ] || break
        echo 0 > "$SW" 2>/dev/null
        sleep_ms "$half"
        [ -e "$ACTIVE" ] || break
        read -r cur < "$GENFILE" 2>/dev/null
        [ "$cur" = "$gen" ] || break
        read -r lvl < "$LEVELFILE" 2>/dev/null
        target=$(cur_for_level "${lvl:-1}")
        echo "$target" > "$LED0" 2>/dev/null
        echo "$target" > "$LED1" 2>/dev/null
        echo 255 > "$SW" 2>/dev/null
        sleep_ms "$half"
    done
}

ensure_files() {
    for f in "$LEVELFILE" "$BLINKFILE" "$GENFILE"; do
        if [ ! -e "$f" ]; then
            : > "$f" 2>/dev/null
            chmod 0666 "$f" 2>/dev/null
        fi
    done
    rm -f "$ACTIVE"
}

# One watcher for both files. inotifyd prints "<event> <path>"; match the
# suffix so basename/full-path output both work.
watch() {
    while true; do
        /system/bin/inotifyd - "$LEVELFILE:w" "$BLINKFILE:w" 2>/dev/null |
            while read -r ev file; do
                case "$file" in
                    *native_torch.blink)
                        read -r v < "$BLINKFILE" 2>/dev/null
                        case "$v" in ''|*[!0-9]*) continue ;; esac
                        gen=$(( $(cat "$GENFILE" 2>/dev/null || echo 0) + 1 ))
                        echo "$gen" > "$GENFILE" 2>/dev/null
                        if [ "$v" -le 0 ]; then
                            rm -f "$ACTIVE"
                            read -r lvl < "$LEVELFILE" 2>/dev/null
                            apply_level "${lvl:-1}"
                            log_msg "blink off"
                        else
                            : > "$ACTIVE"
                            period=$(blink_period "$v")
                            blink_loop "$period" "$gen" &
                            log_msg "blink speed=$v period=${period}ms"
                        fi
                        ;;
                    *native_torch.level)
                        [ -e "$ACTIVE" ] && continue
                        read -r lvl < "$LEVELFILE" 2>/dev/null
                        apply_level "${lvl:-0}"
                        ;;
                esac
            done
        sleep 1
    done
}

ensure_files
watch
