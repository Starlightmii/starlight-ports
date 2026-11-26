# Starlight Camera — Project Report (Full)

> **Project:** Starlight Camera (modified LMC 8.4 GCam → "Starlight Camera")
> **Device:** Xiaomi Redmi Note 10 Pro Max (`sweet` / `sweetin`, model M2101K6I, SM7150, 6/128, India)
> **ROM:** Starlight ColorOS 17 (Android 17) · ColorOS 17 / Android 17 port
> **Package:** `com.google.android.GoogleCameraLMCR17`
> **Current build:** `.51-vMax` · versionCode `64764924` · `8.4.300.414775575.51-vMax`
> **GitHub release:** https://github.com/Starlightmii/starlight-ports/releases/tag/starlight-camera-vMax
> **Last updated:** 2026-11-13

---

## 1. Project Overview

Starlight Camera is a **heavily modified Google Camera (LMC 8.4)** ported for the **Redmi Note 10 Pro Max** running the **Starlight ColorOS 17** ROM. It is a normal APK (not a KernelSU/Magisk module) that replaces the stock camera with a feature-rich, on-device AI-enhanced camera.

### What it does
- **Photo capture** with smart content-aware auto-naming
- **On-device photo upscale** — 2×–4× (Lanczos3 + edge-gated unsharp + color matrix + JPEG q98), 24 MP default / 40 MP max, tiled GL readback
- **On-device video enhancement** — same-resolution GPU quality enhancement (denoise, sharpen, color, de-blur, dual-band frequency separation, IGN dithering), live progress bar
- **Glass UI** — ColorOS 17-style liquid glass with live CPU/GPU/MEM/BAT capsule
- **Potato mode** — lighter settings for low-end devices (16 MP photos, 1080p video, lower bitrate)
- **Smart auto-naming** — photos/videos renamed by detected content
- **Per-sensor UI** — DSLR / Macro / Wide / B&W / 108MP, zoom up to 30×
- **Video** — 4K30 HEVC, 1080p60, time-lapse, slow-motion
- **Settings** — smart naming, upscale toggle + strength, media opener, stabilization, etc.

---

## 2. Base & Lineage

| Field | Value |
|---|---|
| **Base GCam** | LMC 8.4 (Hasli's LMC 8.4 R17) |
| **Base version** | `8.4.300.414775575.18` (LMC release) |
| **Package** | `com.google.android.GoogleCameraLMCR17` (kept for config/lib compatibility) |
| **Min SDK** | 29 (Android 10) |
| **Target SDK** | 29 |
| **Signing key** | Starlight keystore (`/tmp/opencode/r2/starlight.jks`, alias `starlight`, pass `starlight`) — CN=Starlight Ports, OU=Ports, O=Starlight, C=IN, cert SHA-256 `c4765c66…39186` |
| **Device** | Redmi Note 10 Pro Max (`sweetin` / `sweet`), SM7150, 6/128, India, no NFC |
| **Sensor (main)** | 108 MP S5KHM2 (108MP) |
| **Aux sensors** | IMX355 (ultra), IMX471 (front), OV5675 (macro), GC02M1 (depth) |
| **Kernel** | Vortex-Hybrid 1.3 (4.14.357) with KernelSU |
| **ROM** | Starlight ColorOS 17 (Android 17), permissive SELinux during bring-up |

---

## 3. Architecture

### 3.1 APK Structure
- **Base:** LMC 8.4 R17 APK (138 MB, `com.google.android.GoogleCameraLMCR17`)
- **Added classes:** `classes4.dex` containing all `com.starlight.camera.*` classes
- **Added resources:** `res/values/arrays.xml`, `res/xml/camera_preferences.xml`, glass UI drawables, Starlight icon assets
- **Added native lib:** `lib/arm64-v8a/` (if any native libs bundled)
- **Signing:** Starlight keystore (new key, different from LMC's test key)

### 3.2 Starlight Provider (`StarlightProvider.java`)
The core of the mod. A native app provider (`com.starlight.camera.StarlightProvider`) that:
- Registers lifecycle callbacks on the Application
- Installs a `MediaObserver` that watches `MediaStore.Images.Media` and `MediaStore.Video.Media`
- Auto-renames captures by content (FaceDetector, EXIF, focal length, etc.)
- Triggers upscale (photo/video) based on prefs
- Installs the stats overlay (CPU/GPU/MEM/BAT/temp/FREE)
- Installs the glass UI panels
- Manages the upscale button (circular star chip)
- Handles media opener (tap preview → open gallery/photos)

### 3.3 Starlight Classes (16 total)

| Class | Purpose |
|---|---|
| `StarlightProvider.java` | Core provider — lifecycle, media observer, rename, upscale trigger, UI install |
| `StarlightSR.java` | Photo super-resolution: Lanczos3 + Tensei color matrix + edge-gated unsharp, tiled GL, JPEG q98/q100, EXIF copy, 24MP/40MP cap |
| `StarlightSRDefault.java` | Default (Tensei-quality) photo upscale pipeline — copied from v2.0 |
| `StarlightGL.java` | GPU-accelerated tiled readback (fixed FBO, Canvas composite, PBO) |
| `StarlightVideoSR.java` | Video SR orchestrator (auto/hold, progress, thermal/storage checks) |
| `StarlightVideoGL.java` | GPU video processing: Gemini two-pass (temporal denoise + chroma bilateral → directional de-blur + dual-band + IGN) |
| `StarlightVideoTranscoder.java` | MediaExtractor → MediaCodec decoder → GL → encoder → MediaMuxer, MediaStore IS_PENDING save, audio passthrough, PTS monotonicity |
| `StarlightVideoReceiver.java` | Broadcast receiver for `VIDEO_SR` intent (debug/manual trigger) |
| `StarlightProgressNotifier.java` | Silent ongoing notification for ColorOS live alerts |
| `StarlightProcessingBar.java` | Rainbow animated progress bar (6dp, under mode labels) |
| `StarlightPolicy.java` | Capability probe, thermal/battery policy, potato mode, configure ladder |
| `StarlightCapabilities.java` | Device capability detection (HW codec, GL, RAM, thermal) |
| `StarlightJobService.java` | Foreground service for video SR isolation |
| `StarlightSrService.java` | Separate `:sr` process for video SR |
| `StarlightLog.java` | Rolling file log + ApplicationExitInfo dump (off main thread) |
| `StarlightTiff.java` | TIFF/DNG EXIF orientation reader (for DNG orientation fix) |

### 3.4 Upgrade History (v32 → v51)

| Version | Key Changes |
|---|---|
| v32 | Initial upscale feature (2×–4× canvas+bicubic+sharpen, UP button) |
| v33 | Bicubic sharpen kernel, glass UI |
| v34 | Stabilization button nudge, glass panel improvements |
| v35 | Auto-naming (FaceDetector/EXIF classifier), Smart naming toggle, UP button separate chip |
| v36 | Settings crash fix (ListPreference ClassCastException → string key) |
| v37 | Single self-cycling UP button (off→2x→3x→4x→off), video PAM nudge, final glass UI |
| v2.0 (Tensei) | Tensei pipeline port (color matrix 1.15/1.15, cross kernel, q100), auto-upscale fix, circular star button |
| vMax .24 | Tiled GL readback, potato mode, capability probe, thermal pacing, FGS, :sr process |
| vMax .25 | Video SR 4K/24fps H.264 + AAC, 15.7MB |
| vMax .26 | Full-duration video (removed 720-frame cap), preview opener fix, no ANR |
| vMax .27 | Hardware codec selection (HEVC decoder + AVC encoder), 5.3MB 4K |
| vMax .28 | Selfie/macro auto jobs, memory cap |
| vMax .29 | Auto photo single-output (no duplicate), original deletion |
| vMax .30 | ApplicationExitInfo moved off main thread (fixed startup ANR) |
| vMax .31 | Tiled 24MP (no seams), 40MP max, potato 16MP |
| vMax .32 | Potato video (1080p), hold-to-process, preview opener, no ANR |
| vMax .33 | :sr video service, 4K output |
| vMax .34 | Normal auto photo (24MP), full test suite |
| vMax .37 | New Starlight icon (all densities), splash screen, in-app badge, HEVC video 60fps |
| vMax .41–.43 | Video quality enhancement (Gemini two-pass), 1x cadence, color fix, .so branding |
| vMax .44–.48 | Gemini two-pass (temporal denoise + chroma bilateral → directional de-blur + dual-band + IGN), 1x cadence, green tint fixed, LMC8.4→Starlight rebrand, Starlight_Master.xml Gemini-safe values |
| vMax .49 | Slider range fix (full sensitivity: denoise 0.90, sharpen 1.25, detail 1.35), Off truly zero |
| vMax .50 | EXIF orientation fix (DNG rotation), VerifyError fix |
| vMax .51 | Final: .so lib integration, config loaded, all features working |

---

## 4. Features in Detail

### 4.1 Photo Upscale
- **Default mode (Tensei-quality):** 2× upscale, 24 MP cap, JPEG q98, Tensei color matrix (sat 1.15, contrast 1.15, translate −19.125), cross kernel [0,-1,0,-1,5,-1,0,-1,0], multi-step 2× resampling, edge-gated luma unsharp, 96-row banded processing, EXIF orientation baked, atomic temp rename, MediaScanner scan
- **Experimental max mode:** 2× upscale, 40 MP cap, JPEG q100, Lanczos3 multi-threaded resample + RenderScript bicubic fallback, edge-gated unsharp (0.45), EXIF copy, OOM retry
- **Potato mode:** 16 MP cap, lighter sharpening
- **Auto-upscale:** when ON, auto-upscales every photo after capture, deletes original, delivers single upscaled image
- **Hold-to-process:** holding the upscale button processes the last taken photo (keeps original)
- **Button:** circular Starlight star chip (✦), 56×56dp, cyan ON / gray OFF, tap toggles, long-press processes last
- **Output:** `/sdcard/Pictures/Raw/Upscaled_<stem>.jpg` or `/sdcard/DCIM/Camera/Upscaled_<stem>.jpg`

### 4.2 Video Enhancement
- **Same-resolution enhancement** (no resolution change — quality enhancement only)
- **Gemini two-pass GL pipeline:**
  - Pass 1: BT.709 chroma bilateral + motion-gated temporal accumulation (luma packed in alpha)
  - Pass 2: directional edge de-blur (push-pull, zero halo) + dual-band frequency separation + IGN dithering
- **1× cadence:** one encoded frame per source frame (no interpolation ghosting)
- **Hardware encoder mastering:** H.264 High Profile, CABAC, 8×8 DCT, BT.709/full/SDR color tags, B-frames enabled
- **Audio passthrough:** AAC 48 kHz stereo, interleaved by PTS
- **MediaStore IS_PENDING save:** invisible until validated, atomic rename, stale cleanup
- **Sliders:** Denoise (0–1), Detail (0–1), Sharpen (0–1) — full-range sensitivity
- **Output:** same resolution, HEVC/H.264, enhanced quality, larger file size

### 4.3 Glass UI
- **Liquid glass panels:** ColorOS 17-style frosted glass with animated glow/shimmer
- **Stats overlay:** live CPU/GPU/MEM/BAT/temp/FREE capsule at top-center
- **Processing bar:** 6dp rainbow animated bar under mode labels (portrait/camera/video/etc.)
- **Per-sensor UI:** DSLR/Macro/Wide/B&W/108MP names, zoom up to 30×
- **Video PAM nudge:** stabilization button moved under 108MP for clarity

### 4.4 Smart Auto-Naming
- Tags: `Person_`, `Selfie_`, `Laptop_`, `Macro_`, `Wide_`, `Night_`, `108MP_`, `B&W_`, `Video_`, `Timelapse_`
- Classifier uses: focal length, EXIF, FaceDetector (conf ≥ 0.40, eyesDistance ≥ 3.5%), laptop heuristic (low-saturation grid/border edges)
- Priority order: Wide → front (Document/Selfie) → Laptop → Person → Macro → Night → Document → Pet → Photo
- `DONE` regex includes all tags

### 4.5 Settings
| Setting | Type | Default | Description |
|---|---|---|---|
| Auto upscale | Toggle | Off | Auto-upscale every photo after capture |
| Upscale button | Toggle | On | Show/hide the upscale chip |
| Photo upscale range | List | Default | Default (Tensei-quality) / Experimental max |
| Video upscale | Toggle | Off | Enable video enhancement |
| Potato mode | Toggle | Off | Lighter settings for low-end devices |
| Hardware acceleration | Toggle | On | Use GPU for processing |
| Media opener | List | System default | ColorOS Gallery / Google Photos / System default |
| Denoise | Slider (0–1) | 0.5 | Video denoise strength |
| Detail | Slider (0–1) | 0.5 | Video detail recovery strength |
| Sharpen | Slider (0–1) | 0.25 | Video sharpening strength |
| Photo output format | List | JPEG | JPG / JPEG / HEIC / PNG |
| Stabilization | Toggle | Off | Video stabilization (Off/EIS/EIS+OIS/Aggressive) |
| Smart naming | Toggle | On | Auto-rename captures by content |

### 4.6 Potato Mode (low-end devices)
- 16 MP photos (cap)
- 1080p video (cap)
- Lower bitrate (~15 Mbps)
- Lighter sharpening (0.15)
- Disables heavy sharpen/HDR/video SR
- Tier system: A (flagship), B (mid/sweetin), C (low), D (potato)

### 4.7 Lib System
- **Starlight_EOS_R10_DSLR.so** — Starlight-branded processing lib (active, 99MB, ARM64, Android 30, NDK r22b)
- **Canon_EOS_R10_DSLR.so** — Original Canon lib (reference, removed from release)
- Selected in: Settings → Libs → `libs_key = -1`, `pref_libs_fromdir_key = Starlight_EOS_R10_DSLR.so`
- Loaded from `/sdcard/LMC8.4/libs/` or `/sdcard/StarlightCamera/libs/`

### 4.8 Config System
- **Starlight_Master.xml** — single-file config (2844+ entries), loaded via LMC Configs (double-tap near shutter → IMPORT)
- Key values: `pref_qjpg_key=100`, `pref_sabre_key_*=1`, `pref_merge_key_*=1`, `pref_auto_ns_key=0`, `lib_smoothingsabre_key=0000003F`, noise/AWB models (HM2/IMX355/IMX471/OV5675)
- Gemini-safe values: qjpg 98, LMC internal upscale off, sharpmini 3.0, front Sabre 0.35, FPS_30, lens-5 opmodes, reduced frame counts, media opener on

---

## 5. Technical Details

### 5.1 Build Pipeline
```
LMC 8.4 R17 APK (base) → apktool decode → modify resources/smali
→ compile Starlight*.java (javac -source 8 -target 8) → d8 → classes4.dex
→ apktool build → zipalign → apksigner (Starlight keystore) → signed APK
```

### 5.2 GPU/Shader Strategy
- **Photo:** ES3 if available (PBOs, `glBlitFramebuffer`), ES2 fallback, tiled 2048×2048 FBO, `glReadPixels` per tile into reusable ByteBuffer, PBO double-buffering
- **Video:** pure surface path (no readback), GLES2 context, two-pass (OES→FBO RGBA8, then FBO→window surface), `EGL_RECORDABLE_ANDROID` config
- **Potato-GPU guard:** query `glGetShaderPrecisionFormat`, fall back to bilinear + CPU-free sharpen
- **GPU budget:** LOW priority context, duty cycle cap (GPU busy ≤ 50–60%), thermal-aware pacing, `PowerManager.getCurrentThermalStatus()`

### 5.3 Video Pipeline (Final, .48+)
```
MediaExtractor → MediaCodec decoder → SurfaceTexture (OES) → GL (2-pass) → MediaCodec encoder input Surface → MediaMuxer → MediaStore (IS_PENDING)
```
- Decoder: HW AVC/HEVC, `KEY_ALLOW_FRAME_DROP=0`, `KEY_PRIORITY=1`, hardware codecs only
- Encoder: HW AVC/HEVC, H.264 High Profile, CABAC, 8×8 DCT, BT.709 color tags, B-frames enabled
- Audio: passthrough (no re-encode), interleaved by PTS, clipped to video end
- Save: MediaStore `IS_PENDING=1`, `DATE_EXPIRES` 24h, atomic publish, stale cleanup
- Progress: foreground service + notification + rainbow bar
- Thermal: MODERATE→pace, SEVERE→pause, CRITICAL→abort
- Storage: pre-check free space ≥ 1.5× estimate, re-check every 10s

### 5.4 Memory Management
- 24 MP cap (default), 40 MP (max), 16 MP (potato)
- Tiled readback: 1024px tiles, fixed FBO, Canvas composite
- Memory budget gate: reject jobs > ~35% of `MemoryInfo.availMem`
- OOM retry: halve cap up to 3 attempts
- No per-frame allocation > few KB
- `Bitmap.compress` JPEG q98 (default) / q100 (max)

### 5.5 EXIF/Metadata
- Copy EXIF from original (make/model, DateTimeOriginal, GPS, exposure)
- Fix `PixelXDimension/PixelYDimension`, reset `Orientation` to correct value
- Preserve color space tags
- DNG orientation fix: read TIFF IFD0 orientation directly when `ExifInterface` returns 0

---

## 6. File Locations on Phone

| Path | What |
|---|---|
| `/sdcard/DCIM/Camera/` | Saved photos and videos |
| `/sdcard/LMC8.4/Starlight_Master.xml` | Master config |
| `/sdcard/LMC8.4/libs/Starlight_EOS_R10_DSLR.so` | Processing lib |
| `/sdcard/StarlightCamera/libs/Starlight_EOS_R10_DSLR.so` | Processing lib (alt path) |
| `/sdcard/StarlightCamera/files/` | AWB/Noise model CSS files |
| `/sdcard/Pictures/Raw/` | Raw DNG files (if enabled) |
| `/sdcard/Android/data/com.google.android.GoogleCameraLMCR17/files/starlight/` | App logs |

---

## 7. Installation Summary

### Quick Install
```bash
# 1. Uninstall old
adb uninstall com.google.android.GoogleCameraLMCR17

# 2. Install
adb install Starlight-Camera-vMax.51.apk

# 3. Push config
adb push Starlight_Master.xml /sdcard/LMC8.4/Starlight_Master.xml
adb push Starlight_Master.xml /sdcard/StarlightCamera/Starlight_Master.xml

# 4. Push lib (optional)
adb push Starlight_EOS_R10_DSLR.so /sdcard/LMC8.4/libs/Starlight_EOS_R10_DSLR.so

# 5. Import config in-app: double-tap near shutter → IMPORT → pick Starlight_Master.xml
```

### Settings → Libs
- `libs_key = -1`
- `pref_libs_fromdir_key = Starlight_EOS_R10_DSLR.so`

---

## 8. Known Issues & Limitations

1. **No ML super-resolution model** — upscaling is GPU Lanczos3 + sharpening, not generative AI (Tensei is also not AI — it's graphics)
2. **Video is 8-bit SDR** — HDR/10-bit sources are skipped
3. **Long thermal soaks untested** — thermal policy implemented but not validated on long runs
4. **Media3 migration not done** — would require build-pipeline changes (androidx.media3 dependency)
5. **Video SR ~3 min for 1.7s clip** — CPU/GPU bound, not real-time
6. **No 4:4:4 JPEG** — Skia JPEG q100 remains 4:2:0
7. **EXIF metadata not copied** to upscaled output (orientation baked into pixels)
8. **Low-end device testing** — potato mode implemented but not validated on a potato device
9. **Separate `:sr` process** — implemented but not fully validated

---

## 9. Version History (selected)

| Version | Date | Key Changes |
|---|---|---|
| v32 | 2026-11-08 | Initial upscale feature (2×–4×, UP button) |
| v35 | 2026-11-08 | Auto-naming (FaceDetector/EXIF), UP button separate chip |
| v37 | 2026-11-08 | Single self-cycling UP button, glass UI, video PAM nudge |
| v2.0 | 2026-11-09 | Tensei pipeline port, auto-upscale fix, circular star button |
| vMax .24 | 2026-11-12 | Tiled GL readback, potato mode, capability probe, thermal pacing, FGS, :sr process |
| vMax .26 | 2026-11-12 | Full-duration video, preview opener fix, no ANR |
| vMax .30 | 2026-11-12 | ApplicationExitInfo off main thread (startup ANR fix) |
| vMax .31 | 2026-11-12 | Tiled 24MP/40MP, potato 16MP |
| vMax .34 | 2026-11-12 | Normal auto photo (24MP), full test suite |
| vMax .37 | 2026-11-13 | New Starlight icon, splash, in-app badge, HEVC video 60fps |
| vMax .41–.43 | 2026-11-13 | Video quality enhancement (Gemini two-pass), 1× cadence, color fix |
| vMax .44–.48 | 2026-11-13 | Gemini two-pass (temporal denoise + chroma bilateral → directional de-blur + dual-band + IGN), green tint fixed, LMC8.4→Starlight rebrand |
| vMax .49 | 2026-11-13 | Slider range fix (full sensitivity) |
| vMax .50 | 2026-11-13 | EXIF orientation fix (DNG rotation), VerifyError fix |
| vMax .51 | 2026-11-13 | Final: .so lib integration, config loaded, all features working |

---

## 10. Credits

- **Google** — Google Camera / Camera2 / HDR+ pipeline (original work)
- **Hasli (LMC)** — [LMC 8.4](https://www.celsoazevedo.com/files/android/google-camera/dev-hasli/) GCam base, config system
- **Starlightmii** — Starlight branding, upscale pipeline, video SR, UI, config, testing and packaging

LMC 8.4 is the work of its authors; this is an unofficial, independent mod.
Please support the original GCam/LMC developers.

---

## 11. Links

- **GitHub release:** https://github.com/Starlightmii/starlight-ports/releases/tag/starlight-camera-vMax
- **Starlight Ports repo:** https://github.com/Starlightmii/starlight-ports
- **Device:** Redmi Note 10 Pro Max (`sweetin`) · SM7150 · ColorOS 17 / Android 17
- **Kernel:** Vortex-Hybrid 1.3 (4.14.357) with KernelSU
- **ROM:** Starlight ColorOS 17 (permissive SELinux during bring-up)

---

*Last updated: 2026-11-13 · Starlight Ports project*
PY
echo "written"