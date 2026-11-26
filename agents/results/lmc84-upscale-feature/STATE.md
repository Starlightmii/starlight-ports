# TASK lmc84-upscale-feature — auto-upscale in Starlight Camera APK

## State
task: lmc84-upscale-feature
status: done
last_verified: v37 final (`sha256 b0804f4ab51534b82ecf9be87a526f360fcef59f1d45b307d475d154f1fa9b3a`, `lastUpdateTime=2026-11-08 20:25:52`) built/signed/installed; 4 taps cycle UP(off)->UP 2x->UP 3x->UP 4x->UP(off) with prefs false/2; Settings opens without crash; video hides UP and stabilization button sits under 108MP clear of preview after photo->video cycle
next_step: none; user to validate live camera use and report any remaining visual issues

## Delivered
- v35 APK: `/home/starlight/lmc_archive/v35_classifier_faces.apk` (copy of `/tmp/opencode/r2/v35.apk`), 132 MB
  - sha256 `00523e1baeb1d0327b2d60eb92e52b1f9ae625a27632e881d0341149046f15b0`
  - testkey `CN=Test`, cert SHA-256 `f6a8bc0fcf8e7d5d329aa256b92249084f3d1af5bbf4e7a66d02933c72719e13`
- v34 APK: `/home/starlight/lmc_archive/v34_selfie_fix.apk`, sha256 `3a8a12fda490f3a8a6997142962e9cb4d3451b38fd3a59a206c6dea64e63ea38`
- v33 APK: `/home/starlight/lmc_archive/v33_bicubic.apk`, sha256 `4f4627c4d4fa2ea5868420f8be96b7d5f4e398a013e2ab334b990deefcc4e8ee`
- v32 APK: `/home/starlight/lmc_archive/v32_upscale.apk` (copy of `/tmp/opencode/r2/v32.apk`), 138,364,008 B
  - md5 `0fa8f1352be8a2e66486f8ee4bcc3c10`
  - sha256 `a45c489e0585202bc624627f7acb2fe89a49a5a2a7043a95fb4994b0328e0a80`
  - testkey `CN=Test`, cert SHA-256 `f6a8bc0fcf8e7d5d329aa256b92249084f3d1af5bbf4e7a66d02933c72719e13`
- Source patches (apply against v31 tree):
  - `StarlightProvider.v31-to-v32.patch`
  - `camera_preferences.v31-to-v32.patch`
  - `arrays.v31-to-v32.patch`
- Live build tree: `/tmp/opencode/r2` (source `/tmp/opencode/r2/native/src/com/starlight/camera/StarlightProvider.java`, apktool tree `/tmp/opencode/r2/check_v25`)
- Research reference: `/tmp/opencode/tensei_imageprocessor.kt`

## Implementation
- Native provider path: `MediaObserver -> scan() -> nameImage() -> rename() -> maybeUpscale()`.
- Settings: `pref_starlight_upscale_key` (bool, default false), `pref_starlight_upscale_scale_key` (2/3/4, default 2); `Upscale strength` depends on toggle.
- Upscale: own `HandlerThread("starlight-upscale")`; 2x-4x Canvas resample with saturation/contrast 1.15; RenderScript 3x3 sharpen kernel `{0,-0.22,0,-0.22,1.88,-0.22,0,-0.22,0}`; JPEG q96; 24,000,000 px cap; OOM halves cap up to 3 tries; skip source >24MP; EXIF orientation applied; temp file then rename; output `Upscaled_<stem>.jpg`; MediaScanner scan.
- Scanner exclusion: skip `_Upscaled` and scanner name match requires `_Starlight` or `DSC_/IMG_/VID_/TIMELAPSE_` prefix, so `Upscaled_*` output is not reprocessed.
- Registered new arrays `starlight_upscale_entries` / `starlight_upscale_values` in `res/values/arrays.xml`.

## Verification
- `javac` and `d8` succeeded (only Java deprecation warning); `classes4.dex` compiled and packaged.
- `adb install -r` -> `Success`; camera cold launch, settings screen, toggle visible.
- UI toggle fixed before test: first tap at y=883 hit Smart auto naming; actual `Upscale photos` toggle center is `(934,1068)` on 1080x2400.
- Shared prefs confirmed:
  - `name="pref_starlight_upscale_key" value="true"`
  - `name="pref_starlight_smartname_key" value="true"`
  - `name="pref_starlight_upscale_scale_key">2<`
- Capture evidence:
  - `Night_20261108_111407_Starlight.jpg` 11,832,331 B -> `Upscaled_Night_20261108_111407.jpg` 6,265,332 B
  - `Person_20261108_111420_Starlight.jpg` 9,482,526 B -> `Upscaled_Person_20261108_111420.jpg` 9,504,971 B
  - PIL: source `3000x4000`, output `4242x5656`; log `upscale done ... 4242x5656 bytes=9504971 ms=7313`
- MediaScanner indexed output: `content://media/external_primary/images/media/547`.
- No FATAL/ANR during settings navigation or capture; device remains on v32.

## Log
- 2026-11-08 ~10:5x implemented provider + settings; compiled/d8; built v32 after freeing tmp quota.
- 2026-11-08 11:07 `adb install -r v32.apk` Success (lastUpdateTime 11:07:04).
- 2026-11-08 11:13 enabled Smart auto naming; 11:14 enabled Upscale photos at (934,1068); strength 2x.
- 2026-11-08 11:14 captured Night and Person; both upscaled successfully; copied APK/patches to repo results.
- 2026-11-08 11:54 v34 installed; selfie regression fixed and verified (`Selfie_20261108_115500_Starlight.jpg`).
- 2026-11-08 13:35 v35 source compiled/d8; separate UP2 chip built and installed; tap 2->3->4->2 verified.
- 2026-11-08 13:46 laptop false-face regression fixed by prioritising laptop evidence; `Person_134600` reclassified to `Laptop_134600`.
- 2026-11-08 13:47 v35 rebuilt/signed/installed after face-confidence threshold; `lastUpdateTime=13:47:05`.
- 2026-11-08 13:49-13:53 classifier batch: Laptop, Macro, Night, Selfie, 108MP, B&W verified; synthetic Wide/Person also verified.
- 2026-11-08 13:58 config XML changed and pushed; local/device md5 `3888c37d54265fbc445206452ffac866`; app cold launch OK.
- 2026-11-08 14:08 4x long-press verified: 480x640 -> 1920x2560.
- 2026-11-08 14:10 test files and MediaStore rows cleaned; upscale reset false/2x; v35/v34 archived.

## v35 implementation
- UP control moved out of stats capsule into separate `TextView` root child tagged `starlight_upscale_button`.
  - Position: `Gravity.BOTTOM | Gravity.END`, 16dp right, 190dp bottom; 54x34dp min; raised glass-style pill.
  - Tap cycles `2 -> 3 -> 4 -> 2`, writes `PREF_UPSCALE_SCALE`, turns `PREF_UPSCALE` on if it was off, shows `Upscale Nx` toast.
  - Long-press calls `triggerLatestUpscale(activity)`.
- Classifier lens rules: Wide `equiv <= 18` or `focal < 2.8`; front `maxDim <= 3600 && minDim <= 2700` or focal 3.0-3.8/equiv 22-30; macro only when not front/wide and (4mm lens or close focus 0.05-0.25m); 108MP at `maxDim >= 8000`; B&W only `meanSat < 6 && meanLuma > 10`.
- Object heuristics: `grid`, `strongRatio`, `laptop` using low-saturation grid/border edges; laptop wins over false positives from RGB_565 `FaceDetector` (seen `conf=0.506, eyes=160` on keyboard keys). Face candidates now need `conf >= 0.40` and `eyesDistance >= 3.5%` of min dimension.
- Final order: Wide -> front (Document/Selfie) -> Laptop -> Person -> Macro -> Night -> Document -> Pet -> Photo.
- `DONE` regex includes `Laptop`.
- Config single XML `/tmp/opencode/lmc_configs/Starlight_Master.xml`:
  - `pref_auto_ns_key` `-1` (Off) -> `0` (Auto).
  - `lib_smoothingsabre_key` `0` -> `0000003F` (0.50 mild SABRE smoothing).
  - Existing SABRE/merge/Q100/sharpness values retained: `pref_sabre_key_main/front/wide=1`, `pref_merge_key_main/wide/front=1`, `pref_qjpg_key=100`, `lib_sharpnessa_key=00F7026F` (0.375), `lib_sharpnessb_key=08FBE7D2` (0.375). No arbitrary hex values invented.
- Backups: `/tmp/opencode/lmc_configs/Starlight_Master.pre-v35.xml`, `/tmp/opencode/lmc_configs/Starlight_Master.device-pre-v35.xml`.

## v35 verification
- `javac` + d8 succeeded (25 classes, one deprecation warning); apktool build, apksigner verify OK; `adb install -r` Success; installed `lastUpdateTime=2026-11-08 13:47:05`.
- UI screenshots: `/tmp/opencode/r2/v35_ui.png` (UP2 separate, off), `/tmp/opencode/r2/v35_tap1.png` (UP3 selected cyan + `Upscale 3x ON` toast), `/tmp/opencode/r2/v35_up4.png` (UP4 off). Tap coordinate `(959,1829)` on 1080x2400.
- Tap cycle confirmed in prefs: scale `2 -> 3 -> 4 -> 2`; after first tap `pref_starlight_upscale_key=true`.
- Long-press confirmed by `Upscaled_Selfie_20261108_140700.jpg` = 1920x2560 from a 480x640 source at scale 4 (131,222 B).
- Classifier results on synthetic MediaStore copies:
  - laptop/desk `class_person.jpg` -> `Laptop_20261108_134900_Starlight.jpg` (false face candidate ignored, `laptop=true`)
  - `src_macro2.jpg` -> `Macro_20261108_134901_Starlight.jpg`
  - `src_night.jpg` -> `Night_20261108_134902_Starlight.jpg`
  - `src_person_real.jpg` -> `Selfie_20261108_134903_Starlight.jpg`
  - `verify_108.jpg` (9000x12000) -> `108MP_20261108_134904_Starlight.jpg`
  - `verify_bw2.jpg` -> `B&W_20261108_135300_Starlight.jpg`
  - synthetic main-lens EXIF wide (focal 2.0, eq 16) -> `Wide_20261108_140200_Starlight.jpg`
  - synthetic 4000x3000 main-lens portrait -> `Person_20261108_140400_Starlight.jpg`
- Config: `xmllint` OK; local/device md5 `3888c37d54265fbc445206452ffac866`; live prefs show `pref_auto_ns_key=0`, `lib_smoothingsabre_key=0000003F`; app cold launch did not crash.
- Cleanup: v35 test files and MediaStore rows removed; final prefs `pref_starlight_upscale_key=false`, scale `2`.
- `/tmp` free ~3.6 GB after build; v35/v34 archived.

## Notes / risks
- 12MP source cannot reach 2x within 24MP cap; effective factor ~1.41x (`4242x5656`). UI says "2x-4x"; summary also says max 24MP.
- Output JPEG has no EXIF metadata copied (orientation baked into pixels). Gallery date uses file time.
- `/tmp` usrquota still tight; keep large scratch in `/home/starlight/lmc_archive/`.
- Live camera preview/capture was still black in this adb session, so real capture noise/sharpness and the new config could not be visually validated. User should test actual photos; `pref_auto_ns_key=0` is Auto, not forced Always.
- No commit made; no reboot; no `/data` changes; no user/original photos deleted.

## v36 Settings crash fix
- Crash cause: a `ListPreference` pointed at an integer preference key (`pref_starlight_upscale_scale_key`), causing a `ClassCastException` when Settings inflated.
- Fixed with string-only key `pref_starlight_upscale_scale_value_key`; legacy key `pref_starlight_upscale_scale_key` is migrated once in provider `onCreate` (`migrateUpscaleScale`), clamped to 2-4, old key removed.
- `camera_preferences.xml` key updated; `Starlight_Master.xml` now writes `pref_starlight_upscale_scale_value_key=2`.
- Verified: `CameraSettingsActivity` is `topResumedActivity`, screenshot `/tmp/opencode/r2/v36_settings.png`; no `ClassCastException`/FATAL.

## v37 implementation
- Single self-cycling UP button under RES. Tags/ids: `starlight_upscale_button`; fallback `Gravity.TOP|START` left `11dp` top `607dp`; `positionUnderRes()` finds native `button_resraw`, centers under it, top = RES bottom + `4dp`; reposted at 0ms and 700ms.
- Cycle: off -> 2x -> 3x -> 4x -> off. First tap sets scale 2 and `PREF_UPSCALE=true`; last tap sets scale 2 and `PREF_UPSCALE=false`; long-press manual upscale retained.
- Chip text: `UP`, `UP 2x`, `UP 3x`, `UP 4x`; selected cyan fill; content descriptions updated.
- Animation: `animateChipPulse` 1.13x scale / 0.86 alpha for 85ms Decelerate, then 1.0x/1.0 for 190ms Overshoot 1.7; HapticFeedback from `makeChip`.
- Toast is now a single static `sScaleToast`, cancelled before each new show, so rapid taps show the current state rather than stale text.
- UP is hidden in video by checking `washington_ui` visibility.
- Video PAM/stability nudge: `nudgeVideoQuickButton` finds `washington_ui`, sets translationY to `-50dp` every poll when different. Child-only translation was clipped by the parent, so the parent is translated. Also added `button_place_holder_bottom_margin=36dp` to `dimens.xml` and `layout_marginBottom` in `stab_button_layout.xml`.
- Native view facts observed: `StabilizationUi`/`washington_ui` bounds `0,1788,1080x242`; `stab_button_place_holder` id `2131428069` bounds `904,1788,143x143`; `stab_button` id `2131428068` bounds `926,1810,99x99`; preview thumb `772,1819,264x264`.

## v37 verification
- Final build/sign/install: apktool build OK, `apksigner verify` OK, `adb install -r` Success.
- Final APK `/tmp/opencode/r2/v37.apk`; sha256 `b0804f4ab51534b82ecf9be87a526f360fcef59f1d45b307d475d154f1fa9b3a`; testkey `CN=Test`, cert SHA-256 `f6a8bc0fcf8e7d5d329aa256b92249084f3d1af5bbf4e7a66d02933c72719e13`.
- Archived final APK `/home/starlight/lmc_archive/v37_upscale_cycle.apk` matches sha256; old pre-nudge copy preserved as `v37_upscale_cycle.pre-final-31891ff8.apk`.
- UP loop verified in final build with 4 taps at `(85,1710)` on 1080x2400: prefs ended `pref_starlight_upscale_key=false`, scale `2`; screenshots `v37_final_cycle_1..4.png`; `v37_final_cycle_2.png` shows `UP 3x` + matching toast, `v37_final_cycle_4.png` shows `UP` + `Upscale OFF`.
- UP placement measured from final screenshot: chip roughly x `30-139`, y `1665-1761`; RES bottom ~`1644`; gap ~`21px`; centered under RES.
- Video final: `v37_final_video.png`; UP absent; stabilization button moved under 108MP, preview/gallery clear. Photo->Video->Photo->Video cycle `v37_verify_video_cycle.png` still shows the nudged button, so the nudge survives mode changes.
- Settings final: `v37_final_settings.png`; `topResumedActivity=...CameraSettingsActivity`, crash buffer empty.
- Device config: `/tmp/opencode/lmc_configs/Starlight_Master.xml` has `pref_starlight_upscale_scale_value_key=2`; pushed to `/sdcard/LMC8.4/Starlight_Master.xml`; md5 `92d0b3100a92a3a038c8fb19f09c8d57`; `xmllint` OK.
- Research: LMC Release 12 documents Upscale/Downscale and RES resolution switching (celsoazevedo LMC page); no `PAM` string in resources. The moved control is the native stabilization quick button.

## v37 notes / risks
- `uiautomator dump` fails in-camera (`ERROR: could not get idle state`); temporary debug view-tree code was used and removed. Use known ids/direct screenshots.
- PAM is anchored by translation, not a layout change; if native UI replaces `washington_ui`, the poll reapplies `-50dp`, but a future layout change could require retuning.
- Final build still needs real user validation for feel/visibility on device; no commit, no reboot, no `/data` changes.

## Follow-up: lmc84-upscale-v2 (2026-11-12)
- New task: `agents/results/lmc84-upscale-v2/` — real Tensei pipeline, auto-upscale trigger fix, circular 56x56 star button, improved `Starlight_Master.xml`, signed APK v2.0.
- APK sha256 `8da84b66dd5b6381787c7ebf16c918bedde1e4d2dd582195dc6146e6af00afa2`; signer changed to `CN=Starlight Ports` (original `CN=Test` key not found).
- Device unreachable at build time; install/capture verification pending. See `agents/results/lmc84-upscale-v2/STATE.md`.
