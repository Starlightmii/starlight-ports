# 2026-11-04 — Dolby DMS HAL SELinux start failure (live V4 DSU)

## State
task: 2026-11-04-dolby-dms-selinux
status: blocked — diagnosis definitive + exact patch staged; tree verified
  unmodified; every writable mount of the main userdata triggered a DSU
  `reboot,dynsystem` (3 attempts), so the live apply was stopped
device: dd89fda1, live V4 DSU, `CP2A.260605.016 Starlight build`,
  adb root uid=0 (u:r:su:s0), SELinux Permissive (androidboot.selinux=permissive)
last_verified: 2026-11-04 10:48
  - fresh boot dmesg: `SELinux: Context u:object_r:hal_dms_default_exec:s0 is
    not valid (left unmapped).`
  - `start dms-hal-2-0` -> `Unable to start service`; hwservicemanager:
    `Could not get process context` for `IDms/default`
  - `runcon u:r:hal_dms_default:s0 <hal>` -> `Invalid argument`
  - `runcon u:r:hal_audio_default:s0 <hal>` -> runs; `lshal` shows
    `vendor.dolby.hardware.dms@2.0::IDms/default`
  - tree md5s unchanged: rc `9684a49198813c03cb1eb15d52118702`; config fc
    `3e78af5fabce00ecba863e170f391d91`; vendor fc
    `1ccf278492e4b9cf3e23aae368a15f23`; hwservice
    `8bcdedba59cd2b286d57636f1ea69641`; binary
    `62da43518f71433c052fd6d1f0108128`
  - no `seclabel` in rc; config fc still `hal_dms_default_exec`; no hwservice
    mapping -> tree unmodified
  - host check 2026-11-04: apply.sh on a fresh `tree-orig` copy reproduces
    `tree-patched` md5s exactly (rc `ec0e4eab…`, config fc `e86e1c8a…`, vendor
    fc `31702ba9…`, hwservice `810481ba…`); second run identical; revert.sh
    restores the original md5s
next_step: on the **main OS** (or a host extract) only:
  `roms/coloros/fixes/lunarisdolby-v2/dms-selinux-fix/apply.sh
   /data/DNA/DNA_V2_FINAL/vendor /data/DNA/DNA_V2_FINAL/config`,
  repack vendor.img, boot, verify `getprop init.svc.dms-hal-2-0` = running.
  Do **not** retry a writable mount of the main userdata from this DSU.

## Key finding
Binary xattr = `u:object_r:hal_dms_default_exec:s0`; that type does not exist in
any loaded policy (vendor/plat/system_ext/precompiled). init's
`security_check_context()` fails -> "Could not get process context", before
fork/exec. Not an allow-rule issue (permissive). Reuse `hal_audio_default` +
relabel to `hal_audio_default_exec`; no policy recompile.

## Exact tree edits
1. `vendor/etc/init/dms-hal-2-0.rc` — insert
   `    seclabel u:r:hal_audio_default:s0` after `group audio media` (line 12 ->
   new line 13).
2. `config/vendor_file_contexts` line 193 — replace
   `hal_dms_default_exec` with `hal_audio_default_exec` (apply.sh drops the old
   line and appends at EOF; one entry remains).
3. `vendor/etc/selinux/vendor_file_contexts` — append
   `/vendor/bin/hw/vendor.dolby.hardware.dms@2.0-service u:object_r:hal_audio_default_exec:s0`.
4. `vendor/etc/selinux/vendor_hwservice_contexts` — append
   `vendor.dolby.hardware.dms@2.0::IDms u:object_r:hal_audio_hwservice:s0`.
5. `config/vendor_fs_config` — no change; rc entry already present (line 3623).

## Tree access
The tree is on the main userdata `/dev/block/sda34`, not the DSU's private
2 GiB `dm-5`. Read-only dm-linear mapping works:
`dmctl create starlight_main_ro -ro linear 0 224550872 /dev/block/sda34 0` +
`mount -t f2fs -o ro,norecovery /dev/block/dm-11 /mnt/mainro`.
Writable mapping/mount attempts (3) preceded `reboot,dynsystem`; no writes were
issued; tree verified unchanged. Apply on the main OS / host extract only.

## Deliverables
- log: `roms/coloros/logs/2026-11-04-dolby-dms-selinux-fix.md`
- fix: `roms/coloros/fixes/lunarisdolby-v2/dms-selinux-fix/`
  (`apply.sh`, `revert.sh`, `files/`, `manifest.yaml`, `README.md`,
   `backup-2026-11-04/{orig,staged,tree-orig,tree-patched}/`)
- DSU copy (ephemeral): `/data/DNA/v2_work/dms-sepolicy-fix-backup-2026-11-04/`
  (`tree-orig/` md5-verified)

## Log
- 10:0x located live rc/binary; DSU `/data` is dm-5 2 GiB; main tree not mounted
- 10:1x proved undefined type; `runcon hal_audio_default` registers IDms;
  fresh boot confirms `Could not get process context`
- 10:18 staged edits, backups, idempotency + revert tests; no image changed
- 10:31 / ~10:38 / ~10:44 writable-mount attempts -> `reboot,dynsystem` each
  time; tree re-read at 10:48, all md5s original -> apply blocked, not retried
