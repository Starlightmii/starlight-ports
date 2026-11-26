# TASK-027 — Offline charging / quickboot

## State
task: TASK-027
status: done
last_verified: tree quickboot resource sets are a superset of the live ROM and
  init wiring is byte-identical; no files were missing so nothing was copied.
  `du -sk /data/DNA/DNA_V2_FINAL` -> 10337335 KB
next_step: none (optional: offline-charge smoke test needs a reboot — NOT approved)

## Findings

### Tree (before == after, no changes made)
| path | files (incl .nomedia) | du |
|---|---|---|
| `my_product/media/quickboot` | 193 (192 visible) | 7343 KB |
| `system_ext/etc/media/quickboot` | 238 (237 visible) | 9267 KB |

### Live ROM (reference, ColorOS 17 PLQ110_17.0.0.100(SP01CN01), sweet_global)
| path | files | du |
|---|---|---|
| `/my_product/media/quickboot` | 135 (134 visible) | 4416 KB |
| `/system_ext/etc/media/quickboot` | 238 (237 visible) | 9292 KB |

- `system_ext/etc/media/quickboot`: 237/237 md5 IDENTICAL to live, `.nomedia` md5
  identical (b0fb192696a2a1d9ab66d7dda7d67711).
- `my_product/media/quickboot`: 0 files missing vs live; 58 EXTRA files.
  Tree set is byte-identical to the donor (`/data/DNA/DNA_DNA_PORT_ROM/my_product/media/quickboot`,
  192/192 md5 match). 133 of the 134 shared names differ in content because the
  donor PNGs are 1440x3168 vs live 1272x2800 — quickboot scales to the panel
  (live's own sets are 1272x2800 / 1256x2760 on a 1080x2400 device), so no
  functional difference. Not overwritten: task says copy only if MISSING, and
  overwriting would desync my_product from the donor libquickboot.so.
- Extra 58 = `boot_charger_deviated_CN/US.png`, `boot_charger_s_v_2_*` (27),
  `boot_charger_wireless_novooc_*` (27), `image_destroyed.png`,
  `boot_charger_logo_myproduct.txt` (0 B, intentional in donor).

### Binary / asset contract
- `system_ext/bin/quickboot` md5 e7e14da26c2468a88b6ed1ca8672238f == live.
- `system_ext/lib64/libquickboot.so` tree 032feb2670bbd7d8543f23ed8fbe9f4e
  (== donor) vs live 8e14dee5c211965ae830f7938ffc8f4a (41 B size delta).
  Both binaries reference the SAME 33 png/txt names and the same 23 optional
  names are absent on both -> same resource contract. Left as donor build.
- Referenced paths in lib: `/my_product/media/quickboot/{dual_screen_support.txt,
  boot_charger_logo_myproduct.txt}`, `system_ext/etc/media/quickboot/` (+ optional
  `op818/` subdir that exists on neither live nor tree).

### Init wiring — INTACT
- `system/etc/init/hw/init.rc` lines 2440-2520 diff vs live -> IDENTICAL
  (`service quickboot /system_ext/bin/quickboot`, `on property:ro.boot.hardware=qcom
  && property:ro.bootmode=charger -> start quickboot`, + spreadtrum/mtk triggers,
  `service horae`, `start ssgtzd`).
- `vendor/etc/init/hw/init.qcom.rc` md5 11b4b747ecd64e6d57b01a3d1e350a72 == live
  (1129 lines; `service charger /system/bin/charger` L934, `charger_monitor` L958,
  `qbcharger /charger` L963 — `/charger` absent on live too, property-gated, inert).
- `/system/bin/charger` 218728 B present in tree == live.
- `/system/etc/res/images/charger/{battery_fail,battery_scale}.png` md5 identical to live.
- `system_ext/etc/selinux/system_ext_file_contexts` L301: `/(system_ext|system/system_ext)/bin/quickboot u:object_r:quickboot_exec:s0` (live L296, same rule).
- `vendor/etc/init/init.charge_logger.rc`, `odm/.../charger-V3-service.rc` both have `on charger` triggers on live; not modified.

### Modes / labels
- All tree quickboot files: 0644 root:root, no exceptions (`find ! -perm 644` empty).
- All tree PNGs have valid PNG signature; only 0-byte file is the intentional
  `boot_charger_logo_myproduct.txt`.
- No `/my_product/etc/selinux/*.contexts` rule for quickboot on live or tree; live
  labels are `u:object_r:system_file:s0` for both dirs and their files, i.e. the
  partition default — tree files inherit the same label when packed.

## Log
- 2026-11-01 device check -> adb get-state=device, id=uid=0(root) context=u:r:su:s0
- 2026-11-01 live props -> ro.build.version.release=17, PLQ110_17.0.0.100(SP01CN01), sweet_global
- 2026-11-01 tree my_product/media/quickboot -> 193 files, 7343 KB
- 2026-11-01 tree system_ext/etc/media/quickboot -> 238 files, 9267 KB
- 2026-11-01 md5 compare system_ext -> 237/237 identical, .nomedia identical
- 2026-11-01 md5 compare my_product -> 0 missing, 58 extra, 133 content diffs (donor 1440x3168)
- 2026-11-01 tree my_product quickboot == donor dir -> 192/192 md5 match
- 2026-11-01 lib quickboot refs (33 names) -> identical missing-set on live and tree (23 optional)
- 2026-11-01 init.rc 2440-2520 diff live vs tree -> identical
- 2026-11-01 init.qcom.rc md5 live == tree (11b4b747...)
- 2026-11-01 du -sk tree -> 10337335 KB
