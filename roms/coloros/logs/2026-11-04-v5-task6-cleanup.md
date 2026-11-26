# V5 task 6 — safe cleanup of port trees + repo (2026-11-04)

## State

```
task: v5-task6-cleanup
status: done
device: dd89fda1 (sweetin), MAIN OS (ro.gsid.image_running=0), adb root uid=0
        (u:r:su:s0), no reboot / no flash / no gsi_tool / no pack run
trees: /data/DNA/DNA_V3_MERGED, /data/DNA/DNA_V2_FINAL, /data/DNA/DNA_V4_MERGED
backups: /data/DNA/v2_work/v5-cleanup-backups-2026-11-04/ (3.4 MB)
free space after: 31 G avail on /data (72% used)
```

## 1. In-tree `*.bak-2026-11-04` files — REMOVED (6)

Confirmed each in-tree backup was byte-identical (md5) to a central copy under
`/data/DNA/v2_work/v5-fix-backups-2026-11-04/` **before** deleting:

| file | md5 | central copy |
|---|---|---|
| V3 `system/my_product/overlay/oplus_framework_res_overlay...apk.bak-2026-11-04` | b7f3821d… | camera/V3_MERGED__…apk |
| V2 `my_product/overlay/oplus_framework_res_overlay...apk.bak-2026-11-04` | b7f3821d… | camera/V2_FINAL__…apk |
| V2 `vendor/etc/init/dms-hal-2-0.rc.bak-2026-11-04` | 9684a491… | dms/vendor/etc/init/dms-hal-2-0.rc |
| V2 `vendor/etc/selinux/vendor_file_contexts.bak-2026-11-04` | 1ccf2784… | dms/vendor/etc/selinux/vendor_file_contexts |
| V2 `vendor/etc/selinux/vendor_hwservice_contexts.bak-2026-11-04` | 8bcdedb… | dms/vendor/etc/selinux/vendor_hwservice_contexts |
| V2 `config/vendor_file_contexts.bak-2026-11-04` | 3e78af5f… | dms/config/vendor_file_contexts |

Total 404,513 B (~395 KB). After `find … -delete`: `remaining: 0`; central
backups re-hashed and unchanged. These would otherwise have been packed into the
V5 images.

## 2. Stale config entries — REMOVED (86 lines in 10 files)

Backed up every edited file first (`cp -a`) to
`/data/DNA/v2_work/v5-cleanup-backups-2026-11-04/`. Filter used exact-line
`grep -v -x -F -f <patterns>` then `cat > target`, preserving inode, mode, owner
and SELinux label. Each diff was verified: only deletions, 0 additions.

Pack-relevant configs (used by `v4-pack.sh`):

| file | removed | tokens |
|---|---|---|
| `DNA_V3_MERGED/config/system_fs_config.merged` | 18 | OplusCamera 8, SogouInput 5, Cota 5 |
| `DNA_V3_MERGED/config/system_file_contexts.merged` | 18 | same |
| `DNA_V2_FINAL/config/system_ext_fs_config` | 10 | OTA 5, OplusGestureUI 5 |
| `DNA_V2_FINAL/config/system_ext_file_contexts` | 10 | same |
| `DNA_V2_FINAL/config/vendor_fs_config` | 2 | starlight-torchd.sh/.rc |
| `DNA_V2_FINAL/config/vendor_file_contexts` | 2 | same |

Reference configs (not used by v4-pack, cleaned so a future merge cannot
reintroduce the tokens):

| file | removed | tokens |
|---|---|---|
| `DNA_V2_FINAL/config/my_product_fs_config` | 8 | `my_product/app/OplusCamera*` |
| `DNA_V2_FINAL/config/my_product_file_contexts` | 8 | same |
| `DNA_V2_FINAL/config/my_stock_fs_config` | 5 | `my_stock/priv-app/Cota*` |
| `DNA_V2_FINAL/config/my_stock_file_contexts` | 5 | same |

`Cota` was treated as the OTA client named in the task. All 10 files keep their
original mode (644/666 root:root) and `u:object_r:system_data_root_file:s0`.

Preserved on purpose (still valid / not in scope):
- V2 `my_product` **SogouInput_U_Product still exists on disk** → its 5+5
  config lines are correct and were kept.
- 31 `media/theme/uxicons/.../com.oplus.camera` icon entries (files exist).
- V2 system_ext `OplusCommercialEngineerCamera`, `OplusCommercialEngineerMode`,
  `LogTrialCommercial` (12+12) — not in the named package list; left untouched.
- Dolby `hal_audio_default_exec` line, Starlight about/perf/cts lines — verified
  still present after edits.

## 3. `DNA_V4_MERGED/images` — already empty

`find … -mindepth 1 | wc -l` → 0. Directory and all 11 `logs/` files kept.

## 4. Repo temp/scratch — nothing removed

Scanned the whole repo (excluding `.git`) for `*.bak*`, `*.tmp`, `*~`,
`.DS_Store`, `*.orig`, `*.rej`. Only 4 hits, all intentional evidence from a
prior task: `agents/results/TASK-005/{before,after}/*.build.prop.bak`. Kept.
No stray `.bak` under `roms/coloros/fixes`. The 124 dirty git entries are prior
work, not this task, and were not touched.

## Verification

- `find DNA_V3_MERGED DNA_V2_FINAL -newermt "2026-11-04 16:50:00" -type f` →
  exactly the 10 edited config files (nothing else changed).
- Residual scan on all V2/V3 configs for
  `torch|sogou|oplusgestureui|opluscamera|priv-app/Cota|app/OTA` → only the
  valid Sogou lines in V2 `my_product` remain.
- No reboot, no flash, no `gsi_tool`, no repack/pack, no live-system edit.
- `/data`: 107 G total, 77 G used, **31 G available** (72%).

## Ready for V5 packing

Trees are clean: no in-tree `*.bak-2026-11-04`, no stale tokens for the removed
packages in any pack-relevant config, `DNA_V4_MERGED/images` empty, V2/V3 source
trees intact. Pack with `v4-pack.sh` (system ← V3, system_ext/product/vendor/odm
← V2); the `*.bak` exclusion is no longer needed because they are gone.
