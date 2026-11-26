# IMS/VoLTE fix — hybrid HIDL-capable IMS APK

**Status:** IMS/VoLTE registration and HD icon verified live on both SIMs;
incoming calls and the KSU Next Starlight banner confirmed by the user
(2026-10-28). Registration also verified on the X9U ColorOS 17 DSU on
2026-10-30. v1.5 adds a zygote-rebind watchdog. SMS-over-IMS was tested:
advertising the SMS capability makes ImsSmsDispatcher report cap=true but the
Vi India modem rejects the IMS send (SmsSendResult status=2), so SMS stays on CS
(outgoing works). v1.6 fixes **inbound** SMS: the retained MIUI vendor qcril
buffered every MT SMS in its "ACK NEEDED power opt" buffer because the ColorOS
framework never sends the Xiaomi OEM hook that sets ATEL UI status, and the 20 s
timer then discarded the message. The module now binds a patched
`libril-qc-hal-qmi.so` whose `qcril_qmi_nas_notify_mt_sms_ind_hdlr` no longer
branches on that cached UI status, so MT SMS is delivered to ATEL. Live-verified:
three inbound SMS (Cc/Gg/Hgg, +917877772012) landed in the inbox as type=1 with
`UNSOL_RESPONSE_NEW_SMS` and `GsmInboundSmsHandler[0] Delivering SMS to:
com.android.mms`, including with IMS/VoLTE re-enabled on slot 0. v1.7 fixes the
inbound *latency*: a non-empty `persist.vendor.radio.mt_sms_ack` made qcril arm a
0 ms ack/nack timer for every MT SMS, expire it before the framework answered,
and refuse the ACK ("Unable to send ack; no messages to be acked"), so no
`QMI_WMS_SEND_ACK` ever reached the network and the SMSC retransmitted every
30-60 s (messages landed 1-2 minutes late). Keeping the property empty (the
library's own default) restores the ACK in ~100 ms; measured delivery is now
sub-second (SC timestamp == arrival). v1.8 fixes USSD/MMI: the same
ATEL-UI-status gate exists in `qcril_qmi_nas_notify_ussd_ind_hdlr`, so every
USSD/MMI indication was parked in `qcril_qmi_voice_update_ussd_power_opt_buffer`
and dropped, and `*199#` timed out with error 65 (ABORTED). A second NOP in the
same library (offset `0x1113198`) makes USSD indications reach
`qcril_qmi_voice_ussd_ind_hdlr` immediately; verified live: `UNSOL_ON_USSD 1`
and `GsmMmiCode: onUssdFinished: ussdMessage=...` in the radio log instead of a
30 s timeout.

**v1.9 is the single unified module** for release: one zip carries the hybrid
IMS APK, patched `libimsmedia_jni.so`, the double-patched
`libril-qc-hal-qmi.so`, the MT-SMS ack property rule and the zygote/init
bind + watchdog logic. Full audit on 2026-11-10: calls (VoLTE MO, PS domain),
SMS (MT sub-second, MO), USSD/MMI, LTE signal and logcat stability all pass;
data/internet not testable because the SIM has no data plan.
**Component:** IMS / VoLTE / ViLTE / SMS over IMS
**ROM:** ColorOS 17.0.0 port for sweetin
**Module id:** `sweetin_coloros17_ims_radio_hidl`

## Symptom

Both Vi India (404-60) SIMs are `LOADED` on LTE, the VoLTE toggles are on, and
the IMS APNs exist, but IMS never registers. `dumpsys phone` reports
`org.codeaurora.ims` as the MMTEL ImsService with capabilities only
`{ EMERGENCY_OVER_MMTEL SIMULTANEOUS_CALLING }`, and calls fall back to CS.

Carrier config is not the blocker: the active per-phone config has
`carrier_volte_available_bool=true` and `carrier_vt_available_bool=true`.

## Root cause

ColorOS 17 ships an **AIDL-only** `org.codeaurora.ims` APK. Its
`ImsRadioHalFactory` can only return `ImsRadioAidl` or
`ImsRadioNotSupportedHal`; it has no HIDL path. The retained MIUI 14 / Android 13
vendor for sweetin exposes only the HIDL IMS radio service
(`vendor.qti.hardware.radio.ims@1.0` … `@1.6` at `imsradio0/1`), not the AIDL
`vendor.qti.hardware.radio.ims.IImsRadio/imsradio` service.

The HOS4 A17 IMS APK has the required `ImsRadioHidl` fallback. It cannot simply
replace the ColorOS APK: PackageManager keeps the ColorOS ApplicationInfo, which
points at `org.codeaurora.ims.ImsApp`; the HOS4 APK does not contain that class,
so the live-swapped process dies with `ClassNotFoundException`.

## Hybrid APK

The fix live-binds a hybrid APK over the installed ColorOS path. It keeps the
PackageManager metadata, signature and `android.uid.qtiphone` shared UID, while
the classloader sees the HIDL-capable implementation.

| ZIP entry | Contents |
|---|---|
| `classes.dex` | HOS4 A17 IMS classes (HIDL fallback, `ImsRadioHidl`) |
| `classes2.dex` | ColorOS 17 IMS classes (`ImsApp`, package glue) |
| `classes3.dex` | `android.hidl.manager-V1.0-java.jar` |
| `classes4.dex` | `android.hidl.base-V1.0-java.jar` |
| `classes5.dex` | `TelephonyBaseUtilsStub` shim |

The HIDL manager/base dexes are required because the installed ColorOS package
does not list them in `uses-library`; the HOS4 fallback otherwise crashes with
`NoClassDefFoundError: android.hidl.manager.V1_0.IServiceNotification$Stub`.

`TelephonyBaseUtilsStub` is a MIUI-only class referenced by
`ImsServiceStateReceiver.updateHDIcon`; it is absent from every ColorOS
framework jar. The stub is in `stub/` and returns `true` only when called from
that receiver, skipping the MIUI icon path; other callers get `false`.

The staged APK must be mode `644`. With `640 root:root`, UID 10103 cannot open
it, `ResourcesManager` logs `Permission denied`, and the process crashes with a
null-resources NPE in `LoadedApk.getAssets`.

## Why v1.1 did not work

v1.1 kept the original APK intact during boot, which was correct, but it bound
the files in the root shell mount namespace. `zygote64` has a separate mount
namespace, so `com.qti.phone` never saw the bind. The APK path on disk still
shows the original ColorOS hash while the process runs; the bind has to be made
inside the zygote namespace with `nsenter -t <zygote64-pid> -m --`.

v1.0 is still deprecated: it bound/replaced the APK before PackageManager and
bootlooped at the OPPO/ColorOS logo because the ColorOS package uses
`sharedUserId="android.uid.qtiphone"` and a different signature.

## v1.2 design

`post-fs-data.sh` only logs. After `sys.boot_completed=1`, `service.sh`:

1. stages the hybrid APK and patched lib in `/data/local/tmp/sweetin_ims_hidl`;
2. sets mode `644` so UID 10103 can read them;
3. bind-mounts both files inside the `zygote64` mount namespace;
4. verifies the md5 through that namespace;
5. restarts `com.qti.phone` so it loads the bound code.

If any step fails, the original ColorOS files stay in place; the script does not
replace the package before boot and does not reboot.

## v1.3 additions

v1.3 does not change the runtime bind logic. It adds:

- `banner.png` + `banner=banner.png` in `module.prop`, so KernelSU Next shows a
  custom **Starlight** banner in the module list;
- a recovery-flashable ZIP that stages the same module into
  `/data/adb/modules_update` and marks the active module for update;
- the recovery installer deliberately does **not** write the hybrid APK to
  `/system_ext`. That would reintroduce the v1.0 signature/shared-UID bootloop.

The recovery ZIP requires KernelSU Next (or a compatible Magisk-style module
loader) to be installed already. It is an offline installer for the module, not
a rootless direct system replacement like the old JNI-only fix.

## v1.4 additions

The X9U DSU runs two `zygote64` processes, so `pidof zygote64` returns two
PIDs. v1.3 passed that whole string to `nsenter -t`, which failed with
`nsenter: not integer: 975 23082` before any bind was made. v1.4 reads the
`PPid` of the running `com.qti.phone`, verifies that the parent is `zygote64`
or `zygote`, and binds in that namespace. If the app is not running, it falls
back to the first `zygote64` PID. The bind and restart logic is unchanged.

This was verified live on the X9U DSU: the installed ColorOS APK
(`6a104aa936179b1b965594e0414ead0d`) and lib
(`737fe392191710493a0a237ee23b67b1`) matched the originals used to build the
hybrid, and after binding in zygote PID 975 both SIMs registered.

## Verified state

Both SIMs registered on 2026-10-28:

```
QImsService: ImsServiceSub : [0] VOLTE ims registered, WFC change to Not registered
QImsService: ImsServiceSub : [1] VOLTE ims registered, WFC change to Not registered
ImsRegistrationImplBase: onRegistered
ImsGuardUnit[0]: onImsRegistrationStatusChanged slotId:0,subId:1,isRegistered:2
ImsGuardUnit[1]: onImsRegistrationStatusChanged slotId:1,subId:2,isRegistered:2
SystemUi--Statusbar: ... imsRegistered=true, voiceCapable=true, videoCapable=true
```

`ImsRadioHidl` reports HIDL `imsRadioV10` through `V16` `available`; `V17` and
above are unavailable, matching the retained vendor. The HD voice icon is real
IMS registration, not a notification. The user confirmed incoming calls and the
HD icon on 2026-10-28; outgoing calls and SMS over IMS still need a manual test.

The live module test used PID `29917`, global APK md5
`6a104aa936179b1b965594e0414ead0d`, and namespace APK md5
`1297a69a578e522ff0b915b1b7a51152`. Logs: `/data/adb/sweetin_coloros17_ims_hidl.log`
and `/data/local/tmp/test-hidl-reg.log`.

### X9U ColorOS 17 DSU (2026-10-30)

The installed APK/lib hashes matched the ColorOS originals above. The fix was
bound in the namespace of zygote PID `975` (the parent of `com.qti.phone`;
`pidof zygote64` also returned idle PID `23082`), and `com.qti.phone` was
restarted as PID `8758`. Registration followed immediately:

```
QImsService: ImsRadioResponseHidl : getRegistrationResponse_1_6()
QImsService: ImsServiceSub : [1] VOLTE ims registered, WFC change to Not  registered
QImsService: ImsServiceSub : [0] VOLTE ims registered, WFC change to Not  registered
ImsRegistrationImplBase: onRegistered
ImsSmsDispatcher [1]: onImsConnected imsRadioTech=1
ImsSmsDispatcher [0]: onImsConnected imsRadioTech=1
FeatureConnector: [ImsSmsDispatcher, 1] imsStatusChanged: status=READY
FeatureConnector: [ImsSmsDispatcher, 0] imsStatusChanged: status=READY
```

`dumpsys phone` reported `state=READY` for MMTEL on subId 1 and 2 with
`slotToSubIdMap={0=1, 1=2}`. The old `ImsStateCallbackController` entries still
show `IMS_SERVICE_DISCONNECTED`, but the live feature connectors and
registration are READY. Outgoing calls and SMS over IMS remain untested.

## Files

| Path | Source | Hash |
|---|---|---|
| `module/files/ims.apk` | hybrid APK | md5 `1297a69a578e522ff0b915b1b7a51152`, sha256 `772373671019adeea98ade6ad750e743ce918808a6d1bb882d705d1c90b24ceb` |
| `module/files/libimsmedia_jni.so` | patched HOS4 JNI lib | md5 `39408902ca9571802101438dda251bb7`, sha256 `865b6e732ef4e185f0fbf7ce6dda4985d2da73a609a7348ba93602f5abdd1bf2` |
| `module/banner.png` | Starlight KSU Next banner, generated by `banner/make-banner.py` | 864×576 RGB PNG, md5 `31b14edcb8707bb43dae1b1a9c41615b` |

The module deliberately has **no `system/` directory**; `build.sh` rejects one.

## Source archive

`source/` preserves the HOS4 APK and libs, the original ColorOS APK/lib, the
HIDL manager/base jars pulled from the device, `patch_lib.py`, and a provenance
table with hashes. The consolidated cross-ROM report is
`docs/reports/2026-10-28-ims-volte-consolidated.md`.


## v1.9.1 — fresh-install fix (why v1.9 failed on other phones)

`find_zygote` matched `/proc/<pid>/comm`, but Android's zygotes rename that
thread to `main`, so the parent lookup never matched and the fallback printed
**both** `zygote64` and `zygote` PIDs. `nsenter -t "<pid1>\n<pid2>"` then failed,
the APK bind was dropped and IMS died — on a fresh device nothing worked, while
the author's phone kept working because it already had a manual bind.

v1.9.1 matches on `/proc/<pid>/cmdline` instead (exactly one PID is printed),
validates that the zygote pid is numeric, retries a failed bind once with the
error logged, and refuses to bind when the device's stock `ims.apk`,
`libimsmedia_jni.so` or `libril-qc-hal-qmi.so` md5 differs from the build the
patch was made against (a different ColorOS build now logs a clear SKIP instead
of half-applying).

## Module contents (v1.9.1, self-contained)

| File in zip | md5 | Role |
|---|---|---|
| `files/ims.apk` | `1297a69a578e522ff0b915b1b7a51152` | Hybrid IMS APK: HOS4 classes.dex + ColorOS classes2-5 (HIDL manager/base dexes, TelephonyBaseUtilsStub shim) |
| `files/libimsmedia_jni.so` | `39408902ca9571802101438dda251bb7` | Patched IMS media JNI (HIDL-era ABI) |
| `files/libril-qc-hal-qmi.so` | `7cd2da83b8a24b4426079ce2eca728ad` | Double-patched RIL: MT-SMS gate NOP `0x111330c`, USSD gate NOP `0x1113198` |
| `post-fs-data.sh` | `e4d48fbdaf66beb91949688756a5af00` | Forces `persist.vendor.radio.mt_sms_ack` empty before framework boot |
| `service.sh` | `775f05c010bf98251cdc2d4f89efc687` | Boot binds + watchdog (below) |
| `module.prop`, `banner.png` | — | Metadata/banner |

Boot path in `service.sh` (waits for `sys.boot_completed`):

1. Clears `persist.vendor.radio.mt_sms_ack` if non-empty (and restarts qcrild if it had to).
2. Stages all three files in `/data/local/tmp/sweetin_ims_hidl/` and md5-verifies them.
3. Binds `libril-qc-hal-qmi.so` over `/vendor/lib64/` **in the init mount namespace** (`nsenter -t 1 -m`), verifies the bind, restarts `vendor.qcrild` + `vendor.qcrild2`.
4. Finds the zygote that parented `com.qti.phone` and binds `ims.apk` + `libimsmedia_jni.so` in that namespace, verifies both, then restarts `com.qti.phone`.
5. Watchdog every 15 s: re-checks the mt_sms_ack property, both binds, and the zygote PID; rebinds and restarts the relevant daemon if a bind was lost (e.g. after a framework restart).

Everything is a runtime bind — no `system/` overlay, original files stay on disk, and the fix is removed by disabling the module.

## Install

```sh
./build.sh
SSH_TARGET=u0_a280@10.96.59.124 ./install.sh
```

No-reboot activation (after install, with user approval):

```sh
ssh -p 8022 -i ~/.ssh/id_ed25519_termux u0_a280@10.96.59.124 \
  "su -c 'sh /data/adb/modules_update/sweetin_coloros17_ims_radio_hidl/service.sh'"
```

Then check:

```sh
ssh ... "su -c 'cat /data/adb/sweetin_coloros17_ims_hidl.log'"
```

The module applies automatically on the next boot. **Do not reboot without
explicit user approval.** The installed module carries `banner=banner.png`;
KernelSU Next reads it from the module root and `ksud module list` exposes it as
`"banner": "banner.png"`. The user confirmed the Starlight banner is showing.

### Recovery flash

Use `Sweetin-ColorOS17-IMS-Radio-HIDL-recovery-v1.9.zip` in TWRP/OrangeFox only
when KernelSU Next is already installed. It extracts the module to
`/data/adb/modules_update` and touches the active module's `update` marker; the
normal boot process promotes it. It does not overwrite `/system_ext`, so it
cannot replicate the v1.0 signature/share-UID bootloop. Reboot after flashing.

## Verification

```sh
su -c 'md5sum /system_ext/priv-app/ims/ims.apk'
su -c 'P=$(pidof com.qti.phone); Z=$(awk "/^PPid:/ {print \$2}" /proc/$P/status); nsenter -t $Z -m -- md5sum /system_ext/priv-app/ims/ims.apk'
su -c 'dumpsys phone' | sed -n '/ImsResolver/,/ImsService/p'
su -c 'logcat -d -b all' | grep -i -E 'ImsRadioHidl|VOLTE ims registered|onRegistered|imsRegistered=true|AndroidRuntime' | tail -120
```

Expected:

- Global APK md5 stays `6a104aa936179b1b965594e0414ead0d`; the zygote namespace
  reports `1297a69a578e522ff0b915b1b7a51152`.
- `ImsRadioHidl : initImsRadio: imsRadioV10 … V16 availability: available`.
- `VOLTE ims registered` for SUB0 and SUB1; no `FATAL`.
- Incoming calls ring (user-confirmed). Outgoing VoLTE call setup and SMS over
  IMS remain to be tested.

## Rollback

Disable/remove the module in KernelSU Next and reboot (with user approval). The
bind mounts are ephemeral; the original ColorOS files are untouched. If a
bootloop occurs, delete the module directories from `/data/adb/modules` and
`/data/adb/modules_update`, then reboot. Never reinstall v1.0.

## Known limitations

- HIDL 1.7+ is unavailable on this vendor; the HIDL fallback tops out at V16
  here, with V17–V19 reported unavailable.
- Incoming calls are user-confirmed. Outgoing VoLTE call setup and SMS over IMS
  still need a manual test.
- Reboot persistence (automatic `service.sh`) and the recovery-flash path are
  built but not yet exercised.
- `libimscamera_jni.so` is absent from ColorOS `system_ext`; video-call camera
  support is untested.
- PackageManager still reports the ColorOS package version/signature; this is
  intentional and required to avoid the v1.0 bootloop.
- SELinux is permissive on this port, so domain denials are not expected.

## Separate device issue

The current boot also logs an unrelated `vendor.atfwd` SIGSYS loop; init aborts
while handling the failed service about every 5 seconds. This is not caused by
the IMS module and is tracked separately. Do not confuse it with the v1.0
OPPO-logo bootloop.
