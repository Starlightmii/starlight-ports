#!/system/bin/sh
# Starlight CTS Props - apply the release-profile properties early.
# Verified against AOSP main:
#   BuildHostTests#testIsSecureUserBuild -> ro.debuggable=0, ro.secure=1
#   BuildTest#testBuildFields            -> Build.SKU non-empty
# ro.boot.hardware.sku is absent from this bootloader cmdline; resetprop adds it.
export PATH=/data/adb/ksu/bin:/data/adb/magisk:/system/bin:/vendor/bin:$PATH
TAG=starlight_cts_props
DATA=/data/adb/starlight_cts_props
LOG=$DATA/apply.log

mkdir -p "$DATA"

rp() {
    if command -v resetprop >/dev/null 2>&1; then
        resetprop -n "$1" "$2" 2>/dev/null || resetprop "$1" "$2" 2>/dev/null
    else
        setprop "$1" "$2" 2>/dev/null
    fi
}

: > "$LOG" 2>/dev/null
# WARNING: do NOT set ro.adb.secure here. OplusEngineerServiceUtils.isRootVersion()
# is !ro.adb.secure and OplusEngineerFwService.onBootPhase(480) blocks in
# ServiceManager.waitForService() for the absent
# vendor.oplus.hardware.engineer.IEngineer/default HAL when it is false.
# boot-completed.sh sets it after registering a stub for that HAL.
for kv in ro.debuggable=0 ro.secure=1 \
          ro.boot.hardware.sku=pro ro.board.api_level=30 ro.build.type=user \
          ro.crypto.metadata.enabled=true; do
    k=${kv%%=*}; v=${kv#*=}
    before=$(getprop "$k")
    rp "$k" "$v"
    after=$(getprop "$k")
    echo "$k: ${before:-<unset>} -> ${after:-<unset>}" >> "$LOG" 2>/dev/null
    /system/bin/log -t "$TAG" -p i "$k ${before:-<unset>} -> ${after:-<unset>}" 2>/dev/null
done
exit 0
