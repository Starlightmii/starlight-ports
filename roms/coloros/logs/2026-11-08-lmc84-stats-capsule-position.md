# LMC 8.4 Starlight Camera — stats capsule positioning (2026-11-08)

## State
task: lmc84-stats-capsule-position
status: done
last_verified: v31 installed (lastUpdate 2026-11-08 08:23:28); screenshot `/tmp/opencode/r2/evidence_v8/v31_main.png` measured capsule top 104px = 37.8dp, height 65px = 23.6dp, camera controls start y=252px (83px gap); settings + Starlight prefs open with no FATAL.
next_step: none

## Root cause
1. `installOverlay()` used `capTop = max(statusBarHeight(activity), 34dp) + 8dp`.
   On this ROM `status_bar_height` is **110px (40dp)**, so capTop became
   **132px (48dp)** even though the physical cutout is only **93px (34dp)**.
2. The capsule was `WRAP_CONTENT` tall while its shimmer child was fixed at
   **40dp** (`FrameLayout.LayoutParams(100dp, 40dp)`), so the pill rendered
   **40dp** tall instead of ~24dp and its lower half ran into the camera's
   top control row (~252px / 92dp).
3. The DecorView was at y=0 on this build, so there was no double window
   offset, but the old code assumed decor origin = 0 and could still be
   wrong on inset windows. Replaced with an absolute screen-Y anchor.
4. Measured dot centre before fix: capsule 132..241px (48..87.6dp).
   (The 251px/91dp figure was the camera control row / stale measurement.)

## Changes — `native/src/com/starlight/camera/StarlightProvider.java`
- imports: `DisplayCutout`, `WindowInsets`, `SpannableStringBuilder`,
  `Spanned`, `ForegroundColorSpan`.
- `installOverlay()` (~line 342): `capH = dp(24)`; shimmer height 24dp;
  content fills capsule height with 13dp horizontal padding, 0 vertical.
- dot 8dp (was 7dp), 8dp gap to text.
- stats text 10sp, letterSpacing 0.03, cool white `#F2F8FF`.
- positioning (~line 405):
  `insetTop = topInsetPx(activity, root)` (cutout safe inset → system
  window inset → status bar, clamped),
  `capTop = min(max(insetTop + 4dp, 36dp), 38dp)`.
- new `topInsetPx()` (~line 1045) and `anchorTopOnScreen()` (~line 1060):
  anchors capsule/glow at an absolute screen Y by subtracting the
  DecorView's `getLocationOnScreen()` Y, re-applied on layout changes.
- glow 200x38dp; capsule 24dp fixed height.
- `readStatsSpanned()` + `statSpan()`/`statSep()` (~line 1085): coloured
  spans — CPU `#7FD4FF`, GPU `#8FE3C0`, MEM `#FFD27F`, BAT `#E8F1FF`,
  FREE `#A8C4DC`, separators `#6690B4D0`. Overlay still refreshes on the
  existing 700ms handler.

## Changes — resources (`check_v25/res/drawable/`)
- `starlight_stats_bg_v2.xml`: smoked-glass 135° gradient + inner top
  sheen/bottom shade + **0.5dp** hairline `#59A8D8FF`.
- `starlight_dot.xml` (new): ice-blue radial bloom + `#8FD9FF` core with
  `#D6F2FF` 0.5dp rim.
- `starlight_glass_glow.xml` (new): soft 62dp radial ice-blue halo.
- `starlight_shimmer.xml` (new): white sheen gradient swept by the
  existing `startShimmer()` animation.

## Build / verification
```
javac -d work_native -cp tools/android.jar -source 8 -target 8 \
  native/src/com/starlight/camera/StarlightProvider.java
/tmp/sdk/bt/android-15/d8 --lib tools/android.jar --output work_native --min-api 29 \
  work_native/com/starlight/camera/*.class
cp work_native/classes.dex check_v25/classes4.dex
java -jar tools/apktool.jar b check_v25 -o v31.apk
java -jar tools/android-15/lib/apksigner.jar sign --ks /tmp/test.keystore \
  --ks-pass pass:android --key-pass pass:android --ks-key-alias testkey v31.apk
adb install -r v31.apk
```
Final APK: `/tmp/opencode/r2/v31.apk` (138,359,912 bytes, versionName
8.4.300.414775575.18).

## Log
- 08:20 built v30 (inset-aware position + coloured spans + new drawables) → installed, measured capsule 110..175px (40dp), controls 225..310px.
- 08:22 dot made 8dp/saturated blue; capTop upper clamp 38dp → built v31.
- 08:23 installed v31; capsule top 104px (37.8dp), bottom 169px (23.6dp), dot centre 136px (49.5dp), camera controls end at 252px → 83px (30dp) clear gap.
- 08:24 settings → `CameraSettingsActivity` no crash; Starlight Camera prefs (stab/media/smart naming toggles) no crash; no FATAL in logcat.
- Evidence: `/tmp/opencode/r2/evidence_v8/v31_main.png`, `v31_top.png`;
  before: `/tmp/opencode/r2/top_before.png`.

## Caveats
- `starlight_scrim_top/bottom` drawables do not exist in this tree, so the
  scrim views are no-ops (unchanged; adding them would darken camera UI).
- Do not rebuild from `/data/DNA/DNA_DNA_WORKING_COS_17_SEP`.
