# Starlight SystemUI Fix — LSPosed module

Two independent SystemUI hooks, both scoped to `com.android.systemui`:

1. **Double-tap-to-sleep on the lockscreen** — keeps the launcher double-tap
   fix working while restoring keyguard double-tap.
2. **Circle to Search on gesture-handle long-press** — starts the framework
   `ContextualSearchManager` entrypoint when the ColorOS nav-bar handle is
   long-pressed. **v1.2** shortens the hold to 450 ms and adds a subtle haptic
   tick when the trigger is accepted.

## Why each hook is needed

### Double-tap

The launcher double-tap-to-sleep fix pins the GLOBAL flag
`gesture_newdoubletap_support=0`. But the keyguard and black-screen double-tap
controllers (`OplusDoubleClickSleep`, `OplusBlackScreenGestureDoubleTapController`)
decide which settings branch to use via
`BlackScreenGestureUtil.isSupportNewDoubleTap()`, which reads that same global
flag and requires `1`. With `0`, the "new" double-tap path is disabled, so
double-tap-to-sleep on the lockscreen stops working and the Lockscreen toggle
fails to stick.

### Circle to Search

`GestureHomeHandleEventController.onLongClick()` only dispatches to registered
`HomeHandleTouchEvent` listeners. On this port the SpeedChassist business never
registers itself: `SpeedChassistMainBusiness.init()` checks
`SpeedChassistMainObserver.getSpeedChassistEnableStatus()`, whose static
`mIsChassistEnable` is only set by `onChange()` — and `AbstractObserver`
does not call `onChange()` at registration time. The listener set stays empty,
so the handle long-press does nothing even though `oplus.speechassist.main.type`
is `2`.

The module hooks `onLongClick()` **after** the original method and calls
`IContextualSearchManager.startContextualSearch(2, ContextualSearchConfig.DEFAULT_CONFIG)`
directly. This bypasses the empty listener set. The system_server permission
bypass (`CONTROL_CONTEXTUAL_SEARCH`) is already supplied by AssistRestore;
without AssistRestore only the SystemUI-side call is made.

## What the module does

- `BlackScreenGestureUtil.isSupportNewDoubleTap()` → `true` (before hook).
- `NavigationGestureDetector` constructor → `mLongPressThreshold` changed from
  the ColorOS default **800 ms** to **450 ms** for the gesture handle.
- `GestureHomeHandleEventController.onLongClick()` → after hook calls the CTS
  service via reflection, then plays an **18 ms / amplitude 45** haptic tick
  through SystemUI's `Vibrator` (no extra permission needed).
- The CTS trigger is one-shot per gesture: a 600 ms hold produced exactly one
  `startContextualSearch` call; a 300 ms hold and a normal tap produced none.

No UI changes. The module is inert unless enabled in LSPosed (scope:
`com.android.systemui`).

## Install

```sh
adb install -r artifacts/Starlight-DoubleTap-CTS-v1.2.apk
```

In **LSPosed Manager**: enable **Starlight Double-Tap + CTS** and ensure its
scope includes `com.android.systemui`. Restart SystemUI (or reboot).

## Verify

```sh
grep -h StarlightDTF /data/adb/lspd/log/verbose_*.log | tail
# StarlightDTF: hooked BlackScreenGestureUtil.isSupportNewDoubleTap -> true
# StarlightDTF: NavigationGestureDetector long-press threshold -> 450ms
# StarlightDTF: hooked GestureHomeHandleEventController.onLongClick

# 600 ms hold: below the old 800 ms threshold, above the new 450 ms threshold
adb shell 'input swipe 540 2385 540 2385 600; sleep 0.8; dumpsys activity activities | grep topResumedActivity'
# topResumedActivity=...com.google.android.googlequicksearchbox/...ContextualSearchEntrypoint

grep -h StarlightDTF /data/adb/lspd/log/verbose_*.log | tail -1
# StarlightDTF: handle long-press -> CTS started=true haptic=true

# 300 ms hold must not trigger
adb shell input swipe 540 2385 540 2385 300
# no new "handle long-press" line

adb shell dumpsys vibrator_manager | grep -A1 'com.android.systemui' | tail
# effect ... duration: 23ms ... usage: TOUCH | com.android.systemui ... Step=18ms
```

The `cts-handle-longpress-v1.2.png` screenshot in `artifacts/` is the verified
Circle to Search entrypoint on `dd89fda1` (1080x2400, 2026-11-09). The older
`cts-handle-longpress.png` is the v1.1 evidence.

## Artifacts

| file | notes |
|---|---|
| `artifacts/Starlight-DoubleTap-CTS-v1.2.apk` | current build, versionCode 3 / versionName 1.2; 450 ms + haptic |
| `artifacts/Starlight-DoubleTap-CTS-v1.1.apk` | previous build, versionCode 2 / versionName 1.1 |
| `artifacts/Starlight-DoubleTap-Lockscreen-v1.0.apk` | original double-tap-only v1.0, preserved |
| `artifacts/cts-handle-longpress-v1.2.png` | CTS entrypoint screenshot (v1.2) |
| `artifacts/cts-handle-longpress.png` | CTS entrypoint screenshot (v1.1) |
| `artifacts/SHA256SUMS` | checksums |

Build from source with `./build.sh` (JDK 8+, `/tmp/sdk/bt/android-15`,
`/tmp/sdk/pf/android-35/android.jar`, `/tmp/sdk/api-82.jar` defaults).
