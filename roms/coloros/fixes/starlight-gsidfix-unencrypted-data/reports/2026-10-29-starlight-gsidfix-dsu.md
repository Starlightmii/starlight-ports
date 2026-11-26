# 2026-10-29 — Starlight GSIDFix for unencrypted `/data` on `sweetin`

## Summary

`sweetin` runs ColorOS 17 with unencrypted F2FS `/data` directly on `/dev/block/sda34`. Stock Android 17 `gsid` cannot map DSU images for that layout because `libfiemap` no longer uses a loop-device fallback. The Android 17 GSID patch was installed as a KernelSU Next module, rebooted, and verified active.

The original DSU blocker is therefore addressed at the GSID layer. An earlier DSU Sideloader Plus retry failed with `ERROR_INVALID_URL` because the external installer received a MediaStore `content://` URI. A later retry succeeded: at 23:31 IST `gsi_tool status` reported all six DSU images installed. The one-shot flag was enabled after the patched system image was installed, and the X9U DSU booted on 2026-10-30; Setup completed and a KernelSU root shell is available. The live system is unstable, but the GSID mapping path is verified.

## Device evidence

```text
ro.build.fingerprint=OnePlus/PLQ110/OP6113L1:17/CP2A.260605.016/B.494a592-2357897-2353257:user/release-keys
ro.build.version.sdk=37
ro.crypto.state=unsupported
/dev/block/sda34 /data f2fs rw,... nosuid,nodev,...
```

`/data` is not mounted on device-mapper, so the stock GSID mapping path is unavailable.

## Upstream fix

- Original project: `stelios333/gsid-fix-magisk`
- Android 17 adaptation: `Maga-King/gsid-fix-android17-hyperos`
- Upstream module version: `v17.1-local`
- Native patch report:
  - source SHA-256: `7dd2a8fb91af345d6e7b8cdb2ea4f64f583421d16041af212abdbc7d06f574ea`
  - patched output SHA-256: `a1dfbbd536b97c936344048b45ffa9da8e728f86e7fc249a04b9f505e76a8f48`
  - patch offset: `0x6ad78`
  - payload address: `0xd8000`
  - payload size: `2888`

The module creates a tmpfs at `/dev/gsid-fix17`, stages the patched `gsid`, and bind-mounts it over `/system/bin/gsid` after `sys.boot_completed=1`. It does not modify the boot image or the on-disk stock binary.

## Activation evidence

`activation.log` after reboot:

```text
Thu Oct 29 23:15:19 IST 2026
normal
Active: native GSID with loop fallback. Stock early-boot GSID was preserved.
```

Hashes:

```text
a1dfbbd536b97c936344048b45ffa9da8e728f86e7fc249a04b9f505e76a8f48  /system/bin/gsid
a1dfbbd536b97c936344048b45ffa9da8e728f86e7fc249a04b9f505e76a8f48  /dev/gsid-fix17/gsid
a1dfbbd536b97c936344048b45ffa9da8e728f86e7fc249a04b9f505e76a8f48  /data/adb/modules/GSIDFix/bin/gsid
```

Mounts:

```text
tmpfs /dev/gsid-fix17 tmpfs rw,seclabel,relatime,mode=700 0 0
tmpfs /system/bin/gsid tmpfs rw,seclabel,relatime,mode=700 0 0
```

`gsi_tool status` at activation time:

```text
normal
[0] dsu
```

## DSU app failure

Latest saved app log: `logs/dsu-app-logs-2026-10-29.txt`.

Relevant lines:

```text
UserSelection(userSelectedUserdata=2147483648, userSelectedImageSize=-1,
  selectedFileUri=content://com.android.providers.media.documents/document/document%3A984,
  selectedFileName=ColorOS17-X9U-DSU-test.zip)
InstallationPreferences(isUnmountSdCard=false, useBuiltinInstaller=false, preserveUserdata=false)
I/DynamicSystemService: isInstalled(): false
D/DynamicSystemInstallationService: onStartCommand(): action=android.os.image.action.START_INSTALL
E/gsid: Failed to destroy DSU metadata encryption key.
E/gsid: Could not removeGsi:
D/DynamicSystemInstallationService: status: NOT_STARTED, cause: ERROR_INVALID_URL,
  detail: ... UnsupportedFormatException: Unsupported file format:
  content://com.android.providers.media.documents/document/document%3A984
```

This is a URI/installer-mode problem. The app passed a `content://` document URI to the external dynamic-system installer, which expected a real file path. The GSID mapping path was not reached.

## Current DSU state

At `2026-10-29 23:31:39 IST`, `gsi_tool status` showed all images installed and disabled:

```text
installed
disabled
[0] dsu
installed: userdata_gsi
installed: system_gsi
installed: system_ext_gsi
installed: product_gsi
installed: vendor_gsi
installed: odm_gsi
```

`gsid.image_installed=1`, `ro.gsid.image_running=0`, and `init.svc.gsid=running`. The installed images are under `/data/gsi/dsu/dsu/`; `system_gsi.img.0000` is 7.0 GB, `userdata_gsi.img.0000` is 2.0 GB, and all AVB keys are `NONE`.

## Follow-up 2026-10-30 — DSU boot verified

The installed DSU booted after the patched ext4 `system_gsi` was enabled. Live state:

```text
sys.boot_completed=1
ro.gsid.image_running=1
ro.gsid.dsu_slot=dsu
gsi_tool status: running / installed / disabled / [0] dsu
```

`disabled` is the consumed one-shot flag; the DSU is running. Setup completed, and a KernelSU root SSH shell is available. The live system is unstable: DSU `/data` is 99% full (~30 MB free), `mi_ric_run` and `vendor.atfwd` crash loops were stopped only for the current boot, and telephony/camera/NFC remain broken. No reboot was performed after the successful boot. Full report: `../../../logs/2026-10-30-x9u-dsu-boot-success.md`.

## Credits

Upstream work by **stelios333** and **Maga-King**. Starlight Ports contributed the `sweetin` validation, DSU diagnosis, repack, logs, and documentation. GPL-2.0; see `module/LICENSE`.
