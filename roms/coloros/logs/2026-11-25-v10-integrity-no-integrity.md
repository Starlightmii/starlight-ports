# V10 live integrity report — PhonePe works, Play Integrity NO_INTEGRITY

**Date:** 2026-11-25  
**Device:** `dd89fda1` — Redmi Note 10 Pro Max (`sweetin`)  
**ROM:** ColorOS 17 Starlight V10 (live installed system, Android 17)  
**Status:** PhonePe is working; Play Integrity reports **NO_INTEGRITY** (not BASIC, not DEVICE, not STRONG).  
**Scope:** Live runtime only. No flash, wipe, fastboot, or repack was performed.

---

## 1. Biggest achievement

- PhonePe launches, stays alive, and is user-confirmed working under **actual SELinux Enforcing**.
- Actual Enforcing is stable with the two V10 labels:
  - `/dev/ion` → `u:object_r:ion_device:s0`
  - `/data/vendor/dolby` → `u:object_r:vendor_audio_data_file:s0`
- The OTA integrity files are live:
  - OTA `libandroid_runtime.so` (`e282dfc0…`)
  - OTA `libcos_appcompat.so` (`e8e13961…`)
  - `cos-keybox.jar`, `cos_attest.xml`, and the live keybox
  - `oplus_hal_stubs` running
  - 147 `ro.appcompat_override.*` props set (Pixel 6a / bluejay)
- AlwaysStrong now uses the OTA/live keybox instead of the public `t.me/keyboxstrong` keybox, and targets GMS, Play Store, GSF, and PhonePe.
- **This is not a Play Integrity fix.** PhonePe success and Play Integrity success are separate checks.

---

## 2. Current result

| Check | Result | Evidence |
|---|---|---|
| PhonePe | **Working** | User-confirmed; process `14729` alive; no PhonePe crash/ANR in logs |
| Play Integrity BASIC | **Fail** | User-reported `NO_INTEGRITY` in Play Store developer options |
| Play Integrity DEVICE | **Fail** | Same result |
| Play Integrity STRONG | **Fail** | Same result |
| SELinux | **Enforcing** | `getenforce=Enforcing`; labels applied |
| OTA keybox | Present | `059a99e9…`; same key as `/data/misc/oplus_hal/keybox.xml` |
| AlwaysStrong keybox | OTA keybox installed | `auto_keybox=0`, `custom_keybox=1` |
| AlwaysStrong target | GMS + Play Store + PhonePe | `com.android.vending!`, `com.google.android.gms!`, `com.google.android.gsf!`, `com.phonepe.app!` |
| TEESimulator | Running | PID `14246` |
| `CosKeybox` hook | **Not loaded** | No `CosKeybox` / `Re-signed attestation` log |

---

## 3. Why PhonePe works but Play Integrity says NO_INTEGRITY

### 3.1 PhonePe is not a Play Integrity test

PhonePe can work while Play Integrity returns no verdict. PhonePe uses its own device/root checks and may also use a cached session. A working PhonePe login or UPI screen does **not** prove BASIC, DEVICE, or STRONG.

### 3.2 NO_INTEGRITY is worse than BASIC-only

`NO_INTEGRITY` means the Play Integrity response contains no accepted verdict at all. It is not just “keybox missing”:

- **BASIC** failing means the Play Store/GMS/DroidGuard path is not recognizing the app/device environment.
- **DEVICE/STRONG** failing additionally means the key-attestation chain is not accepted.
- The keybox only matters for DEVICE/STRONG; it cannot explain BASIC failing by itself.

### 3.3 The OTA keybox hook is still not loaded

The OTA `cos-keybox.jar` contains `com.oplus.port.compat.KeyStoreCompatHook.install()`, but no copied system service, framework jar, or native library calls it. There is no `CosKeybox` log and no `Re-signed attestation` log. AlwaysStrong/TEESimulator is a separate implementation and is running, but it has not produced an accepted verdict.

### 3.4 Appcompat props are only app-visible

- Actual `ro.boot.vbmeta.digest` = `53ea4aee…`
- Appcompat override = `1376ab7e…`
- Actual `ro.boot.selinux` = `permissive`; runtime `getenforce` = `Enforcing`
- Appcompat override = `enforcing`

The appcompat layer changes what hooked apps read. It does not change the real boot/key state or make DroidGuard accept the TEE chain.

### 3.5 The active Play Store is a data app

`com.android.vending` is running from:

`/data/app/~~Jed8C9JrKXqE_hpE96a3Vw==/com.android.vending-KptCCpgAIDt6NfixIF_ZlA==`

with `installerPackageName=null` and version `53.3.21-24`. The `/my_product/priv-app/PlayStore` copy is the same version. This is not proof of Play installation and may affect the BASIC app-integrity path. The OTA `Phonesky` 52.1.26 is present but inactive.

### 3.6 Modified environment is still detectable

The live system has:

- KernelSU / BreZygisk / NoMount
- AlwaysStrong/TEESimulator
- OTA runtime/appcompat overrides
- Root manager and integrity modules

DroidGuard can reject any of these before key attestation is evaluated. That is consistent with `NO_INTEGRITY` rather than a keybox-only failure.

### 3.7 The keybox is temporary

The OTA/live keybox leaf expires **2026-12-04**. Even if DEVICE/STRONG starts working, it will stop after expiry or revocation.

---

## 4. What would change the result

1. **Load the OTA hook** — call `KeyStoreCompatHook.install(true)` in GMS/DroidGuard (or port the OTA loader). Verify `CosKeybox: Installed CompatProvider ... hasKeybox=true`.
2. **Or fix TEESimulator** — confirm it is injected into `com.google.android.gms.unstable`, reads the OTA keybox, and returns an accepted attestation chain.
3. **Check the Play Store install path** — the active `com.android.vending` data app has no installer package; determine whether BASIC requires a Play-installed Store/GMS.
4. **Recycle the verdict** — force-stop Play Store, kill GMS/DroidGuard, wait, and recheck. Do not force-stop GMS from the root manager.
5. **Keep actual Enforcing + labels** — current state is stable.
6. **Do not claim STRONG** until a Play Integrity JSON/result confirms it.

---

## 5. Assets

All assets are in `logs/assets/2026-11-25-v10-integrity-no-integrity/`.

| Asset | Contents |
|---|---|
| `selinux-and-state.txt` | `getenforce`, boot props, labels, PIDs |
| `keybox-metadata.txt` | OTA/live keybox hashes and `DeviceID=integritybox` |
| `target.txt` | AlwaysStrong target list including `com.phonepe.app!` |
| `alwaysstrong-config.txt` | `auto_keybox=0`, `custom_keybox=1`, etc. |
| `appcompat.txt` | Pixel 6a / bluejay / enforcing / digest overrides |
| `play-store.txt` | Active Play Store path, version, installer, GMS version |
| `phonepe-check.txt` | PhonePe PID, focus, crash/ANR search |
| `teesimulator-service.log` | TEESimulator service log (old fatal + restart) |
| `play-integrity.txt` | User-reported `NO_INTEGRITY` result |
| `modules.json` | Active KernelSU modules |

No keybox private key is stored in the repository.

---

## 6. Reproduction commands

```bash
adb shell getenforce
adb shell 'ls -Zd /dev/ion /data/vendor/dolby'
adb shell 'sha256sum /data/adb/tricky_store/keybox.xml /data/misc/oplus_hal/keybox.xml'
adb shell 'cat /data/adb/tricky_store/target.txt'
adb shell 'pidof com.phonepe.app; pidof TEESimulator'
adb shell 'logcat -d | grep -iE "CosKeybox|keybox|DroidGuard|attest"'
```

---

## 7. Constraints and caveats

- Live module state only; the OTA integrity files are not yet baked into V10 `system`/`product`.
- No flash, wipe, fastboot, or repack was performed.
- Actual Enforcing is runtime-only and depends on the boot script applying the two labels.
- The keybox is valid only until 2026-12-04 and may be revoked earlier.
- PhonePe working is the achievement; Play Integrity is still unresolved.
