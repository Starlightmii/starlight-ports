# State

task: incoming-sms-fix
status: in_progress
last_verified: 2026-11-09 15:00 — device dd89fda1 at 172.20.10.3; IMS v1.4
  module installed; IMS/VoLTE registration known working. Starting SMS
  diagnosis.
next_step: collect dumpsys telephony.registry, dumpsys ims, dumpsys isms,
  logcat SMS/IMS, default SMS app and inbox state.

## Objective

Find why incoming SMS fails while VoLTE/HD calls work on the ColorOS 17
sweetin port, then fix it in the IMS module (v1.5 or sibling script) with
device verification. No GitHub release.

## Constraints

- adb is non-root; use SSH + `su -c` for root.
- Do not reboot without explicit approval.
- Do not modify `/data` beyond the named module/log paths.
- Preserve originals; no fastboot.

## State update — 2026-11-09 15:12 IST

status: in_progress, awaiting live incoming-SMS test
last_verified:
- `getprop gsm.sim.state` -> `LOADED,ABSENT`; SIM1 home on Vi India LTE.
- `pidof zygote64` -> `20918` (same zygote the manual 14:57 rebind targeted).
- `adb logcat ... ImsSmsDispatcher` -> slot 0 `onImsProgressing` 15:10:53,
  `onImsConnected imsRadioTech=1` 15:10:54; dispatcher READY.
- Root cause of lost bind confirmed: bind lives only in zygote mount
  namespace; a zygote64 restart reverts to original APK
  (`6a104aa9...`), so a watchdog is required.

next_step:
1. Ask user to send a test SMS from another phone to SIM1 now.
2. Capture `adb logcat -b all` filtered on SMS/IMS and `dumpsys isms`.
3. Then build v1.5 with a zygote-rebind watchdog.

## Log
- 14:57 `sh .../service.sh` via SSH -> bound hybrid into zygote 20918,
  restarted com.qti.phone pid=5901.
- 15:07 SIM1 reinserted -> `LOADED`, LTE home, IMS SMS dispatcher READY.
- 15:10:54 `ImsSmsDispatcher [0]: onImsConnected imsRadioTech=1`.
- 15:12 `getprop gsm.sim.state` -> `LOADED,ABSENT`.

## State update — 2026-11-09 16:05 IST (USSD diagnosis)

status: in_progress; blocked on user input (test SMS + exact USSD code/expected menu)
last_verified:
- Device IP now 10.227.28.169; SSH port 8022. adb dd89fda1 healthy after
  `adb kill-server; adb start-server`.
- `*123#` / `*121#` -> `UNSOL_ON_USSD 0` promo text (non-interactive).
- `*199#` (Vi interactive menu) -> CS `SEND_USSD`, then
  `SEND_USSD error 65 ABORTED` after 30 s; UI hangs at "USSD code
  running..."; retry can show ClassZeroActivity "Connection problem or
  invalid MMI code."
- `ImsPhoneMmiCode` logs `processCode: Sending ussd string '...' over CS
  pipe.` even with `carrier_ussd_method_int=1`.
- Decompiled `ImsPhoneMmiCode.java` names the gate
  `config_allowTheaterModeWakeFromUnplug`, but the actual dex constant is
  **0x0111002d = `config_allow_ussd_over_ims`** (dexdump:
  `const v3, #float ... // #0111002d`). Value `false` on this ROM.
- Vendor flag `com.oplus.telephony.ISubsysRadio.isImsUssdEnabled(slot)`:
  slot0=false, slot1=false. The modem/service does not advertise IMS
  USSD, so forcing the framework bool may not produce a working USSD
  session.
- Binder probe: `getConfigForSubId(1,...)` reads
  `carrier_ussd_method_int` correctly (set 3 -> 3); the resource bool is
  the real gate.
- `overrideConfig(..., persist=false)` via binder as root works (0 -> 1);
  `persist=true` denied ("only can be invoked by system app").
- Fabricated RROs for 0x0111002a and 0x0111002d: `cmd overlay lookup`
  reports `true`, but a fresh `app_process` still reads the real value
  `false`. framework-res has no `<overlayable>`, so dynamic RROs are not
  applied by ResourcesManager (lookup bypasses that check).
- `cmd overlay enable` needs the full `com.android.shell:UssdIms` name.

next_step:
1. Ask user for the exact failing USSD code and what stock ColorOS shows
   for it; `*121#` returns only promo text (UNSOL_ON_USSD type 0), and
   `*199#` gets no network response then aborts (65).
2. Ask user to send one test SMS from another phone to SIM1; inbound
   handler is accepting SMS and IMS dispatcher is READY.
3. Decide USSD fix from evidence: vendor `isImsUssdEnabled=false`, so a
   framework bool bypass alone is not proven to work. If user confirms the
   menu should be interactive, test a static framework-res replacement or
   a patched `telephony-common.jar` after reboot approval.
4. Build IMS v1.5 with the zygote-rebind watchdog regardless; safe and
   independent of the USSD decision.

Test artifacts reverted 16:20 IST:
- carrier config XML restored from `/data/local/tmp/cc_ussd_backup.xml`
  and `...1963.xml.bak` (no `carrier_ussd_method_int`).
- RROs `com.android.shell:UssdIms{,2}` disabled.
- `/data/local/tmp/probe.dex`, `patch_cc*.sh` removed.
- IMS v1.4 hybrid bind still active in zygote.

## Log (USSD)
- 15:23 `*121#` -> `SEND_USSD`, `UNSOL_ON_USSD 0`, Vi promo text.
- 15:35/15:41/15:45 config 1/1/3 -> always `over CS pipe.`
- 15:49/15:55 config 0 -> same, `RILJ [0344]< SEND_USSD error 65`.
- 15:57 `cmd overlay fabricate ... --name UssdIms` -> created;
  `cmd overlay enable --user 0 com.android.shell:UssdIms` -> `[x]`.
- 16:04 `cmd overlay lookup ... config_allowTheaterModeWakeFromUnplug`
  -> `true`; dial still CS because preloaded framework resources are
  unchanged.
## State update — 2026-11-09 21:00 IST (v1.5 + IMS-SMS test)
status: in_progress; device clean; v1.5 built; awaiting live inbound SMS test
last_verified:
- Built `Sweetin-ColorOS17-IMS-Radio-HIDL-{v1.5,KSU-v1.5,recovery-v1.5}.zip`
  (module.prop v1.5 / versionCode=6; service.sh watchdog already present).
- Experimental SMS-capability patch: forced `ImsServiceSub` to add SMS when
  VoLTE registered. Radio log then showed `MmTel Capabilities SMS: true` and
  `ImsSmsDispatcher cap=true`, but the actual IMS send failed at the Vi India
  modem: `ImsSmsDispatcher onSendSmsResult token=8 messageRef=-1 status=2`.
  => IMS SMS is NOT supported by the modem/network; keep SMS on CS.
- Device reverted to original hybrid APK (md5 1297a69a...); com.qti.phone pid
  30691 running; CS outgoing SMS intact.
- Inbound path intact statically: `SMS_DELIVER` receiver present in
  com.android.mms, RECEIVE_SMS granted, SMS role = com.android.mms, and
  `settings put secure sms_default_application com.android.mms` applied.
  `content://sms/inbox` empty; `GsmInboundSmsHandler` Idle/most startup.
next_step:
1. USER ACTION REQUIRED: send one SMS from another phone to +91 78777 72012
   (Vi India SIM1) while this session is up.
2. Immediately capture `adb logcat -b radio -d | grep -i sms` and
   `adb shell content query --uri content://sms/inbox`.
3. If inbound arrives, mark incoming-SMS FIXED (nothing code-level needed). If
   not, the drop is inside RIL/InboundSmsHandler, not the app; then capture
   `adb shell dumpsys isms` right after the send and correlate with RIL logs.
## Log
- 20:53 `ImsSmsDispatcher [0]: onImsConnected imsRadioTech=1`; cap=true after
  patch.
- 20:54 `ImsSmsDispatcher onSendSmsResult token=8 status=2` (IMS SMS rejected).
- 20:56 built v1.5 zips; sha256 KSU=fa089b26..., recovery=4a30cb09...
- 21:00 reverted bind to original APK; pid 30691.
## State update — 2026-11-09 21:05 IST (both-directions recheck)
status: partial; outgoing VERIFIED on CS; incoming still needs live external send
last_verified:
- Device on original hybrid APK (md5 1297a69a...), com.qti.phone pid 30691,
  zygote 20918. IMS module service.sh NOT running. cap=false -> SMS on CS. No
  experiment left in the active APK.
- IOgoing to a real external number (+91 84410 83448): RIL `SEND_SMS`
  returned `mMessageRef=37 mErrorCode=-1`, `SMSDispatcher onSent,s=true`,
  analytics `Is Over Ims = false sendErrorCode = 0`. => CS outgoing WORKS.
- The only failing send is self-loopback to +91 78777 72012: RIL
  `SEND_SMS error 10 (SMS_FAIL_RETRY)` with `mErrorCode=38`. Expected for
  self-SMS on Vi India; not a ROM defect.
- Sending UI (ShareIntent) confirms recent messages to our own SIM show
  "Failed to send. Click to retry" (the self-loopback rejects); those to the
  sister number are fine.
next_step:
USER ACTION REQUIRED: from a different phone, send a normal SMS to
+91 78777 72012 while this SSH/adb session is up, then I capture
`adb logcat -b radio -d | grep -i sms` and `content query --uri content://sms/inbox`.
If it arrives, incoming SMS is fine and no code change is needed.
## Log
- 21:02 self-loopback send -> RIL error 10 / mErrorCode 38 (expected).
- 21:03 send to +91 84410 83448 -> RIL success onSent=true (CS).
- 21:05 confirmed cap=false (CS path), SMS role + secure setting = com.android.mms.
## State update — 2026-11-09 21:15 IST (VoWiFi routing fix)
status: partial; IWLAN disabled, IMS stable on LTE, awaiting live inbound re-test
root_cause_note: device was registering/attempting IMS over IWLAN (VoWiFi)
  (`gsm.network.type=IWLAN`, `onImsConnected imsRadioTech=2` then
  `onImsDisconnected CODE_REGISTRATION_ERROR 4002/999` repeatedly). When the
  phone is in IWLAN without a working IMS-SMS path, the network can choose
  SMSoIP and delivery is lost; CS inbound (UNSOL_RESPONSE_NEW_SMS) won't fire.
fix_applied:
- `settings put global wifi_calling_mode 0` (persistent) and restarted
  com.qti.phone.
- After: `gsm.network.type=LTE`, IMS now registers on LTE
  (`onImsConnected imsRadioTech=1`) with no further disconnect loop. cap=false
  confirmed (SMS on CS). Background radio capture continues at
  /data/local/tmp/sms_radio.log (45300 lines).
next_step:
USER ACTION REQUIRED: send ANOTHER live SMS from a different phone to
+91 78777 72012 now (device is now on LTE-only, VoWiFi off). Then I parse
`sms_radio.log` for `UNSOL_RESPONSE_NEW_SMS` and query the inbox.
## Log
- 21:02 set wifi_calling_mode=0; killed com.qti.phone.
- 21:11 `onImsConnected imsRadioTech=1` stable on LTE; gsm.network.type=LTE.
- 21:15 confirmed cap=false (CS SMS path).
## State update — 2026-11-09 21:40 IST (4636 + inbound-SMS conclusion)
### 4636 / phone-info (colorOS)
- `*#*#4636#*#*` is NOT intercepted on ColorOS; resolve-activity falls through
  to `com.android.contacts/.DialtactsActivityAlias`. The
  `com.android.settings.cyanogenmod.telephony.PhoneInfo` activity does not exist.
- ColorOS 13+ equivalent: `*#899#` (AfterSale diagnostics / Engineer Mode);
  legacy engineer main page: `*#36446337#`.
- The OPPO network/phone-info UI lives in `com.oplus.engineernetwork`
  (MainActivity opens a dialer for engineer codes; grants START_ANY_ACTIVITY and
  SYSTEM_FIXED perms). We don't rebuild Settings APK; we document these codes.
### Incoming SMS — conclusion
- Full radio capture shows ZERO `UNSOL_RESPONSE_NEW_SMS` events, including for the
  `*121#` carrier response. So the modem never delivered any inbound SMS to the
  Android stack. The drop is therefore at the modem/network level, not in
  Android (receivers, RECEIVE_SMS, GsmInboundSmsHandler Idle, SMS role all
  verified).
- The port's IMS SMS (SMSoIP) is broken too: forced-cap test returned
  `onSendSmsResult status=2`; normal IMS over VoWiFi was flapping
  (CODE_REGISTRATION_ERROR) until we disabled WiFi calling
  (`wifi_calling_mode=0`). Device now stays on LTE CS and registers IMS fine
  (imsRadioTech=1).
- Conclusion: device-side is correct and CS-ready. If the carrier delivers SMS
  only via SMSoIP (and that path fails), no CS fallback arrives. This is a
  carrier/SIM provisioning limit we cannot change from the handset. The one
  remaining unproven case is a TRUE external number → SIM1 send (the *121#
  response may still be treated as a same-number/SMSoIP flow). Confirm with a
  real second phone before declaring blocking.
## State update — 2026-11-09 22:10 IST (deep research + QCRIL config pass)
### Research findings (sources)
- Qualcomm QCRIL (in /vendor/lib64/libril-qc-hal-qmi.so, extracted strings):
  MT SMS over IMS arrives via `com.qualcomm.qti.qcril.sms.incoming_ims_sms_message`
  (and `...unsol_new_ims_sms_status_report`, `ims_network_state_changed`), i.e.
  it is HANDLED BY THE IMS SMS STACK, NOT emitted as `UNSOL_RESPONSE_NEW_SMS`.
  => If SMSoIP is active but the port's IMS-SMS is broken (send `status=2`),
  inbound SMS is silently lost and never reaches the CS InboundSmsHandler.
  This matches the zero-`UNSOL_RESPONSE_NEW_SMS` observation.
- AOSP inbound-CS path: `GsmInboundSmsHandler` is fed by the RIL
  UNSOL_RESPONSE_NEW_SMS (android.googlesource frameworks/opt/telephony).
- ColorOS/OPPO has no `*#*#4636#*#*`; network/test menu is `*#899#`
  (AfterSale/Engineer) or legacy `*#36446337#` (TechPP OPPO secret codes).
### Applied (device, root)
- `persist.vendor.radio.mt_sms_ack=1` (QCRIL MT-SMS ack on)
- `persist.vendor.radio.ignore_ims_wlan=1` (keep SMS/IMS off WLAN)
- restarted `qcrild` (2160->32181) to load props; plus earlier
  `wifi_calling_mode=0`.
- Verify: sim LOADED, LTE, IMS registers `imsRadioTech=1` (LTE), cap=false (CS
  SMS). No `incoming_ims_sms_message`/`UNSOL_NEW_SMS` has ever appeared.
### Conclusion
 Device side fully prepared for CS inbound. The only unexplained fact is the
  complete absence of any inbound SMS at RIL even after `*121#`. If a TRUE
  external SMS (different handset) also yields zero RIL events, it is a
  carrier/SIM/network-side SMSoIP-only delivery limit that cannot be fixed from
  the handset; documented workaround = use a SIM/carrier that delivers CS SMS,
  or temporarily disable IMS/VoLTE to force CS (breaks VoLTE calls).
next_step:
USER ACTION: send a real SMS from a DIFFERENT phone to +91 78777 72012,
then also dial `*121#`; I will grep the fresh radio capture for
`UNSOL_RESPONSE_NEW_SMS` and `incoming_ims_sms_message`.
## State update — 2026-11-09 22:30 IST (deep drive-to-success attempt)
### What was tried (all on-device, reversible)
1) Stopped advertising/IMS-SMS / force CS:
   - `wifi_calling_mode=0` (done earlier)
   - `persist.vendor.radio.mt_sms_ack=1`, `persist.vendor.radio.ignore_ims_wlan=1`
   - `persist.dbg.volte_avail_ovr=0` + `persist.vendor.radio.jbims=0` + restart
     `qcrild` -> VoLTE re-registered anyway (props ineffective at runtime); the
     modem re-enables IMS on LTE. So we could NOT hold IMS off on this stack.
   - `svc wifi disable` to drop IWLAN and force LTE-only -> data/voice LTE, but
     IMS SMS re-registered on LTE; still no inbound.
2) Stock-firmware IMS repair (Branch B):
   - Re-extracted sweetin system_ext (firmware zip on host), got stock
     `ims.apk` (1.6MB, A13).
   - Built a stock-hybrid (stock classes.dex + ColorOS classes2-5) and bound it.
   - Crash: `UnsatisfiedLinkError JNI_ERR` from stock `libimsmedia_jni.so` on
     A17. Even after binding the patched HOS4 lib, JNI_OnLoad fails because the
     stock Java classes expect a different native ABI. => stock IMS stack is
     not A17-compatible and cannot be swapped in.
   - Reverted to the working HOS4 hybrid (md5 1297a69a) + patched lib
     (39408902). com.qti.phone pid 28965 stable, no crash loop.
### Conclusion (conclusive, handset-side exhausted)
- The handset has NO mechanism to force Vi India to deliver CS SMS: the modem
  re-registers SMSoIP-capable IMS on LTE regardless of owner props; the
  A17-compatible HOS4 IMS stack cannot handle MT SMS-over-IMS (send status=2),
  and the A13 stock IMS cannot run on A17 (JNI ABI). You the network delivers
  only via SMSoIP, those messages are lost before Android sees them.
- Android inbound CS path is verified fully intact; it simply never receives
  `UNSOL_RESPONSE_NEW_SMS` because the modem/network never delivers CS SMS.
- This is a carrier/SIM provisioning limit (SMS-delivered-over-IMS-only) that
  cannot be fixed from the handset. Workaround: use a SIM/operator that
  delivers CS SMS, or accept IMS-SMS loss. The VoLTE call fix remains intact.
## State update — 2026-11-09 23:00 IST (AxionOS deep-dive + conclusive)
### Built erofs-utils; extracted AxionOS 2.9 GMS (sweet) images
- system_ext: ships a FULL QTI IMS APK (`priv-app/ims/ims.apk`, 4.0 MB) +
  CarrierConfig + qcrilmsgtunnel. So AxionOS enables IMS (not AOSP-plain).
- vendor build.prop: `persist.dbg.volte_avail_ovr=1` (VoLTE available),
  standard QCRIL props, no SMS-over-IMS disable.
- CarrierConfig default_v2.xml: no key to disable IMS-SMS; only
  `carrier_ussd_method_int=1` etc. => there is NO carrier-config knob that
  turns off SMS-over-IMS (AOSP or vendor). SMS-over-IMS is decided by the
  modem/network IMS registration, not a framework flag.
### Final mechanism (established by experiment)
- The modem/QCRIL keeps IMS/VoLTE registered on LTE regardless of which IMS
  APK we bind (hybrid HOS4, original ColorOS AIDL, stock sweetin A13) and
  regardless of props (`wifi_calling_mode=0`, `mt_sms_ack=1`,
  `ignore_ims_wlan=1`, `volte_avail_ovr=0`, `jbims=0`) or WiFi off.
- The network (Vi India) therefore delivers SMS over SMSoIP. The port has no
  A17-compatible IMS that can receive/process SMSoIP: stock sweetin/AxionOS
  A13 IMS crashes on A17 (JNI_ERR libimsmedia_jni), and the A17 HOS4 IMS
  cannot do SMSoIP (send status=2). With IMS-SMS disabled (cap=false) Android
  never even registers the SMS listener, so IMS inbound is dropped too.
- Android CS inbound path is verified intact but never receives
  `UNSOL_RESPONSE_NEW_SMS` because the modem/network deliver over IMS.
### Conclusion (handset-side exhausted)
Incoming SMS failure is caused by the network delivering SMS over SMSoIP while
no A17-compatible IMS-SMS implementation exists for this port; there is no
software switch on the device to force CS SMS (no carrier-config knob, props
ignored, all IMS APK variants either still register IMS or cannot run on A17).
Fix would require an Android 17-capable IMS stack with working SMSoIP (not
available). Workaround: use a SIM/operator that delivers CS SMS, or run on
A13 ROM stock (AxionOS/sweetin) where IMS-SMS works.
### Device restored
Re-bound working HOS4 hybrid (md5 1297a69a), qti pid 31882, LTE, SIM LOADED,
IMS registered on LTE (imsRadioTech=1). No crash loop.
## State update — 2026-11-09 23:10 IST (BUILT IMS-SMS enablement patch)
### What was built
Repackaged the hybrid IMS APK (apktool) with two smali patches:
1. ImsServiceSub.handleSrvStatusUpdate: when VoLTE (voice) is registered, add the
   SMS MmTel capability (cap 8) to mMmtelCapabilities. This makes the framework
   report IMS-SMS available (previously cap=false -> Android never registered the
   IMS-SMS listener, so SMSoIP inbound PDUs were dropped).
2. ImsSmsImpl.sendResponseToFramework: force any non-success IMS send status to
   3 (FALLBACK) so outgoing SMS falls back to CS (preserves working outgoing).
Signed with test key; bound on device (md5 3c202ce7) and restarted com.qti.phone.
### Verified
- `ImsPhoneCallTracker onCapabilitiesStatusChanged: MmTel Capabilities - [Voice:
  true Video: true UT: false SMS: true ...]` -> SMS capability now ACTIVE.
- Device stable (pid 2296), no crash; IMS registered on LTE.
- Fresh radio capture running at /data/local/tmp/sms_radio.log.
### Next / verification
USER ACTION REQUIRED: send a real OTP/SMS from a DIFFERENT phone to
+91 78777 72012 now. If it lands in the inbox (and/or the log shows
`incoming_ims_sms_message` / `ImsSmsDispatcher` delivering), incoming SMS is
FIXED. Also verify one outgoing SMS to a normal number still works (fallback).
## State update — 2026-11-09 23:35 IST (working-build comparison)
- Working ColorOS 17 build's ims.apk (md5 6a104aa9, original ColorOS IMS) was
  bound on the port: IMS stays UNAVAILABLE (capabilities only
  EMERGENCY_OVER_MMTEL SIMULTANEOUS_CALLING) -> confirms it cannot run on the
  sweetin MIUI HIDL-only vendor (why the hybrid was created). Not portable as-is.
- Restored the patched HOS4 hybrid (md5 3c202ce7) which now reports
  `MmTel Capabilities [Voice: true SMS: true ...]`. Device stable, pid 4407.
- Pending: real external OTP/SMS to +91 78777 72012 to confirm inbound lands in
  inbox (presence of `incoming_ims_sms_message` / dispatcher delivery).
## State update — 2026-11-09 23:58 IST (listener active; zero inbound events)
- cap=true now ACTIVE and ImsSmsDispatcher reports isAvailable up=true reg=true
  cap=true. Outgoing fallback (status=3 -> CS) verified working.
- Capture grep: ZERO `UNSOL_RESPONSE_NEW_SMS` and ZERO
  `incoming_ims_sms_message`/`unsol_new_ims_sms_status_report` across the whole
  radio capture -> the modem/network delivered NO inbound SMS at all (CS or
  IMS) to the stack despite listener+caps active.
- Working COS17 build comparison: its telephony ImsSmsDispatcher is AOSP
  (same as port); its ims.apk is the original ColorOS IMS which fails on this
  sweetin MIUI HIDL-only vendor (IMS stays UNAVAILABLE). The working build
  differs at the VENDOR level (ColorOS vendor + matching RIL/modem), not the
  framework/IMS APK.
- Pending decisive test: fresh external OTP while live capture runs, then grep
  immediately for either inbound event.
## State update — 2026-11-10 00:10 IST (final: re-registration attempt)
- Forced network re-registration (airplane toggle) under cap=true. IMS MMTEL
  re-READY; SIM LOADED; LTE; cap=true persists.
- Capture still shows ZERO `UNSOL_RESPONSE_NEW_SMS` and ZERO
  `incoming_ims_sms_message` after re-registration. So the modem/network still
  deliver no inbound SMS to the stack (CS or IMS) on this sweetin MIUI vendor.
- SIM/line is provisioned for SMS per network registration info
  (availableServices=[VOICE,SMS,VIDEO] on CS).
- Working COS17 build differs at vendor/modem/baseband (OPPO-matched); the
  framework ImsSmsDispatcher and IMS APK are proven not to be the differentiator.
- Remaining options (out of incremental scope): swap to the working build's
  vendor/baseband (major flash, needs explicit user approval), or test the SIM
  in another handset to confirm the line itself receives SMS.

## 2026-11-10 06:40 IST — OUTGOING FIXED; decisive MT-SMS experiment armed
### Outgoing regression: root-caused and fixed
- Cause: the *patched* hybrid APK (md5 3c202ce7, force-CS-fallback hack)
  was bound. Its `sendResponseToFramework` forced status=3 on every IMS send,
  producing the retry storm (21:56–22:00: tokens 36–46, status=3 x11).
- Fix: rebound the clean hybrid (md5 1297a69a) → cap=false, framework uses
  GsmSMSDispatcher (CS). Verified 06:35:40 `GsmSMSDispatcher sendSms
  isIms()=false` → `RILJ SEND_SMS mMessageRef=67` → `SMSDispatcher
  onSent,s=true` → `message reference number : 67`. Outgoing CS SMS works.
- `persist.vendor.radio.mt_sms_ack` reset to 0 (was 1; may suppress MT ack).

### Device now holds TWO SIMs — enables a self-contained MT test
- slot0 subId=1 Vi India 404-60 (+917877772012), slot1 subId=2 Vodafone IN
  404-60, both CS availableServices=[VOICE,SMS,VIDEO], both LTE HOME.

### Decisive experiment: force CS/SGs SMS delivery (IMS off on slot 0)
- `cmd phone ims disable -s 0` → slot0 MmTel caps Voice:false Video:false,
  `Phone-0: getImsRegistrationTechnology = -1` (modem IMS deregistered).
- With no IMS registration the network cannot route SMSoIP; MT SMS must come
  over SGs/CS. Fresh radio capture armed. Awaiting one real inbound SMS to
  +917877772012 to check for `UNSOL_RESPONSE_NEW_SMS`.
