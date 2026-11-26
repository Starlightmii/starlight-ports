#!/system/bin/sh
# Starlight Native Torch - late_start service (v2.3).
# Creates the 0666 handoff files and starts a supervised root daemon that
# programs the qpnp-flash LED current (switch re-arm, 5..500 mA table).
MODDIR=${0%/*}

for f in level blink gen; do
    p=/data/local/tmp/native_torch.$f
    [ -e "$p" ] || : > "$p" 2>/dev/null
    chmod 0666 "$p" 2>/dev/null
done

# kill a previous instance from an earlier boot/module update
pkill -f "$MODDIR/bin/torchd.sh" 2>/dev/null
sleep 0.2

# supervisor: restart the daemon if it ever exits
setsid /system/bin/sh -c "while true; do /system/bin/sh '$MODDIR/bin/torchd.sh'; sleep 1; done" </dev/null >/dev/null 2>&1 &
