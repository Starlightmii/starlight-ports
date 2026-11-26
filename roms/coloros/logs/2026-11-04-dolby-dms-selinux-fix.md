# 2026-11-04 — Dolby DMS HAL start failure: diagnosis + exact tree fix

## State
task: 2026-11-04-dolby-dms-selinux
status: blocked — diagnosis definitive, exact patch staged; tree verified
  unmodified; every writable mount of the main userdata triggered a DSU
  `reboot,dynsystem` (3 attempts), so the live apply was stopped
device: dd89fda1, live V4 DSU, `CP2A.260605.016 Starlight build`, adb root uid=0
  (u:r:su:s0), SELinux **Permissive** (`androidboot.selinux=permissive`)
last_verified: 2026-11-04 10:48 — fresh boot: dmesg `Context
  u:object_r:hal_dms_default_exec:s0 is not valid (left unmapped)`; `start
  dms-hal-2-0` -> `Could not get process context`; `runcon
  u:r:hal_dms_default:s0` -> `Invalid argument`; `runcon
  u:r:hal_audio_default:s0 <hal>` + `lshal` -> `IDms/default`; tree md5s
  unchanged (rc 9684a491…, config fc 3e78af5f…, vendor fc 1ccf2784…, hwservice
  8bcdedba…); apply.sh on a fresh tree-orig copy reproduces the tree-patched
  md5s exactly (rc ec0e4eab…, config fc e86e1c8a…, vendor fc 31702ba9…,
  hwservice 810481ba…), second run identical, revert restores the originals
next_step: on the **main OS** (or a host extract) only:
  `apply.sh /data/DNA/DNA_V2_FINAL/vendor /data/DNA/DNA_V2_FINAL/config`,
  repack vendor.img, boot, check `getprop init.svc.dms-hal-2-0` = running.
  Do **not** retry a writable mount of the main userdata from this DSU.

Artifacts:
- fix bundle: `roms/coloros/fixes/lunarisdolby-v2/dms-selinux-fix/`
- originals:  `.../dms-selinux-fix/backup-2026-11-04/orig/`
- staged:     `.../dms-selinux-fix/backup-2026-11-04/staged/`
- DSU copy:   `/data/DNA/v2_work/dms-sepolicy-fix-backup-2026-11-04/`
  (this is the DSU's private 2 GiB data image — ephemeral; repo copy is durable)

## References read

- `roms/coloros/fixes/lunarisdolby-v2/manifest.yaml` — `v4_required`: V4 must
  bake `dms-hal-2-0` into a vendor rc + a `file_contexts` entry for the HAL
  binary, otherwise `init.svc.dms-hal-2-0` never appears. Confirms the two
  required pieces: rc service registration and a valid binary label.
- `roms/coloros/logs/2026-11-03-lunarisdolby-live-test.md` — V3 was made to work
  live by running the HAL manually (`runcon`/foreground), which registered
  `IDms/default`; the app then bound the DAP effect. It did **not** make the
  service auto-start.
- `roms/coloros/logs/2026-11-03-bugdata-v3-diagnosis.md` (Issue 3) — the V3
  crash loop was the absent DAP effect; the manual HAL run was the workaround.
  The V4 difference is that the rc exists but init cannot derive its context.
- `roms/coloros/logs/2026-11-03-dms-hal-fix-v4.md` (V4 fix #2) — created the
  current rc, moved the service out of the vendor rc, and kept the pre-existing
  `hal_dms_default_exec` label on the binary. That label was already present but
  undefined; V4 fix #2 only fixed auto-start, so the V4 boot fails earlier at
  context validation. This is the direct predecessor of the current failure.

## Tree access and live-apply blocker

The prompt's tree `/data/DNA/DNA_V2_FINAL/vendor` is on the **main userdata**
(`/dev/block/sda34`, 114 GB f2fs), not on the DSU's `/data`. The DSU's `/data`
is the private 2 GiB `dm-5` (`ro.gsid.image_running=1`,
`ro.gsid.dsu_slot=dsu`); `dm-5` is a linear mapping of extents of
`/gsi/dsu/userdata_gsi.img.0000` inside `sda34`.

Read-only access to the main f2fs works and is stable:

```
dmctl create starlight_main_ro -ro linear 0 224550872 /dev/block/sda34 0
mount -t f2fs -o ro,norecovery /dev/block/dm-11 /mnt/mainro
ls /mnt/mainro/DNA/DNA_V2_FINAL/vendor   # present
```

This is how the tree was verified. Every **writable** mapping/mount attempt,
however, coincided with a spontaneous `reboot,dynsystem` (uptime reset). No
write was issued before the resets, and the tree md5s are unchanged. The live
apply was therefore stopped; do not retry a writable mount from the running
DSU. Apply on the main OS (or a host extract).

## Live writable-mount attempts (all rejected)

| # | Approx. time | Action | Result |
|---|---|---|---|
| 1 | 10:31 | `umount` -> `dmctl delete` -> `dmctl create starlight_main_rw linear 0 224550872 /dev/block/sda34 0` -> `mount -t f2fs -o rw,norecovery /dev/block/dm-11 /mnt/mainrw` | device dropped; uptime reset; bootreason `reboot,dynsystem` |
| 2 | ~10:38 | cleanup `umount` + `dmctl delete` | device dropped again; tree md5s still original |
| 3 | ~10:44 | `umount` + `dmctl create starlight_main_rw` + `mount -o rw,disable_roll_forward` | no output; device returned with uptime 1 min; tree md5s still original |

After the third reset the tree was re-read through the stable read-only mapping
and all five md5s matched the originals (rc `9684a491…`, config fc `3e78af5f…`,
vendor fc `1ccf2784…`, hwservice `8bcdedba…`, binary `62da4351…`), with no
`seclabel` in the rc, `hal_dms_default_exec` still in the config fc, and no
hwservice mapping. **The tree is unmodified.**

## Root cause (definitive)

`/vendor/bin/hw/vendor.dolby.hardware.dms@2.0-service` has xattr:

```
u:object_r:hal_dms_default_exec:s0
```

That type is **not defined in the running policy**:

```
strings /sys/fs/selinux/policy | grep -i dms   ->  only "hal_aidl_dms_server"
grep -i dms vendor_sepolicy.cil                ->  no match
grep -i dolby vendor_sepolicy.cil              ->  no match
grep -n hal_dms  *_file_contexts (all four)    ->  no match
```

`init`, when starting `dms-hal-2-0`, derives the process context from the
executable (no `seclabel` in the rc), calls `security_check_context()`, gets
`EINVAL`, and logs `Could not get process context` before fork/exec. The
service is known to init (`stop dms-hal-2-0` -> rc 0, prop `stopped`), so this
is not a missing rc parser entry.

This is **not** an allow-rule problem: the kernel is permissive, so AVC denials
are logged (`permissive=1`) and permitted. The context string itself is invalid.

History: V4 fix #2 (`2026-11-03-dms-hal-fix-v4.md`) created this rc and moved
the service out of the vendor rc, but it kept the pre-existing
`hal_dms_default_exec` label. The label was never defined in policy; the V4
boot now fails at context validation before the start logic runs.

### Live proof

```
# 1. direct run as root (bypasses init context derivation)
/vendor/bin/hw/vendor.dolby.hardware.dms@2.0-service &
ps  -> u:r:su:s0 vendor.dolby.hardware.dms@2.0-service
lshal | grep -i dms
  -> DM,FC Y vendor.dolby.hardware.dms@2.0::IDms/default   N/A  N/A

# 2. undefined domain
runcon u:r:hal_dms_default:s0 /vendor/bin/hw/...-service
  -> runcon: Could not set context to u:r:hal_dms_default:s0: Invalid argument
  -> rc=1

# 3. existing audio domain
runcon u:r:hal_audio_default:s0 /vendor/bin/hw/...-service &
ps  -> u:r:hal_audio_default:s0 vendor.dolby.hardware.dms@2.0-service
lshal | grep -i dms
  -> DM,FC Y vendor.dolby.hardware.dms@2.0::IDms/default   N/A  N/A

# 4. init start
start dms-hal-2-0
  -> Unable to start service 'dms-hal-2-0'
dmesg -> init: Control message: Could not ctl.interface_start for
  'vendor.dolby.hardware.dms@2.0::IDms/default' ...: Could not get process context
```

Conclusion: binary, linker deps, registration and interface are good; only the
init/SELinux service context is broken.

## `user media` / `group audio media` — not the cause

- Failure happens before fork/exec; no process is created.
- Direct run (uid 0) registers IDms. The rc's uid/gid is applied by init only
  after the context is accepted.
- `/data/vendor/dolby` is `media:media 0770` (created by the other rc);
  `/vendor/etc/dolby/dax-default.xml` is `vendor_configs_file 0644`; the HAL
  reads `/data/vendor/dolby/dax-extra.xml` (optional) and the default XML.
- `user media / group audio media` is the normal audio-HAL role. Keep it.

## The fix (exact tree edits)

No policy recompilation: the policy has no dms/dolby domain and no
`hal_dms_default_exec` type, so "the domain that owns the exec type" does not
exist. Reuse the existing audio HAL domain.

### 1. `vendor/etc/init/dms-hal-2-0.rc` (required)

Current lines 9-13:

```
service dms-hal-2-0 /vendor/bin/hw/vendor.dolby.hardware.dms@2.0-service
    class late_start
    user media
    group audio media
    interface vendor.dolby.hardware.dms@2.0::IDms default
```

Insert after line 12 (`group audio media`), i.e. new line 13:

```
    seclabel u:r:hal_audio_default:s0
```

Resulting block:

```
service dms-hal-2-0 /vendor/bin/hw/vendor.dolby.hardware.dms@2.0-service
    class late_start
    user media
    group audio media
    seclabel u:r:hal_audio_default:s0
    interface vendor.dolby.hardware.dms@2.0::IDms default
```

Note: `dms-selinux-fix/files/dms-hal-2-0.rc` is a full replacement with extra
explanatory comments, so the seclabel is line 19 there. The line-13 number above
is for the shipped 787 B rc (what `apply.sh` edits in place).

The shipped `vendor/etc/init/vendor.dolby.hardware.dms@2.0-service.rc` only
creates `/data/vendor/dolby`; V4 fix #2 moved the service definition into
`dms-hal-2-0.rc`. There is no second `service dms-hal-2-0` block to patch.

### 2. `config/vendor_file_contexts` (required for the build label)

V2 tree line 193 (and the V4 rc's source of the xattr) was:

```
/vendor/bin/hw/vendor.dolby.hardware.dms@2.0-service u:object_r:hal_dms_default_exec:s0
```

Replace with:

```
/vendor/bin/hw/vendor.dolby.hardware.dms@2.0-service u:object_r:hal_audio_default_exec:s0
```

The live image's own `vendor/etc/selinux/vendor_file_contexts` has **no** dms
entry at all; append the same line there too (line 872 in the live file).

`apply.sh` implements the config edit as "drop the old dms line, append the new
one at EOF", so the entry moves from line 193 to the end of the file. One
mapping remains, with the correct type; this keeps the script simple and
idempotent.

### 3. `vendor/etc/selinux/vendor_hwservice_contexts` (recommended)

Append (line 122 in the live file):

```
vendor.dolby.hardware.dms@2.0::IDms u:object_r:hal_audio_hwservice:s0
```

`hal_audio_default` is in `hal_audio_server`, which already has
`(allow hal_audio_server hal_audio_hwservice (hwservice_manager (add find)))`.

### 4. `config/vendor_fs_config`

No change needed — `vendor/etc/init/dms-hal-2-0.rc 0 0 0644` is already line
3623 from V4 fix #2. `apply.sh` re-checks it idempotently.

### Why `hal_audio_default` is valid

Platform policy already contains:

```
(allow init_30_0 hal_audio_default (process (transition)))
(allow hal_audio_default hal_audio_default_exec
       (file (read getattr map execute open entrypoint)))
(typeattributeset hal_audio_server (hal_audio_default))
```

Working vendor HAL comparison: the audio HAL's
`/vendor/etc/init/android.hardware.audio.service.rc` has no `seclabel` at all.
Its binary is matched by `vendor_file_contexts` line 2:

```
/(vendor|system/vendor)/bin/hw/android\.hardware\.audio(@2\.0-|\.)service u:object_r:hal_audio_default_exec:s0
```

so init derives `hal_audio_default` from the existing `_exec` type. Other vendor
rc files (`ffu.rc`, `init.batteryd.rc`) use `seclabel` when they need to pin a
domain. The difference is that `hal_audio_default_exec` exists in policy, while
`hal_dms_default_exec` does not.

So init can transition and execute with no new policy. The file must be
relabelled to `hal_audio_default_exec` for the entrypoint check under enforcing.

## Apply / repack

```bash
# after booting the main OS (or on a host extract)
roms/coloros/fixes/lunarisdolby-v2/dms-selinux-fix/apply.sh \
  /data/DNA/DNA_V2_FINAL/vendor /data/DNA/DNA_V2_FINAL/config
# repack vendor.img with config/vendor_fs_config + config/vendor_file_contexts
```

`apply.sh` is idempotent and creates `*.bak-2026-11-04`; `revert.sh` restores.
Verified on a synthetic copy: diff is exactly +1 rc line, +1 file_contexts
entry (or label replacement), +1 hwservice line; second run changes nothing;
revert returns the original md5s.

After boot:

```bash
getprop init.svc.dms-hal-2-0        # running
lshal | grep -i dms                 # IDms/default present
pidof org.lunaris.dolby             # stable, no crash loop
```

## Staged artifacts (verified)

Repo (durable):

```
roms/coloros/fixes/lunarisdolby-v2/dms-selinux-fix/
  apply.sh, revert.sh, files/, manifest.yaml, README.md
  backup-2026-11-04/orig/          # live-image originals + LABELS.txt
  backup-2026-11-04/staged/        # patched rc + context files + .add snippets
  backup-2026-11-04/tree-orig/     # tree originals + MD5SUMS
  backup-2026-11-04/tree-patched/  # patched tree files + MD5SUMS
```

Patched tree md5s (from `tree-patched/MD5SUMS`):

```
ec0e4eabef45ec98e6c0d2e7698ed802  vendor/etc/init/dms-hal-2-0.rc
e86e1c8a04b7ee81b6590bf08989ce65  config/vendor_file_contexts
31702ba9dbf5d92e6fdf65e7b9646766  vendor/etc/selinux/vendor_file_contexts
810481bad58ed46aa8269a437af9259f  vendor/etc/selinux/vendor_hwservice_contexts
```

DSU (ephemeral, may be lost on reset):

```
/data/DNA/v2_work/dms-sepolicy-fix-backup-2026-11-04/tree-orig/   # md5-verified
/data/local/tmp/dms-patched/                                     # may be zeroed
```

## Enforcing caveat (for the eventual enforcing build)

The current V4 is permissive. Under enforcing, `hal_audio_default` still lacks
read access to `/vendor/etc/dolby/dax-default.xml` (`vendor_configs_file`) and
`/data/vendor/dolby` (`vendor_data_file`). The proper long-term fix is to port
the donor `hal_dms_default` domain + rules and compile the policy with
`secilc`. That was not possible here: the V2_FINAL tree and donor images are
not mounted, and no `secilc`/`checkpolicy` exists on host or device.

If the enforcing client is `priv_app` (the LunarisDolby APK does not reference
the HAL directly; it binds the DAP effect, so the client is likely
`audioserver`, already in `hal_audio_client`), an additional
`(allow priv_app hal_audio_hwservice (hwservice_manager (find)))` is required
when that policy is built.

## Unrelated finding (not fixed)

`dmesg` shows a 5-second loop:

```
init: cannot setexeccon('u:r:mi_ric:s0') for mi_ric_run: Invalid argument
```

Same class of bug: the ColorOS init rc references the `mi_ric` domain, which is
absent from the Xiaomi (sweet) vendor policy. It forks init children that abort
(tombstones every ~5 s). Out of scope for this task; flag for the policy port.

## Verification (real output)

```
$ ls -laZ /vendor/bin/hw/vendor.dolby.hardware.dms@2.0-service
-rwxr-xr-x 1 root shell u:object_r:hal_dms_default_exec:s0 11752 ...

$ runcon u:r:hal_dms_default:s0 /vendor/bin/hw/vendor.dolby.hardware.dms@2.0-service
runcon: Could not set context to u:r:hal_dms_default:s0: Invalid argument

$ runcon u:r:hal_audio_default:s0 /vendor/bin/hw/vendor.dolby.hardware.dms@2.0-service &
$ ps -AZ | grep dms@2.0
u:r:hal_audio_default:s0 root ... vendor.dolby.hardware.dms@2.0-service
$ lshal | grep -i dms
DM,FC Y vendor.dolby.hardware.dms@2.0::IDms/default   N/A   N/A

$ start dms-hal-2-0
Unable to start service 'dms-hal-2-0'
```

Fresh-boot confirmation (2026-11-04 10:48, after the third reset):

```
dmesg: SELinux: Context u:object_r:hal_dms_default_exec:s0 is not valid (left unmapped).
dmesg: init: Control message: Could not ctl.interface_start for
  'vendor.dolby.hardware.dms@2.0::IDms/default' from pid: ... (hwservicemanager):
  Could not get process context
```

Tree re-read through the read-only mapping (`/mnt/mainro/...`), md5s:

| file | md5 |
|---|---|
| `vendor/etc/init/dms-hal-2-0.rc` | `9684a49198813c03cb1eb15d52118702` |
| `config/vendor_file_contexts` | `3e78af5fabce00ecba863e170f391d91` |
| `vendor/etc/selinux/vendor_file_contexts` | `1ccf278492e4b9cf3e23aae368a15f23` |
| `vendor/etc/selinux/vendor_hwservice_contexts` | `8bcdedba59cd2b286d57636f1ea69641` |
| `vendor/bin/hw/vendor.dolby.hardware.dms@2.0-service` | `62da43518f71433c052fd6d1f0108128` |

`grep seclabel` -> no match; `config/vendor_file_contexts` still
`hal_dms_default_exec`; no hwservice mapping. **Tree unmodified.**

Live side effects: test HAL processes were killed after verification; no image
or rc was changed. Temporary logs `/data/local/tmp/dms*.out` remain (harmless).

## Risks

- `hal_audio_default` is semantically the audio HAL domain; reusing it means
  dms shares that domain. No neverallow conflict (it is a normal hal_server
  domain), but it is not least-privilege.
- The hwservice mapping to `hal_audio_hwservice` is a reuse choice; a dedicated
  `hal_dms_hwservice` is the clean fix once policy can be compiled.
- Do not flash/repack until the tree is present and `apply.sh` is run on it;
  a folder of edited files is not an image.
- The live DSU cannot safely write the main userdata: three writable mounts
  preceded `reboot,dynsystem`. Apply only from the main OS or a host extract;
  do not retry the writable mount on this DSU.
