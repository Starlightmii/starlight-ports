# ColorOS 17 sweet v1 — Port Analysis

- **Date:** 2026-10-29
- **Device:** Redmi Note 10 Pro / Note 10 Pro Max (`sweet` / `sweetin`), SM7150
- **Artifact:** `/sdcard/coloros-17-sweet-v1.zip` (4.2 GB)
- **Analysis mode:** read-only over Termux SSH; no flashing, reboot, wipe, or fastboot
- **Status:** available artifacts plus live boot/policy state analyzed; a few binary/provenance questions remain

## Executive Summary

This is a **hybrid donor port**, not a clean device port:

- **Donor system side:** OnePlus Ace 6 / ColorOS 17 / Android 17 (`ossi`, `PLQ110`, `OP6113L1`, `SM8850`) supplies `system`, `product`, `system_ext`, and `odm`.
- **Target device side:** Redmi Note 10 Pro supplies `vendor`, `dtbo`, the stock `cust` base, and a target-sweet boot image plus Vortex kernel (packaged `1.0`, live `1.3` with KSU).
- The result is repacked into a five-partition `super.img` and flashed raw along with `boot.img`, `dtbo.img`, `cust.img`, and empty AVB images.
- Identity is only partially changed: market name and density were edited, but the source device family, CPU, kernel ID, brand, model, and 64-bit-only ABI remain.
- Modem/telephony was a major part of the port: `system_ext` radio props, `libril-qc-hal-qmi.so`, and `framework.jar` were changed.
- The port runs **SELinux permissive**, with **empty/disabled-looking AVB**, **no firmware/modem update**, and **no `vbmeta_vendor` flash**.
- A Google Camera mod was added through `cust`, with leftover/broken `/oem` overlay commands in `init.target.rc`.

## Artifacts and DNA Workspace

| Path | Purpose |
|---|---|
| `/sdcard/coloros-17-sweet-v1.zip` | Flashable port ZIP under analysis |
| `/sdcard/DNA/DNA_DNA_PORT_ROM/payload.bin` | 10.5 GB `CrAU` payload, appears to be the donor OTA payload used by DNA |
| `/sdcard/DNA/DNA_DNA_WORKING_COS_17_SEP/` | Extracted/generated images: boot, cust, dtbo, odm, product, super, system, system_ext, vendor, vbmeta |
| `/data/DNA/DNA_DNA_WORKING_COS_17_SEP/` | Mounted/extracted working tree used for inspection |
| `/sdcard/DNA/cos17 by another dev/` | Additional output tree; contains `boot.img`, `dtbo.img`, `cust.img.zst`, `super.img.zst`, `vbmeta*`, and `out/` |

The ZIP contains 20 entries: `update-binary`, bundled `busybox` and `zstd`, `META-INF` signature files, and six images. There is no `payload.bin`, no `vbmeta_vendor`, and no firmware image inside the flashable ZIP.

## Source and Target Identification

| Item | Evidence | Interpretation |
|---|---|---|
| Source device | `update-binary`: “Ported from: OnePlus Ace 6”; `PLQ110`, `OP6113L1`, `ossi`; `SM8850`; `CP2A.260605.016` | OnePlus Ace 6 ColorOS 17 donor |
| Source Android | `ro.build.version.release=17`, `ro.build.version.sdk=37`, build date 2026-09-19 | Android 17 donor system/product/system_ext |
| Source ODM traces | `ro.build.device_family=OPSM8850`, `ro.product.oplus.cpuinfo=SM8850`, `ro.build.kernel.id=6.1.141`, `ro.zygote=zygote64`, `ro.product.manufacturer=realme` in `.bak` | Source/hybrid ODM; not target-clean |
| Target device | `vendor` fingerprint `Redmi/sweet_eea/sweet...V14.0.5.0.TKFEUSF`; `ro.product.board=sweet`; `ro.soc.model=SM7150` | Redmi Note 10 Pro target vendor |
| Target boot | `boot` ramdisk props: `ro.product.bootimage.device=sweet`, `Redmi/sweet_global/sweet:13/...V14.0.9.0.TKFMIXM`; boot image release 14 / API 34 | Target sweet boot base, repacked with custom kernel |
| Packaged kernel | `Linux version 4.14.357-Vortex-Hybrid-1.0-PORT (ELEMENT@VORTEX)`, built 2026-09-15 | Custom sweet kernel in the ZIP, not donor 6.1 |
| Live kernel | `4.14.357-Vortex-Hybrid-1.3-PORT-gb90ad463cac0`, built 2026-10-02; `CONFIG_KSU=y` | Live device has a newer KSU-patched kernel |
| Target DTBO/DTB | `qcom,sdmmagpie`, `qcom,sm6150`, SM6150 audio/clock nodes | Target sweet hardware |
| Live boot identity | `ro.bootimage.build.version.release=14`, SDK 34, `AP2A.240905.003`, userdebug | Boot image is Android 14-era, not 17 |
| Live system identity | `ro.build.version.sdk=37`, release 17 | Android 17 donor framework |

## Partition Layout and Sizes

Declared image sizes from `config/*_info`:

| Partition | Size |
|---|---:|
| `system` | 5,209,960,448 |
| `system_ext` | 1,800,081,408 |
| `vendor` | 1,863,098,368 |
| `product` | 169,353,216 |
| `odm` | 26,148,864 |
| `cust` | 451,432,448 |

Live `super` layout:

| Logical partition | Start sector | Sector count |
|---|---:|---:|
| `odm` | 2,048 | 51,072 |
| `product` | 53,248 | 330,768 |
| `system` | 385,024 | 10,175,704 |
| `system_ext` | 10,561,536 | 3,515,784 |
| `vendor` | 14,077,952 | 3,638,864 |

The target `super` has only these five logical partitions. The ColorOS `my_*` trees (`my_manifest`, `my_product`, `my_stock`, etc.) are directories inside `system`, not separate `super` partitions.

The live `super` block device (`/dev/block/sda25`) is 17,825,792 sectors = **9,126,805,504 bytes**, exactly matching both `/sdcard/DNA/.../super.img` and `/sdcard/DNA/cos17 by another dev/out/super.img`. The two extracted/copy images have identical SHA-256 `29f7bbb76052a400d8c3ffe10e4135252a223f5a3353b68ac3d72667f94d45fd`; `out/` is not a separate variant.

## What Was Ported From Where

| Image/partition | Likely source | Evidence |
|---|---|---|
| `system` | Donor OnePlus/ColorOS | `qti/qssi/qssi:17/CP2A.260605.016`; `my_*` ColorOS layout; OnePlus build IDs |
| `system_ext` | Donor | Android 17 donor apps/APEX; radio prop patch |
| `product` | Donor | OnePlus/ossi product identity; tiny 162 MB image |
| `odm` | Donor/hybrid | `OPSM8850`, `SM8850`, `realme` traces, `6.1.141`; target market name present |
| `vendor` | Target sweet | `Redmi/sweet_eea/sweet...V14.0.5.0.TKFEUSF`; `ro.product.board=sweet`; `sm6150_common` build.prop comments; VNDK 30 |
| `cust` | Target base + GCam | Stock cust apps plus `/oem/app/GCamera`; preload configs |
| `boot` | Target sweet base + custom kernel | Xiaomi/sweet boot ramdisk props; Vortex 4.14.357 kernel |
| `dtbo` | Target sweet | `sdmmagpie`/`sm6150` DTBO strings; ZIP/live SHA-256 match |
| `vbmeta` / `vbmeta_system` | Synthetic/empty | 4096-byte AVB0 images, identical hashes, flags `0x2`, no descriptors |

## Flash Package Behavior

`update-binary` is a minimal raw-image flasher:

```sh
bin=/tmp/bin/android
unzip "$ZIPFILE" bin/android/* -d /tmp
...
run_program "/tmp/busybox", "mount", "/cache"
run_program "/tmp/busybox", "mount", "/cust"
run_program "/tmp/busybox", "rm", "-rf", "/cust"
run_program "/tmp/busybox", "rm", "-rf", "/data/dalvik-cache"
package_extract_file "images/boot.img" "/dev/block/bootdevice/by-name/boot"
package_extract_file "images/dtbo.img" "/dev/block/bootdevice/by-name/dtbo"
package_extract_file "images/vbmeta.img" "/dev/block/bootdevice/by-name/vbmeta"
package_extract_file "images/vbmeta_system.img" "/dev/block/bootdevice/by-name/vbmeta_system"
package_extract_zstd "images/cust.img.zst" "/dev/block/bootdevice/by-name/cust"
package_extract_zstd "images/super.img.zst" "/dev/block/bootdevice/by-name/super"
```

Implications:

- It writes **raw images directly to block devices**; no `set_metadata`, no partition-size checks, no hash verification, no `assert`, no A/B slot handling.
- It **does not flash** `vbmeta_vendor`, `modem`, `dsp`, `bluetooth`, `persist`, `xbl`, or any firmware.
- It **does not flash a `super_empty`** or format logical partitions; it assumes the target `super` is already large enough.
- It wipes `/cust` and `/data/dalvik-cache`, but not `/data`.
- It bundles `zstd` and `busybox`; the ZIP is signed but the script does not verify payloads.
- A failed or truncated raw write can leave the device unbootable.

ZIP image sizes:

| Image | Compressed | Uncompressed/declared |
|---|---:|---:|
| `super.img.zst` | 4,268,711,254 | 9,126,805,504-byte `super.img` |
| `cust.img.zst` | 278,242,832 | 431 MB `cust.img` |
| `boot.img` | 134,217,728 | 128 MB raw |
| `dtbo.img` | 33,554,432 | 32 MB raw |
| `vbmeta*.img` | 4,096 each | 4 KB each |

## Boot, Kernel, AVB, and SELinux

- Boot header: `os_version=14.0.0`, `os_patch_level=2024-09`.
- Packaged kernel: `4.14.357-Vortex-Hybrid-1.0-PORT`, built `Tue Sep 15 03:57:52 -05 2026` by `ELEMENT@VORTEX` with ZyC clang 17.
- Live kernel: `4.14.357-Vortex-Hybrid-1.3-PORT-gb90ad463cac0`, built `Fri Oct 2 22:20:12 -05 2026`; `CONFIG_KSU=y`, `CONFIG_KSU_MANUAL_HOOK=y`, `/data/adb/ksu` present.
- Boot command line includes `androidboot.selinux=permissive`.
- Boot ramdisk identifies `ro.product.bootimage.device=sweet` and Xiaomi/sweet target identity, but `ro.bootimage.build.version.release=14` and SDK 34.
- `vbmeta.img` and `vbmeta_system.img` are both 4096-byte AVB0 images with flags `0x00000002`, no descriptors, and identical SHA-256 `d2e1979739ec67076a90b0fc625dae84a1aa2ed72d05d2b55d52539e3462b442`.
- Live `vbmeta`/`vbmeta_system` partitions match the packaged 4 KB prefix but are larger partitions with padding; effective AVB metadata is the same empty image.
- `ro.boot.verifiedbootstate=orange`, `ro.boot.flash.locked=0`, and `getenforce` is `Permissive`.
- The live `boot` partition does **not** match the packaged `boot.img` (24,898,672 differing byte positions), while `dtbo` matches exactly. This is explained by the packaged 1.0 kernel versus the live 1.3 KSU-patched kernel; the packaged boot is not a byte-exact record of the running boot.
- The live device reports KernelSU root context (`u:r:ksu:s0`).
- `fstab.default` still declares `avb`/`avb_keys` for `system`, but the flashed `vbmeta` images are empty AVB0 images; the bootloader is unlocked and boot state is orange.

### Runtime SELinux and policy state

- `getenforce` is `Permissive`; the boot cmdline sets `androidboot.selinux=permissive`.
- `dmesg` currently contains **1,900 AVC denials, all marked `permissive=1`**; none are enforced.
- Top denying domains: `flags_health_check` (1,199), `crash_dump` (189), `hal_allocator_default` (183), `vendor_hvdcp` (135), `midasd` (48), `system_app` (39), `system_server` (23).
- Top denied targets: `ab_update_gki_prop` (636), `adaptive_haptics_prop` (377), `sysfs` (280), `init` (130), `adb_timeout_prop` (99), `hal_allocator_default` (97), `selinuxfs` (59).
- `/system/etc/selinux/plat_sepolicy.cil` is present, while `/vendor/etc/selinux/plat_sepolicy_vers.txt` says `30.0`; system API is 37. This is a substantial policy/version mismatch hidden by permissive mode.
- `/vendor/etc/vintf/compatibility_matrix.xml`, `/vendor/etc/vintf/manifest.xml`, and `/odm/etc/vintf/manifest.xml` are present; VINTF compatibility was not fully validated.

### Property precedence

`ro.product.property_source_order=odm,vendor,product,system_ext,system` is active. Because **ODM is first**, source ODM properties win over target vendor properties. This directly explains why the target `vendor` can identify as `sweet` while the runtime reports OnePlus/`SM8850` identity and `OP6113L1` for `ro.product.vendor.device`.

## Main Port Modifications

### Manual edit/backup evidence

The working tree contains 14 explicit backup/patch artifacts, all created during the port pass:

```text
odm/etc/build.prop.bak
system/init.environ.rc.patch                    (0 bytes)
system/my_manifest/build.prop.bak
system/my_product/build.prop.bak
system/my_product/etc/permissions/com.oppo.features_allnet_android.xml.bak
system/my_product/etc/permissions/oplus.product.display_features.xml.bak
system/my_product/etc/permissions/oplus.product.feature_multimedia_unique.xml.bak
system/my_product/etc/permissions/oplus.product.feature_video_unique.xml.bak
system/my_product/etc/permissions/oplus.product.features_gameeco_unique.xml.bak
system/system/framework/framework.jar.bak
system_ext/etc/build.prop.bak
vendor/build.prop.bak
vendor/etc/init/hw/init.target.rc.bak
vendor/lib64/libril-qc-hal-qmi.so.bak
```

No standalone build script, diff, YAML manifest, or build log was found under the DNA working trees. The port is therefore documented mainly by the surviving `.bak` files and the compiled images.

### Build properties

| File | Change |
|---|---|
| `system/my_manifest/build.prop` | `ro.vendor.oplus.market.name`: `一加 Ace 6` → `REDMI Note 10 Pro`; `ro.vendor.oplus.market.enname`: `OnePlus Ace 6` → `REDMI Note 10 Pro` |
| `system/my_product/build.prop` | Removed `ro.density.screenzoom.fdh/qdh`, `ro.oplus.density.fhd_default`, `ro.oplus.density.qhd_default`, and `ro.sf.lcd_density=440`; set only `ro.sf.lcd_density=480` |
| `odm/etc/build.prop` | Removed `ro.product.manufacturer=realme` and `ro.product.brand=realme` |
| `vendor/build.prop` | `ro.build.version.release`: `15` → `17` |
| `system_ext/etc/build.prop` | `persist.vendor.radio.poweron_opt`: `1` → `0`; added `persist.sys.qspa.modem=enabled` |

### Framework, RIL, and telephony

| File | Evidence | Interpretation |
|---|---|---|
| `system/system/framework/framework.jar` | Only `classes4.dex` differs; `classes.dex`, `classes2.dex`, `classes3.dex`, `classes5.dex`, and `classes6.dex` are byte-identical. Current `classes4.dex` 10,498,988 bytes vs backup 10,498,996; 2,665,703 differing byte positions | `classes4.dex` is telephony/IMS-heavy. JADX comparison shows one semantic patch in `TelephonyManager.getHalVersion(int)`: when `ITelephony` is null it now returns `HAL_VERSION_UNKNOWN` instead of throwing `IllegalStateException("telephony service is null.")`; remaining diffs are try/finally decompiler artifacts |
| `vendor/lib64/libril-qc-hal-qmi.so` | Current 34 MB, build ID `f14bd4c146b398b82e915cb0a5460082`, contains `sweetin`; backup 17 MB, build ID `80a8840037e67d0c09687ff7eec5c21b`, contains `Redmi` | RIL library replaced with a larger sweetin-specific build; backup is a different target-family build |
| `system_ext/etc/build.prop` | Radio poweron disabled; QSPA modem enabled | Modem/telephony porting tweak |
| `system/init.environ.rc.patch` | Empty file | No effective change |

The framework change is best understood as a telephony null-guard: it prevents `getHalVersion()` from crashing when the telephony service is unavailable during the hybrid vendor/framework bring-up. It does not address the underlying vendor/system API mismatch.

### Permissions/features

| File | Change |
|---|---|
| `com.oppo.features_allnet_android.xml` | Removed `oppo.back.touch.fingerprint.sensor` and `oppo.hardware.fingerprint.optical.support` |
| `oplus.product.display_features.xml` | Removed HBM, color-mode calibration, color-mode, and RGB ball features |
| `oplus.product.features_gameeco_unique.xml` | Removed game HDR 3.0 feature |
| `oplus.product.feature_multimedia_unique.xml` | Removed haptic-channel support; **file is malformed**: line 2 is `<oplus-config>"/>` |
| `oplus.product.feature_video_unique.xml` | Deleted; only `.bak` remains (SR, OSIE, HDR10/HDR10+ features) |

The malformed multimedia XML is a real porting defect: the parser may reject the file and lose all listed audio features. This should be fixed before treating the port as stable.

### Camera, cust, and overlays

- `cust` is mounted at `/oem` from `/dev/block/sda33` (`ext4`, `rw`); it contains `app`, `cust`, `etc`, and `lost+found`.
- `cust/app/GCamera/GCamera.apk` is present and installed as `com.google.android.GoogleCameraEngR18F1` from `/oem/app/GCamera/GCamera.apk`; its package version is `8.4.300.414775575.18`, versionCode `64764891`, min/target SDK 29.
- A second Google Camera package, `com.google.android.GoogleCameraGood`, exists under `/data/app`; this is a duplicate camera app, not a second copy of the same package.
- `GCamera.apk` current SHA-256: `772b6d67bd1f12ee4744f8ca13d3578d22057881aeca7633a4dd2d6e2d9d6960`; `.bak`: `4da884e05f4981acb01ef4343acbbe7f4f24bb427cb89684c45071b30859117d`.
- `init.target.rc` appends:
  - `mount ext4 /dev/block/bootdevice/by-name/cust /oem`
  - overlays `/system/etc/permissions`, `/system/etc/sysconfig`, `/system/priv-app`, `/my_stock/priv-app`, and `/my_stock/del-app` from `/oem/camera/*` and `/oem/*`
- The referenced `/oem/camera/...`, `/oem/priv-app`, and `/oem/del-app` directories do **not** exist on the current `/oem`; those overlay mounts are dead/no-op. GCamera is installed through `/oem/app`, not through those overlays.
- `/my_stock`, `/my_stock/priv-app`, and `/my_stock/del-app` do exist as root directories, but the corresponding `/oem/priv-app` and `/oem/del-app` lowerdirs are missing, so the `/my_stock` overlay mounts still have missing sources.
- No overlay/oem/cust mount failures were found in the current `dmesg`, suggesting the failed mounts are silent or occurred earlier in boot.

## Identity and Compatibility Problems

The port is only cosmetically rebranded:

| Property | Current value | Problem |
|---|---|---|
| `ro.product.brand` / `ro.product.manufacturer` | `OnePlus` / `OnePlus` | Not Redmi |
| `ro.product.model` | `PLQ110` | OnePlus model |
| `ro.product.device` | `OP6113L1` | OnePlus device |
| `ro.product.name` | `PLQ110` | OnePlus name |
| `ro.product.system.device` / `product` / `system_ext` | `ossi` | Donor device |
| `ro.product.vendor.device` / `odm.device` | `OP6113L1` | Not `sweet` |
| `ro.build.device_family` | `OPSM8850` | Source chipset family |
| `ro.product.oplus.cpuinfo` | `SM8850` | Source chipset |
| `ro.build.kernel.id` | `6.1.141` | Source kernel ID; actual kernel is 4.14.357 |
| `ro.zygote` | `zygote64` | 32-bit zygote disabled |
| `ro.product.cpu.abilist` | `arm64-v8a` | 32-bit apps cannot run |
| `ro.oplus.resolution.high` | `1272,2800` | Source high-resolution mode; target panel is 1080x2400 |
| `ro.vndk.version` | `30` | Target vendor is Android 13-era; system is API 37 |
| `ro.odm.build.version.sdk` / `ro.vendor.build.version.sdk` | `30` | Legacy vendor/ODM API |
| `ro.bootimage.build.version.release` | `14` | Boot image is Android 14-era |
| `ro.build.version.sdk` | `37` | System is Android 17 |

Consequences:

- 32-bit-only apps will fail.
- Play Integrity, OTA, device-specific apps, and some camera/telephony features may see a OnePlus/SM8850 device.
- The high-resolution display setting can select an unsupported 1272x2800 mode.
- Vendor API 30 with system API 37 is a compatibility risk even though the device currently boots.
- The source kernel ID and CPU properties are false.

## Risks and Anomalies

### High risk

- Raw `super`/`boot`/`vbmeta` writes with no size or hash checks.
- SELinux permissive with 1,900 current AVC denials and a vendor policy version of 30.0 against system API 37.
- Empty AVB0 images; no `vbmeta_vendor`; unlocked bootloader; `fstab` still declares AVB keys.
- No firmware/modem update; donor framework/RIL combined with target vendor.
- 64-bit-only configuration on a 64-bit target that normally supports 32-bit apps.
- Source identity, device family, CPU, and kernel ID left in place; ODM-first property precedence makes this win over target vendor props.
- Malformed `oplus.product.feature_multimedia_unique.xml`.
- `boot` partition does not match the packaged boot image; packaged kernel 1.0 vs live KSU kernel 1.3.
- Dead `/oem/camera` overlay mounts; `/oem/priv-app` and `/oem/del-app` lowerdirs missing.
- `oplus.product.feature_video_unique.xml` deleted but `.bak` remains; feature behavior unclear.

### Medium risk

- `ro.oplus.resolution.high=1272,2800` remains despite 1080x2400 target panel.
- `vendor`/`ODM` API 30 versus system API 37; vendor policy `30.0`.
- RIL was replaced as an opaque binary with no documented patch; the framework change is a small but undocumented `TelephonyManager.getHalVersion()` null-guard.
- `framework.jar` only `classes4.dex` changed; other dex files are identical. The dex is 8 bytes smaller than backup and differs across 2,665,703 byte positions, mostly due to recompilation/try-finally codegen.
- GCamera is installed twice (`...EngR18F1` v8.4.300 and `...Good`), which can cause camera-role conflicts.
- `.bak` files are shipped in system/vendor images; they are generally ignored but indicate manual editing.
- `cust` is wiped on every flash; no backup/rollback guard.
- The ZIP is signed, but its payloads are not verified by the flash script.
- VINTF manifests/matrices exist for system/vendor/ODM but compatibility was not fully checked.

## Inferred Porting Procedure

This is the most likely reconstruction, not a byte-exact build recipe:

1. Decode the donor OnePlus Ace 6 OTA/payload with DNA Android.
2. Take `system`, `product`, `system_ext`, and `odm` from the donor.
3. Keep target-sweet `vendor`, `dtbo`, and `cust` base.
4. Replace the boot image with a target-sweet boot repacked with the Vortex 4.14.357 kernel.
5. Patch build props:
   - market name to Redmi Note 10 Pro,
   - density to 480,
   - vendor release to 17,
   - radio power-on/QSPA,
   - remove Realme brand lines.
6. Remove unsupported fingerprint/display/game features.
7. Replace `libril-qc-hal-qmi.so` and `framework.jar` for modem/telephony compatibility.
8. Add GCamera to `cust` and add `/oem` mount/overlay rules.
9. Repack `system`/`system_ext`/`product`/`odm`/`vendor` into a five-partition `super.img` sized for the target.
10. Generate empty `vbmeta` and `vbmeta_system`, compress `super`/`cust` with zstd, and build the raw-write ZIP.
11. Flash from recovery, leaving firmware and `vbmeta_vendor` untouched.

The donor `payload.bin` is 10,550,788,234 bytes and begins with `CrAU`; its payload manifest references `system`, `system_ext`, `vbmeta_system`, `my_*`, and other source partitions. It appears to be the donor OTA source used for extraction, not part of the flash package.

## Verification Still Needed

Read-only checks:

```sh
getprop ro.zygote
getprop ro.product.cpu.abilist
getprop ro.build.device_family
getprop ro.product.oplus.cpuinfo
getprop ro.build.kernel.id
getprop ro.oplus.resolution.high
getprop ro.vndk.version
dmesg | grep -iE 'overlay|oem|cust'
logcat -b all | grep -iE 'oplus.*(xml|permission)|PackageManager.*permission'
pm list packages | grep -iE 'camera|gcam'
```

Functional tests:

- 32-bit-only APK install/run.
- VoLTE/IMS call, SMS/MMS, mobile data, dual-SIM behavior.
- Camera launch from GCam and any stock camera role.
- Display resolution/density controls; check 1080x2400 and 1272x2800 modes.
- Reboot persistence and recovery behavior.
- Compare live `boot` against a known KSU-patched image to explain the 24.9M-byte difference.

## Bottom Line

The port is a working but fragile **donor-system + target-vendor hybrid**. Its core assembly is clear: ColorOS 17 system/product/system_ext/ODM from OnePlus Ace 6, target sweet vendor/boot/dtbo/cust, a 9,126,805,504-byte five-partition `super`, empty AVB, permissive SELinux, and selective prop/RIL/framework patches. The framework patch is now identified: a `TelephonyManager.getHalVersion()` null-guard in `classes4.dex`. The live device is additionally running a newer KSU-patched 1.3 kernel, not the packaged 1.0 boot. The largest correctness gaps are the 64-bit-only ABI, source identity winning through ODM-first property precedence, 1,900 permissive-only AVC denials, malformed multimedia permission XML, dead cust overlays, lack of firmware/AVB coverage, and the opaque RIL replacement.
