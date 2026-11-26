# 2026-11-04 — Circle to Search: grant the ASSISTANT role (V4)

## State
task: 2026-11-04-cts-role-fix
status: partial — live grant + durable script fix verified; tree write BLOCKED
        because `/data/DNA/DNA_V2_FINAL` is not mounted in this DSU boot
device: dd89fda1 (sweetin), adb root uid=0 (u:r:su:s0), SELinux Permissive,
        build `CP2A.260605.016 Starlight build`, Android 17
last_verified (live, 2026-11-04 10:18–11:00):
  - `cmd role get-role-holders --user 0 android.app.role.ASSISTANT`
    -> `com.google.android.googlequicksearchbox` (runtime grant from this
    session; the role was still null when the task's symptom snapshot was taken.
    It survived an external reboot at ~10:51, proving RoleManager persistence)
  - `settings get secure assistant`
    -> `com.google.android.googlequicksearchbox/com.google.android.voiceinteraction.GsaVoiceInteractionService`
  - fixed script run end-to-end (grant + flags + marker) and re-run (idempotent)
  - `ContextualSearchServiceEntrypoint` -> GatewayActivity created/opened; no
    `com.coloros.assistantscreen ... not found` error
  - NEW (10:58): both assist flags had been reset to 0 during the 10:26–10:58
    gap (role stayed bound). Force-stopping GSA, setting both to 1, then
    launching GSA kept them 1 for >24 s; the exact reset writer was not
    reproduced, so this remains open (see "Flag reset" below).
  - final (11:00): both flags = 1, role = Velvet, assistant = GSA; `/vendor`
    still `erofs ro`, baked script md5 `30671382…` unchanged.
next_step: boot the base OS (shared userdata), then
  `adb push roms/coloros/fixes/cts-role-fix /data/local/tmp/cts-role-fix &&
   adb shell sh /data/local/tmp/cts-role-fix/apply.sh`
  and rebuild the vendor image from `/data/DNA/DNA_V2_FINAL/vendor`.

## Symptom
`dumpsys role` had no holder for `android.app.role.ASSISTANT` (role value
null), although `com.coloros.assistantscreen` was installed and both
`assist_screenshot_enabled` / `assist_structure_enabled` were 1. With no
ASSISTANT holder `Settings.Secure.assistant` stays null, so CTS has no target.
The V4 `starlight-cts.sh` only wrote the two secure flags — it never granted
the role.

## Live fix (manual, this boot)
```sh
cmd role set-bypassing-role-qualification true      # tried first; see below
cmd role add-role-holder --user 0 android.app.role.ASSISTANT com.google.android.googlequicksearchbox
cmd role get-role-holders --user 0 android.app.role.ASSISTANT
# -> com.google.android.googlequicksearchbox
settings get secure assistant
# -> com.google.android.googlequicksearchbox/com.google.android.voiceinteraction.GsaVoiceInteractionService
```

**Qualification bypass is not required.** Removed the holder, ran
`cmd role set-bypassing-role-qualification false`, then
`cmd role add-role-holder ...` again:
```
cmd role remove-role-holder --user 0 android.app.role.ASSISTANT com.google.android.googlequicksearchbox  -> rc=0
cmd role set-bypassing-role-qualification false                                                          -> rc=0
cmd role add-role-holder --user 0 android.app.role.ASSISTANT com.google.android.googlequicksearchbox      -> rc=0
cmd role get-role-holders --user 0 android.app.role.ASSISTANT -> com.google.android.googlequicksearchbox
```
So the durable script does **not** need to flip the global bypass flag.

## CTS launch check
- `cmd package resolve-activity -a android.app.contextualsearch.action.LAUNCH_CONTEXTUAL_SEARCH`
  -> `com.google.android.googlequicksearchbox/com.google.android.apps.search.omnient.host.contextualsearch.ContextualSearchServiceEntrypoint`
- `am start -n .../ContextualSearchServiceEntrypoint` -> the trampoline starts
  `.../omnient.host.contextualsearch.GatewayActivity`; WindowManager shows the
  OPEN transition with `realActivity=GatewayActivity` and `HAS_DRAWN`.
- The old blocker is gone: `logcat` has no
  `Unable to start service Intent { act=heytap.intent.action.assistantscreen.window.server ... } not found`.
  `com.coloros.assistantscreen` now exports both
  `heytap.intent.action.assistantscreen.window.server` and
  `coloros.intent.action.assistantscreen.window.server`
  (`dumpsys package com.coloros.assistantscreen`, before line 637).
- GatewayActivity **finishes itself immediately** when launched this way:
  `ActivityClient: activity finished by caller: ... GatewayActivity.finish`.
  That is expected for a synthetic launch: the entrypoint wants the real
  SystemUI contextual-search trigger (screenshot + source bounds), not a bare
  `am start`. It is not the assistant-screen failure from V3.
- `input keyevent 231` now opens GSA
  (`FragmentHostTransientActivity` / first-run permission prompt) — assistant
  binding works.
- The OPPO nav-handle long-press still does not invoke CTS
  (`input motionevent DOWN/UP` at 540,2360; top activity unchanged, no
  `CircleToSearch`/`GatewayActivity` log). That is a separate SystemUI gesture
  wiring question (the dex only references `circle_to_search_corner_assist_enable`
  resource names; no Settings key is written). **Not** caused by the missing
  role, and not changed here.

## Flag reset (open observation, not the role bug)
The task snapshot said both assist flags were 1 (confirmed at 10:07, and again
after the 10:15 rewrite up to 10:26). By 10:58 both read 0 again while the role
holder was still Velvet:

```
10:07  assist_screenshot_enabled=1  assist_structure_enabled=1  role=null
10:14  after role grant            -> both 0
10:15  rewrite                     -> both 1 (stable to 10:26)
10:58  read                        -> both 0, role still Velvet
```

Attempt to reproduce a GSA-driven reset:
```
am force-stop com.google.android.googlequicksearchbox
settings put secure assist_screenshot_enabled 1; settings put secure assist_structure_enabled 1
poll 15 s -> 1,1
input keyevent 231            # GSA starts / assistant path
poll 24 s -> 1,1
```
Not reproduced in that window. So the writer is still unidentified (GSA did zero
them once right after the 10:14 role/VoiceInteractionService change, and
something zeroed them again in the 10:26–10:58 gap, likely a GSA process
restart). Consequences for the fix:

- The boot script must grant the role **first**, wait for the
  VoiceInteractionService bind, and only then write the flags — otherwise the
  bind can immediately undo them. The fixed script does exactly that
  (`grant_role` -> `sleep 2` -> flags).
- If the reset recurs on the repack, the next step is a second, delayed
  re-assert (e.g. a second oneshot at `sys.boot_completed=1` + 60 s) or finding
  the GSA preference that owns the keys. This log does **not** claim the flag
  reset is solved.

## Durable fix (tree)
Extend `vendor/bin/starlight-cts.sh` (the existing `sys.boot_completed=1`
oneshot) to grant the role **before** the marker check, so:
- a fresh data image gets the role on first boot;
- an existing V4 data image whose `/data/system/starlight-cts.flags` marker is
  already present still gets the role repaired;
- the grant is idempotent (`get-role-holders` contains Velvet -> no-op).

Order is grant role -> `sleep 2` -> write flags. Reason: live testing showed
GSA can reset `assist_screenshot_enabled`/`assist_structure_enabled` back to 0
right after a role/VoiceInteractionService change; writing the flags after the
grant keeps them 1 (verified for >25 s after a grant). The rc is unchanged
except comments; the service already runs `user root`, `seclabel u:r:init:s0`.

Script (repo copy):
`roms/coloros/fixes/cts-role-fix/starlight-cts.sh` (md5 `88efc25a21db5ede3a34e4f9f57d0687`)
```sh
ROLE=android.app.role.ASSISTANT
VELVET=com.google.android.googlequicksearchbox
grant_role() {
    holders=$(/system/bin/cmd role get-role-holders --user 0 "$ROLE" 2>/dev/null)
    case "$holders" in *"$VELVET"*) log "$ROLE already held by $VELVET"; return 0;; esac
    if /system/bin/cmd role add-role-holder --user 0 "$ROLE" "$VELVET"; then
        log "$ROLE granted to $VELVET (was: ${holders:-none})"
        sleep 2
        return 0
    fi
    log "WARN failed to grant $ROLE to $VELVET"; return 1
}
grant_role
assistant=$(/system/bin/settings get secure assistant 2>/dev/null)
log "secure assistant=${assistant:-null}"
# ... existing marker-gated assist flags below ...
```

Live end-to-end test of that exact script (pushed to `/data/local/tmp`, role
removed, marker moved aside):
```
I starlight-cts: android.app.role.ASSISTANT granted to com.google.android.googlequicksearchbox (was: none)
I starlight-cts: secure assistant=com.google.android.googlequicksearchbox/com.google.android.voiceinteraction.GsaVoiceInteractionService
I starlight-cts: assist_screenshot_enabled set to 1 (was 0)
I starlight-cts: assist_structure_enabled set to 1 (was 0)
I starlight-cts: marker written /data/system/starlight-cts.flags
```
Re-run with the role held and the marker present:
```
I starlight-cts: android.app.role.ASSISTANT already held by com.google.android.googlequicksearchbox
I starlight-cts: secure assistant=.../GsaVoiceInteractionService
I starlight-cts: already applied (...); assist flags skipped
```
`sh -n` accepts the script on host and device. Flags stayed 1 after 25 s.

## Why the tree was not written here (blocker)
This V4 boot is a DSU with its **own userdata image**:

```
$ df -h /data
/dev/block/dm-5   1.9G 1.1G 865M 58% /data/user/0      # dm-5 name: userdata_gsi
$ dmctl table userdata_gsi | head
0-4096: linear, 259:18 4333568    # fragmented dm-linear over sda34 (host userdata)
$ ls -d /data/DNA/DNA_V2_FINAL
ls: /data/DNA/DNA_V2_FINAL: No such file or directory
$ mount -t f2fs -o ro /dev/block/sda34 /mnt/hostdata
mount: '/dev/block/sda34'->'/mnt/hostdata': Device or resource busy
```

The host filesystem that holds the V2/V3 trees is not mounted; `dm-5` holds
`sda34` and mounting the host userdata read-write underneath the live DSU image
would risk corrupting the running boot, so it was not attempted. `/data/DNA`
that exists now (10:18) is on the DSU userdata and was created by the parallel
DMS sepolicy task, not the host tree. The DMS task reached the same conclusion
("the donor tree is gone" in its README).

**Apply on the base OS (shared /data) — exact commands:**
```sh
adb push roms/coloros/fixes/cts-role-fix /data/local/tmp/cts-role-fix
adb shell sh /data/local/tmp/cts-role-fix/apply.sh
# prints: OK <tree>/vendor/bin/starlight-cts.sh + ls -lZ + md5sum
```
`apply.sh` refuses to run without `/data/DNA/DNA_V2_FINAL/vendor`, backs up the
two files to `/data/DNA/v2_work/cts-fix-v4-backup-2026-11-04/`, installs
`0755 root:root u:object_r:vendor_qti_init_shell_exec:s0` (script) and
`0644 root:root u:object_r:vendor_configs_file:s0` (rc), then runs `sh -n`.

Installer dry-run against a throwaway copy at `/data/local/tmp/fakevendor`
(TREE/BACKUP overridden; test tree removed afterwards) passed:
```
OK  /data/local/tmp/fakevendor/bin/starlight-cts.sh
-rwxr-xr-x 1 root root u:object_r:vendor_qti_init_shell_exec:s0  2595 ... starlight-cts.sh
-rw-r--r-- 1 root root u:object_r:vendor_configs_file:s0          769 ... starlight-cts.rc
88efc25a21db5ede3a34e4f9f57d0687  .../bin/starlight-cts.sh
backup: bin_starlight-cts.sh (1248 B), etc_init_starlight-cts.rc (633 B)
```

## Backups / staging (on device)
`/data/DNA/v2_work/cts-fix-v4-backup-2026-11-04/`
```
orig/starlight-cts.sh   3067138276a96a2ea0e22b0b05bc666a  (current V4 baked copy)
orig/starlight-cts.rc   e3f09cfa9e8f86e314ca75938e877a30
new/starlight-cts.sh    88efc25a21db5ede3a34e4f9f57d0687
new/starlight-cts.rc    4bc0a7ce64129dd0643503a08af2f978ea6bb2ba16c252e9f5e374d00feca73c
new/apply.sh
README.md, SHA256SUMS
```
The `orig/` copies were pulled from the live read-only `/vendor`, whose script
md5 matches the tree copy recorded in the V4 verification log, so they are the
true pre-fix originals.

## Why not a default-role overlay
A framework config (`config_defaultAssistant`) / static RRO that makes Velvet
the default assistant would also work, but it is a heavier change: the value
lives in the `android` framework package, so it needs a `system`-signed
overlay (or an edited framework-res) plus a matching entry in the overlay
config/AVB inputs. The existing `starlight-cts` vendor oneshot is already
shipped, already runs as root at `sys.boot_completed=1`, and the live test
proved `cmd role add-role-holder` succeeds without bypassing role
qualification. Minimal change wins: extend the script, leave the framework and
overlays alone.

## No live system files were modified
`/system`, `/system_ext`, `/product`, `/vendor`, `/odm` were only read. The
live-test changes were runtime state only:
- RoleManager holder + `Settings.Secure.assistant` (via `cmd role`),
- `assist_screenshot_enabled` / `assist_structure_enabled` (via `settings`),
- `/data/system/starlight-cts.flags` (the marker the boot script itself owns;
  it was moved aside for one test and rewritten by the fixed script).
No reboot by this agent, no flash, no `gsi_tool`, no image write, no edit under
`/vendor`. (The device was rebooted externally between the two sessions:
`/proc/uptime` was 603 s at 11:00, i.e. boot ~10:51. That reboot was not issued
here, and it usefully proved the role grant persists — see Log.)

## Caveats
- SELinux is **Permissive** (`androidboot.selinux=permissive`). The service runs
  in `u:r:init:s0` and calls `cmd role` / `settings` over binder. If enforcing
  is turned on, confirm `init` -> role service is allowed; if denied, add a
  targeted `allow` or move the grant to a small system-domain helper.
- The role holder is persisted by RoleManagerService, so the grant survives
  reboots once written; the script only needs to win the first boot (and to
  repair images that already have the flags marker but no holder).
- CTS overlay itself was not observed from a synthetic trigger; the verified
  part is role binding + secure assistant + GatewayActivity opening without the
  assistantscreen error. The nav-handle/gesture wiring remains a separate item.

## Files changed (repo, not committed)
- `roms/coloros/fixes/cts-role-fix/starlight-cts.sh` (new, fixed)
- `roms/coloros/fixes/cts-role-fix/starlight-cts.rc` (new, comment-only change)
- `roms/coloros/fixes/cts-role-fix/apply.sh` (new, device-side installer)
- `roms/coloros/fixes/cts-role-fix/manifest.yaml` (new)
- this log

## Log
- 10:09 confirmed dd89fda1, build CP2A.260605.016, role holder empty, secure
  assistant null, both flags 1, AssistantScreen + Velvet installed.
- 10:10 `cmd role add-role-holder` (with bypass on) -> rc=0; holders list
  Velvet; secure assistant populated.
- 10:11 proved bypass unnecessary: bypass off + remove + add -> rc=0.
- 10:12 `ContextualSearchServiceEntrypoint` -> GatewayActivity opens; no
  `assistantscreen ... not found` in logcat.
- 10:13 keyevent 231 -> GSA assistant opens (binding works).
- 10:15 rewrote flags after GSA had zeroed them; stayed 1.
- 10:17 fixed script pushed and run end-to-end; grant+flags+marker OK; re-run
  idempotent.
- 10:18 nav-handle long-press still does not trigger CTS (separate wiring).
- 10:26 staged orig/new + README + SHA256SUMS under `/data/DNA/v2_work/`.
- 10:27 apply.sh dry-run on a throwaway vendor tree: backup, 0755/0644,
  SELinux contexts and md5 all correct (test tree removed).
- ~10:51 device rebooted externally (uptime 603 s at 11:00). After the reboot:
  `cmd role get-role-holders` still -> Velvet, `settings get secure assistant`
  still -> GsaVoiceInteractionService. **The role grant persists across boot**
  (RoleManager state), so the script only has to win the first boot/repair a
  fresh image. Both assist flags read 0 again at 10:58 (see "Flag reset").
- 10:58–11:00 set both flags back to 1; force-stop + relaunch of GSA did not
  zero them again. Final live state: role=Velvet, assistant=GSA, both flags=1.
- 11:00 re-checked `/vendor/bin/starlight-cts.sh` md5 `30671382…` and
  `/vendor` still mounted `erofs ro` — no live system file was modified.
- Tree write deferred: `/data/DNA/DNA_V2_FINAL` does not exist in this boot
  (separate-userdata DSU); `sda34` mount is EBUSY under `dm-5`. Staged fix +
  backups are at `/data/DNA/v2_work/cts-fix-v4-backup-2026-11-04/`.
