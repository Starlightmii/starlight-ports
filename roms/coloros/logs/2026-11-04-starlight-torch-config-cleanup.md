# 2026-11-04 — StarlightTorch config cleanup (stale fs_config / file_contexts)

## State
task: starlight-torch-config-cleanup
status: partial — 4 instructed files edited and verified; 4 OUT-OF-SCOPE torch
  lines remain in V2 vendor configs, so the "0 matches in ALL configs"
  acceptance criterion cannot be met without editing files the task did not list
last_verified: 2026-11-04 08:14 — diffs vs pre-edit backups show exactly 3 removed
  lines per edited file; 17 fix-artifact md5 before==after; only the 4 configs
  newer than 08:13 in both trees
next_step: orchestrator decision — strip the 4 torch lines from
  V2 config/vendor_fs_config (3619-3620) and config/vendor_file_contexts
  (3624-3625), or leave them.

## Edits (exact, 3 lines each; `grep -v -x -F -f` then `cat > target`)
V3 config/system_fs_config.merged          11711 -> 11708 lines (-3)
V3 config/system_file_contexts.merged      11716 -> 11713 lines (-3)
V2 config/system_fs_config                  4513 ->  4510 lines (-3)
V2 config/system_file_contexts              4519 ->  4516 lines (-3)
Mode/owner/label preserved (0666 root:root V3, 0644 root:root V2;
labels system_data_root_file / system_data_file).

md5 before -> after (before values == backup files):
V3 system_fs_config.merged  b4ec1d070d79d7271ed8c85f793d6dea -> 7f206742683c5cc0a0f7dfd3c9681216
V3 system_file_contexts.merged aac138de5fd678847b877f15529aea93 -> b4ca8f70a4316bc02dfd9cc30783957c
V2 system_fs_config        13dc70e216192b2294a1979e15ac48c3 -> 83418937c50ca8073360a8f1aab9367b
V2 system_file_contexts    3f607ce7859054ea86deff5438c4404e -> 036ceb4676bb3d52228e95be3310981c

Backup: /data/DNA/v2_work/starlight-torch-removed-v4-backup-2026-11-03/config-backs/
  V3_system_fs_config.merged, V3_system_file_contexts.merged,
  V2_system_fs_config, V2_system_file_contexts (cp -a, pre-edit)

## Verification
- `grep -n -i -E "StarlightTorch|starlight\.torch|starlight-torchd"` on the 4
  edited files -> rc=1 (0 matches).
- `grep -rn -i -E ...` across V3/config + V2/config -> 4 remaining matches,
  all in V2 vendor configs (not in the task's file list):
    vendor_fs_config:3619 vendor/bin/starlight-torchd.sh 0 0 0755
    vendor_fs_config:3620 vendor/etc/init/starlight-torchd.rc 0 0 0644
    vendor_file_contexts:3624 /vendor/bin/starlight-torchd.sh u:object_r:vendor_qti_init_shell_exec:s0
    vendor_file_contexts:3625 /vendor/etc/init/starlight-torchd.rc u:object_r:vendor_configs_file:s0
- diff -u backup vs edited -> only the 3 removed lines per file (no other delta).
- Other starlight config lines still present:
    V2 system_ext_fs_config:3999-4001 (Anim/About/Settings overlays)
    V2 system_ext_file_contexts:4000-4002 (same)
    V2 vendor_fs_config:3621-3622 perf, 3624-3625 cts, 3626-3627 about
    V2 vendor_file_contexts:3626-3627 perf, 3629-3630 cts, 3631-3632 about
  (the 4 edited system configs never had any other starlight entries)
- Fix hashes before==after (17 files): #1 build.prop ebd777d6; #2 dms 9684a491 /
  dolby c95b503e; #3 cts 30671382 / e3f09cfa; #4 oplus_forceota
  bae56e90; #7 cm.device 38b3923a (V3+V2) / vendor cm f18c0c85; A about
  76bead3b / 59c51a22; B about overlay 831cf7a7 / Settings.apk ae1083f9;
  C/D settings overlay b5c95b48; perf 4adabb5e / e7b0b10c; anim overlay 8dbe0b27.
  #6 torch hashes intentionally absent (files already removed in prior task).
- `find ... -newermt "2026-11-04 08:13:00" -type f` -> exactly the 4 edited
  configs (no other tree file touched).
- No image under V3_MERGED/images or V2_FINAL_build written; no flash/DSU/reboot.

## Log
- 08:13 pushed exact-line pattern files to /data/local/tmp (v3-fs/fc, v2-fs/fc)
- 08:13 grep -x -F -c -f -> 3 matches per file (patterns validated)
- 08:14 cp -a backups to config-backs/; md5 recorded
- 08:14 baseline md5 of 17 fix artifacts saved (/data/local/tmp/torchcfg-fixhashes.before)
- 08:14 grep -v -x -F -f | cat > target for the 4 files
- 08:14 diffs -> only 3 deletions per file; md5/size/line counts as above
- 08:14 post md5 of 17 fix artifacts -> identical (no other fix touched)
