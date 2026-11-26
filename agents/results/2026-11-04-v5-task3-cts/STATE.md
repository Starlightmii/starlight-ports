# V5 task 3 — apply CTS role-grant fix to the vendor tree

## State
task: 2026-11-04-v5-task3-cts
status: done
last_verified: tree script md5 88efc25a21db5ede3a34e4f9f57d0687,
  `add-role-holder` line 33 < `grant_role` call 44 < marker check 48 <
  flag write 60; `sh -n` OK; rc comment-only diff; adb apply rc=0;
  live `/vendor` (dm-4 ext4 ro) untouched, uptime 635 s (no reboot).
next_step: rebuild vendor image from `/data/DNA/DNA_V2_FINAL/vendor`.

## Log
- 16:33 read log 2026-11-04-cts-role-fix.md + fix folder (apply.sh, script, rc).
- 16:33 adb devices -> dd89fda1 device; `adb shell id` -> uid=0(root) u:r:su:s0
- 16:34 tree pre-fix md5 confirmed (30671382…, e3f09cfa…)
- 16:34 backup written to /data/DNA/v2_work/v5-fix-backups-2026-11-04/cts/
  (2 `cp -a` .orig + 2 apply.sh copies, all md5 = pre-fix)
- 16:34 pushed fix dir to /data/local/tmp/cts-role-fix; device copy BACKUP
  repointed to v5 dir; `sh -n apply.sh` OK; md5s match repo
- 16:35 ran apply.sh -> rc=0, OK line, 0755/0644 +
  vendor_qti_init_shell_exec:s0 / vendor_configs_file:s0
- 16:35 verified grep order, `sh -n` tree script, md5, cmp vs repo, diff,
  rc service block unchanged; live /vendor untouched
- 16:35 wrote roms/coloros/logs/2026-11-04-v5-task3-cts-applied.md
