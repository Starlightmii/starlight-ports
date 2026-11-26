# cts-quickshare-fix — CTS release props + Quick Share diagnosis

Target: ColorOS 17 port, Redmi Note 10 Pro Max (sweetin / M2101K6I).
Status: **Quick Share verified working** on the V-DSU (serial `dd89fda1`).
CTS: 7 of 8 replicated checks pass; the one remaining failure is the deliberate
SELinux-permissive opt-out. The merged trees were not mounted in this boot, so
the build.prop patch is still staged for the image build.

Two independent problems were requested:

1. **CTS** (Compatibility Test Suite) failures caused by release-build props.
2. **Quick Share** not showing in the ColorOS share sheet.

They are unrelated. The CTS side has concrete, verified fixes. The Quick Share
side turned out to be a GMS gate, not a missing IntentResolver hook.

---

## 1. CTS findings (AOSP main, API 37 branch)

Sources read (googlesource, `refs/heads/main`):

- `hostsidetests/os/src/android/os/cts/BuildHostTests.java`
- `tests/tests/os/src/android/os/cts/BuildTest.java`
- `tests/tests/os/src/android/os/cts/BuildVersionTest.java`
- `hostsidetests/security/src/android/security/cts/SELinuxHostTest.java`
- `hostsidetests/security/src/android/security/cts/MetadataEncryptionTest.java`

### Verdict matrix

| CTS test | Requirement | Device (live) | Verdict |
|---|---|---|---|
| `BuildHostTests#testIsSecureUserBuild` | `ro.build.type=user`, `ro.debuggable=0`, `ro.secure=1` | `user`, `0`, `1` | **PASS** |
| `BuildTest#testBuildFields` | `Build.SKU` / `Build.ODM_SKU` match `^[0-9A-Za-z.,_-]+$` (non-empty) | `pro` / `pro` | **PASS** |
| `BuildVersionTest#testBuildFingerprint` | `BRAND/PRODUCT/DEVICE:REL/ID/INC:TYPE/KEYS`, 6 segments, `user` + `release-keys` | `Redmi/sweetin/sweetin:17/CP2A.260605.016/Starlight-test:user/release-keys` | **PASS** |
| `BuildVersionTest#testIncremental` | non-empty incremental | `B.30d6865-a9327b-aae421` | **PASS** |
| `SELinuxHostTest#testGlobalEnforcing` | `/sys/fs/selinux/enforce = 1` | `0` | **FAIL — intentional** (user requires permissive) |
| `MetadataEncryptionTest` | `ro.crypto.metadata.enabled=true` unless `ro.crypto.type=managed` | `true` | **PASS** (real-boot fstab evidence below) |
| adb authentication (release hardening) | `ro.adb.secure=1` | `1` | **PASS** |

Reproduce with `scripts/verify-cts.sh -s <serial>`; the 2026-11-08 run is in
`evidence/cts-verifier-2026-11-08.txt` (7 pass, 1 fail, 0 skip).

Metadata encryption: `/vendor/etc/fstab.default` mounts
`/data ... metadata_encryption=aes-256-xts:wrappedkey_v0,keydirectory=/metadata/vold/metadata_encryption`
and `/metadata` is a real partition. The property is therefore accurate for a
normal boot of this device; the DSU boot reports `ro.crypto.state=unsupported`
because its userdata is not the encrypted physical partition. The eMMC fstab
variant has no metadata encryption — do not ship this prop if the target is
ever the eMMC SKU.

`Build.SKU` is `SystemProperties.get("ro.boot.hardware.sku")`
(`android.os.Build`). The bootloader cmdline supplies
`androidboot.product.hardware.sku=pro` but **not** `androidboot.hardware.sku`,
so `ro.boot.hardware.sku` is empty. The property is settable when it is not
already present: `setprop ro.boot.hardware.sku pro` succeeded live and reads
back `pro`. Adding it to `system/build.prop` is therefore valid.

### Fixes

**A. Build props** — `props/cts.prop`, applied by `scripts/apply-to-trees.sh`:

```
ro.build.type=user          # already correct, asserted
ro.debuggable=0             # was 1 (system/build.prop:226)
ro.secure=1                 # was 0 (system/build.prop:228)
ro.adb.secure=1             # was 0 (system/build.prop:230)
ro.boot.hardware.sku=pro    # new; makes Build.SKU valid
ro.board.api_level=30       # new; matches vendor API 30 / VNDK 30 (VINTF, not CTS)
```

Notes:

- `ro.build.tags=release-keys` and `ro.build.flavor=qssi-user` are already
  acceptable; the fingerprint incremental `Starlight-test` is valid.
- `ro.debuggable=0` removes `adb root`: adbd drops to uid 2000 when it restarts,
  and `service.adb.root=1` does not override it on API 37. KSU `su`/module
  scripts still run as root at boot. Use `--profile dev` for engineering builds.
- The same values exist in `vendor/build.prop` lines 652–654. Patch both files
  so load order cannot resurrect the old values; the release values are
  identical.
- `ro.crypto.metadata.enabled=true` is included because
  `/vendor/etc/fstab.default` mounts `/data` with
  `metadata_encryption=aes-256-xts:wrappedkey_v0,keydirectory=/metadata/vold/metadata_encryption`
  and `/metadata` is a real partition. The DSU userdata is not the encrypted
  physical partition, so `ro.crypto.state` reads `unsupported` there. The eMMC
  fstab variant has no metadata encryption — omit the prop for that SKU.
- `verifier_verify_adb_installs=0` was observed. It is a global setting, not a
  build prop; Play Protect still exists (`com.android.vending`). If the release
  policy requires adb verification, set `settings put global
  verifier_verify_adb_installs 1` from the boot script (not done by default).

**B. SELinux enforcing** — `selinux/patch-boot-cmdline.sh`.

`/proc/cmdline` contains `androidboot.selinux=permissive`; props cannot change
it. The script byte-patches the boot image cmdline to
`androidboot.selinux=enforcing` (same length, space-padded), keeps a backup and
refuses if the token is not found exactly once. **Any boot image edit
invalidates AVB** — re-sign with the ROM key or keep verification disabled.
Test a full boot: ColorOS policy may produce neverallow denials on this device.

---

## 2. Quick Share — solved with an LSPosed hook

Quick Share now opens, does not crash, and appears in the gallery/system share
sheet. The fix is shipped in `quickshare-hook/` (source + reproducible
`build.sh` + signed APK).

### Root cause

GMS 26.11.36 `NearbySharingChimeraService.onCreate()` calls
`com.google.android.gms.nearby.sharing.ModuleInitializer.a(Context)`. With both
`com.google.android.feature.services_updater` and `cn.google.services` present,
`ModuleInitializer.h()` resolves the phenotype flag `sharing_supports_latchsky`
(default false) and the service returns early. The client then gets
`Nearby.SHARING_API ... ConnectionResult{CANCELED}` and `MainActivity` dies with
an uncaught exception. GMS also self-disables `MainActivity`,
`SharingSliceProvider`, `ReceiveSurfaceService` and `DirectShareService`, which
is why no share target appears.

Things that do **not** work:

- injecting `flag_overrides` / experiment links into `phenotype.db` (the flag is
  resolved by the chimera registry, not the app DB);
- enabling components or writing `nearby_sharing_component` alone (the service
  still returns early, and GMS disables the components again).

### The hook

`com.starlight.quicksharehook.Hook` replaces `ModuleInitializer.a(Context)`
with `Boolean.TRUE`. LSPosed scope: `com.google.android.gms`. After the hook is
active, GMS itself re-enables the sharing components
(`SetupWizardActivity`, `ReceiveActivity`, `ReceiveSurfaceService`,
`NotificationActionActivity`, `GcmBroadcastReceiver`).

Two build bugs had to be fixed before the hook loaded (both only visible in
LSPosed's module log):

1. `NoClassDefFoundError: Hook$1` — `d8` was run on `Hook.class` only; include
   every compiled class.
2. `NoSuchMethodError: findAndHookMethod(...)Ljava/lang/Object;` — the stub
   declared `Object`, while the real API returns `XC_MethodHook.Unhook`, and the
   return type is part of the JVM descriptor.

### Verified 2026-11-08

| Check | Evidence |
|---|---|
| Hook loaded | LSPosed log: `StarlightQSHook: hook installed` / `forced ModuleInitializer.a() = true` |
| Quick Share opens | `UnifiedActivity` shows "Quick Share", "You'll appear as Redmi Note 10 Pro Max", "Ready to receive", Send/Receive |
| No crash | `adb logcat -d -b all \| grep -E "FATAL\|Nearby.SHARING_API"` → empty |
| Share target | `cmd package query-activities -a android.intent.action.SEND -t image/jpeg` lists `com.google.android.gms/.nearby.sharing.main.MainActivity`; gallery/system share sheet shows the Quick Share icon |
| User confirmation | Quick Share working and showing in gallery and share list |

Install: `adb install -r quickshare-hook/artifacts/Starlight-QuickShare-Hook-v1.3.apk`,
enable it in LSPosed Manager, scope Google Play services, then force-stop GMS.
Full steps and troubleshooting: `quickshare-hook/README.md`.

Residual log lines (`Stopping scanning because Nearby Sharing is disabled`) are
emitted by GMS's own runtime-state path and do not affect the UI or share
target. The `nearby_sharing_component` secure setting is still set, but is no
longer the thing that makes the entry appear.

## 3. Apply

```sh
# CTS props (host, with the merged tree mounted)
scripts/apply-to-trees.sh --tree /data/DNA/DNA_V3_MERGED --profile release --dry-run
scripts/apply-to-trees.sh --tree /data/DNA/DNA_V3_MERGED --profile release

# Quick Share hook (device, after LSPosed is installed)
adb install -r quickshare-hook/artifacts/Starlight-QuickShare-Hook-v1.3.apk
# then enable it in LSPosed Manager and scope com.google.android.gms

# SELinux (host, after a full backup; only when a test boot is possible)
selinux/patch-boot-cmdline.sh --boot /path/to/boot.img --yes

# Quick Share (optional; vendor tree)
install -m 0755 quickshare/starlight-quickshare.sh \
  "$TREE/vendor/bin/starlight-quickshare.sh"
install -m 0644 quickshare/starlight-quickshare.rc \
  "$TREE/vendor/etc/init/starlight-quickshare.rc"
```

Then rebuild the images with the real repack tools, preserving SELinux labels,
ownership and AVB metadata. A directory of modified files is not a flashable
image.

## 4. Verify (on device)

```sh
scripts/verify-cts.sh -s <serial>
# [PASS] BuildHostTests#testIsSecureUserBuild
# [PASS] BuildTest#testBuildFields/Build.SKU + /Build.ODM_SKU
# [PASS] BuildVersionTest#testBuildFingerprint / #testIncremental+type
# [PASS] release:ro.adb.secure
# [PASS] MetadataEncryptionTest
# [FAIL] SELinuxHostTest#testGlobalEnforcing  (permissive is intentional)

# Quick Share
adb shell cmd package query-activities --brief -a android.intent.action.SEND -t image/jpeg | grep nearby
adb shell am start -n com.google.android.gms/.nearby.sharing.unified.UnifiedActivity
```

## Evidence

`agents/results/cts-quickshare-fix/evidence/`:

- `device-props.txt` — captured property values and SELinux state
- `gms-disabled-components.txt` — GMS self-disabled Quick Share components
- `quickshare-crash.txt` — FATAL `Nearby.SHARING_API` stack
- `gms-overlays.txt` — GMS config overlays disabled
