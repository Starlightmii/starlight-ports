#!/system/bin/sh
# Starlight CTS Props - deferred ro.adb.secure, guarded by the engineer stub.
#
# Runs from KernelSU-Next `on property:sys.boot_completed=1`, i.e. after
# OplusEngineerFwService.onBootPhase(480) has already run for this boot. Setting
# ro.adb.secure=1 now cannot affect this boot; the stub is what protects later
# system_server restarts (see start-engstub.sh).
export PATH=/data/adb/ksu/bin:/data/adb/magisk:/system/bin:/vendor/bin:$PATH
MODDIR=${0%/*}
DATA=/data/adb/starlight_cts_props
LOG=$DATA/apply.log
HAL=vendor.oplus.hardware.engineer.IEngineer/default

mkdir -p "$DATA"
echo "=== $(date) boot-completed ===" >> "$LOG"

# 1. Make sure the stub survived the boot.
if ! timeout 5 service list 2>/dev/null | grep -q "$HAL"; then
    sh "$MODDIR/start-engstub.sh" >> "$LOG" 2>&1
fi

if ! timeout 5 service list 2>/dev/null | grep -q "$HAL"; then
    echo "engineer stub NOT registered; leaving ro.adb.secure=$(getprop ro.adb.secure)" >> "$LOG"
    /system/bin/log -t starlight_cts_props -p e \
        "engineer stub missing; ro.adb.secure left at $(getprop ro.adb.secure)"
    exit 0
fi

# 2. Deferred release-hardening property. Verified to stick in place.
if [ "$(getprop ro.adb.secure)" != "1" ]; then
    resetprop ro.adb.secure 1
    echo "ro.adb.secure -> $(getprop ro.adb.secure)" >> "$LOG"
    /system/bin/log -t starlight_cts_props -p i \
        "ro.adb.secure -> $(getprop ro.adb.secure) (stub present)"
fi
exit 0
