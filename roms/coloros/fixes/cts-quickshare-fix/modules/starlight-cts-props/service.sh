#!/system/bin/sh
# Starlight CTS Props - late re-assert + engineer stub.
#
# ro.adb.secure is NOT set here. It is set in boot-completed.sh, after the
# engineer stub is confirmed registered. Setting it during normal boot is not
# needed for CTS (the test only reads the property) and setting it before the
# stub exists would re-open the OplusEngineerFwService.waitForService() hang on
# the next system_server start.
export PATH=/data/adb/ksu/bin:/data/adb/magisk:/system/bin:/vendor/bin:$PATH
MODDIR=${0%/*}
TAG=starlight_cts_props
LOG=/data/adb/starlight_cts_props/apply.log

mkdir -p /data/adb/starlight_cts_props

rp() {
    if command -v resetprop >/dev/null 2>&1; then
        resetprop -n "$1" "$2" 2>/dev/null || resetprop "$1" "$2" 2>/dev/null
    else
        setprop "$1" "$2" 2>/dev/null
    fi
}

sleep 10
for kv in ro.debuggable=0 ro.secure=1 \
          ro.boot.hardware.sku=pro ro.board.api_level=30 ro.build.type=user \
          ro.crypto.metadata.enabled=true; do
    k=${kv%%=*}; v=${kv#*=}
    [ "$(getprop "$k")" = "$v" ] && continue
    rp "$k" "$v"
    echo "late: $k -> $(getprop "$k")" >> "$LOG" 2>/dev/null
    /system/bin/log -t "$TAG" -p i "late $k -> $(getprop "$k")" 2>/dev/null
done

# Register the engineer stub while the framework is still starting. If this
# fails here, boot-completed.sh retries before ro.adb.secure is touched.
sh "$MODDIR/start-engstub.sh" >> "$LOG" 2>&1
exit 0
