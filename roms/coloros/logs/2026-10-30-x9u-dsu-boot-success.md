# 2026-10-30 — ColorOS 17 X9U DSU boots on sweetin

- **Device:** Redmi Note 10 Pro Max (`sweetin`), SM7150
- **DSU system:** OPPO Find X9 Ultra (`PMA120` / `OP61BDL1`) ColorOS 17, Android 17 / SDK 37
- **Vendor:** stock `sweetin` MIUI 14 / Android 13 vendor, patched for the DSU layout
- **Kernel:** `4.14.357-Vortex-Hybrid-1.3-PORT-gb90ad463cac0`
- **Mode:** DSU boot verified; live read-only baseline captured over Termux SSH (`su` / KernelSU)
- **Result:** boot completed, Setup completed, root shell available; **unstable, not a daily driver**
- **Reboot status:** no reboot performed after the successful boot; the DSU one-shot is consumed

## Summary

The X9U ColorOS 17 DSU now boots on `sweetin`. The remaining boot blockers were:

1. **Wi-Fi framework NPE** — a vendor WiFi overlay referenced a framework service that does not exist in the Android 17 system. A Starlight RRO overriding `config_wifiChannelUtilizationOverlayConfig` fixed the NPE.
2. **Display-thread watchdog before Setup** — a target GPU preload JSON made `GameGpuControlPanel` wait forever for a QSPM AIDL service that the stock sweet vendor does not expose. Removing the JSON from the DSU system image removed the wait.
3. **GSID mapping on unencrypted `/data`** — the Starlight GSIDFix module and a patched `gsid` in the DSU system image allow DSU mapping when `/data` is unencrypted F2FS.

After those changes the device reached the ColorOS Setup wizard, Setup completed, and a root SSH shell was established. The live system is usable enough for inspection, but it has a service crash loop, telephony/camera/NFC failures, a nearly full DSU `/data`, and several HAL/VINTF gaps. This report records the successful boot path and the unstable baseline; it does not claim a stable release.

## What changed

### 1. Starlight WiFi channel-utilization RRO

The stock sweet vendor overlay `WifiChannelUtilizationOverlay.apk` uses a stale configuration. On the X9U Android 17 system it caused:

```text
NullPointerException: Attempt to invoke virtual method
'...WifiChannelUtilization getChannelUtilization()' on a null object reference
```

A Starlight RRO was built and signed as `com.starlight.wifi.channelutil`, then placed at:

```text
/vendor/overlay/WifiChannelUtilizationOverlay-v2.apk
```

It targets:

```text
package: com.android.wifi.resources
overlayable: WifiCustomization
resource: config_wifiChannelUtilizationOverlayConfig
```

The RRO is parsed and enabled at runtime with priority 32, above the Oplus false overlay at priority 31. The WiFi NPE did not recur after boot.

Artifact:

```text
fixes/x9u-dsu-bringup/artifacts/WifiChannelUtilizationOverlay-v2.apk
sha256 ae708a69ff8c378d5eab74ccaa7ab01bd6f644f112488edd75c0ec03c92a6df1
```

### 2. Removed the X9U GPU preload JSON

The target system shipped:

```text
/my_product/etc/extension/sys_graphics_game_gpu_control_panel.json
```

That JSON preloaded four game GPU profiles. When `libgamegpu` initialized, it called:

```text
GameGpuControlPanel.getPreloadPrivateDataAndSync
  -> nativeSaveGpuControlPanelProfile
  -> _send_profile
  -> getQspmhalAidl
  -> AServiceManager_waitForService
```

The target `libupdateprof.qti.so` expects a QSPM AIDL HAL. The stock `sweetin` vendor exposes `vendor.qspmsvc`, not the direct QSPM AIDL service, so the display thread waited indefinitely and watchdog fired before Setup. The newer target library also contains `getQspmhalDirectAidl`, which the older stock vendor library does not expose in the same form.

The JSON was removed from the DSU system image. Backup:

```text
fixes/x9u-dsu-bringup/artifacts/sys_graphics_game_gpu_control_panel.json
sha256 781fb718f95105407a6e05b017dee058059d75b84737769a1c80929eafc7a238
```

Normal `/my_product` does not contain this file. This is a workaround, not a QSPM HAL implementation.

### 3. GSID / unencrypted `/data`

The DSU uses unencrypted F2FS `/data` directly on `/dev/block/sda34`. Stock Android 17 `gsid` cannot map DSU images for that layout because `libfiemap` no longer falls back to loop devices. The Starlight GSIDFix module activates a patched `gsid` after normal boot, and the installed DSU `system_gsi` image was replaced with the same-size ext4 system containing the patched `gsid`.

See `fixes/starlight-gsidfix-unencrypted-data/`.

### 4. DSU image preparation

- Target system was converted from EROFS to ext4 because the sweet 4.14 kernel has no EROFS support.
- SELinux labels and missing compatibility CIL (`30.0.cil`, `30.0.compat.cil`) were restored/added.
- The working `system_gsi.img.0000` is **7,609,503,744 bytes**, 120 extents, SHA-256 `ea37effc0153f6966bc01548e0bfa6b104db1bfba35b00df9ae50024f442b2f8`.
- The working `vendor_gsi.img.0000` is **42 extents**, SHA-256 `ef7a7c7715df24125deb6526222ba46ce00b8bfb108c42fd62c48b448da7ea76`; it contains the WiFi RRO.
- The image was installed with the same-size `dd ... conv=notrunc` rule; `cp` must not be used because it can change liblp extents.
- `/metadata/gsi/dsu/dsu/lp_metadata` is 14,800 bytes, SHA-256 `9f3542e16cd63a24eecf67c89454d6ff8512da6b63ece797d9440c6f361eae5a`.

## Live verification

### Identity and boot state

```text
sys.boot_completed=1
ro.gsid.image_running=1
ro.gsid.dsu_slot=dsu
ro.crypto.state=unsupported
ro.build.fingerprint=OPPO/PMA120/OP61BDL1:17/CP2A.260605.016/B.30d6865-a9327b-aae421:user/release-keys
ro.product.device=OP61BDL1
ro.build.version.sdk=37
```

Kernel:

```text
Linux version 4.14.357-Vortex-Hybrid-1.3-PORT-gb90ad463cac0
(ELEMENT@VORTEX) (ZyC clang 17.0.0, LLD 17.0.0) #1 SMP PREEMPT
Fri Oct 2 22:20:12 -05 2026
```

`gsi_tool status`:

```text
running
installed
disabled
[0] dsu
```

The `disabled` line is the one-shot flag after it was consumed by this boot. `ro.gsid.image_running=1` and the live DSU system confirm the running DSU.

At baseline capture:

```text
uptime: 4682.51 s
load average: 4.32 3.57 3.66
processes: 3/6242
```

### Storage

```text
/dev/block/dm-6   6.9G 6.4G  521M  93% /
/dev/block/dm-7   997M 997M     0 100% /system_ext
/dev/block/dm-8   149M 149M     0 100% /product
/dev/block/dm-9   1.7G 1.6G   35M  99% /vendor
/dev/block/dm-10   25M  15M  9.4M  62% /odm
/dev/block/dm-5   1.9G 1.9G   30M  99% /data
```

The DSU userdata is only 1.9 GB and is effectively full. The first baseline capture wrote a 29 MB temp directory to `/data/local/tmp/x9u_baseline`, hit `No space left on device`, and was deleted. No user data was removed. Further captures are streamed directly to the host.

## Current crash loop and failures

### 1. `init` child abort loop — `mi_ric_run` (confirmed)

Every ~5 seconds a forked init child aborts while starting `mi_ric_run`:

```text
init: starting service 'mi_ric_run'...
init: cannot setexeccon('u:r:mi_ric:s0') for mi_ric_run: Invalid argument
init: ... started service 'mi_ric_run' has pid 18681
libc: Fatal signal 6 (SIGABRT), code -1 (SI_QUEUE) in tid 18681 (init), pid 18681 (init)
```

Tombstone:

```text
Executable: /system/bin/init
Cmdline: /system/bin/init second_stage
pid: 18681, ppid: 1
#04 android::init::Service::RunService(...)
#05 android::init::Service::Start()
#06 android::init::SecondStageMain(...)
```

The service is defined in `/vendor/etc/init/mi_ric.rc`:

```text
service mi_ric_run /vendor/bin/MI_RIC -r
    class main
    disabled
    seclabel u:r:mi_ric:s0
```

The stock sweet SELinux policy has no `mi_ric` domain, so `setexeccon("u:r:mi_ric:s0")` returns `EINVAL`. `Service::RunService` treats the failure as fatal and aborts the forked init child. The init parent remains PID 1 and the system continues booting; `init.svc.mi_ric_run` stays `restarting`, producing roughly one tombstone every five seconds. This is the source of the repeated `/system/bin/init second_stage` tombstones, not a PID 1 crash.

**Runtime mitigation applied (no reboot):**

```sh
setprop ctl.stop mi_ric_run
setprop ctl.stop vendor.atfwd
```

After the stop, `init.svc.mi_ric_run=stopped` and `init.svc.vendor.atfwd=stopped`; the last init tombstone was at `19:05:39`, and no new `mi_ric_run` start appeared afterward. Rechecked at `19:11:21 IST`: both services still `stopped`, the crash count remained 1052, and `init.svc.traced` was still `restarting`. The loop will return on the next boot unless the service is disabled persistently.

### 2. `vendor.atfwd` SIGSYS loop

The stock `ATFWD-daemon` is blocked by seccomp:

```text
ATFWD-daemon: libminijail[18680]: blocked syscall: gettid
init: Service 'vendor.atfwd' (pid 18680) received SIGSYS
```

It also restarted every ~5 seconds. It was stopped by the runtime mitigation above.

### 3. `com.qti.phone` — telephony service null

Repeated crash:

```text
FATAL EXCEPTION: main
java.lang.IllegalStateException: telephony service is null.
```

The Android 17 X9U telephony app is not finding the expected telephony service on this hybrid vendor. The existing `ims-radio-hidl` v1.3 fix was validated on the other port, not yet on this DSU.

### 4. `com.oplus.camera` — missing adapter class

```text
FATAL EXCEPTION: UxThread-3
java.lang.NoClassDefFoundError: Failed resolution of:
Lcom/oplus/ocs/camera/appinterface/adapter/CameraAdapterUtils;
```

The default OPPO camera app needs a target framework/adapter class that is absent from this trimmed port. The camera cutout is not fixed.

### 5. NFC

Prior logs show `com.android.nfc` aborting in `enableInternal` with a JNI fatal error. Re-test after the init/atfwd loops are permanently suppressed.

### 6. Missing vendor HALs

The live system repeatedly looks for services the stock sweet vendor does not provide:

```text
vendor.qti.hardware.perf2.IPerf/default
vendor.oplus.hardware.cwb.ICwbService/default
vendor.qti.gnss.ILocAidlGnss/default
```

SELinux is permissive, so the build continues, but these gaps are candidates for camera, AI, location, and performance failures.

## Artifacts and evidence

Host-side baseline (not committed; may contain personal data):

```text
/tmp/opencode/x9u_baseline/logcat_crash.txt       4,390,135 bytes
/tmp/opencode/x9u_baseline/logcat_all.txt        17,590,045 bytes
/tmp/opencode/x9u_baseline/dmesg.txt              2,062,180 bytes
/tmp/opencode/x9u_baseline/state.txt                140,613 bytes
/tmp/opencode/x9u_baseline/init_services.txt
/tmp/opencode/x9u_baseline/latest_system_tombstone.txt
```

Committed as part of this fix:

```text
fixes/x9u-dsu-bringup/README.md
fixes/x9u-dsu-bringup/manifest.yaml
fixes/x9u-dsu-bringup/artifacts/WifiChannelUtilizationOverlay-v2.apk
fixes/x9u-dsu-bringup/artifacts/sys_graphics_game_gpu_control_panel.json
fixes/x9u-dsu-bringup/runtime-mitigation.sh
fixes/x9u-dsu-bringup/SHA256SUMS
```

Related fixes:

```text
fixes/starlight-gsidfix-unencrypted-data/  — GSID/DSU support, now boot-verified
fixes/ims-radio-hidl/                     — IMS/VoLTE hybrid fix from the other port
fixes/starlight-about-branding/           — Settings → About Starlight branding
```

## Reproduce / verify

Without rebooting or writing to the device:

```sh
su -c 'getprop sys.boot_completed; getprop ro.gsid.image_running'
su -c 'timeout 15 gsi_tool status'
su -c 'df -h /data /system_ext /product /vendor /'
su -c 'getprop init.svc.mi_ric_run; getprop init.svc.vendor.atfwd'
su -c 'logcat -b crash -d -v threadtime | grep -E "init|FATAL|SIGABRT" | tail -80'
su -c 'dmesg | grep -E "cannot setexeccon|received SIGSYS|mi_ric|atfwd" | tail -40'
```

Do not write large files to the DSU `/data`; it has only ~30 MB free. Do not reboot without explicit user approval. The DSU one-shot has been consumed, so a normal reboot is expected to return to the normal ColorOS installation.

## Remaining work

1. Persistently disable or repair `mi_ric_run` and `vendor.atfwd` so the crash loops do not return after reboot.
2. Fix `com.qti.phone` / telephony service discovery and validate the `ims-radio-hidl` v1.3 stack on this DSU.
3. Fix the default OPPO camera’s missing `CameraAdapterUtils` class or replace the camera package.
4. Re-test NFC.
5. Investigate missing `perf2`, `cwb`, and GNSS AIDL services.
6. Free or resize DSU userdata; keep all captures host-side until then.
7. Reapply branding/AI-button/AOD customization only after the baseline is stable.
8. Do not package or flash this as a release; it is an unstable DSU baseline.

## Rollback

- Runtime mitigation only: `setprop ctl.start mi_ric_run` and `setprop ctl.start vendor.atfwd` restore the previous behavior for the current boot.
- GSID module rollback: run `fixes/starlight-gsidfix-unencrypted-data/module/rollback.sh`; do not format `/data`.
- DSU return: requires a reboot to leave the DSU. **Ask the user first.** The one-shot flag is consumed; this session cannot assume another DSU boot without re-enabling it.
- Never delete `/data/gsi/dsu` or normal `/data` without explicit approval.

## Credits

GSID work upstream by **stelios333** and **Maga-King**. DSU bring-up, WiFi RRO, GPU diagnosis, runtime mitigation, and documentation by Starlight Ports. HOS4 remains a reference only and must not be flashed.
