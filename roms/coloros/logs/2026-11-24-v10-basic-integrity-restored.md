# V10 live — Basic integrity restored — 2026-11-24

Device: `dd89fda1` (sweetin / M2101K6I) · ColorOS 17 Starlight V10 · kernel `4.14.357-reforge-gc216b1fe2466` · build `CP2A.260605.016` / `Starlight-test`.

## Result

**MEETS_BASIC_INTEGRITY: PASS** (user-confirmed in Play Integrity API Checker after the actions below).

## What broke it

The OMK 1.3.5 + Duck ToolBox 0.2.2 test bootlooped at the Find X logo. Crash log showed a system_server restart loop and an init abort in `RunService` during `class_start`; `OhMyKeymint` also logged `sys.boot_completed` read failures. Recovery was via adb root while stuck at bootanim (adbd was up, context `u:r:ksu:s0`).

Both modules were disabled by creating `disable` files:

```
/data/adb/modules/oh_my_keymint/disable
/data/adb/modules/duck-toolbox/disable
```

Reboot then completed (`sys.boot_completed=1`, SystemUI up in ~150 s).

After reboot the Kaorios PIF props were gone (the app applies them with root at runtime; it has no boot daemon), so the fingerprint reverted to `Redmi/sweetin/sweetin:17/...` and Basic integrity was lost.

## Restore steps (live, reversible)

1. Runtime SELinux Enforcing + labels (from the earlier enforcing log):

```
setenforce 1
chcon u:object_r:ion_device:s0 /dev/ion
chcon -R u:object_r:vendor_audio_data_file:s0 /data/vendor/dolby
```

2. PIF props re-applied via KernelSU `resetprop` (values taken from Kaorios `Pif-props.json`):

```
ksud resetprop ro.product.manufacturer Google
ksud resetprop ro.product.brand google
ksud resetprop ro.product.model "Pixel 6a"
ksud resetprop ro.product.name bluejay_beta
ksud resetprop ro.product.device bluejay
ksud resetprop ro.build.fingerprint "google/bluejay_beta/bluejay:CANARY/ZP11.260918.007/16484274:user/release-keys"
ksud resetprop ro.build.version.security_patch 2026-10-05
ksud resetprop ro.product.first_api_level 32
```

Verified: `ro.build.fingerprint` = Pixel 6a bluejay beta, `ro.product.model` = Pixel 6a, brand = google, security patch = 2026-10-05.

3. Play Store storage cleared (`pm clear com.android.vending`) because Finsky logged `IntegrityException: User needs to (re)enter credentials` during the token request.

4. Play Integrity API Checker (`gr.nikolasspyr.integritycheck`) re-run → **MEETS_BASIC_INTEGRITY passes**.

## Notes / caveats

- These props are in-memory only; they will revert on next reboot. A `service.d` boot script or a PIF module is required for persistence.
- `gms_certified_props.json` (Pixel 6a bluejay) is still in place, so Navi stays visible in Play Store.
- OMK 1.3.5 + Duck 0.2.2 must stay disabled; that combination bootloops on this build even though it worked on 2026-11-15. Likely conflict with the current Zygisk Next / Shamiko / FuseHide / LSPosed stack or with Kaorios keybox files written into the OMK module dir.
- STRONG/DEVICE integrity are not claimed; keybox injection came from OMK `soterta-svc`, which is currently disabled.

## Current live state

```
sys.boot_completed           1
getenforce                   Enforcing (runtime)
SELinux labels               /dev/ion ion_device, /data/vendor/dolby vendor_audio_data_file
ro.build.fingerprint         google/bluejay_beta/bluejay:CANARY/ZP11.260918.007/...
KSU modules enabled          zygisksu, zygisk_lsposed, zygisk_shamiko, zygisk_fusehide
KSU modules disabled         oh_my_keymint, duck-toolbox
Basic integrity              PASS
```
