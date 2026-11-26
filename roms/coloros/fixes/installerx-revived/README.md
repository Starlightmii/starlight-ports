# InstallerX Revived as the port's package installer

Replaces `com.android.packageinstaller` (`OppoPackageInstaller`) with
[InstallerX-Revived](https://github.com/wxxsfxyzm/InstallerX-Revived) 26.10.35d7c7a
(vc1574; upgraded from 26.09 vc1553 on 2026-11-02).

## What is installed

| Path (image root) | Mode | Label |
|---|---|---|
| `system/system/priv-app/InstallerX/InstallerX.apk` | 0644 | `u:object_r:system_file:s0` |
| `system/system/etc/permissions/privapp-permissions-com.rosan.installer.x.revived.xml` | 0644 | `u:object_r:system_file:s0` |
| `system/system/etc/sysconfig/installerx-hiddenapi-allowlist.xml` | 0644 | `u:object_r:system_file:s0` |

## Why this shape

* AOSP `PackageManagerService.getRequiredInstallerLPr()` resolves the installer
  by intent: exactly one **system** app may handle
  `ACTION_INSTALL_PACKAGE` + `CATEGORY_DEFAULT` + `application/vnd.android.package-archive`,
  and it must be privileged. The package name is not compared, so the upstream
  package can stay as-is (no rebuild/re-sign).
* There is no `android.app.role.SYSTEM_INSTALLER` role on this ROM; being the
  single handler *is* the default-installer wiring.
* The stock installer had to be removed entirely, otherwise the boot-time
  uniqueness check throws. Backup:
  `/data/DNA/v2_work/installerx-backup-2026-11-02/OppoPackageInstaller/`.
* The app is not platform-signed but uses hidden package-installer APIs, hence
  the `hidden-api-whitelisted-app` entry.

## Verification (already done)

* `pm query-activities ... ACTION_INSTALL_PACKAGE ... content://com.example/foo.apk`
  on the live ROM matched InstallerX's `InstallerActivity`.
* APK sha256 `457f8313…482516`; signature v2+v3, single signer.
* config_sync: 0 missing entries across 4508 tree paths; no stale stock entries.
* `du -sk /data/DNA/DNA_V2_FINAL` = 10334379 KiB.

## Rollback

`sh revert.sh` in the device tree restores the stock installer and the config
files (no reboot, no flash).
