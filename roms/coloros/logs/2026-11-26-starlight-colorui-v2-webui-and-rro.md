# Starlight ColorUI 17 v2.0 — glass WebUI + RRO video switching (2026-11-26)

## Objective
Unify theme/wallpaper/boot controls in one KernelSU module with a polished WebUI,
Starlight-branded About page and runtime hold-video switching, without touching
Play Integrity.

## Key findings
- `cmd overlay fabricate` with **file** resources (raw/drawable) is broken on this
  ColorOS 17 / SDK 37 ROM: `SecurityException: commit failed` and
  `DeadObjectException: Transaction failed on small parcel`. String-only
  fabricated overlays still work. The About-helper `apply.sh` also fails here.
- Prebuilt RROs in the module's `system/product/overlay` register correctly **if
  their SELinux context is `u:object_r:system_file:s0`**. Files pushed with adb
  into the mounted path inherit `adb_data_file:s0` and are silently skipped by
  PackageManager; a normal zip install sets the right context.
- Static RROs (`android:isStatic="true"`) register as **immutable**
  (`mIsMutable=false`); `cmd overlay enable/disable` fails with the same
  `SecurityException: commit failed`. Non-static RROs (`isStatic=false`) register
  as mutable and can be toggled at runtime — this is the chosen design.
- A separate RRO-only test module triggered Mountify anti-bootloop. Integrating
  RROs into the main module is safe. Recovery used `ksud module enable mountify`.
- Nova WebUI JS bridge confirmed from decompiled `cq6.java`: `ksu.exec(cmd)`
  returns stdout synchronously; `ksu.moduleInfo()` returns JSON with
  `moduleDir`; `ksu.toast()` and a file chooser are available. The earlier
  "webroot is static only" claim was wrong.

## Implementation
- Four prebuilt non-static RROs built with `rro/build.sh` (aapt2 + apksigner):
  - `com.starlight.overlay.about` — About drawables + `about_phone_already_last_version`
    = "Developer: starlight" (priority via scan order; mutable).
  - `com.starlight.hold.stock|starlight|galaxy` — each overrides
    `res/raw/about_device_easter_egg_video.mp4`.
- `ctl.sh` is the single backend; `action.sh` and `switch.sh` delegate to it.
  Commands: status, theme, wallpaper, hold, about, bootanim, banner, feature,
  import, apply, reboot, logs.
- Persistent config at `/data/adb/starlight_colorui/config.conf` survives updates.
- `post-fs-data.sh` binds the saved wallpaper to
  `/my_product/decouping_wallpaper/common/wallpaper_group/00_ColorOS15/ColorOS1506.mp4`
  and clears the reboot flag; `service.sh` re-applies RRO states at boot.
- Glass WebUI in `webroot/` (index.html, style.css, app.js) with 7 tabs,
  responsive cards, toggles, reboot badge, mock browser mode and chunked-base64
  gallery import. Banner and hero regenerated as Starlight cosmic branding.
- Triple-tap/accessibility helper skipped by user request; glass UI owns banner
  video changes.

## Verification (on device, ColorOS 17 / CPH2573)
- v2.0 zip installed via `ksud module install`; reboot completed normally.
- Module enabled; overlays registered as mutable:
  `[x] com.starlight.overlay.about`, `[x] com.starlight.hold.starlight`,
  `[ ] com.starlight.hold.stock`, `[ ] com.starlight.hold.galaxy`.
- `ctl.sh status` reports saved config; `service.sh` log shows
  "Applied saved configuration" at boot.
- `ctl.sh hold starlight|stock|theme|galaxy` enables/disables the right RRO at
  runtime with no reboot (verified via `cmd overlay list`).
- `ctl.sh about 0|1` toggles the About RRO at runtime.
- `ctl.sh wallpaper starlight` rebinds the open video; size changed from
  27,458,098 to 13,245,870 bytes.
- WebUI HTML/CSS/JS syntax checked (`node --check`) and rendered in headless
  Firefox mock mode (dashboard, cards, status grid all visible).
- Keybox/boot state/appcompat untouched; no fastboot used; Play Integrity
  STRONG expected unchanged.

## Artifact
`roms/coloros/fixes/starlight-colorui-unified/release/Starlight-ColorUI-Unified-v2.0.zip`
size 562,498,948 bytes, SHA-256
`ddfa6b26e46e8e364320c9839b19304e5d91a4618cac634f59171ae53d5ca173`.

## Remaining
- Open the WebUI from the KernelSU manager once to confirm the `ksu` bridge on
  the actual device (activity is not externally exported, so CLI launch is not
  possible). Confirm hold-video playback visually in About.
- "Boot logo" vs bootanimation meaning still unresolved; assumed bootanimation,
  no logo-partition flashing.
- Arbitrary user hold video still needs a rebuilt RRO; built-in choices only for
  now.
