# 2026-11-04 — V5 task 3: CTS role-grant fix applied to the vendor tree

## State
task: 2026-11-04-v5-task3-cts
status: done
device: dd89fda1 (sweetin), **main OS** (`/data` on `/dev/block/sda34` f2fs rw,
        uptime ~635 s at verification), adb root `uid=0(root)` `u:r:su:s0`
tree: `/data/DNA/DNA_V2_FINAL/vendor`
next_step: rebuild the vendor image from the tree; run the Updater/repack
           pipeline. No live `/vendor` write was made (live vendor is the
           stock ext4 dm-4 and does not carry this script).

## What was applied
`vendor/bin/starlight-cts.sh` (V4 flags-only script) replaced with the
role-grant version md5 `88efc25a21db5ede3a34e4f9f57d0687` (same bytes as
`roms/coloros/fixes/cts-role-fix/starlight-cts.sh`).

Key inserted logic — runs **before** the marker check:

```sh
ROLE=android.app.role.ASSISTANT
VELVET=com.google.android.googlequicksearchbox

grant_role() {
    holders=$(/system/bin/cmd role get-role-holders --user 0 "$ROLE" 2>/dev/null)
    case "$holders" in
        *"$VELVET"*) log "$ROLE already held by $VELVET"; return 0;;
    esac
    if /system/bin/cmd role add-role-holder --user 0 "$ROLE" "$VELVET"; then
        log "$ROLE granted to $VELVET (was: ${holders:-none})"
        sleep 2        # let VoiceInteractionService bind before flags
        return 0
    fi
    ...
}

grant_role
assistant=$(/system/bin/settings get secure assistant 2>/dev/null)
log "secure assistant=${assistant:-null}"
# then the existing marker-gated assist_screenshot_enabled /
# assist_structure_enabled writes
```

Line numbers in the tree copy: `add-role-holder` line 33, `grant_role` call
line 44, `sleep 2` line 37, marker check line 48, flag write line 60.
No `set-bypassing-role-qualification` is used (live V4 proved it unnecessary).

`vendor/etc/init/starlight-cts.rc` was replaced too, but the diff is
**comments only**; the service is unchanged:
`service starlight-cts /system/bin/sh /vendor/bin/starlight-cts.sh`,
`user root`, `group root system`, `seclabel u:r:init:s0`, `disabled`,
`oneshot`, started by `on property:sys.boot_completed=1`.

## Permissions / labels
```
-rwxr-xr-x 1 root root u:object_r:vendor_qti_init_shell_exec:s0  2595  starlight-cts.sh
-rw-r--r-- 1 root root u:object_r:vendor_configs_file:s0          769  starlight-cts.rc
```

## Backup (pre-fix originals)
`/data/DNA/v2_work/v5-fix-backups-2026-11-04/cts/`
```
starlight-cts.sh.orig      3067138276a96a2ea0e22b0b05bc666a  (1248 B, 0755)
starlight-cts.rc.orig      e3f09cfa9e8f86e314ca75938e877a30  ( 633 B, 0644)
bin_starlight-cts.sh       3067138276a96a2ea0e22b0b05bc666a  (apply.sh copy)
etc_init_starlight-cts.rc  e3f09cfa9e8f86e314ca75938e877a30  (apply.sh copy)
```
The two `.orig` files were copied with `cp -a` before apply; all four md5s
equal the pre-fix tree files recorded in `2026-11-04-cts-role-fix.md`.

## Verification (actual output)
- `grep -n add-role-holder …/bin/starlight-cts.sh` ->
  `33:    if /system/bin/cmd role add-role-holder --user 0 "$ROLE" "$VELVET"; then`
- order check: `grant_line=33 marker_line=48 flags_line=60` ->
  `ORDER OK: grant before flags`, `ORDER OK: grant before marker check`
- `sleep 2` at line 37 (between grant and flags), `grant_role` invoked at 44
- `sh -n …/bin/starlight-cts.sh` -> syntax OK (host apply.sh also exits 0)
- `md5sum` tree: script `88efc25a21db5ede3a34e4f9f57d0687`, rc `48762ff1051ab3fd36009b438c90b1e5`
- `cmp` tree files vs pushed repo copies -> identical
- `apply.sh` output: `OK /data/DNA/DNA_V2_FINAL/vendor/bin/starlight-cts.sh`,
  ls -lZ labels correct, `ADB_RC=0`
- diff old->new shows exactly the role-grant block plus header/comment edits
  and `log "already applied (...); nothing to do"` -> `...; assist flags skipped`
- live `/vendor` not touched: it is `/dev/block/dm-4` ext4 ro and does not
  contain `bin/starlight-cts.sh`; runtime role holder empty, flags 0/0,
  `/proc/uptime` 635 s — no live state changed by this task

## Not done (out of scope)
- no reboot, no flash, no `gsi_tool`, no image build, no `/data` wipe
- no live `/vendor` or runtime settings change
- no git commit; repo fix folder untouched (only the device-side copy of
  `apply.sh` had its `BACKUP=` path pointed at the v5 backup dir)
- the open GSA assist-flag reset observation from the V4 log remains open;
  if it recurs, the next step is a delayed re-assert (see V4 log "Flag reset")

## Log
- 16:33 read V4 log + fix folder; confirmed dd89fda1, main OS, tree pre-fix md5.
- 16:34 `cp -a` originals to `/data/DNA/v2_work/v5-fix-backups-2026-11-04/cts/`.
- 16:34 pushed fix dir to `/data/local/tmp/cts-role-fix`, repointed device copy
  BACKUP to the v5 dir, `sh -n apply.sh` OK.
- 16:35 `adb shell sh /data/local/tmp/cts-role-fix/apply.sh` -> rc=0, OK line,
  labels 0755/0644 + vendor_qti_init_shell_exec / vendor_configs_file.
- 16:35 verified grep order, syntax, md5, cmp, diff, backups.
