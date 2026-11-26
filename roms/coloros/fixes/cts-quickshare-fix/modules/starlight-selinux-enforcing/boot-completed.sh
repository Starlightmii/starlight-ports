#!/system/bin/sh
# Starlight SELinux Enforcing - flip to enforcing once the framework is up.
#
# KernelSU-Next runs this script from `on property:sys.boot_completed=1`
# (ksud boot-completed), i.e. after zygote/system_server/SystemUI are running.
# Rationale: flipping inside post-fs-data reproducibly hard-hangs the kernel at
# ~30.7s (init healthy in do_epoll_wait, then zero kernel+userspace messages for
# ~12s, then reset). Post-boot flips survived every live probe so far.
#
# 3-strike: each boot that reaches here while still permissive burns one attempt.
# Once 3 attempts were burned without a confirmed healthy enforcing session the
# module stays permissive until `rm $DATA/attempts`.
export PATH=/data/adb/ksu/bin:/data/adb/magisk:/system/bin:/vendor/bin:$PATH
DATA=/data/adb/starlight_enforce
TAG=starlight_selinux_enforcing
LOG=$DATA/log
PUB=/data/local/tmp/starlight
MON=$PUB/postboot

mkdir -p "$DATA" "$PUB" "$MON"
echo "=== $(date) boot-completed start enforce=$(getenforce 2>/dev/null) ===" >> "$LOG"

if [ -e "$DATA/disable" ]; then
    echo "disable flag present; staying permissive" >> "$LOG"
    setenforce 0 2>/dev/null
    exit 0
fi

N=$(cat "$DATA/attempts" 2>/dev/null)
case "$N" in ''|*[!0-9]*) N=0 ;; esac
if [ "$N" -ge 3 ]; then
    echo "3-strike limit reached (attempts=$N); staying permissive" >> "$LOG"
    /system/bin/log -t "$TAG" -p w "3-strike limit reached; staying permissive"
    setenforce 0 2>/dev/null
    exit 0
fi

if [ "$(getenforce 2>/dev/null)" = "Enforcing" ]; then
    echo "already enforcing" >> "$LOG"
    exit 0
fi

echo $((N + 1)) > "$DATA/attempts"
rm -f "$DATA/ok" "$DATA/disable"
echo "attempt=$((N + 1)) $(date) flipping" >> "$LOG"
setenforce 1 2>/dev/null || echo 1 > /sys/fs/selinux/enforce 2>/dev/null
E=$(cat /sys/fs/selinux/enforce 2>/dev/null)
echo "$(date) enforce=$E attempt=$((N + 1))" >> "$LOG"
/system/bin/log -t "$TAG" -p i "late enforce attempt $((N + 1)): $(getenforce 2>/dev/null)"

# Supervise for 120s: record health and any denials. Runs here, not post-fs-data,
# so it cannot block init.
i=0
while [ "$i" -lt 24 ]; do
    i=$((i + 1))
    {
        echo "=== $(date) i=$i up=$(cut -d' ' -f1 /proc/uptime 2>/dev/null) enforce=$(cat /sys/fs/selinux/enforce 2>/dev/null) sf=$(pidof surfaceflinger 2>/dev/null) ss=$(pidof system_server 2>/dev/null) ui=$(pidof com.android.systemui 2>/dev/null)"
        logcat -b all -d -t 400 2>/dev/null | grep -a 'avc:' | tail -30
    } >> "$MON/watch.log" 2>&1
    cp "$MON/watch.log" "$MON/watch.txt" 2>/dev/null
    chmod 644 "$MON/watch.txt" 2>/dev/null
    sleep 5
done

SF=$(pidof surfaceflinger 2>/dev/null)
SS=$(pidof system_server 2>/dev/null)
UI=$(pidof com.android.systemui 2>/dev/null)
ENF=$(getenforce 2>/dev/null)
{
    echo "=== final $(date) enforce=$ENF sf=${SF:-none} ss=${SS:-none} ui=${UI:-none}"
    dmesg 2>/dev/null | tail -60
} >> "$MON/watch.log" 2>&1

if [ -n "$SF" ] && [ -n "$SS" ] && [ "$ENF" = "Enforcing" ]; then
    echo 0 > "$DATA/attempts"
    touch "$DATA/ok"
    echo "RESULT: healthy enforcing session" >> "$MON/watch.log"
    /system/bin/log -t "$TAG" -p i "enforcing session confirmed healthy"
else
    echo "RESULT: unhealthy (enforce=$ENF sf=${SF:-none} ss=${SS:-none}); reverting to permissive" >> "$MON/watch.log"
    setenforce 0 2>/dev/null
fi
cp "$MON/watch.log" "$MON/watch.txt" 2>/dev/null
cp "$LOG" "$PUB/log.txt" 2>/dev/null
chmod -R 777 "$PUB" 2>/dev/null
exit 0
