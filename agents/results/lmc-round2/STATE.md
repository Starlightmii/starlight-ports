# LMC 8.4 Round 2 — Starlight Camera

## State
task: lmc-round2
status: partial
last_verified: 2026-11-07 20:10 IST — `starlight_final9.apk` installed; B&W capture renamed `B&W_20261107_201032_Starlight.jpg`; Macro `Macro_20261107_195742_Starlight.jpg`; 108MP `108MP_20261107_193406_Starlight.jpg`; overlay now `CPU 39% GPU 0% MEM 4.6/5.4G BAT 100% 41C FREE 90G`; media opener launches `com.coloros.gallery3d`; Slow Motion still dies on HAL fatal error (4)
next_step: none for slow motion — HAL limitation; remaining polish is sharpness presets / zoom-per-sensor UI

## Installed artifact
- `/tmp/opencode/r2/starlight_final9.apk` (current, clean provider, no debug instrumentation;
  signed CN=Starlight Ports; 138,0xx,xxx bytes)
- `/tmp/opencode/r2/starlight_final4_unsigned.apk` — clean resource base used for final9
- `/tmp/opencode/r2/starlight_signed9.apk` — previous clean Round 2 APK
- Backups: `/tmp/opencode/r2/backup/{appdata.tar,lmc84.tar,prefs_before.xml}`
- Keystore: `/tmp/opencode/r2/starlight.jks` (alias `starlight`, pass `starlight`)

## What was built
1. `AndroidManifest.xml`: application label "Starlight Camera"; new provider
   `com.starlight.camera.StarlightProvider` authority
   `com.google.android.GoogleCameraLMCR17.starlight` (exported=false).
2. `res/xml/camera_preferences.xml`: new "Starlight Camera" PreferenceScreen with
   Smart auto naming, CPU/GPU overlay, Glass UI, Video stabilization list, Default media
   opener (ColorOS / Google Photos / System default), File name prefix.
3. `res/values/arrays.xml`: `starlight_stab_entries/values` and
   `starlight_media_entries/values` (string-arrays).
4. Glass palette + `starlight_noise.png` tile + `menu_background.xml`,
   `options_menu_background.xml`, `options_menu_background_legacy.xml`,
   `bg_zoom_seekbar_dark.xml`, zoom dimen bumps.
5. `classes4.dex` (native provider, no LSPosed):
   - overlay TextView CPU/GPU/MEM/BAT/temp/FREE, 700 ms refresh;
   - reflection sets `dcu.J` false (`dep.s(dcu.J,false)`) to expose Slow Motion / Time Lapse;
   - syncs stabilization prefs from `pref_starlight_stab_key`;
   - MediaStore ContentObserver + FaceDetector/EXIF classifier + stable-file wait;
     renames captures to `<Tag>_<yyyyMMdd_HHmmss>_Starlight.ext`; tags 108MP, B&W,
     Macro, Person, Selfie, Night, Wide;
   - patched `aap.d` calls `StarlightProvider.applyMediaOpener(Intent)` to choose the
     ColorOS Gallery / Google Photos / system chooser destination.
6. Active prefs and `/sdcard/LMC8.4/Starlight_{Day,Face,Night}.xml` updated:
   `prefix_key=Starlight_`, `pref_cam2api_nr_vf_mode_key=2`, `pref_max_zoom_key=30`,
   `pref_bitrate_key=18`, stab 1 / ois 0, starlight switches true.
7. Video defaults: `pref_video_resolution=RES_2160P`, `pref_video_fps_key=FPS_30`,
   `pref_video_fps_4k_key=FPS_30`, HEVC, 120 Mbps.

## Verified on device
- App label "Starlight Camera" in launcher and settings header.
- Settings category renders without crash (fixed a ListPreference NPE caused by `<array>`).
- Overlay: `CPU 39%  GPU 0%  MEM 4.6/5.4G  BAT 100% 41C  FREE 90G` (native, no LSPosed).
- Smart naming examples:
  `Photo_20261107_164916_Starlight.jpg`, `Selfie_20261107_165029_Starlight.jpg`,
  `Wide_20261107_165011_Starlight.jpg`, `Video_20261107_164314_Starlight.mp4`,
  `108MP_20261107_193406_Starlight.jpg`, `Macro_20261107_195742_Starlight.jpg`,
  `B&W_20261107_201032_Starlight.jpg`.
- Camera app's own naming now starts with `Starlight_` (prefix key).
- 1080p60: HEVC 1920x1080 60 fps, 119 Mbps.
- 4K30: HEVC 3840x2160 30 fps, 120 Mbps.
- Time Lapse: HEVC 3840x2160 30 fps, 143 Mbps (5 s capture -> ~1 s file).
- Sensors: main 4000x3000 (6.04 mm); ultra-wide 3280x2464 (1.65 mm); front 2320x1744
  (3.49 mm); 108MP 9000x12000 (~26 MB); Macro 2592x1944 (4.10 mm); B&W 4000x3000
  (6.04 mm, mean channel spread 0.047). All six verified by dimensions/EXIF/saturation.
- Default media opener: ColorOS Gallery launches `com.coloros.gallery3d/...ViewGallery`;
  Google Photos falls back to ColorOS when not installed; system-default clears package.
- Glass UI: options menu is frosted translucent panel with noise/stroke (screenshot).

## Known gaps
- Slow Motion: root cause proven — camera 0 HAL `ERROR_CAMERA_DEVICE (4)` after open,
  `dli` (`FatalActivityErrorHandler`) finishes the activity. Reproduced at 1080p, 720p,
  and 480p HFR; capabilities claim `CONSTRAINED_HIGH_SPEED` on id 0 but the session still
  fails. Setting `dcu.J=true` hides Slow Motion/Time Lapse and is not a workaround.
- 4K60 not possible: HAL advertises 4K max 30 fps (`minFrameDuration=33333333 ns`);
  no 4K60 stream. 1080p60 is the high-frame option.
- Timelapse files get `Video_` unless their MediaStore name contains `TIMELAPSE`.
- GPU overlay read is denied by SELinux but permissive mode allows it; on enforcing builds
  the GPU field shows `--`.
- Advanced sharpness/vision preset and richer zoom-per-sensor UI were not added; stock LMC
  sharpness pages and 1x/2x + slider remain.

## Log
- setup: read round-1 state; `prefix_key` read by `ikv.get()`; settings fragment `fcb`
- setup: backups + toolchain (apktool 2.11.1, android.jar API30, build-tools 15, keystore)
- build1: label + settings + glass resources; signed and installed; data restored (UID u0_a355)
- build2: added provider tag + classes4.dex; overlay confirmed; smart rename confirmed
- fix: ListPreference NPE from `<array>` integer typing -> `<string-array>`; settings renders
- fix: jadx `defpackage.*` are really package-less classes (`dep`, `dcu`, `ddg`, `jgj`)
- build9: final clean classes4 (no debug), legacy options menu glass; installed
- verify: 1080p60, 4K30, Time Lapse clips pulled and ffprobe-checked; slow motion activation fails
- 19:52: added default media opener ListPreference + arrays; patched `aap.d` to call provider
- 19:54: media opener verified -> `com.coloros.gallery3d/...ViewGallery`; Google Photos fallback added
- 19:56: overlay extended with battery %, temperature, free storage; verified on viewfinder
- 20:09: fixed B&W classifier: `getPixel` returns ARGB_8888, not packed RGB565; normalized
  channel reads, threshold mean spread < 6.0; capture renamed `B&W_...`
- 20:10: final9 installed; Macro/108MP/B&W names verified; debug instrumentation absent
- 20:15: Slow Motion re-diagnosed: HAL fatal `(4)` on camera 0 at 1080p/720p/480p;
  `dcu.J=true` hides both special modes, so it is not a workaround
