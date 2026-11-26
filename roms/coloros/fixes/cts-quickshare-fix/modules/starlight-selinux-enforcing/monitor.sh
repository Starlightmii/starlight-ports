#!/system/bin/sh
# Non-blocking hang monitor. Started detached from post-fs-data.sh so ksud can
# return and init can proceed into whatever it blocks on. Writes only files, so
# it works even when adbd/zygote never come up.
M=/data/local/tmp/starlight/mon
mkdir -p "$M" 2>/dev/null
i=0
logcat -b all -v threadtime -f "$M/logcat.log" 2>/dev/null &
while [ "$i" -lt 300 ]; do
    i=$((i + 1))
    {
        echo "=== iter=$i uptime=$(cut -d' ' -f1 /proc/uptime 2>/dev/null) enforce=$(cat /sys/fs/selinux/enforce 2>/dev/null)"
        echo "pid1 wchan: $(cat /proc/1/wchan 2>/dev/null)"
        echo "pid1 syscall: $(cat /proc/1/syscall 2>/dev/null)"
        sed -n 's/^State:[[:space:]]*/pid1 State: /p;s/^Threads:[[:space:]]*/pid1 Threads: /p' /proc/1/status 2>/dev/null
        ps -A -o pid,ppid,stat,name 2>/dev/null || ps -A 2>/dev/null
    } >> "$M/ps.log" 2>&1
    for p in /proc/[0-9]*; do
        case "$(cut -d' ' -f3 "$p/stat" 2>/dev/null)" in
            D*)
                {
                    echo "=== D-state $p $(cat "$p/comm" 2>/dev/null) uptime=$(cut -d' ' -f1 /proc/uptime 2>/dev/null)"
                    cat "$p/stack" 2>/dev/null
                } >> "$M/dstate.log" 2>&1
                ;;
        esac
    done
    dmesg -c >> "$M/dmesg.log" 2>&1
    sleep 2
done
