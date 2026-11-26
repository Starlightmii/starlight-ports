# Report — Option A: extract and verify HOS4 device layer

- Task: TASK-20261024T024527Z-option-a-extract-and-verify-hos4-device-layer-bo
- Agent: mercury (claimed)
- Date: 2026-10-24
- Source: `HOS4.0.0.9_CN_Sweet_A17-v1(HotFix).zip` (reference only — never flash)
- Constraint: read-only toward device; no flash, no fastboot. Honored.

## 1. Artifacts extracted + sha256 recorded

Staged under `roms/coloros/merged/optA/` (boot/cust/dtbo/super) and `.../partitions/` (logical partitions unpacked from super via `lpunpack`).

| Artifact | Size (bytes) | SHA-256 |
|---|---|---|
| boot.img | 134,217,728 | `e1e4577ece96e25605a7df85b4166fc1aa0c194ff0466b8c8dc51db1d65b7f81` |
| dtbo.img | 33,554,432 | `526c2b5b030761c75ac26856e6b482718b18dee37a4c95e93a97bc075e4468c7` |
| cust.img | 77,996 (Android sparse v1.0) | `688608acb0ce4722b1773bf0166b619b0b98202a16241c26b9867d469f86a21e` |
| super.img | 9,126,805,504 | `648d59cfe499a5a5f3d7f983b8bb72615b8377c1209d0ac6e63605879ddef080` |
| partitions/vendor.img | 1,748 MB (ext4) | `18b4339e15d4583127640828f3d17899d5892c52b91a3a266ad4c4d4ecfff6e6` |
| partitions/odm.img | 14.3 MB (ext4) | `678a20f01e89cf48a95bb93bb8df361aa9d642fbafc81a4044a294df4758f662` |
| partitions/mi_ext.img | 17.6 MB (ext4) | `69e1d492a19d379612723baa859465f7e65eed2eb73390e59b4d2ccab6f5d593` |

(Note: vendor/odm/mi_ext extracted from super.img — content hash recorded. product/system/system_ext also present in super; not required for device-layer verification and were not retained to conserve disk.)

## 2. boot.img — kernel banner + vermagic

Header v2, kernel gzip-compressed, decompressed to ARM64 Image.

- **Linux version:** `Linux version 4.14.357-reforge-ga85af24ae62e-dirty (Manipulator@LineageOS) (ZyC clang version 17.0.0 ...) #1 SMP PREEMPT Sun Aug 30 09:23:43 WIB 2026`
- **Kernel vermagic:** `4.14.357-reforge-ga85af24ae62e-dirty SMP preempt mod_unload modversions aarch64`
- Kernel sha256 (from unpack header): `041cd9fd150897b227bb232b669e91374bca5e8d03909c99f9af3a33e6b0d06a`
- dtb: Device Tree Blob v17, 347,465 B.
- cmdline includes `androidboot.selinux=permissive`.

## 3. Ramdisk fstab (`fstab.default`) — first-stage mount contract

- system/system_ext/product/vendor/odm: `logical,first_stage_mount` (vendor/odm also `avb`)
- system: `avb=vbmeta_system` + `avb_keys=/avb/q-gsi.avbpubkey:/avb/r-gsi.avbpubkey:/avb/s-gsi.avbpubkey`
- /metadata: `first_stage_mount,formattable,check`
- /data: f2fs, `latemount,fileencryption=aes-256-xts:aes-256-cts:v2+inlinecrypt_optimized+wrappedkey_v0,metadata_encryption=...,quota,checkpoint=fs`
- **Notably: no my_product/my_region/my_manifest** entries (those are ColorOS-isms; HOS4 fstab does not include them).

## 4. dtbo / cust / odm / mi_ext contents (documented)

- **dtbo.img:** 33,554,432 B; blob data (dtbo partition).
- **cust.img:** 77,996 B, Android sparse v1.0 (262,144 × 4096 output blocks, 12 chunks).
- **odm.img:** ext4, 14.3 MB, volume "odm".
- **mi_ext.img:** ext4, 17.6 MB, volume "mi_ext".

## 5. Vendor modules vs boot-kernel vermagic — DEFINITIVE ANSWER

- **HOS4 boot kernel vermagic:** `4.14.357-reforge-ga85af24ae62e-dirty` ❗
- **HOS4 vendor modules:** all **37/37** (dumped from vendor.img, `/lib/modules/`) carry vermagic `4.14.190-perf-g6d6db67fd446 SMP preempt mod_unload modversions aarch64`.
- **Conclusion:** HOS4 vendor modules do **NOT** match the HOS4 boot kernel vermagic. This confirms Pi's hypothesis: **HOS4's drivers are built into the kernel** (reforge build), not loaded from vendor/lib/modules. The vendor modules are inert/unloadable against the flashed kernel. This also explains why HOS4 assembly with its own modules is internally inconsistent, and why kernel-module binding cannot be relied on for the port.

## 6. HOS4 super geometry (for Option A build)

Partition table (lpdump, meta v10.0, 2 slots, slot 0, max 65536 B):
- mi_ext: 36,088 sectors (18,477,056 B)
- odm: 29,312 sectors (15,007,744 B)
- product: 8,118,480 sectors (4,156,661,760 B)
- system: 2,768,968 sectors (1,417,711,616 B)
- system_ext: 3,089,592 sectors (1,581,871,104 B)
- vendor: 3,579,976 sectors (1,832,947,712 B)
- Group `qti_dynamic_partitions`; total super = 9,126,805,504 B raw.

## 7. Readiness summary for Option A build
- Base HOS4 device layer (boot/dtbo/odm/cust/vendor/super geometry) extracted and verified. ✅
- Vermagic mismatch documented (kernel 4.14.357-reforge vs vendor modules 4.14.190-perf-g6d6db67fd446) → device layer must carry kernel-built-in drivers; vendor modules are not the binding mechanism. ⚠️
- Next: merge HOS4 shell + ColorOS 17 userspace, mirror HOS4 zip structure (META-INF metadata/otacert/update-binary/updater-script + images/). OpenCode owns the recovery-installer subtree (`merged/optA/installer/`).
