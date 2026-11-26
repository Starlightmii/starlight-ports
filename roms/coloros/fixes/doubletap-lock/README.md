# Starlight Double-Tap Lock — ColorOS 17 / sweetin

Standalone KernelSU / Magisk module that fixes **double-tap-to-turn-off** on the
ColorOS 17 port.

## Root cause (verified on device `dd89fda1`)

`com.android.launcher.settings.LauncherSettingsUtils.k()` returns the Launcher
preference `is_double_click_lock` **only when** the OPLUS global flag
`gesture_newdoubletap_support` is `0`:

```java
return f1637c ? this.a : launcherPref;   // f1637c = gesture_newdoubletap_support
```

The port ships with `gesture_newdoubletap_support=1`, so the Settings switch
writes a preference that the double-tap handler never reads. At the same time
the settings observer rewrites `oplus_customize_gesture_double_touch_off_launcher`
and the preference back, which is why the switch appears to reset.

Pinning the global flag to `0` makes the Launcher preference authoritative.

There are **two** independent double-tap-to-turn-off paths on this ROM:
- **Launcher / home screen** — uses `gesture_newdoubletap_support=0` + the
  Launcher preference `is_double_click_lock` (handled above).
- **Lockscreen / keyguard** — `OplusDoubleClickSleep` reads
  `oplus_customize_gesture_double_touch_off` directly. That key must be `1`
  for double-tap-to-sleep to work on the lockscreen.

The module sets `oplus_customize_gesture_double_touch_off=1` so both paths are
covered (earlier build used `0`, which fixed home but left the lockscreen off).

## What the module does

- `post-fs-data.sh` (first install only, marker-guarded): sets
  `is_double_click_lock=true` in
  `/data/user_de/0/com.android.launcher/shared_prefs/com.android.launcher_unique_shared_prefs.xml`,
  preserving uid `10144`, gid `10144`, mode `0660` and SELinux context
  `u:object_r:app_data_file:s0:c512,c768`.
- `service.sh`: after boot writes and re-asserts every 10 s:

| namespace | key | value |
|---|---|---|
| global | `gesture_newdoubletap_support` | `0` |
| secure | `oplus_customize_gesture_double_touch_off` | `1` |
| secure | `oplus_customize_gesture_double_touch_off_launcher` | `1` |

The loop re-asserts the global flag and both secure keys. The Launcher
preference is left alone after first install, so turning the switch **off**
stays off across reboots.

## Install

1. Copy `starlight-doubletap-lock-v1.0.zip` to the device.
2. KernelSU / Magisk app → Modules → Install from storage → select the zip.
3. Reboot (required for `post-fs-data.sh`; without it the module still applies
   the settings at the next `service.sh` start).

Or from a root shell: `ksud module install /sdcard/starlight-doubletap-lock-v1.0.zip`

## Verify

```sh
settings get global gesture_newdoubletap_support                    # 0
settings get secure oplus_customize_gesture_double_touch_off        # 1 (lockscreen double-click-sleep)
settings get secure oplus_customize_gesture_double_touch_off_launcher # 1
grep -o 'is_double_click_lock" value="[a-z]*"' \
  /data/user_de/0/com.android.launcher/shared_prefs/com.android.launcher_unique_shared_prefs.xml
# double-tap the lock screen/home screen -> dumpsys power shows Dozing
dumpsys power | grep mWakefulness=
```

Toggle the Launcher switch off and on again: it must keep its state, and
double-tap-to-sleep must follow it.

## Uninstall

Remove the module in KernelSU/Magisk and reboot. The global flag keeps the last
value written; set it back manually if you want the stock behavior:

```sh
settings put global gesture_newdoubletap_support 1
```

## Files

- `module.prop`
- `post-fs-data.sh`
- `service.sh`
- `build.sh` — rebuilds `starlight-doubletap-lock-v1.0.zip`

## Related SystemUI LSPosed module

`lsposed-doubletap-fix/` is the separate SystemUI-scoped LSPosed module. It
keeps the keyguard double-tap path alive and, as of v1.2 (2026-11-09), also
starts **Circle to Search** after a 450 ms hold of the gesture handle and plays
a subtle 18 ms haptic tick. See `lsposed-doubletap-fix/README.md` and its
`manifest.yaml`.
