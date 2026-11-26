# V10 live fixes — power long-press delay + media island vs cutout

Device: `dd89fda1` (sweetin, ColorOS 17 Starlight V10, rev5 super installed).
Mode: root ADB, read-only diagnosis + one reversible settings change. No reboot,
no flash, no wipe, no fastboot, no module, no bind mount, no SELinux change.

## State
task: v10-power-island
status: partial — A fixed live, B blocked (needs platform-signed SystemUI)
last_verified: `settings get global power_button_long_press_duration_ms` -> `250`;
`dumpsys window policy` -> `mLongPressOnPowerAssistantTimeoutMs=250`;
`cmd overlay lookup com.android.systemui com.android.systemui:dimen/capsule_layout_max_height` -> `30.0dip`
next_step: owner physical test of power long-press; bake island dimen (30dip -> 24dip)
in a platform-signed SystemUI in the next image pack

## Task A — power-button long-press delay: FIXED (live, reversible)

Diagnosis (all power-key settings were unset):

```
settings get {system,secure,global} power_button_long_press            -> null/null/null
settings get global power_button_long_press_duration_ms                -> null
cmd overlay lookup android android:integer/config_longPressOnPowerDurationMs -> 500
cmd overlay lookup android android:integer/config_longPressOnPowerBehavior   -> 5
cmd overlay lookup android android:integer/config_veryLongPressOnPowerBehavior -> 0
```

`config_longPressOnPowerBehavior=5` = LAUNCH_ASSISTANT, so AOSP uses
`Settings.Global.POWER_BUTTON_LONG_PRESS_DURATION_MS` (default 500 ms) instead of
the compiled 500 ms. Both `services.jar` and `framework.jar` on this build contain
`power_button_long_press_duration_ms` / `POWER_BUTTON_LONG_PRESS_DURATION_MS`, and
`dumpsys input` shows the Oplus key pipeline feeding the same policy
(`KeyGestureEvent ... KEY_GESTURE_TYPE_TOGGLE_POWER`, `KEYCODE_POWER LongPress=true
VeryLongPress=true`).

Applied:

```
adb shell settings put global power_button_long_press_duration_ms 250
```

Verification (policy re-resolved live, no reboot):

```
settings get global power_button_long_press_duration_ms -> 250
dumpsys window policy ->
  mLongPressOnPowerBehavior=LONG_PRESS_POWER_ASSISTANT
  mLongPressOnPowerAssistantTimeoutMs=250
  mVeryLongPressOnPowerBehavior=VERY_LONG_PRESS_POWER_NOTHING
```

Effect: long-press threshold 500 ms -> 250 ms (half the perceived delay).

Revert: `adb shell settings delete global power_button_long_press_duration_ms`

Notes:
* Namespace is **global**, not system/secure — that is the key the framework reads.
* Presentation is still Oplus `StrategyManager` (`StrategyShutdown`,
  `StrategyPowerKeyEndCall`, `KeyLongPressBaseStrategy`); the timeout itself is the
  framework value above, so this is the correct lever.

## Task B — media island / big circle vs camera cutout: BLOCKED (no native static fix)

Framework cutout is still correct and untouched:

```
dumpsys display -> cutout DisplayCutout{insets=Rect(0, 93 - 0, 0)
  boundingRect Rect(507, 0 - 573, 93) path M -24.5 51.75 a 24.5 24.5 0 1 0 49 0 a 24.5 24.5 0 1 0 -49 0 Z}
ro.oplus.display.screenhole.positon = 507,40:573,123
```

Live evidence with Metrolist `PLAYING(3)` (new screenshot):
`logs/v10-island-before.png` (also `logs/island-native/evidence/v10-island-before-art30dp.png`,
sha256 `fd204ec8bf15c099b7845048821820ce1dda4599c4c1b18159b5646cdfde4ebc`).
Measured on-device: black ring + brackets span x 498–580, y 40–109 (83 x 70 px)
around the 66 x 93 px hole; the album-art disc is ~83 px = **30 dp x 2.75**.

Root cause pinned to one dimen:

```
cmd overlay lookup com.android.systemui com.android.systemui:dimen/capsule_layout_max_height -> 30.0dip
```

SystemUI computes `seedlingHeight` from `R.dimen.capsule_layout_max_height`
(`com.oplus.systemui.statusbar.seeding.*`), so the disc is 30 dp = 82.5 px while the
physical hole is 24 dp = 66 px. Correct value for a 1:1 fit: **24 dp** (66 px).

Why it still cannot be fixed live:
* `cmd overlay fabricate` takes only encoded numeric type IDs; DIMENSION (0x05) is
  rejected (already tested on this device, see `logs/island-native/REPORT.md`).
  Re-checked: the resource is a dimen, and SystemUI.apk ships **no**
  `res/xml/overlayable.xml`, so even a hand-built dimen RRO is rejected as
  non-overlayable.
* A static RRO that bypasses this must be baked into system/system_ext and applied
  at boot — the ROM is EROFS and read-only, so it needs an image + reboot.
* The only in-place path is a **platform-signed SystemUI** with
  `capsule_layout_max_height = 24dp` (plus bracket/inset checks); no platform key
  is available. Spec: `work/fix-gaps/island-native/platform-signed-systemui-patch-spec.md`.

Residue: `com.android.shell:StarlightIslandTest` exists but is **disabled** (`[ ]`)
from the earlier island test — no effect, not removable via `cmd overlay` without
editing `/data/system` (deliberately not touched).

## Compliance

No reboot, no flash, no wipe, no fastboot, no module/LSPosed/Zygisk, no bind mount,
no `/data` changes. Only `Settings.Global` row added (revert above) and a screenshot.
