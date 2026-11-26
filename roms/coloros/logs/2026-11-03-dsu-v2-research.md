# 2026-11-03 — DSU feasibility for the v2 ColorOS 17 port (13 partitions)

## State
task: DSU-v2 research/prepare (no task id supplied)
status: done (research + kit prepared; nothing installed, nothing flashed, no reboot)
last_verified: 2026-11-03 — `install-dsu-13.sh check` rc=1 with exactly three blockers (boot not
  v2; system.img gsid stock; free space short ~5.08 GB); `gsi_tool status` = normal;
  `/data/gsi/dsu` empty; uptime 197,188 s (no reboot).
next_step: owner decision — (a) recovery flash `flash-v2-recovery.sh` (ready, no extra space), or
  (b) DSU: bake patched gsid into system.img + free ~5.1 GB (remove `pack/super.img` after host
  backup) + flash v2 boot, then `install-dsu-13.sh run` + `gsi_tool enable -s`.

## Log
- 2026-11-03 read goal.md, TASK-007/REPORT.md, focus-c REPORT.md, v1 DSU boot + v1 port analysis.
- 2026-11-03 live super `lpdump` → 5 partitions (odm/product/system/system_ext/vendor) = v1 layout.
- 2026-11-03 v2 super `lpdump` → 13 partitions (adds my_product,my_stock,my_region,my_manifest,
  my_engineering,my_carrier,my_bigball,my_heytap), metadata 1276 B.
- 2026-11-03 live boot first 25,202,688 B sha `4b1783…` ≠ v2 boot file sha `3f6eceb0…` → v1 ramdisk live.
- 2026-11-03 `gsi_tool`/`gsid` strings + AOSP android14 sources: no partition-name whitelist;
  blacklist only in the zip installers. TASK-007's "6 images only" claim is wrong.
- 2026-11-03 device `gsid` strings contain "post-installation free space" + "ro.virtual_ab.enabled"
  + "would be below the minimum threshold of" → VAB reserve check is present in the shipped binary.
- 2026-11-03 pushed 6-file kit to `/data/DNA/v2_work/pack/dsu/` (scripts 755, README).
- 2026-11-03 preflight run (read-only) → 3 FAILs: boot not v2, system.img gsid is stock, space short.
- 2026-11-03 `sha256sum` of the v2 system tree/image gsid = `9d6983…` (stock); live (module-patched)
  `/system/bin/gsid` = `a1dfbbd5…`. v1 DSU needed the patched gsid *inside* system_gsi to boot.

## 1. Does DSU accept the 13 partitions? (yes — the limit was wrong)
- `GsiService::createPartition` / `PartitionInstaller` have **no name whitelist**; backing file is
  `name + "_gsi"`, default slot `dsu` from `Basename("/data/gsi/dsu/")`.
- The only filter is in the zip/stream installers: `{vbmeta, boot, userdata, dtbo, super_empty,
  system_other, scratch}` are rejected, everything else (`*.img` at zip root) is accepted.
- So 13 images are accepted, but mapping them needs matching fstab rows (next section).

## 2. Why the v2 boot must be flashed first
- First-stage init: `UseDsuIfPresent()` → `IImageManager::Open("dsu/"+slot)->MapAllImages()` →
  writes `/metadata/gsi/dsu/lp_names` → `TransformFstabForDsu` is **generic**: for every
  `<name>_gsi` it needs a `/<name>` entry in the **ramdisk** fstab with `first_stage_mount` and
  ext4/erofs. The v1 ramdisk fstab has no `my_*` rows; the v2 ramdisk has 16
  (`my_product,my_stock,my_region,my_manifest,my_engineering,my_carrier,my_bigball,my_heytap`,
  ext4+erofs each). `androidboot.fstab_suffix=default` → `fstab.default` is the one read.
- Therefore a 13-partition DSU on the current (v1) boot would map the images but mount only
  system/system_ext/product/vendor/odm; `/my_*` would stay the empty dirs on system.
- v1 "worked" only because v1 **merged** my_* into system: live mounts are dm-0..4 (5 partitions),
  and `/my_*` are overlay dirs on the system mount. No my_* partition has ever been DSU-mapped.

## 3. Blockers for the 13-partition DSU

### 3a. Virtual A/B free-space reserve
- `ro.virtual_ab.enabled=true` on this device. `PartitionInstaller::GetMinimumFreeSpaceThreshold`
  then reserves **one full super partition** (9,126,805,504 B) on `/data` for every install.
- Required free = images 6,669,549,568 + userdata 2,147,483,648 + super 9,126,805,504
  = **17,943,838,720 B**.
- Current free = 12,860,313,600 B (`stat -f /data`; `df` reports 12,995,031,040 B) → short
  **5,083,525,120 B (~4.73 GiB)**. The check runs before the first partition too, so even a
  partial set fails once images exceed the remaining reserve.
- The preflight reproduces it: `free=12859990016 need=17943838720 (short by 5083848704)`.
- Freeing `pack/super.img` frees **6,676,389,888 B** allocated (apparent 9,126,805,504; host copy
  sha `78f28bf9…` verified) → free ≈ 19,536,703,488 B, headroom ≈ 1,592,864,768 B. Rebuild the
  super later with `mksuper.sh` or restore the host copy.

### 3b. The DSU system image must contain the loop-fallback `gsid`
- Stock `gsid` cannot map DSU images when `/data` is an unencrypted F2FS partition not on
  device-mapper (`libfiemap` dropped the loop fallback). v1 already hit this: the installed
  system_gsi was swapped for a system image containing the patched `gsid`
  (`a1dfbbd5…`) and only then booted (2026-10-29/30 logs).
- The live host system is patched (`/system/bin/gsid` = `a1dfbbd5…`, GSIDFix module active), so
  **installing** a DSU works. But the DSU boots the `gsid` **inside** `system.img`:
  `/data/DNA/DNA_V2_FINAL/system/system/bin/gsid` and the mounted `pack/images/system.img`
  both hash `9d698316…` (stock) -> a v2 DSU boot would fail like v1 did.
- Fixing it means baking the patched gsid into `system.img` (rebuild EROFS, or build an ext4
  system like v1) before install; the GSIDFix KernelSU module only patches the host at runtime.

## 4. Zip vs gsi_tool
- Zip is prepared on host only (`/home/starlight/tmp/dsu_v2/coloros17-starlight-v2-13part-dsu.zip`,
  6,669,551,364 B, sha256 `a9751086…`, 13 root-level **stored** entries, `testzip` OK).
- Installing the zip from `/data` needs zip 6.21 GiB + backing 8.21 GiB + reserve 8.5 GiB
  ≈ 22.9 GiB → impossible now. `gsi_tool` (no zip, pipe each image) is strictly better.
- URL/stream mode avoids the zip copy but still needs the same 16.7 GiB free; not worth it.

## 5. Recommendation
1. **Recovery super flash** (`flash-v2-recovery.sh`): dd `boot.img` + `super.img` from `/data`,
   no extra space, tests the real 13-partition layout and the v2 fstab/AVB/EROFS path. Rollback is
   `rollback-v1-recovery.sh` (v1 boot + v1 super, shas verified).
2. **DSU 13-partition** only after (a) flashing v2 boot, (b) freeing ~5.1 GB, **and** (c) baking
   the patched gsid into `system.img`. Fully reversible and keeps `/data`, but the extra image
   rebuild makes it a separate build task; it cannot validate the flashed super/AVB path.
3. Do **not** rely on the zip path on this `/data`.

## 6. Prepared artifacts
On device (`/data/DNA/v2_work/pack/dsu/`, 6 files, scripts 755):
`install-dsu-13.sh` (default `check`, `run` to install, auto-`gsi_tool disable` on exit),
`verify-dsu.sh`, `wipe-dsu.sh`, `flash-v2-recovery.sh`, `rollback-v1-recovery.sh`, `README.md`.
Preflight output today (rc=1, read-only):
```
FAIL: live boot is not v2 (got 4b178327…232d30, want 3f6eceb0…911c4b)
images: 6669549568 bytes, 13/13 present and 512-aligned
FAIL gsid: system.img is stock 9d6983… (needs a1dfbbd5…)
free=12859990016 need=17943838720 (short by 5083848704)
gsi_tool status: normal
```

## 7. Exact commands (owner approval; nothing here has been run)
```sh
# DSU path (after v2 boot is flashed, space is freed, and gsid is baked into system.img)
sh /data/DNA/v2_work/pack/dsu/install-dsu-13.sh check
sh /data/DNA/v2_work/pack/dsu/install-dsu-13.sh run
sh /data/DNA/v2_work/pack/dsu/verify-dsu.sh          # lp_names must list dsu + 13 names
gsi_tool enable -s                                   # arms one-shot; boot = DSU
# back to normal
gsi_tool disable && gsi_tool wipe

# Recovery path (TWRP): unmounts logical parts, verifies shas, dd boot+super, disarms DSU
sh /data/DNA/v2_work/pack/dsu/flash-v2-recovery.sh
# rollback
sh /data/DNA/v2_work/pack/dsu/rollback-v1-recovery.sh
```

## 8. Hashes / paths
- v2 boot: `/data/DNA/DNA_V2_FINAL_build/boot.img`, 25,202,688 B, sha `3f6eceb02e49fd7eedd99d2a748df029cb24920dffcc0d94264fe6949b911c4b`.
- v1 boot backup: same dir, 134,217,728 B (full partition), sha `6f8d04deea1f496d03a026096e0c13ad5f2633484f8ca29cd4ed0b78e8c961d4`.
- v2 super: `/data/DNA/v2_work/pack/super.img`, sha `78f28bf9…ebb`; v2 images `pack/images/` (13 + SHA256SUMS).
- v1 super: `/data/media/0/DNA/DNA_DNA_WORKING_COS_17_SEP/super.img`, 9,126,805,504 B, sha `29f7bbb76052a400d8c3ffe10e4135252a223f5a3353b68ac3d72667f94d45fd` (verified 2026-10-29; live super lpdump still 5 partitions today).
- DSU clean: `gsi_tool status` normal, `/data/gsi/dsu` empty, `/metadata/gsi/dsu` empty,
  `ro.gsid.image_running=0`, `gsid.image_installed=0`; `ro.crypto.state=unsupported`.
- AVB: vbmeta flags 0x2 (verification off), `ro.boot.verifiedbootstate=orange`; no AVB change needed.

## 9. Risks / open items
- Super flash replaces only the 13 logical partitions; userdata is outside super and `/data` is
  unencrypted (`ro.crypto.state=unsupported`), so it should survive — but do not add
  `--wipe`/format steps and keep a `/data` backup before the first flash.
- EROFS-in-DSU is untested (v1 DSU used ext4); kernel EROFS is enabled (`focus-c`). Loop-mounting
  `system.img` from the live system works (used by the preflight).
- `gsi_tool install` arms the DSU on every call; the kit disarms at exit, but an interrupted run
  leaves it armed — verify with `gsi_tool status` before rebooting.
- Recovery must mount `/data` (and `/metadata` for the disarm step); block paths assumed
  `/dev/block/by-name/{boot,super}`.
