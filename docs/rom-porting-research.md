# How Android ROM Porters Actually Work

Research note for the ColorOS 17 `sweet`/`sweetin` port.
Compiled 2026-10-24 from public porting projects, device trees, and recovery documentation.

## Short version

Most community “ports” are not built from source. They are image-level transplants:

1. Keep the target phone’s working **hardware layer** — `vendor`, `odm`, `boot`,
   `dtbo`, kernel/modules, firmware.
2. Replace the donor ROM’s **userspace** — `system`, `system_ext`, `product`,
   sometimes `my_*`.
3. Patch the seams — fstab, init, `build.prop`, VINTF, SELinux, AVB.
4. Repack `boot` and `super`, flash, then debug HALs one by one.

The scripts automate extraction and repacking. The real porting work is
compatibility debugging.

## 1. Base ROM vs port ROM

| Role | Supplies | Why it matters |
|---|---|---|
| **Base** | Exact target-device firmware: `vendor`, `odm`, `boot`, `dtbo`, kernel/modules, modem/firmware | Signed hardware blobs, camera tuning, fingerprint TEE, RIL/IMS, panel/touch config |
| **Port** | Donor device’s `system`, `system_ext`, `product`, `my_*` | New Android version, ColorOS/HyperOS UI, apps, features |

The standard rule: **keep the base hardware layer, replace the donor userspace.**

Copying a donor `vendor` across SoCs breaks components that cannot be patched in
userspace:

- camera HAL and ISP tuning binaries
- in-display fingerprint trustlets in the TEE
- modem, RIL, and IMS
- panel and touch firmware
- kernel modules

Even same-SoC ports are not guaranteed. The hardware surrounding the SoC still
differs. The `ziyi-port` guide is explicit: it keeps the target’s
`vendor`/`odm`/`boot`/`dtbo` untouched and uses the donor only for app and
configuration reference.

Common variants:

- **System-only port** — keep almost everything from the base, replace only
  `system`/`product`.
- **Full port** — transplant more donor partitions, but still keep the base
  hardware layer.
- **GSI** — a generic system image with no device-specific features.

## 2. What porter scripts actually do

The mechanical pipeline:

- unpack a recovery ZIP, fastboot ZIP, or A/B `payload.bin`
- convert sparse images with `simg2img`
- unpack `super` with `lpunpack`
- extract ext4 or EROFS images
- keep the base `vendor`, `odm`, `boot`, `dtbo`
- assemble donor `system`/`product`/`system_ext` with base hardware partitions
- patch properties, fstab, init scripts, VINTF manifests, SELinux
- disable AVB/verity
- repack boot with `magiskboot`
- repack super with `lpmake`
- build a recovery ZIP or fastboot package

Examples:

### `toraidl/coloros_port`

Automated ColorOS/OxygenOS porting for selected OnePlus/OPPO devices. It
extracts base and port images, moves base `vendor`/`odm`/`system_dlkm`/
`vendor_dlkm` into the output, patches props and framework smali, disables AVB
in fstab, and builds a flashable package. Its `getSuperSize.sh` hardcodes
per-device super sizes — these scripts are device-specific, not universal.

### `palazikBox`

ColorOS 16/OxygenOS 16 toolkit for Xiaomi 11 Ultra/Pro. Its “Full Port” merges
`my_*` partitions into `system`, copies overlay resources, adds `my_*` imports
to `system/system/build.prop`, removes unsupported display props, patches
APK/JAR smali, fakes enforcing, and spoofs bootloader props.

### `ziyi-port`

A conservative product-only port: base hardware partitions untouched, only
`product` rebuilt, SELinux labels re-applied at image-build time with
`mkfs.erofs --file-contexts`.

That last point matters: **if an Android image is extracted and repacked on a
filesystem that cannot store xattrs, SELinux labels are lost and the device
bootloops.** Good porters verify `security.selinux` before flashing.

## 3. ColorOS-specific work

ColorOS is not plain AOSP. It expects OPPO/OnePlus layout and services:

- `my_product`, `my_region`, `my_manifest`, `my_stock`, `my_heytap`, etc.
- Oplus feature XMLs under `my_product/etc`
- Oplus framework/JAR services
- OPPO permissions and overlay resources
- ColorOS-specific props and boot checks

Porters handle `my_*` one of two ways:

1. **Merge** the contents into `system` and add
   `import /my_product/build.prop`-style lines to `system/build.prop`.
2. **Keep them as logical partitions** in `super` and mount them via fstab.

Neither is inherently right; the boot chain, fstab, and init must agree with the
layout.

Common ColorOS patches:

- spoof `ro.boot.verifiedbootstate` / bootloader state
- fake SELinux enforcing while running permissive
- patch framework smali for AOD, fingerprint, charging, and feature checks
- remove unsupported display/zoom properties
- debloat OPPO apps and services

These are bring-up tricks, not shipping-quality fixes. Permissive SELinux and
disabled AVB should not survive into a release.

## 4. sweet/sweetin evidence

- `sweet` and `sweetin` are unified in custom device trees; assertions commonly
  include `sweet,sweetin,sweetinpro`.
- Dynamic super, A-only, recovery on a separate partition.
- Most porting scripts assume **fastbootd** for logical partitions. Recovery-only
  flashing requires writing a raw `super` image or using recovery-side tools.
- A direct **ColorOS 14** port for `sweet` exists: donor OPPO A3, Android 14,
  vendor based on Global MIUI 14.x. This is description-level YouTube evidence,
  not a reproducible build log, but it supports “ColorOS system + MIUI vendor.”
- No public ColorOS 17 `sweet`/`sweetin` port was found. That is absence of
  evidence, not proof it cannot work.
- HOS4 is itself an Android 17 system on an Android 13 vendor, so the version gap
  alone is not fatal. Artifact analysis also shows HOS4’s vendor modules do not
  match its kernel, implying its drivers are built into the kernel rather than
  loaded from `vendor/lib/modules`.

## 5. What this means for this project

The current architecture is standard porting practice:

- ColorOS 17 `system`/`system_ext`/`product`/`my_*`
- base MIUI vendor and base kernel (Candidate C), or a coherent HOS4 device layer
  (Option A)
- unsigned vbmeta with AVB disabled
- permissive SELinux during bring-up

First boot usually fails at one of these boundaries, in order:

1. **Kernel/module compatibility** — vermagic must match exactly.
2. **First-stage mount** — fstab/init must reference partitions that actually
   exist in `super`.
3. **VINTF** — framework and vendor manifests must agree on HALs and target level.
4. **SELinux** — labels and policy must allow init and HALs to start.
5. **AVB/verity** — modified images must not be verified.
6. **Hardware HALs** — camera, audio, RIL/IMS, fingerprint, Wi-Fi/BT.

Do not mix a kernel with modules from a different build. Do not mix a ColorOS
fstab with an HOS4 partition layout. Do not add a `sync` command to an Edify
`updater-script` unless the updater binary implements it.

## Sources

- <https://github.com/toraidl/coloros_port>
- <https://github.com/palazik/palazikBox>
- <https://github.com/brizzzzuy/ziyi-port/blob/main/PORTING_GUIDE.md>
- <https://wiki.lineageos.org/devices/sweet/install/variant1/>
- <https://twrp.me/xiaomi/xiaomiredminote10pro.html>
- <https://www.youtube.com/watch?v=TGXS5140_7c>
- <https://source.android.com/docs/core/architecture/vintf>
