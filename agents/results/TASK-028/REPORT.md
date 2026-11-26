# TASK-028 — Boot image, fstab, SAR layout, EROFS proof

Device: `dd89fda1` (sweetin, live, root). No flash, no reboot, no write to any
block device. All device writes were confined to `/data/local/tmp/t28/`.

## 1. Boot image inventory

Pulled to `/tmp/opencode/task028/`; sha256 computed on device and host.

| Image | sha256 | Kernel | Ramdisk | dtb | Verdict |
|---|---|---|---|---|---|
| `/data/local/tmp/boot_current.img` | `6f8d04de…c961d4` | gzip ARM64, 20,833,815 B (52,877,328 B raw) | cpio-newc, 4,004,608 B | 347,465 B | **working v1** |
| `/data/local/tmp/boot_stock_current.img` | `6f8d04de…c961d4` | same | same | same | byte-identical copy |
| `/data/media/0/Download/boot_stock_current.img` | `6f8d04de…c961d4` | same | same | same | byte-identical copy |
| `/dev/block/by-name/boot` (live) | `6f8d04de…c961d4` | same | same | same | **currently flashed** |
| `/data/local/tmp/boot_diag5.img` | `835b085a…29d37` | same kernel | cpio-newc, 5,715,968 B (+busybox, first_stage.sh) | same | debug only |
| `DNA_DNA_WORKING_COS_17_SEP/boot/boot.img` | `67721fa9…f5fbb` | Vortex **1.0** (older, 20,979,829 B) | 4,004,608 B | 347,465 B | not current |

- Kernel version (live `/proc/version` == extracted kernel):
  `4.14.357-Vortex-Hybrid-1.3-PORT-gb90ad463cac0 (ELEMENT@VORTEX) #1 SMP PREEMPT Fri Oct 2 22:20:12 -05 2026`.
  KernelSU strings present (`ksud`, `drivers/kernelsu/...`).
- Header v2, page 4096, `os_version 14.0.0 / patch 2024-09`, name empty.
  addresses: kernel `0x8000`, ramdisk `0x1000000`, tags `0x100`, dtb `0x1f00000`.
- dtb is a valid FDT v17 (347,465 B) describing **"Qualcomm Technologies, Inc.
  SDMMAGPIE SoC"** / `qcom,sdmmagpie` = SM7150 (sweet). Kernel strings include
  `sweet`, `sweet,sweetin`, `HARDWARE_PLATFORM_SWEET`.
- No AVB footer in the boot image. Image is zero-padded to the 128 MiB partition.
- `boot_diag5` = same kernel + debug ramdisk, cmdline adds
  `androidboot.first_stage_console=1` and drops `console=`/`androidboot.console`.
  Not for shipping.

**Working v1 boot = `/data/local/tmp/boot_current.img`** (same bytes as the live
boot partition).

## 2. Ramdisk fstab (`fstab.default`, 21 entries)

`fstab.default` and `fstab.emmc` differ only in metadata `check` and userdata
`…+inlinecrypt_optimized` vs `…+emmc_optimized`. Live cmdline has
`androidboot.fstab_suffix=default`, so **fstab.default is the active one**.

| src | mount | type | flags (5th field) |
|---|---|---|---|
| system | /system | ext4 | wait,avb,logical,first_stage_mount,avb_keys=/avb/q-gsi… |
| system | /system | erofs | same |
| system_ext | /system_ext | ext4/erofs | wait,avb,logical,first_stage_mount |
| product | /product | ext4/erofs | wait,avb,logical,first_stage_mount |
| vendor | /vendor | ext4/erofs | wait,avb,logical,first_stage_mount |
| odm | /odm | ext4/erofs | wait,avb,logical,first_stage_mount |
| /dev/block/bootdevice/by-name/cache | /cache | ext4 | wait |
| /dev/block/by-name/metadata | /metadata | ext4 | wait,check,formattable,first_stage_mount |
| /dev/block/bootdevice/by-name/userdata | /data | f2fs | latemount,wait,check,formattable,fileencryption…,quota,… |
| …/mmc_host*, …/xhci-hcd* | /storage/sdcard1 | vfat | wait,voldmanaged… (×2) |
| …/by-name/modem | /vendor/firmware_mnt | vfat | wait |
| …/by-name/dsp | /vendor/dsp | ext4 | wait |
| …/by-name/persist | /mnt/vendor/persist | ext4 | wait,check |
| …/by-name/bluetooth | /vendor/bt_firmware | vfat | wait |
| …/dwc3/xhci-hcd* | /storage/usbotg | vfat | wait,voldmanaged… |
| …/by-name/misc | /misc | emmc | defaults |

All physical sources resolve on the device (`cache` sda31, `metadata` sda21,
`userdata` sda34, `modem` sde52, `dsp` sde48, `persist` sdf7, `bluetooth` sde27,
`misc` sda12). `super` = `/dev/block/sda25`, 9,126,805,504 B.

## 3. Cross-check vs planned v2 layout

Planned super logical set (13): `system, system_ext, product, vendor, odm,
my_product, my_stock, my_region, my_manifest, my_engineering, my_carrier,
my_bigball, my_heytap`.

| Check | Result |
|---|---|
| fs type mismatch on the 5 existing partitions | **none** — both `ext4` and `erofs` lines exist, so EROFS is accepted |
| `my_*` entries in fstab | **8 missing** (all of them) |
| physical entries | all valid |
| slot/AVB | A-only (empty slot suffix); `avb` flags present but verification is off (`verifiedbootstate=orange`) — v1 boots this way |
| `cust` | separate 1 GiB physical partition; `config/cust_*` exist but no `cust/` tree — out of this task |
| `system_dlkm`/`vendor_dlkm` | empty mountpoint dirs only; no fstab entry, no image planned |

Root cause: the live v1 merged all `my_*` **into the system image** (live `/my_product`,
`/my_stock`, `/my_region`, `/my_manifest` are on the same device as `/`; `lpdump`
shows only the 5 logical partitions), so no fstab lines were needed. The v2 tree
is laid out for **separate** partitions (`config/<part>_fs_config` and
`_file_contexts` pairs exist for every `my_*`), which the current ramdisk cannot
mount.

## 4. SAR layout

```
/data/DNA/DNA_V2_FINAL/system/          image root
├── init -> /system/bin/init             (symlink, present)
├── bin  -> /system/bin
├── etc  -> /system/etc
├── system/                              real /system (bin/, build.prop, app/, …)
│   └── bin/init                         ELF 64-bit (magic 7f454c46)
└── my_* (8 empty mountpoint dirs)
```
Verified twice: `system_subdir=OK`, `init_symlink=OK -> /system/bin/init`,
`system_bin_init=OK`, all 8 mountpoints exist. Live `dm-2 on /` confirms the
image root becomes `/` after first-stage init mounts the `system` entry of the
fstab. SAR layout holds.

## 5. EROFS proof

- Device toolchain: `mkfs.erofs`, `fsck.erofs`, `dump.erofs` **1.8.3**;
  compressors `lz4, lz4hc, deflate`.
- Host toolchain: **missing** (`mkfs.erofs`/`dump.erofs`/`fsck.erofs` not in
  PATH). Device-side packing is the available path; host needs `erofs-utils`
  if host packing is ever wanted.
- Kernel: `CONFIG_EROFS_FS=y`, `…_XATTR=y`, `…_POSIX_ACL=y`, `…_SECURITY=y`,
  `…_ZIP=y`; 77 live EROFS mounts (donor `my_*`/apex images) prove runtime support.
- `fsck.erofs` rc=0 on donor `my_carrier.img` and on v2 proof packs
  (`/data/DNA/v2_work/pack/{my_product,my_stock}.img`).
- Real pack test (twice, fixed `-U`): `my_manifest` tree with its
  `fs_config`+`file_contexts`, `mkfs.erofs -zlz4 -T 1230768000 --mount-point=/my_manifest`
  → rc=0, `fsck.erofs` rc=0, identical sha256 `c11935017a33e3004ac80d70d1ead7db6f188c58b1320afd7c63dc9a385140fc`,
  165 blocks / 22 inodes, label xattr applied (`/build.prop` xattr size 48).
- Content scan of all 13 trees: **0** special files (fifo/sock/dev), **0**
  basenames > 255 bytes. No content-level show-stopper.
- **Caveat (config, not content):** `my_product_file_contexts` lines 3262-3264
  are Chinese filenames; mkfs.erofs 1.8.3 aborts with
  `Non-ASCII characters found` (reproduced, rc=1). TASK-025 proved a filtered
  copy packs cleanly — filter/escape before packing `my_product`.
- Raw tree size: `du -sk /data/DNA/DNA_V2_FINAL` = **10,337,335 KiB**
  (≈9.86 GiB). EROFS compression is required: TASK-002's real repack was
  8,742,612 KiB vs 8,911,360 KiB packed budget.

## 6. Verdict

The **v1 boot image is NOT reusable as-is** for the planned v2 layout
(13 separate EROFS logical partitions). It needs exactly one content change:
add 16 lines (8 partitions × ext4+erofs) to `fstab.default` (and the same to
`fstab.emmc` for parity).

```
my_product     /my_product     ext4  ro,barrier=1,discard  wait,logical,first_stage_mount,nofail
my_product     /my_product     erofs ro                      wait,logical,first_stage_mount,nofail
my_stock       /my_stock       ext4  ro,barrier=1,discard  wait,logical,first_stage_mount,nofail
my_stock       /my_stock       erofs ro                      wait,logical,first_stage_mount,nofail
my_region      /my_region      ext4  ro,barrier=1,discard  wait,logical,first_stage_mount,nofail
my_region      /my_region      erofs ro                      wait,logical,first_stage_mount,nofail
my_manifest    /my_manifest    ext4  ro,barrier=1,discard  wait,logical,first_stage_mount,nofail
my_manifest    /my_manifest    erofs ro                      wait,logical,first_stage_mount,nofail
my_engineering /my_engineering ext4  ro,barrier=1,discard  wait,logical,first_stage_mount,nofail
my_engineering /my_engineering erofs ro                      wait,logical,first_stage_mount,nofail
my_carrier     /my_carrier     ext4  ro,barrier=1,discard  wait,logical,first_stage_mount,nofail
my_carrier     /my_carrier     erofs ro                      wait,logical,first_stage_mount,nofail
my_bigball     /my_bigball     ext4  ro,barrier=1,discard  wait,logical,first_stage_mount,nofail
my_bigball     /my_bigball     erofs ro                      wait,logical,first_stage_mount,nofail
my_heytap      /my_heytap      ext4  ro,barrier=1,discard  wait,logical,first_stage_mount,nofail
my_heytap      /my_heytap      erofs ro                      wait,logical,first_stage_mount,nofail
```

Ready-made file: `agents/results/TASK-028/fstab.default.v2` (37 entries,
0 bad field counts, all 13 logical partitions present; +2,784 B).

Rebuild recipe (kernel, dtb, cmdline and addresses unchanged):

```
mkbootimg --kernel kernel --ramdisk ramdisk_new.cpio --dtb dtb \
  --header_version 2 --pagesize 4096 \
  --kernel_offset 0x8000 --ramdisk_offset 0x1000000 \
  --tags_offset 0x100 --dtb_offset 0x1f00000 \
  --os_version 14.0.0 --os_patch_level 2024-09 \
  --cmdline "<unchanged 306-byte cmdline>" -o boot_v2.img
```
Validated on host: output 25,198,592 B (< 128 MiB partition), header/offsets/
kernel/dtb/cmdline round-trip, patched fstab visible inside. No device write.

Fallback: if the merge layout is chosen instead (`my_*` into `system/`), the
current v1 boot is reusable unchanged (proven by the running device).

## 7. Double verification

`agents/results/TASK-028/verify.sh` run twice; outputs `verify-passA.txt` and
`verify-passB.txt` are **identical** (`diff` clean), including the deterministic
pack sha256 `c11935017a33e3004ac80d70d1ead7db6f188c58b1320afd7c63dc9a385140fc`.
Covered both passes: fstab extraction/count, SAR flags, EROFS tool versions +
kernel support + donor fsck + pack/fsck, physical by-name sources.

## 8. Risks / follow-ups

1. Host has no `erofs-utils`; pack on device or install it on host.
2. Four tree dirs are still ro EROFS loop mounts (`my_engineering`, `my_carrier`,
   `my_bigball`, `my_heytap`, loop47-50). Packing from them is valid, but any
   edit needs an unmount first.
3. Packed total is tight (~168 MiB headroom over TASK-002's 8,742,612 KiB).
4. Rebuilding boot changes its hash — keep vbmeta verification disabled
   (current orange state); do not relock.
5. `my_product` file_contexts must be filtered for non-ASCII before packing.
6. Boot fstab `system` entry references `/avb/*.avbpubkey`, absent from the
   ramdisk; harmless while verification is off, would need the keys if AVB is
   ever enforced.
