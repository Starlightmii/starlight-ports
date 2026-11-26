#!/bin/sh
# baseline_capture.sh - snapshot everything that tells you how a WORKING ROM is wired, or why yours is not.
#
# Run it on a phone that is booted into: stock MIUI, HOS4, Axion/Lineage, a reference ColorOS port, or your
# own port inside DSU. Output goes to ./baseline-<label>-<timestamp>/ ; compare folders with compare_trees.py
# or plain diff. Nothing is modified on the phone.
#
# Modes
#   from a PC with USB debugging:        MODE=adb  sh baseline_capture.sh axion
#   on the phone itself (Termux + root): MODE=su   sh baseline_capture.sh axion
#   on the phone itself (no root):       MODE=sh   sh baseline_capture.sh axion   (many items will be empty)
#
set -u
LABEL="${1:-device}"
MODE="${MODE:-adb}"
OUT="baseline-${LABEL}-$(date +%Y%m%d-%H%M%S)"
mkdir -p "$OUT"

run() {  # run <outfile> <command string evaluated on the phone>
  f="$OUT/$1"; shift
  case "$MODE" in
    adb) adb shell "$*" >"$f" 2>&1 ;;
    su)  su -c "$*" >"$f" 2>&1 ;;
    *)   sh -c "$*" >"$f" 2>&1 ;;
  esac
}
pull() {  # pull <remote> <localname>
  case "$MODE" in
    adb) adb pull "$1" "$OUT/$2" >/dev/null 2>&1 ;;
    su)  su -c "cat '$1'" >"$OUT/$2" 2>/dev/null ;;
    *)   cat "$1" >"$OUT/$2" 2>/dev/null ;;
  esac
}

echo "[*] collecting into $OUT (mode=$MODE)"
run getprop.txt          'getprop'
run cmdline.txt          'cat /proc/cmdline; echo; cat /proc/bootconfig 2>/dev/null'
run version.txt          'cat /proc/version; getenforce 2>&1; uname -a'
run mounts.txt           'cat /proc/mounts'
run partitions_byname.txt 'ls -l /dev/block/by-name 2>&1 || ls -l /dev/block/bootdevice/by-name'
run partitions_mapper.txt 'ls -l /dev/block/mapper 2>&1'
run proc_partitions.txt  'cat /proc/partitions'
run fstab_files.txt      'for f in /vendor/etc/fstab.* /odm/etc/fstab.* /first_stage_ramdisk/fstab.* /system/etc/fstab.* /fstab.*; do [ -f "$f" ] && { echo "##### $f"; cat "$f"; }; done'
run apex_dirs.txt        'ls -l /apex /system/apex /system_ext/apex /product/apex /vendor/apex 2>&1'
run apex_active.txt      'ls /apex 2>&1; mount | grep -c apex'
run sepolicy.txt         'cat /vendor/etc/selinux/plat_sepolicy_vers.txt 2>&1; ls /system/etc/selinux/mapping /system_ext/etc/selinux/mapping /product/etc/selinux/mapping 2>&1'
run vintf_files.txt      'ls -l /vendor/etc/vintf /system/etc/vintf /system_ext/etc/vintf /product/etc/vintf /odm/etc/vintf 2>&1'
run services.txt         'service list 2>&1'
run lshal.txt            'lshal 2>&1 | head -300'
run init_svc_props.txt   'getprop | grep -E "init.svc|ro.boot|sys.boot|ro.vndk|ro.apex|first_api|ro.product|ro.build.version|ro.vendor.build" '
run pstore.txt           'ls -l /sys/fs/pstore 2>&1; for f in /sys/fs/pstore/*; do echo "== $f"; head -c 20000 "$f"; done 2>&1'
run last_kmsg.txt        'ls -l /proc/last_kmsg 2>&1; head -c 50000 /proc/last_kmsg 2>&1'
run kernel_config.txt    'zcat /proc/config.gz 2>&1 | grep -E "EROFS|F2FS|EXT4|SQUASHFS|BPF|PSI|DM_VERITY|DM_LINEAR|FUSE|OVERLAY|PSTORE|RAMOOPS|SELINUX|SECURITY|ANDROID|BINDER|CGROUP|UCLAMP|SCHED_WALT|TMPFS" || echo "(no /proc/config.gz)"'
run dmesg.txt            'dmesg 2>&1'
run logcat_all.txt       'logcat -b all -d 2>&1'
run top_dirs.txt         'ls -la / /system /vendor /odm /product /system_ext 2>&1 | head -400'
run oplus_my_parts.txt   'ls -la /my_product /my_stock /my_region /my_manifest /my_bigball /my_heytap /my_carrier /my_engineering 2>&1 | head -200'
run camera_sensors.txt   'ls /vendor/lib64/camera 2>&1 | grep -i sweet'
run touch_nodes.txt      'ls -R /sys/devices/virtual/touch 2>&1 | head -80; ls /proc/touchpanel 2>&1'
run battery_nodes.txt    'ls /sys/class/power_supply/battery 2>&1'
pull /vendor/etc/vintf/manifest.xml vendor_vintf_manifest.xml
pull /vendor/build.prop vendor_build.prop
pull /system/build.prop system_build.prop
pull /odm/etc/build.prop odm_build.prop
pull /vendor/etc/selinux/plat_sepolicy_vers.txt plat_sepolicy_vers.txt
echo "[*] done. Review $OUT/cmdline.txt, fstab_files.txt, sepolicy.txt, kernel_config.txt first."
echo "    SECRETS: logcat/getprop can contain account names, serials and tokens - scrub before sharing."
