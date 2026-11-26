# Starlight GSIDFix for Android 17 unencrypted `/data`

Starlight Ports repack and validation of the Android 17 GSID workaround for DSU on `sweetin`.

This is a **runtime KernelSU Next module**. It replaces `/system/bin/gsid` with a patched binary through a tmpfs bind mount after `sys.boot_completed=1`. It does not modify the boot image, does not overlay `/system`, and does not write the stock `gsid` file.

## Status

| Item | State |
|---|---|
| Device | Redmi Note 10 Pro Max (`sweetin`), ColorOS 17, SDK 37 |
| Module | Installed and active as `GSIDFix` |
| Activation | Verified after reboot at `2026-10-29 23:15:19 IST` |
| `/system/bin/gsid` | Patched; SHA-256 `a1dfbbd536b97c936344048b45ffa9da8e728f86e7fc249a04b9f505e76a8f48` |
| `gsi_tool status` | `running`, `installed`, `disabled`, `[0] dsu` (one-shot flag consumed) |
| DSU images | Installed at `2026-10-29 23:31:39 IST` |
| DSU boot | **Verified 2026-10-30**; Setup completed; live system unstable; one-shot consumed |
| DSU install evidence | `logs/dsu-installed-2026-10-29.txt` |

The earlier DSU app attempt failed before GSID mapping with `ERROR_INVALID_URL` / `UnsupportedFormatException` because the app used the external installer with a MediaStore `content://` URI. A later attempt succeeded: `gsi_tool status` reports `installed`, with all six DSU images present and AVB `NONE`.

The DSU boot path originally failed because the installed `system_gsi` image was the donor EROFS image containing **stock `gsid`**; the KernelSU module only patches `gsid` after normal boot, so DSU boot never used the patch. At 23:51 IST the installed `system_gsi` was replaced with the working ext4 system image, patched to include `gsid` SHA-256 `a1df...8f48`, and `gsi_tool enable -s` set the one-shot boot flag. The X9U DSU booted on 2026-10-30, Setup completed, and a KernelSU root shell is available. `gsi_tool status` reports `running/installed/disabled`; `disabled` is the consumed one-shot flag. The live system is unstable; see the boot report.

## Root cause

`/data` is unencrypted F2FS directly on `/dev/block/sda34`:

```text
ro.crypto.state=unsupported
/dev/block/sda34 /data f2fs rw,... nosuid,nodev,...
```

Android 14+ `libfiemap` no longer falls back to loop devices for this layout. Stock `gsid` therefore rejects DSU image mapping with:

```text
Cannot map image: /data must be mounted on top of device-mapper.
```

The upstream GSID fix adds the loop fallback and stages a patched `gsid` at runtime.

## Install

On a rooted `sweetin` with KernelSU Next:

```sh
ksud module install Starlight-GSIDFix-Android17-sweetin-v17.1-starlight.1.zip
```

Then reboot. The module waits for boot completion before binding the patched `gsid`. Do not start `gsid` manually; the `gsid` service is `oneshot`/`disabled` and manual starts can leave a stale binder in `system_server`.

Verify after boot:

```sh
su -c 'sha256sum /system/bin/gsid /dev/gsid-fix17/gsid'
su -c 'timeout 15 gsi_tool status'
su -c 'cat /data/adb/modules/GSIDFix/activation.log'
```

## Files

- `artifacts/Starlight-GSIDFix-Android17-sweetin-v17.1-starlight.1.zip` — Starlight-credited repack.
- `artifacts/upstream/GSID-Fix-Android17-HyperOS-v17.1-local.zip` — untouched upstream archive.
- `module/` — unpacked Starlight module source, including `bin/gsid`, scripts, license, and upstream README.
- `logs/activation.log` — device activation evidence.
- `logs/device-validation-2026-10-29.txt` — hashes, mounts, properties, `gsi_tool status`.
- `logs/dsu-app-logs-2026-10-29.txt` — DSU Sideloader Plus log.
- `logs/dsu-failure-logcat-2026-10-29.txt` — filtered logcat around the failure.
- `reports/2026-10-29-starlight-gsidfix-dsu.md` — technical report.
- `../../logs/2026-10-30-x9u-dsu-boot-success.md` — verified DSU boot and unstable baseline report.
- `provenance/upstream-module.prop` — original upstream module metadata.

## Rollback

Runtime rollback:

```sh
su -c 'sh /data/adb/modules/GSIDFix/rollback.sh'
su -c 'touch /data/adb/modules/GSIDFix/disable'
```

Then reboot if the module should stay disabled.

If the device will not boot, use KernelSU Next safe mode or recovery, mount `/data`, and remove both module paths:

```sh
rm -rf /data/adb/modules/GSIDFix /data/adb/modules_update/GSIDFix
```

Do not format `/data`. The stock `/system/bin/gsid` on disk is untouched; removing the module restores it on the next boot.

## Credits

See `CREDITS.md`. Upstream work by **stelios333** (`gsid-fix-magisk`) and **Maga-King** (`gsid-fix-android17-hyperos`). Starlight Ports contributed the `sweetin` validation, DSU diagnosis, repack, logs, and documentation. GPL-2.0; the upstream license is preserved in `module/LICENSE`.
