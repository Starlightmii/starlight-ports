#!/system/bin/sh
# Starlight SELinux Enforcing - services-stage snapshot only.
# The flip happens later, in boot-completed.sh (see that file for why).
# KernelSU-Next runs this non-blocking at the `service` stage.
export PATH=/data/adb/ksu/bin:/data/adb/magisk:/system/bin:/vendor/bin:$PATH
DATA=/data/adb/starlight_enforce
LOG=$DATA/log
DIAG=$DATA/boot_diag.log
PUB=/data/local/tmp/starlight

mkdir -p "$DATA" "$PUB"
[ -e "$DATA/disable" ] && exit 0

{
    echo "===== $(date) service stage enforce=$(getenforce 2>/dev/null) boot=$(getprop sys.boot_completed) zygote=$(pidof zygote64 2>/dev/null) ss=$(pidof system_server 2>/dev/null) ====="
    dmesg 2>/dev/null | tail -40
    logcat -b all -d -t 400 2>/dev/null | grep -a 'avc:' | tail -40
} >> "$DIAG" 2>&1

cp "$LOG" "$PUB/log.txt" 2>/dev/null
cp "$DIAG" "$PUB/boot_diag.log" 2>/dev/null
chmod 644 "$PUB/log.txt" "$PUB/boot_diag.log" 2>/dev/null
exit 0
