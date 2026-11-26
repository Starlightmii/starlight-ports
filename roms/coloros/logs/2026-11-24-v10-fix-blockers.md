# V10 fix-all-blockers — state

task: v10-fix-all-blockers
status: done (all assigned host-side blockers closed)
last_verified: 2026-11-24 final consolidation; `bash tools/verify-v10.sh` -> PASS=86 FAIL=0 SKIP=4 (SKIPs are pack-time image checks only)
next_step: owner GO=1, then pack-time G3/G4 and hash fill (out of scope for this task)

## Log

- 2026-11-24 F1 done: Option A delivery (super.img.zst in ZIP). logs/fixes/F1-option-a-delivery.md.
- 2026-11-24 F2 done: pack-tool manifest validity (8 entries, ZIP64). logs/fixes/F2-pack-tool-manifest.md.
- 2026-11-24 F3 done: staging tree + donor overlay + QS baked + inventory. logs/fixes/F3-staging-tree-overlay.md.
- 2026-11-24 F4 DONE: mkfs.erofs 1.8.3 flags PASS; 152 missing fs_config rows added (142 dirs + 10 files); dual path convention normalized in PACK_PLAN; 0 missing staged paths across system/system_ext/product/vendor/odm; tiny-image uid/gid/mode/xattr + fsck PASS. logs/fixes/F4-mkfs-metadata.md.
- 2026-11-24 F5 DONE: G14 applied to staged fstab.default + fstab.emmc (system/system_ext/product/odm erofs ro; vendor ext4); grep proof + durable verify gate. logs/fixes/F5-fstab.md.
- 2026-11-24 F6 DONE: SHA256SUMS.planned Option A 8-entry structure; config hashes refreshed; template updated; verify-v10.sh 0 FAIL. logs/fixes/F6-manifest.md.
- 2026-11-24 F8 DONE: QS RRO 1637c9b7... confirmed baked in base + stage with file_contexts/fs_config rows. logs/fixes/F8-quickshare-baked.md.
- 2026-11-24 F9 DONE: all 8 audit-§3 stale reports banner-marked; PACK_PLAN §0 refreshed; final report logs/v10-fix-all-blockers-final.md with FINAL VERDICT SETTLED (host-side).

## Blockers / notes

- Remaining gates (not host-side defects): owner GO=1; pack-time G3 fsck.erofs + G4 lpdump geometry; no images/super/zst built; manifest placeholders for unbuilt images.
- cust staged tree (73 paths) intentionally has no merged fs_config rows: cust.img is the preserved V8 ext4 image, not rebuilt.
- V8 ships EROFS images with ext4 fstab tokens and boots; vendor retains its V8 ext4 token per G14.
- No pack/image build for delivery/flash/reboot/device command/subagent used.
