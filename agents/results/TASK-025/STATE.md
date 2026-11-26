# TASK-025 — Permissions, owner/group, labels (config_sync)

## State
task: TASK-025
status: done
last_verified: 2026-11-01 22:56 — `config_sync.py --prune` on the deployed
`/data/DNA/DNA_V2_FINAL/config/*` (pulled back) reports 0 missing / 0 stale for
11 of 13 partitions, 1 missing + 7 stale (system) and 1/1,2/2,5/5,1/1 for the
other four — all documented regex-form exceptions below.
next_step: none for TASK-025. If `my_partition_merge` (goal Phase D step 15) runs
later (`mv my_* system/`), RE-RUN this sync — system's `system/my_*` entries were
pruned because the tree does not have them yet.

## Tool CLI / behaviour (sweet-rom-porting/scripts/config_sync.py)
- `--tree <dir> --part <name> --fs-config <file> --contexts <file>
  [--fs-prefix] [--ctx-prefix] [--default-ctx] [--apply] [--prune]`
- fs_config line: `<prefix>/<rel> uid gid 0mode`; contexts: `/<prefix>/<rel> label`.
- `--apply` appends only MISSING entries and first writes `<cfg>.bak`.
- `--prune` only REPORTS stale keys (never deletes) — deletion was done by the
  driver below; `(`/`?` regex lines are excluded from its stale list.
- Matching is literal (exact key), label inheritance = closest labelled parent.

## Layout / mapping used
`system/` = system.img root (system-as-root, contains `system/`), so
`--tree .../system --part system`. Every other partition = top-level dir with its
own config pair. No python3 on the phone → tool ran on the host over a faithful
metadata mirror (`find -exec stat -c '%F|%a|%n'` → empty files/dirs/symlinks with
the real modes) built from the device tree.

## Conflict found (prompt vs disk)
The prompt says `config/my_*_{fs_config,file_contexts}` exist. They did NOT.
Created all 8 my_* pairs from the donor config dir
`/data/DNA/DNA_DNA_PORT_ROM/config/my_*_*` (per-partition prefix, same files the
tree was extracted from), then synced.

## Work done
1. Contexts files were **NUL-terminated and regex-escaped** (`\.`, `\+`), i.e.
   not plain path maps → 3.8k false "missing". Stripped NULs, unescaped `\.`,
   and kept regex escaping ONLY where it is required for matching (metachar
   paths). Verified with mkfs.erofs that plain `libc++.so` → `unlabeled` while
   `libc\+\+\.so` → correct label.
2. Cleaned the tree BEFORE syncing (so junk never gets entries): 12 `.bak`
   files archived to `/data/DNA/v2_work/task025-removed/backups.tar` and
   deleted; 0 `_debloated/`, 0 swap files.
3. Ran `--apply --prune` per partition, then deleted stale keys (driver kept
   regex-form keys whose unescaped path exists).
4. Backed up the old config dir to
   `/data/DNA/v2_work/task025-config-backup/config-before-task025.tar`,
   pushed the 13 new pairs, chown 0:0 / chmod 0644.

## Results (lines, before → after)
| part | fs_config | contexts |
|---|---|---|
| system | 11191 → 4506 (+2 libs, −6687 merged `system/my_*` keys, −1 .bak) | 11193 → 4512 |
| system_ext | 4001 → 4003 (+20) | 4002 → 4004 |
| product | 310 → 309 | 311 → 311 |
| vendor | 3632 → 3618 | 3633 → 3623 |
| odm | 425 → 127 | 426 → 128 |
| my_product | (new) 4337 (+Via.apk, +overlay apk) | (new) 4338 |
| my_stock | (new) 972 (+12) | (new) 973 |
| my_region | (new) 1815 | (new) 1816 |
| my_manifest/engineering | (new) 22 each | (new) 23 each |
| my_carrier | (new) 17 | (new) 18 |
| my_bigball/heytap | (new) 7 each | (new) 8 each |

Final tool report (deployed files): 0 missing fs_config everywhere; contexts
0 missing except `/system/system/bin/[`; stale fs_config 0 everywhere;
stale contexts 16 = intentional regex forms (7/1/2/5/1).

## Verified acceptance items (mode owner group, and label via real mkfs.erofs packs)
- `my_product/overlay/android_framework_res_overlay.display.product.25022.apk`
  644 0 0 → packed label `u:object_r:vendor_overlay_file:s0` ✔
- `my_product/app/Via/Via.apk` 644 0 0 → `u:object_r:system_file:s0` ✔
- `system_ext/apex/com.android.vndk.v30.apex` 644 0 0 → `system_file` ✔
- all 39 `*.apex` in the tree: 644 0 0 (0 bad) ✔
- `*/etc/selinux/mapping/30.0.cil` (+compat) 644 0 0 → `system_file` ✔
- odm full pack: 0 unlabeled, modes match config ✔

## Known caveats (read before packing)
1. **erofs-utils 1.8.3 rejects non-ASCII file_contexts** — `my_product` contexts
   carry 3 Chinese filenames (`media/theme/uxicons/hdpi/com.tencent.mm/微信扫一扫.png`,
   `我的二维码.png`, `收付款.png`), inherited from the donor config. They are kept
   (needed by a UTF-8-aware packer, and they are the only entries for those
   files); `mkfs.erofs` fails with "Non-ASCII characters found" until they are
   filtered. A filtered copy packs cleanly (proved).
2. 16 paths need POSIX-ERE escaping (`libc++*.so`, `lost+found`, `bin/[`,
   `MI+LanTing*.ttf`, `...fhd+_*.xml`). They are stored escaped (regex form) plus
   a literal alias line, so both regex and literal packers resolve them. The one
   exception is `/system/system/bin/[`: a literal `[` line is an invalid regex and
   makes mkfs.erofs abort the whole build (proved), so only `\[` is stored —
   config_sync therefore reports that single path as missing.
3. `system_fs_config` no longer carries the merged `system/my_*` keys; re-run
   `config_sync.py --part system` after `my_partition_merge`.
4. `cust_*` configs exist with no `cust/` dir in this tree — untouched (out of
   scope), flag for TASK-030/pack.
