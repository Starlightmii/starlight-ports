# v6-secure-flag — STATE

## State
task: v6-secure-flag
status: done
last_verified: 2026-11-04 20:13 IST
  - `grep -nE "^ro\.(secure|adb\.secure|debuggable)="` on both V3/V2 system
    build.prop -> `ro.secure=0`, `ro.adb.secure=0`, `ro.debuggable=1`
  - V2 vendor/build.prop already `0/0/1`; vendor/default.prop now `ro.adb.secure=0`
  - no `.prop` file under V3/V2 still contains `ro.secure=1`,
    `ro.adb.secure=1` or `ro.debuggable=0`
  - `stat` + `ls -Z` -> modes/owners/SELinux labels preserved
next_step: V6 repack — system.img from /data/DNA/DNA_V3_MERGED/system,
  vendor.img from /data/DNA/DNA_V2_FINAL/vendor. boot.img unchanged.
  AVB/vbmeta untouched.

## Log
- 2026-11-04 20:09 pulled /data/DNA/DNA_V2_FINAL_build/boot.img (25202688 B)
  and unpacked it; ramdisk has only system/etc/ramdisk/build.prop
  (ro.bootimage.*), no ro.secure anywhere in boot.img/kernel/dtb.
- 2026-11-04 20:10 runtime getprop on dd89fda1: user / ro.secure=0 /
  ro.debuggable=1 / ro.adb.secure=0 / orange / avb 1.3 / crypto unsupported.
- 2026-11-04 20:10 backup created:
  /data/DNA/v2_work/v6-secure-backup-2026-11-04/ (4 files + SHA256SUMS.before).
- 2026-11-04 20:11 edited V3 system/system/build.prop and V2
  system/system/build.prop: ro.secure 1->0, ro.adb.secure 1->0,
  ro.debuggable 0->1 (in-place, attrs preserved).
- 2026-11-04 20:11 edited V2 vendor/default.prop: ro.adb.secure 1->0.
  V2 vendor/build.prop already 0/0/1, untouched.
- 2026-11-04 20:12 SHA256SUMS.after + after/ copies written to backup dir.
- 2026-11-04 20:13 report written:
  roms/coloros/logs/2026-11-04-v6-secure-flag.md
- No reboot, no flash, no gsi_tool, no /data wipe.
