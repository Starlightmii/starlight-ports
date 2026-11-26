# MERGE_PLAN — v3 (5-partition v1-style, my_* folded into system)

Device: sweetin `dd89fda1` · Author: ds-flash · Date: 2026-11-03
Status: **PLAN ONLY — nothing built, nothing flashed, no reboot.**
This file supersedes the v2 13-partition approach. Owner decision: go back to the
layout that actually boots v1 (5 logical partitions), fold every `my_*` tree into
`system`, and validate with DSU.

---

## 1. Why (v2 failure summary)

v2 packed 13 logical partitions (`system system_ext product vendor odm my_*`).
That layout requires a boot ramdisk whose first-stage fstab lists all 9 `my_*`
mounts. Consequences:

- v2 boot (`DNA_V2_FINAL_build/boot.img`, sha `3f6eceb0…`) had to be flashed.
- DSU could not mount `my_*` under the live v1 boot (no fstab rows).
- v2 `system.img` shipped the stock `gsid` (`9d6983…`); only the patched
  loop-fallback `gsid` (`a1dfbbd5…`) lets a DSU boot.
- Result: unstable v2 first boot + reboot loop; rollout abandoned.
- The v2 build artifacts were deleted 2026-11-03 (see §8).

v1 works because all `my_*` content lives **inside the system image** as
top-level directories. Runtime `/my_stock` etc. are directories on the system
partition, not separate mounts.

Evidence (2026-11-03, live device):
- `lpdump /dev/block/sda25` → exactly 5 partitions:
  odm 26,148,864 B · product 169,353,216 B · system 5,209,960,448 B ·
  system_ext 1,800,081,408 B · vendor 1,863,098,368 B (sum 9,068,642,304 B).
- `mount | grep ' / '` → `/dev/block/dm-2 on / type ext4`; `/my_stock`,
  `/my_product`, … are directories under it (no `my_*` mounts).
- Boot ramdisk fstab (v1, sha `6f8d04de…`) has **ext4 + erofs** entries for
  `system, system_ext, product, vendor, odm`, and **no** `my_*` rows.
- `/system/bin/gsid` on the live v1 ROM = `a1dfbbd5…` (patched, loop fallback).
- `ro.boot.dynamic_partitions=true`, `ro.boot.veritymode=orange`
  (verification not enforcing; unsigned images are accepted — v2 proved it).
- Toolchain on device: `mkfs.erofs` 1.8.3, `mke2fs`, `e2fsdroid`, `lpdump`,
  `gsi_tool`; `lpmake` at `/data/local/tmp/dna_tools/assets/tools/lpmake`
  (host also has `sweet-rom-porting/scripts`).
- Donor images loop-mount OK: `mount -t erofs -o loop,ro
  /data/media/0/DNA/DNA_DNA_PORT_ROM/system.img /data/local/tmp/mnt_sys`
  → MOUNT_OK, 989 MB, unmounted cleanly. Donor images are EROFS
  (magic `e2 e1 f5 e0` at offset 1024), except no `vendor.img` exists
  (vendor comes from the WORKING tree / BASE_MIXM).

---

## 2. Target layout

| # | Partition | Mount | Source tree (V3 build) | Pack mount-point | v2 image size (est.) |
|---|---|---|---|---|---|
| 1 | system (merged) | `/` | `DNA_V3_MERGED/system` = V2_FINAL/system + folded `my_*` | `/` | 4,688,011,264 B |
| 2 | system_ext | `/system_ext` | `DNA_V2_FINAL/system_ext` | `/system_ext` | 967,446,528 B |
| 3 | product | `/product` | `DNA_V2_FINAL/product` | `/product` | 166,801,408 B |
| 4 | vendor | `/vendor` | `DNA_V2_FINAL/vendor` (EEA, v1-proven) | `/vendor` | 916,574,208 B |
| 5 | odm | `/odm` | `DNA_V2_FINAL/odm` (NFC-stripped) | `/odm` | 4,169,728 B |

Total estimated = **6,743,003,136 B (6.28 GiB)**, same as the v2 image sum
because the merge only moves `my_*` bytes into `system`.
Super target = 9,126,805,504 B; DSU `--gsi-size` per partition = exact image
size (all mkfs.erofs output is 4096-aligned).

Merge mapping (fold these 8 trees into the system image root):
`my_bigball, my_carrier, my_engineering, my_heytap, my_manifest, my_product,
my_region, my_stock`.
`my_company`, `my_preload`, `my_reserve` have no donor image and stay empty
mountpoint dirs already present in `V2_FINAL/system` (same as v1 live).

---

## 3. Source / no-touch list

Used to build:
- `/data/DNA/DNA_V2_FINAL` — the fixed port tree (all TASK fixes). Read-only
  reference; never destroyed.
- `/data/DNA/DNA_DNA_WORKING_COS_17_SEP` — v1 tree: patched `gsid`, v1 merged
  `system_fs_config` / `system_file_contexts` (4,245 `my_product` entries) used
  as the label cross-check; EEA vendor/odm baseline.
- `/data/DNA/BASE_MIXM/vendor.img` — MIXM vendor fallback (keep).
- `/data/media/0/DNA/DNA_DNA_PORT_ROM/*.img` — 12 donor EROFS images (donor
  `vendor` absent by design). Images are authoritative; the extracted donor
  tree `/data/DNA/DNA_DNA_PORT_ROM/` is flagged corrupt in `goal.md` and is
  **not** used for the build.

Not touched: donor images/trees, WORKING tree, V2_FINAL, BASE_MIXM, ZIPs,
`/data/media` (except the named DNA paths), current `/data`.

---

## 4. Merge procedure (commands, not yet run)

### 4.1 Create the merged system tree without duplicating bytes
All trees are on the same filesystem, so hardlinks keep V3 ≈ free while V2
stays intact. **Rule: never edit a linked file in place** — replace it
(`rm` + `cp`) or the V2 reference changes too.

```sh
mkdir -p /data/DNA/DNA_V3_MERGED/{config,images}
cp -al /data/DNA/DNA_V2_FINAL/system /data/DNA/DNA_V3_MERGED/system
cd /data/DNA/DNA_V3_MERGED/system
for p in my_bigball my_carrier my_engineering my_heytap my_manifest my_product my_region my_stock; do
  rm -rf "$p"                                     # empty mountpoint dir in the copy
  cp -al "/data/DNA/DNA_V2_FINAL/$p" "$p"         # hardlinked content
done
```

Result: image root `/` contains `system/`, the now-populated `my_*` dirs, and
empty `product/ vendor/ odm/ system_ext/` mountpoint dirs — identical shape to
the live v1 system partition.

### 4.2 Bake the patched gsid into the merged system
`V2_FINAL/system/system/bin/gsid` is **stock** (`9d6983…`, a v2 DSU blocker).
The v1 live / WORKING copy is patched (`a1dfbbd5…`):

```sh
rm -f system/system/bin/gsid
cp -a /data/DNA/DNA_DNA_WORKING_COS_17_SEP/system/system/bin/gsid system/system/bin/gsid
sha256sum system/system/bin/gsid   # must be a1dfbbd536b97c936344048b45ffa9da8e728f86e7fc249a04b9f505e76a8f48
```

### 4.3 Build the merged system configs
`mkfs.erofs` needs one fs_config + one file_contexts for the merged image.
V2 has per-partition pairs; their path prefixes already match the merged image
root (`system/...` and `my_product/...` for fs_config; `/system/...` and
`/my_product/...` for contexts), so they concatenate directly (dedupe by path,
drop the duplicated `/` root line).

```sh
cfg=/data/DNA/DNA_V3_MERGED/config
cp /data/DNA/DNA_V2_FINAL/config/system_fs_config       "$cfg"/
cp /data/DNA/DNA_V2_FINAL/config/system_file_contexts   "$cfg"/
{
  grep -v '^/$' "$cfg/system_fs_config"
  for p in my_bigball my_carrier my_engineering my_heytap my_manifest my_product my_region my_stock; do
    grep -v '^/$' "/data/DNA/DNA_V2_FINAL/config/${p}_fs_config"
  done
} | awk '!seen[$1]++' > "$cfg/system_fs_config.merged"
{
  grep -v '^/ ' "$cfg/system_file_contexts"
  for p in my_bigball my_carrier my_engineering my_heytap my_manifest my_product my_region my_stock; do
    grep -v '^/ ' "/data/DNA/DNA_V2_FINAL/config/${p}_file_contexts"
  done
} | awk '!seen[$1]++' > "$cfg/system_file_contexts.merged"
```

Then reconcile the merged tree against the merged configs (host script, dry run
first, then `--apply`; empty prefixes because keys are already image-root
relative / absolute):

```sh
python3 sweet-rom-porting/scripts/config_sync.py \
  --tree /data/DNA/DNA_V3_MERGED/system --part system \
  --fs-config "$cfg/system_fs_config.merged" \
  --contexts  "$cfg/system_file_contexts.merged" \
  --fs-prefix "" --ctx-prefix ""
# expect MISSING 0 / 0; then add --apply
```

Sanitize before packing (known mkfs.erofs 1.8.3 trap): strip NUL bytes and
backslash-escaped regex remnants, then verify no NUL and no invalid line:
`grep -P '\x00' file` must be empty; every line must be `<path> <label>`.

### 4.4 Pack the five EROFS images

```sh
T=/data/DNA/DNA_V3_MERGED
I=$T/images; C=$T/config
mkfs.erofs -zlz4hc -C 16384 --mount-point=/ \
  --fs-config-file=$C/system_fs_config.merged \
  --file-contexts=$C/system_file_contexts.merged \
  $I/system.img $T/system
for p in system_ext product vendor odm; do
  mkfs.erofs -zlz4hc -C 16384 --mount-point=/$p \
    --fs-config-file=/data/DNA/DNA_V2_FINAL/config/${p}_fs_config \
    --file-contexts=/data/DNA/DNA_V2_FINAL/config/${p}_file_contexts \
    $I/$p.img /data/DNA/DNA_V2_FINAL/$p
done
```
(`-C 16384` matches the v2 pack and donor cluster size; keep 4096 output
alignment for DSU. If a partition hits the Chinese-named WeChat line issue,
clean that one contexts line first — see TASK-025 note.)

Verify: `fsck.erofs`/loop-mount each image read-only, `sha256sum`, total ≤
9,126,805,504 B.

### 4.5 Super image (optional; local artifact only — not needed for DSU)
Only if a 5-partition super.img is wanted for recovery tests. Use the v2
`mksuper.sh` with `PARTS="system system_ext product vendor odm"`, image sizes
from `stat -c %s`, group size = sum, device-size 9,126,805,504. Do **not**
reuse the v2 geometry blindly: product's v2 image (166.8 MB) is only 2.5 MB
smaller than v1's 169.3 MB extent. `lpmake` with per-image sizes + 1 MiB
alignment avoids a tight fit.

### 4.6 DSU install (after explicit owner approval; no reboot here)
Write an `install-dsu-5.sh` modelled on the deleted v2 script:

1. Preflight (read-only): live boot sha starts `6f8d04de…` (v1, has the 5
   first-stage fstab rows and **no** `my_*` rows); `gsid` in `system.img` =
   `a1dfbbd5…`; 5/5 images present and 4096-aligned; free ≥ 17,943,838,720 B.
2. `cat images/<p>.img | gsi_tool install --partition-name <p>
   --gsi-size <size> [--userdata-size 2147483648 --no-reboot]` for
   `system, system_ext, product, vendor, odm` (system first).
3. `gsi_tool disable` to leave it disarmed. Arming (`gsi_tool enable -s`) and
   reboot happen only with owner approval.
4. Cleanup/rollback: `gsi_tool disable; gsi_tool wipe` — host OS and `/data`
   are untouched (DSU is non-destructive).

Note: `gsi_tool` on this build has no `--force-skip-verification`; AVB is
orange/disabled, and v2's unsigned images booted, so this is expected to work.
If DSU refuses a partition, inspect `logcat -b all | grep -i gsid` before
changing anything.

---

## 5. What changes for the removed my_* partitions

- **Super metadata:** only 5 names; the 9 `my_*` entries disappear. Group size
  = sum of the 5 image sizes.
- **Configs:** `my_*_fs_config` / `my_*_file_contexts` remain in V2_FINAL as
  sources; their lines are folded into the merged system config (§4.3). Their
  image-root paths are unchanged, so no relabelling is needed.
- **Boot fstab:** no change. The v1 boot already has exactly the 5
  first-stage entries and no `my_*` entries (verified in the ramdisk). Do not
  use the v2 boot (`3f6eceb0…`, it has 9 `my_*` rows); the live v1 boot is the
  correct one for both the current OS and the DSU.
- **init/overlay glue:** runtime paths `/my_product`, `/my_stock`, … are
  unchanged (they were always root paths), so overlay lowerdirs such as
  `/my_region/overlay` and any init rc references keep working. A grep for
  `my_` in `fstab*`/`*.rc` in the packed trees should return no *mount*
  expectation (only path references), same as the live v1 vendor.
- **Space/partition geometry:** no my_* partitions means ~2.4 GB less
  reserved super space; system gets the merged 4.69 GB image.

---

## 6. Space budget (current free = 26.47 GiB / 28.42 GB)

| Item | Bytes |
|---|---|
| 5 images (est.) | 6,743,003,136 |
| DSU userdata (`--userdata-size 2147483648`) | 2,147,483,648 |
| DSU super reserve (full 9,126,805,504) | 9,126,805,504 |
| **DSU peak need** | **18,017,292,288 (16.78 GiB)** |
| Free after building images | 21,679,226,880 (20.19 GiB) |
| **Margin** | **3.41 GiB** |

The V3 tree is hardlinked (directory metadata only), so it does not consume
another 10 GB. If the tree were copied instead, DSU would not fit on `/data` —
hardlinks are mandatory, not cosmetic.

---

## 7. Risks / open checks

1. **gsid** — must be `a1dfbbd5…` in the packed system image. Stock in V2 is
   the #1 DSU boot killer. Fix in §4.2 and re-verify inside the packed image.
2. **Identity fingerprints** — TASK-008 issue 7 (`qti/qssi` vs
   `Redmi/sweetin/...Starlight-test`) is still open in the tree. Fix before the
   DSU boot test, or the "Internal problem" dialog returns.
3. **GPU panel reboot loop** — the fix (removed
   `my_product/etc/extension/sys_graphics_game_gpu_control_panel.json`) is in
   `V2_FINAL/my_product` dated 2026-11-03 10:23; confirm the merged copy picks
   it up (hardlink does).
4. **Contexts hygiene** — NUL bytes / escaped regex entries from donor configs
   can make mkfs.erofs 1.8.3 abort; sanitize and grep before packing.
5. **Hardlink discipline** — any build-time edit must replace the file, not
   write in place, to keep V2_FINAL byte-identical.
6. **Donor tree is corrupt** — only the `.img` files are authoritative; do not
   rebuild from `/data/DNA/DNA_DNA_PORT_ROM/*/`.
7. **No vendor.img in donors** — vendor source is V2_FINAL/vendor (EEA,
   v1-proven), fallback BASE_MIXM/vendor.img.
8. **f2fs userdata** — DSU userdata is a separate 2 GiB image; no change to
   `/data` or its f2fs options.

---

## 8. Cleanup done before this plan (2026-11-03)

- Deleted `/data/DNA/v2_work/pack/` (failed v2: super.img 3.1 GB, images 6.2 GB,
  measure 1.2 GB, logs). Scripts, DSU scripts, logs, SHA256SUMS and size list
  archived to host `/home/starlight/tmp/v2-failure-artifacts/v2-pack-small.tgz`.
- Deleted `/data/DNA/v2_work/live-backup-2026-11-03/` after a full host copy +
  sha256 verification (`super e5242700…`, `boot 6f8d04de…` at
  `/home/starlight/tmp/live-backup-2026-11-03/`).
- Deleted `/data/DNA/v2_work/apex_stale_2026-11-01/` (182 MB stale apex trees).
- Free space: 7.1 GiB → 26.47 GiB (`stat -f`: 6,939,021 × 4096 B).
- Kept: all donor images/trees, WORKING tree, V2_FINAL (+build dir), BASE_MIXM,
  STARLIGHT_V2, recent fix backups, bugdata-2026-11-03.

## 9. Next step (needs owner go)

Run §4.1–4.5 on device (no reboot/flash), verify images, then stop and report
free space + image hashes. DSU install (§4.6) only after explicit approval.
