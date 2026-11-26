# about-github-button-fix-v4

## State
task: about-github-button-fix-v4
status: done
last_verified: 2026-11-03 20:50 — `idmap2 create --ignore-overlayable` rc=0,
  dump `0x7f1800d4 -> 0x7e010000 (xml/device_info)`; overlay APK sha256
  `b9ac7e8b…b87e8b`; Settings.apk md5 `ae1083f9…06c3a` unchanged; fixes #1-#7
  and fix A hashes unchanged; exactly 3 tree paths newer than task start;
  live `/data/resource-cache/product@overlay@SettingsResCommon_Sys.apk@idmap`
  proves boot-time static idmap creation without `<overlayable>`; manifest.yaml
  entry validated (fixes=10); `build.sh` rebuild byte-identical.
next_step: V4 repack (`system` from V3, `system_ext` from V2), then boot/DSU
  test: Settings -> About device -> tap `developer: starlight ⭐` -> GitHub.

## Log
- 2026-11-03 20:36 replaced `AboutDeviceOtaUpdatePreference` (key
  `key_ota_update`) with `SettingsSimpleJumpPreference` key
  `starlight_developer_github`, title `developer: starlight ⭐`, intent
  `ACTION_VIEW https://github.com/starlightmii` in the overlay `device_info.xml`.
- 2026-11-03 20:36 `aapt2 compile` + `aapt2 link` rc=0.
- 2026-11-03 20:39 signed with `overlay.jks` (CN=Starlight Overlay), zipalign
  `-c -p 4` rc=0.
- 2026-11-03 20:40 backup to
  `/data/DNA/v2_work/settings-github-v4-backup-2026-11-03/`.
- 2026-11-03 20:40 pushed overlay to
  `/data/DNA/DNA_V2_FINAL/system_ext/overlay/StarlightAboutOverlay.apk`,
  0644 root:root, `vendor_overlay_file`; appended 1 line to each system_ext
  config; `diff -u` shows only those lines.
- 2026-11-03 20:43 `idmap2 create --ignore-overlayable` rc=0; dump maps
  `xml/device_info`.
- 2026-11-03 20:44 final APK sha256 `b9ac7e8b4d6cf297b6d02518945c9f956ce7a0156166f34e5163d137d9b87e8b`,
  md5 `831cf7a79b998ba0bc5dc3b14e89b3f5`.
- 2026-11-03 20:45 log written:
  `roms/coloros/logs/2026-11-03-about-github-button-fix-v4.md`.
- 2026-11-03 20:48 reusable fix folder
  `roms/coloros/fixes/about-github-link/` (src + build.sh + manifest + README);
  `build.sh` rebuild -> sha256 identical `b9ac7e8b…b87e8b`.
- 2026-11-03 20:50 `roms/coloros/manifest.yaml` entry `about-github-link`
  (YAML validated, fixes=10).
