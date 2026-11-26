#!/usr/bin/env bash
# Diagnose why an Option A flash fell through to fastboot.
# Read-only: inspects the device's super head, dm-mapper state, recovery log.
set -uo pipefail

O="/run/media/starlight/Data Storage/cos17-work/optA"
MINE="$O/super-optA.img"

ensure_adb() {
  for _ in 1 2 3 4 5 6 7 8; do
    if adb devices 2>/dev/null | awk 'NR>1 && NF' | grep -q .; then return 0; fi
    adb kill-server >/dev/null 2>&1; sleep 1; adb start-server >/dev/null 2>&1; sleep 5
  done
  return 1
}

ensure_adb || { echo "ADB UNAVAILABLE"; exit 2; }
echo "### device: $(adb devices | awk 'NR==2{print $1, $2}')"

echo
echo "### 1. device super head vs my super-optA.img"
adb shell "dd if=/dev/block/by-name/super of=/data/suphead.bin bs=4096 count=128 2>/dev/null" >/dev/null 2>&1
adb pull /data/suphead.bin /tmp/suphead_dev.bin >/dev/null 2>&1
if [ -f /tmp/suphead_dev.bin ]; then
  dd if="$MINE" of=/tmp/suphead_mine.bin bs=4096 count=128 2>/dev/null
  if cmp -s /tmp/suphead_dev.bin /tmp/suphead_mine.bin; then
    echo "SUPER LP HEAD: MATCHES my super-optA.img"
  else
    echo "SUPER LP HEAD: DIFFERS from my super-optA.img"
  fi
else
  echo "could not pull super head"
fi

echo
echo "### 2. super partition table present in my image"
lpdump "$MINE" 2>/dev/null | sed -n '/Partition table/,$p' | head -45

echo
echo "### 3. device dm-mapper state (what init would see)"
adb shell "ls -l /dev/block/mapper/ 2>&1 | head -20"

echo
echo "### 4. is the flashed system ColorOS? (mount ro)"
adb shell "mkdir -p /mnt/syschk 2>/dev/null; mount -o ro /dev/block/mapper/system /mnt/syschk 2>&1; echo '-- build.prop --'; head -6 /mnt/syschk/build.prop 2>/dev/null; echo '-- has my_product? --'; ls -d /my_product 2>/dev/null" 2>&1

echo
echo "### 5. recovery log tail (the flash attempt)"
adb shell "tail -70 /tmp/recovery.log 2>&1"

echo
echo "### 6. pstore / last_kmsg"
adb shell "ls -la /sys/fs/pstore/ 2>&1; cat /proc/last_kmsg 2>/dev/null | tail -25" 2>&1
