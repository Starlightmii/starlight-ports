# Starlight Camera v2.0 — Tensei port

Signed LMC 8.4 R17 APK (`com.google.android.GoogleCameraLMCR17`) with the real
Tensei upscale pipeline, a working auto-upscale trigger, and a circular star
button.

## What changed

- **Tensei is not AI.** The donor APK has no model and no ML runtime. Its
  pipeline is Canvas `FILTER_BITMAP_FLAG` resampling + saturation/contrast 1.15
  + RenderScript cross-kernel `[0,-1,0,-1,5,-1,0,-1,0]` + JPEG q100. See
  `agents/results/lmc84-upscale-v2/TENSEI_ANALYSIS.md`.
- **Auto-upscale fixed.** The old code only ran when the filename contained
  `_Starlight`; normal captures never did. v2.0 runs after every capture when
  `pref_starlight_upscale_key` is on.
- **New circular button.** 56x56 star button under RES. Tap toggles auto
  ON/OFF; hold processes the latest photo. Hidden in video.
- **Better pipeline.** Multi-step 2x resampling, exact Tensei color matrix,
  edge-gated unsharp, 96-row bands, JPEG q98, EXIF orientation, atomic rename,
  MediaScanner.
- **Config tuned for sweetin.** OIS off, 4K60 off, 4K30 video, 30x zoom,
  108MP picture size. See `files/Starlight_Master.xml`.

## Files

| File | Purpose |
|---|---|
| `files/Starlight_Master.xml` | improved config (5 key changes) |
| `manifest.yaml` | full change/verification record |
| `../../agents/results/lmc84-upscale-v2/artifacts/Starlight-Camera-v2.0.apk` | signed APK |
| `../../agents/results/lmc84-upscale-v2/artifacts/SHA256SUMS` | checksums |
| `../../agents/results/lmc84-upscale-v2/src/` | provider + SR source |
| `../../agents/results/lmc84-upscale-v2/TENSEI_ANALYSIS.md` | reverse-engineering evidence |

## Install

The APK is signed with a new key (`CN=Starlight Ports`), not the old
`CN=Test` key. `adb install -r` will fail with
`INSTALL_FAILED_UPDATE_INCOMPATIBLE`. Use a fresh install:

```bash
adb uninstall com.google.android.GoogleCameraLMCR17
adb install agents/results/lmc84-upscale-v2/artifacts/Starlight-Camera-v2.0.apk
```

This loses app settings. Re-import `files/Starlight_Master.xml` after install.
If the original `CN=Test` private key is available, re-sign the APK with it and
`adb install -r` works without uninstalling.

## Verify

```bash
sha256sum -c agents/results/lmc84-upscale-v2/artifacts/SHA256SUMS
adb shell dumpsys package com.google.android.GoogleCameraLMCR17 | grep versionName
# capture a photo with the star ON, then:
adb shell ls /sdcard/DCIM/Camera/Upscaled_*.jpg
adb logcat -d | grep -E 'StarlightSR|StarlightProvider'
```

Expected log: `StarlightSR: done Upscaled_... 4242x5656 ...` for a 12 MP 2x
capture (24 MP cap). The UI toast says `Starlight SR 2x saved`.

## Rollback

```bash
adb uninstall com.google.android.GoogleCameraLMCR17
adb install /home/starlight/lmc_archive/v37_upscale_cycle.apk
```

## Risks

- Not device-tested: `adb`/SSH were unreachable at build time.
- New signature breaks in-place update.
- `pref_camera_picturesize_5th_key=9000x12000` is experimental; revert to
  `4000x3000` if 108MP mode misbehaves.
- No neural model was added; this is the real Tensei graphics pipeline.
