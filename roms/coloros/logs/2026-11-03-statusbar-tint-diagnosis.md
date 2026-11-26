# Status-bar right cluster (Issue 2, V3) — read-only diagnosis

## State
task: 2026-11-03-statusbar-tint-diagnosis (no external id)
status: done (read-only; no device/repo tree changes, no reboot, no flash)
device: dd89fda1 (sweetin), ColorOS 17 V3 running from DSU, adb root
last_verified: `dumpsys display` cutout = Rect(507,0-573,93); `/my_product/build.prop:83`
  `ro.oplus.display.screenhole.positon=679,40:762,123`; SystemUI dump
  `isHoleCenter:false isHoleRight:true lastHoleLeft:679`,
  `statusBarPaddingRight=434`, end-side container `584..1080 padding:[0,0,434,0]`
next_step: apply the one-line build.prop change in the V4 tree, repack system.img,
  boot the DSU, re-run the verification block at the bottom.

## Verdict (one paragraph)

The right cluster is **not** excluded from the dark-icon tint, and the green pill is
**not** a ColorOS charging capsule. The home status bar is laid out for a
**right-side punch-hole** because `/my_product/build.prop` still carries the donor
device's 1440-space hole rect `679,40:762,123`. `OplusStatusBarUtils` therefore
computes `isHoleRight=true`, and `StatusBarPaddingProvider` applies
`CutoutHolePadding` on the right: `(1080-679) + 33 = 434 px`. The end-side
container is 496 px wide with 434 px right padding → its content box is **62 px**
wide (`584..646`). Inside it, `statusIcons` measures `0x55`, the mobile/signal
view is translated `-69 px` out of the box, and the battery view is clipped to
62 px — that clipped horizontal battery pill ("100" now, green "80/88" while
charging) is the thing that looks like a capsule sitting next to the cutout.
The framework cutout itself is correct and centred (`Rect(507,0-573,93)`).

## Evidence

### 1. `dumpsys statusbar`

```
mDisabled1=0x0
mDisabled2=0x0
mIcons=
```
No notification icons and nothing disabled — this dump says nothing about the
system-icon cluster (ColorOS registers a trimmed status-bar service dump). The
real state is in the SystemUI service dump.

### 2. Night mode / theme

```
settings get secure ui_night_mode -> 2          (NIGHT_YES)
settings get system statusbar_tint -> null
cmd uimode night -> "Night mode: yes"
mCurrentFocus=Window{c7bb7ac u0 com.android.launcher/com.android.launcher.Launcher}
```
Foreground is OplusLauncher (`/system_ext/priv-app/OplusLauncher`, 17.3.12). The
launcher's window has `vsysui=LAYOUT_STABLE LAYOUT_HIDE_NAVIGATION
LAYOUT_FULLSCREEN` and `pfl=EDGE_TO_EDGE_ENFORCED`, i.e. no legacy
`LIGHT_STATUS_BAR`; appearance comes from `WindowInsetsController`. Current
appearance is NONE, so the whole bar is in "white icons" mode — that part is
consistent with dark mode, not the reported bug.

### 3. Overlays (none of the suspects touch the tint)

`cmd overlay list` (marked entries):

```
com.android.systemui
[x] com.android.systemui.overlay.common
[x] com.android.SystemUIResOverlay
...
android
[x] android.overlay.common
[x] android.overlay.target
[x] android.frameworkres.overlay.Network
--- android.frameworkres.overlay.display.product     <-- our sweet 49dp cutout (applied, see below)
...
oplus
--- oplus.frameworkres.overlay.display.product       <-- disabled, target package "oplus"
...
com.android.providers.settings
[x] com.starlight.overlay.anim                       <-- StarlightAnimOverlay
```

* `cmd overlay dump android.frameworkres.overlay.display.product`:
  `mState: STATE_NO_IDMAP`, `mIsEnabled: true`, `mIsMutable: false`,
  base `/my_product/overlay/android_framework_res_overlay.display.product.25022.apk`.
  The `---` marker in `overlay list` does not mean disabled.
* `com.android.SystemUIResOverlay` (188 KB) decodes to drawables/dimens only
  (three-key volume guides) — **no colour, no status-bar entries**.
* `SystemUIResCommon_Sys.apk` (`com.android.systemui.overlay.common`, 16 KB) is
  a static overlay with no values at all.
* `StarlightAnimOverlay` / `com.starlight.overlay.anim` targets
  `com.android.providers.settings` and only sets
  `def_window_animation_scale` / `def_window_transition_scale = 0.5` — unrelated.
* `oplus.frameworkres.overlay.display.product` (25 KB, disabled) is the OPLUS
  feature-config overlay; it contains no status-bar tint either.

### 4. SystemUI identity (ColorOS/OPLUS fork confirmed)

```
codePath=/system_ext/priv-app/SystemUI
versionName=17.99.02  versionCode=179902  targetSdk=37
```
DEX contains `com.oplus.systemui.*` (e.g. `OplusDarkIconDispatcherExImpl`,
`OplusStatusBarUtils`, `StatusBarPaddingProvider`,
`OplusStatusBarPaddingType`, `OplusModernStatusBarMobileView`,
`StatBatteryMeterView`). This is the fork, so AOSP assumptions about a single
status-bar controller do not hold: OPLUS adds a separate padding/hole pass.

### 5. Overlay directories

* `/product/overlay` — 57 APKs incl. the two SystemUI overlays above and
  `android_framework_res_overlay.display.product.25022.apk` (our cutout).
* `/system_ext/overlay` — platform overlays only (cellbroadcast, BT, permission
  controller).
* `/system/overlay` — not used for SystemUI here.
No status-bar colour/tint overlay exists on any partition.

### 6. The "green capsule" is the battery icon, clipped

From the SystemUI service dump (home bar), verified against a live screenshot
(1080x2400, bright-pixel run in the status-bar band = **x 594..647**, clock at
x 68..141):

```
StatBatteryMeterView ... 0,0-62,55  app:id/battery          <- parent is 62 px wide
  ImageView ... 3,5-83,49  app:id/battery_icon_view        <- 80 px drawable, clipped at 62
  TextView  ... 0,0-0,0    app:id/battery_text
BatteryBarDrawableBase: bounds:Rect(0,0-80,44) ...
batteryIcon: Horizontal(powerLevel=100, ..., tintColor=-855638017 (=0xCCFFFFFF),
             ..., percentIn=true, ...)
BatteryController: mCharging=false   mCharged=true
```
A charging capsule would not be showing "100" with `mCharging=false`. This is
the normal ColorOS "horizontal + percent inside" battery drawable, cut off by
the 62 px parent (hence the pill/capsule silhouette). In the baseline screenshot
(level 88, AC powered) the same view was green because the battery progress
colour switches to the charge green — not because a capsule exists.

### 7. Layout chain (the actual defect)

```
OplusStatusBarUtils
 isHoleCenter:false isHoleRight:true lastHoleLeft:679 screenSize:1080

StatusBarPaddingProvider
 percentScreen: 1.0 baseScreenWidth:0 stableWidth: 1080
 screenHoleHeight: 83 screenHoleTop: 40 screenHoleBottom:123

privacyDotLayoutState: ... statusBarPaddingLeft=65, statusBarPaddingRight=434,
                        statusBarPaddingTop=40, statusBarContentsHeight=70

status_bar_start_side_container {0,40-496,110}  padding:[55,0,0,0]
  cutout_space_view            {496,40-584,133} width:88   (= prop hole width 83 + 5)
status_bar_end_side_container  {584,40-1080,110} padding:[0,0,434,0]
  status_bar_end_side_content  {0,0-62,70}       width:62
    system_icons               {0,7-62,62}       width:62
      StatusIconContainer      {0,0-0,55}        width:0   <-- signal/wifi never laid out
        OplusModernStatusBarMobileView 0,0-69,55, mXTranslation=-69.0
      StatBatteryMeterView     {0,0-62,55}       width:62  <-- clipped battery = "capsule"
```
Arithmetic: `statusBarPaddingRight = (1080 - 679) + oplus_status_bar_cutout_distance
(33 px = 12 dp @440) = 434`. `1080 - 584 - 434 = 62`.

Defined in `com.oplus.systemui.statusbar.phone.StatusBarPaddingProvider`
(rotation 0):
```java
// HOLE_RIGHT_TYPE
new DisplayCornerPadding(left), new CutoutHolePadding(context, screenWidth - holeRect.left)
// HOLE_CENTER_TYPE / NO_HOLE
new DisplayCornerPadding(left), new DisplayCornerPadding(right)
```
and `OplusStatusBarPaddingType.CutoutHolePadding.getPadding() = cutoutDistance + holePadding`.

The hole values come from the (misspelled) prop, read raw because resolution
switching is off so `percentScreen = 1.0`:

```
/my_product/build.prop:83
ro.oplus.display.screenhole.positon=679,40:762,123
```
`679..762` is the donor panel's hole in **1440-space** (centre 720.5, i.e.
centred on a 1440 panel). On a 1080 panel it lands right of centre:
`isHoleRight = 679 - 540 > 5` → true; `isHoleCenter = |(1080-83)/2 - 679| = 180` → false.

### 8. Tint chain (the tint hypothesis is refuted)

```
StatusBarModePerDisplayRepository: appearance=NONE
LightBarController: mAppearance= ... isLight=false
StatusBarTransitionsController: mDarkIntensity=0.0
StatClock:            tint: #ccffffff
StatBatteryMeterView: tintColor=-855638017 = 0xCCFFFFFF
StatusBarIconView(...): decorColor=#ccffffff
```
One dispatcher, one colour: `com.android.systemui.statusbar.phone.DarkIconDispatcherImpl`
broadcasts the dark fraction; `LightBarControllerImpl` decides it; the OPLUS
extension `com.oplus.systemui.statusbar.phone.OplusDarkIconDispatcherExImpl`
only supplies the endpoints
(`updateIconTint()` → `R.color.dark_mode_icon_color_single_tone` = `#e6000000`,
`updateLightIconTint()` → `R.color.light_mode_icon_color_single_tone` = `#ccffffff`,
from SystemUI `resources.arsc`). Clock and right cluster receive the same value;
no overlay overrides those colours. The right cluster is not "excluded from the
dark-icon region" — it is outside the visible box.

The black clock in the baseline was an appearance=LIGHT_STATUS_BARS moment
(launcher/QS transition); in this capture every element is white. Not the bug.

### 9. Why the shade shows 4G/signal/battery correctly

There is a second status-bar tree for the shade/keyguard built from different
ids and it is not padded by the hole provider:

```
AlphaOptimizedLinearLayout {0,0-77,72} app:id/icons
  StatusIconContainer {8,0-77,72} app:id/statusIcons      <- real width here
StatBatteryMeterView  {77,0-192,72} app:id/batteryRemainingIcon
```
That is why the same ROM "shows the icons in the shade but not on home".

## Exact V4 tree change

**One line, in the merged tree that produces system.img:**

`<v4-tree>/system/my_product/build.prop`, line 83 (ships as `/my_product/build.prop`)

```diff
-ro.oplus.display.screenhole.positon=679,40:762,123
+ro.oplus.display.screenhole.positon=507,40:573,123
```

Notes, all load-bearing:

* Keep the **misspelled key** `positon` — `OplusStatusBarUtils` reads exactly
  that string (`RO_OPLUS_SCREEN_HOLE_POSITION = "ro.oplus.display.screenhole.positon"`).
  Adding `...position` has no effect.
* Keep the format `left,top:right,bottom`. `507..573` is the real sweet cutout
  x-range from `dumpsys display` (`Rect(507,0-573,93)`), centre 540. Top/bottom
  are left at the donor values (40/123): vertical position of the capsule band
  is unchanged from V3 and `height = 83 > 0` keeps the hole path enabled.
* Expected post-change values: `isHoleType` → `HOLE_CENTER_TYPE`
  (`507 < 540 < 573`), `isHoleCenter=true`, `isHoleRight=false`,
  `statusBarPaddingLeft=statusBarPaddingRight=65`,
  `status_bar_end_side_content` width ≈ 431 (`584..1015`),
  `statusIcons` gets a real width, icons right-aligned 65 px from the edge.
  `cutout_space_view` becomes 71 px wide (66 + 5), still centred.
* Alternative (allowed by goal.md, but not preferred): delete the line →
  `NO_HOLE_TYPE` → also 65/65 padding, but `holeRect` becomes `-1` and the
  OPLUS capsule/seedling anchor is lost. Do not use the 1440 re-scale
  `509,30:571,92`: it keeps a donor-space derivation instead of the measured
  1080 cutout and moves the capsule band vertically for no reason.
* **Do not touch** `android_framework_res_overlay.display.product.25022.apk`
  (cutout overlay). It is enabled, applied, and already correct:
  `dumpsys display` → `DisplayCutout{insets=Rect(0,93-0,0)
  boundingRect=Rect(507,0-573,93) cutoutSpec=M -24.5 51.75 a 24.5 24.5 ...}`,
  matching the sweet stock path.
* No APK/SystemUI/overlay/framework-res change, no SELinux label or fs_config
  change (existing file, path/mode unchanged). Repack system.img only —
  `my_product/` is a nested mountpoint inside it in the V3 5-image layout
  (`system.img`, `system_ext.img`, `product.img`, `vendor.img`, `odm.img`).

## Post-boot verification block

```
adb shell dumpsys activity service com.android.systemui/.SystemUIService \
  | grep -A4 StatusBarPaddingProvider
# expect: statusBarPaddingRight=65 ... percentScreen: 1.0 stableWidth: 1080

adb shell dumpsys activity service com.android.systemui/.SystemUIService \
  | grep -A2 OplusStatusBarUtils
# expect: isHoleCenter:true isHoleRight:false lastHoleLeft:507 screenSize:1080

# view tree: end-side content width should be ~431, statusIcons width > 0
adb shell dumpsys activity service com.android.systemui/.SystemUIService \
  | grep -E "status_bar_end_side_container|status_bar_end_side_content|app:id/statusIcons"
```
Screenshot acceptance: wifi/signal/battery visible at the right edge, 65 px
corner inset, and the battery pill fully rounded at the far right (it will
still be a pill — that is this ROM's `BatteryIconStyle Horizontal,
percentIn=true`, not a defect).

## Secondary (not this issue)

`ui_night_mode=2` + `appearance=NONE` keeps the bar in white-icon mode even on
the pale wallpaper. If the owner later wants wallpaper-adaptive dark icons, that
is an OplusLauncher appearance request (`APPEARANCE_LIGHT_STATUS_BARS`, i.e.
`LIGHT_STATUS_BAR`), not a SystemUI/tint-overlay change. Everything is legible
once the clipping is fixed (the clock already is).

## Risks / notes

* A user-confirmed `A/B` on the prop is not possible without a rebuild (read-only
  EROFS). The chain is fully determined by the dump arithmetic above.
* If a future build enables `StatusBarFeatureOption.isScreenResolutionSwitchSupport()`,
  `percentScreen` will scale hole params again — the value above is for
  `stableWidth=1080`, which is what the V3/V4 images ship.
* `ro.oplus.display.rc.size` / `ro.oplus.display.secondary.*` are unset on this
  device; left as-is (out of scope, corner padding already resolves to 65 px).
