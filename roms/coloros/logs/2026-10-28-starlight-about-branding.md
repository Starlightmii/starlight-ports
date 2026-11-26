# 2026-10-28 — Starlight About branding

## Request

Replace the large ColorOS 17 banner on Settings → About device with a Starlight
banner, replace the ColorOS logo with a Starlight wordmark, and add
`Developer: starlight`. Improve the banner with more visual effects. Add the
`/home/starlight/Projects/GSV-TTS-Lite/huiyeji.gif` dancing girl. Save all files
for a future ColorOS port. Do not build a KernelSU module.

## Investigation

- Target Settings APK: `/system_ext/priv-app/Settings/Settings.apk`, package
  `com.android.settings`, activity
  `com.android.settings.Settings$MyDeviceInfoActivity`.
- About card layout: `res/layout/about_device_ota_item.xml`.
- Driver: `com.oplus.settings.widget.preference.AboutDeviceOtaUpdatePreference`.
- Resources:
  - `about_device_top_bg_normal` = `0x7f08076d`
  - `about_device_top_video_last_frame_17` = `0x7f08076f`
  - `about_device_top_video_placeholder_17` = `0x7f080777`
  - `brand_logo` = `0x7f0807fe`
  - `about_phone_already_last_version` = `0x7f15006b`
- About video:
  `/my_product/decouping_wallpaper/common/wallpaper_group/00_ColorOS15/ColorOS1506.mp4`.
- A normal RRO was rejected because Settings is OPPO-signed and has no
  `<overlayable>`; the error was:
  `Overlay ... and target ... signed with different certificates, and the
  overlay lacks <overlay android:targetName>`.
- Root `cmd overlay fabricate` works without modifying Settings. It registered
  `com.android.shell:StarlightAbout` and mapped all four drawables plus the
  string. `cmd overlay lookup` returned `Developer: starlight`.
- A bind mount of the Starlight MP4 over `ColorOS1506.mp4` inside the zygote64
  namespace replaced the animated ColorOS background. The original file was
  left untouched.

## Result

- First runtime screenshot (`screenshots/about-starlight-v1.png`) shows a dark
  blue Starlight card, the STARLIGHT wordmark, `17.0`, and
  `Developer: starlight`.
- The original ColorOS logo and version pill were replaced without touching or
  re-signing the Settings APK.
- Enhanced art adds nebula, aurora, constellation, orbital rings, flares,
  twinkling stars, drifting particles, a moving light sweep, recurring shooting
  stars, and the dancing girl on the right with a cyan aura and ground shadow.
- The dancing girl is `huiyeji.gif`: 240×254, 275 frames at 10 fps, transparent
  background. The source GIF is preserved in `assets/huiyeji.gif`; the generator
  composites every frame into the banner. The final MP4 is 27.5 s (one full GIF
  loop), 1080×1080, 30 fps, H.264, 3.9 MB.
- The animated girl is sampled at her native 10 fps and repeated three times per
  30 fps video frame. The static `background.png` uses her final frame so the
  video's freeze/fallback matches the last-frame drawable.
- A live screenshot shows the aurora, denser starfield, orb rings, Starlight
  wordmark, `17.0`, `Developer: starlight`, and the girl. Six captures at 0.6 s
  intervals confirm the video is playing (aurora drift, star twinkle, orb pulse,
  girl dance).
- The root mount namespace still exposes the original ColorOS1506.mp4
  (3,650,928 bytes, md5 `5b021706b5510682b591ec5cf0d41512`); only the zygote64
  namespace sees the Starlight MP4.

## Files

- `assets/background.png`
- `assets/logo.png`
- `assets/placeholder.png`
- `assets/ColorOS1506.mp4`
- `assets/huiyeji.gif`
- `assets/overlay.xml.in`
- `scripts/make-assets.py`
- `scripts/apply.sh`
- `scripts/remove.sh`
- `scripts/verify.sh`
- `screenshots/about-starlight-v1.png`
- `screenshots/about-starlight-pre-girl.png`
- `screenshots/about-starlight-enhanced.png`
- `screenshots/about-starlight-animation-contact.png`
- `screenshots/banner-effect-frame.png`
- `manifest.yaml`
- `README.md`

## Persistence

Runtime-only by design. Re-run `scripts/apply.sh` after reboot, or port the same
`cmd overlay fabricate` + bind-mount steps into the future ColorOS boot flow.
The 27.5 s video plays once, then Settings leaves the Starlight last frame on
screen; reopening the About page restarts it. No KSU module was created per user
request.

## v2 pass — richer animation and GitHub click

### Request

Make the banner more animated and aesthetic, add more visual detail, and make
tapping `Developer: starlight` open `https://github.com/starlightmii`. Keep the
design reusable in `Starlight Ports`, write a detailed report, and clean
temporary files.

### Click investigation

- The pill is `com.android.settings:id/update_text`, class
  `android.widget.Button`, text `Developer: starlight`, bounds
  `[306,1056][774,1176]`.
- The button is clickable but has no click listener in the no-update path.
  Tapping it does nothing; tapping the surrounding card launches
  `com.oplus.ota/com.oplus.otaui.activity.EntryActivity`.
- `OtaUpdateController.getTargetIntent()` returns
  `new Intent("com.oplus.ota.MAIN")` or
  `android.settings.SYSTEM_UPDATE_SETTINGS`; `handlePreferenceTreeClick()`
  starts that intent. Hijacking `com.oplus.ota.MAIN` would redirect the entire
  card and remove the OTA entry point.
- A layout overlay was attempted by compiling `about_device_ota_item.xml` with
  AAPT2 and a transparent `TextView` over `update_text`. Compilation succeeded,
  but `cmd overlay fabricate` does not support this layout descriptor:
  - `target="layout/about_device_ota_item"` →
    `Error: For input string: "layout"`.
  - numeric type `0x0e` / `0x0f` → `Error: For input string:
    "/data/local/tmp/starlight_layout_test/about_device_ota_item.xml"`.
  - Source inspection showed the fabricated-overlay shell supports
    `TYPE_FIRST_COLOR_INT`, `TYPE_STRING`, and `TYPE_DRAWABLE`; layout is not
    among them.
- Selected solution: a minimal accessibility helper. It listens only for
  `TYPE_VIEW_CLICKED` from `com.android.settings`, matches the Developer button
  text/class, and opens GitHub with `ACTION_VIEW`. It does not touch OTA.
- Helper package/service:
  `com.starlight.aboutlink/com.starlight.aboutlink.AboutLinkService`.
  It has no launcher activity and collects no data. `apply.sh` installs the APK
  and appends the service to `enabled_accessibility_services` without dropping
  existing services; `remove.sh` removes only this service.
- Helper built with Android build-tools r34: AAPT2, `javac`, D8, `apksigner`.
  The APK is 13 KB and signed with a local debug key.

### Art changes

- Rebuilt the static art with a glass HUD at top-left:
  `STARLIGHT // DEVELOPER`, `github.com/starlightmii`, and
  `TAP DEVELOPER TO CONNECT`, with a live status dot.
- Added a top-right telemetry chip: `SWEETIN // COS 17` /
  `STARLINK BUILD 2.0`.
- Added 650 animated stars, star streaks, stronger aurora drift, three orbiting
  satellites with trails, rotating orbital ticks, expanding pulse rings, a
  particle vortex, a HUD scan line, and girl orbital motes with a pulsing ground
  glow.
- Video is now 55.0 s, two full 275-frame GIF loops, 1080×1080, 30 fps, H.264,
  13,245,870 bytes. It blends to the static background over the final 0.5 s.
- v1.1 assets were archived under `assets/archive-v1.1/`.

### Verification

- `apply.sh` completed, Settings was force-stopped/reopened, and the v2
  screenshot shows the HUD, STARLIGHT wordmark, `17.0`, dancing girl, and
  `Developer: starlight` on the live About page.
- `verify.sh` confirmed the overlay string, all four drawables, helper package,
  accessibility service binding, and both video namespaces.
- Tapping the developer pill opened `mark.via.gp` with title
  `Starlightmii (Starlightmii) · GitHub`; screenshot
  `screenshots/about-starlight-github-link.png`.
- Six live captures at 0.8 s intervals are tiled in
  `screenshots/about-starlight-animation-contact-v2.png`.
- Root namespace still has the original 3,650,928-byte video, md5
  `5b021706b5510682b591ec5cf0d41512`; zygote64 sees the v2 video, md5
  `5fbe054c7f4fb6005f2bad9fd1f21f18`.
- No reboot was performed. Reboot persistence of the helper and overlay is still
  pending; re-run `apply.sh` after reboot.

### Files added or changed for v2

- `assets/background.png`, `assets/placeholder.png`,
  `assets/ColorOS1506.mp4`
- `assets/StarlightAboutLink.apk`
- `assets/archive-v1.1/`
- `helper/AndroidManifest.xml`
- `helper/res/values/strings.xml`
- `helper/res/xml/about_link_service.xml`
- `helper/src/com/starlight/aboutlink/AboutLinkService.java`
- `helper/build.sh`
- `scripts/make-assets.py`, `scripts/apply.sh`, `scripts/remove.sh`,
  `scripts/verify.sh`
- `screenshots/about-starlight-v2.png`
- `screenshots/about-starlight-animation-contact-v2.png`
- `screenshots/about-starlight-github-link.png`
- `manifest.yaml`, `README.md`, and the ROM-level manifest/README entries.

### Cleanup completed

- Removed `/tmp/opencode`, `helper/build`, device test uploads/dumps, the layout
  test tree, and the old test helper APK. `helper/debug.keystore` and the device
  staging directory were kept.
- Optional remaining device-only tweaks: restore `screen_off_timeout` from
  `600000` and remove the disabled `StarlightTest` overlay.
- The helper remains installed and enabled while the branding is applied; that
  is required for the GitHub link.

### Helper v1.1 rebind fix (2026-10-28 19:55-19:59)

- After a remove/apply cycle the helper appeared under
  `Bound services` and `Crashed services`, while taps did not open GitHub.
  Settings was still showing the v2 page; the overlay and video were unaffected.
- `pm install`/reinstall left the package in the stopped state, and a
  remove-then-reenable cycle could retain the stale crash entry. Manual
  accessibility off/on cleared it and the tap worked again.
- Fixed `helper/` so it matches only the click event text/description and no
  longer requests window content (`canRetrieveWindowContent=false`).
- `apply.sh` now runs `cmd package unstop`, removes/re-adds the helper from
  `enabled_accessibility_services`, and retries the secure settings for up to
  5 s. It no longer force-stops the helper (which would set the stopped state).
- `helper/build.sh` now keeps `helper/debug.keystore` across rebuilds so the
  signing key does not rotate. Helper version is 1.1 (versionCode 2).
- Final verification after `remove.sh` + `apply.sh`: settings show the helper
  enabled, `Bound services` contains Starlight About Link, `Crashed services` is
  empty, and tapping `Developer: starlight` opened GitHub
  (`mark.via.gp`, Starlightmii profile).
- Final helper APK sha256:
  `3801ca6940bff9115842a371423f9d22226545fa338a7866ee4caa716d40a8f0`.
- Reboot persistence is still pending; no reboot was performed.
