# 2026-10-30 — IMS/VoLTE v1.4: multi-zygote namespace selection

- **Agent:** opencode
- **Device:** Redmi Note 10 Pro Max (sweetin), X9U ColorOS 17 DSU, KSU Next
- **Module:** `sweetin_coloros17_ims_radio_hidl` v1.4
- **Status:** built, installed to `modules_update`, live bind and restarted
  `com.qti.phone` successful; IMS registered on both SIMs. Reboot persistence
  and recovery-flash test pending.

## Problem

The X9U ColorOS 17 DSU runs two `zygote64` processes:

```text
$ pidof zygote64
975 23082
```

`com.qti.phone` was parented by PID 975. The v1.3 script passed the entire
string to `nsenter -t`, which failed before any bind:

```text
nsenter: not integer: 975 23082
```

The live IMS stack therefore remained the unmodified ColorOS AIDL-only APK.

## Fix

`service.sh` now:

1. reads `PPid` from the running `com.qti.phone`;
2. verifies the parent process name is `zygote64` or `zygote`;
3. binds the hybrid APK and patched `libimsmedia_jni.so` in that specific
   zygote mount namespace;
4. falls back to the first `zygote64` PID if `com.qti.phone` is not running;
5. restarts `com.qti.phone` and logs the selected zygote/app PIDs.

Live log:

```text
selected zygote=975 app=8758
bound hybrid APK + patched lib in zygote namespace (Z=975)
restart requested; com.qti.phone pid=10880
```

## Verification

- Global `/system_ext/priv-app/ims/ims.apk` remains
  `6a104aa936179b1b965594e0414ead0d` (ColorOS original).
- Zygote namespace reports the hybrid APK
  `1297a69a578e522ff0b915b1b7a51152` and patched lib
  `39408902ca9571802101438dda251bb7`.
- `logcat` shows `VOLTE ims registered` for both SIMs.
- `logcat` shows `ImsSmsDispatcher` `onImsConnected` / status `READY`.
- `dumpsys phone` shows MMTEL `state=READY` for subId 1 and 2 with
  `slotToSubIdMap={0=1, 1=2}`.
- `org.codeaurora.ims/org.codeaurora.ims.ImsService` is bound.
- User confirmed the HD voice icon.

## Artifacts

| Artifact | SHA-256 |
|---|---|
| `Sweetin-ColorOS17-IMS-Radio-HIDL-v1.4.zip` | `fe3cd1693c3ce762dfced529c696c57c2c7a1cfabbdcc06988e6e8a9591964fa` |
| `Sweetin-ColorOS17-IMS-Radio-HIDL-recovery-v1.4.zip` | `97aa94af412ed4764106ff7f7573e0842adcfc193e66a239d6492114f15822fc` |

## Still pending

- Outgoing VoLTE call and SMS over IMS.
- Reboot test to confirm `service.sh` activates automatically.
- TWRP/OrangeFox recovery-flash test on device.
