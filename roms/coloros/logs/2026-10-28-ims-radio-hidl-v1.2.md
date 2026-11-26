# 2026-10-28 — IMS/VoLTE v1.2: hybrid APK, HIDL registration verified

- **Agent:** opencode
- **Device:** Redmi Note 10 Pro Max (sweetin), ColorOS 17.0.0 port, KSU Next
- **SIMs:** Vi India (404-60) SUB0/subId1; Vodafone IN SUB1/subId2
- **Module:** `sweetin_coloros17_ims_radio_hidl` v1.2
- **Status:** IMS/VoLTE registration verified on both SIMs; incoming calls
  confirmed; outgoing call/SMS and reboot tests pending.

## What changed

v1.1 bound the HOS4 APK/lib from the root shell mount namespace. `zygote64` has
its own mount namespace, so `com.qti.phone` kept loading the original ColorOS
APK. v1.2:

- uses a **hybrid APK**: HOS4 `classes.dex` (HIDL fallback), ColorOS
  `classes2.dex` (`ImsApp` and package glue), HIDL manager/base dexes
  (`classes3/4`), and `TelephonyBaseUtilsStub` (`classes5`);
- stages the APK and patched lib in `/data/local/tmp/sweetin_ims_hidl`;
- sets mode `644` (UID 10103 can read them);
- binds them inside the **zygote64** namespace with `nsenter`;
- restarts `com.qti.phone`.

The original `/system_ext` files remain untouched; the global APK md5 stays
`6a104aa936179b1b965594e0414ead0d` and only the namespace reports
`1297a69a578e522ff0b915b1b7a51152`.

## Evidence

Focused live test started 08:56:52 IST and ended 08:57:57. Registration on both
SIMs appeared at 08:56:55:

```
QImsService: ImsServiceSub : [1] VOLTE ims registered, WFC change to Not registered
QImsService: ImsServiceSub : [0] VOLTE ims registered, WFC change to Not registered
ImsRegistrationImplBase: onRegistered, ...
ImsGuardUnit[0]: onImsRegistrationStatusChanged slotId:0,subId:1,isRegistered:2
ImsGuardUnit[1]: onImsRegistrationStatusChanged slotId:1,subId:2,isRegistered:2
SystemUi--Statusbar: ... imsRegistered=true, voiceCapable=true, videoCapable=true
```

The HIDL path is confirmed:

```
QImsService: ImsRadioHidl : initImsRadio: imsRadioV10 availability: available
...
QImsService: ImsRadioHidl : initImsRadio: imsRadioV16 availability: available
QImsService: ImsRadioHidl : initImsRadio: imsRadioV17 availability: unavailable
```

The HD voice icon in the status bar is real IMS registration, not an HD
notification. PackageManager still reports the ColorOS package; only the running
process sees the hybrid APK.

After the test rollback, a new process had already loaded the hybrid before the
unmount and also registered; the cleanup watchdog then killed it, returning to
the original unregistered state. That is expected and confirms the bind is
per-process, not a permanent system replacement.

## Live module activation

v1.2 was installed to `/data/adb/modules_update` and its `service.sh` was run at
09:01:37 (no reboot). Log:

```
service: bound hybrid APK + patched lib in zygote namespace (Z=1225)
service: restart requested; com.qti.phone pid=29917
```

State after activation:

```
PID=29917
GLOBAL=6a104aa936179b1b965594e0414ead0d
NS=1297a69a578e522ff0b915b1b7a51152
```

Registration at 09:01:37/39:

```
ImsServiceSub : [0] VOLTE ims registered
ImsServiceSub : [1] VOLTE ims registered
SystemUi--Statusbar: ... imsRegistered=true, voiceCapable=true, videoCapable=true
```

No `FATAL`/`NoClassDefFoundError` in the app after registration.

## User confirmation

The user reported that incoming calls work and the HD voice icon is showing in
the status bar. Outgoing-call and SMS-over-IMS behavior is still pending.

## Artifacts

- `Sweetin-ColorOS17-IMS-Radio-HIDL-v1.2.zip`
  sha256 `e7c3b177ea44522db1d72cbd9ccb32ae8e95136989169964d4b505f0f0fb97ec`
- `module/files/ims.apk`
  md5 `1297a69a578e522ff0b915b1b7a51152`
  sha256 `772373671019adeea98ade6ad750e743ce918808a6d1bb882d705d1c90b24ceb`
- `module/files/libimsmedia_jni.so`
  md5 `39408902ca9571802101438dda251bb7`
  sha256 `865b6e732ef4e185f0fbf7ce6dda4985d2da73a609a7348ba93602f5abdd1bf2`

Device logs:

- `/data/adb/sweetin_coloros17_ims_hidl.log`
- `/data/local/tmp/test-hidl-reg.log` (1651 lines; START 08:56:52, END 08:57:57)

## Pending tests

1. Place a VoLTE call on Vi (SUB0) and confirm LTE stays up and the call
   connects over IMS, not CSFB.
2. SMS over IMS remains to be tested; incoming calls are confirmed.
3. Reboot with explicit user approval and confirm `service.sh` activates
   automatically without a bootloop.
4. If the call path fails, capture `ImsPhoneCallTracker`, `ImsCallSession`,
   `ImsSenderRxr`, and `ImsRadioHidl` logs around the call attempt.

## Caveats

- HIDL V17–V19 are unavailable on this vendor; V10–V16 are available.
- The module is installed in `modules_update`; the running fix was applied by
  manually running its service script. The next boot is the persistence test.
- The unrelated `vendor.atfwd` SIGSYS/init abort loop is still present.
