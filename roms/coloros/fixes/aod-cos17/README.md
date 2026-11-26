# ColorOS 17 AOD on sweetin

**Status:** runtime-applied and verified on `dd89fda1` (V8, 2026-11-06).
**Image changes:** none for V8. `starlight-aod.sh` + `starlight-aod.rc` are the
first-boot path for the next build.

## Symptom

The ColorOS 17 AOD APK (`com.oplus.aod` 17.001.0024, installed as an updated
system app over `/oem/app/Aod` 17.001.0021) opened, but its home screen looked
like the old ColorOS AOD page — an on/off switch and a clock list, with no
"Full-screen AOD", "Partial screen", or "Seamless" sections.

## Root cause

The AOD app does not get its ColorOS 17 layout from its APK version or from a
Settings activity. It branches at runtime on OPLUS secure settings:

| `settings put secure …` | Effect on `AodHomeActivity` |
|---|---|
| `oplus_keyguard_panoramic_aod_support 1` | Full-screen AOD / Partial screen cards + Display settings |
| `oplus_keyguard_workshop_aod_support 1` | "Seamless" section |
| `full_screen_aod 1` alone | no change |
| all 26 keys in `apply.sh` | complete ColorOS 17 AOD home |

On this port the gates were `0`, so even the newer APK rendered the legacy
layout. `com.oplus.aod.util.CommonUtils.isSupportFullAod()` reads
`oplus_keyguard_panoramic_aod_support`; `isSupportInspirationAod()` reads
`oplus_keyguard_workshop_aod_support` plus the OS-version/inspiration checks.

## Entry routing (verified correct, no change needed)

- Settings has no AOD fragment. Settings → *Home screen, Lock screen & style*
  opens `com.oplus.wallpapers/.personal.PersonalActivity`; its `AODCardView`
  hardcodes `com.oplus.aod.activity.AodEntryActivity` → `AodHomeActivity`
  (or `RamlessHomeActivity`).
- Settings search `aod` also resolves to
  `com.oplus.aod/.activity.AodHomeActivity`.
- 17.001.0021 and 17.001.0024 have the same activities and the same
  `AodHomeActivity` UI (verified by a temporary downgrade); version is not the
  variable.

## Apply / verify / revert

```sh
./apply.sh dd89fda1                 # writes the 26 keys, backs up secure settings
./apply.sh dd89fda1 --show          # print current values
./apply.sh dd89fda1 --revert        # gates off -> legacy home returns
```

Restart the app after apply/revert:

```sh
adb -s dd89fda1 shell am force-stop com.oplus.aod
adb -s dd89fda1 shell am start -n com.oplus.aod/.activity.AodHomeActivity
```

Expected: "Full-screen AOD" / "Partial screen" cards, "Display settings", and
the "Seamless" section. Screen-off (`input keyevent 26`) must go to
`mWakefulness=Dozing` and show the AOD clock.

## Notes

- Secure settings persist across reboots; they are lost only on a userdata
  wipe. Bake `starlight-aod.sh` + `starlight-aod.rc` into vendor (same pattern
  as `fixes/cts-role-fix`) to restore them on first boot.
- `My Collected data/aod-fix.sh` had the first two `settings put` commands glued
  on one line and therefore set neither key correctly. Use
  `sweet-rom-porting/scripts/fixed-aod-fix.sh` or `apply.sh` from this folder.
- `My Collected data/AOD_Fix_HOS4.zip` is unrelated: it installs
  `DevicesAndroidOverlay.apk` (`com.miui.systemui.overlay.devices.android`, a
  HyperOS SystemUI overlay with only `ic_media_seamless` and a wallpaper anim).
  It does not set the OPLUS gates.
