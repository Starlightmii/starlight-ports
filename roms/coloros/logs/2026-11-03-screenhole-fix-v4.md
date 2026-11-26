# V4 Fix #1 — status bar / screen-hole position (Issue 2)

## State
task: 2026-11-03-screenhole-fix-v4 (V4 batch, fix #1)
status: done — one line edited + verified; no rebuild, no repack, no flash, no reboot
device: dd89fda1 (sweetin), adb root (uid=0), no su; tree at /data/DNA/DNA_V3_MERGED
last_verified: `grep -n screenhole /data/DNA/DNA_V3_MERGED/system/my_product/build.prop`
  -> `83:ro.oplus.display.screenhole.positon=507,40:573,123`; 184 lines / 7644 bytes,
  md5 ebd777d60d4b73b8ea78799e7b12df3b, mode 644 root:root, 1 link,
  ctx u:object_r:system_file:s0; `diff -u` vs pre-edit backup = 1 hunk / 1 line;
  `diff -u` vs /data/DNA/DNA_V2_FINAL copy = same single line; V2_FINAL md5 still
  910d5ad1748e94956d872567eb673d73 (untouched).
next_step: V4 fix #2 (out of scope for this task); rollback copy lives at
  /data/local/tmp/build.prop.v4-screenhole-backup (md5 910d5ad1...).

## Change (V4 fix #1 of the batch)

- File: `/data/DNA/DNA_V3_MERGED/system/my_product/build.prop`
- Line: 83 (only line touched)
- Old value: `ro.oplus.display.screenhole.positon=679,40:762,123`
- New value: `ro.oplus.display.screenhole.positon=507,40:573,123`
- Why: the donor (OPPO/OnePlus X9U, 1440-space) declares a **right-side**
  punch-hole rect. sweetin's real hole is **centred**:
  `dumpsys display` cutout boundingRect = `Rect(507,0-573,93)`. SystemUI reads
  this (misspelled) `positon` key, computed `isHoleRight=true` and applied
  `(1080-679)+33 = 434 px` right padding, squeezing the right status-bar cluster
  to a 62 px content box (clipped battery pill). Pointing the key at the centred
  rect makes `isHoleCenter`/`isHoleLeft` resolve correctly and the right cluster
  lay out to the screen edge.
- Key spelling `positon` is intentional and must stay misspelled — SystemUI
  reads that exact string.
- Ships as `/my_product/build.prop` (system/my_product/build.prop in the tree).
- Nothing else edited: no rebuild, no repack, no flash, no reboot, base images
  untouched.

## Log
- 2026-11-03 17:51 verified line 83 old value on device; md5 910d5ad1...; backup
  pulled to host `/tmp/opencode/screenhole/build.prop.orig` and to
  `/data/local/tmp/build.prop.v4-screenhole-backup`.
- 2026-11-03 17:52 host edit: exactly one line differs (diff `83c83`), byte size
  unchanged (7644 -> 7644), new md5 ebd777d60d4b73b8ea78799e7b12df3b.
- 2026-11-03 17:52 hardlink check: inode 209824 is shared with
  `/data/DNA/DNA_V2_FINAL/my_product/build.prop`; edit must break the link so
  V2_FINAL stays byte-identical.
- 2026-11-03 17:53 applied: pushed edited copy to `build.prop.v4tmp`, set
  root:root 644 + `chcon u:object_r:system_file:s0` + `touch -r` (mtime kept),
  then `mv -f` over `build.prop` to break the inode shared with DNA_V2_FINAL.
  Result: new inode 246522, links=1, 7644 bytes, mtime 2026-11-01 18:57.
- 2026-11-03 17:54 verified on device: line 83 =
  `ro.oplus.display.screenhole.positon=507,40:573,123`; `diff -u` vs pre-edit
  backup = 1 hunk, exactly one removed + one added line, nothing else;
  `wc -l -c` = 184 / 7644 (unchanged); V2_FINAL copy untouched
  (md5 910d5ad1748e94956d872567eb673d73); no `.v4tmp` left behind.
- 2026-11-03 17:54 this is **V4 fix #1 of the batch**. Tree edit only — no image
  rebuild/repack, no flash, no DSU, no reboot, no base-image changes.
