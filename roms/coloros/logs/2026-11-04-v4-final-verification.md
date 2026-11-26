# 2026-11-04 — V4 final comprehensive verification (read-only)

## State
task: 2026-11-04-v4-final-verification
status: done — all V4 tree fixes verified present; no device file modified
device: dd89fda1 (sweetin), adb root uid=0, context u:r:su:s0
trees: /data/DNA/DNA_V3_MERGED (system merged) + /data/DNA/DNA_V2_FINAL
       (vendor/system_ext/product/odm/my_stock source)
last_verified: 2026-11-04 — every check below re-run on device; only host temp
  pulls under /tmp/opencode/v4verify (APKs) for aapt2/idmap2 re-checks.
next_step: V4 repack (system from V3 tree; system_ext/product/vendor/odm from
  V2 tree) — the images in V3_MERGED/images are still the 2026-11-03 12:2x V3
  set and contain none of the V4 fixes.

## Verdict summary
| Fix | Status | Artifact / evidence |
|---|---|---|
| #1 screenhole | VERIFIED | V3 my_product/build.prop line 83 `507,40:573,123`; md5 ebd777d6; diff vs V2 = 1 line |
| #2 DMS HAL | VERIFIED | dms-hal-2-0.rc 787 B md5 9684a491; service+interface+boot trigger; HAL ELF 11752 B; old rc has no service block |
| #3 AssistantScreen | VERIFIED | APK md5 d1c21cb8, package com.coloros.assistantscreen; cts sh 30671382 / rc e3f09cfa, boot trigger, both flags |
| #4 Sogou | VERIFIED (core) | no SogouInput dir/string in V3 my_product; V3 forceota 61 lines md5 ed31dc39 (line removed). Generic "sogou/sohu" refs remain in 6 unrelated files |
| #5 camera/logtrial | VERIFIED | 4 dirs GONE; CameraExtensionsProxy sha256 37cf74dc; /oem GCam sha256 772b6d67 |
| #7 VINTF | VERIFIED | cm.device 38b3923a (365 HAL, 8 sepolicy incl 30.0, no perf2/cwb/ILocAidlGnss); vendor cm f18c0c85 (no vendor-ndk 30 / schedsvc) |
| A rename | VERIFIED | all display ids "Starlight build"; about sh 76bead3b / rc 59c51a22 |
| B GitHub | VERIFIED | About overlay 831cf7a7; title/URL/key; idmap2 0x7f1800d4 -> 0x7e010000 |
| C system updates | VERIFIED | 4 packages GONE; Settings overlay b5c95b48; bool false; 3 nodes hidden; pref_software_update 0 |
| D gestures | VERIFIED | OplusGestureUI GONE; gesture_settings 0 in both dashboards; 5 screen-off rows gone; idmap2 5 mappings |
| E kept | VERIFIED | perf 4adabb5e/e7b0b10c, cts, about, 3 overlays all present |
| torch removal | VERIFIED | 6 paths GONE; no starlight*torch files; V3 configs 0 refs |
| config cleanliness | 4 leftovers | V2 vendor_fs_config:3619-3620 + vendor_file_contexts:3624-3625 (known) |

## Evidence (exact)
- #1 `grep -n screenhole` -> `83:...=507,40:573,123`; 184 lines / 7644 B; md5
  ebd777d60d4b73b8ea78799e7b12df3b; V2 copy md5 910d5ad1... untouched;
  `diff -u V2 V3` -> exactly line 83 old 679,40:762,123 -> new 507,40:573,123.
- #2 `service dms-hal-2-0 /vendor/bin/hw/vendor.dolby.hardware.dms@2.0-service`
  L9; `interface vendor.dolby.hardware.dms@2.0::IDms default` L13;
  `on property:sys.boot_completed=1` L15; `start dms-hal-2-0` L16. Old rc body now
  only comment + `on post-fs-data mkdir /data/vendor/dolby`. Only one dms/dolby
  service declaration in vendor/etc/init. Binary is ELF arm64, 11752 B; fs_config
  L193 pins 0755, file_contexts L193 hal_dms_default_exec. New rc config lines:
  vendor_fs_config:3623, vendor_file_contexts:3628.
- #3 APK 98,044,642 B md5 d1c21cb8...; `aapt2 dump badging` -> package
  com.coloros.assistantscreen v17.0.48; vdex md5 92c8ebc3...; cts rc runs
  `starlight-cts` at sys.boot_completed=1; script sets assist_screenshot_enabled
  and assist_structure_enabled (marker /data/system/starlight-cts.flags).
- #4 `find .../my_product -iname '*sogou*'` -> 0; `grep -rIl -i SogouInput` -> 0.
  V3 forceota 61 lines / 2695 B / ed31dc39... (line 56 removed). V2 source copy
  still 62 lines / bae56e90 with line 56 (by design, V2 my_product is not packed).
  Residual text refs (not the IME app): refresh_rate_config.xml (com.sogou.novel,
  com.sohu.sohuvideo, com.sohu.newsclient, com.sogou.translator,
  sogou.mobile.explorer), vibrator/effect_waveform.xml (desc only),
  vibrator_customized_etc.json:25 com.sohu.inputmethod.sogouoem,
  inputmethod_duration_map.xml:3 com.sohu.inputmethod.sogou,
  media/theme/allApps.xml:214 inputmethod_sogou icon,
  display_brightness_app_list.xml (sogou.novel, sogou.map).
  V2 my_product/app/SogouInput_U_Product still exists (99,660,355 B).
- #5 all four dirs GONE (V3 my_product/app/OplusCamera; V2 system_ext/app/
  OplusCommercialEngineerCamera, OplusCommercialEngineerMode, LogTrialCommercial);
  no stray *Camera*/*LogTrial* dirs. CameraExtensionsProxy 164,063 B md5
  f360c7ea... sha256 37cf74dc..., package com.android.cameraextensions v37.
  Live /oem/app/GCamera/GCamera.apk sha256 772b6d67... (unchanged).
- #7 V3+V2 device matrix same inode/md5 38b3923a..., 89,745 B, 365 <hal>,
  sepolicy 30.0..202604 (8 entries); `grep -c perf2|cwb|ILocAidlGnss` -> 0/0/0.
  Remaining IPerf is vendor.qti.hardware.perf (HIDL 2.0-3) and IPerformance is
  vendor.oplus.hardware.performance, both different HALs. Vendor matrix 2,448 B
  md5 f18c0c85..., no vendor-ndk, no schedulerservice, system-sdk 30 kept.
- A display ids: V3 my_manifest 6d000c1f (5,675 B), V3 system/system 95928780
  (11,865 B), V2 product 1dd397b4, V2 odm 6df555f2; V2 my_manifest/system same
  inodes/md5 as V3. `grep -F "Starlight test"` -> none. Note: 19 x
  `Starlight-test` remain in 10 build.prop fingerprints (hyphen, pre-existing,
  out of scope of the display-id rename). about sh/rc 1010 B/551 B, md5
  76bead3b/59c51a22, `sh -n` rc=0.
- B About overlay 12,701 B md5 831cf7a7... package
  com.starlight.overlay.settingsabout, target com.android.settings, isStatic=true,
  priority 10; aapt2: title "developer: starlight *", key
  starlight_developer_github, intent data https://github.com/starlightmii,
  key_ota_update count 0. `idmap2 create --ignore-overlayable` rc=0 ->
  0x7f1800d4 -> 0x7e010000 (xml/device_info). Settings.apk md5 ae1083f9...
- C 4 dirs GONE (V2 system_ext/app/OTA, SystemAppUpdateService, SAUHelper; V3
  my_stock/priv-app/Cota; V2 Cota alias GONE). Settings overlay 17,052 B md5
  b5c95b48..., pkg com.starlight.overlay.settingsupdates, target
  com.android.settings, isStatic, priority 15, uses-sdk 34. aapt2 resources:
  bool/config_show_system_update_settings=false; 3 dashboard nodes carry
  isPreferenceVisible=false + searchable=false; overlay
  system_settings_preference has pref_software_update count 0 (target 1).
- D OplusGestureUI GONE. Overlay dashboard XMLs: gesture_settings count 0 (both
  target files had 1). gestures.xml keeps SystemNavigation, OneHanded,
  DoubleTapScreen, Pickup, PowerMenu; the 5 screen-off rows
  (swipe_down_fingerprint, double_tap_power, double_twist, tap_screen,
  prevent_ringing) are absent. idmap2 maps bool + gestures + 3 xml:
  0x7f050074, 0x7f180110, 0x7f180250, 0x7f180251, 0x7f180257.
- E perf 2,705 B 0755 md5 4adabb5e... / rc 366 B md5 e7b0b10c...; cts, about
  as above; overlays Anim 8dbe0b27..., About 831cf7a7..., Settings b5c95b48...
  Anim overlay valid RRO (com.starlight.overlay.anim, target
  com.android.providers.settings, static; fraction 0.5 x2).
- torch: all 6 paths GONE (V3+V2 StarlightTorch dirs & permission XML; V2
  vendor bin/rc); `find -iname '*starlight*torch*'` -> none. Configs: V3 0 refs;
  V2 exactly 4 (vendor_fs_config:3619-3620, vendor_file_contexts:3624-3625).
  Other starlight lines intact (vendor_fs_config 3621-3622 perf, 3624-3625 cts,
  3626-3627 about; vendor_file_contexts 3626-3627/3629-3630/3631-3632;
  system_ext_fs_config 3999-4001, system_ext_file_contexts 4000-4002). Only other
  text mention is the comment in dms-hal-2-0.rc:7. Host repo manifest.yaml:304-321
  still documents torch-variable (docs only).
- config line counts/md5 after torch cleanup: V3 11708 / 7f206742..., 11713 /
  b4ca8f70...; V2 4510 / 83418937..., 4516 / 036ceb46...
- No tree file newer than 2026-11-04 08:15; no *.orig/*.before/*.v4tmp leftovers.

## Notes / risks
- V3_MERGED/images/*.img are dated 2026-11-03 12:23-12:25, before every V4 tree
  edit (earliest 17:51). No V4 image set exists; fixes are tree-only.
- V2 my_product still has SogouInput_U_Product and the forceota line; the V4
  build takes system from V3 (merged), so it is inert, but do not build system
  from V2.
- 4 stale torch lines remain in V2 vendor configs (known leftover, not edited).
- Fix A display ids are correct; fingerprint fields still say "Starlight-test".

## Log
- 2026-11-04 started; device + both trees present.
- #1 line/diff/md5 OK; #2 rc/binary/dup OK; #3 APK+cts OK; #4 dir/line OK,
  generic grep caveat found; #5 dirs/keep-list OK; #7 matrix OK.
- A/B/C/D/E hashes OK; aapt2 + idmap2 re-checked on host pulls.
- torch paths gone; 4 V2 config leftovers confirmed; other starlight lines intact.
- wrote this report; no device write, no image write, no reboot/flash.
