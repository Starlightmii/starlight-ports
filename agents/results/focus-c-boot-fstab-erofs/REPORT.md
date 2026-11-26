# Focus C — Boot image, fstab, partition layout, EROFS readiness

Date: 2026-11-02
Device: `dd89fda1` (sweet_global / M2101K6G per adb; bootloader cert M2101K6I per TASK-019)
Mode: **read-only** — no device write, no reboot, no flash. Host temp work in `/tmp/opencode/focusC`.
Tree: `/data/DNA/DNA_V2_FINAL`; boot: `/data/DNA/DNA_V2_FINAL_build/boot.img`.

## Verdict summary

| # | Item | Verdict |
|---|------|---------|
| 1 | Boot image (kernel/dtb/fstab/header) | **PASS** (kernel matches v1 1.3 backup; see caveats) |
| 2 | SAR / `system/system` layout | **PASS** |
| 3 | EROFS readiness (tools, kernel, filenames) | **PASS on device**; host lacks `mkfs.erofs`/`fsck.erofs` |
| 4 | Partition sizes vs 8.90 GB budget | **PASS** — ~8.291 GB packed, ~609 MB headroom |
| 5 | Build free space on `/data` | Same-dir full build **NOT FEASIBLE** (peak ~16.6–17.4 GB vs 5.10 GB free). Per-partition "build → pull → delete" + host `lpmake` **is feasible now**. |

---

## 1. Boot image — PASS

Source: `/data/DNA/DNA_V2_FINAL_build/boot.img`, 25,202,688 B,
sha256 `3f6eceb02e49fd7eedd99d2a748df029cb24920dffcc0d94264fe6949b911c4b`.
Boot partition is 128 MiB (`blockdev --getsize64 /dev/block/by-name/boot` → 134,217,728);
the v2 image is an unpadded 24 MiB boot image (normal); the two v1 files are 128 MiB
partition dumps.

`unpack_bootimg --format info`:
- `ANDROID!`, header v2, page size 4096, os_version 14.0.0, patch 2024-09.
- kernel gzip 20,833,815 B; ramdisk cpio 4,010,496 B; dtb 347,465 B.
- dtb address `0x1f00000`; cmdline identical to v1.

### Kernel
| Artifact | gzip sha256 | raw (gunzip) sha256 | Version string |
|---|---|---|---|
| v2 `boot.img` kernel | `7b16f51d4b32e64c5ccf8f5055be33527664f812746cfe6f0535bb94e70b51b0` | `1867c9bc48a6238ebff6ab5a33b30e6fa5f522880b3ec9d078db0566e585466f` | `4.14.357-Vortex-Hybrid-1.3-PORT-gb90ad463cac0` |
| `boot_v1_backup.img` kernel | same `7b16f51d…` | same `1867c9bc…` | same 1.3 |
| `DNA_DNA_WORKING_COS_17_SEP/boot/boot.img` (other dev's v1) | `02dfc0a6…` | `6c72308c…` | `4.14.357-Vortex-Hybrid-1.0-PORT` |

**Result:** v2 kernel is byte-identical to the v1 working **1.3** kernel
(`boot_v1_backup.img`) both compressed and uncompressed. It does **not** match the
other developer's v1 tree, which is Hybrid **1.0** — expected, not a failure.

### DTB / DTBO
- boot dtb: FDT magic `d00dfeed`, version 0x5, size 347,465,
  sha256 `78341c2a54ebb0ebfd5332798e36edf9a3bd6fcc66e5e657980eb7b59fe13dd4`
  (identical in v2, v1 backup and other-dev v1).
- SoC strings: `Qualcomm Technologies, Inc. SDMMAGPIE`, `qcom,sdmmagpie` — SM7150,
  correct for sweet. No literal `sweet` string in the base SoC dtb.
- Device-specific `sweet` is in `dtbo`: header magic `d7b7ab1e`, strings include
  `SWEET`, `xiaomi,ow_gpio`, xiaomi F4 display panels. Valid sweet dtbo.

### Ramdisk fstab
`fstab.default` and `fstab.emmc` are raw `newc` cpio (no gzip).
- `grep -c my_` → **16 in each file** (8 my_* mountpoints × ext4+erofs rows);
  32 line occurrences across both files, **8 unique my_* mountpoints**.
- Standard logical partitions present: `system`, `system_ext`, `product`, `vendor`,
  `odm` (2 rows each = 10 lines/file).
- my_* set: `my_product`, `my_stock`, `my_region`, `my_manifest`, `my_engineering`,
  `my_carrier`, `my_bigball`, `my_heytap` — all `logical,first_stage_mount,nofail`.
- `diff` v1 backup → v2 shows **only** the 16 my_* lines added per file; nothing
  else changed.
- ramdisk sha256: v2 `9c23d063…`; v1 backup `47004534…`; other-dev v1 `748f2fee…`.
  `init` is identical in all three (`62512799…`).

### Header args
`unpack_bootimg --format mkbootimg` output for v2 and v1 working is **identical**
(`diff` empty): header v2, os 14.0.0 / 2024-09, page 4096, base 0, kernel_offset
0x8000, ramdisk_offset 0x01000000, tags 0x100, dtb_offset 0x1f00000, board empty,
same cmdline. `boot/header` from the v1 tree matches too.

Caveats (not header mismatches):
- cmdline ends in `androidboot.selinux=permissive`; live `getenforce` = **Permissive**,
  `ro.boot.selinux=permissive`. This conflicts with goal.md's "SELinux enforcing".
- `os_version=14.0.0` is inherited from v1 (boot header, not Android SDK); harmless
  for boot but note it does not say 17.
- No AVB footer on boot.img (tail is zeros); boot partition is 128 MiB, image 24 MiB.
  Recovery/`dd` flashing is fine; do not assume fastboot.

---

## 2. SAR / system-as-root layout — PASS

Tree root `P = /data/DNA/DNA_V2_FINAL/system` (the system partition root):

| Path | Type | Evidence |
|---|---|---|
| `P/system` | directory | real `/system` dir |
| `P/etc` | symlink → `/system/etc` | `readlink` confirms |
| `P/init` | symlink → `/system/bin/init` | `readlink` confirms |
| `P/bin` | symlink → `/system/bin` | `readlink` confirms |
| `P/system/etc` | directory | real files (`ls` shows apns-conf.xml etc.) |
| `P/system/bin/init` | regular file 2,876,040 B | `stat` |
| `P/system/build.prop` | regular 11,760 B | starts `ro.product.system.brand=Redmi` |
| `P/system/product` | symlink → `/product` | correct |
| `P/system/system_ext` | symlink → `/system_ext` | correct |
| `P/system/vendor` | symlink → `/vendor` | correct |
| `P/apex` | empty dir (0 entries) | mountpoint `/apex` |
| `P/system/apex` | 35 APEX files, 349,144 KiB | real bundled APEXes |

No double nesting: `P/system/system` does **not** exist. The symlink trap is avoided:
the real files are under `DNA_V2_FINAL/system/system/`, while
`DNA_V2_FINAL/system/etc` is the symlink.

Root mountpoint dirs are empty (`product`, `system_ext`, `vendor`, `my_*` = 0 files),
so no duplicated content. Exception: `P/odm` contains 11 symlinks to `/vendor/odm/*`
(donor's odm-as-symlink skeleton). It is 0 bytes of data and is hidden at runtime by
the `/odm` mount from fstab; harmless, optionally clean.

`P/lost+found` (empty, from the ext4 extraction) will be packed into EROFS if left;
harmless but optional cleanup.

---

## 3. EROFS readiness — PASS on device; host tooling missing

### Tools
- Device `/system/bin/`: `mkfs.erofs`, `fsck.erofs`, `dump.erofs`, all **erofs-utils 1.8.3**;
  `mkfs` compressors: **lz4, lz4hc, deflate**. Supports `--file-contexts`, `--fs-config-file`,
  `-C` (big pcluster).
- Host: **`mkfs.erofs` / `fsck.erofs` MISSING**. Host has `lpmake`, `lpdump`, `lpunpack`,
  `avbtool`, `simg2img`, `mkbootimg`, `unpack_bootimg`, `lz4`.
  → Build EROFS on the device, or install `erofs-utils` on the host.

### Kernel support (Vortex-Hybrid 1.3, 4.14.357)
- `CONFIG_EROFS_FS=y`, `CONFIG_EROFS_FS_ZIP=y`, `CONFIG_EROFS_FS_XATTR/ACL/SECURITY=y`;
  `erofs` listed in `/proc/filesystems`.
- Symbols present: `z_erofs_load_lz4_config` (compr_cfgs) and
  `z_erofs_map_blocks_iter` / `z_erofs_destroy_pcluster_pool` (big pcluster).
- The kernel loop-mounts donor EROFS stubs carrying `compr_cfgs big_pcluster`
  (`/data/media/0/DNA/.../my_carrier.img` etc.) and reads them.
- All 9 measurement images pass `fsck.erofs` **RC=0**:
  system, system_ext, product, vendor, odm, my_product_v3, my_stock, my_region, my_manifest.
- Residual risk: live v1 partitions are **ext4**, so the EROFS boot path itself is not
  proven on this device. The 4.14 kernel has the code, but before first boot do a
  read-only mount test of a real data image (e.g. `system.img`) or use
  `-zlz4 -E legacy-compress` if a big-pcluster mount fails (ref 04/09 warns about old kernels).

### Filenames / content scan
- `find ... -print0` over all 13 tree dirs → **19,772 entries**:
  - non-ASCII filenames: **0**
  - invalid UTF-8: **0**
  - odd names (space, quote, backslash, colon, control, leading `-`, trailing space/dot): **0**
  - sockets / fifos / block / char devices: **0**
  - symlinks: 691 (fine for EROFS)
- No `del-app*`, `_debloated`, `*.bak/.orig/.rej/.swp/~` in the trees.
- Config files: `my_product_file_contexts` and `my_product_fs_config` now have **0
  non-ASCII** (the L3262 WeChat-icon failure is fixed; TASK-017 renamed the 3 icons and
  updated both files). `mkfs.erofs` test with Velvet succeeded (TASK-017, RC=0,
  1,599,422,464-byte image).
- **`config/cust_file_contexts` still has 79 non-ASCII lines.** `cust` is not in
  `DNA_V2_FINAL` and has no fstab mount, so it does not block the v2 super; it would
  block any future cust image built with `--file-contexts`.
- The measurement `my_stock.img` is **uncompressed EROFS** (features
  `sb_csum mtime xattr_filter 0padding`, no `compr_cfgs`/`big_pcluster`). Size estimate
  is therefore conservative; re-encoding with `-zlz4hc -C 16384` would likely reduce it.
- Note: the four tiny tree dirs `my_engineering`, `my_carrier`, `my_bigball`, `my_heytap`
  are currently **loop-mounted** with the donor stub images (leftover from prior
  inspection). Read-only audit did not unmount them; unmount before a clean final pack.

---

## 4. Partition sizes vs super budget — PASS

Packed sizes are the actual EROFS images built on the device on 2026-11-02
(`-zlz4hc -C 16384`, 4096-byte blocks), except my_product (TASK-017 pack test with Velvet)
and my_stock (uncompressed, 2026-11-01).

| Partition | raw `du -sb` (B) | raw GB | packed EROFS (B) | packed GB | ratio |
|---|---:|---:|---:|---:|---:|
| system | 1,533,332,164 | 1.533 | 1,017,454,592 | 1.017 | 0.664 |
| system_ext | 1,777,349,641 | 1.777 | 967,442,432 | 0.967 | 0.544 |
| product | 205,028,874 | 0.205 | 166,801,408 | 0.167 | 0.814 |
| vendor | 1,826,851,208 | 1.827 | 916,566,016 | 0.917 | 0.502 |
| odm | 8,277,430 | 0.008 | 4,169,728 | 0.004 | 0.504 |
| my_product (with Velvet) | 2,191,496,944 | 2.191 | 1,599,422,464 | 1.599 | 0.730 |
| my_stock | 3,486,557,711 | 3.487 | 3,609,497,600 | 3.609 | 1.035 (uncompressed) |
| my_region | 16,836,029 | 0.017 | 7,159,808 | 0.007 | 0.425 |
| my_manifest | 1,333,418 | 0.001 | 630,784 | 0.001 | 0.473 |
| 4 tiny stubs (bigball/carrier/engineering/heytap) | 14,640 | 0.000 | 1,343,488 (4×335,872) | 0.001 | — |
| **Total** | **11,047,078,059** | **11.047** | **8,290,488,320** | **8.290** | **0.751** |

Post-measurement tree deltas: system_ext +8,536 B (StarlightAnimOverlay.apk), vendor
+23,487 B (starlight-perf.sh/build.prop/rc), my_product Velvet + XML already counted.
→ **8,290,520,343 B ≈ 8.291 GB**.

- Budget 8.90 GB → **~609.5 MB headroom**.
- Physical `super` 9,126,805,504 B → **~797 MiB margin**.
- `lpdump /dev/block/by-name/super`: metadata v10.0, 2 slots, group
  `qti_dynamic_partitions` max 9,126,805,504 B (note: goal.md's 9,122,611,200 is older).
- The manifest's 8.008 GB total is **stale** — it omits Velvet (~281 MB packed).
  Use 8.291 GB.

### Size caveats
- my_product 1.599 GB is documented from TASK-017's successful pack test (includes
  PlayStore + Velvet); no image was preserved. v3 image 1.318 GB is stale (no Velvet).
- my_stock is packed **without compression**; compressing it would add headroom.
- Measurement images were built 19:03–19:21; the 32 KB of later files fit trivially.
- If my_stock is rebuilt, re-measure; do not rely on the 3.609 GB figure alone.

---

## 5. Available build space — same-dir build NOT feasible; streaming plan feasible

`df -k /data`: **Available 5,115,432 KiB**; `stat -f`: 1,246,090 free 4 KiB blocks =
**5,103,984,640 B (4.75 GiB; df -h 4.8 G)** on `/dev/block/sda34` (f2fs, 96% used).

Peak requirement to build the packed super in a separate dir on `/data`:
- 13 EROFS images: **8.29 GB**
- super output: **8.29 GB** (sparse) to **9.127 GB** (raw full device size)
- **Peak ≈ 16.58–17.42 GB** → deficit **~11.5–12.3 GB**. **Not feasible as-is.**

Reclaimable (do **not** delete without owner approval; rules forbid deleting
ROM images/donor trees/backups):
| Path | `du -sk` | GB | Note |
|---|---:|---:|---|
| `/data/DNA/v2_work/pack` | 10,365,242 | 10.61 | measurement images (TASK-014: safe to delete later) |
| `/data/DNA/DNA_DNA_WORKING_COS_17_SEP` | 9,410,749 | 9.64 | other dev's v1 tree; must never be v2 source |
| `/data/DNA/DNA_DNA_PORT_ROM` | 11,810,961 | 12.09 | extracted donor tree (keep) |
| `/data/media/0/DNA/DNA_DNA_PORT_ROM` | 12,377,252 | 12.67 | donor images (keep) |
| `/data/DNA/DNA_V2_FINAL` | 10,823,032 | 11.08 | work tree (keep) |
| `/data/DNA/BASE_MIXM` | 1,462,688 | 1.50 | base vendor source (keep) |
| `/data/DNA/STARLIGHT_V2` | 19,001 | 0.02 | v1 backup scripts |

Deleting `v2_work/pack` alone → ~15.71 GB free, still **0.9–1.7 GB short** of the
same-dir peak. Deleting the other dev's 9.64 GB tree would make it fit, but needs
explicit approval.

### Recommended feasible path
1. Build one partition at a time on the device with `/system/bin/mkfs.erofs`
   (`-zlz4hc -C 16384 --mount-point=/<part> --file-contexts=… --fs-config-file=…`).
   Largest single image is my_stock 3.61 GB — fits in the current 5.10 GB free
   (leaves ~1.5 GB slack).
2. `adb pull` each image to the host, delete it on the device, repeat.
3. Assemble `super.img` on the host (`lpmake`, 43 GB free on `/`); verify with
   `lpdump`, `fsck.erofs`, and per-partition sha256.
4. Recovery/sideload ZIP: `adb sideload` from the host — no device storage needed.
5. DSU test: the super image must be pushed to `/data` (~8.3–9.1 GB). At that point
   free `v2_work/pack` (10.61 GB, with approval) or equivalent; 5.10 GB is not enough.
6. Do **not** build in host `/tmp` (tmpfs 12 GB, 4.5 GB free). Use `/home`/`/` (43 GB).

---

## Risks / follow-ups (not fixed — read-only audit)
1. `androidboot.selinux=permissive` in both v1 and v2 cmdline; goal requires enforcing.
2. EROFS boot path is unproven: v1 ran ext4. Kernel has EROFS + big-pcluster code and
   mounts donor stubs; still do a read-only mount test of `system.img`/`my_stock.img`
   before first boot, or use `-zlz4 -E legacy-compress` if needed.
3. `config/cust_file_contexts` 79 non-ASCII lines — future cust build blocker.
4. my_stock image uncompressed — re-measure if rebuilt with compression.
5. Manifest size 8.008 GB is stale; 8.291 GB is the current estimate.
6. Tree has 4 donor loop mounts under `my_*`; unmount before final pack.
7. v2 boot.img is unpadded 24 MiB; boot partition is 128 MiB. `dd`/sideload is fine,
   but do not assume the installer pads it.
