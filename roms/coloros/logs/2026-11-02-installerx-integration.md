# InstallerX-Revived integration — 2026-11-02

## State
task: installerx-integration
status: in_progress
last_verified: APK downloaded 6058248 B, `unzip -t` OK; apktool decode shows package `com.rosan.installer.x.revived`, versionCode 1553 / 26.09, minSdk 26, targetSdk 37; handles ACTION_INSTALL_PACKAGE + ACTION_CONFIRM_INSTALL + ACTION_UNINSTALL_PACKAGE; NOT Xposed-only.
tree: /data/DNA/DNA_V2_FINAL (adb serial dd89fda1, adb shell uid=0)
stock installer: /data/DNA/DNA_V2_FINAL/system_ext/priv-app/OppoPackageInstaller/OppoPackageInstaller.apk (package `com.android.packageinstaller`, coreApp=true)
ColorOS PMS check: `strings services.jar` contains "There must be exactly one installer; found " + "The installer must be a privileged app" -> AOSP getRequiredInstallerLPr logic confirmed. Adding a second ACTION_INSTALL_PACKAGE handler would boot-crash, so stock must be disabled.
next_step: inspect fs_config/file_contexts for priv-app pattern; backup stock APK; install InstallerX priv-app + privapp-permissions; update config files.

## Log
- 2026-11-02 01:22 curl release 26.09 -> /home/starlight/.cache/work/installerx.apk (6058248 B), unzip -t OK
- 2026-11-02 01:23 apktool d -> installerx_dec; manifest package com.rosan.installer.x.revived, vc1553, min26 target37; INSTALL_PACKAGES etc. requested; no de.robv.android.xposed usage
- 2026-11-02 01:24 pulled framework-res.apk, OppoPackageInstaller.apk, services.jar; PMS string check confirms unique-installer rule
- 2026-11-02 01:26 cloned InstallerX source; `isSystemApp` = FLAG_SYSTEM, `isDefaultInstaller` = ACTION_VIEW resolves to self -> works as system priv-app if unique handler

## Session 2 (ds-flash) — verification notes
- Re-verified APK: 6058248 B, unzip -t OK, sha256 fe7ac4737885a0426042222e27ed0a637e481e72c742ebe09142fd51448ae85b
- Manifest: package com.rosan.installer.x.revived, vc1553/26.09, min26/target37; NO xposed module (no meta-data xposedmodule, no assets/xposed_init); only a manifest-parser string "xposedmodule" in smali/rm.smali (generic AXML parser).
- Source (github main) confirms: `Authorizer.None` + FLAG_SYSTEM -> NoneAppInstallerRepoImpl creates PackageInstaller session directly (needs INSTALL_PACKAGES/priv-app), `isSystemApp` = FLAG_SYSTEM. No root/shizuku needed.
- AOSP main PMS `getRequiredInstallerLPr()`: exactly ONE resolver for ACTION_INSTALL_PACKAGE with MATCH_SYSTEM_ONLY, must be privileged. No package-name requirement in code.
- AOSP permission levels for requested perms: privileged flag on INSTALL_PACKAGES, DELETE_PACKAGES, MANAGE_USERS, UPDATE_APP_OPS_STATS only.
- Running device PMS currently resolves INSTALL_PACKAGE -> com.android.packageinstaller/.InstallStart (single handler).
- USB link is flaky: adb drops every ~1-2 min; large pulls abort. Use short batched shell commands.

## Final state (ds-flash, 2026-11-02 ~09:15)
status: done (device tree patched; not rebooted, not flashed — runtime boot check pending)

### Decision
- Standalone app, NOT an Xposed module. Integrated as a **system priv-app under its own
  package** (upstream `com.rosan.installer.x.revived`) and the stock installer was removed.
- Why not rename to `com.android.packageinstaller`: AOSP `getRequiredInstallerLPr()` (verified in
  AOSP main source and in this ROM's services.jar classes3.dex) requires exactly one
  `MATCH_SYSTEM_ONLY` resolver of ACTION_INSTALL_PACKAGE, privileged; it does **not** compare the
  package name. Renaming would force an apktool rebuild + re-sign, which is riskier.
- No `SYSTEM_INSTALLER` role exists on this ROM (`dumpsys role` -> 45 roles, none installer).
  The platform's "default installer" wiring IS the unique ACTION_INSTALL_PACKAGE handler.

### Files added (tree = /data/DNA/DNA_V2_FINAL, image root)
- system/system/priv-app/InstallerX/InstallerX.apk            0644 root:root system_file:s0
  (sha256 fe7ac4737885a0426042222e27ed0a637e481e72c742ebe09142fd51448ae85b, upstream 26.09 vc1553)
- system/system/etc/permissions/privapp-permissions-com.rosan.installer.x.revived.xml  0644 root:root
  (allowlists all 24 requested android.permission.*; the privileged-flagged ones are
  INSTALL_PACKAGES, DELETE_PACKAGES, MANAGE_USERS, UPDATE_APP_OPS_STATS)
- system/system/etc/sysconfig/installerx-hiddenapi-allowlist.xml 0644 root:root
  (app is not platform-signed but uses hidden package-installer APIs)

### Files removed (stock installer) + backup
- removed: system_ext/priv-app/OppoPackageInstaller/ (com.android.packageinstaller, 8.9 MB)
- backup: /data/DNA/v2_work/installerx-backup-2026-11-02/OppoPackageInstaller/
  (apk sha256 aeb253b93289bc3d10c46747b31358e58ea2325feb8a2e6143545f5e3b62b068 == original)
- backup also: system_fs_config.bak, system_file_contexts.bak (pre-edit copies)

### Config sync
- config/system_fs_config: +3 lines (InstallerX dir/api, privapp xml, hiddenapi xml)
- config/system_file_contexts: +3 lines (same paths, u:object_r:system_file:s0)
- config/system_ext_fs_config + system_ext_file_contexts: -5 lines each (OppoPackageInstaller)
- full-tree check: 4508 tree entries, 0 missing in both configs; only pre-existing
  root/regex-escaped extras remain. No stale OppoPackageInstaller references.

### Verified on device
- `pm query-activities -a INSTALL_PACKAGE -c DEFAULT -t apk -d content://com.example/foo.apk`
  on the live ROM returns stock + InstallerX -> InstallerX's filter matches the exact shape
  PMS uses. Live ROM is this same tree (sha256 of its OppoPackageInstaller.apk == tree copy).
- APK signature: v2+v3, CN=Carl Yu, 1 signer, no v1 (fine for API 37).
- du -sk /data/DNA/DNA_V2_FINAL = 10334359 KiB (was 10337335; -2976 KiB)

### Risks / next step
- Cannot validate the boot-time uniqueness check without rebooting (forbidden). If ColorOS
  rejects a foreign package name, fallback = rebuild upstream with -PAPP_ID=com.android.packageinstaller
  (needs Android SDK) or replace the stock APK in place. Rollback is one `cp -a` from the backup.
- Device already has a user-installed InstallerX 26.10 (vc1574) in /data/app; on next boot it will
  shadow the system 26.09 build (same signer -> updated system app, keeps FLAG_SYSTEM). Clean flash
  uses the system build.
- 09:16 final device check: 3 files present 0644 root:root system_file:s0; stock dir absent;
  config counts 2/2 (InstallerX) and 0/0 (OppoPackageInstaller); device uptime 112720s (no reboot).
- 09:16 repo record: roms/coloros/fixes/installerx-revived/{manifest.yaml,README.md,revert.sh,files/}
