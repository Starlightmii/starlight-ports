#!/system/bin/sh
# Register a harmless stub for
#   vendor.oplus.hardware.engineer.IEngineer/default
#
# Why: OplusEngineerServiceUtils.isRootVersion() is !ro.adb.secure. With
# ro.adb.secure=1, OplusEngineerFwService.onBootPhase(480) calls
# ServiceManager.waitForService(<HAL>) and blocks forever because sweetin has
# no OPPO engineer HAL. A registered binder makes waitForService return; the
# follow-up readEngineerData() gets a harmless empty result.
#
# Idempotent. Called from service.sh and boot-completed.sh, so it works even if
# the first attempt races zygote startup. Never kills any other app_process.
export PATH=/data/adb/ksu/bin:/system/bin:/vendor/bin:$PATH
MODDIR=${0%/*}
JAR=$MODDIR/engstub.jar
DATA=/data/adb/starlight_cts_props
LOG=$DATA/engstub.log
NAME=com.starlight.engstub.EngStub
HAL=vendor.oplus.hardware.engineer.IEngineer/default

mkdir -p "$DATA"
echo "=== $(date) start-engstub (pid $$)" >>"$LOG"

if timeout 5 service list 2>/dev/null | grep -q "$HAL"; then
    echo "$(date) stub already registered" >>"$LOG"
    exit 0
fi

# Drop stale instances of this class only (a process whose registration was
# replaced can leave a live but useless app_process behind).
for p in /proc/[0-9]*; do
    if tr '\0' ' ' <"$p/cmdline" 2>/dev/null | grep -q "$NAME"; then
        kill "${p#/proc/}" 2>/dev/null
    fi
done
sleep 1

# The app_process runtime needs the boot classpath. Zygote/system_server have
# it in their environment; fall back to init if a stage is early.
BC=""
for src in $(pidof zygote64 2>/dev/null) $(pidof system_server 2>/dev/null) 1; do
    [ -r "/proc/$src/environ" ] || continue
    BC=$(tr '\0' '\n' <"/proc/$src/environ" 2>/dev/null \
        | sed -n 's/^BOOTCLASSPATH=//p' | head -1)
    [ -n "$BC" ] && break
done
if [ -z "$BC" ]; then
    echo "$(date) no BOOTCLASSPATH source; stub not started" >>"$LOG"
    exit 1
fi
export ANDROID_ROOT=/system ANDROID_DATA=/data
export ANDROID_ART_ROOT=/apex/com.android.art
export BOOTCLASSPATH="$BC"

CLASSPATH="$JAR" nohup setsid app_process64 /system/bin "$NAME" \
    </dev/null >>"$LOG" 2>&1 &

i=0
while [ "$i" -lt 10 ]; do
    i=$((i + 1))
    sleep 1
    if timeout 5 service list 2>/dev/null | grep -q "$HAL"; then
        # Keep the stub out of the LMK path: if it dies while ro.adb.secure=1,
        # the next system_server start blocks forever in waitForService().
        for p in /proc/[0-9]*; do
            if tr '\0' ' ' <"$p/cmdline" 2>/dev/null | grep -q "$NAME"; then
                echo -1000 >"$p/oom_score_adj" 2>/dev/null
            fi
        done
        echo "$(date) stub registered after ${i}s" >>"$LOG"
        exit 0
    fi
done

echo "$(date) stub start FAILED" >>"$LOG"
/system/bin/log -t starlight_cts_props -p e "engineer stub failed to register"
exit 1
