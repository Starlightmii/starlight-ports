# TASK-007 — Pack the image set + build `super.img`

Date: 2026-11-02 22:20 – 2026-11-03 08:10 IST
Device: `dd89fda1` (root adb). No reboot, no flash, no fastboot.
Status: **DONE**
Tree: `/data/DNA/DNA_V2_FINAL` (read-only for this task)
Build dir: `/data/DNA/v2_work/pack/`

## 1. Result summary

| Item | Value |
|---|---|
| Partitions packed | 13 / 13 |
| Total packed (sum of images) | **6,669,549,568 B = 6.21 GiB = 6.67 GB** |
| Budget | ≤ 8.90 GB → **2.23 GB headroom** |
| `fsck.erofs` | rc=0 on all 13 |
| `super.img` apparent size | **9,126,805,504 B** (exact device super size) |
| `super.img` allocated on f2fs (`du`) | 6,519,912 KiB |
| `super.img` sha256 | `78f28bf9fc2f1823872d21a567ce5bb81f8de47b42dfc071776f93ee0ed98ebb` |
| super metadata | v10.0, 2 slots, 65,536 B max, 1,276 B used |
| Logical partitions in super | 13, all `readonly`, group `qti_dynamic_partitions` |
| Partition start alignment | 1 MiB (2048 sectors) — matches live super geometry |
| `lpdump` (device + host) | rc=0, 13 partitions |
| `lpunpack` round-trip (host) | rc=0; all 13 extracted sha256 == device images |
| Tree unchanged | 19,760 entries / du 10,823,032 KiB before == after; 0 files newer than task start |
| Final `/data` free | **12,688,844 KiB = 12.10 GiB** (`df -h` 13G) |
| Reboot/flash | none (`uptime` 2 days 6:10, continuous) |

## 2. Per-partition images

Built with `/system/bin/mkfs.erofs` 1.8.3:

```sh
mkfs.erofs -zlz4hc -C 16384 --mount-point=/<P> \
  --fs-config-file=config/<P>_fs_config \
  --file-contexts=config/<P>_file_contexts \
  images/<P>.img <tree>/<P>
```

For `system` the source is the SAR root `<tree>/system` and the mount point is
`/system` (see §5, note 1). All images are 4096-byte block EROFS with
`compr_cfgs big_pcluster`, lz4/lz4hc.

| Partition | Bytes | MiB | sha256 | fsck | tree entries = image inodes |
|---|---:|---:|---|---|---|
| system | 1,017,454,592 | 970.32 | `f47f8262…ba4e9` | 0 | 4,512 = 4,512 |
| system_ext | 967,446,528 | 922.63 | `3de362c9…89e3` | 0 | 3,998 = 3,998 |
| product | 166,801,408 | 159.07 | `43ab34ad…75fa` | 0 | 312 = 312 |
| vendor | 916,574,208 | 874.11 | `af6aaa5b…62b1` | 0 | 3,621 = 3,621 |
| odm | 4,169,728 | 3.98 | `cd98b33c…1da9` | 0 | 126 = 126 |
| my_product | 1,525,972,992 | 1,455.28 | `69f1d290…a728` | 0 | 4,341 = 4,341 |
| my_stock | 2,063,306,752 | 1,967.72 | `8ba91dda…5848` | 0 | 972 = 972 |
| my_region | 7,159,808 | 6.83 | `16f1d371…bacc` | 0 | 1,815 = 1,815 |
| my_manifest | 630,784 | 0.60 | `228ec53c…b570` | 0 | 22 = 22 |
| my_engineering | 16,384 | 0.02 | `3b2dd2bd…2595` | 0 | 22 = 22 |
| my_carrier | 8,192 | 0.01 | `640bdc8b…6335` | 0 | 17 = 17 |
| my_bigball | 4,096 | 0.00 | `6c4ae2cf…1906` | 0 | 7 = 7 |
| my_heytap | 4,096 | 0.00 | `5874b076…1b03` | 0 | 7 = 7 |
| **Total** | **6,669,549,568** | **6,360.57** | | | |

Full hashes: `/data/DNA/v2_work/pack/images/SHA256SUMS`.
Every image size is a multiple of 4096 B.

## 3. `super.img` layout (`lpdump`)

Built with device `lpmake`:

```sh
lpmake --metadata-size 65536 --super-name super --metadata-slots 2 \
  --device-size 9126805504 --block-size 4096 --alignment 1048576 \
  --group qti_dynamic_partitions:6669549568 \
  --partition <P>:readonly:<image_size>:qti_dynamic_partitions ... \
  --image <P>=images/<P>.img ... --output super.img
```

| Partition | Start sector | Sectors | Size (B) | Start align |
|---|---:|---:|---:|---|
| system | 2048 | 1,987,216 | 1,017,454,592 | 1 MiB |
| system_ext | 1,990,656 | 1,889,544 | 967,446,528 | 1 MiB |
| product | 3,880,960 | 325,784 | 166,801,408 | 1 MiB |
| vendor | 4,208,640 | 1,790,184 | 916,574,208 | 1 MiB |
| odm | 6,000,640 | 8,144 | 4,169,728 | 1 MiB |
| my_product | 6,008,832 | 2,980,416 | 1,525,972,992 | 1 MiB |
| my_stock | 8,990,720 | 4,029,896 | 2,063,306,752 | 1 MiB |
| my_region | 13,021,184 | 13,984 | 7,159,808 | 1 MiB |
| my_manifest | 13,035,520 | 1,232 | 630,784 | 1 MiB |
| my_engineering | 13,037,568 | 32 | 16,384 | 1 MiB |
| my_carrier | 13,039,616 | 16 | 8,192 | 1 MiB |
| my_bigball | 13,041,664 | 8 | 4,096 | 1 MiB |
| my_heytap | 13,043,712 | 8 | 4,096 | 1 MiB |

Group max = **6,669,549,568 B = sum of the 13 images** (per task instruction);
device size = 9,126,805,504 B; last partition ends at 6,678,384,640 B, so
2,448,420,864 B is unallocated inside the device. Partition starts/sizes are
unchanged from the first build (only the group max metadata changed).
`super.lpdump.txt` is stored next to the image.

## 4. Verification evidence

1. **fsck.erofs**: rc=0 for all 13 images (loop above).
2. **Inode completeness**: image inode count == `find <tree>/<P> | wc -l`
   for all 13 partitions (no file skipped).
3. **Region hash check**: for each partition, `dd` of its exact extent from
   `super.img` | `sha256sum` == `sha256sum images/<P>.img` → **13/13 MATCH**
   (`logs/verify_regions.log`).
4. **Independent `lpunpack` round-trip** (host tools, rerun on the final
   build): `lpdump` rc=0 and `lpunpack` extracted all 13 partitions; every
   extracted image sha256 == device image sha256 →
   `FINAL_LUNPACK_HASH_MATCH_ALL_13`. The pulled final `super.img` sha256
   equals the device value (`78f28bf9…8ebb`).
5. **Labels / spot content** (mounted ro):
   - system: `/init` and `/system/bin/init` = `init_exec`,
     `/system/build.prop` 0600 `system_file`, StarlightTorch APK +
     privapp-permissions XML present and `system_file`.
   - system_ext: `apex/com.android.vndk.v30.apex` (114,761,728 B),
     `etc/selinux/mapping/30.0.cil`, `com.qualcomm.location` — all
     `system_file` 0644/0755.
   - product: `priv-app/LunarisDolby/…` `system_file`.
   - vendor: `bin/starlight-torchd.sh` 0755 `vendor_qti_init_shell_exec`,
     `etc/init/starlight-torchd.rc`, `etc/dolby/dax-default.xml`,
     `etc/media_codecs.xml` → `vendor_configs_file`.
   - my_product: `priv-app/PlayStore/PlayStore.apk` (108,782,693 B) and
     `priv-app/Velvet/Velvet.apk` (353,834,924 B), `system_file`.
   - my_stock: FileManager/Clock/Calendar/Calculator2/OppoCompass2/
     NewSoundRecorder present; no `del-app`.
   - my_region / my_engineering / my_carrier / my_bigball / my_heytap:
     `build.prop` present (`system_file`).
6. **Tree pristine**:
   - `find /data/DNA/DNA_V2_FINAL -xdev | wc -l` = 19,760 (same as baseline).
   - `du -sk /data/DNA/DNA_V2_FINAL` = 10,823,032 (same as baseline).
   - `find <tree> -xdev -newer .t007_start | wc -l` = **0**.
   - The 4 pre-existing donor stub loop mounts (`my_engineering`, `my_carrier`,
     `my_bigball`, `my_heytap`) are still mounted read-only, unchanged.
   - `uptime` = 2 days 6:10 (continuous across the rebuild) → no reboot.

## 5. Issues / notes

1. **System source recipe (task prompt vs. evidence).** The prompt suggested
   `<tree>/system/system` with `--mount-point=/system`. That would drop `/init`,
   `/init.environ.rc` and the root symlinks. The donor `system.img` and the prior
   19:04 measurement image both have the SAR root (`system/` + root symlinks).
   Proven recipe: source `<tree>/system`, `--mount-point=/system`, which yields
   donor-identical labels (`/init` = `init_exec`, `/system/bin/init` =
   `init_exec`, `/system/build.prop` = `system_file`). This was used for all 13.
2. **Four tiny `my_*` partitions.** `my_bigball` / `my_heytap` are 1-block
   (4 KiB) EROFS images; `my_carrier` 8 KiB; `my_engineering` 16 KiB. The donor
   stubs are factory-padded to 335,872 B, but content/inode counts are identical.
   Explicit `mount -t erofs` works; plain auto-detect mount returned EIO for the
   1-block images. The v2 fstab rows specify `erofs`, so boot is unaffected.
3. **ODM props location.** The tree has `/odm/etc/build.prop`, not
   `/odm/build.prop`; the packed image matches the tree (pre-existing design,
   not touched).
4. **Super is raw (not Android sparse).** Apparent size is 9,126,805,504 B, but
   it occupies 6,519,912 KiB on f2fs (metadata + partition data; holes are
   unallocated). TASK-008 must expand/consume it without double-allocating
   `/data`; a `cp`/`dd` to another location will allocate the full 9.13 GB.
5. **DSU scope caveat for TASK-008.** Stock `gsi_tool`/DSU installs six images
   (`system`, `system_ext`, `product`, `vendor`, `odm`, `userdata`) on this
   device — it does not accept the eight `my_*` partitions. The 13-partition
   `super.img` is complete for recovery/sideload, but a stock DSU install cannot
   map all 13. Decide in TASK-008: recovery super flash, a DSU path that accepts
   a full super, or a DSU-specific 6-partition layout with `my_*` merged/omitted.
6. **Metadata choices.** Partitions carry `readonly` (live v1 metadata says
   `none`). The first build used group max = full device size, matching the
   live lpdump. Because the task instruction says "group qti_dynamic_partitions
   sized to the sum", the final build was rebuilt with group max =
   6,669,549,568 B (the exact image sum). Only that metadata field changed;
   partition extents are byte-identical (region hashes 13/13). Both choices
   boot; group max only caps future in-group resizes.
7. **32-bit shell arithmetic (during rebuild).** `/system/bin/sh` wrapped the
   6,669,549,568 B sum to a negative 32-bit value (`-1920385024`), so lpmake
   exited rc=64 without writing. Fixed by computing the sum with `awk` and
   asserting it equals 6,669,549,568 before calling lpmake; the old `super.img`
   was left untouched by the failed attempt.
8. **Device `lpdump` path quirk.** With a relative path (`lpdump super.img`)
   from inside the build dir it returns rc=66 "Failed to read metadata"; with
   the absolute path it parses rc=0. Use the absolute path (as done here and
   in `super.lpdump.txt`).
9. **Space cleanup.** Only stale measurement images were removed (system,
   system_ext, vendor, product, my_product old, my_region, odm, my_manifest;
   ~4.03 GiB). The latest reference `measure/my_product_v3.img`
   (1,318,047,744 B) and all logs/DONE markers were kept. No donor/tree/backup
   file was touched.

## 6. Artifacts

On device (`/data/DNA/v2_work/pack/`):
- `images/<P>.img` ×13, `images/SHA256SUMS`
- `super.img` (9,126,805,504 B apparent), `super.lpdump.txt`
- `logs/` (`<P>.log`, `mksuper.log`, `verify_regions.log`)
- `pack.sh`, `mksuper.sh`, `verify_regions.sh`

Host backup (outside the repo, hash-verified against the final build):
`/home/starlight/tmp/task007/` contains `super.img` (sha256 `78f28bf9…8ebb`,
same as device) and `unpacked/` (13 images extracted by `lpunpack` from that
final image, hashes 13/13 match).
