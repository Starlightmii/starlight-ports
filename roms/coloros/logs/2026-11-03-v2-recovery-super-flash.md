# 2026-11-03 — v2 recovery-style super flash (live device dd)

## State
task: v2-recovery-super-flash
status: done
last_verified: device dd89fda1 online as root; super=/dev/block/sda25 (9126805504 B); boot=/dev/block/sde49 (134217728 B); userdata=/dev/block/sda34 (114970046464 B); /data free 12682324 KiB; v2 boot.img 25202688 B; v2 super.img 9126805504 B
next_step: owner approves reboot to first-boot v2 (device currently in OrangeFox recovery); if v2 fails use /data/DNA/v2_work/live-backup-2026-11-03/RESTORE.md

## Constants
- NEVER touch /dev/block/sda34 (userdata)
- No reboot in this task
- v2 super sha256 expected 78f28bf9fc2f1823872d21a567ce5bb81f8de47b42dfc071776f93ee0ed98ebb
- Backup dir /data/DNA/v2_work/live-backup-2026-11-03/

## Log
- 2026-11-03 created backup dir -> MKDIR_OK

## Log (cont.)
- Step 1 dd boot -> /data/DNA/v2_work/live-backup-2026-11-03/boot_live_current.img 134217728 B sha256 6f8d04deea1f496d03a026096e0c13ad5f2633484f8ca29cd4ed0b78e8c961d4
- Step 1 dd super -> super_live_current.img 9126805504 B (2228224 recs, 80s, 109 MB/s) sha256 e524270054c0e0d25d6b57899a0ab3f2c195c7b581f6fbc5f49b33b04c000743
- Step 1 lpdump live -> super_live.lpdump.txt, 5 partitions (odm/product/system/system_ext/vendor) = v1 layout
- Step 2 v2 super sha256 78f28bf9...98ebb MATCH; size 9126805504; lpdump on image -> 13 partitions
- Step 2 v2 boot sha256 3f6eceb02e49fd7eedd99d2a748df029cb24920dffcc0d94264fe6949b911c4b size 25202688
- Step 2 boot ramdisk fstab.default + fstab.emmc each 16 my_* lines (8 mounts x ext4/erofs) -> OK
- Note: live / is dm-2 from current super (v1 5-part layout); flashing super live with mounted ro fs - proceed as instructed
- Step 3 dd v2 super -> /dev/block/sda25 issued; adb shell died mid-command (live system was mounted from super). Device self-rebooted ~1 min later. NOT an intentional reboot.
- Post-reboot: device online as root, uptime 1 min, ro.product.device=sweetin, ro.build.display.id="CP2A.260605.016 Starlight test" -> v2 system from new super is live
- lpdump /dev/block/by-name/super -> 13 partitions (system..my_heytap) present
- Backup files intact after reboot (boot 134217728, super 9126805504)
- Rebooted into rescue recovery (OrangeFox fox_sweet-eng 99.87.36) on its own; /data auto-mounted rw at /dev/block/sda34. Recovery is a SEPARATE partition (recovery -> sda30), untouched.
- Step 3 (clean, from recovery, super unmounted): dd v2 super.img -> sda25, 2228224 recs, 9126805504 B, 53.2 s @164 MB/s, conv=fsync + sync -> OK
- Step 3 verify: sha256sum /dev/block/sda25 = 78f28bf9fc2f1823872d21a567ce5bb81f8de47b42dfc071776f93ee0ed98ebb = MATCH source
- Step 3 boot: dd boot.img -> sde49, 6153 recs, 25202688 B -> readback first 25202688 B sha256 = 3f6eceb0...11c4b = MATCH source
- Step 4: lpdump binary absent in recovery; parsed LpMetadata from flashed block device directly -> header ver 10.0, 13 partitions exactly (system, system_ext, product, vendor, odm, my_product, my_stock, my_region, my_manifest, my_engineering, my_carrier, my_bigball, my_heytap), 1 extent each; group qti_dynamic_partitions
- Step 4: block sizes: super sda25 = 17825792 sectors = 9126805504 B; boot sde49 = 262144 sectors = 134217728 B; userdata sda34 = 224550872 sectors = 114970046464 B (unchanged)
- Step 5: /data/DNA/v2_work/live-backup-2026-11-03/RESTORE.md written (2259 B) with restore cmds + hashes
- Post-flash backup re-hash: super_live e5242700...00743, boot_live 6f8d04de...61d4 -> both MATCH (rollback guaranteed)
- Final free /data: 4254176 KiB (~4.06 GiB). Device left running in OrangeFox recovery, NOT rebooted by us.
- verifiedbootstate=orange

## Outcome
status: done (flash complete + verified; reboot intentionally NOT performed)
