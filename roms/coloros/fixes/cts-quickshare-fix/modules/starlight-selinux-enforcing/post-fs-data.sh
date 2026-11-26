#!/system/bin/sh
# Starlight SELinux Enforcing - stage the allow rules only.
# The enforcing flip lives in boot-completed.sh. Flipping in post-fs-data
# hard-hangs the kernel at ~30.7s: init is alive in do_epoll_wait, then all
# userspace and kernel logging stops and the SoC resets ~12s later.
export PATH=/data/adb/ksu/bin:/data/adb/magisk:/system/bin:/vendor/bin:$PATH
MODDIR=${0%/*}
DATA=/data/adb/starlight_enforce
TAG=starlight_selinux_enforcing
LOG=$DATA/log
PUB=/data/local/tmp/starlight

mkdir -p "$DATA" "$PUB"
echo "=== $(date) post-fs-data start ===" >> "$LOG"

# Manual kill switch: create $DATA/disable and reboot.
if [ -e "$DATA/disable" ]; then
    echo "disable flag present; rules only" >> "$LOG"
    exit 0
fi

# Apply the allow rules. Failure is logged but not fatal: no flip happens here.
if ! ksud sepolicy apply "$MODDIR/sepolicy.rule" >> "$LOG" 2>&1; then
    echo "sepolicy apply FAILED" >> "$LOG"
    /system/bin/log -t "$TAG" -p e "sepolicy apply failed"
fi

cp "$LOG" "$PUB/log.txt" 2>/dev/null
chmod 644 "$PUB/log.txt" 2>/dev/null
exit 0
