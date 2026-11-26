# V2-05 — Build trimmed trees + merge my_*

## State
task: V2-05 (ds-flash)
status: done
tree: /data/DNA/DNA_V2_MERGED
report: roms/coloros/logs/2026-11-19-v2-tree-build.md
last_verified: `du -sb` source == copy on all 8 trees (16,961,005,560 B); 5,890 merged
  `my_*` files each have an fs_config + file_contexts entry; config_sync.py on a shadow
  tree reports MISSING fs_config 0 for system/system_ext/product/odm; glue sha256 ==
  V2-04 SHA256SUMS; `getenforce` = Enforcing; no mounts left under mnt_v2_04; no *.img in
  the tree.
next_step: V2-06 (telephony bake) — do not pack images/super (V2-09). V2-09 must also apply
  `/data/DNA/DNA_V2_MERGED/_glue_vendor/` onto the new vendor tree (DCM + mi_ric.rc +
  init.qcom.rc).

## Result summary
- copy: 16,961,005,560 B, byte-identical `du -sb`, xattrs preserved (`--preserve=motcxa`)
- removed: 56 rows / 8,002,410,724 B moved to `_removed/` (+ MANIFEST.tsv); ODM wholesale
  SKIP trimmed to 6.2 MB / 49 files, all services `disabled`
- merge: `my_product|my_stock|my_region|my_manifest` moved under `system/`; 4 build.prop
  imports appended once
- configs: `config/{system,system_ext,product,odm}_{fs_config,file_contexts}` regenerated
  and pushed; removed paths pruned; glue entries added
- glue: 3 × 30.0 mapping sets (no product compat), v30 APEX (114,761,728 B), fixed system
  VINTF device matrix; vendor DCM + 2 rc files staged in `_glue_vendor/`
- first_api_level: removed from my_manifest/build.prop (only text definition); vendor 30 wins
- no image/super packed, no flash, no wipe, no reboot, donor untouched

## Log
- 2026-11-20 09:25 adb root, device dd89fda1 (sweetin)
- 2026-11-20 09:30 donor `du -sb` recorded
- 2026-11-20 09:33 copy batch 1 (system/system_ext/product/my_manifest/my_region) OK
- 2026-11-20 09:34 copy batch 2 (my_product/my_stock) OK
- 2026-11-20 09:34 copy batch 3 (odm) OK; all 8 `du -sb` match
- 2026-11-20 09:40 moved 55 app paths to `_removed/`, MANIFEST.tsv written
- 2026-11-20 09:41 moved odm → `_removed/odm_full`, rebuilt 49-file ODM (6.2 M)
- 2026-11-20 09:52 merged `my_*` into `system/`, appended 4 imports
- 2026-11-20 09:53 removed first_api_level from my_manifest/build.prop
- 2026-11-20 09:54 pushed merged configs (8 files) to `config/`
- 2026-11-20 09:54 staged mapping ×5, v30 APEX, fixed system VINTF; hashes OK
- 2026-11-20 09:55 disabled 6 ODM services (+3 helpers) in rc files
- 2026-11-20 09:55 staged vendor DCM + mi_ric.rc + init.qcom.rc under `_glue_vendor/`
- 2026-11-20 09:56 verification batch: all checks green; mounts unmounted; Enforcing

## Open deviations
1. vendor edits staged (`_glue_vendor/`), not in a vendor tree (donor tree has none)
2. `powermonitor`/`esepowermanager` missing from this donor; ODM uses powermodel/secure_element
3. `Messages` REPLACE deferred to V2-06 (fallback KEEP)
4. ODM identity (`CPH2745`, `SM8850`) left for V2-07 identity pass
5. `_removed/` 7.4 GiB retained on /data (reversible; ask before deleting)
6. product `30.0.compat.cil` intentionally absent (no source)
