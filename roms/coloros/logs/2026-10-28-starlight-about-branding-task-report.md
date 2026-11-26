# Task Report — Starlight About Branding v2 + Helper v1.1

Status: **accepted / runtime-applied**
Date: 2026-10-28
Device: Xiaomi Redmi Note 10 Pro (sweetin), ColorOS 17 / Android 17
Target: `com.android.settings` → About device

## Result

- v2 animated Starlight banner is live: HUD, STARLIGHT wordmark, `17.0`, dancing
  girl, GitHub telemetry, stars, orbit, pulse rings, and scan line.
- `Version up to date` is replaced by `Developer: starlight`.
- Tapping `Developer: starlight` opens `https://github.com/starlightmii` in Via.
- User confirmed the banner looks good and the button opens GitHub.
- No reboot was performed. Reapply after reboot.

## What Was Created

- `assets/background.png` — v2 static/last-frame banner.
- `assets/placeholder.png` — 328×328 video placeholder.
- `assets/ColorOS1506.mp4` — 55 s, 1080×1080, 30 fps, two GIF loops.
- `assets/StarlightAboutLink.apk` — signed helper v1.1, versionCode 2.
- `assets/archive-v1.1/` — archived v1.1 assets.
- `helper/` — helper source, manifest, service config, build script, stable local
  debug keystore.
- `scripts/make-assets.py` — deterministic v2 art/video generator.
- `scripts/apply.sh` — overlay, helper, video bind.
- `scripts/remove.sh` — overlay/helper disable and unmount.
- `scripts/verify.sh` — read-only verification.
- `screenshots/about-starlight-v2.png` — live v2 page.
- `screenshots/about-starlight-animation-contact-v2.png` — six-frame animation.
- `screenshots/about-starlight-github-link.png` — GitHub destination.
- `manifest.yaml`, `README.md`, ROM-level manifest/README/log entries.

## Tests Passed

- `cmd overlay lookup com.android.settings string/about_phone_already_last_version`
  → `Developer: starlight`.
- Overlay lookup resolved all four drawables to the StarlightAbout FRRO.
- `verify.sh` confirmed the overlay, helper package/service, and both video
  namespaces.
- Root namespace original video unchanged:
  `3,650,928` bytes, md5 `5b021706b5510682b591ec5cf0d41512`.
- zygote64 namespace sees v2 video md5
  `5fbe054c7f4fb6005f2bad9fd1f21f18`.
- Helper v1.1 bound with `TYPE_VIEW_CLICKED`; `Crashed services` empty.
- `remove.sh` → `apply.sh` cycle rebinds the helper and the tap still opens
  GitHub.
- Final helper APK sha256:
  `3801ca6940bff9115842a371423f9d22226545fa338a7866ee4caa716d40a8f0`.

## Helper Fix

- `apply.sh` now runs `cmd package unstop`, removes/re-adds the service when
  already enabled, and retries the secure setting for up to 5 s.
- No longer force-stops the helper.
- Helper matches click event text/description only; no window-content access.
- `helper/debug.keystore` is kept across rebuilds so the signing key does not
  rotate. Do not commit the keystore.

## Reapply After Reboot

```sh
su -c 'sh /data/local/tmp/starlight-about-branding/scripts/apply.sh'
```

Device stage `/data/local/tmp/starlight-about-branding` is intentionally kept.

## Cleanup

- Removed host temp tree `/tmp/opencode`.
- Removed host helper build intermediates `helper/build`; the signed APK remains
  in `assets/` and `helper/debug.keystore` was preserved.
- Removed device temp uploads (`/sdcard/Download/StarlightAboutLink.new.apk`,
  `/sdcard/Download/apply.new.sh`), test dumps (`/sdcard/dialog.png`,
  `/sdcard/check.xml`), `/data/local/tmp/starlight_layout_test`, and the old
  `/data/local/tmp/starlight-about-link.apk`.
- Kept `/data/local/tmp/starlight-about-branding` so `apply.sh` can be rerun
  after reboot.

## Remaining

- Reboot persistence is untested.
- IMS v1.3 work is a separate workstream and is unaffected by this task.
