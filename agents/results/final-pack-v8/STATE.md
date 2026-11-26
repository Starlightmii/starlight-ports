# Final packaging + backup — ColorOS 17 Starlight V8 (sweetin)

## State
task: final-pack-v8
status: partial — ZIP done + verified; backup complete for source trees, 3 trees retained on device (no PC space)
last_verified: 2026-11-05 18:47 — ZIP sha e7529ced… on device and PC; unzip -t OK; decompress OK; 5 backup archives verified
next_step: needs user approval to delete SEP.tar / forbidden SEP tree (9G each) before backing up V3/V7 images; otherwise none

## Final deliverables
Release ZIP on device: /sdcard/ColorOS-17-Starlight-V8.zip
  5,746,312,130 B  sha256 e7529ced36b59bea25ef0ba80a295d5c4c9c20a328ce8e4a44358b1e0b67392a
  contents: update-binary (no-wipe), busybox, zstd, super.img.zst, cust.img.zst,
  boot.img, dtbo.img, vbmeta.img, vbmeta_system.img, SHA256SUMS
Device kept: DNA_V8_MERGED (raws + super.img 79775c42 + super.img.zst 3fffad3d),
  DNA_V7_MERGED (cust.img 13f9484f + cust.img.zst 521afa30), v2_work/pack/dsu-v8,
  donor EROFS on /data/media untouched. Device free 4.3G.
PC backups (StarlightPorts-backup/ports/):
  DNA_V2_FINAL.tar.zst 5,278,812,125  64da1810…
  DNA_CUST_BUILD.tar.zst 1,027,646,661  76a129b5…
  DNA_V3_MERGED-system.tar.zst 3,716,472,290  e713d016…
  v2_work-nopack.tar.zst 343,377,522  91a142e4…
  configs-logs-small.tar.zst 53,482,547  1a728796…
  SHA256SUMS.backup
PC freed: deleted 11,034,843,864 B of redundant staging (per-part zst, verify super dup, cust_decomp).

## Retained on device because not backed up (no PC space)
DNA_V3_MERGED/images 6.2G (tree/config/logs backuped), DNA_V7_MERGED 7.2G (cust backed up),
DNA_DNA_PORT_ROM 11G (corrupt extracted donor; authoritative EROFS images on media).
NOT deleted: personal folders, SEP.tar, DNA_DNA_WORKING_COS_17_SEP, donor trees, ZIPs.

## Log
- 17:30 device dd89fda1 online root; deep scan device + PC
- 17:35 all release image hashes verified (dev + PC); decompress hashes verified
- 17:38 freed 10.28G on PC (redundant .zst only; raw images retained)
- 17:44-18:16 backed up DNA_V2_FINAL (5.28G zst)
- 18:20 built ZIP 5,746,312,130 B; unzip -t + hashes OK
- 18:21 pushed ZIP to /sdcard; device sha + unzip -t OK
- 18:28-18:40 backed up CUST_BUILD, V3 system tree, v2_work (no pack), configs/logs
- 18:31 deleted backed-up device trees; freed to 12.86G
- 18:44 pushed raw super.img to device; sha 79775c42 verified
- 18:47 wrote roms/coloros/logs/2026-11-05-final-release-backup-pack.md
- no reboot / no flash / no gsi_tool / no data wipe; personal folders untouched
