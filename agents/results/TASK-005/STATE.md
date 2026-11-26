# TASK-005 — Vendor and ODM patch (device dd89fda1, tree /data/DNA/DNA_V2_FINAL)

## State
task: TASK-005
status: done
last_verified: 2026-11-01 20:18 IST — vendor prop files nfc=0 (4/4), odm prop files nfc=0 (3/3), odm = 109 files == v1 ODM file set, vendor keys 9,9 / 440 / api30 / abilist x3 / EEA fp all present, tree du 10,238,434 KB, uptime 18:22 continuous (no reboot).
next_step: TASK-007 rebuild/pack from these dirs; exclude nothing — vendor/odm prop trees are now clean. Optional: decide whether to also strip `group nfc system` from odm esepowermanager rc (out of TASK-005 scope).

## Acceptance results
| # | criterion | result |
|---|---|---|
| 1 | ro.telephony.default_network = 9,9 | PASS — vendor/build.prop:99 `=9,9` (was already 9,9 from TASK-004; .bak still shows donor 22,22). Before 9,9 → after 9,9, no edit needed. |
| 2 | 3 NFC props removed from vendor | PASS — vendor prop files all 0. 3 lines removed from `vendor/build.prop.bak` (271 comment, 272 `ro.nfc.port=I2C`, 616 `ro.vendor.nfc.repair=1`); active `vendor/build.prop` already had them removed by TASK-004. |
| 3 | density 440, api 30, abilists kept | PASS — 619 `ro.sf.lcd_density=440`; 3 `ro.product.first_api_level=30`; 5–7 `ro.vendor.product.cpu.abilist{,32,64}`. |
| 4 | EEA fingerprint | PASS — 385 `ro.vendor.build.fingerprint=Redmi/sweet_eea/sweet:13/RKQ1.210614.002/V14.0.5.0.TKFEUSF:user/release-keys`. |
| 5 | v1 ODM 109 files, no NFC/5G props | PASS — 109 files, file set identical to `/data/DNA/DNA_DNA_WORKING_COS_17_SEP/odm`; prop files 0 hits for nfc/5g/nr_mode. |

## Edits made (3)
1. `vendor/build.prop.bak` — deleted 3 NFC lines (comment + ro.nfc.port + ro.vendor.nfc.repair). 20749 → 20686 B.
2. `odm/etc/build.prop.bak` — deleted 11 NFC prop lines (ro.oplus.camera.facing.front.need.disable.nfc,
   ro.oplus.nfc.support.tee, .frequency.support, .current.support, .support.encryption_card,
   .smart_switch_card, ro.camera.notify_nfc, .ccc_bmw_hmi_support, .feature_disable_tag_notify,
   .tap_to_share_with_ios, .tap_to_share_v2). 5459 → 5053 B.
3. `odm/etc/build.prop.task004.bak` — moved OUT of the tree (TASK-004 artifact, not part of v1 ODM)
   to `/data/DNA/v2_work/task005-odm-removed/` (md5 e28a3e5d9b351946e4080fe09a56a8a8). 110 → 109 files.

Active `vendor/build.prop` (md5 a3145380…) and `odm/etc/build.prop` (md5 56a5b919…) were NOT modified — byte-identical to host backup.

## Non-prop NFC mentions left in place (by design)
- vendor: init.qcom.rc (`service nqnfcinfo`, `group nfc`), init.target.rc (`mkdir /data/vendor/nfc`),
  init.sweet.rc (`service vendor.nfc_hal_service ... android.hardware.nfc@1.2-service`),
  hostapd_default.conf (comments), cit_param_config.json (`home_nfc_check_test`),
  selinux contexts/cil, acdbdata qwsp. None are property assignments.
- odm: `etc/init/vendor.qti.esepowermanager@1.1-service.rc:16 group nfc system` — note `odm/etc/group`
  has no `nfc` group, so this service would fail to start anyway; sweet has no eSE/NFC hardware.
- Binary hits in vendor/odm `.so`/`.bin` (secure_element, sn100u/sn220u fw, pnscr2) — not props.

## Backups
- Host: `/home/starlight/.cache/work/task005/` — 6 files, md5-verified against device before edit.
- Host record: `agents/results/TASK-005/before/` (4 pre-edit props) + `after/` (2 edited .bak).
- Device: `/data/DNA/v2_work/task005-odm-removed/build.prop.task004.bak`;
  `/data/local/tmp/task005/` (staged new .bak bodies).

## Log
- 20:15 adb devices -> dd89fda1 device
- 20:16 grep vendor/build.prop -> 9,9 / 440 / api30 / abilist x3 / EEA fp already correct
- 20:16 find odm -> 110; WORKING odm -> 109; comm diff -> only `etc/build.prop.task004.bak`
- 20:17 host-backup 6 prop files, md5 all match
- 20:17 sanitized vendor/build.prop.bak (3 lines) + odm/etc/build.prop.bak (11 lines) via tmp+cat (label/inode preserved)
- 20:17 moved odm task004.bak to /data/DNA/v2_work/task005-odm-removed/ -> odm 109, file set == v1
- 20:18 full verify: prop nfc 0/0, odm 109, du 10,238,434 KB, uptime 18:22
- 20:18 adb transport dropped briefly -> kill-server/start-server recovered, NO reboot (uptime continuous)
