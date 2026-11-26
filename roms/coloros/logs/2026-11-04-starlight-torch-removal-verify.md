# 2026-11-04 — StarlightTorch removal verification (read-only)

## State
task: starlight-torch-removal-verify
status: done
last_verified: 2026-11-04 — adb dd89fda1 uid=0; all 6 target paths GONE; config leftovers
  found in 4 files (V3: 2, V2: 4); no torch refs in build.prop or text fixtures;
  other starlight-* fixes present in V2 tree.
next_step: orchestrator decision on stale fs_config/file_contexts entries (not edited).

## Log
- adb devices -> dd89fda1 device; shell id -> uid=0(root) context=u:r:su:s0
- [ -e ] loop over 6 paths -> all GONE (V3 system apk+perm, V2 system apk+perm,
  V2 vendor/bin/starlight-torchd.sh, V2 vendor/etc/init/starlight-torchd.rc)
- find V3+V2 -iname "*starlight*torch*" -> no matches (no stray files)
- grep -n -iE "starlight.?torch" V3/config/* ->
    system_file_contexts.merged:4515-4517, system_fs_config.merged:4510-4512
- grep -n -iE "starlight.?torch" V2/config/* ->
    system_file_contexts:4517-4519, system_fs_config:4511-4513,
    vendor_file_contexts:3624-3625, vendor_fs_config:3619-3620
- build.prop scan (all build.prop in both trees, -i starlight) -> only "Starlight build"
  branding / Starlight-test fingerprints; no com.starlight.torch
- text scan (xml/prop/rc/sh/json/conf/cfg/txt, <2MB) both trees for
  starlight.torch|starlight-torchd|StarlightTorch -> no matches
- vendor/etc/init/dms-hal-2-0.rc:7 -> comment-only mention of starlight-torchd.rc
- flashlight: no standalone APK; SystemUI present at V2 system_ext/priv-app/SystemUI;
  stock `flashlight` tile is internal to SystemUI, no file references com.starlight.torch
- other fixes: V2 vendor/bin+etc/init starlight-{perf,cts,about}.{sh,rc} OK (6 files);
  V2 system_ext/overlay Starlight{Anim,About,Settings}Overlay.apk OK (3 files)
- note: V3_MERGED tree holds system partition only; vendor/system_ext/product/odm
  are empty mountpoint dirs (symlinks system/system/vendor -> /vendor), so vendor
  starlight fixes are verifiable only in DNA_V2_FINAL (and V3 images/vendor.img)
- backup dir verified: 6 files (2 APKs, 2 privapp xmls, .sh, .rc)

## Config leftovers (precise)
V3 /data/DNA/DNA_V3_MERGED/config/system_file_contexts.merged
  4515 /system/priv-app/StarlightTorch u:object_r:system_file:s0
  4516 /system/priv-app/StarlightTorch/StarlightTorch.apk u:object_r:system_file:s0
  4517 /system/etc/permissions/privapp-permissions-com.starlight.torch.xml u:object_r:system_file:s0
V3 /data/DNA/DNA_V3_MERGED/config/system_fs_config.merged
  4510 system/priv-app/StarlightTorch 0 0 0755
  4511 system/priv-app/StarlightTorch/StarlightTorch.apk 0 0 0644
  4512 system/etc/permissions/privapp-permissions-com.starlight.torch.xml 0 0 0644
V2 /data/DNA/DNA_V2_FINAL/config/system_file_contexts
  4517 /system/system/priv-app/StarlightTorch u:object_r:system_file:s0
  4518 /system/system/priv-app/StarlightTorch/StarlightTorch.apk u:object_r:system_file:s0
  4519 /system/system/etc/permissions/privapp-permissions-com.starlight.torch.xml u:object_r:system_file:s0
V2 /data/DNA/DNA_V2_FINAL/config/system_fs_config
  4511 system/system/priv-app/StarlightTorch 0 0 0755
  4512 system/system/priv-app/StarlightTorch/StarlightTorch.apk 0 0 0644
  4513 system/system/etc/permissions/privapp-permissions-com.starlight.torch.xml 0 0 0644
V2 /data/DNA/DNA_V2_FINAL/config/vendor_file_contexts
  3624 /vendor/bin/starlight-torchd.sh u:object_r:vendor_qti_init_shell_exec:s0
  3625 /vendor/etc/init/starlight-torchd.rc u:object_r:vendor_configs_file:s0
V2 /data/DNA/DNA_V2_FINAL/config/vendor_fs_config
  3619 vendor/bin/starlight-torchd.sh 0 0 0755
  3620 vendor/etc/init/starlight-torchd.rc 0 0 0644

Config mtimes (2026-11-03 12:20 V3, 11-02/11-03 V2) predate removal/backup
(2026-11-04 08:11), i.e. these entries are stale leftovers, not re-added.
No files edited. Repo manifest roms/coloros/manifest.yaml:312-331 still documents
torch-variable as applied (docs only, not part of the device tree).
