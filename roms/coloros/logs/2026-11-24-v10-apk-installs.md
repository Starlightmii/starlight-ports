# V10 APK Install Report — 2026-11-24

## Scope
Package installation only. No KSU/Magisk/LSPosed modules, no flash, no reboot, no fastboot, no wipe. No apps were opened.

## Device
| Field | Value |
|-------|-------|
| Serial | `dd89fda1` |
| Model | M2101K6I |
| Device / product | `sweetin` |
| Android release / SDK | 17 / 37 |
| adb state | `device` (USB) |

## Install results

| # | Source file | Type | Package name | versionName | versionCode | Method | Result | Errors |
|---|-------------|------|--------------|-------------|-------------|--------|--------|--------|
| 1 | `Game Assistant_11.0.4.apk` | single APK | `com.oplus.games` | `11.0.4` | `510000004` | `adb install -r` | SUCCESS | none |
| 2 | `Photos_17.24.84.apk` | single APK | `com.coloros.gallery3d` | `17.24.84` | `17024084` | `adb install -r` | SUCCESS | none |
| 3 | `Agent Framework_17.510.20_1234567_261119.apks` | split bundle (10 APKs) | `com.oplus.matrix` | `17.510.20_1234567_261119` | `17510020` | `adb install-multiple -r` | SUCCESS | none |
| 4 | `Mind Pilot_17.5.18_manus_fc6d999_261119.apks` | split bundle (4 APKs) | `com.oplus.aiassistant` | `17.5.18_manus_fc6d999_261119` | `17050018` | `adb install-multiple -r` | SUCCESS | none |

All four installs returned `Success` with exit code 0. No fallback to `pm install-create/write/commit` was needed.

### Split bundle contents
- `Agent Framework.apks` → `base.apk` + `split_config.{arm64_v8a,bn,en,gu,kn,mr,ta,te,xxhdpi}.apk` (all 10 installed; no metadata files present).
- `Mind Pilot.apks` → `base.apk` + `split_config.{arm64_v8a,en,xxhdpi}.apk` (all 4 installed; no metadata files present).

Bundles were extracted to `/tmp/opencode/agent-framework-apks/` and `/tmp/opencode/mind-pilot-apks/`. Package names/versions were read from each APK's binary `AndroidManifest.xml` with a local AXML parser (`/tmp/opencode/axml_pkg.py`) because no `aapt` was available on the host.

## Verification

### Required filtered package listing
`adb shell 'pm list packages | grep -iE "game|assistant|photos|agent|mind|pilot"'`:
```
package:com.oplus.aiassistant      <- Mind Pilot (installed)
package:com.coloros.accessibilityassistant
package:com.coloros.gamesettings
package:com.coloros.floatassistant
package:com.coloros.lockassistant
package:com.coloros.assistantscreen
package:com.oplus.games            <- Game Assistant (installed)
```
Note: the keyword filter does not match the real package names of Photos (`com.coloros.gallery3d`) or Agent Framework (`com.oplus.matrix`), so those two were verified separately by exact package name below.

### Exact-name verification (all four present)
```
package:com.oplus.games
package:com.coloros.gallery3d
package:com.oplus.matrix
package:com.oplus.aiassistant
```

Active package sections from `dumpsys package` match the installed versions:
- `com.oplus.games` → `versionName=11.0.4`, `versionCode=510000004`
- `com.coloros.gallery3d` → `versionName=17.24.84`, `versionCode=17024084`
- `com.oplus.matrix` → `versionName=17.510.20_1234567_261119`, `versionCode=17510020`
- `com.oplus.aiassistant` → `versionName=17.5.18_manus_fc6d999_261119`, `versionCode=17050018`

### Play Store
`com.android.vending`: PRESENT (unchanged)
- `versionCode=82275402 minSdk=23 targetSdk=33`
- `versionName=22.7.54-23 [2] [PR] 371265832`

## Summary
4/4 installs succeeded, 0 errors. Play Store present and unchanged. No apps launched; no ROM/build files modified.
