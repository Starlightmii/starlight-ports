# Starlight ColorUI 17 — deep audit + fix pass (2026-11-27)

## State
task: 2026-11-27-colorui-deep-audit
status: in_progress
last_verified: >
  Device dd89fda1 online as root (ksu). Repo and live ctl.sh hash matched
  c96e9b03… before edit. `ctl.sh apply` no longer creates reboot_needed:
  removed file, ran apply, status reboot_needed=0. Theme APKs are static
  overlays; live /product/overlay is material while config says v1, proving
  theme changes need reboot. ROG boot zip added to assets (9,524,276 B,
  desc `1080 2340 30 / c 1 0 part0 / p 0 0 part1`).
next_step: >
  Run per-theme reboot/screenshot verification (material, normal, v1,
  v1_setting, v1_systemui, v2, base), then restore v1 + redminote.

## Findings
- `apply_bootanim()` called `need_reboot` on every boot-time apply; service.sh
  calls `ctl.sh apply` twice per boot. That recreated the badge after
  post-fs-data.sh removed it. Removed the call; explicit theme/bootanim/feature
  commands still set it.
- webroot mock also set reboot_needed on `apply`; removed that too.
- Theme sets are intentional partial sets. Static overlay package names:
  Launcher/SystemUI/Setting/BannerSet/BatteryColors/Battery/Notificationmanager/
  PhoneManager. No set contains two APKs with the same package name.
- Module system/product/overlay has v1 set; live /product/overlay still has
  material Setting/SystemUI/Launcher from the boot snapshot.
- ROG zip has no audio entries. Added as `assets/bootanimation/rog/` with the
  same zip copied to bootanimation.zip and rbootanimation.zip.
- `package.sh` seeds only oneplus as the shipped fallback; post-fs-data/apply
  sync the selected variant into both module paths.

## Log
- 2026-11-27 read goal.md, prior state, ctl.sh, service.sh, post-fs-data.sh,
  package.sh, app.js status/theme/boot sections, manifest/README.
- 2026-11-27 `adb shell id` -> uid=0(root) context=u:r:ksu:s0.
- 2026-11-27 edited ctl.sh: removed need_reboot from apply_bootanim.
- 2026-11-27 edited webroot/app.js: mock no longer flags reboot on apply; added
  ROG to BOOTS.
- 2026-11-27 pushed ctl.sh + app.js live; `ctl.sh apply`; status
  reboot_needed=0; /data/adb/starlight_colorui/reboot_needed absent.
- 2026-11-27 added assets/bootanimation/rog/{bootanimation,rbootanimation}.zip
  from /home/starlight/Downloads/bootanimation.zip (9,524,276 B each).
- 2026-11-27 decoded theme manifests: all `android:isStatic="true"`.
  BannerSet/Setting -> com.android.settings.overlay; BatteryColors/SystemUI ->
  com.android.systemui.overlay; Launcher -> com.android.launcher.overlay;
  Battery -> com.oplus.battery.overlay; Notificationmanager ->
  com.oplus.notificationmanager.overlay; PhoneManager ->
  com.coloros.phonemanager.overlay.
