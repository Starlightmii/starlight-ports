# 2026-11-01 — sweet cutout values and vendor deep research

Status: research complete; display cutout fix prepared but **not applied**.
TASK-001 remains on hold per the owner.

## Phone state

- ADB came up as root (`dd89fda1`, `uid=0`, context `u:r:su:s0`; `su` not
  needed). It dropped once during a large pull and recovered after re-plug.
  SSH remains the fallback.
- Deleted `/data/DNA/DNA_X9U_DSU` (~12 GB) with owner approval. `/data` now
  has ~30 GiB free.
- Host cleanup: removed the stale `/tmp` backup tree and cache scripts; host
  disk stays tight (~6–7 GiB free), so large intermediate images are kept on
  the phone.

## Vendor deep research (EEA vs MIXM)

The running v1 vendor is sweet **EEA** `V14.0.5.0.TKFEUSF`:

- 3,221 files / 1.7 GB, NFC already stripped, `precompiled_sepolicy` present.
- dt2w: `bin/dt2w.sh`, `etc/dt2w`, `bin/xiaomi-touch`, live node
  `/sys/devices/virtual/touch/touch_dev/double_tap`.
- face HAL: `android.hardware.biometrics.face-service.facehal`,
  `init.svc.vendor.facehal=running`.

Official MIXM `V14.0.9.0.TKFMIXM` vendor was extracted from
`miui_SWEETGlobal_V14.0.9.0.TKFMIXM_b774d114f4_13.0.zip` with the repo's
`sdat2img.py` and compared:

- 3,253 files / 1.7 GB, security patch 2023-11-01 (EEA 2023-10-01).
- Gains composer 2.4, `vendor.xiaomi.hardware.vibratorfeature.service`,
  `vendor.qti.esepowermanager@1.1-service`, `vendor.qti.hardware.perf@2.2`.
- Loses dt2w files, the face HAL and `precompiled_sepolicy`; adds the NFC
  stack and `ro.telephony.default_network=22,22`.
- Both: vintf target-level 5, identical RIL files and camera sensor libs.

Decision: **EEA stays the v2 vendor base** (proven, dt2w, face unlock,
precompiled sepolicy). MIXM is retained as a fallback at
`/data/DNA/BASE_MIXM/vendor.img`
(1,496,313,856 B, ext4, sha256 starts `5d3e175c4f1af55f`).

## Cutout extraction

Axion product and vendor images were extracted from the Axion zip
(EROFS, LZ4 BIG_PCLUSTER), pushed to the phone and loop-mounted:

- `axion_product.img` → `/data/local/tmp/axion_product_mnt`
- `axion_vendor.img` → `/data/local/tmp/axion_vendor_mnt`
- `axion_system.img` → `/data/local/tmp/axion_mnt` (framework-res check)

The cutout is **not** in `framework-res.apk` (empty string on both Axion and
MIUI). It lives in the sweet vendor RRO
`framework-res__ax_sweet__auto_generated_rro_vendor.apk`:

```xml
<string name="config_mainBuiltInDisplayCutout">M -24.5 51.75 a 24.5 24.5 0 1 0 49 0 a 24.5 24.5 0 1 0 -49 0 Z</string>
<string name="config_mainBuiltInDisplayCutoutRectApproximation">M 0,0 H -33 V 93 H 33 V 0 H 0 Z</string>
```

LineageOS `android_device_xiaomi_sweet` (`lineage-22.2`,
`overlay/frameworks/base/core/res/res/values/config.xml`) contains the same
path and explains the 24.5 px radius (24 px physical hole + 0.5 px for
antialiasing). Two independent sources agree exactly.

The active v1 overlay
(`my_product/overlay/android_framework_res_overlay.display.product.24851.apk`,
static, target `android`, priority 700, also duplicated byte-identical in
`/product/overlay`) still has the X9U rectangle
`M 0,0 H -37 V 93 H 37 V 0 H 0 Z`.

## Fix prepared

Path: `roms/coloros/fixes/display-cutout-sweet/`

- `source/…apk` — original donor RRO (sha256 `ba6ac21f…`).
- `patch/strings.xml` — sweet cutout strings.
- `patched/…apk` — rebuilt, zipaligned, signed with a local test key
  (sha256 `79841bb5…`).
- `build.sh`, `apply.sh`, `verify.sh`, `manifest.yaml`, `README.md`.

All other overlay resources are unchanged (`config_availableColorModes`,
`config_defaultRefreshRate`, corner radius, donor status-bar heights).
`verify.sh` passes: signature, static/priority/target, both strings, hash.
`build.sh` was exercised in a scratch copy; `apply.sh` was exercised on a
fake tree (dry run, apply, idempotent rerun).

Not applied to any image or running system. The fix is for the v2 image
build; on-device validation belongs to the next DSU.

## Deferred

- Status-bar heights/corners in the same RRO are still donor values
  (28 dip base + sw buckets, radius 100 px). Sweet device-tree values are
  100 px status bar, 30 dp landscape, 90 px top/bottom corners. Left alone
  to keep this fix scoped to the reported cutout offset.
- TASK-001 (pack v3) not started; owner said "Not yet".

## Addendum — runtime overlay test and packing research (same day)

Runtime RRO test (owner approved): fabricated an overlay targeting `android`
(`cmd overlay fabricate --target android --name sweet_cutout_test ...`) with
the sweet cutout string. After `cmd overlay enable`, `cmd overlay lookup android
android:string/config_mainBuiltInDisplayCutout` returned the sweet circle path —
so the mechanism works on the live ROM. The overlay was then disabled; the
running ROM is unchanged. SystemUI did not visibly re-render the punch-hole
without a boot (DisplayManager caches the cutout per display connect), so final
visual acceptance remains at the first DSU boot.

Packing path: owner chose the **DNA app** (`com.dna.tools`,
v9.0.0-25 "OrcaOnSteroids"). It bundles native arm64 tools — `lpmake`,
`e2fsdroid`, `mkfs.erofs`, `extract.erofs`, `mkfs.f2fs` — and a script engine
(`executor.sh`, `assets/samples/*`). Its executor targets `$DNA_PRO/super.img`
and reads the device super size (8.5 GB). This resolves the earlier blocker
(host x86 only, ~7 GB free; phone had no lpmake).

Donor screenhole prop: donor `my_product/build.prop` carries
`ro.oplus.display.screenhole.positon=679,40:762,123` (typo "positon").
Running v1 does not expose it; v2 must strip it (TASK-004/024) so sweet's
framework cutout governs.

## Addendum — research round 2: camera, dt2w, sepolicy (same day)

Camera baseline (TASK-020 / MiuiCamera):
- Vendor HAL = `android.hardware.camera.provider@2.4-service_64` +
  `camera.qcom.so`; no separate postproc HAL.
- The vendor already ships Xiaomi sensor/module props:
  `persist.vendor.camera.mi.module.info`
  `=WIDE=Samsung_s5khm2_I;FRONT=Sony_imx471_I;ULTRA=Sony_imx355_I;`
  `...module.infoext=DEPTH=GC_gc02m1_I;MACRO=OV_ov5675_I;`
- Default capture activity resolves to `com.google.android.GoogleCameraEngR18F1`
  (GCam); no OPlus main camera is installed.
- `vendor.camera.aux.packagelist` and `persist.vendor.camera.privapp.list`
  list only OPlus apps — `com.xiaomi.camera` must be added for aux sensors.
- Feasibility favourable (sweet QC HAL + MI props already present). To do:
  install MiuiCamera APK from HyperOS/MIUI sweet as priv-app, whitelist privapp
  perms, add `com.xiaomi.camera` to aux + privapp lists, verify all five
  sensors, test via KSU module.

dt2w (TASK-015):
- EEA vendor ships the full stack: `/vendor/bin/dt2w.sh`, `xiaomi-touch`,
  `/vendor/etc/dt2w`, `init.dt2w.rc` → service `dt2w-sh`, and
  `ro.dt2w_switch.device=sweet`.
- Currently disabled: node `double_tap` = 0, `init.svc.dt2w-sh = stopped`.
- dt2w.sh reads `oplus_customize_gesture_double_touch` (fallback: `/vendor/etc/
  dt2w` existence) and calls `xiaomi-touch 14 <onoff>`.
- Enable = `start dt2w-sh` (+ boot persistence) and set the gesture setting.

SELinux / APEX (TASK-029):
- EEA vendor ships `precompiled_sepolicy` (897 KB), `.sha256` files,
  `plat_pub_versioned.cil`, `selinux_denial_metadata`, and vendor_*_contexts.
- Currently permissive; adopt enforcing gradually using denial logs.

### dt2w wiring test (TASK-015, same day)
- Stack verified live: `vendor.xiaomi.hardware.touchfeature@1.0-service` is
  running (pid 1188); `/vendor/etc/init/init.dt2w.rc` defines `dt2w-sh`
  (oneshot, class late_start, trigger on `sys.boot_completed=1`);
  `dt2w.sh` calls `/vendor/bin/xiaomi-touch 14 <onoff>`.
- The gate is the Secure setting `oplus_customize_gesture_double_touch`
  (currently 0). Setting it to 1 before the service runs points
  `xiaomi-touch 14 1`; the ioctl returns 0, but the sysfs
  `double_tap` node does not change (not a reliable status read on this build).
- Direct sysfs writes to `double_tap` do not persist either. Verification must
  be physical (screen off → double-tap wakes).
- Persistence: the Secure setting lives in settings.db, so it survives reboot
  and DSU sessions (shared /data). For a clean-flash v2 build, seed it via a
  provisioning step.
- Device left as found: setting 0, node 0.

### MiuiCamera deep-dive (TASK-020, same day)
- Source: `My Collected data/MiuiCamera_6.8_Sweet_R1_By_mostafameesr.apk`
  (190 MB). `apktool` decode: package `com.android.camera`, version
  6.8.001770.0, minSdk 29 / targetSdk 36, **no `sharedUserId`**,
  `extractNativeLibs=false`. Bundles its own ML/algo JNI libs.
- Vendor backend confirmed present on the EEA vendor:
  - `/vendor/lib64/camera/`: full sweet QC sensor set (s5khm2, imx355,
    imx471_front, ov5675_macro, gc02m1, ov02b1b) + tuned bins + FD configs.
  - `/vendor/lib64/`: Xiaomi algo libs `libmialgoengine.so`,
    `libmialgo_fs/rfs/sd/utils.so`, `libxmi_hdr_checker.so`,
    `libxmi_high_dynamic_range.so`.
- Integration steps: priv-app install; privapp-permission whitelist
  (WRITE_SECURE_SETTINGS, WRITE_MEDIA_STORAGE, MANAGE_EXTERNAL_STORAGE,
  INTERACT_ACROSS_USERS_FULL, ...); add `com.android.camera` to
  `vendor.camera.aux.packagelist` and `persist.vendor.camera.privapp.list`;
  replace donor GCam as default capture app; verify all five sensors; add
  SELinux allows for enforcing.

### KSU module build + live test (same day)
- Built `roms/coloros/fixes/miuicamera-ksu/` → module
  `/data/adb/modules/miuicamera_sweet/`
  (module.prop, post-fs-data.sh, system/priv-app/MiuiCamera/MiuiCamera.apk,
  system/etc/permissions/privapp-permissions-MiuiCamera.xml).
- `ksud module list` reports `enabled=true, mount=true`, but after reboot the
  `/system` overlay is absent and the props were unchanged — the module attach
  did not take effect on COS17's read-only `/system`. Needs follow-up.
- Direct user-app install test: `pm install` succeeds, `pm path` =
  `/data/app/.../base.apk`. Launching `com.xiaomi.camera.CameraActivity`
  **crashes**:
  `Caused by: java.lang.NoSuchMethodException: Method
  getOrCreateActivityResourcesStructLocked with parameters [interface android.os.IBinder]
  not found`.
- Root cause: MiuiCamera reflects an OPLUS-internal method on
  `ActivityThread`/`ResourcesManager` that ColorOS 17 doesn't have. Call site:
  `smali_classes3/Jf/f.smali` method `d` (reflect `getOrCreateActivityResourcesStructLocked`,
  then read field `activityResources`). Patching = wrap in try/catch so the
  failure is a no-op.
- Cleanup: test app uninstalled; APK retained in the module + repo fix folder.
- Conclusion: MiuiCamera 6.8 needs an APK patch before it can run on COS17;
  the KSU module attach must also be fixed (or switch to baking into the image).

### Patch attempts (same day, iterated)
- Patch 1: `Jf/f.smali` method `d` (`getOrCreateActivityResourcesStructLocked`)
  catch → `return-void`. Fixed that crash.
- Patch 2: `U7/H.smali` `getMethod("saveUnclippedLayer",...)` →
  `getDeclaredMethod` + `setAccessible(true)`. Still fails: the method is not
  present on COS17's `Canvas` at all.
- Scope finding: `b$b;->b(` (accessor for `Canvas.saveUnclippedLayer`) is used
  in **41 smali sites**, and the result is consumed as an `Integer` (layer id)
  then passed to `restoreToCount`. Related helpers also expected:
  `restoreUnclippedLayer`, `mimojiStateExecutor`, `Preview`, `PreviewExternal`,
  `Release`.
- Verdict: not fixable by small APK edits (framework-class method + 41 call
  sites). Needs a framework-level compat shim, an AOSP-tailored MiuiCamera
  build, or parking MiuiCamera (keep GCam). Parked pending the owner's call.
- Test convention (owner): for each new APK build, **uninstall first, then
  install** — never `pm install -r` over the previous version (avoids stale
  data/odex).

### Decision — MiuiCamera PARKED (2026-11-01)
After the full attempt chain (device-model gate patch → 33-lib mialgoengine
closure → JNI lib + GUI shim → `extractNativeLibs`), the definitive blocker is
native-sandbox: `libcamera_algoup_jni.xiaomi.so` needs `libandroid_runtime.so`
(106 deps) which the ColorOS app namespace (`clns-9`) does not expose. That is
an image-level ld.config namespace change, not an APK fix. Owner decided: **not
porting MiuiCamera now** — GCam stays. TASK-020 marked PARKED, Q7 updated, and
the v2 bake-in direction is shelved until we choose to do the image-level work.
