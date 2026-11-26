# Focus B audit — permissions, configs, overlays, added apps (2026-11-02)

## State
task: focus-b-permissions-configs-overlays-audit
status: done (read-only; no device/repo tree changes)
last_verified: on-device /data/DNA/DNA_V2_FINAL (adb dd89fda1) — 19,855 fs_config entries, 19,809 tree entries, 76 overlays, 6 added APKs re-verified with aapt2/apksigner.
next_step: none (optional follow-ups listed under Risks)

## Log
- ls/stat of config/: all 14 partition pairs present (+ cust pair) — OK
- python parse: 0 malformed fs_config lines, 0 duplicate paths, 0 missing paths, 0 non-ASCII (except cust)
- python parse: 0 malformed file_contexts lines, 0 dupes, 0 orphans after regex unescape, 100% tree coverage
- grep -n additions: all 13 target paths present in the expected fs_config + file_contexts
- stat vs fs_config diff: 25/26 add-paths match; my_product/app/Via dir 0777 vs 0755
- find stale patterns: 0 project leftovers; only stock 0-byte system/init.environ.rc.patch
- aapt2/apksigner on 76 overlays: 74 verify, 2 stock failures (aon unsigned, vendor FrameworksResTarget v3 chunk mismatch)
- aapt2/apksigner on 6 added APKs: all verify; packages match privapp XMLs

## Verdict
1. Config completeness — PASS (cust_file_contexts FAIL, not in requested 14)
2. Modes/owners/labels — PASS (Via dir 0777 anomaly; vendor scripts gid 0 vs stock 2000)
3. No stale files — PASS
4. Overlay validity — PARTIAL (74/76; both failures inherited and byte-identical to live device)

## Evidence (key)

### 1. Config files present (config/)
14 fs_config + 14 file_contexts; fs_config lines: system 4513, system_ext 3999, product 313,
vendor 3622, odm 127, my_product 4341, my_stock 972, my_region 1815, my_manifest 22,
my_engineering 22, my_carrier 17, my_bigball 7, my_heytap 7. file_contexts = fs_config + 1 root line
(+ rootfs/mount lines for system/vendor).
All fs_config lines are valid DNA-kitchen records: 4 fields, or 5th = symlink target / hardlink target /
`capabilities=0x...` (704 such lines). No malformed modes, ids, duplicate paths or missing paths.
All file_contexts lines are exactly `<path> <context>`, no dupes, no orphans, full tree coverage.

Hyphenated SELinux types (non-standard but match live policy exactly):
`ofm-service_exec`, `vendor_init-qcom-sensors-sh_exec`, `vendor_init-qti-dcvs-sh_exec`,
`vendor_port-bridge_exec`, `vendor_qdcm-ss_exec` — `ls -Z` on device shows the same labels.

Additions present (fs_config mode / file_contexts label):
- my_product/overlay/android_framework_res_overlay.display.product.25022.apk → 0 0 0644 / vendor_overlay_file (my_product_fs_config:3363, my_product_file_contexts:3364)
- my_product/app/Via/Via.apk → 0644 / system_file
- my_product/priv-app/PlayStore/PlayStore.apk → 0644 / system_file
- my_product/priv-app/Velvet/Velvet.apk → 0644 / system_file
- system/system/priv-app/InstallerX/InstallerX.apk → 0644 / system_file (system_fs_config:4507-4510, system_file_contexts:4513-4516)
- system/system/priv-app/StarlightTorch/StarlightTorch.apk → 0644 / system_file (…4511-4513 / 4517-4519)
- vendor/bin/starlight-torchd.sh → 0755 / vendor_qti_init_shell_exec (vendor_fs_config:3619, vendor_file_contexts:3624)
- vendor/etc/init/starlight-torchd.rc → 0644 / vendor_configs_file (:3620 / :3625)
- vendor/bin/starlight-perf.sh → 0755 / vendor_qti_init_shell_exec (:3621 / :3626)
- vendor/etc/init/starlight-perf.rc → 0644 / vendor_configs_file (:3622 / :3627)
- system_ext/overlay/StarlightAnimOverlay.apk → 0644 / vendor_overlay_file (:3999 / :4000)
- product/priv-app/LunarisDolby/{dir,apk} → 0755/0644 / system_file (product_fs_config:310-313)
- vendor/etc/dolby/dax-default.xml → 0644 / vendor_configs_file (vendor_fs_config:644)
Also present: privapp-permissions-com.rosan.installer.x.revived.xml, privapp-permissions-com.starlight.torch.xml,
installerx-hiddenapi-allowlist.xml, privapp-permissions-dolby.xml, hiddenapi-whitelist-dolby.xml,
privapp-permissions-google-product.xml (covers com.android.vending + com.google.android.googlequicksearchbox).

cust_file_contexts: 79 lines, every line ends with `\0\n` (file(1) = "data"); md5 identical to
v2_work/task025-config-backup/config-before-task025.tar member (31 Oct 11:45) → pre-existing, not this round.
No cust/ tree staged and no /cust on device; 48 /cust/* paths have no target. Low risk unless cust.img is built.

### 2. Modes/owners/labels
All 13 add paths root:root with 0644 (apk/xml) / 0755 (bins), matching fs_config.
Only mismatch: my_product/app/Via directory on disk 0777 vs fs_config 0755 (world-writable staging dir).
Vendor scripts fs_config gid 0, while stock vendor qti scripts use 0:2000 (e.g. init.qcom.post_boot.sh 0 2000 0755);
mode 0755 + vendor_qti_init_shell_exec still runs; task wanted root:root.
rc files use `seclabel u:r:init:s0`; vendor policy allows init→vendor_qti_init_shell_exec execute and
typetransitions to vendor_qti_init_shell. Explicit init seclabel keeps the process in init domain (works, broader).
config/vendor_fs_config and config/vendor_file_contexts themselves are 0666 (inherited extraction, not shipped).

### 3. Stale files
No .bak/.orig/.rej/*~/*.swp/*.swo/*.tmp/.DS_Store/_debloat*/*.patch additions anywhere in the tree.
Only ./system/init.environ.rc.patch (0 B, 0750 root:shell) which is stock: identical 0-byte file at live /
and in the donor extraction; listed in system_fs_config:18 and system_file_contexts:20.

### 4. Overlays (aapt2 + apksigner, Android-15 build-tools)
76 APKs: system_ext 11, product 30, my_product 34, vendor 1. zip 76/76 OK, aapt2 decode 76/76, signature 74/76.
- cutout: 12,632 B, android.frameworkres.overlay.display.product v33, target android, static, priority 700,
  Starlight cert 27:13:bc…, sets config_mainBuiltInDisplayCutout + RectApproximation; target resources exist in framework-res.
- StarlightAnimOverlay: 8,536 B, com.starlight.overlay.anim v1.0, target com.android.providers.settings,
  static, priority 1, Starlight cert; sets fraction def_window_animation_scale / def_window_transition_scale = 0.5;
  both resources confirmed in SettingsProvider.apk (fraction, default 1.0).
- FAIL aon.frameworkres.overlay.product.apk (2,142 B): no META-INF cert (apksigner: Missing META-INF/MANIFEST.MF);
  not in `pm list packages` on live. md5 71b3f967… identical to live file → stock, unsigned.
- FAIL vendor/overlay/FrameworksResTarget.apk (16,877 B): v3 CHUNKED_SHA256 mismatch (expected bb4f34…, actual 523cf7…);
  md5 eb6bdbce… identical on live where it shows `[x] android.overlay.target` → inherited OEM quirk, tolerated by device.
No duplicate overlay package names.

### Added APKs (aapt2 + apksigner)
PlayStore 108,782,693 B, com.android.vending 53.3.21-24, Google cert f0fd6c5b…, v2+v3 OK
Velvet 353,834,924 B, com.google.android.googlequicksearchbox 16.36.43, same Google cert, v3 OK
Via 2,990,123 B, mark.via.gp 5.9.0, cert 3df7f89d…, v1+v2 OK
InstallerX 6,078,927 B, com.rosan.installer.x.revived 26.10.35d7c7a, cert 48260df7…, v2+v3 OK
StarlightTorch 16,880 B, com.starlight.torch 1.2, Starlight cert, v3 OK
LunarisDolby 37,189,305 B, org.lunaris.dolby v2.0.0, Starlight cert, v3 OK

## Risks / follow-ups
- v2_work/pack/{my_product,my_stock}.img are dated 2026-11-01 18:22, older than the 11-02 additions;
  if these are the images to flash they are stale (repack before flash).
- Prompt path mismatch: donor images are at /data/DNA/DNA_DNA_PORT_ROM, not /data/media/0/DNA/….
- Optionally chmod 0755 my_product/app/Via and normalise the two vendor config files to 0644.
- Optional: fix cust_file_contexts NULs or drop the pair if cust.img is not built.
