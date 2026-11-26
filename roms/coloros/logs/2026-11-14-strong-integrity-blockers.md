# STRONG / DEVICE Integrity Blockers — sweetin ColorOS 17

**Device:** Xiaomi Redmi Note 10 Pro Max (`sweetin`), serial `dd89fda1`  
**ROM:** ColorOS 17 port, API 37, KernelSU-Next, root adb  
**Captured:** 2026-11-14 17:57–17:58 IST  
**Rule used for all evidence:** no screenshots; verdict read with `uiautomator dump` and the checker's clipboard JSON; phone unlocked; no reboots, flashing, module uninstall, data wipe, account sign-out, `keymint --webui-clear-gms-cache`, or global identity spoof.

---

## 1. TL;DR

**Current verdict:** `MEETS_BASIC_INTEGRITY` = **Pass**; `MEETS_DEVICE_INTEGRITY` = **Fail**; `MEETS_STRONG_INTEGRITY` = **Fail**. Raw JSON has only `MEETS_BASIC_INTEGRITY` in `deviceRecognitionVerdict`.

**Single-sentence answer:** No Google-trusted, hardware-backed TEE keybox is available to OMK: Yurikey70 is structurally valid but Duck reports `trust_verified:false` / `revocation_checked:false`, and Play still returns only BASIC; at the same time PIF v4.9's in-process property virtualization is unavailable on this ROM, the real command line is still `verifiedbootstate=orange`/`selinux=permissive`, and the ROM fingerprint is a `Starlight-test` build, so neither the keybox nor the prop-spoofing path can produce a DEVICE/STRONG verdict.

**Most likely root cause, in one line:** The only missing hard requirement is a **valid, non-revoked, Google-signed TEE keybox**; everything else is either secondary (PIF prop virtualization, ROM certification, SELinux) or cosmetic/lying props.

---

## 2. Current verdict (raw JSON)

Last captured raw response, read without a screenshot:

```bash
adb -s dd89fda1 shell 'cat /sdcard/Download/Nekogram/integrity/clipboard.txt'
# file mtime: 2026-11-14 16:03:28 +0530, size 1071 bytes
# requestDetails.timestampMillis: 1794652253846
# that is 2026-11-14 10:30:53 UTC = 16:00:53 IST
```

```json
{
    "requestDetails": {
        "requestPackageName": "gr.nikolasspyr.integritycheck",
        "timestampMillis": "1794652253846",
        "nonce": "uWI3TKSlOQm3JpcAwbsdnnrvKw8LuLTaAea7lUY4k3RA4UJYbA=="
    },
    "appIntegrity": {
        "appRecognitionVerdict": "PLAY_RECOGNIZED",
        "packageName": "gr.nikolasspyr.integritycheck",
        "certificateSha256Digest": [
            "F5UrXPhnBbreh3Q_WjMe_kyYK_tNoNL9XXC_wjXPeeM"
        ],
        "versionCode": "22"
    },
    "deviceIntegrity": {
        "deviceRecognitionVerdict": [
            "MEETS_BASIC_INTEGRITY"
        ],
        "recentDeviceActivity": {
            "deviceActivityLevel": "LEVEL_1"
        },
        "deviceAttributes": {
            "sdkVersion": 37
        }
    },
    "accountDetails": {
        "appLicensingVerdict": "LICENSED"
    },
    "environmentDetails": {
        "playProtectVerdict": "NO_ISSUES",
        "appAccessRiskVerdict": {
            "appsDetected": [
                "KNOWN_INSTALLED",
                "UNKNOWN_CONTROLLING"
            ]
        }
    }
}
```

The current UI after the later OMK/PIF experiments is the same verdict:

```bash
adb -s dd89fda1 shell 'uiautomator dump /sdcard/ev_ui2.xml >/dev/null 2>&1'
grep -oE 'content-desc="(Pass|Fail)"|text="MEETS_[A-Z_]+"' /sdcard/ev_ui2.xml
```

```text
content-desc="Pass"
text="MEETS_BASIC_INTEGRITY"
content-desc="Fail"
text="MEETS_DEVICE_INTEGRITY"
content-desc="Fail"
text="MEETS_STRONG_INTEGRITY"
```

> The JSON above predates the final OMK scoop restore by about two hours. A fresh JSON could not be copied because the checker's JSON dialog is a separate accessibility window that `uiautomator dump` does not expose; the on-screen verdict was re-read instead. The verdict did not change.

---

## 3. Every blocker

### 3.1 Real bootloader state is unlocked/orange; only the `ro.*` props say locked/green

**Symptom:** Play Store/Play Integrity treats the device as an unlocked bootloader device even though `getprop` says locked/green.

**Evidence actually run:**

```bash
adb -s dd89fda1 shell 'cat /proc/cmdline'
```

```text
... androidboot.selinux=permissive androidboot.verifiedbootstate=orange
androidboot.keymaster=1 ... androidboot.secureboot=1 ...
```

There is **no `androidboot.flash.locked=1`** anywhere in `/proc/cmdline`.

```bash
adb -s dd89fda1 shell 'getprop ro.boot.verifiedbootstate; getprop ro.boot.flash.locked;
getprop ro.boot.vbmeta.device_state; getprop ro.boot.selinux; getprop ro.boot.veritymode;
getprop ro.secureboot.lockstate; getprop vendor.boot.verifiedbootstate'
```

```text
green
1
locked
enforcing
enforcing
locked
green
```

`getenforce` (the real SELinux state) returns **Permissive** and `/sys/fs/selinux/enforce` is `0`; see 3.3.

**Why it blocks STRONG:** Play Integrity's hardware attestation reads the bootloader/verified-boot state from the TEE/kernel command line, not from `ro.boot.*` properties. The props are PIF/OMK compatibility lies; the actual kernel command line is still orange/unlocked. A DEVICE/STRONG verdict needs the hardware attestation record to say locked/green, or a valid keybox whose attestation says locked/green.

**What a fix would require:** Either (a) actually lock the bootloader (not allowed; normally wipes data) or (b) use a valid Google-trusted TEE keybox that contains a locked/green attestation record. A pure prop change cannot fix this path.

**Fixable on this device:** (b) is the only practical route, and it requires a valid hardware keybox. (a) is not acceptable under the task constraints.

**Play Store message:** A Play Store bootloader-lock/certification message was seen earlier, but its exact text was not captured and is **UNVERIFIED**. The verified hardware evidence is the `/proc/cmdline` line above.

---

### 3.2 Split between `ro.*` compatibility props and the real hardware attestation path

**Symptom:** The device looks “locked/green” to ordinary apps and to `getprop`, but Play Integrity still fails DEVICE.

**Evidence:**

- `getprop ro.boot.verifiedbootstate` = `green`, `ro.boot.flash.locked` = `1`, `ro.boot.vbmeta.device_state` = `locked`, `ro.secureboot.lockstate` = `locked`.
- `/proc/cmdline` = `androidboot.verifiedbootstate=orange`, `androidboot.selinux=permissive`, no `flash.locked`.
- OMK config explicitly forces the attestation values (see 3.8): `[trust] device_locked = true`, `verified_boot_state = true`.
- PIF `post-fs-data.sh` also sets `ro.boot.verifiedbootstate green`, `ro.boot.flash.locked 1`, etc.

**Why it blocks STRONG:** The props only affect Java/native code that reads properties. Google's server verifies the signed attestation certificate chain, including the `verifiedBootState`/`deviceLocked` authorization list that the TEE/keybox signed. A prop value is not in that signed record. Without a keybox that signs the desired record, the server still sees the real hardware state.

**What a fix would require:** A keybox with a TEE attestation key whose certificate chain is trusted by Google, plus OMK patching the attestation record to locked/green. Prop spoofing alone is insufficient.

**Fixable on this device:** Only with a valid keybox; not with props.

---

### 3.3 SELinux is really permissive; the `ro.boot.selinux=enforcing` property is a lie

**Symptom:** `getprop ro.boot.selinux` says `enforcing`, but the kernel actually booted permissive.

**Evidence:**

```bash
adb -s dd89fda1 shell 'getenforce; cat /sys/fs/selinux/enforce; getprop ro.boot.selinux'
```

```text
Permissive
0
enforcing
```

- `/proc/cmdline` contains `androidboot.selinux=permissive`.
- Boot log has **147** `avc:` lines, not ~500:

```bash
adb -s dd89fda1 shell 'su -c "grep -c avc: /data/adb/starlight_enforce/boot_logcat.log"'
```

```text
147
```

- Current logcat has **2** `avc:` lines:

```bash
adb -s dd89fda1 shell 'logcat -d -b all 2>/dev/null | grep -c "avc: denied"'
```

```text
2
```

> The earlier “~500 avc: denied” figure is **not reproduced**. The only boot log available on disk shows 147 lines and the current log shows 2; mark the 500 figure UNVERIFIED.

**Why it blocks STRONG:** Play Integrity's device-integrity evaluation can see permissive SELinux through DroidGuard/attestation and through the kernel command line. It is a strong signal of a modified/unlocked device. Even a perfect keybox may be rejected if the server correlates permissive SELinux.

**What a fix would require:** Boot with `androidboot.selinux=enforcing` and an enforcing policy (or a kernel cmdline override), plus fixing the 147 denials. On this port the `starlight_selinux_permissive` module and/or the boot image enforces permissive; changing it requires boot image/flash work, which is out of scope here.

**Fixable on this device:** Not without flashing/boot-image changes.

---

### 3.4 The ROM is not a Play-certified manufacturer image

**Symptom:** `appIntegrity` is `PLAY_RECOGNIZED` (the checker itself is recognized), but the device is not a certified Google image.

**Evidence:**

```bash
adb -s dd89fda1 shell 'getprop ro.build.fingerprint; getprop ro.build.tags; getprop ro.build.type'
```

```text
Redmi/sweetin/sweetin:17/CP2A.260605.016/Starlight-test:user/release-keys
release-keys
user
```

The build ID/name is `Starlight-test`, not a Google-certified Pixel build. `/data/system/gms_certified_props.json` is a stale Pixel 6a canary identity (see 3.13), not the actual ROM.

**Why it blocks STRONG:** `MEETS_DEVICE_INTEGRITY` requires a Play-certified device identity; a custom `Starlight-test` build is not certified. PIF tries to replace the identity, but its in-process property virtualization is not working (3.6), and the system-wide identity is still Xiaomi/Starlight.

**What a fix would require:** A working PIF/identity spoof to a **currently certified** Pixel build, plus a valid keybox for STRONG. PIF alone may be enough for DEVICE on some devices, but not here until its property virtualization works.

**Fixable on this device:** Partially (PIF/identity), but not sufficient for STRONG without the keybox.

---

### 3.5 KernelSU-Next has no metamodule; `system/` overlays never mount

**Symptom:** Duck ToolBox's PI engine cannot use “full” mode, and APK-replacement approaches cannot work.

**Evidence:**

```bash
adb -s dd89fda1 shell 'su -c "ksud module metamodule"'
```

```text
Error: Unsupported
```

**Why it blocks STRONG:** A KernelSU metamodule is required for module `system/` overlays to be mounted over `/system` without a reboot into a different mount namespace. Duck's PI engine “full” mode and any approach that replaces a system APK/prop through a module overlay need that mount. Without it, Duck's engine is `scripts-only` / `disabled` (see 3.11), and APK replacement cannot be used.

**What a fix would require:** A KernelSU-Next build with metamodule support (or Magisk), which requires installing/replacing the root implementation and rebooting. Not allowed here.

**Fixable on this device:** Not without root-manager changes and reboot.

---

### 3.6 Zygisk Next injects `com.android.vending` and `com.google.android.gms.unstable`, but not main `com.google.android.gms`

**Symptom:** PIF/OMK are present in the Play Store and DroidGuard processes, but not in the main GMS process that performs the attestation request.

**Evidence:**

```bash
adb -s dd89fda1 shell 'for p in $(pidof com.google.android.gms com.google.android.gms.unstable com.android.vending); do
  echo "PID $p"; grep -iE "playintegrityfix|oh_my_keymint" /proc/$p/maps | head -4; done'
```

Measured result (OMK still had `com.google.android.gms` in its scoop at this point):

```text
PID 12210          # main com.google.android.gms — no PIF, no OMK
PID 12451          # com.android.vending — PIF only
.../playintegrityfix/zygisk/arm64-v8a.so
...
PID 13053          # com.google.android.gms.unstable — PIF + OMK
.../playintegrityfix/zygisk/arm64-v8a.so
.../oh_my_keymint/zygisk/arm64-v8a.so
```

**Why it blocks STRONG:** The main GMS process (`com.google.android.gms`, PID 12210 at capture time) is where some Play Integrity/attestation work starts; if neither PIF nor OMK is injected there, it can read the real Xiaomi/Starlight identity and the real unlocked/permissive state. PIF/OMK only in `gms.unstable` is not enough if the request is initiated in the main process. The exact split of work between GMS main and `gms.unstable` is version-dependent; mark the exact request path **UNVERIFIED**, but the missing injection is measured.

**What a fix would require:** A Zygisk scope/companion that injects the main GMS process as well, or a PIF/OMK version that handles this split. Changing Zygisk scope may require a reboot.

**Fixable on this device:** Possibly, but not tested without reboot; no evidence it is sufficient by itself.

---

### 3.7 PIF v4.9-inject-s reports `[PROP-VIRT] unavailable` on this ROM

**Symptom:** PIF's in-process property spoofing does not work; `getprop` still shows the real Xiaomi/Starlight identity.

**Evidence (partial / prior observation):**

- The PIF native library contains the exact log string:

```bash
strings /tmp/opencode/pif.so | grep -i 'PROP-VIRT'
```

```text
[PROP-VIRT] unavailable; property spoofing disabled for this process
[PROP-VIRT] no valid property areas found
[PROP-VIRT] property enumeration failed
...
```

- A prior run reported `[PROP-VIRT] unavailable` for the injected process. In the current capture, with `DEBUG=true`, no `PROP-VIRT` line appeared in `logcat -d -b all` or in `/data/adb`; the exact current line is **UNVERIFIED**.
- Current `getprop` still shows the real identity:

```bash
adb -s dd89fda1 shell 'getprop ro.product.model; getprop ro.product.manufacturer; getprop ro.build.fingerprint'
```

```text
M2101K6I
Xiaomi
Redmi/sweetin/sweetin:17/CP2A.260605.016/Starlight-test:user/release-keys
```

**Why it blocks STRONG:** PIF v4.9-inject-s uses in-process property virtualization rather than only `resetprop`; if `[PROP-VIRT]` is unavailable, its `spoofBuild`/`spoofProps` values never reach DroidGuard. The device stays a Starlight/Xiaomi image, so Play cannot see a certified Pixel identity.

**What a fix would require:** A PIF version that supports ColorOS 17's property-area layout, or a working `resetprop`/global identity path. Do not use a global spoof without a rollback; it is a known regression trap.

**Fixable on this device:** Not with the installed PIF v4.9 without an update/reboot; unverified whether a newer build fixes it.

---

### 3.8 OMK is a userspace injector, not real TEE/StrongBox; it advertises `SecurityLevel(1)` and routes the UID

**Symptom:** OMK claims TEE (`SecurityLevel(1)`) and uses an attestation key subject `TEE`, but the platform only exposes legacy `keymaster@4.0/4.1`; there is no `keymint` or `strongbox` HAL.

**Evidence:**

```bash
adb -s dd89fda1 shell 'lshal 2>/dev/null | grep -iE "keymaster|keymint|strongbox|gatekeeper" | head -40'
```

```text
DM,FC Y android.hardware.gatekeeper@1.0::IGatekeeper/default
DM,FC Y android.hardware.keymaster@4.0::IKeymasterDevice/default
DM,FC Y android.hardware.keymaster@4.1::IKeymasterDevice/default
FC    ? android.hardware.gatekeeper@1.0::IGatekeeper/default   762 762
X     ? android.hardware.gatekeeper@1.0::I*/* (/vendor/lib/hw/)
X     ? android.hardware.keymaster@3.0::I*/* (/vendor/lib/hw/)
```

No `keymint`, no `strongbox`, no `android.hardware.strongbox_keystore`:

```bash
adb -s dd89fda1 shell 'pm list features | grep -iE "strongbox|keymaster|keystore|remote_provisioning"'
```

```text
# no output
```

OMK log shows the claimed security level and the TEE-subject attestation key:

```bash
adb -s dd89fda1 shell 'su -c "grep -E \"SecurityLevel\\(1\\)|attestation key|ResponseCode\" /data/misc/keystore/omk/logs/keymint.log | tail -25"'
```

```text
... [INFO] kmr_ta::keys - using attestation key with subject "...TEE... 88749805f81059c50debc74e1b56a789"
... [ERROR] ... Failed to handle super encryption.
    2: src\keymaster\super_key.rs:843 Device is locked.
    3: Error::Rc(ResponseCode(2)) for AppUid(1017)
```

`ResponseCode(2)` here is the **device-locked** path (`Device is locked`), not the keybox failure; after unlock, key generation succeeds. The later `getKeyEntry` failure is the keybox/entry problem:

```bash
adb -s dd89fda1 shell 'su -c "grep -E \"getKeyEntry failed|generateKey failed\" /data/misc/keystore/omk/logs/injector.log | tail -10"'
```

```text
... [WARN] ... OMK getKeyEntry failed for uid=10327 ...: ServiceSpecific(7): ... while trying to load key info.
    4: Error::Rc(ResponseCode(7)); returning OMK error
```

**Why it blocks STRONG:** OMK is a userspace keymaster/keymint interposer. It can make a keybox look like a TEE key, but it cannot create a Google-trusted TEE key. The real platform is legacy `keymaster@4.1` (`km_compat`), and OMK is the only “TEE” surface. Play's server ultimately checks the certificate chain, not the `SecurityLevel(1)` label. The `getKeyEntry`/`ResponseCode(7)` failures also show the keybox-bound entry is not reliably readable.

**What a fix would require:** A valid hardware keybox plus a keymint/OMK version that persists/reads the keybox-bound entries correctly. A software keybox (OMK/TS default) produces software attestation and is expired/invalid.

**Fixable on this device:** Only with a valid TEE keybox; OMK itself is not the root cause.

---

### 3.9 Yurikey70 is structurally valid but not trusted; evokerrkey49 is corrupt

**Evidence — Yurikey70:**

```bash
adb -s dd89fda1 shell 'sha256sum /data/misc/keystore/omk/keybox.xml'
```

```text
f005433f37832860a9a595627e19d04511c6378b2725b7f88fda912f648c59eb  /data/misc/keystore/omk/keybox.xml
```

```bash
adb -s dd89fda1 shell 'su -c "/data/adb/modules/duck-toolbox/bin/duckd tee-attestation keybox /data/misc/keystore/omk/keybox.xml"'
```

```json
{"api":1,"command":"tee-attestation.keybox","data":{"artifacts":null,"report":{
 "certificate_signatures_valid":true,"input_format":"xml","keyboxes":1,
 "keys":[{"algorithm":"ecdsa","certificates":4,
 "public_key_sha256":"7e8768332f00e3ae04ba9ea20a4361d6cb106780f5bd35271c42a9a540bd6e2a",
 "valid_now":true}],
 "revocation_checked":false,
 "source_sha256":"f005433f37832860a9a595627e19d04511c6378b2725b7f88fda912f648c59eb",
 "trust_verified":false}},"error":null,"ok":true}
```

Certificate details (host `openssl` on the extracted PEMs):

```text
leaf: serial=88749805F81059C50DEBC74E1B56A789
      subject=O=TEE, CN=88749805f81059c50debc74e1b56a789
      issuer=O=Google LLC, CN=Droid CA3
      notBefore=Nov 11 06:14:42 2026 GMT
      notAfter=Nov 25 05:44:23 2026 GMT
chain: Droid CA3 -> Droid CA2 -> Key Attestation CA1 (self-signed)
```

**Key point:** It is a 4-cert ECDSA chain to Google's Key Attestation CA1 and is valid now, but Duck's **`trust_verified` is false** and **`revocation_checked` is false**. That means Duck cannot prove it is non-revoked; Play's result (only BASIC) is consistent with revocation/untrust.

**Evidence — evokerrkey49:**

```bash
adb -s dd89fda1 shell 'sha256sum /data/misc/keystore/omk/keybox.xml.bak'
```

```text
2a4cd97a0359e020a5d305e159b8ca02da61f2a4ae9e47488360b1762fd7aa52  /data/misc/keystore/omk/keybox.xml.bak
```

```bash
adb -s dd89fda1 shell 'su -c "/data/adb/modules/duck-toolbox/bin/duckd tee-attestation keybox /data/misc/keystore/omk/keybox.xml.bak"'
```

```json
{"api":1,"command":"tee-attestation.keybox","data":null,
 "error":{"code":"invalid_keybox",
 "message":"expected one complete keybox XML with matching counts, PEM keys and certificate chains"},
 "ok":false}
```

**Why it blocks STRONG:** A keybox is the root of the attestation chain. Yurikey70 is the only structurally valid one, and it is untrusted/revocation-unverified. evokerr cannot be loaded at all. Without a trusted keybox, OMK can only produce a software/untrusted chain; Play returns BASIC.

**What a fix would require:** A fresh, **non-revoked, Google-signed TEE keybox** whose leaf is valid and whose chain is accepted by Play. Replacing the file requires a backup and an OMK restart; it is not fixable by editing Yurikey70.

**Fixable on this device:** Only if a valid keybox is obtained from a legitimate source. The leaf expires **2026-11-25**, so even Yurikey70 has ~11 days left.

---

### 3.10 `duckd rkp-device provision` cannot mint a Google-trusted identity

**Symptom:** The device cannot use Remote Key Provisioning to get a Google-trusted key.

**Evidence:**

```bash
adb -s dd89fda1 shell 'service list | grep -iE "remote_provisioning|keymaster|keymint"'
```

```text
284  remote_provisioning: [android.security.rkp.IRemoteProvisioning]
```

```bash
adb -s dd89fda1 shell 'lshal 2>/dev/null | grep -iE "remote_provisioning|keymaster|keymint"'
```

```text
DM,FC Y android.hardware.keymaster@4.0::IKeymasterDevice/default
DM,FC Y android.hardware.keymaster@4.1::IKeymasterDevice/default
# no remote_provisioning HAL line
```

```bash
adb -s dd89fda1 shell 'su -c "timeout 25 /data/adb/modules/duck-toolbox/bin/duckd rkp-device provision --acknowledge-limitations"'
```

```json
{"api":1,"command":"rkp-device.provision","data":null,
 "error":{"code":"all_methods_failed",
 "message":"all available issuance methods failed: v2 [ta_transport_error]: KeyMint transport failed: worker exited with signal: 6 (SIGABRT); vendor ABI may be incompatible; v1 [ta_transport_error]: KeyMint transport failed: V1 AIDL: java.io.IOException: RKP default service is unavailable; v1-native [ta_transport_error]: ... SIGABRT; vendor ABI may be incompatible"},
 "ok":false}
```

**Why it blocks STRONG:** RKP is the legitimate way to get a fresh Google-trusted key, but the RKP HAL is not exposed (`lshal` has no remote_provisioning) and the transport aborts on this vendor ABI. A **local RKP server cannot mint Google-trusted certs**; trust is anchored in Google's root, so a self-run server only produces untrusted certs.

**What a fix would require:** A working Qualcomm RKP TA / `remote_provisioning` HAL compatible with this vendor image. Not present. Do not expect a local server to help.

**Fixable on this device:** No, without vendor firmware/TA work.

---

### 3.11 TEESimulator and TrickyStore 1.4.1 are dead ends here

**Symptom:** TEESimulator does not support the legacy HIDL `keymaster@4.1`/`km_compat` path; TrickyStore 1.4.1 is only claimed for Android 16, while this device is API 37.

**Evidence:**

- `lshal` above shows only `android.hardware.keymaster@4.0` and `@4.1`; no AIDL `keymint` service. This is the legacy HIDL path.
- Upstream TEESimulator issue **#216** reports this legacy `keymaster@4.1`/`km_compat` path as unsupported (external reference; URL in the docs).
- TrickyStore 1.4.1 (`245-72b2e84-release`) targets Android 16; TrickyStoreOSS issue **#120** reports Android 17 `keystore2` injection failures (external reference).
- The prepared `strong/Starlight-TrickyStore-STRONG-1.4.1.zip` was **not flashed**; there is no on-device result.

**Why it blocks STRONG:** TrickyStore/TEESimulator are alternative keystore interceptors; both need a compatible keymint/keystore2 path and a valid keybox. This device has neither a modern keymint HAL nor a valid keybox. Installing them would also require a reboot and would conflict with OMK.

**What a fix would require:** A TrickyStore/TEESimulator version with Android 17/keystore2 and legacy `km_compat` support, plus a valid keybox, plus a reboot. Not available/tested.

**Fixable on this device:** No with current versions; **do not retry** the prepared zip without a new upstream build and a rollback plan.

---

### 3.12 `appAccessRiskVerdict` flags are environment signals, not the DEVICE/STRONG gate

**Symptom:** Raw JSON has:

```json
"appAccessRiskVerdict": { "appsDetected": ["KNOWN_INSTALLED", "UNKNOWN_CONTROLLING"] }
```

**Evidence:**

```bash
adb -s dd89fda1 shell 'settings get secure enabled_accessibility_services'
```

```text
com.starlight.aboutlink/com.starlight.aboutlink.AboutLinkService
```

```bash
adb -s dd89fda1 shell 'pm list packages -i | grep -E "duckdetector|keyattestation|integritycheck|mark.via|aboutlink|ksunext|dolby"'
```

```text
package:gr.nikolasspyr.integritycheck  installer=com.android.vending
package:com.starlight.aboutlink  installer=null
package:mark.via.gp  installer=com.android.vending
package:org.lunaris.dolby  installer=null
package:com.rifsxd.ksunext  installer=com.android.shell
```

**Most likely candidates:** `com.starlight.aboutlink` (sideloaded accessibility service, installer `null`) is the strongest `UNKNOWN_CONTROLLING` candidate; `mark.via.gp`, `gr.nikolasspyr.integritycheck`, and `com.rifsxd.ksunext` are `KNOWN_INSTALLED` candidates. The exact flag-to-package mapping is **UNVERIFIED**.

**Why it blocks STRONG:** It **does not** directly block `MEETS_DEVICE_INTEGRITY`/`MEETS_STRONG_INTEGRITY`. It is an `environmentDetails` signal (accessibility/overlay risk), not part of `deviceRecognitionVerdict`. It may affect Play Protect or app-specific policies, but it is not the reason the device verdict is BASIC. Treat it as secondary; do not disable accessibility services blindly.

**What a fix would require:** If desired, disable the unknown controlling accessibility service and uninstall unknown apps, but that will not by itself produce DEVICE/STRONG.

**Fixable on this device:** Yes, but irrelevant to the core blocker.

---

### 3.13 Checker installer attribution is currently correct; `pm set-installer` fails

**Symptom:** `PLAY_RECOGNIZED`/`LICENSED` require the checker to be attributed to the Play Store installer.

**Evidence:**

```bash
adb -s dd89fda1 shell 'dumpsys package gr.nikolasspyr.integritycheck | grep -E "versionName|versionCode|installerPackageName|lastUpdateTime|signatures"'
```

```text
versionCode=22 minSdk=21 targetSdk=36
versionName=2.2
lastUpdateTime=2026-11-14 15:57:30
installerPackageName=com.android.vending
signatures=PackageSignatures{... signatures:[f07cca2b], ...}
```

```bash
adb -s dd89fda1 shell 'pm list packages -i | grep gr.nikolasspyr.integritycheck'
```

```text
package:gr.nikolasspyr.integritycheck  installer=com.android.vending
```

`pm set-installer` cannot repair it on this build:

```bash
adb -s dd89fda1 shell 'su -c "pm set-installer gr.nikolasspyr.integritycheck com.android.vending"'
```

```text
Exception occurred while executing 'set-installer':
java.lang.SecurityException: Unknown calling UID: 0
 at com.android.server.pm.PackageManagerService...setInstallerPackageName...
```

**Why it matters:** It is currently **not** a blocker: the JSON is `PLAY_RECOGNIZED` and `LICENSED`, and the installer is `com.android.vending`. But it is fragile: any reinstall without `-i com.android.vending` will break `PLAY_RECOGNIZED`/licensing. The correct command is:

```bash
adb install-multiple -r -i com.android.vending <base.apk> [split.apk ...]
```

**Fixable on this device:** Already correct; preserve it. Do not use `pm set-installer` (it throws `SecurityException: Unknown calling UID: 0`).

---

### 3.14 Stale `/data/system/gms_certified_props.json` identity mismatch

**Symptom:** A stale Pixel 6a canary identity is stored at `/data/system/gms_certified_props.json`, while the current PIF config is a stable Pixel 6a build and the real props are Xiaomi/Starlight.

**Evidence:**

```bash
adb -s dd89fda1 shell 'ls -l /data/system/gms_certified_props.json; head -c 700 /data/system/gms_certified_props.json'
```

```text
-rw-r--r-- 1 system system 417 2026-11-14 09:44 /data/system/gms_certified_props.json
{"MANUFACTURER":"Google","MODEL":"Pixel 6a",
 "FINGERPRINT":"google/bluejay_beta/bluejay:CANARY/ZP11.260918.007/16484274:user/release-keys",
 "BRAND":"google","PRODUCT":"bluejay_beta","DEVICE":"bluejay",
 "VERSION.RELEASE":"16","ID":"ZP11.260918.007","TYPE":"user","TAGS":"release-keys",
 "VERSION.SECURITY_PATCH":"2026-10-05","VERSION.DEVICE_INITIAL_SDK_INT":"32"}
```

Current PIF config is different:

```bash
adb -s dd89fda1 shell 'cat /data/adb/pif.prop'
```

```text
FINGERPRINT=google/bluejay/bluejay:17/CP4A.261105.040.A1/16581829:user/release-keys
MANUFACTURER=Google
MODEL=Pixel 6a
SECURITY_PATCH=2026-11-05
DEVICE_INITIAL_SDK_INT=32
spoofBuild=true
spoofProps=true
spoofProvider=false
spoofSignature=false
spoofVendingBuild=true
spoofVendingSdk=false
DEBUG=false
```

**Why it matters:** GMS/Play may use the cached `gms_certified_props.json` identity instead of the current PIF config. A canary Pixel 6a identity with `VERSION.RELEASE=16` on an API 37 device is inconsistent with the stable build in PIF and with the actual ROM. It can cause certification/integrity failures even if PIF is otherwise correct. Exact GMS precedence is **UNVERIFIED**, but the mismatch is measured.

**What a fix would require:** Regenerate or remove the stale cache in a controlled way (e.g., clear only the relevant GMS/Play Store cache after a fresh PIF config), then re-check. Do not blindly delete it without a backup; it may be recreated by the ROM.

**Fixable on this device:** Possibly; not tested. This is lower priority than the keybox.

---

### 3.15 The phone must be unlocked for every check; lock-state errors are real

**Evidence:** OMK's keymint log shows a locked-device failure and a successful unlocked operation:

```text
2026-11-14 12:07:50 UTC ... [ERROR] ... Failed to handle super encryption.
    2: src\keymaster\super_key.rs:843 Device is locked.
    3: Error::Rc(ResponseCode(2)) for AppUid(1017)
2026-11-14 12:08:43 UTC ... audit ... success=1 alias_present=true owner=10327
```

The `ResponseCode(2)` above is the **device-locked** path, not a keybox rejection. The exact auth-token errors `-26`/`-30` were reported earlier but are **not present in the current logs**; mark them **UNVERIFIED**. The practical rule stands: unlock the phone before every Play Integrity check.

**Why it blocks STRONG:** If the device is locked, keystore operations that need the super key fail; Play Integrity returns an auth/attestation error instead of a verdict. This is not a permanent blocker if the phone is unlocked.

**What a fix would require:** Unlock the phone; keep it unlocked for the ~25 s check.

**Fixable on this device:** Yes, trivially.

---

### 3.16 Patch clock is **not** the blocker

**Evidence:**

```bash
adb -s dd89fda1 shell 'getprop ro.build.version.security_patch; getprop ro.vendor.build.security_patch; date'
```

```text
2026-09-01
2026-09-01
Sat Nov 14 17:57:12 IST 2026
```

Both OS and vendor patch levels are **2026-09-01**, about 74 days before the check (2026-11-14). This is recent; the STRONG patch-clock requirement is not the reason for failure. **Explicitly remove this false lead.**

**Fixable:** N/A.

---

### 3.17 Adding `com.google.android.gms` to OMK's scoop routes the whole GMS UID and can break Play Store licensing

**Symptom:** During the experiment, GMS was added to OMK's scoop to make OMK serve Play Integrity. It did serve GMS, but Play still returned BASIC, and routing the shared UID risks breaking the Play Store's Keystore-backed account tokens.

**Evidence — OMK served GMS (experiment log):**

```text
... service_method=GenerateKey ... packages=Some(["com.google.android.gms"]) allowed=Some(true) reason=Some(Allowed)
... service_method=GetKeyEntry ... packages=Some(["com.google.android.gms"]) allowed=Some(true) reason=Some(Allowed)
... [WARN] OMK getKeyEntry failed for uid=10327 ...: ServiceSpecific(7) ... Error::Rc(ResponseCode(7))
```

**Evidence — Play Store is not in scope (current restored config):**

```text
... service_method=GetSecurityLevel uid=10209 ... packages=Some(["com.android.vending"])
    allowed=Some(false) reason=Some(RejectedNotInScope)
... security_level_method=GenerateKey ... packages=["com.android.vending"]
    allowed=false reason=RejectedNotInScope ... routing request to System
```

**Why it blocks STRONG:** OMK's filter selects a package, but because GMS and Play Store share resources/UID-level state, routing GMS's keystore calls through OMK can break Play Store account/token operations. The current safe config excludes Google packages entirely (`scoop` only has `com.eltavine.duckdetector` and `io.github.vvb2060.keyattestation`), so Play Store uses System keymaster and licensing works (`LICENSED`). If a valid keybox is obtained, the correct scope is likely **`com.google.android.gms` only, never `com.android.vending`**, but that is **UNVERIFIED** and must be tested against licensing.

**What a fix would require:** Add only `com.google.android.gms` (not Vending) after a valid keybox; verify `appLicensingVerdict` remains `LICENSED`; keep a backup of `injector.toml`.

**Fixable on this device:** Partially; the scoop change is reversible, but without a valid keybox it does not help.

---

### 3.18 `device_locked=false` / `verified_boot_state=false` produces ErrorCode -33 (prior, unverified)

A prior experiment set OMK's `[trust]` values false and reportedly produced `ErrorCode -33`. That exact run is **not in the current logs**; mark it **UNVERIFIED**. The current config deliberately sets:

```toml
[trust]
device_locked = true
verified_boot_state = true
boot_patchlevel = "auto"
os_patchlevel = "auto"
security_patch = "auto"
vb_hash = "auto"
vb_key = "auto"
```

Do not set these false; it can only make attestation worse. This is not a separate blocker once the keybox is valid.

---

## 4. What is already fixed / working (do not regress)

The licensing/attribution chain is currently healthy:

- `appIntegrity.appRecognitionVerdict` = `PLAY_RECOGNIZED`.
- `accountDetails.appLicensingVerdict` = `LICENSED`.
- Checker package: `versionCode=22`, `versionName=2.2`, `installerPackageName=com.android.vending`.
- `pm list packages -i` shows `installer=com.android.vending`.
- Play Store/Play Protect: `playProtectVerdict` = `NO_ISSUES`.

**Repair chain that produced this state (earlier actions; not all re-run in this capture):**

1. Clear only the Play Store cache (never clear GMS data).
2. Accept the Play Store ToS.
3. Re-sign in to the existing Google account (no sign-out).
4. Reinstall the checker with Play installer attribution:
   `adb install-multiple -r -i com.android.vending <base.apk> [splits]`.
5. Keep OMK's `scoop` **excluding Google packages**; currently only `com.eltavine.duckdetector` and `io.github.vvb2060.keyattestation`.
6. Keep the real device identity for the ROM; do **not** set a global Google identity.
7. Keep the lock-compat props (`ro.boot.flash.locked=1`, `ro.boot.verifiedbootstate=green`, `ro.boot.vbmeta.device_state=locked`, `ro.boot.selinux=enforcing`) — they are cosmetic but some apps read them.

**Regression traps:**

- Reinstalling the checker without `-i com.android.vending` → loses `PLAY_RECOGNIZED`/licensing.
- Adding `com.android.vending` to OMK's scoop → breaks Play Store keystore/account tokens.
- Adding `com.google.android.gms` to OMK's scoop without a valid keybox → Play still BASIC, plus UID/token risk.
- Clearing GMS data / signing out → loses licensing; do not.
- Global identity spoof (`resetprop` all `ro.product.*`) → may break Play Store/OEM features and is hard to roll back; do not.
- Changing `keybox.xml` without a backup → cannot restore; always copy first.
- `pm set-installer` → throws `SecurityException: Unknown calling UID: 0`; do not use.
- Rebooting/OTA with the current permissive boot image and module stack → may re-apply the old `starlight_selinux_permissive` module; check before/after.
- Yurikey70 leaf expires **2026-11-25**; after that even the structural validity check fails.

---

## 5. Dead ends already tested (do not retry)

| # | Combination | Measured result | Notes |
|---|-------------|-----------------|-------|
| 1 | Real TEE + real props (no keybox) | BASIC only; DEVICE/STRONG Fail | Raw JSON above; `deviceRecognitionVerdict` only BASIC. |
| 2 | Real TEE + global canary spoof | BASIC only; DEVICE/STRONG Fail | Canary identity in `/data/system/gms_certified_props.json`; no DEVICE. |
| 3 | OMK + Yurikey70 + canary identity | BASIC only; DEVICE/STRONG Fail | GMS added to OMK scoop; OMK logs `allowed=Some(true)`, `getKeyEntry failed ResponseCode(7)`; Play still BASIC. |
| 4 | OMK + Yurikey70 + `force_skip_system_biometric_hat_verification=false` | BASIC only | Current `config.toml` has `force_skip...=false`; still fails. |
| 5 | OMK injector disabled | BASIC only | Prior run; exact current log not captured — **UNVERIFIED** but consistent. |
| 6 | `device_locked=false` / `verified_boot_state=false` | `ErrorCode -33` (reported) | Prior run; not in current logs — **UNVERIFIED**. Do not retry. |
| 7 | evokerrkey49 keybox | Rejected as `invalid_keybox` | Exact Duck output in 3.9. |
| 8 | Global identity spoof + store unlicensed | Licensing/`PLAY_RECOGNIZED` failure | Prior run; exact JSON not captured — **UNVERIFIED**. Do not retry. |
| 9 | OMK + GMS scoop + stable Pixel 6a PIF | BASIC only; DEVICE/STRONG Fail | Current experiment; `uiautomator` Pass/Fail/Fail. |
| 10 | OMK excludes Google + stable Pixel 6a PIF | BASIC only; DEVICE/STRONG Fail | Current safe config; `uiautomator` Pass/Fail/Fail. |
| 11 | TrickyStore 1.4.1 prepared zip | Not flashed | No on-device result; blocked by API 37/legacy HIDL and keybox. |

**Do not retry:** repeated OMK scoop experiments without a new keybox; global spoof; `pm set-installer`; flashing the prepared TrickyStore zip without a new upstream build and rollback; `keymint --webui-clear-gms-cache`.

---

## 6. Open questions for Claude

1. **Is Yurikey70 actually revoked?** Duck says `trust_verified:false`, `revocation_checked:false`; Play returns BASIC. Can you check the leaf serial `88749805F81059C50DEBC74E1B56A789` (or the public-key SHA-256 `7e8768…`) against Google's current revocation list, and state whether a non-revoked keybox is realistically obtainable?  
   *Evidence:* keybox inspector output in 3.9; leaf valid until 2026-11-25.

2. **Why does OMK's `getKeyEntry` return `ResponseCode(7)` after a successful `GenerateKey`?** Is this a keybox-bound entry persistence bug, a keybox identity mismatch, or expected after an OMK restart?  
   *Evidence:* `injector.log` lines in 3.8/3.17; `retire_stale_keybox_bound_keys=false`.

3. **Can PIF v4.9-inject-s work on ColorOS 17 at all?** The `[PROP-VIRT] unavailable` report suggests the property-area layout is unsupported. Is there a newer PIF (or a scripts-only mode) that works without a reboot?  
   *Evidence:* PIF binary strings; real `getprop` still Xiaomi/Starlight; no current `PROP-VIRT` log at `DEBUG=true` (UNVERIFIED).

4. **Is the main `com.google.android.gms` process supposed to be injected?** Current maps show PIF/OMK only in `com.android.vending` and `com.google.android.gms.unstable`; main GMS has neither. Is that normal for this GMS version, or the reason the request sees real props?  
   *Evidence:* PID/maps output in 3.6.

5. **Can OMK serve `com.google.android.gms` without breaking Play Store tokens/licensing?** We saw `com.android.vending` `RejectedNotInScope` → System and `LICENSED`; adding GMS did not obviously break it, but the UID risk is real. What is the correct scope for a valid keybox?  
   *Evidence:* OMK logs in 3.17.

6. **Does Play Integrity require actual hardware locked/green even with a valid keybox?** If the keybox signs `deviceLocked=true`/`verifiedBootState=green`, is the real `/proc/cmdline` orange state still visible to Play?  
   *Evidence:* `cmdline` and OMK `[trust]` in 3.1/3.8.

7. **What is the exact source of `UNKNOWN_CONTROLLING`?** Is it `com.starlight.aboutlink` (accessibility service, installer `null`) or another app? Does it matter for DEVICE/STRONG?  
   *Evidence:* a11y list and package list in 3.12; likely **not** the verdict gate.

8. **Can the stale `/data/system/gms_certified_props.json` be safely regenerated?** It is a canary Pixel 6a identity (mtime 09:44) while PIF is stable. What is the correct, reversible way to refresh it without clearing GMS data?  
   *Evidence:* file content in 3.14.

9. **Is there a non-flashing way to make SELinux enforcing?** The kernel cmdline says permissive; `getenforce` is Permissive. Does Play Integrity actually reject permissive if a valid keybox is present?  
   *Evidence:* 3.3; 147 boot-log avc lines.

10. **What would a minimal valid stack look like on this exact hardware?** Specifically: OMK version/config, keybox requirements, PIF version/fingerprint, Zygisk scope, and whether TrickyStore is viable at API 37.  
    *Evidence:* 3.8–3.11 and 7 below.

**Promising route not fully tested:** Obtain a fresh non-revoked TEE keybox, put it at `/data/misc/keystore/omk/keybox.xml` with a backup, add **only** `com.google.android.gms` to OMK's scoop (not `com.android.vending`), restart OMK, unlock the phone, force-stop GMS/checker, and re-check. This is the only route that can plausibly reach STRONG; without a trusted keybox it will keep returning BASIC.

---

## 7. What a working STRONG/DEVICE setup would look like on this hardware

A minimal stack that could produce DEVICE/STRONG (assuming a valid keybox is available):

1. **Root:** KernelSU-Next with a metamodule-capable build (or Magisk) so `system/` overlays and APK replacement work; otherwise Duck “full” mode and any overlay approach are impossible.
2. **Zygisk:** Zygisk Next 1.5.2+ with scope that injects **both** `com.google.android.gms` and `com.google.android.gms.unstable` (and `com.android.vending` only if needed for licensing; avoid OMK on Vending).
3. **PIF:** PIF v4.9-inject-s or newer with a **stable, currently certified Pixel fingerprint** (the current `/data/adb/pif.prop` uses `google/bluejay/bluejay:17/CP4A.261105.040.A1/16581829:user/release-keys`, patch `2026-11-05`), and working `PROP-VIRT` or a scripts-only/global property path. PIF must actually spoof `ro.product.*`/`ro.build.*` in the DroidGuard process.
4. **OMK:** OMK 1.3.5+ with `backend="injector"`, `[trust] device_locked=true`, `verified_boot_state=true`, and a **valid, non-revoked TEE keybox** at `/data/misc/keystore/omk/keybox.xml`. `injector.toml` should include **`com.google.android.gms` only** (plus any test app), not `com.android.vending`. `allow_unknown_package=false` is fine.
5. **Keybox:** A Google-signed TEE keybox whose leaf is valid now and not revoked; Yurikey70 is structurally valid but `trust_verified:false` and expires 2026-11-25. A software keybox (OMK/TS default) cannot pass STRONG.
6. **Props:** Keep the cosmetic lock props (`ro.boot.flash.locked=1`, `ro.boot.verifiedbootstate=green`, `ro.boot.vbmeta.device_state=locked`, `ro.boot.selinux=enforcing`), but do not rely on them; the real fix is the keybox/attestation.
7. **SELinux:** Ideally enforcing (`androidboot.selinux=enforcing`) and no permissive denials. On this port that requires boot-image/flash work; without it, Play may still reject.
8. **Play Store:** Checker installed with `-i com.android.vending`; OMK scoop excludes Vending; `appLicensingVerdict=LICENSED`; no global identity spoof.
9. **Boot sequence:** OMK `post-fs-data` starts keymint and loads the keybox; `service.sh` starts the injector; PIF `post-fs-data` applies props; Zygisk injects the target processes; GMS makes the integrity request; Play validates the attestation chain. A reboot is normally required for PIF post-fs-data and Zygisk scope changes, but the task currently forbids rebooting.

**Hard truth:** On this device, steps 1 (metamodule), 4/5 (valid keybox), and 7 (enforcing SELinux) are not achievable with the current no-flash/no-reboot constraints. The keybox is the single largest missing piece.

---

## 8. Copy of the relevant device state

### 8.1 Props and kernel

```bash
adb -s dd89fda1 shell 'getprop ro.product.model; getprop ro.product.manufacturer;
getprop ro.build.fingerprint; getprop ro.build.version.release; getprop ro.build.version.sdk;
getprop ro.build.version.security_patch; getprop ro.vendor.build.security_patch;
getprop ro.boot.verifiedbootstate; getprop ro.boot.flash.locked;
getprop ro.boot.vbmeta.device_state; getprop ro.boot.selinux; getprop ro.boot.veritymode;
getprop ro.secureboot.lockstate; getprop vendor.boot.verifiedbootstate;
getprop ro.build.tags; getprop ro.build.type'
```

```text
M2101K6I
Xiaomi
Redmi/sweetin/sweetin:17/CP2A.260605.016/Starlight-test:user/release-keys
17
37
2026-09-01
2026-09-01
green
1
locked
enforcing
enforcing
locked
green
release-keys
user
```

```bash
adb -s dd89fda1 shell 'cat /proc/cmdline'
```

```text
cgroup_disable=pressure ... androidboot.selinux=permissive
androidboot.verifiedbootstate=orange androidboot.keymaster=1
androidboot.bootdevice=1d84000.ufshc ... androidboot.serialno=dd89fda1
androidboot.secureboot=1 ... androidboot.hwversion=10.29.0 ...
```

No `androidboot.flash.locked=1`.

```bash
adb -s dd89fda1 shell 'uname -a'
```

```text
Linux localhost 4.14.357-reforge-g1137338f9583 #2 SMP PREEMPT Fri Nov 13 04:23:47 UTC 2026 aarch64 Toybox
```

### 8.2 Module list

```bash
adb -s dd89fda1 shell 'ls -1 /data/adb/modules'
```

```text
duck-toolbox
native_torch
oh_my_keymint
playintegrityfix
starlight_aod_cos17
starlight_cts_props
starlight_doubletap_lock
starlight_pi_baseline
starlight_quickshare
starlight_selinux_permissive
sweetin_coloros17_ims_radio_hidl
vortex_hybrid_controller
zygisk_lsposed
zygisksu
```

```text
playintegrityfix: Play Integrity Fix [INJECT] v4.9-inject-s (490)
oh_my_keymint: Oh My Keymint 1.3.5 (243-fe712e2-release)
duck-toolbox: Duck ToolBox 0.2.2-Stable (155)
zygisksu: Zygisk Next 1.5.2 (864-a4a72ce-release)
```

### 8.3 PIF config

```text
FINGERPRINT=google/bluejay/bluejay:17/CP4A.261105.040.A1/16581829:user/release-keys
MANUFACTURER=Google
MODEL=Pixel 6a
SECURITY_PATCH=2026-11-05
DEVICE_INITIAL_SDK_INT=32
spoofBuild=true
spoofProps=true
spoofProvider=false
spoofSignature=false
spoofVendingBuild=true
spoofVendingSdk=false
DEBUG=false
```

`/data/adb/tricky_store/pif.prop` still has a canary `ZP11.261016.008` identity; it is unused by the current PIF but is a stale mismatch.

### 8.4 OMK `config.toml`

```toml
version = 3

[main]
backend = "injector"
force_skip_system_biometric_hat_verification = false
log_level = "debug"
retire_stale_keybox_bound_keys = false
ta_control_delay_ms = [1, 4]
ta_generation_delay_ms = [6, 16]
ta_operation_delay_ms = [9, 21]

[device]
brand = "google"
device = "bluejay"
imei = ""
imei2 = ""
manufacturer = "Google"
meid = ""
model = "Pixel 6a"
overrideTelephonyProperties = true
product = "bluejay_beta"
serial = "dd89fda1"

[trust]
boot_patchlevel = "auto"
device_locked = true
os_patchlevel = "auto"
os_version = "auto"
security_patch = "auto"
vb_hash = "auto"
vb_key = "auto"
vendor_patchlevel = "auto"
verified_boot_state = true
```

### 8.5 OMK `injector.toml` (current safe config)

```toml
version = 1

scoop = [
  "com.eltavine.duckdetector",
  "io.github.vvb2060.keyattestation",
]

[main]
enabled = true
log_level = "debug"
attestation_generation_delay_ms = 0
operation_start_delay_ms = 0

[filter]
enabled = true
deny_packages = []
block_android_package = true
allow_unknown_package = false

[intercept]
get_security_level = true
get_key_entry = true
update_subcomponent = true
list_entries = true
delete_key = true
grant = true
ungrant = true
get_number_of_entries = true
list_entries_batched = true
get_supplementary_attestation_info = true
```

This is the **restored** config: Google packages are excluded. The GMS-in-scoop experiment backup is at `/data/local/tmp/pif-backup-20261114-1755/injector.with-gms.toml`.

### 8.6 Keybox inspector output

```json
{"api":1,"command":"tee-attestation.keybox","data":{
 "artifacts":null,
 "report":{"certificate_signatures_valid":true,"input_format":"xml","keyboxes":1,
 "keys":[{"algorithm":"ecdsa","certificates":4,
 "public_key_sha256":"7e8768332f00e3ae04ba9ea20a4361d6cb106780f5bd35271c42a9a540bd6e2a",
 "valid_now":true}],
 "revocation_checked":false,
 "source_sha256":"f005433f37832860a9a595627e19d04511c6378b2725b7f88fda912f648c59eb",
 "trust_verified":false}},"error":null,"ok":true}
```

`evokerrkey49.xml` (sha256 `2a4cd97a…`) returns `invalid_keybox` with the message “expected one complete keybox XML with matching counts, PEM keys and certificate chains”.

### 8.7 Duck ToolBox status

```json
{"api":1,"command":"tee-attestation.status","data":{
 "device_extraction":false,
 "keybox_formats":["auto","xml","pem"],
 "max_inline_bytes":32768,"max_input_bytes":262144,
 "mode":"offline",
 "seed_derivations":["ed25519-seed","p256-seed","p256-scalar"]}}
```

```json
{"api":1,"command":"play-integrity.status","data":{
 "state":"disabled",
 "options":{"enabled":false,"mode":"scripts-only"},
 "boot":{"active":false,"zygisk_enabled":false},
 "conflicts":["playintegrityfix"],
 "zygisk_detected":true,
 "verdict_verified":false}, "ok":true}
```

`duckd play-integrity` is disabled and conflicts with PIF; do not enable it without resolving the conflict.

### 8.8 TEE / HAL service list

```text
284  remote_provisioning: [android.security.rkp.IRemoteProvisioning]

DM,FC Y android.hardware.gatekeeper@1.0::IGatekeeper/default
DM,FC Y android.hardware.keymaster@4.0::IKeymasterDevice/default
DM,FC Y android.hardware.keymaster@4.1::IKeymasterDevice/default
FC    ? android.hardware.gatekeeper@1.0::IGatekeeper/default
X     ? android.hardware.gatekeeper@1.0::I*/* (/vendor/lib/hw/)
X     ? android.hardware.gatekeeper@1.0::I*/* (/vendor/lib64/hw/)
X     ? android.hardware.keymaster@3.0::I*/* (/vendor/lib/hw/)
X     ? android.hardware.keymaster@3.0::I*/* (/vendor/lib64/hw/)
```

No `keymint`, no `strongbox`, no `remote_provisioning` HAL line in `lshal`.

### 8.9 SELinux denial counts

```bash
adb -s dd89fda1 shell 'su -c "grep -c avc: /data/adb/starlight_enforce/boot_logcat.log"'
# 147
adb -s dd89fda1 shell 'logcat -d -b all 2>/dev/null | grep -c "avc: denied"'
# 2
```

`getenforce` = `Permissive`; `/sys/fs/selinux/enforce` = `0`; `ro.boot.selinux` property = `enforcing` (a lie).

### 8.10 Current checker package

```text
versionCode=22 minSdk=21 targetSdk=36
versionName=2.2
lastUpdateTime=2026-11-14 15:57:30
installerPackageName=com.android.vending
signatures=PackageSignatures{... signatures:[f07cca2b], ...}
```

```text
package:gr.nikolasspyr.integritycheck  installer=com.android.vending
```

`pm set-installer` throws `java.lang.SecurityException: Unknown calling UID: 0`.

---

**Bottom line for Claude:** The device is already BASIC and licensed; the only credible path to DEVICE/STRONG is a valid, non-revoked TEE keybox plus a working PIF/identity spoof and a way to make SELinux enforcing (or a keybox/attestation path that makes Play ignore permissive). The current Yurikey70 is structurally valid but untrusted and expires 2026-11-25; evokerr is corrupt; RKP/TEESimulator/TrickyStore are dead ends on this legacy `keymaster@4.1`/API 37 device. Do not retry the dead ends in section 5 without new evidence.

---

## 10. Pass-2 execution results (fixes.md action plan)

Executed 2026-11-14 18:44–19:30 IST. One change per test; no reboot, no flashing, no module install/uninstall, no `/data` wipe. Verdicts below are from command-only `uiautomator` dumps; `uiautomator` returns null root while `com.starlight.aboutlink` accessibility service is enabled, so it was disabled only for each dump and restored immediately.

### 10.1 Step 1 — overlay / Magic Mount

```bash
mount | grep -i overlay
# overlay-overlay on /product/overlay type overlay (... lowerdir=/my_region/overlay:/my_product/overlay:/my_stock/overlay:/product/overlay)
ksud module list
# every module: "mount": "false"
ls -d /data/adb/modules/*/system 2>/dev/null
# no output
cat /proc/self/mountinfo | grep -i overlay
# only the product overlay line
```

`ksud module metamodule` was previously `Unsupported`. Result: no module has a `system/` overlay to exercise KernelSU-Next Magic Mount. Blocker 3.5 is **corrected/inconclusive**, not a demonstrated bug.

### 10.2 Step 2 — Google revocation status

```bash
python3 - <<'PY'
import json, urllib.request
url='https://android.googleapis.com/attestation/status'
data=json.load(urllib.request.urlopen(urllib.request.Request(url,headers={'User-Agent':'starlight-integrity-check'}),timeout=30))
print(len(data['entries']))
print(data['entries'].get('88749805f81059c50debc74e1b56a789','not in the revoked/suspended list'))
PY
# HTTP 200; 181137 bytes; 1775 entries; not in the revoked/suspended list
```

Yurikey70 serial is **not revoked/suspended**. This closes the “Yurikey70 was revoked” hypothesis; it does not close the Play-trust question.

### 10.3 Step 3 — OMK restart + stale-key retirement

Backup: `/data/local/tmp/pi-fix-backup-20261114-184429/`.

```text
/data/misc/keystore/omk/config.toml
retire_stale_keybox_bound_keys = true
```

```text
/data/misc/keystore/omk/logs/keymint.log
found 0 stale keybox-bound keys to retire
active keybox identity updated
SecurityLevel(1)
```

Installed `io.github.vvb2060.keyattestation` v1.8.4 (`versionCode=198`, installer `null`) from GitHub release to exercise the package already in the safe OMK scoop. Fresh request:

```text
uid=10408 packages=Some(["io.github.vvb2060.keyattestation"])
allowed=Some(true) reason=Some(Allowed)
route=Omk
GetKeyEntry reply rewritten ~3804 B
no ResponseCode(7)
```

Q2 closed: the old `GetKeyEntry` failure did **not** survive a clean OMK restart. The flag was a no-op (`0 stale keys`); restart alone was enough.

### 10.4 Step 4 — Zygisk / ZN scope / App Profile

```bash
znctl status
# modules64:4 zygisk_lsposed,duck-toolbox,oh_my_keymint,playintegrityfix
# denylist_policy:0  enforce_denylist:0
znctl dump-zn -sa
# Modules: 1 (zygisk_lsposed); scopes hyos_spawner, artd; 215 services; no com.google.android.gms
znctl zygote-blacklist list
# empty
```

GMS App Profile read through `/data/local/tmp/ksud-pass2` as manager UID 10345:

```text
com.google.android.gms uid 10327: stored:false use_default:true umount_modules:true
com.android.vending uid 10209: same
default $: same
```

Result: no ZN denylist/blacklist exclusion. The main `com.google.android.gms` process carries only LSPosed, while `com.google.android.gms.unstable` and `com.android.vending` carry PIF + OMK. Main-GMS absence is **normal for this PIF inject build**; blocker 3.6 is **downgraded**.

### 10.5 Step 5 — GMS App Profile test

Set GMS to `use_default:false, umount_modules:false`, verified `stored:true`, killed GMS, re-ran checker:

```text
BASIC Pass / DEVICE Fail / STRONG Fail
```

No DEVICE movement. The profile change was kept as `umount_modules:false` because restoring a stored default (`umount_modules:true`) **unmounted PIF/OMK from `gms.unstable`**. This is the state that currently keeps PIF + OMK injected.

### 10.6 Step 6 — Play Store cache + stale gms file

```bash
pm clear --cache-only com.android.vending
# Success; cache 1.3M -> 3.5K
ls -l /data/system/gms_certified_props.json
# 417 B, 2026-11-14 09:44, sha256 5ca1f625...
```

Verdict unchanged. As a separate controlled test, the stale file was renamed away, GMS restarted, checker re-run: still BASIC only. The file was restored byte-identical (`5ca1f625...`, 417 B, `u:object_r:system_data_file:s0`). Blocker 3.14 is **confirmed but not causal by itself**.

### 10.7 Critical new evidence — OMK rejects Play's own callers

`/data/misc/keystore/omk/logs/injector.log` during the checker run shows:

```text
uid=10327 packages=Some(["com.google.android.gms"]) allowed=Some(false) reason=Some(RejectedNotInScope)
uid=10209 packages=Some(["com.android.vending"]) allowed=Some(false) reason=Some(RejectedNotInScope)
```

Only `io.github.vvb2060.keyattestation` (and `com.eltavine.duckdetector`) are in the active scoop. Play Integrity's key-attestation callers are **intentionally rejected**, so Play never sees Yurikey70. Under the current safe scoop, DEVICE cannot pass via OMK.

This is the actual constraint, not keybox revocation and not the stale `gms_certified_props.json`.

### 10.8 Candidate for approval only — existing Tricky Store keybox

`/data/adb/tricky_store/keybox.xml` is already on-device (not downloaded/sourced here). It is a 3-cert classic chain:

```text
leaf   serial 0x9957835445052538031  TEE 2018
CA     serial 0x3882667606589968591  TEE 2018
root   serial 0xd50ff25ba3f2d6b3     f92009e853b6b045
root SHA-256 1ef1a04b8ba58ab94589ac498c8982a783f24ea7307e0159a0c3a73b377d87cc
```

All three serials are absent from Google's 1775-entry revocation list. This is a **different keybox** from the active Yurikey70; switching to it would violate the “no replacement keybox” rule unless explicitly approved.

### 10.9 Revised verdict and blocker set

- Verdict remains **BASIC Pass / DEVICE Fail / STRONG Fail**.
- **Root blocker:** Play's callers (`com.google.android.gms`, `com.android.vending`) are out of OMK scope; the current scoop is intentionally safe. No keybox can be used by Play while they are rejected.
- **Next viable paths, both need approval:**
  1. Test the already-present `/data/adb/tricky_store/keybox.xml` as active OMK keybox.
  2. Flash/activate the prepared Tricky Store STRONG kit (`release/.../strong/Starlight-TrickyStore-STRONG-1.4.1.zip`) or add GMS/Vending to OMK scoop — both conflict with existing instructions.
- Do **not** repeat: Play Store cache clear, OMK `retire_stale`, stale `gms_certified_props.json` removal, App Profile `umount_modules` toggling. Each was tested and did not move DEVICE.
