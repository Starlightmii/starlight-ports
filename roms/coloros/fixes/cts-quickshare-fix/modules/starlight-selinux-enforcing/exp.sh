#!/system/bin/sh
# Live enforcing probe with a file-backed capture (no reboot needed).
D=/data/local/tmp/star
rm -f "$D/live.log" "$D/exp_status.log"
logcat -b all -v threadtime -f "$D/live.log" &
LP=$!
sleep 1
echo "flip $(date) up=$(cut -d' ' -f1 /proc/uptime)" >> "$D/exp_status.log"
setenforce 1
i=0
while [ "$i" -lt 30 ]; do
    echo "t=$((i*2))s up=$(cut -d' ' -f1 /proc/uptime) enf=$(cat /sys/fs/selinux/enforce 2>/dev/null) ss=$(pidof system_server 2>/dev/null) z=$(pidof zygote64 2>/dev/null) ui=$(pidof com.android.systemui 2>/dev/null)" >> "$D/exp_status.log"
    i=$((i + 1))
    sleep 2
done
setenforce 0
echo "reverted $(date) enf=$(cat /sys/fs/selinux/enforce 2>/dev/null)" >> "$D/exp_status.log"
sleep 2
kill "$LP" 2>/dev/null
chmod 666 "$D/live.log" "$D/exp_status.log"
