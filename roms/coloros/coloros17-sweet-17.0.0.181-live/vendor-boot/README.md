# Vendor + Boot-chain Collection (everything except super)

> Collected from the live build `CPH2573_17.0.0.181(EX01)`. This is the **base device
> layer** that the ColorOS userspace is glued onto — the reference vendor, boot image,
> dtbo, and vbmeta. Together with `live-fix-reference/` this is the complete "what a
> working port ships".

---

## Layout

| path | what | size |
|------|------|------|
| `boot-img/boot.img.zst` | boot image (header v2) — compressed zstd like OTA ships | 16.9M (zst) |
| `boot-img/kernel.bin` | extracted kernel | 16.3M |
| `dtbo/dtbo.img` | device tree overlay | 32M |
| `vbmeta/vbmeta.img` | top-level AVB vbmeta | 128K |
| `vbmeta/vbmeta_system.img` | AVB vbmeta_system | 128K |
| `vendor/props/vendor_build.prop` | vendor build.prop (357 lines) | — |
| `vendor/selinux/` | vendor SELinux policy/cil/contexts | — |
| `vendor/vintf/` | vendor manifest.xml + compatibility_matrix + per-HAL manifests | — |
| `vendor/init/` | all vendor init rc services (62) | — |
| `vendor/seccomp_policy/` | seccomp policies (11) | — |
| `vendor/fstab.default` | vendor fstab (mount layout) | — |

## Boot image (boot.img) — analytics

```
header_version : 2
os_version     : 17.0.0 patch 2026-10
page_size      : 4096
kernel         : 16,333,833 B @ 0x1000
ramdisk        : 1,408,021 B @ 0xf95000  (gzip)
dtb            : 397,729 B @ 0x10ed000
cmdline        : androidboot.hardware=qcom service_locator.enable=1 loop.max_part=7 androidboot.selinux=enforcing
AVB footer     : present (hash footer at end)
ramdisk contents: init, fstab.default, fstab.emmc, second_stage_resources, ...
```

- **Non-SAR / system-as-root**: `skip_initramfs` absent → kernel mounts system image as `/`.
- `androidboot.selinux=enforcing` in cmdline.
- ramdisk has `fstab.default` + `fstab.emmc` (same dual ext4/erofs layout as vendor).

## AVB / vbmeta

### vbmeta.img (top-level) — Flags 3 (verity + verification disabled)
```
Min libavb 1.0 | SHA256_RSA4096 | rollback 0
Flags: 3
Descriptors: boot.os_version=17, boot.fingerprint=Xiaomi/custom_sweet/sweet:17/CP2A.260605.016/eng.ci
            dtbo.fingerprint=..., odm/od/product/system fingerprints, sys.security_patch=2026-10-01
```

### vbmeta_system.img — Flags 0, still the STOCK Xiaomi India vbmeta
```
Min libavb 1.2 | SHA256_RSA2048 | rollback 0 | Flags: 0
Descriptors: system.fingerprint=Xiaomi/miproduct_sweetin_in/missi:13/TKQ1.221013.002/V14.0.1.0.TKFINXM
            product/system_ext fingerprints = same stock
```

So: top-level vbmeta is verification-disabled (flags 3) by the port, while vbmeta_system
retains the stock India descriptor. This matches the ledger (AVB flags=3 to boot).

## Vendor — the Treble glue facts (the "what's needed")

From `vendor_build.prop` and live reads:
- `ro.product.vendor.brand=Xiaomi`, `.device=sweet`, `.name=sweet`, `.model=Redmi Note 10 Pro`
- `ro.vendor.build.fingerprint=Redmi/sweet_global/sweet:13/TKQ1.221013.002/V14.0.9.0.TKFMIXM:user/release-keys`
- `ro.product.first_api_level=30` (vendor launched on Android 11)
- `ro.product.property_source_order=odm,vendor,product,system_ext,system` (ODM-first)
- `ro.product.board=sm6150`, `ro.board.platform=sm6150`
- `ro.zygote=zygote64_32`
- `ro.apex.updatable=true`
- `plat_sepolicy_vers.txt = 202604` (vendor sepolicy version this build uses)
- VINTF `manifest.xml` target-level = **7**

**Key insight for porting:** this live vendor reports `plat_sepolicy_vers=202604` and
VINTF `target-level=7` — NOT the older 30.0. So the system's SELinux mapping must cover
`202604` (not just 30.0) and the framework matrix must accept target-level 7. This is a
newer vendor than the old recipe assumed; collect it as the current reference.

## Init services (vendor/init/, 62 rc)
Listed in `vendor/init/vendor_init_rc_list.txt`. Includes the Qualcomm/Lineage services
(composer 2.4, health, power lineage-libperfmgr, gnss, keymaster 4.1, cameras provider,
wifi, nfc nxp, etc.) — the actual HAL set this vendor provides.

## Seccomp policies (vendor/seccomp_policy/, 11)
codec2 base/ext, gnss, imsrtp, dsp, wfd hdcp/vndservice, wifidisplay — required for the
vendor service sandboxes.

---

## Reuse
- To port: take this vendor + boot + dtbo as the **base device layer**, glue the ColorOS
  userspace on top (per `docs/porting-guide-and-issue-ledger.md`).
- The fstab (boot + vendor) shows the winning separate-partition `my_*` layout + overlayfs.
- The vbmeta confirms AVB flags 3 (top) / 0 (system).
- Vendor sepolicy `202604` + target-level 7 is the current glue target.

## Vendor binaries & assets (the unique, porting-critical pieces)

| path | what | size |
|------|------|------|
| `vendor/camera/` | **camera sensor libs + tuned/sensormodule bins** (37 files) — the `s5kgw3`/`s5khm2` sensor libs the tint-fix and working camera depend on | 209M |
| `vendor/hal-bin/` | all 32 vendor HAL service binaries (`/vendor/bin/hw/`) | 7.2M |
| `vendor/audio/` | soundfx libs (13) + audio/etc config | small |
| `vendor/firmware_props.txt` | modem/baseband/radio/RIL props | — |
| `vendor/props/vendor_build.prop` | vendor build.prop | — |

These are the pieces the ledger says matter: the camera sensor libs (GW3/HM2 variants) are
exactly what makes a ported camera work on sweetin, and the HAL binaries are the service
executables the init rc refers to.

---

## Boot resources + ABI collection (added 2026-11-30, live device dd89fda1)

### Booting files — `boot-img/`
| path | what | importance |
|------|------|-----------|
| `boot-img/ramdisk/init` | first-stage `/init` binary (rs 3.1 MB, extracted from boot.img ramdisk) | exact init the kernel/ramdisk combo expects |
| `boot-img/ramdisk/fstab.default` | first-stage fstab: ext4+erofs on system/system_ext/product/vendor/odm/my_* + overlayfs + f2fs data | mount layout a booting port must match |
| `boot-img/ramdisk/fstab.emmc` | same, eMMC userdata variant | eMMC fallback |
| `boot-img/ramdisk/second_stage_resources/` | present but empty in this boot image | noted, nothing to copy |
| `boot-img/kernel_features.txt` | filtered `/proc/config.gz` report (kernel 4.14.357-openela-VantomKernel) | boot-critical kernel features |
| `boot-img/cmdline.txt` | full `cat /proc/cmdline` (939 B) | runtime cmdline incl. avb/verity state |

`prop.default` is **absent** from this ramdisk (verified `--ls`); the ramdisk only carries
`init`, `fstab.default`, `fstab.emmc` and the dir skeleton.

Kernel feature summary (all `=y`): EROFS_FS, BPF_SYSCALL, CGROUP_BPF, PSI, DM_VERITY,
PSTORE, SECURITY_SELINUX, ANDROID_BINDERFS, UCLAMP_TASK, F2FS_FS, FUSE_FS.
`DM_LINEAR` has no Kconfig symbol — it is a target inside `CONFIG_BLK_DEV_DM=y`.

### Boot/VINTF context
- vendor `vintf/manifest.xml`: `type="device" target-level="7"`; compatibility matrix `<version>37</version>`.
- `ro.product.first_api_level=30`, `ro.board.first_api_level` (empty), `ro.vndk.version` (empty),
  `ro.vendor.api_level=30`, `ro.build.version.sdk=37`.
- system abilist = `arm64-v8a` only, `ro.zygote=zygote64`; vendor abilist is dual
  (`arm64-v8a,armeabi-v7a,armeabi`, `ro.zygote=zygote64_32`).

### 32/64-bit ABI — `abi/` and `vendor/lib-hw/`, `vendor/lib-deps-32/`
| path | what |
|------|------|
| `abi/abi_props.txt` | per-partition `*.cpu.abilist*` + `ro.zygote` + API-level lines |
| `abi/build-props/` | raw pulled build.prop: system, vendor, my_product, my_stock, my_region, my_manifest |
| `abi/zygote-rc/` | `init.zygote32.rc`, `init.zygote64.rc` (no 64_32 / boringssl variants exist) |
| `abi/lib-inventory.txt` | 32 vs 64 lib counts, dual-ABI HAL list, full `/vendor/lib{,64}/hw` lists |
| `vendor/lib-hw/` | **all 23 32-bit `/vendor/lib/hw` HAL impl libs** (3.8M) |
| `vendor/lib-deps-32/` | 120 small (<2 MB) 32-bit `/vendor/lib` NEEDED deps (18M) |

Dual-ABI HALs = 22 of 37 (64-bit) / 23 (32-bit); 15 HALs are 64-only; 1 is 32-only
(`vendor.qti.hardware.bluetooth_audio@2.1-impl.so`). `/system/framework` has only `arm64`
(no `arm`) → 64-bit-only framework. `/system/lib` = 46 entries (32-bit compat stubs).

Not collected (reason): `/system_ext`, `/product`, `/odm` have no `build.prop` (verified
`ls: No such file or directory`); `init.zygote64_32.rc` / `init.zygote_boringssl.rc` do not
exist on this build.
