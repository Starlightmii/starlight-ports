# Starlight Galaxy — LSPosed module (ColorOS 17 partial-screen AOD)

Standalone LSPosed APK that paints a live galaxy on the **partial-screen AOD**
of the ColorOS 17 / sweetin port. No AOD-menu toggle: the effect exists exactly
while the module is enabled in LSPosed.

## What it renders

- **Nebula band**: one pre-rendered half-resolution ARGB texture, built from
  160 overlapping soft radial gradients (blue / violet / cyan), plus 620 dust
  stars concentrated in the band.
- **Star field**: a second pre-rendered texture with 460 stars of mixed size and
  tint, plus 16 soft halos.
- **44 bright stars**: twinkle individually at full resolution with a halo and a
  bright core.
- **14 falling comets**: tapered comet tails (Path + LinearGradient), bright
  head with radial glow, slight gravity and sideways drift.
- **Parallax drift**: both textures drift slowly and out of phase.

Both textures are drawn by HWUI (GPU-composited) and upscaled with bilinear
filtering; the per-frame CPU work is a few bitmap draws, 44 twinkles and 14
comets. Frames are driven by a Handler at 16 ms because DOZE_SUSPEND throttles
vsync; `invalidate()` reaches `AodRootLayout.onInvalidated()`, which keeps the
panel composing (the same mechanism as the stock AOD clock).

### Why not GLSurfaceView

A child `SurfaceView`/`GLSurfaceView` gets its own SurfaceFlinger layer. With
`setZOrderOnTop(true)` it covers the AOD clock and status icons; without it, it
sits behind the AOD window and is invisible. An off-screen GL target would need
a full-screen readback every frame, which is slower than this pre-rendered HWUI
path. The module therefore uses a hardware-accelerated `View`.

## Partial AOD only

ColorOS uses two containers:

- `AodRootLayout` — classic / partial-screen AOD → **targeted**;
- `AodBlackLayout` — panoramic / full-screen AOD mask → **skipped**.

`Hook.attachStars()` checks the runtime class name of `getRootLayout()` and
returns unless it contains `AodRootLayout`, so the galaxy never appears on the
panoramic AOD.

## Install

1. `adb install -r starlight-falling-star.apk`
2. Open LSPosed → Modules → **Starlight Galaxy** → enable it.
3. Scope: `com.android.systemui` (the AOD is rendered by SystemUI; the old
   `com.oplus.aod` scope is not used and can stay unchecked).
4. Reboot, or restart SystemUI (`killall com.android.systemui`) and lock the
   screen.

The module needs no secure settings, no root-only service and no toggle. The APK
itself has no launcher activity.

## Verify

```sh
# hook loaded and attached to the partial AOD container
adb shell grep -h 'StarlightFS' /data/adb/lspd/log/modules_*.log | tail
# -> StarlightFS: loaded in com.android.systemui
# -> StarlightFS: galaxy added to com.oplus.systemui.aod.aodclock.off.AodRootLayout

# lock the screen and confirm the AOD is dozing
adb shell input keyevent KEYCODE_SLEEP
adb shell dumpsys power | grep mWakefulness=   # Dozing
adb exec-out screencap -p > aod.png
```

If LSPosed is in **safe mode** (manager shows "All Xposed modules are
unavailable until next reboot"), the module will not inject until the device is
rebooted.

## Uninstall

Disable/remove the module in LSPosed and restart SystemUI (or reboot). The
APK can then be uninstalled; no settings are left behind.

## Build

```sh
./build.sh
```

Uses `aapt2`, `javac`, `d8`, `zipalign`, `apksigner`; auto-detects the local
toolchain under `/tmp/sdk` and the Xposed API jar at `/tmp/sdk/api-82.jar`.
Signing uses `debug.keystore` in this folder.

## Files

- `src/com/starlight/fallingstar/Hook.java` — SystemUI hook, partial-only attach
- `src/com/starlight/fallingstar/StarFieldView.java` — galaxy renderer
- `AndroidManifest.xml`, `res/values/arrays.xml`, `assets/xposed_init`
- `build.sh`, `debug.keystore`
- `starlight-falling-star.apk`
