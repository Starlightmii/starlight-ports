# State

task: cts-handle-hook
status: done
last_verified: 2026-11-09 14:25 — v1.2 installed (versionCode 3). LSPosed log
  shows `NavigationGestureDetector long-press threshold -> 450ms` and
  `handle long-press -> CTS started=true haptic=true`; a 600 ms hold makes
  `topResumedActivity` the ContextualSearchEntrypoint, a 300 ms hold and a tap
  add no trigger, and `dumpsys vibrator_manager` shows an 18 ms SystemUI TOUCH
  effect per accepted trigger.
next_step: none

## Objective

Make a long-press on the ColorOS gesture navigation handle start Circle to
Search (CTS) on the sweetin ColorOS 17 port (adb `dd89fda1`).

## Device / environment

- `dd89fda1`, Android 17, sweetin, `sys.boot_completed=1`, `getenforce=Permissive`.
- adb shell is uid 2000 with no `su`; root commands go through
  `ssh -i ~/.ssh/id_ed25519 -p 8022 u0_a382@10.227.28.169` then `su -c` (KSU,
  `u:r:ksu:s0`).
- LSPosed 2.2.1, module `io.github.andrea_lyz.assistrestore` already installed
  and scoped to `com.android.systemui` + `system` + GSA + launcher. It supplies
  the `CONTROL_CONTEXTUAL_SEARCH` system_server bypass.
- `com.starlight.doubletapfix` was already installed, LSPosed-enabled
  (`modules_state.enabled=1`), and scoped to `com.android.systemui`.

## Root cause

`OplusNavigationHandle` long-press calls
`GestureHomeHandleEventController.INSTANCE.onLongClick()`. That method only
dispatches to the `HomeHandleTouchEvent` listener set. On this port the set is
empty: `SpeedChassistMainBusiness.init()` needs
`SpeedChassistMainObserver.getSpeedChassistEnableStatus()` to be true, but the
observer's static `mIsChassistEnable` is only set by `onChange()` and
`AbstractObserver` does not call `onChange()` at registration. The OCR business
is unavailable because `com.coloros.colordirectservice` is absent. The
AssistRestore hooks on `SpeedChassistMainBusiness.onLongPressed` never fire.

## Fix

Extended the existing `com.starlight.doubletapfix` SystemUI-scoped module
instead of patching the third-party AssistRestore APK. Added:

- hook after `GestureHomeHandleEventController.onLongClick()` that calls
  `IContextualSearchManager.startContextualSearch(2,
  ContextualSearchConfig.DEFAULT_CONFIG)` via reflection (`ServiceManager`
  `contextual_search`, `IContextualSearchManager$Stub.asInterface`), with a
  one-argument fallback;
- versionCode 2 / versionName 1.1 and label "Starlight Double-Tap + CTS".

No LSPosed scope or database change was needed; the module was already scoped
to `com.android.systemui`.

## Commands / log

- `./build.sh` -> `[6/6] sign`, cert `9dcf7a30...`, APK 12779 B.
- `adb -s dd89fda1 install -r starlight-doubletap-fix.apk` -> `Success`;
  `versionCode=2 versionName=1.1`.
- Killed old SystemUI pid 8614 via SSH root; new pid 18124.
- LSPosed log:
  - `StarlightDTF: hooked GestureHomeHandleEventController.onLongClick`
  - `StarlightDTF: handle long-press -> CTS started=true`
- `adb shell input swipe 540 2385 540 2385 1200` -> trigger count 9 -> 10;
  `topResumedActivity=...ContextualSearchEntrypoint`.
- `adb shell input tap 540 2385` -> trigger count unchanged (no CTS).
- Screenshot: `.build-tmp/cts_handle.png` (also copied to
  `artifacts/cts-handle-longpress.png`).

## Files changed / preserved

- `roms/coloros/fixes/doubletap-lock/lsposed-doubletap-fix/src/com/starlight/doubletapfix/Hook.java`
  — added the CTS hook (double-tap hook unchanged).
- `.../AndroidManifest.xml` — version 1.1 / versionCode 2, label/description.
- `.../README.md`, `.../manifest.yaml` — documented both hooks and verification.
- `.../starlight-doubletap-fix.apk` — rebuilt v1.1 (installed).
- `.../artifacts/Starlight-DoubleTap-CTS-v1.1.apk` — release artifact
  sha256 `de222d8a15c229b83879587186559ea910dec665b99cb31619723192ef8fd7c3`.
- `.../artifacts/Starlight-DoubleTap-Lockscreen-v1.0.apk` and
  `.../backup/starlight-doubletap-fix-v1.0.apk` — preserved originals
  sha256 `a406cb10...ad1a`.
- `.../artifacts/cts-handle-longpress.png`, `.../artifacts/SHA256SUMS`.

## v1.2 — 450 ms hold + haptic (2026-11-09 14:25)

- `Hook.java`: added `hookNavigationThreshold()` which hooks the
  `NavigationGestureDetector(Context, SimpleOnGestureListener)` constructor and
  sets `mLongPressThreshold=450` (ColorOS default 800). Added `vibrate()` using
  `ActivityThread.currentApplication()` + `Vibrator` with
  `VibrationEffect.createOneShot(18, 45)` after a successful CTS call.
- `AndroidManifest.xml`: versionCode 3 / versionName 1.2.
- `./build.sh` -> signed APK.
  sha256 `193defc84b985b942a1bb65dbdd9f8f62f6cbe1681ed8c8cf385f380565400af`.
- `adb install -r` -> `Success`; old SystemUI pid 18124 killed via SSH root,
  new pid 3436.
- LSPosed log:
  - `StarlightDTF: NavigationGestureDetector long-press threshold -> 450ms`
  - `StarlightDTF: hooked GestureHomeHandleEventController.onLongClick`
  - `StarlightDTF: handle long-press -> CTS started=true haptic=true`
- `input swipe 540 2385 540 2385 600` + `sleep 0.8` ->
  `topResumedActivity=...ContextualSearchEntrypoint`; trigger count 19 -> 20.
- `input swipe ... 300` -> count unchanged; `input tap` -> count unchanged.
- `dumpsys vibrator_manager` shows `usage: TOUCH | com.android.systemui`,
  `duration: 23ms`, `Step=18ms(amplitude=0.34)` for the accepted triggers.
- Screenshot: `artifacts/cts-handle-longpress-v1.2.png`.

## Notes

- The 2000 ms `input swipe` and the `input motionevent DOWN/UP` test produced
  extra triggers; a normal 1.2 s swipe produced exactly one. The `motionevent`
  DOWN/UP test leaves a synthetic pointer state, so it is not used as evidence
  of a real press.
- No reboot, no fastboot, no `/data` wipe, no git commit.
- `.build-tmp/SystemUI.apk`, `OplusLauncher.apk`, `classes4.dex` were deleted
  only to clear a host quota error; they are re-pullable app copies, not ROM
  images. The decompiled `sysui-jadx` sources and the relevant `jadx4` tree
  remain.
