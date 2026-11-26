# Starlight Camera — LMC 8.4 Round 2 Report

Artifact: `/tmp/opencode/r2/starlight_signed9.apk`
Package: `com.google.android.GoogleCameraLMCR17`
Device: Redmi Note 10 Pro Max (sweetin), `dd89fda1`
Method: APK resource rebuild (apktool) + native `classes4.dex` provider + prefs/profiles.
No LSPosed module is used or installed.

## 1. App renamed — WORKED
- `AndroidManifest.xml` application label = `Starlight Camera`.
- Launcher icon label and settings header both show **Starlight Camera**.

## 2. Smart Starlight filenames — WORKED (with limits)
- New native ContentObserver watches MediaStore for new photos/videos, waits for the file
  to stop growing, classifies, and renames via `DISPLAY_NAME`.
- Classifier: face detection -> `Person`; small/front image -> `Selfie`; low light -> `Night`;
  short focal -> `Wide`/`Macro`; video -> `Video`; fallback `Photo`.
- Examples verified on device:
  - `Photo_20261107_164916_Starlight.jpg`
  - `Selfie_20261107_165029_Starlight.jpg`
  - `Wide_20261107_165011_Starlight.jpg`
  - `Video_20261107_164314_Starlight.mp4`
- The camera's own `prefix_key` is set to `Starlight_`, so originals are already Starlight-prefixed
  before the smart rename.
- Limit: classification is heuristic (faces + EXIF + dimensions), not general object recognition;
  no ML object labels. Timelapse files currently get `Video_` rather than `Timelapse_`.

## 3. 4K 60 fps — NOT POSSIBLE ON THIS HARDWARE
- Verified working: 4K30 (3840x2160, 30 fps, HEVC, 120 Mbps) and 1080p60 (1920x1080, 60 fps,
  119 Mbps).
- The camera HAL advertises 4K at max 30 fps (`minFrameDuration = 33333333 ns`); there is no
  4K60 stream to request. 1080p60 is the highest-frame-rate normal video mode.
- Shipped defaults: 4K30, HEVC, 120 Mbps; user can pick 1080p60 in Video settings.

## 4. All sensors — PARTIALLY VERIFIED
- Device HAL reports 9 camera devices (main + aux/wide/macro/depth/front).
- Verified captures: main (3000x4000 and 4000x3000, 6.04 mm), ultra-wide (3280x2464, 1.65 mm),
  front (2320x1744, 3.49 mm).
- B&W, Macro, DSLR and 108MP buttons are present and clickable in the viewfinder; individual
  EXIF confirmation of those four was not completed (tap-to-lens mapping ambiguous under
  automation).
- 108MP mode was not confirmed to produce a 12000x9000 file in this round.

## 5. Back-viewfinder RGB noise — ADDRESSED (setting + stability)
- `pref_cam2api_nr_vf_mode_key` was `0` (Off); set to `2` (High Quality) in active prefs and all
  three Starlight profiles. Viewfinder resolution kept at 1080p (`pref_vfres_key=1`).
- App is stable with the new denoise mode; a quantitative noise comparison was not performed.
- Note: the preview scene in test shots was a green mosquito net/curtain, so a strong green cast
  in screenshots is scene content, not a sensor tint.

## 6. CPU / GPU / RAM overlay — WORKED, NATIVE (NO LSPOSED)
- Implemented inside the APK via `StarlightProvider` (`classes4.dex`), registered in the manifest.
- Displays `CPU xx%  GPU xx%  MEM x.x/x.xG` at the top of the viewfinder, refresh 700 ms.
- Verified on screenshots: `CPU 35%  GPU 24%  MEM 4.2/5.4G`.
- GPU comes from `/sys/class/kgsl/kgsl-3d0/gpu_busy_percentage`; SELinux denies it but the device
  is permissive, so it reads. On an enforcing build the GPU field will show `--`.
- Overlay can be disabled from Settings > Starlight Camera > CPU / GPU overlay.

## 7. Glass UI — WORKED
- Frosted translucent palette, 1 dp white stroke, subtle 5% noise tile, rounded corners.
- Applied to the pull-down camera options menu (`options_menu_background_legacy`), the mode/menu
  container, and zoom/seekbar surfaces (with slightly thicker 6 dp slider).
- Verified in screenshot: options panel is translucent with visible noise/stroke.

## 8. Zoom — CONFIGURED
- `pref_max_zoom_key` raised from 16 to 30 (active prefs + profiles).
- Lens row still exposes 1x/2x plus Wide/Macro/DSLR/B&W/108MP; zoom UI remains the stock
  LMC slider.
- Not separately stress-tested at 30x in this round.

## 9. Slow motion / Time lapse / normal video
- Normal video — WORKED: 4K30 and 1080p60 clips recorded, HEVC, correct durations, smart-named.
- Time Lapse — WORKED: exposed in Modes (previously hidden by `dcu.J=true`), 5 s capture produced a
  3840x2160 30 fps 143 Mbps clip (~1 s), correctly saved and named.
- Slow Motion — UI EXPOSED BUT FAILING: selecting Slow Motion in the Modes grid finishes
  CameraLauncher and returns to the launcher. No Java FATAL, no crash tombstone, no output file.
  Time Lapse activates normally, so the flag flip itself works; the HFR/slow-motion module
  activation path is the remaining blocker.

## 10. Stabilization types — EXPOSED / CONFIGURED
- New Settings list: Off / EIS / EIS + OIS / Aggressive, stored in `pref_starlight_stab_key`.
- Native provider maps it to `pref_video_stabilization_key` (0/1) and `pref_ois_key` (0/1).
- Current active config: EIS on, OIS off (HM2 on this device has no OIS hardware).
- LMC's own video stabilization button still shows its 4-item list in Video mode.
- The "Aggressive" option maps to the same EIS=1/OIS=1 pair in this build; it is not a separate
  camera2 stabilization mode.

## 11. Extra GCam modes — PRESENT
- Modes grid shows Panorama, Photo Sphere, Slow Motion, Time Lapse (plus Camera, Video, Portrait,
  Night Sight).
- Kepler (other modes) already enabled; no additional mode packages were added.
- Slow Motion is the only extra mode with a functional failure.

## 12. Profile / config changes
- `/sdcard/LMC8.4/Starlight_Day.xml`, `Starlight_Face.xml`, `Starlight_Night.xml` updated with:
  `prefix_key=Starlight_`, `pref_cam2api_nr_vf_mode_key=2`, `pref_max_zoom_key=30`,
  `pref_bitrate_key=18`, `pref_starlight_stab_key=1`, `pref_video_stabilization_key=1`,
  `pref_ois_key=0`, Starlight switches true.
- Active prefs additionally set to 4K30 / 120 Mbps / HEVC and `camcorder.enable_dumpling=false`.

## Bottom line
Working: rename, smart filenames, overlay (native), glass UI, 4K30, 1080p60, Time Lapse,
main/wide/front sensors, NR viewfinder setting, zoom limit, stabilization exposure.
Not working / not possible: 4K60 (hardware), Slow Motion activation, individual EXIF proof for
Macro/B&W/DSLR/108MP, dedicated Timelapse filename tag.

## Round 3 update (2026-11-07, installed: `starlight_final9.apk`)

- Sensor proof completed: 108MP `9000x12000`; Macro `2592x1944` f/2.4; B&W `4000x3000`
  f/1.9 with mean channel spread 0.047. Post-patch names verified:
  `108MP_...`, `Macro_...`, `B&W_...`.
- Fixed B&W detection: `Bitmap.getPixel()` returns ARGB_8888, not packed RGB565; the old
  packed-channel extraction produced false colour. Channel spread now normalized and
  thresholded at mean < 6.0.
- Added Settings > Starlight Camera > Default media opener: ColorOS Gallery, Google Photos,
  System default. `aap.d` now calls `StarlightProvider.applyMediaOpener()`; ColorOS Gallery
  launch verified. Google Photos falls back to ColorOS when absent.
- Overlay extended to `CPU / GPU / MEM / BAT / temp / FREE`; verified live.
- Slow Motion root cause: camera 0 HAL fatal error (4) after open; `dli`
  (`FatalActivityErrorHandler`) finishes the activity. Reproduced at 1080p, 720p and 480p
  HFR. `dcu.J=true` hides Slow Motion and Time Lapse, so it is not a workaround. Requires a
  HAL/libcamera fix, not an APK patch.
- No debug instrumentation remains in the installed `classes.dex`/`classes2`/`classes3`;
  `classes4.dex` contains only the provider.
