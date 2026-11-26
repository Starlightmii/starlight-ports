# Dolby DMS HAL — init SELinux context fix (2026-11-04)

Status: **staged; live tree apply blocked.** Diagnosis was done on the live V4
DSU (device `dd89fda1`, `CP2A.260605.016 Starlight build`, permissive SELinux).
The tree is readable read-only, but three writable mounts of the main userdata
preceded `reboot,dynsystem`; apply from the main OS or a host extract.

## Symptom

```
init: Control message: Could not ctl.interface_start for
  'vendor.dolby.hardware.dms@2.0::IDms/default' ...: Could not get process context
hwservicemanager: Tried to start vendor.dolby.hardware.dms@2.0::IDms/default
  as a lazy service, but was unable to
```

`org.lunaris.dolby` crash-loops because the DAP effect never appears.

## Root cause (confirmed live)

`/vendor/bin/hw/vendor.dolby.hardware.dms@2.0-service` carries

```
u:object_r:hal_dms_default_exec:s0
```

That SELinux type **does not exist in the running policy**:

- no `dms`/`dolby` token in `vendor_sepolicy.cil`, `plat_sepolicy.cil`,
  `system_ext_sepolicy.cil`, or `precompiled_sepolicy` (only the unrelated
  `hal_aidl_dms*` attributes from ColorOS system_ext);
- no entry at all for the binary in any `*_file_contexts`;
- `strings /sys/fs/selinux/policy | grep -i dms` -> only `hal_aidl_dms_server`.

Because the derived context is invalid, `security_check_context()` returns
`EINVAL`; init reports "Could not get process context" and never reaches
fork/exec. This is **not** a missing `allow` rule — the system is globally
permissive, so AVC denials are logged but permitted. The context string itself
is unusable.

Live proof:

```
runcon u:r:hal_dms_default:s0 <hal>   -> Could not set context: Invalid argument
runcon u:r:hal_audio_default:s0 <hal> -> runs; lshal shows IDms/default
<hal> &  (as root)                    -> runs; lshal shows IDms/default
start dms-hal-2-0                     -> Unable to start service
```

`user media / group audio media` is **not** the problem: the failure happens
before fork/exec, and the binary registers IDms when run manually.
`/data/vendor/dolby` is `media:media 0770` and
`/vendor/etc/dolby/dax-default.xml` is `vendor_configs_file 0644`.

## Fix

Reuse the existing audio-HAL domain instead of adding a policy type (no
`secilc`/`checkpolicy` exists on host or device, and the donor tree is not
mounted).

| File | Edit |
|---|---|
| `vendor/etc/init/dms-hal-2-0.rc` | insert `    seclabel u:r:hal_audio_default:s0` after `group audio media` (line 12 -> new line 13) |
| `config/vendor_file_contexts` | replace `hal_dms_default_exec` with `hal_audio_default_exec` on the dms binary line (V2 tree: line 193; live image: no entry, append) |
| `vendor/etc/selinux/vendor_file_contexts` | append `/vendor/bin/hw/vendor.dolby.hardware.dms@2.0-service u:object_r:hal_audio_default_exec:s0` |
| `vendor/etc/selinux/vendor_hwservice_contexts` | append `vendor.dolby.hardware.dms@2.0::IDms u:object_r:hal_audio_hwservice:s0` |
| `config/vendor_fs_config` | ensure `vendor/etc/init/dms-hal-2-0.rc 0 0 0644` (already present from V4 fix #2) |

`files/dms-hal-2-0.rc` is a full replacement with extra comments (seclabel at
line 19); `apply.sh` edits the shipped 787 B rc in place (seclabel inserted after
line 12).

Why `hal_audio_default`: it is the only existing domain whose exec type matches
this audio HAL. Platform policy already contains

```
(allow init_30_0 hal_audio_default (process (transition)))
(allow hal_audio_default hal_audio_default_exec
       (file (read getattr map execute open entrypoint)))
(allow hal_audio_server hal_audio_hwservice (hwservice_manager (add find)))
```

and `hal_audio_default` is a member of `hal_audio_server`. No policy rebuild.

## Apply

```bash
apply.sh /data/DNA/DNA_V2_FINAL/vendor /data/DNA/DNA_V2_FINAL/config
# then repack vendor.img with config/vendor_fs_config + config/vendor_file_contexts
```

Idempotent; backups are `*.bak-2026-11-04`. `revert.sh` restores them.

## Enforcing caveat

The V4 DSU is permissive (`androidboot.selinux=permissive`). This fix makes the
service start and register now. For an **enforcing** build, `hal_audio_default`
still lacks read access to `/vendor/etc/dolby/dax-default.xml`
(`vendor_configs_file`) and `/data/vendor/dolby` (`vendor_data_file`). The clean
long-term fix is to carry the donor `hal_dms_default` domain + rules and compile
the policy with `secilc`; that was impossible in this session (tree not writable
from the DSU, donor not mounted, no policy compiler). Mapping `IDms` to
`hal_audio_hwservice` lets the audio HAL
server register; if the client under enforcing is `priv_app`, an additional
`(allow priv_app hal_audio_hwservice (hwservice_manager (find)))` is needed
(likely the client is `audioserver`, which is already in `hal_audio_client`).

## Tree availability

The tree `/data/DNA/DNA_V2_FINAL` is on the **main userdata**
(`/dev/block/sda34`), not on the DSU's private 2 GiB data image (`dm-5`,
`ro.gsid.image_running=1`). It is readable through a read-only dm-linear
mapping:

```bash
dmctl create starlight_main_ro -ro linear 0 224550872 /dev/block/sda34 0
mount -t f2fs -o ro,norecovery /dev/block/dm-11 /mnt/mainro
ls /mnt/mainro/DNA/DNA_V2_FINAL/vendor
```

Read-only access is stable. Three writable mapping/mount attempts on the live
DSU each preceded a spontaneous `reboot,dynsystem`; no writes were issued and
the tree md5s stayed original. Apply the patch after booting the main OS (or
from a host extract). All originals and patched files are in
`backup-2026-11-04/` so the patch can be re-applied without the live image.
