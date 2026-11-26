# STATE — about + screen fixes (2026-11-04)

## State
task: about-screen-fixes-2026-11-04
status: built-verified; tree apply + boot test pending
last_verified:
  - live V4: `wm density` 440; `ro.sf.lcd_density` 440;
    `vendor.display.lcd_density` 480; `ro.oplus.density.fhd_default` 440
  - live display: 1080x2400 @120, cutout Rect(507,0-573,93),
    RoundedCorners radius 132; `isHoleCenter=true`, padding 65/65
  - live `/my_product/build.prop:83` already
    `ro.oplus.display.screenhole.positon=507,40:573,123`
  - built overlay sha256 44cacff5... (934662 B), helper 9177eace... (12767 B)
  - device `idmap2 create --ignore-overlayable` -> 6 mappings, includes
    0x7f1800d4 -> 0x7e030000 (xml/device_info) and 0x7f15006b -> 0x7e020000
  - stock vs overlay `device_info` keys: 35 vs 35, only key_ota_update ->
    starlight_about_banner
  - fake-tree apply: screenhole 679 -> 507; early_boot 1080 branch 480 -> 440;
    other 480 (msm8996 case) untouched
next_step: mount /data/DNA/DNA_V3_MERGED + DNA_V2_FINAL, run
  roms/coloros/fixes/starlight-about-banner/scripts/apply-to-trees.sh, repack
  system.img (+vendor if density patch kept), sideload, boot, run
  scripts/verify-on-device.sh

## Log
- 2026-11-04 11:20 read V3 diagnosis, branding fix, V4 about logs
- 2026-11-04 11:21 pulled live StarlightAboutOverlay, StarlightSettingsOverlay,
  vendor/system build.prop, Settings.apk, framework-res.apk, SystemUI.apk
- 2026-11-04 11:23 confirmed trees unreachable on device (only /data/DNA/v2_work)
- 2026-11-04 11:24 found vendor.display.lcd_density set by
  /vendor/bin/init.qcom.early_boot.sh (1080 width -> 480); init.qcom.rc copies it
  into ro.sf.lcd_density
- 2026-11-04 15:40 created fixes/starlight-about-banner; full stock
  device_info.xml + private banner key; branding drawables; string override
- 2026-11-04 15:45 rebuilt helper v3 (case-insensitive match + BootReceiver +
  WRITE_SECURE_SETTINGS)
- 2026-11-04 15:47 build.sh -> overlay 934662 B, helper 12767 B; apksigner +
  zipalign OK
- 2026-11-04 15:48 key parity 35/35; only banner key changed
- 2026-11-04 15:49 device idmap2 maps all 6 resources into Settings.apk
- 2026-11-04 15:50 pulled SystemUI; confirmed `sys.oplus.roundcorners` only
  selects optional corner-drawable suffix; radius is HWC 132
- 2026-11-04 15:52 confirmed V4 status-bar hole fix already live:
  screenhole 507, isHoleCenter true, padding 65/65
- 2026-11-04 15:55 wrote apply-to-trees.sh + verify-on-device.sh; fake-tree
  dry run passed (idempotent: only the 1080 branch)
- 2026-11-04 16:00 wrote logs/2026-11-04-about-screen-fixes.md; updated
  roms/coloros/manifest.yaml (new entry, old superseded)
