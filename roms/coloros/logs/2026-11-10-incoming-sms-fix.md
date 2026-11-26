# Incoming SMS fix — v1.6 (resolved)

2026-11-10. supersedes logs/2026-11-09-incoming-sms-fix.md

## State
task: coloros17-incoming-sms
status: done (live-verified; module v1.6 built, not yet installed for persistence)
last_verified: three inbound SMS (Cc 06:52:13, Gg 06:57:03, Hgg 06:58:44 IST) in
  content://sms as type=1 from +917877772012, with `UNSOL_RESPONSE_NEW_SMS [PHONE0]`,
  `qcril_sms_process_event_report_ind ... transfer_route_mt_message.format 6`, and
  `GsmInboundSmsHandler[0] Delivering SMS to: com.android.mms`; Hgg arrived with
  IMS/VoLTE re-enabled on slot 0.
next_step: install Sweetin-ColorOS17-IMS-Radio-HIDL-v1.6.zip in KSU/KSU Next and
  reboot once to confirm the boot-time bind + qcrild restart path. Not released.

## Root cause

`QMI_WMS_EVENT_REPORT_IND` reached qcril, then
`qcril_qmi_nas_notify_mt_sms_ind_hdlr` read
`qcril_qmi_nas_get_atel_ui_status_from_cache()` = 0 (valid 1, value 0), took the
else branch `qcril_sms_update_mt_sms_power_opt_buffer()`, logged
`MT SMS ACK NEEDED Power Opt buffer ... length 1`, and 20 s later
`qcril_qmi_sms_reset_mt_sms_ack_needed_power_opt_buffer: Reset ... buffer`
discarded it. No `RIL_UNSOL_RESPONSE_NEW_SMS` was ever emitted, so the framework
never saw the message. The ColorOS framework never issues the Xiaomi OEM hook
`QCRIL_EVT_HOOK_SET_ATEL_UI_STATUS = 524314`, and on this port neither
`qcrilmsgtunnel` nor `vendor.qti.hardware.radio.qcrilhook` is registered, and
`ITelephony.invokeOemRilRequestRaw` is absent from framework.jar, so the hook
cannot be sent at all.

## Fix

Binary patch of `/vendor/lib64/libril-qc-hal-qmi.so`
(original md5 6d36cd466597247e4f700985c3db57b4, 35,147,408 B).

In `_Z36qcril_qmi_nas_notify_mt_sms_ind_hdlr...` at vaddr/file offset 0x111330c
the instruction `cbz w8, 0x1113320` (`a8 00 00 34`) was replaced with `nop`
(`1f 20 03 d5`), so `qcril_sms_process_event_report_ind()` always runs and the
cached ATEL UI status no longer gates delivery.

Patched md5 c41f504335c4640b253b49d167c9984e. Disassembly after patch:

```
1113300: bl  qcril_qmi_nas_get_atel_ui_status_from_cache@plt
1113308: ldurb w8, [x29, #-0xd]
111330c: nop
1113310: ldur x0, [x29, #-0x8]
1113314: ldur w1, [x29, #-0xc]
1113318: bl  qcril_sms_process_event_report_ind@plt
```

Live application (no reboot): staged the patched file in
`/data/local/tmp/libril-qc-hal-qmi.patched.so`, bind-mounted it over the vendor
path inside init's mount namespace (`nsenter -t 1 -m -- mount --bind ...`),
verified `md5sum` in that namespace, then `stop/start vendor.qcrild` and
`vendor.qcrild2`. Radio came back `LTE,LTE` / `LOADED,LOADED`.

## Timeline note

The user dialled `*121#` just before the first inbound SMS (06:52:13). The actual
trigger was the qcrild restart that loaded the patched library at 06:52; the
USSD was coincidental and is not required.

## Module

`fixes/ims-radio-hidl` v1.6 (versionCode 7) now ships
`module/files/libril-qc-hal-qmi.so`; `service.sh` binds it in the init mount
namespace before the IMS APK bind, restarts `vendor.qcrild`/`vendor.qcrild2`
after a successful bind, and re-applies the bind (plus restart) from the
watchdog if it is lost. build.sh enforces the patched md5.

Artifacts:
- Sweetin-ColorOS17-IMS-Radio-HIDL-v1.6.zip            sha256 ef283542883b35fe948c494d8c9d396e454847d5db03910decb52ef80846a028
- Sweetin-ColorOS17-IMS-Radio-HIDL-KSU-v1.6.zip        sha256 ef2835...46a028 (same bytes as above)
- Sweetin-ColorOS17-IMS-Radio-HIDL-recovery-v1.6.zip   sha256 e15f846db05ac0796647192eb61e7bbd83dc64d3ac3349859e76984e7040ef98

## Still open

- Boot-time path of v1.6 (install module, reboot, confirm bind + auto qcrild
  restart and an inbound SMS) — needs the user's approval to reboot.
- Do not release.

## Follow-up: inbound latency (v1.7)

Symptom after v1.6: inbound SMS worked but arrived 1-2 minutes late.

Evidence (qcril verbose capture, 07:01:34 and later):

```
07:01:34.006 qcril_sms_process_mt_gw_sms: Considering timeout for ack/nack for MT SMS, enabled 1, timer window 0
07:01:34.010 qcril_sms_mt_transaction_expired: current GW ack pending 1, needed 1
07:01:34.062 qcril_sms_request_sms_acknowledge: Unable to send ack; no messages to be acked.
```

No `QMI_WMS_SEND_ACK` was sent, so the SMSC retransmitted every 30-60 s
(`QMI_WMS_EVENT_REPORT_IND` repeated at 07:01:34, 07:02:05, 07:02:34, 07:03:38).
Inbox rows carried SC timestamps 1-2 minutes older than the delivery time.

Root cause: `persist.vendor.radio.mt_sms_ack` was non-empty (1). In
`qcril_qmi_sms_init` (file offset 0x1da50f0-0x1da5270) qcril does
`property_get(...) -> strtoul(...)`, stores the low byte as the ack timer window
(global 0x1f6f460) and sets the ack-timeout feature on (global 0x1f6f45c = 1).
A value of 1 means a 1 ms window; the timer expires before the framework's
`SMS_ACKNOWLEDGE` arrives (~50 ms), the pending ack entry is cleared, and the
later ACK is rejected. The library's own default string is empty (0x3d1f98 =
""), which leaves the feature off.

Fix: keep the property empty.

```
adb shell 'setprop persist.vendor.radio.mt_sms_ack ""'
# then restart vendor.qcrild / vendor.qcrild2 once
```

Verification (07:07:41 onwards):

```
qcril_sms_process_mt_gw_sms: Considering timeout for ack/nack for MT SMS, enabled 0, timer window 0
RILJ [UNSL]< UNSOL_RESPONSE_NEW_SMS [PHONE0]
qcril_sms_request_sms_acknowledge: (no error)
qcril_qmi_sms_command_cb: msg_id (0x37) QMI_WMS_SEND_ACK_REQ
qcril_ack_cb: QMI_WMS_SEND_ACK_RESP received transport error 0, qmi error 0
```

Latency: five inbound SMS at 07:07:58 (Jhh/Ok/Gggg/Hi/Yyt) have inbox `date`
equal to the arrival second, and the carrier SMS "ViCARE-S" arrived at
07:10:26.726 with SC timestamp 07:10:26.942 - sub-second delivery, no
retransmissions. PHONE1 (Vodafone) ACKs correctly as well.

Persistence: module v1.7 clears the property in post-fs-data.sh (before qcrild
starts) and service.sh re-clears it plus restarts qcrild if it ever reappears.

## Follow-up: USSD / MMI (*199#) (v1.8)

Symptom: `*199#` goes out over CS, no response reaches the dialer, and after
~30 s the call aborts with `SEND_USSD error 65 ABORTED` / "connection problem or
invalid MMI code".

Evidence (radio, 07:19 attempt):

```
SEND_USSD -> qcril_qmi_voice_process_orig_ussd_req (client_err 0, ril_err 0)
07:19:01.964 qcril_qmi_nas_notify_ussd_ind_hdlr: LOCK NAS_CACHE_LOCK
07:19:01.969 qcril_qmi_voice_update_ussd_power_opt_buffer: USSD Power Opt buffer length 3
07:19:01.969 qcril_qmi_nas_notify_ussd_ind_hdlr: UNLOCK NAS_CACHE_LOCK
```

Same gate as the MT-SMS bug: `qcril_qmi_nas_notify_ussd_ind_hdlr` branches on
`qcril_qmi_nas_get_atel_ui_status_from_cache()`; with the cache at 0 it parks the
indication in the USSD power-opt buffer instead of calling
`qcril_qmi_voice_ussd_ind_hdlr`, so no `UNSOL_ON_USSD` is emitted and the request
times out.

Patch: NOP the `cbz w8` at vaddr/file offset 0x1113198 (`a8 00 00 34` ->
`1f 20 03 d5`), same pattern as the SMS NOP at 0x111330c. Both patches are in the
same libril-qc-hal-qmi.so; patched md5 7cd2da83b8a24b4426079ce2eca728ad.

Deployment note: stacking a second bind over an already-bound file fails with
ENOENT on this kernel, so the sequence is: stop vendor.qcrild/qcrild2 ->
umount the old bind -> mount the new file -> start qcrild/qcrild2.

Verified 2026-11-10 10:56 (Vodafone IN, slot 0):

```
qcril_qmi_voice_ussd_ind_hdlr: utf8 data bytes ... ("MSISDN: 8104059812")
sendOnUssd -> [UNSL]< UNSOL_ON_USSD 1 [PHONE0]
GsmMmiCode: onUssdFinished: ussdMessage=MSISDN: 8104059812
```

The response reaches the framework immediately; no error 65, no 30 s timeout.
Note: at this point only the Vodafone SIM is inserted (Vi India reports
simSlotIndex=-1), and Vodafone answers `*199#` with the subscriber MSISDN, so the
interactive Vi menu itself could not be exercised in this session.

Module v1.8 ships the double-patched library (SMS + USSD) and both patches are
re-applied at boot by service.sh.
