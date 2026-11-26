# Starlight ColorOS 17 — IMS / Radio / SMS / USSD Unified Fix (v1.9)

**Module:** Sweetin ColorOS 17 IMS/VoLTE Fix (v1.9, versionCode 10)
**Status:** Working — calls, SMS (in+out), USSD, tower signals all verified
**Device:** Redmi Note 10 Pro Max (sweetin / M2101K6I), ColorOS 17 Starlight (CP2A.260605.016)
**Date:** 2026-11-10

## Problem
ColorOS 17's org.codeaurora.ims is AIDL-only; sweetin vendor exposes only HIDL IMS radio (imsradio0/1).
Result: IMS never registered, VoLTE calls failed, SMS over IMS broken, USSD menus broken.

## Fix approach (hybrid HIDL-capable IMS)
- Hybrid APK: HOS4 A17 classes.dex (HIDL fallback) + ColorOS classes2.dex (ImsApp glue) + HIDL manager/base dexes (classes3/4) + TelephonyBaseUtilsStub shim (classes5)
- PackageManager keeps ColorOS signature/shared UID; zygote64 sees the HIDL-capable implementation
- Bind-mounts APK + patched libimsmedia_jni.so inside the zygote64 namespace after boot (ephemeral, reversible)

## Binary patches
| Lib | Offset | Original | Patched | Effect |
|---|---|---|---|---|
| libril-qc-hal-qmi.so | 0x111330c | a8 00 00 34 | 1f 20 03 d5 | NOPs MT-SMS ATEL-cache gate → UNSOL_RESPONSE_NEW_SMS fires |
| libril-qc-hal-qmi.so | 0x1113198 | a8 00 00 34 | 1f 20 03 d5 | NOPs USSD ATEL-cache gate → UNSOL_ON_USSD fires |
| libimsmedia_jni.so | (patched HOS4) | - | - | VoLTE media JNI |

## Props
- persist.vendor.radio.mt_sms_ack = '' (empty = feature off; prevents 1ms ack timer → sub-second delivery)
- wifi_calling_mode = 0 (force LTE, avoid IWLAN flapping)
- ro.adb.secure handled post-boot (set after boot_completed to avoid OplusEngineer HAL hang)

## Module (v1.9, versionCode 10)
- post-fs-data.sh: clears mt_sms_ack before framework start
- service.sh: stages + md5-verifies all 3 libs, binds RIL lib in init ns, binds APK+IMS lib in zygote ns, 15s watchdog
- No system/ overlay (pure runtime binds, clean uninstall)

## Verified
- Calls: VoLTE MO, callType VOICE/callDomain PS, setup 1.09s, MMTEL READY
- SMS in/out: UNSOL_RESPONSE_NEW_SMS -> GsmInboundSmsHandler delivering; ACK <100ms; outgoing onSent=true
- USSD: *121#, *199#, *123# all work (interactive menu opens, no error 65)
- Tower: LTE, RSRP -95dBm, level 4, band 1, 404-60 Vi India, no fallback/roaming
- Stability: no FATAL/ANR; init-namespace bind survived 21h+

## Artifacts
- Sweetin-ColorOS17-IMS-Radio-HIDL-KSU-v1.9.zip (sha256: ac478a257987b2915ca68315e6c943978aeb6f0e7370e30632a60c0e66a687bf)
- Sweetin-ColorOS17-IMS-Radio-HIDL-recovery-v1.9.zip (sha256: 8a82e192389d00acd1cce953b6a5a1ddf095f82aee22b10df8757eabb6023b50)

## GitHub Release
- Tag: ims-v1.9 (Latest) — https://github.com/Starlightmii/starlight-ports/releases/tag/ims-v1.9
- Assets: KSU zip, recovery zip, CHECKSUMS.sha256, README.md

## Known limitations
- HIDL 1.7+ unavailable on this vendor; HIDL fallback tops at V16
- Incoming calls + ViLTE not re-tested today (need 2nd party)
- Reboot persistence built but not yet exercised (boot path untested)
- PackageManager reports ColorOS package version/signature (intentional)

## Rollback
- Disable/remove module in KSU + reboot; bind mounts are ephemeral; original ColorOS files untouched
- Never reinstall v1.0
