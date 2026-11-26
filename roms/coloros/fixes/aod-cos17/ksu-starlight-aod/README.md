# Starlight AOD — ColorOS 17 / sweetin (KernelSU / Magisk)

Standalone module that enables the ColorOS 17 AOD feature gates and keeps the
all-day panoramic AOD runtime flag set. This is the same script that is baked
into the next image (`vendor/bin/starlight-aod.sh` + `starlight-aod.rc`); the
module is the independently-installable delivery path for the current build.

## Why it is needed

1. The port shipped with the OPLUS AOD feature gates at `0`, so the newer
   `com.oplus.aod` 17.001.0024 APK still rendered the legacy AOD page.
2. `SmoothTransitionController.isSupportPanoramicAllDay` is derived from
   panel-feature 217 of `vendor.oplus.hardware.displaypanelfeature`. That HAL is
   not present on the Xiaomi vendor partition, so the flag is always `false` and
   `AodUpdateManager` arms a **5000 ms hide alarm**: the AOD disappears 5 s
   after screen-off. The flag lives in SystemUI memory only.

## What the module does

`starlight-aod.sh` is started by `service.sh` after `sys.boot_completed=1`:

- **One-time, marker-guarded** (`/data/system/starlight-aod.done`): writes the
  26 OPLUS secure AOD gates (AOD enable, full-screen/partial gates, additional
  clock info, panoramic keys, 60 Hz / no 1 Hz LTPO, full-screen AOD state).
  The marker means later user choices are not overwritten.
- **Every boot**: disables 1 Hz LTPO and keeps the panoramic style unless the
  user explicitly chose classic AOD (`Setting_AodState=0`).
- **Every 30 s**: calls
  `dumpsys activity service com.android.systemui/.keyguard.KeyguardService smt userEnablePanoramicAllDay true`
  to keep the in-memory all-day flag set (also covers SystemUI restarts).

No files in `/system` or `/vendor` are modified; everything is runtime settings
plus one marker file.

## Install

1. Copy `starlight-aod-cos17-v1.0.zip` to the device.
2. KernelSU / Magisk app → Modules → Install from storage.
3. Reboot (or run `sh /data/adb/modules/starlight_aod_cos17/service.sh` manually
   from a root shell; the `settings` service must be up).
4. If the AOD home was already open, force-stop `com.oplus.aod` once so it
   re-reads the gates.

Or: `ksud module install /sdcard/starlight-aod-cos17-v1.0.zip`

## Verify

```sh
settings get secure oplus_keyguard_panoramic_aod_support        # 1
settings get secure oplus_keyguard_workshop_aod_support         # 1
settings get secure Setting_AodState                            # 2 (panoramic)
settings get secure Setting_AodClockModeOriginalType_ONEHZ      # 0
dumpsys activity service com.android.systemui/.keyguard.KeyguardService \
  smt userEnablePanoramicAllDay                                  # true
```

Screen off with `input keyevent 26`; the AOD must still be visible after 60 s
(`dumpsys power | grep mWakefulness=` stays `Dozing`), with no
`AodUpdateManager` hide alarm in `dumpsys alarm`.

## Uninstall

Remove the module and reboot. The secure gates remain (they are normal user
settings); the all-day flag reverts to `false` at the next SystemUI start, so the
5 s hide behavior returns if the HAL is still absent.

## Files

- `module.prop`
- `service.sh` — boot wait + background launcher
- `starlight-aod.sh` — copied from `../starlight-aod.sh` (single source of truth)
- `build.sh` — copies the script and rebuilds the zip
