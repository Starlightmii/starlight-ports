# Starlight Camera — Beginner Setup Guide

> **For:** Redmi Note 10 Pro Max (`sweet` / `sweetin`, model M2101K6I) · ColorOS 17 / Android 17 · Starlight Ports build
> **App:** Starlight Camera (modified LMC 8.4 GCam) · **vMax .51** (latest)
> **Package:** `com.google.android.GoogleCameraLMCR17`

---

## 1. What is Starlight Camera?

Starlight Camera is a **heavily modified Google Camera (LMC 8.4)** ported for the **Redmi Note 10 Pro Max** running the **Starlight ColorOS 17** ROM. It adds:

- A **Starlight-branded UI** (glass theme, custom splash, Starlight icon)
- **Smart auto-naming** — photos/videos renamed by content (`Person_`, `Selfie_`, `Macro_`, `Night_`, `108MP_`, `B&W_`, `Video_`, `Timelapse_` … `_Starlight`)
- **On-device photo upscale** — 2×–4× (Lanczos3 + edge-gated unsharp + color matrix + JPEG q98), 24 MP default / 40 MP max
- **On-device video enhancement** — same-resolution GPU quality enhancement (denoise, sharpen, color) with live progress bar
- **Potato mode** — lighter settings for low-end devices (16 MP photos, 1080p video)
- **Glass UI** — ColorOS 17-style liquid glass with live CPU/GPU/MEM/BAT capsule
- **Per-sensor UI** — DSLR / Macro / Wide / B&W / 108MP, zoom up to 30×
- **Video** — 4K30 HEVC, 1080p60, time-lapse, slow-motion
- **Settings** — smart naming, upscale toggle + strength, media opener, stabilization, etc.

---

## 2. Prerequisites

- **Device:** Redmi Note 10 Pro Max (`sweetin`) running **Starlight ColorOS 17** (Android 17)
- **Root access** (KernelSU / Magisk) — needed for some features (torch, IMS, etc.), but the camera APK itself does NOT require root
- **A file manager** on your phone (or `adb` from PC)
- **The release files** (see Section 3)

---

## 3. Files You Need

| File | Where to get it | What it is |
|---|---|---|
| `Starlight-Camera-vMax.51.apk` | GitHub release `starlight-camera-vMax` OR `/home/starlight/Downloads/` | The camera app (install this) |
| `Starlight_Master.xml` | GitHub release OR `/sdcard/LMC8.4/` | Master config (import in LMC Configs) |
| `Starlight_EOS_R10_DSLR.so` | GitHub release OR `/sdcard/LMC8.4/libs/` | Starlight processing lib (optional) |

**GitHub release:** https://github.com/Starlightmii/starlight-ports/releases/tag/starlight-camera-vMax

---

## 4. Step-by-Step Installation

### Step 1 — Uninstall old camera (if any)

If you have an older LMC/GCam installed:

1. Open **Settings → Apps → Starlight Camera** (or `com.google.android.GoogleCameraLMCR17`)
2. Tap **Uninstall** → confirm
3. If uninstall fails, use `adb`:
   ```bash
   adb uninstall com.google.android.GoogleCameraLMCR17
   ```

### Step 2 — Install the APK

1. Copy `Starlight-Camera-vMax.51.apk` to your phone (e.g. `/sdcard/Download/`)
2. Open your file manager → tap the APK → **Install**
3. If prompted about "Unknown sources", enable it in Settings → Security
4. Wait for installation to complete

**Via adb (from PC):**
```bash
adb install /path/to/Starlight-Camera-vMax.51.apk
```

### Step 3 — Push the config (recommended)

Push the config file to your phone:

```bash
adb push Starlight_Master.xml /sdcard/LMC8.4/Starlight_Master.xml
adb push Starlight_Master.xml /sdcard/StarlightCamera/Starlight_Master.xml
```

### Step 4 — Push the lib (optional)

```bash
adb push Starlight_EOS_R10_DSLR.so /sdcard/LMC8.4/libs/Starlight_EOS_R10_DSLR.so
adb push Starlight_EOS_R10_DSLR.so /sdcard/StarlightCamera/libs/Starlight_EOS_R10_DSLR.so
```

### Step 5 — Open the camera and grant permissions

1. Open **Starlight Camera** from your app drawer
2. Grant **Camera**, **Storage**, and **Microphone** permissions
3. The camera should open to the viewfinder

### Step 6 — Import the config (recommended)

1. In the camera viewfinder, **double-tap** the black area near the shutter button
2. A menu appears → tap **IMPORT**
3. Navigate to `/sdcard/LMC8.4/` and select `Starlight_Master.xml`
4. The app restarts automatically with the tuned settings

### Step 7 — Select the lib (optional)

1. Open **Settings** (gear icon → or swipe down in viewfinder)
2. Go to **Libs** → set `libs_key = -1`
3. Set `pref_libs_fromdir_key = Starlight_EOS_R10_DSLR.so`
4. Restart the camera

---

## 5. How to Use

### Basic photography
- Open the camera → point → tap the shutter → photo is saved to `/sdcard/DCIM/Camera/`
- Smart naming auto-renames: `Person_20261113_120000_Starlight.jpg`

### Upscale a photo
1. Toggle the **upscale switch** in Settings → Starlight Camera → **ON**
2. Take a photo → it auto-upscales (2× default, 4× max) and saves as `Upscaled_…jpg`
3. **Hold down** the upscale chip (bottom-left) → processes the last photo manually

### Upscale a video
1. Switch to **Video** mode
2. Toggle the **video upscale** switch in Settings → **ON**
3. Record a video → hold the upscale chip → processes the video (same resolution, enhanced quality)
4. Output: `Upscaled_<name>.mp4` in `/sdcard/DCIM/Camera/`

### Settings → Starlight Camera
| Setting | What it does |
|---|---|
| **Auto upscale** | ON = auto-upscale every photo; OFF = no upscale |
| **Upscale button** | Show/hide the upscale chip on the viewfinder |
| **Photo upscale range** | Default (Tensei-quality) or Experimental max |
| **Video upscale** | ON = enable video enhancement |
| **Potato mode** | ON = lighter settings for low-end devices (16 MP, 1080p, lower bitrate) |
| **Hardware acceleration** | ON = use GPU for processing |
| **Media opener** | Choose which app opens when you tap the photo preview (ColorOS Gallery / Google Photos / System default) |
| **Denoise / Detail / Sharpen** | Sliders for video enhancement strength |
| **Photo output format** | JPG / JPEG / HEIC / PNG |

### Potato mode (for low-end devices)
If your phone is slow or overheating:
1. Settings → Starlight Camera → **Potato mode = ON**
2. This caps: 16 MP photos, 1080p video, lower bitrate, lighter sharpening

---

## 6. Troubleshooting

| Problem | Fix |
|---|---|
| Camera won't install | Uninstall old LMC/GCam first: `adb uninstall com.google.android.GoogleCameraLMCR17` |
| Config not loading | Make sure `Starlight_Master.xml` is in `/sdcard/LMC8.4/` or `/sdcard/StarlightCamera/`. Double-tap near shutter → IMPORT |
| Upscale not working | Check Settings → Starlight Camera → "Auto upscale" is ON. Check `pref_starlight_upscale_key` in shared prefs |
| Video upscale fails | Ensure source is H.264 or HEVC (not 10-bit/HDR). Check free storage ≥ 1.5× estimated output size |
| Preview tap does nothing | Settings → Media opener → select a valid app (ColorOS Gallery / Google Photos) |
| App crashes on launch | Clear app data: Settings → Apps → Starlight Camera → Clear Data → reopen |
| Green tint in video | Fixed in vMax .48+ — make sure you're on the latest build |
| Slow processing | Enable Potato mode, or lower Denoise/Detail/Sharpen sliders |

---

## 7. File Locations on Phone

| Path | What |
|---|---|
| `/sdcard/DCIM/Camera/` | Saved photos and videos |
| `/sdcard/LMC8.4/Starlight_Master.xml` | Master config |
| `/sdcard/LMC8.4/libs/Starlight_EOS_R10_DSLR.so` | Processing lib |
| `/sdcard/Pictures/Raw/` | Raw DNG files (if enabled) |
| `/sdcard/Android/data/com.google.android.GoogleCameraLMCR17/files/starlight/` | App logs (for debugging) |

---

## 8. Credits

- **Google** — Google Camera / Camera2 / HDR+ pipeline (original work)
- **Hasli (LMC)** — [LMC 8.4](https://www.celsoazevedo.com/files/android/google-camera/dev-hasli/) GCam base, config system
- **Starlightmii** — Starlight branding, upscale pipeline, video SR, UI, config, testing and packaging

LMC 8.4 is the work of its authors; this is an unofficial, independent mod.
Please support the original GCam/LMC developers.

---

## 9. Links

- **GitHub release:** https://github.com/Starlightmii/starlight-ports/releases/tag/starlight-camera-vMax
- **Starlight Ports repo:** https://github.com/Starlightmii/starlight-ports
- **Device:** Redmi Note 10 Pro Max (`sweetin`) · SM7150 · ColorOS 17 / Android 17
- **Kernel:** Vortex-Hybrid 1.3 (4.14.357) with KernelSU
- **ROM:** Starlight ColorOS 17 (permissive SELinux during bring-up)

---

*Last updated: 2026-11-13 · Starlight Ports project*
PY
echo "written"