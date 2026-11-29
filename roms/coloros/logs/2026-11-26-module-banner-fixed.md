# Starlight ColorUI 17 v2.0 — module-banner change feature removed (2026-11-26)

User request: remove the ability to change the **module's own banner** in the
KernelSU / Nova modules list. Keep exactly one fixed banner (the Starlight
`banner.png` used last time). This does NOT remove the About-page live banner
video feature.

## Changes
- `ctl.sh`: removed the `banner PATH` command, removed `banner` from config
  bootstrap/migration, status now reports `banner=fixed`. `import` no longer
  routes image files to banner. Help text updated.
- `customize.sh`: removed banner config/backup entries; install message now
  says the banner is fixed.
- `webroot/app.js`: removed the Module banner import panel and all banner
  import code paths; `importKind` is always `wallpaper`; status shows
  `Module banner: Fixed`; file chooser accepts videos only. Import directory
  changed from `/sdcard/Starlight/import` to `/data/local/tmp/Starlight/import`
  (sdcard is not mounted on this device).
- `README.md` / `manifest.yaml`: documented fixed banner and removed banner
  commands.
- `banner.png` unchanged (236,066 B Starlight cosmic banner).

## Verification
- `sh -n` passes on all shell scripts; `node --check webroot/app.js` passes.
- Repackaged zip: `release/Starlight-ColorUI-Unified-v2.0.zip`,
  size 562,505,666 bytes, SHA-256
  `866c8a76521f67054de055ae59bebb3f64a54efb3ad7260e1d11f12036544790`.
- ADB was not attached during this change, so on-device install/visual check
  is pending. No fastboot used.
