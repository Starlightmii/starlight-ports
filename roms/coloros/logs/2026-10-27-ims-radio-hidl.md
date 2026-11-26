# 2026-10-27 — IMS/VoLTE root cause and HIDL IMS APK fix

- **Agent:** opencode
- **Device:** Redmi Note 10 Pro Max (sweetin), ColorOS 17.0.0 port, KSU Next
- **SIMs:** Vi India (404-60), both slots LOADED on LTE, VoLTE toggles on
- **Fix:** `roms/coloros/fixes/ims-radio-hidl/` (module v1.0, status testing)

## Symptom

IMS never registers:

- `dumpsys phone`: `org.codeaurora.ims` is bound as MMTEL, but capabilities are
  only `{ EMERGENCY_OVER_MMTEL SIMULTANEOUS_CALLING }`; state `UNAVAILABLE`.
- `getImsRegistrationTechnology` = `-1`.
- No VoLTE call setup, no IMS SMS.
- IMS APNs for 404-60 exist; per-phone carrier config has
  `carrier_volte_available_bool=true`.

## Diagnosis

1. Decompiled `/system_ext/priv-app/ims/ims.apk`.
   `org.codeaurora.ims.ImsRadioHalFactory.newImsRadioHal` has only two paths:
   `ImsRadioAidl` or `ImsRadioNotSupportedHal`. There is no HIDL fallback.
2. The retained MIUI 14 / Android 13 vendor exposes only HIDL IMS radio:
   `vendor.qti.hardware.radio.ims@1.0`–`1.7` at `imsradio0/1`; no AIDL
   `vendor.qti.hardware.radio.ims.IImsRadio/imsradio` service exists.
3. Therefore the ColorOS APK selects `ImsRadioNotSupportedHal`; no IMS
   registration. Carrier config and APNs are not the blocker.

## Fix

Use the HOS4 A17 IMS APK, which has the HIDL fallback, plus the previously
validated patched `libimsmedia_jni.so` (JNI class names `ImsVtRequestJni` /
`ImsVtCallBackJni` → `ImsMedia`). HOS4 ran on the same sweetin vendor, so HIDL
1.7 is the expected ceiling.

Local checks against the ColorOS 17 OTA (payload extracted with
`payload-dumper-go`, EROFS read with a locally built `erofs-utils`):

- HOS4 APK bundles the `vendor.qti.hardware.radio.ims` Java classes V1_0–V1_9
  (338 source files), so it does not need a vendor-class-filled
  `qti-telephony-hidl-wrapper.jar`.
- ColorOS provides `qti-telephony-hidl-wrapper.jar` (HIDL base classes),
  `qti-telephony-utils.jar`, `/product/framework/ims-ext-common.jar` (contains
  all `org.codeaurora.ims.internal.*` interfaces the APK imports), and every
  native IMS library.
- ColorOS `telephony_system-ext_privapp-permissions-qti.xml` already grants
  every `signature|privileged` permission the HOS4 APK requests.
- ColorOS's `libimsmedia_jni.so` looks for `ImsVtRequestJni` /
  `ImsVtCallBackJni`; the HOS4 APK uses `ImsMedia`, confirming the JNI patch is
  required.

## Module

- Zip: `roms/coloros/fixes/ims-radio-hidl/Sweetin-ColorOS17-IMS-Radio-HIDL-v1.0.zip`
- SHA-256: `8e0dc1de79efb0cc34d99520c386c953bf60dd911e46eb9934799a8f4881a6ff`
- APK sha256 `56f10321…d44172`; patched lib md5 `39408902…51bb7`.
- `post-fs-data.sh` binds both files over `/system_ext` before PackageManager
  scans; `service.sh` re-applies if a later namespace reset drops the binds.

## Historical v1.0 install and verify — DO NOT USE

> v1.0 bootlooped at the OPPO/ColorOS logo. It is kept only as a record. Use
> v1.1 and the 2026-10-28 instructions below.

```bash
adb push Sweetin-ColorOS17-IMS-Radio-HIDL-v1.0.zip /data/local/tmp/
adb shell su -c '/data/adb/ksud module install /data/local/tmp/Sweetin-ColorOS17-IMS-Radio-HIDL-v1.0.zip'
adb reboot   # DO NOT RUN: v1.0 bootloops
```

After reboot:

```bash
adb shell su -c 'cat /data/adb/sweetin_coloros17_ims_hidl.log'
adb shell su -c 'dumpsys phone' | grep -A30 -i imsresolver
adb shell su -c '/system/bin/logcat -d -b all' | grep -i -E 'ImsRadioHalFactory|ImsRadioHidl|imsradio' | tail -80
```

Success criteria: logcat says `Initializing IImsRadio HIDL as AIDL is not
available`; `imsRadioV17 availability: available`; MMTEL capability includes
`VOICE`; registration technology is LTE/WIFI; VoLTE call, incoming call and
SMS work on both SIMs.

## 2026-10-28 — v1.0 bootloop, recovery, and v1.1 delayed bind

- **SSH:** phone moved to `10.96.59.124:8022` (host `10.96.59.73`); the old
  `termux` alias still points at `10.94.150.46`. Use
  `ssh -p 8022 -i ~/.ssh/id_ed25519_termux u0_a280@10.96.59.124`.
- **v1.0 install:** `ksud module install` succeeded and reported
  `Handle partition /system_ext`. The subsequent reboot hung at the OPPO/ColorOS
  logo. The user manually removed the IMS module from `/data/adb` and recovered.
  Current live hashes are the original ColorOS files:
  `ims.apk 6a104aa936179b1b965594e0414ead0d`, lib
  `737fe392191710493a0a237ee23b67b1`; `/data/adb/modules_update` is empty and
  `/data/adb/modules` only has `vortex_hybrid_controller`.
- **Bootloop cause:** v1.0 bound/replaced the APK in `post-fs-data`, before
  PackageManager. The ColorOS APK declares
  `sharedUserId="android.uid.qtiphone"` and is signed with the ColorOS/OPPO
  system key; the HOS4 APK has **no** `sharedUserId` and is signed with the
  Xiaomi MIUI key. PackageManager rejected the replacement. v1.0 is deprecated.
- **v1.1 design:** module keeps the APK/lib under `files/` (no `system/`
  overlay); `post-fs-data.sh` only logs. `service.sh` waits for
  `sys.boot_completed=1`, binds the HOS4 files over `/system_ext`, verifies md5,
  and restarts `com.qti.phone`. PackageManager keeps the ColorOS package
  metadata; only the running process loads HOS4 code. This mirrors the earlier
  successful manual bind test.
- **v1.1 build:** `Sweetin-ColorOS17-IMS-Radio-HIDL-v1.1.zip`, sha256
  `2a5c24d885744cda5dc852c29af2609994a67bae5cccb6d498c25d08c1280a19`; not
  installed yet. `build.sh` now refuses a zip containing `system/`.
- **Separate baseline issue (not this module):** the current boot without the
  IMS module is logging an unrelated `vendor.atfwd` SIGSYS loop; init aborts
  about every 5 seconds while handling the failed service. This filled
  `/data/system/dropbox` with ~1000 `SYSTEM_TOMBSTONE` entries and produced
  `tombstone_*` files. The service is
  `vendor.atfwd /vendor/bin/ATFWD-daemon` at
  `/vendor/etc/init/hw/init.qcom.rc:896`; `persist.vendor.radio.atfwd.start=true`
  while `persist.radio.atfwd.start=false`. Candidate mitigations (not applied):
  set the vendor property false, or overlay the rc with `disabled`. This is
  separate from the IMS module; do not confuse it with the v1.0 OPPO-logo
  bootloop.
- **Next test (requires user approval):** install v1.1, then either run
  `service.sh` manually for a no-reboot bind or reboot after explicit approval;
  check the mount log and IMS state.

```bash
# no-reboot v1.1 test (after installing the zip, with user approval):
adb shell su -c 'sh /data/adb/modules_update/sweetin_coloros17_ims_radio_hidl/service.sh'
adb shell su -c 'cat /data/adb/sweetin_coloros17_ims_hidl.log'
adb shell su -c 'md5sum /system_ext/priv-app/ims/ims.apk /system_ext/lib64/libimsmedia_jni.so'
```

## Rollback

Disable/remove the module in KernelSU Next and reboot (with user approval). The
bind mounts are ephemeral; the ColorOS files on `system_ext` are unmodified. If
a bootloop occurs, delete `/data/adb/modules/sweetin_coloros17_ims_radio_hidl`
and `/data/adb/modules_update/sweetin_coloros17_ims_radio_hidl`, then reboot.
Never reinstall v1.0.
