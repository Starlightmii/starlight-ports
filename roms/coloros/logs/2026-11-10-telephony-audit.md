# Telephony audit — 2026-11-10 (sweetin, ColorOS 17 CP2A.260605.016)

Device: `dd89fda1`, uptime 21:43 at 11:10 IST. Single SIM inserted, PLMN
404-60 (Vi/Vodafone Idea), slot 0 LOADED, slot 1 ABSENT. Module on device was
still **v1.4** (`versionCode=5`), i.e. the RIL patch is currently a manual
runtime bind; v1.9 is the first module that ships it.

## 1. Calls — PASS (VoLTE MO verified live)

```
11:10:40.331 ImsPhoneCallTracker: [0] dial clirMode=0            <- IMS path, not CS
11:10:40.415 qcril_qmi_voice_process_dial_call_req: Starting MO ...
11:10:52.580 qcril_qmi_voice_send_current_ims_calls: callType VOICE, callDomain PS
11:10:52.600 PersistAtomsStorage: setup_duration_millis: 1090, setup_failed: false
```
`mCallState` 0 -> 2 -> 0 (test call to 121, ended by KEYCODE_ENDCALL).
`[1] notifyFeatureStateChanged, type=MMTEL, state=READY` (09:42:44, current).
Audio driver hook ran: `qcril_am_set_ims_call_audio_driver_by_call_state`.
Incoming call / ViLTE (video) not re-tested today (needs a second party); both
were verified in earlier sessions and nothing in today's change touches the
incoming path or the video profile.

## 2. SMS — PASS (from earlier today, same lib)

MT SMS: `qcril_qmi_nas_notify_mt_sms_ind_hdlr` forced into
`qcril_sms_process_event_report_ind` -> `UNSOL_RESPONSE_NEW_SMS` ->
`GsmInboundSmsHandler Delivering SMS to: com.android.mms`. ACK/No ack logic now
`enabled 0, timer window 0` -> `QMI_WMS_SEND_ACK_REQ` (0x37) -> response
`qmi error 0` within ~100 ms, SC timestamp == arrival.
MO SMS: `GsmSMSDispatcher isIms()=false` -> `RILJ SEND_SMS` -> `onSent,s=true`.
No SMS arrived during the audit window, so no new row was added today.

## 3. Tower signals — PASS (LTE, level 4)

```
gsm.network.type = LTE        gsm.operator.numeric = 40460
mVoiceRegState=IN_SERVICE     getRilVoiceRadioTechnology=14(LTE)
mLte: rssi=-71 rsrp=-97 rsrq=-7 rssnr=17 level=4
mChannelNumber=265 (FDD, EARFCN 265 -> LTE band 1)
CS availableServices=[VOICE,SMS,VIDEO]   PS availableServices=[DATA,MMS]
```
No 3G/2G fallback, no roaming (`roamingType=NOT_ROAMING`), VoPS=1,
EMC bearer=1.

## 4. Data/internet — NOT TESTABLE (no data plan)

Mobile data attaches and gets an address (`rmnet_data1 10.67.206.82/30`,
APN `www`), but ICMP/TCP fail — expected, the SIM has no recharge. With Wi-Fi
on the device registers IWLAN (`getRilDataRadioTechnology=18`) and reachability
is normal (`ping 8.8.8.8` 0% loss over wlan0). No defect assigned.

## 5. IMS registration — PASS

`dumpsys phone` -> ImsResolver: `MMTEL -> org.codeaurora.ims`, slot 0 READY,
EMERGENCY_MMTEL READY. `getImsRegistrationTechnology = 1` (LTE). MO call
carried on PS domain (VoLTE), as above.

## 6. Stability — PASS

`logcat -b all -d -t 20000 | grep -E "FATAL EXCEPTION|ANR in|Process: .*died"` ->
no matches (only the adbd line containing the grep pattern itself). qcrild has
two live processes (25759/25766), init-namespace bind still correct:
`nsenter -t 1 -m -- md5sum /vendor/lib64/libril-qc-hal-qmi.so` =
`7cd2da83b8a24b4426079ce2eca728ad`. Module watchdog last ran 2026-11-09 14:57
(boot) and the bind survived 21 h.

## Gap found

Installed module v1.4 does not contain `files/libril-qc-hal-qmi.so` and its
service.sh has no RIL bind, so the SMS/USSD patch is not boot-persistent today.
v1.9 (built, not released) ships the double-patched lib, the md5 guard, the
post-fs-data property rule, the zygote bind and the 15 s watchdog.

## Unified module v1.9 (prepared, staged, not released)

```
Sweetin-ColorOS17-IMS-Radio-HIDL-KSU-v1.9.zip       ac478a257987b2915ca68315e6c943978aeb6f0e7370e30632a60c0e66a687bf
Sweetin-ColorOS17-IMS-Radio-HIDL-v1.9.zip           (identical payload)
Sweetin-ColorOS17-IMS-Radio-HIDL-recovery-v1.9.zip  8a82e192389d00acd1cce953b6a5a1ddf095f82aee22b10df8757eabb6023b50
```
Zip contains `module.prop` (v1.9 / 10), `banner.png`, `post-fs-data.sh`,
`service.sh`, `files/ims.apk` (1297a69a), `files/libimsmedia_jni.so`
(39408902), `files/libril-qc-hal-qmi.so` (7cd2da83); no `system/` overlay.

Staged on device with `ksud module install` -> `/data/adb/modules_update/
sweetin_coloros17_ims_radio_hidl` (v1.9/10, all three md5s verified).
Takes effect on the next reboot; current runtime still uses the manual bind.

Released as GitHub release **ims-v1.9** on `release-showcase` (2026-11-10):
https://github.com/Starlightmii/starlight-ports/releases/tag/ims-v1.9
Assets: KSU zip, recovery zip, CHECKSUMS.sha256, README.md. Downloaded back
from the release and `sha256sum -c CHECKSUMS.sha256` -> both OK.

## Module self-containment check (2026-11-10, later)

Zip v1.9 contains `files/ims.apk` (1297a69a), `files/libimsmedia_jni.so`
(39408902) and `files/libril-qc-hal-qmi.so` (7cd2da83), plus `service.sh`
(`bae63dd2`) and `post-fs-data.sh` (`e4d48fbd`) that bind all three at boot and
run a 15 s watchdog. Found the **active** module dir still held v1.4 scripts and
no RIL lib (only `module.prop` had been bumped); copied the v1.9 scripts and
`libril-qc-hal-qmi.so` from `/data/adb/modules_update` into
`/data/adb/modules/sweetin_coloros17_ims_radio_hidl`, so both dirs now match the
zip byte-for-byte.

Live re-test after `stop/start vendor.qcrild`:
```
qcril_qmi_voice_ussd_ind_hdlr: utf8 data bytes ... ("...More...")
[UNSL]< UNSOL_ON_USSD 1 [PHONE0]
GsmMmiCode: onUssdFinished: ussdMessage=MSISDN: 7877772012
```
Signal at the same time: `mLte rsrp=-95 rsrq=-9 rssnr=12 level=4`,
`getRilVoiceRadioTechnology=14(LTE)`, EARFCN 3678, `availableServices`
`[VOICE,SMS,VIDEO]` / `[DATA,MMS]`.

Note: the earlier USSD errors in this session were a stuck modem session
(qmi_error 97 / ril_err 65 after a *121# attempt that the network never
answered); a qcrild restart cleared it and *199# returned its response.

## v1.9.1 — fresh-install failure root cause

Second user installed the same KSU v1.9 zip and nothing worked. The zip itself
is complete (hybrid APK 1297a69a, libimsmedia_jni 39408902, RIL 7cd2da83), so
the gap was in the boot script, not the payload:

```
14:11:18 service: selected zygote=20918
957 app=14656
14:11:18 service: APK bind failed; original package left in place
```

`find_zygote` matched `/proc/<ppid>/comm`, but the zygotes rename that thread to
`main`, so the parent never matched and the fallback echoed **both** pids
(`pidof zygote64` then `pidof zygote`). `Z="20918\n957"` makes
`nsenter -t "$Z" -m` fail, so the APK/lib bind is lost and IMS never starts.
On the author's phone a manual bind was already present, which masked it.

v1.9.1 fixes:
- `find_zygote` matches `/proc/<pid>/cmdline` (`zygote64`/`zygote`), returns a
  single pid, and only falls back when nothing was found.
- `do_bind` rejects a non-numeric `$Z`, retries a failed bind once and logs the
  mount error.
- stock-md5 guards: refuses to bind when `ims.apk` (6a104aa9), `libimsmedia_jni.so`
  (737fe392) or `libril-qc-hal-qmi.so` (6d36cd46) is not the build the patch was
  made from.

Verification on the original device after `ksud module install` + running the
new `service.sh`:

```
14:22:32 service: qcril lib already bound; no restart needed
14:22:32 service: selected zygote=20918 app=17259
14:22:33 service: bound hybrid APK + patched lib in zygote namespace (Z=20918)
14:22:35 service: restart requested; com.qti.phone pid=19694
```
`dumpsys phone` -> `isImsRegistered = true`, `MMTEL READY (subId 1)`; MO call
connects (`mCallState=2`); self-SMS shows `Sent` and the echo arrives back
(`You said, starlight audit` + `... said, starlight audit`); USSD `*199#`
returns `UNSOL_ON_USSD 1` -> `onUssdFinished`; LTE level 4.

Artifacts: `…-KSU-v1.9.1.zip` `59ff707f…`, `…-recovery-v1.9.1.zip` `ac562dac…`.
Not released.
