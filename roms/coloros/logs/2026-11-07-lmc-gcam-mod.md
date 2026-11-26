# LMC 8.4 Starlight profiles — final state

## State
task: 2026-11-07-lmc-gcam-mod
status: done
last_verified: 2026-11-07 15:00 — Night profile active (`pref_config_nickname_key=Starlight Night`, `pref_video_fps_4k_key=FPS_30`, `pref_bitrate_key=17`, `pref_video_resolution=RES_2160P`, HEVC=1); control recording `DSC_20261107_150019...mp4` = 3840x2160 @ 30 fps, HEVC, 96.0 Mbps, 17.17 s; 4K60 test aborted with toast “Video not saved. Recording time too short.” and produced no MP4
next_step: none required; optional: test `Starlight_Signature.xml`, Canon lib, and 108MP slot

## Objective
- Maximise LMC 8.4 photo/video quality on `sweetin`.
- Deliver selectable Face/Night/Day profiles with a shared “Starlight” look, plus an optional Signature profile.
- Test 4K60, but report the hardware limit instead of forcing an invalid config.
- Device: `dd89fda1`, package `com.google.android.GoogleCameraLMCR17`, version `8.4.300.414775575.18`, Android 17/API 37.
- Config dir `/sdcard/LMC8.4/`; active prefs `/data/data/com.google.android.GoogleCameraLMCR17/shared_prefs/com.google.android.GoogleCameraLMCR17_preferences.xml`.

## Verified facts
- `sweetin` main sensor = Samsung HM2 108MP, not Sony IMX582. Binned photo 4000x3000; quadra CFA 12000x9000.
- Lenses: main HM2, ultrawide IMX355 (3280x2464), macro OV5675, depth/B&W HM2, front IMX471 (binned 2320x1744; quadra CFA 4640x3488).
- `sweet` global is the 64MP GW3 variant; do not apply `sweetin` sensor assumptions to it.
- Camera HAL video ceiling: 4K30 (`minFrameDuration=33333333 ns`), 1080p120, 720p240. No 4K60 stream exists.
- `pref_4k_60fps_key` / `pref_60_fps_*` exist in prefs/Java but are unused for capture; real 4K60 gating is `dcu.E` (`camcorder.4k60fps`) and is not available.
- Active noise-model keys are legacy `pref_noise_model_key` / `_2` / `_3` / `_4` / `_5` / `_front`, not `_main`. Original values were `31/31/31/31/31/93`; correct values are main/108MP/B&W `74` (HM2_0), macro `77` (OV5675_3), wide `75` (IMX355_4), front `76` (IMX471_1).
- AWB indices: `34` IMX355 wide, `35` IMX471 front, `36` OV5675 macro, `37` s5khm2 main.
- Tone indices: `51` tgRHv17_FINAL_v7, `35` Etalon, `34` xHDRv2. Gamma indices: `2` GMM A4, `4` HDR Quality. “Starlight” is tone/gamma/global hue, not a LUT.
- Bitrate keys: `0` auto, `14` 64 Mbps, `17` 96 Mbps, `18` 120 Mbps. `pref_video_hevc_setting_key`: `0` H.264, `1` HEVC.
- Active 1080p FPS key is `pref_video_fps_p2018_key` because `dcu.v` (`fps_video_setting_writeable`) is true. Setting only `pref_video_fps_key` did not produce 60 fps.
- `pref_video_stabilization_key` is a boolean and defaults true; it is absent from config. Do not add it as a string.
- Active upscale keys are `pref_upscale_key` / `_2`…`_5` / `_front` (`10/10/10/10/30/15`). `pref_upscale_key_main=200` is out-of-range/unused.
- `pref_config_nickname_key` changes the profile label but not the DCIM filename; files still use `...Prashant...`.
- Canon lib `/sdcard/LMC8.4/libs/Canon_EOS_R10_DSLR🕊️.so` exists, 99,142,088 bytes, sha256 `4b290e2ca954a3bca391954c943e9b93f901b03900b6c196bd7b709d156fa2eb`; unused. Current `files/libpatched_jni.so` sha256 `5fae66e49f897e35366e5e1c4b2373efc65c67da5bd13e616c5ff7020ce0927c` is from built-in `libgcastartup.so` sha256 `fc74ea622249d5e218a96dcb29cd551f8103b1918fa6a0c7a5a6ad5571b741be`.
- Custom `lib_*` hex semantics are unconfirmed; do not invent values. Profiles keep `libs_key*=0`.
- No LMC GPU/CPU/thread boost keys found. Relevant performance keys are hexagon, temporal binning, HDR frames, ZSL, merge, Sabre, upscale. `pref_camera_kepler_enabled_key` is astro timelapse only.

## Delivered profiles
All profiles: 2,835 XML elements, parse cleanly, no duplicate keys. Common: `pref_qjpg_key=100`, Sabre/merge on, HDRNet/hexagon/temporal binning on, `pref_model_key=11` Pixel 4a 5G, `pref_video_fps_key=FPS_60`, `pref_video_fps_p2018_key=FPS_60`, `pref_video_fps_4k_key=FPS_30`, `pref_video_fps_cm_key=FPS_30`, 16:9.

| Profile | Look | Frames | AWB main | Video |
|---|---|---|---|---|
| Face | tone 35 Etalon, gamma 2 GMM A4, hue -2 | 12/12 | 37 | 1080p60, 64 Mbps, HEVC; front upscale 0 |
| Night | tone 34 xHDRv2, gamma 4 HDR Quality, hue -3 | 24/20 | -1 | 4K30, 96 Mbps, HEVC |
| Day | tone 51 tgRHv17, gamma 2 GMM A4, hue 0 | 18/18 | 37 | 4K30, 120 Mbps, HEVC |
| Signature | tone 35, gamma 4, hue -4 | 15/15 | 37 | 4K30, 120 Mbps, HEVC |

Hashes:
- `Starlight_Face.xml` `ab0aed6fc73c78a5410e08709a522fad70b93139b04a8a3bdb0f71f2fa3de55f`
- `Starlight_Night.xml` `fb777878eed7f8534ba08b538595bf83fec657c77c5c2dd85f0c1ea55f515f91`
- `Starlight_Day.xml` `2eda4d797d55c5bfe7b9f9064f85cedb2456542ee7146e6c6aee3299ef9d8c20`
- `Starlight_Signature.xml` `529cca828479aab19922a7fa5c140e51209d3bfe3dafc0a064691a5b0c99e3dd`
- Original prefs `bda9748fc1ff5b70142d209b74d314d7dc3e4c649831ce1357473af25f7c742d`
- Base config `1c1b63952ea53350e36c08fae4f235d757c662a1696f6de0fbcf9858d1d1347b`

## Device verification
- Day photo: `DSC_20261107_144226...jpg`, 4000x3000, 10,693,863 bytes. Night photo: 9,591,339 bytes. Face front photo: 1744x2320, 2,499,160 bytes.
- Front video: 1920x1080 @ 30 fps, HEVC, 64.9 Mbps. Front max observed is 1080p30.
- Rear 1080p60: 1920x1080 @ 60 fps, HEVC, 64.5 Mbps after setting `pref_video_fps_p2018_key=FPS_60`.
- Rear 4K30 control: 3840x2160 @ 30 fps, HEVC, 96.0 Mbps, 17.17 s, 206,518,860 bytes.
- 4K60 test: entered Video mode, pressed record; app immediately aborted with “Video not saved. Recording time too short.” No MP4 was created. Screenshot `/tmp/opencode/recording_4k60.png`.
- Night/Face profile values persisted after launch; Day persisted except runtime social-app keys. No fatal/ClassCast observed in sampled logcat.
- Test images were of a monitor/terminal; functional validation only, not aesthetic scene testing.
- Current device state: `Starlight_Night.xml` installed and active; `Starlight_4K60_TEST.xml` removed from `/sdcard/LMC8.4/`.

## Install / switch profile
```sh
adb push /tmp/opencode/profiles/Starlight_Night.xml /data/local/tmp/
adb shell "cat /data/local/tmp/Starlight_Night.xml > /data/data/com.google.android.GoogleCameraLMCR17/shared_prefs/com.google.android.GoogleCameraLMCR17_preferences.xml"
adb shell "chown u0_a353:u0_a353 /data/data/com.google.android.GoogleCameraLMCR17/shared_prefs/com.google.android.GoogleCameraLMCR17_preferences.xml"
adb shell "chmod 660 /data/data/com.google.android.GoogleCameraLMCR17/shared_prefs/com.google.android.GoogleCameraLMCR17_preferences.xml"
adb shell am force-stop com.google.android.GoogleCameraLMCR17
adb shell am start -n com.google.android.GoogleCameraLMCR17/com.android.camera.CameraLauncher
```
No reboot is required. Copying with `cat >` preserves the inode owner/permissions; the explicit `chown/chmod` is for safety if the file is recreated.

## Known limits / caveats
- True 4K60 is impossible on this hardware. Do not ship a 4K60 profile.
- `Day` 120 Mbps and `Signature` were not video-tested; `Night` 96 Mbps 4K30 was.
- Front camera maxes at 1080p30 despite requesting 60.
- 108MP slot is untested; `pref_camera_picturesize_5th_key` remains 4000x3000.
- Canon lib remains optional/untested; built-in patched lib is the stable choice.
- DCIM filenames still use `...Prashant...`; `pref_config_nickname_key` only labels the profile.

## Files
- Profiles: `/tmp/opencode/profiles/Starlight_{Face,Night,Day,Signature}.xml`; also pushed to `/sdcard/LMC8.4/`.
- Generator: `/tmp/opencode/make_profiles.py`.
- Backups: `/tmp/opencode/backup/prefs_orig.xml`, `base_config.xml`, `prefs_live.xml`, `prefs_after_{day,night,face}.xml`; device `/sdcard/LMC8.4/Starlight_backup/prefs_orig.xml`.
- Active prefs: `/data/data/com.google.android.GoogleCameraLMCR17/shared_prefs/com.google.android.GoogleCameraLMCR17_preferences.xml`.
- Evidence: `/tmp/opencode/day_photo.jpg`, `face_photo.jpg`, `rear_video_60.mp4`, `rear_video_4k30.mp4`, `night_4k30_control.mp4`, `shot_day.png`, `shot_night.png`, `shot_face_front2.png`, `recording_4k60.png`.
- Analysis: `/tmp/opencode/cam_dump.txt`, `/tmp/opencode/lmc_jadx/sources/...`, `/tmp/opencode/lmc_res/resources/res/values/arrays.xml`.
