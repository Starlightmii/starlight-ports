# MiuiCamera v2 bake-in (AxionOS 2.9 sweet)

Reference folder for installing **MiuiCamera** (`com.android.camera`) into the
ColorOS 17 **v2** system image as a privileged system app.

This folder is the single source of truth: the APK and both config XMLs here are
byte-identical to the AxionOS 2.9 sweet build that was verified to open and
capture on ColorOS 17 without the OPLUS `Canvas` crashes.

## What gets baked

| File in the image | Source here | Mode | SELinux |
|---|---|---|---|
| `/system/priv-app/MiuiCamera/MiuiCamera.apk` | `system/priv-app/MiuiCamera/MiuiCamera.apk` | 0644 | `u:object_r:system_file:s0` |
| `/system/etc/permissions/privapp-permissions-MiuiCamera.xml` | `system/etc/permissions/privapp-permissions-MiuiCamera.xml` | 0644 | `u:object_r:system_file:s0` |
| `/system/etc/sysconfig/miuicamera-hiddenapi-package-allowlist.xml` | `system/etc/sysconfig/miuicamera-hiddenapi-package-allowlist.xml` | 0644 | `u:object_r:system_file:s0` |

Recorded APK identity:

- package `com.android.camera`
- versionName `4.5.003000.2`, versionCode `450030002`
- minSdk 29, targetSdk 31, `extractNativeLibs=false`, no `sharedUserId`
- 108,368,332 bytes
- sha256 `21de5c4c6e57883a2c3f76c6743c6a9cf8841b3f0f79e1abf2576dee959cd04c`

The OLD `My Collected data/MiuiCamera_6.8_Sweet_R1_By_mostafameesr.apk`
(v6.8.001770.0) is **not** used: it reflects internal OPLUS `Canvas` APIs that do
not exist on ColorOS 17 and crashes. Keep the file, do not bake it.

## Where the source came from

Pulled from **AxionOS 2.9 sweet** `/system/priv-app/MiuiCamera/` plus its two
config files (`privapp-permissions-miuicamera.xml`,
`miuicamera-hiddenapi-package-allowlist.xml`). Host working copy:
`/home/starlight/.cache/work/axion_miuicamera.apk`. The copy in this folder was
verified with `sha256sum` to match it exactly and was not modified or re-signed.

## Usage

```bash
# plan only, no writes:
./bake-in.sh --dry-run

# install into an extracted system tree (either layout works):
./bake-in.sh /path/to/extracted/system
./bake-in.sh /path/to/super-tree        # .../system is auto-detected

# also write the prop snippet:
./bake-in.sh --props-out /tmp/miuicamera-identity.prop /path/to/tree
```

The script sha256-compares before writing, so re-running prints `unchanged` and
touches nothing. It only writes inside the tree you pass; donor images and the
fix folder's sources are never modified. It also refuses to run if the source
APK's sha256 differs from the recorded Axion build (override only with
`--allow-apk-mismatch`).

## Identity props required by the v2 build

MiuiCamera's built-in device-model guard force-closes the app
("the camera version you're using isn't compatible with your device model",
`exit_version_hint`). It was satisfied live on 2026-11-01 by these props plus a
**fresh process** — so they must exist in the image before the app first starts:

```properties
ro.product.device=sweet
ro.product.model=M2101K6G
ro.product.name=sweet_global
ro.product.marketname=Redmi Note 10 Pro
ro.product.brand=Xiaomi
ro.product.manufacturer=Xiaomi
ro.product.mod_device=sweet
ro.product.board=bengal
ro.hardware=qcom
ro.build.product=sweet
```

For the auxiliary lenses, the vendor side must expose the package too (already
done by `post-fs-data.sh` in the KSU path; for the image, put these in the
vendor property set):

```properties
vendor.camera.aux.packagelist=android,com.android.camera,com.oneplus.camera,com.oppo.camera,com.oplus.engineercamera,com.oplus.camera
persist.vendor.camera.privapp.list=com.android.camera,com.oneplus.camera,com.oppo.camera,com.oplus.engineercamera,com.oplus.camera
```

> **Known conflict, deliberately not resolved here.** `goal.md` §3.1 locks the
> project identity to `sweetin` / `M2101K6I`, while the camera guard was only
> satisfied with `sweet` / `M2101K6G`. `bake-in.sh` does not edit `build.prop`;
> it emits the guard set as a snippet (`--props-out`) so the v2 build owner can
> decide how both identities coexist. Until that decision is recorded, the guard
> props are a documented deviation from §3.1.

## Verification plan for the v2 image

Before packaging:

1. Run `bake-in.sh` against the extracted system tree; re-run to confirm
   `unchanged` for all three files.
2. `sha256sum <tree>/priv-app/MiuiCamera/MiuiCamera.apk` → must equal
   `21de5c4c6e57883a2c3f76c6743c6a9cf8841b3f0f79e1abf2576dee959cd04c`.
3. Both XMLs present and non-empty (sha256 values in `manifest.yaml`).
4. `fs_config` entries and `u:object_r:system_file:s0` labels present on all
   three files; verify with `getfattr -d -m -` after repack.
5. The ten guard props are in `build.prop` before first boot.

After the image is built and DSU-tested (separate task):

- `dumpsys package com.android.camera` → `codePath=/system/priv-app/MiuiCamera`,
  `SYSTEM_CAMERA` and `WRITE_SECURE_SETTINGS` granted.
- Cold start: no `exit_version_hint` dialog; photo capture on s5khm2; aux lenses
  visible; front imx471 captures.
- `logcat`: no OPLUS `Canvas` `NoSuchMethodError`, no camera `avc:` denials.

## Files

| File | Role |
|---|---|
| `bake-in.sh` | idempotent image-tree installer + prop emitter |
| `manifest.yaml` | machine-readable record (hashes, props, verification) |
| `system/.../MiuiCamera.apk` | the verified Axion APK |
| `system/etc/permissions/...xml` | priv-app permission whitelist |
| `system/etc/sysconfig/...xml` | hidden-API allowlist |
| `build.sh`, `module.prop`, `post-fs-data.sh` | secondary KSU-module path (testing-stage) |
