# X9U ColorOS 17 DSU bring-up

**Status:** DSU boot verified on `sweetin`; unstable baseline; no reboot performed after boot.

This fix records the changes that took the OPPO Find X9 Ultra (`PMA120` / `OP61BDL1`) ColorOS 17 DSU from a pre-Setup hang to a completed boot on the Redmi Note 10 Pro Max (`sweetin`).

It is not a flashable ROM package. It documents DSU image preparation and provides the boot-critical artifacts and a runtime mitigation script.

## What this fix covers

| Item | Change | Evidence |
|---|---|---|
| WiFi framework NPE | Starlight RRO overrides `config_wifiChannelUtilizationOverlayConfig` | RRO enabled at priority 32; NPE gone |
| Display-thread watchdog | Removed target `sys_graphics_game_gpu_control_panel.json` | No QSPM AIDL wait after boot |
| GSID on unencrypted `/data` | Patched `gsid` in DSU system plus GSIDFix module | DSU running; `ro.gsid.image_running=1` |
| Init crash loop | Runtime stop of `mi_ric_run` and `vendor.atfwd` | Both services `stopped`; no new init tombstone |
| Tracing restart loop | Runtime stop of `traced` and `traced_probes` | Both services `stopped`; added to `runtime-mitigation.sh` |
| DSU image layout | Same-size ext4 system/vendor images, liblp extents preserved | 120 system extents / 42 vendor extents |

## Artifacts

```text
artifacts/WifiChannelUtilizationOverlay-v2.apk
  sha256 ae708a69ff8c378d5eab74ccaa7ab01bd6f644f112488edd75c0ec03c92a6df1

artifacts/sys_graphics_game_gpu_control_panel.json
  sha256 781fb718f95105407a6e05b017dee058059d75b84737769a1c80929eafc7a238
```

`sys_graphics_game_gpu_control_panel.json` is the backup of the removed target configuration. It must not be restored on this sweet vendor.

## Runtime mitigation

The stock vendor defines:

```text
service mi_ric_run /vendor/bin/MI_RIC -r
    seclabel u:r:mi_ric:s0
```

The stock sweet policy has no `mi_ric` domain. `setexeccon("u:r:mi_ric:s0")` returns `EINVAL` and the forked init child aborts in `Service::RunService`, once every ~5 seconds. `vendor.atfwd` separately restarts every ~5 seconds because its seccomp policy blocks `gettid` and the daemon receives `SIGSYS`.

Current-boot mitigation, run as root:

```sh
sh runtime-mitigation.sh
```

Equivalent commands:

```sh
setprop ctl.stop mi_ric_run
setprop ctl.stop vendor.atfwd
```

This is **runtime only**. A reboot restores the services unless they are disabled persistently in the image or a boot fix.

## Verification

```sh
su -c 'getprop sys.boot_completed; getprop ro.gsid.image_running'
su -c 'timeout 15 gsi_tool status'
su -c 'getprop init.svc.mi_ric_run; getprop init.svc.vendor.atfwd'
su -c 'logcat -b crash -d -v threadtime | grep -E "init|FATAL|SIGABRT" | tail -80'
```

Expected current state:

```text
sys.boot_completed=1
ro.gsid.image_running=1
running
installed
disabled
[0] dsu
init.svc.mi_ric_run=stopped
init.svc.vendor.atfwd=stopped
```

`disabled` in `gsi_tool status` is the consumed one-shot flag; the DSU itself is running.

## Known live issues

- `com.qti.phone`: `IllegalStateException: telephony service is null.`
- `com.oplus.camera`: `NoClassDefFoundError: CameraAdapterUtils`; the SDK jars
  and permission XML exist under `/my_product/product_overlay/` but the XML
  points at `/product/framework/`, where the jars are absent.
- `com.android.nfc` aborts in `enableInternal` (JNI fatal).
- Missing vendor services: `perf2`, `cwb`, `gnss`, `transmessage`.
- DSU `/data` is 1.9 GB with only ~0.6 MB (604 KiB) free; `charge_logger` logs ENOSPC.
- SELinux permissive; vendor policy is 30.0 against an Android 17 system.

## Rollback

Restart the mitigated services for the current boot:

```sh
setprop ctl.start mi_ric_run
setprop ctl.start vendor.atfwd
```

The init abort loop will resume. For GSID rollback, see `fixes/starlight-gsidfix-unencrypted-data/module/rollback.sh`.

Do not reboot, format `/data`, or delete `/data/gsi/dsu` without explicit user approval. The DSU one-shot is consumed.

## Reports

- `../../logs/2026-10-30-x9u-dsu-boot-success.md`
- `../starlight-gsidfix-unencrypted-data/reports/2026-10-29-starlight-gsidfix-dsu.md`

## Credits

GSID upstream work by **stelios333** and **Maga-King**. DSU bring-up, RRO, GPU diagnosis, runtime mitigation, and documentation by Starlight Ports. HOS4 is reference only and must not be flashed.
