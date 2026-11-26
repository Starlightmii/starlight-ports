# Play Integrity deep-dive — 2026-11-14 (DeepSeek)

## State
```
task: pi-unevaluated
status: done (diagnosis) — BASIC restored; DEVICE/STRONG unreachable on this port
last_verified: 2026-11-14 ~16:00 IST — PLAIN TEXT check via Play Integrity API Checker
  appRecognitionVerdict=PLAY_RECOGNIZED, appLicensingVerdict=LICENSED,
  playProtectVerdict=NO_ISSUES, deviceRecognitionVerdict=[MEETS_BASIC_INTEGRITY],
  deviceActivityLevel=LEVEL_1, sdkVersion=37
next_step: user decision — accept BASIC, or accept the keybox/reboot trade-off
backup: /data/local/tmp/pi-fix-backup-1794652023/ (gms_certified_props.json, library.db)
```

Device: `dd89fda1` (sweetin, SM7150). ROM: `Redmi/sweetin/sweetin:17/CP2A.260605.016/Starlight-test:user/release-keys`.
Bootloader: **actually unlocked** (`androidboot.verifiedbootstate=orange` in `/proc/cmdline`).
The `ro.boot.*` lock-state props are spoofed; they are not the hardware state.

## 1. Verified current verdict (post-fix)

From `/sdcard/Download/Nekogram/integrity/clipboard.txt`, `timestampMillis=1794652253846`:

```json
"appIntegrity":     { "appRecognitionVerdict": "PLAY_RECOGNIZED", "versionCode": "22" },
"deviceIntegrity":  { "deviceRecognitionVerdict": [ "MEETS_BASIC_INTEGRITY" ],
                      "recentDeviceActivity": { "deviceActivityLevel": "LEVEL_1" },
                      "deviceAttributes": { "sdkVersion": 37 } },
"accountDetails":   { "appLicensingVerdict": "LICENSED" },
"environmentDetails": { "playProtectVerdict": "NO_ISSUES",
                        "appAccessRiskVerdict": { "appsDetected": [ "KNOWN_INSTALLED",
                                                                   "UNKNOWN_CONTROLLING" ] } }
```

Play Store `54.0.09-34`, GMS `26.43.30 (260400-1006944126)`, Play Store installer
`com.android.vending`, PI checker installer **now** `com.android.vending`
(was `null` before this session).

## 2. Why the Play Store says "lock the bootloader"

**Exact trigger: the hardware/bootloader fact, not an `ro.*` property.**

```
$ adb shell cat /proc/cmdline
... androidboot.selinux=permissive androidboot.verifiedbootstate=orange
    androidboot.secureboot=1 ... (no androidboot.flash.locked=1)
```

* The bootloader is unlocked; the kernel cmdline says `verifiedbootstate=orange`
  and SELinux is really `permissive`. There is no `androidboot.flash.locked=1`.
* The `starlight_pi_baseline` props set `ro.boot.flash.locked=1`,
  `ro.boot.verifiedbootstate=green`, etc. Those are **only property-store lies**.
  They change what `getprop` returns, not `/proc/cmdline` and not what the real
  TEE signs.
* GMS/DroidGuard's device-integrity path uses the hardware-backed attestation
  (and the kernel command line). It sees the real unlocked state. The Play
  Store's Play Protect certification then reports the device as uncertified and
  offers the generic remediation **"lock the bootloader"**.
* No `ro.*` property can fix this. The only honest fixes are: lock the
  bootloader with a *certified* image (not possible for this custom port), or
  spoof the attestation chain with a trusted, unrevoked keybox (see §4).
* Side effect: the ROM's fingerprint is `.../Starlight-test:...`, i.e. a custom
  build, so even a locked bootloader would still be a non-certified image.
  BASIC passes because it only needs a valid attestation root + no compromise;
  DEVICE additionally needs a locked bootloader **and** a certified image.

## 3. Root-cause review — what was right and what was wrong

| Claim | Verdict | Evidence |
|---|---|---|
| The collapse was a Play Store/licensing failure, not an attestation failure | **Correct** | app-level verdicts (`PLAY_RECOGNIZED`, `LICENSED`) were also UNEVALUATED; after fixing the store they returned without touching the TEE |
| `keymint --webui-clear-gms-cache` wiped the store's ToS/licence state | **Correct** | store asked to accept ToS + the user had to sign in again; after that licensing returned |
| OMK was routing the Play Store into its software keystore | **Correct** | `inject::hook::rewrite::reply ... OMK getKeyEntry failed for uid=10209`; after removing Google packages from `scoop`, routing shows `route=System` |
| A global build-identity spoof breaks the store's device registration | **Correct** | reverting to the real Redmi identity + re-sign-in restored the store; do not re-apply it |
| `-26`/`-30` auth-token errors were a real but secondary factor | **Correct** | 0 errors while the phone stays unlocked; not the blocker once unlocked |
| `[trust] device_locked=false`/`verified_boot_state=false` kills keymaster (`-33`) | **Correct** | fatal `ErrorCode(-33)` when started false/false; keep both `true` |
| The shipped OMK `injector.toml` is invalid TOML | **Correct** | missing commas/quotes in `scoop`; OMK tolerates it, strict TOML parsers do not |
| **"CN GMS is a blocker"** | **WRONG** | this is the normal global GMS build; `PLAY_RECOGNIZED`, `LICENSED`, `NO_ISSUES` all return. The CN ROM is irrelevant to the API path once Play Store/GMS are present and signed in. |
| **"duckd rkp-device provision can issue an RKP keybox"** | **WRONG** | `rkp-device status` says `prerequisites_met:true`, but `provision` fails (`QSEECom_start_app status -1`); `cmd remote_provisioning dump` is empty, so there is no usable RKP HAL/TA path |
| **"Zygisk Next injects only into vending/gms.unstable; the main GMS gets nothing"** | **Unproven / not needed** | the current BASIC pass uses no PIF: `znctl` shows only lsposed/duck/OMK loaded; `playintegrityfix` is extracted but **not** hot-loaded. Treat that claim as a hypothesis, not a fact. |
| **"The lock-state props are what Play Integrity reads"** | **WRONG for the hardware check** | PI's device verdict reads the TEE/cmdline; the props only affect property-based/legacy checks. They cannot turn an unlocked TEE into a locked one. |
| Stale `gms_certified_props.json` still contains the Pixel 6a Canary spoof | **New finding** | file mtime 09:44, content `MANUFACTURER=Google, MODEL=Pixel 6a, ... ZP11.260918.007`; it did not block BASIC, but it is an inconsistent leftover. Back it up and move it away when convenient. |

## 4. DEVICE / STRONG — honest assessment

### Google's current rules (Android 13+)
* `MEETS_BASIC_INTEGRITY`: valid attestation root; bootloader may be locked or
  unlocked. **This is what the device returns now.**
* `MEETS_DEVICE_INTEGRITY`: hardware-backed proof of a **locked** bootloader and
  a **certified manufacturer image**.
* `MEETS_STRONG_INTEGRITY`: DEVICE plus security patches within the last year on
  every partition. `ro.vendor.build.security_patch=2026-09-01` is recent, so the
  patch clock is not the blocker; the bootloader is.

### Routes, and what each really requires

| Route | Viable here? | Why / requirements |
|---|---|---|
| **Lock the bootloader** | **No** | Needs a certified stock-compatible image and AVB chain. This is a custom ColorOS port (`Starlight-test` build); locking would either refuse to boot or still be uncertified. Fastboot is forbidden anyway; brick risk. |
| **Classic TrickyStore (5ec1cff)** | **Theoretically, fragile** | Hooks the keystore/attestation path and signs with a hardware keybox, leaving app keys in the real TEE. Supports Keymaster 4.x (TSOSS detects the hardware version; this device is Keymaster 4.0/4.1 HIDL). Requires: module install + **reboot** (Zygisk hot-load does not work), a valid unrevoked keybox (Yurikey70 expires **2026-11-25**), and no metamodule means any `system/` files in the module will not mount. Google may revoke the keybox at any time. On Android 17 the evaluator may still withhold DEVICE even with a valid keybox (TEESimulator's #330 control test on a Pixel 8a showed exactly that). |
| **TEESimulator** | **No** | Upstream issue #216: the Android 12+ interceptor only handles a *remote* KeyMint; on devices where `keystore2` wraps a legacy HIDL Keymaster (log: `Add emulation wrapper around Keymaster device`), the hook never runs. This device is exactly that case (Keymaster 4.0/4.1 QTI). |
| **Oh My Keymint (OMK) software keymint** | **No for Google apps** | It can sign with Yurikey70, but the injector routes the *whole* UID: Google apps then lose their real-TEE-backed keystore keys (observed `getKeyEntry` failure → licensing collapse). There is no per-operation scope in the injector. |
| **duckd `rkp-device provision` / local RKP server** | **No** | `rkp-device status` says `prerequisites_met:true`, but `provision` fails at `QSEECom_start_app -1`; `cmd remote_provisioning dump` is empty. Even with a local server, RKP certificates must chain to Google's RKP root; a local server cannot produce Google-trusted certs. duckd's `rkp` is an experimental degenerate-chain diagnostic, not a PI bypass. |
| **duckd `device-ids provision`** | **No** | Same TA/QSEECom failure (`status -1`). |
| **StrongBox** | **No** | `pm list features` has no `android.hardware.strongbox_keystore`; OMK reports `tee/strongbox/rkp_tee unavailable`. |

### Honest conclusion
* **BASIC is the realistic, stable ceiling** for this rooted, unlocked-bootloader
  port. It is back and verified.
* **DEVICE/STRONG are not reachable honestly.** The only theoretical path is the
  keybox/HAL-spoof path (classic TrickyStore), and on this ROM it is blocked by:
  1. Keymaster 4.1 **HIDL + km_compat** — TEESimulator explicitly does not
     support it; classic TS is unverified on Android 17 with this backend.
  2. No KernelSU metamodule — modules' `system/` overlays do not mount.
  3. Zygisk Next does not hot-load a new module — a **reboot** is required
     (currently forbidden by the user).
  4. Keybox expiry 2026-11-25 and Google revocation risk.
  5. On Android 17, Google may withhold the device verdict on an unlocked
     bootloader even with a perfect keybox attestation.
* If an app truly requires DEVICE, the reliable answer is a second, unmodified
  device (or accept that the app will not run).

## 5. `appsDetected` — what drives it, and can it be reduced?

Current: `[KNOWN_INSTALLED, UNKNOWN_CONTROLLING]`.  Baseline: `[KNOWN_INSTALLED,
KNOWN_CONTROLLING, UNKNOWN_INSTALLED]` — and the baseline still passed BASIC, so
these flags do **not** block BASIC. They matter only to apps that gate on
`appAccessRiskVerdict`.

Play Integrity's categories:
* `KNOWN_INSTALLED` / `KNOWN_CONTROLLING` — a **Play-installed** app with
  dangerous / controlling capability.
* `UNKNOWN_INSTALLED` / `UNKNOWN_CONTROLLING` — a **non-Play** app with
  dangerous / controlling capability.

On this device the likely contributors are:

| App | Installer | Capability | Likely flag |
|---|---|---|---|
| `com.google.android.inputmethod.latin` (GBoard, default IME) | `com.android.vending` | input method | `KNOWN_INSTALLED` / `KNOWN_CONTROLLING` |
| `com.coloros.codebook` (autofill accessibility) | system (`null`) | accessibility/autofill | `KNOWN_INSTALLED` |
| `com.starlight.aboutlink` (About Link accessibility) | `null` (not Play) | accessibility service | **`UNKNOWN_CONTROLLING`** |
| `com.orion.kboard` | `null` (not Play) | input method | **`UNKNOWN_CONTROLLING`** |
| `com.akshaykadam.pixelboard` | `com.android.shell` (sideload) | input method | **`UNKNOWN_CONTROLLING`** |
| `org.lsposed.manager`, `ru.zdevs.zarchiver` | `com.android.shell` | package installer / file manager | may contribute `UNKNOWN_INSTALLED`, not current |

Reduction (all reversible, no reboot; keep GBoard as default):
```sh
# 1) disable the non-Play About Link accessibility service (keep ColorOS autofill)
adb shell settings put secure enabled_accessibility_services \
  com.coloros.codebook/com.oplus.autofill.service.AutofillAccessibilityServiceText

# 2) disable unused sideloaded IMEs (GBoard stays default)
adb shell pm disable-user --user 0 com.orion.kboard
adb shell pm disable-user --user 0 com.akshaykadam.pixelboard

# undo: pm enable ... ; restore the original accessibility string
```
Expected: `UNKNOWN_CONTROLLING` may drop; `KNOWN_INSTALLED` will likely remain
because GBoard/system autofill are Play/system apps. Do not remove GBoard or the
system autofill service just to clear a warning that does not block BASIC.

## 6. Evidence appendix

```text
$ adb shell getprop ro.boot.flash.locked            -> 1        (spoofed prop)
$ adb shell getprop ro.boot.verifiedbootstate       -> green    (spoofed prop)
$ adb shell cat /proc/cmdline | tr ' ' '\n' | grep androidboot
  androidboot.selinux=permissive
  androidboot.verifiedbootstate=orange
  androidboot.secureboot=1
$ adb shell cat /sys/fs/selinux/enforce             -> 0 (real permissive)
$ adb shell getprop ro.build.fingerprint
  Redmi/sweetin/sweetin:17/CP2A.260605.016/Starlight-test:user/release-keys
$ adb shell pm list packages -i | grep integritycheck
  package:gr.nikolasspyr.integritycheck  installer=com.android.vending
$ adb shell dumpsys package com.android.vending | grep versionName
  versionName=54.0.09-34 [0] [PR] 1014031620
$ adb shell dumpsys package com.google.android.gms | grep versionName
  versionName=26.43.30 (260400-1006944126)
$ adb shell cat /data/misc/keystore/omk/injector.toml   # scoop
  ["com.eltavine.duckdetector", "io.github.vvb2060.keyattestation"]
$ adb shell grep 'route=' /data/misc/keystore/omk/logs/injector.log | tail
  ... route=System uid=10327 ... packages=["com.google.android.gms"]
$ adb shell duckd rkp-device status
  {"prerequisites_met":true, "device_path":"/dev/smcinvoke", ... "limitations":["partial_device_support","rkp_only"]}
$ adb shell cmd remote_provisioning dump        # (empty)
$ adb shell /data/adb/ksu/bin/znctl status | grep modules
  modules64:3,zygisk_lsposed,duck-toolbox,oh_my_keymint
$ adb shell cat /data/system/gms_certified_props.json
  {"MANUFACTURER":"Google","MODEL":"Pixel 6a","FINGERPRINT":"google/bluejay_beta/..."}
```

## 7. Recommendations

1. **Keep the current BASIC setup.** Do not re-enable the global identity spoof,
   do not route Google apps through OMK, do not run `--webui-clear-gms-cache`.
2. **Keep the Play Store signed in.** If licensing collapses again, check
   `pm list packages -i` (installer must be `com.android.vending`) before
   clearing anything; a reinstall with `adb install-multiple -r -i
   com.android.vending <base+split apks>` restores installer attribution without
   wiping data.
3. **Clean the stale `gms_certified_props.json`** (backup then move) so GMS
   sees the real Redmi identity; it is not required for BASIC but avoids future
   certification confusion.
4. **Do not chase DEVICE/STRONG with this ROM.** The only theoretical path is
   classic TrickyStore + a live keybox + a reboot; it is unsupported on this
   exact km_compat/Keymaster 4.1 backend (TEESimulator #216), fragile, and the
   keybox expires 2026-11-25. Use a second device for DEVICE-gated apps.
5. **If the user later accepts one controlled reboot**, the only experiment
   worth trying is classic TrickyStore with the current Yurikey70 keybox and
   `target.txt` scoped to GMS/vending, with a full backup. Expect failure on
   Android 17; do not lock the bootloader.
