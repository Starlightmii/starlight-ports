# V10 global app recovery — 2026-11-24

Live-device recovery pass following `2026-11-24-v10-global-app-inventory.md`. Device writes restricted to enabling/installing useful Global OnePlus apps only. No KSU modules, no flash/reboot/fastboot/wipe, no push into system partitions.

## Device

| Field | Value |
|---|---|
| Serial | `dd89fda1` (usb:1-2, product:sweetin, model:M2101K6I, sweetin) |
| Date | 2026-11-24 |

## Step 1 — AndroidAutoStub enable ✅

`pm list packages | grep -i androidauto` returned nothing because the package does not contain "androidauto" in its name. It was located via the disabled-package list (inventory line 33).

```
$ adb shell "pm list packages | grep -i androidauto"
(no output)
$ adb shell "pm list packages -d | grep -i -E 'gearhead|androidauto|projection'"
package:com.google.android.projection.gearhead
$ adb shell "pm enable --user 0 com.google.android.projection.gearhead"
Package com.google.android.projection.gearhead new state: enabled
```

Verification:

| Check | Result |
|---|---|
| `pm list packages \| grep -i gearhead` (enabled) | `package:com.google.android.projection.gearhead` ✅ |
| `pm list packages -d \| grep -i gearhead` (disabled) | no output ✅ |

Source: already installed-but-disabled on live V10; no install needed.

## Step 2 — AppBooster install attempt ❌ → MANUAL

Source APK located by targeted tar TOC scan (no whole-archive extract) of
`/run/media/starlight/Data Storage/StarlightPorts-backup/ports/DNA_V2_FINAL.tar.zst`:

```
DNA_V2_FINAL/system_ext/priv-app/AppBooster/AppBooster.apk
```

Extracted only that member:

```
$ tar --zstd -xf "$ARCH" -C /tmp/opencode/appbooster \
    "DNA_V2_FINAL/system_ext/priv-app/AppBooster/AppBooster.apk"
$ ls -lh ...AppBooster.apk   → 4.5M
$ md5sum ...AppBooster.apk   → c2cb39da6f41567657a4886856f32e2a
```

Install attempt and exact failure:

```
$ adb install -r /tmp/opencode/appbooster/DNA_V2_FINAL/system_ext/priv-app/AppBooster/AppBooster.apk
Performing Streamed Install
adb: failed to install .../AppBooster.apk: Failure [INSTALL_PARSE_FAILED_BAD_SHARED_USER_ID:
Reconciliation failed...: Reconcile failed: Reconcile failed: Non-preload app
com.oplus.appbooster signed with platform signature and joining shared uid: android.uid.system]
EXIT=1
```

Root cause: `com.oplus.appbooster` is a `system_ext/priv-app` signed with the platform signature that joins shared UID `android.uid.system`. Android rejects a plain `adb install` for such a non-preload app (cannot reconcile the shared user/profile with the platform-signed UID).

Action per task rules: **do NOT push into system, do NOT use modules.** Recorded failure and marked **MANUAL** for a future baked build (push `AppBooster.apk` to `/system_ext/priv-app/AppBooster/` with matching owner/mode/SELinux + `restorecon` at build time, then verify `pm path com.oplus.appbooster`). No live system writes made.

## Step 3 — SAFE candidate recheck (read-only) ⏭️

Inventory conclusion holds: no SAFE candidate exists to install. Verified live state of remaining candidates:

| Package | Live state | Action |
|---|---|---|
| `com.google.android.gms.policy_sidecar_aps` | MISSING | SKIP — GmsCore split component, not a standalone useful app |
| `com.google.android.googlequicksearchbox` | installed | SKIP |
| `com.android.vending` | installed | SKIP |
| `com.google.android.gsf` | installed | SKIP |
| `com.google.ar.core` | installed | SKIP |
| `com.coloros.filemanager` | installed | SKIP |
| `com.microsoft.appmanager` | installed | SKIP |
| `com.oplus.obrain` | installed | SKIP |

The remaining missing donor packages are CN-region AI plugins / Sogou IME / RROs / fsverity metadata (excluded by inventory scope) and the GMS sidecar above. None is a SAFE, non-system-signature, useful global app installable by `adb install`. No additional installs attempted.

## Summary

| # | Package | Source | Result | Mark |
|---|---|---|---|---|
| 1 | `com.google.android.projection.gearhead` (AndroidAutoStubCN) | already installed, disabled | enabled via `pm enable --user 0`, verified | ✅ DONE |
| 2 | `com.oplus.appbooster` (AppBooster) | `DNA_V2_FINAL/system_ext/priv-app/AppBooster/AppBooster.apk` (md5 `c2cb39da6f41567657a4886856f32e2a`) | `adb install -r` failed: `INSTALL_PARSE_FAILED_BAD_SHARED_USER_ID` (platform signature + `android.uid.system`) | ❌ MANUAL (baked build) |
| 3 | `com.google.android.gms.policy_sidecar_aps` | DNA archive (GmsCore split) | MISSING, not standalone — no action | SKIP |

Device writes this session: one `pm enable --user 0`; one failed `adb install -r` (no state change). No modules, no system pushes, no reboot/fastboot/wipe.
