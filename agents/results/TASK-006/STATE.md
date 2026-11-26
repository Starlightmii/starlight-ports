# TASK-006 — Treble glue (device dd89fda1, tree /data/DNA/DNA_V2_FINAL)

## State
task: TASK-006
status: done
last_verified: 2026-11-01 20:42 IST — vndk30 apex in system_ext/apex (md5 match to live /system_ext), 30.0.cil (+compat) in all 3 mapping dirs (md5 match to live), all 0644 root:root, label system_file; du -sk tree 10,350,763; uptime 67483s (no reboot).
next_step: TASK-007 pack images (system_ext/apex now has vndk30; mapping dirs complete for plat sepolicy 30.0). Optional manifest update.

## Tree layout note (important)
- system partition root = `system/system/` (TASK-004 edited paths there; `system/etc` in the tree is an absolute symlink to /system/etc and resolves to the LIVE device — never write through it).
- system_ext root = `system_ext/`, product root = `product/`.
- `vendor/etc/selinux/plat_sepolicy_vers.txt` = `30.0`.

## Acceptance results
| # | criterion | result |
|---|---|---|
| 1 | VNDK 30 APEX in system_ext/apex | ADDED — `system_ext/apex/com.android.vndk.v30.apex`, 114,761,728 B, md5 234aeb55db86ca25a61c6145053ad109 (was absent from tree, donor system_ext.img apex dir and donor system.img apex dir too; live /system_ext had it) |
| 2 | mapping .cil matching plat_sepolicy_vers 30.0 | ADDED 5 files (30.0.cil + 30.0.compat.cil except product has no compat, same as platform): |
| | system (`system/system/etc/selinux/mapping/`) | 30.0.cil 126,395 B md5 3f3ac7689ee0a2444d266c59fd570226; 30.0.compat.cil 2,849 B md5 d16c00224ceb23701d9823f0bd82aa73 |
| | system_ext (`system_ext/etc/selinux/mapping/`) | 30.0.cil 12,834 B md5 0b08ff814af7619aeb7c5efc72c56268; 30.0.compat.cil 214 B md5 b6e7de3f11b613dda56eb70787001dbf |
| | product (`product/etc/selinux/mapping/`) | 30.0.cil 1,448 B md5 533db4bf43f2afd802477bfa14464256 |
| 3 | com.qualcomm.location | CONFIRMED pre-existing — `system_ext/priv-app/com.qualcomm.location/com.qualcomm.location.apk` (790,942 B) + oat/arm64 odex/vdex + `system_ext/etc/permissions/{com.qualcomm.location.xml, privapp-permissions-com.qualcomm.location.xml}`; 6 name hits tree-wide |
| 4 | Wi-Fi APEX | CONFIRMED pre-existing — `system/system/apex/com.android.wifi.apex` (10,551,296 B, 0644). NOTE: differs from live /system/apex/com.android.wifi.apex (18,469,514 B) — pre-existing donor variant, not touched |
| 5 | modes | PASS — every `.apex`/`.cil` in the 4 target dirs is `-rw-r--r-- root:root`, label `u:object_r:system_file:s0` |

## Source of added files
- Live device partitions (same ColorOS 17 platform build, NOT WORKING_COS_17_SEP):
  `/system_ext/apex/com.android.vndk.v30.apex`, `/system/etc/selinux/mapping/30.0*`,
  `/system_ext/etc/selinux/mapping/30.0*`, `/product/etc/selinux/mapping/30.0.cil`.
- Justification: all 38 pre-existing mapping files are byte-identical (0 diffs) between the tree and the live system/system_ext/product mapping dirs, so the live 30.0 mapping files belong to the exact same policy.
- Donor images (DNA_DNA_PORT_ROM system.img/system_ext.img) were mounted RO and inspected; neither contains a VNDK apex or 30.0 mapping (system.img apex dir empty; system_ext.img apex = compos + fingerprint only). Mounts removed afterwards (`mount | grep t6mnt` = 0).

## Conversions
None needed. `system_ext` was already a writable dir (TASK-004); 0 erofs mounts on it; write test OK. No RO->writable work done in TASK-006.

## Verification
- md5 vndk: src 234aeb55… = dst 234aeb55…
- md5 all 5 cils: src == dst
- mapping full hash sweep: system 15/15 identical, system_ext 15/15, product 8/8 (includes new 30.0 files)
- `find … ! -perm 0644 -o ! -user root` → empty
- `du -sk /data/DNA/DNA_V2_FINAL` → 10,350,763 KB (was 10,238,434 KB after TASK-005; +112,329 KB)
- uptime 67,483s ≈ 18.7h continuous (TASK-005 saw 18:22) → no reboot
- reboot/flash: none

## Log
- 20:26 inventory: no vndk apex (tree/donor), mapping dirs lack 30.0, qualcomm.location OK, wifi apex in system/system/apex
- 20:28 mounted donor system.img/system_ext.img ro -> confirmed no vndk/mapping source there
- 20:30 found live platform: /system_ext/apex/com.android.vndk.v30.apex + 30.0 mappings; verified same build via md5 of existing mapping files
- 20:34 cp -a 1 apex + 5 cils, chown root:root, chmod 0644, chcon u:object_r:system_file:s0
- 20:36 md5 src==dst for all 6 files
- 20:39 mode/label audit clean; du 10,350,763 KB; uptime 67,454s
- 20:42 unmounted donor images, uptime 67,483s
