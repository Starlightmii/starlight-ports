# Root-cause analysis — Play Integrity BASIC regression on V10 (2026-11-24)

**Scope:** research only. No device modification was performed. No data cleared, no apps reinstalled, no props changed, no `setenforce`, no modules installed, no keybox applied.
**Device:** `dd89fda1`, ColorOS 17 / Android 17, sweetin.
**Symptom:** Play Integrity API Checker v2.2 (`gr.nikolasspyr.integritycheck`, installed 2026-11-24 10:54) shows red X for `MEETS_BASIC_INTEGRITY`, `MEETS_DEVICE_INTEGRITY`, `MEETS_STRONG_INTEGRITY` (screenshot `/tmp/opencode-integrity.png`, UI dump `/tmp/opencode-ui2.xml`: three `content-desc="Fail"` nodes).
**Baseline for comparison:** 2026-11-14 known-good = `PLAY_RECOGNIZED`, `MEETS_BASIC_INTEGRITY`, `LICENSED`, `NO_ISSUES`; BASIC is the realistic ceiling on this hardware.

---

## Ranked root causes

### 1. PRIMARY — Checker installer attribution is `com.uptodown`, not Play (licensing collapse → all verdicts withheld)

Exact evidence (read-only):

```
$ adb -s dd89fda1 shell 'dumpsys package gr.nikolasspyr.integritycheck' | grep -i installer
    installerPackageName=com.uptodown
    installerPackageUid=10394
      installReason=0
    versionCode=22  versionName=2.2
    lastUpdateTime=2026-11-24 10:54:52
    firstInstallTime=2026-11-24 10:54:52

$ adb -s dd89fda1 shell 'pm list packages -i' | grep integritycheck
package:gr.nikolasspyr.integritycheck  installer=com.uptodown
```

`com.uptodown` itself is sideloaded (`installer=com.android.shell`). This is exactly the regression trap documented in `release/starlight-integrity-kit-v1.0/FINDINGS.md` §2.8 and `RECOVERY.md` §3a / §5: on Android 13+ Google only returns `PLAY_RECOGNIZED` / `LICENSED` for an app installed or updated **through Play**. A non-Play installer behaves like `installer=null`.

Per `FINDINGS.md` §1, when the *app-level* verdicts (`appIntegrity`, `appLicensingVerdict`) go `UNEVALUATED`, Google withholds every other verdict — including `deviceRecognitionVerdict` — so **all three rows turn red even though the attestation path itself has not changed**. That precisely matches the screenshot: three uniform red X rows, no raw JSON verdict text, and a logcat capture containing only Finsky's `Integrity key attestation record generated successfully` plus the PlayCore callback, with no verdict payload visible.

### 2. STRONG SECONDARY — Play Store / GMS reinstalled and Google account re-added today → licensing state loss

```
com.android.vending: versionName=53.3.21-24 [0] [PR] 986224237
                     lastUpdateTime=2026-11-24 12:41:02
                     installerPackageName=null        (system app; normal)
com.google.android.gms: versionName=26.11.36 (260400-892401869)
                        versionCode=261136035
                        lastUpdateTime=2026-11-24 13:42:52
                        installerPackageName=com.android.vending
```

`dumpsys account`:

```
Accounts: 1
  Account {name=pankajbagariya800@gmail.com, type=com.google}
-1,action_called_account_add,2026-11-24 07:20:12,10229,accounts,0
-1,action_called_account_add,2026-11-24 08:19:58,10229,accounts,1
 1,action_account_add,2026-11-24 08:21:36,10374,accounts,2
```

The Google account was added at 08:21 today, the Play Store updated at 12:41, and GMS at 13:42. `FINDINGS.md` §2.1 records the identical failure mode: wiping/losing GMS cache state removes the Play Store's accepted Terms of Service and cached licence records → store licenses nothing → all verdicts `UNEVALUATED`. `RECOVERY.md` §5 repeats: "Do not clear GMS/Play Store caches … wipes the Play Store's ToS acceptance and license records." No ToS dialog is currently visible in the UI dump (top activity is KernelSU), so this cannot be confirmed live, but the timeline makes it a strong co-cause alongside cause #1.

### 3. CONTRIBUTING — Global identity spoof / brand change conflicting with the real device identity

```
ro.product.brand=ONEPLUS
ro.product.vendor.brand=ONEPLUS
ro.product.system.brand=ONEPLUS
ro.product.manufacturer=Xiaomi
ro.product.model=M2101K6I
ro.product.device=sweetin
ro.build.fingerprint=Redmi/sweetin/sweetin:17/CP2A.260605.016/Starlight-test:user/release-keys
```

Kaorios' stored PIF profile (`/data/data/com.kousei.kaorios/files/Toolbox-data/Pif-props.json`, mtime 2026-11-24 13:54) is a **Pixel 6a** spoof:

```json
{"MANUFACTURER":"Google","BRAND":"google","MODEL":"Pixel 6a",
 "FINGERPRINT":"google/bluejay_beta/bluejay:CANARY/ZP11.260918.007/16484274:user/release-keys",
 "PRODUCT":"bluejay_beta","DEVICE":"bluejay","SECURITY_PATCH":"2026-10-05","DEVICE_INITIAL_SDK_INT":"32"}
```

The known-good state in `RECOVERY.md` §4 used the real `Redmi` brand. Today the brand is `ONEPLUS` while the fingerprint is still `Redmi/sweetin` and Kaorios holds a `google/bluejay` profile — a three-way identity conflict. `FINDINGS.md` §2.3 / `RECOVERY.md` §5 are explicit that a global identity spoof changes what the Play Store sees, loses its device registration, and collapses every verdict to `UNEVALUATED`. Because no Kaorios helper is running, this profile is probably **staged, not actively injected**, but the `ONEPLUS` brand props are live and inconsistent with the fingerprint.

### 4. CONTRIBUTING — Kaorios payload not active; keybox apply pending

```
/data/data/com.kousei.kaorios/files/Toolbox-data/.pending-keybox-apply = 1
.keybox-api-update.rkp = 2026-11-24T08:07:32.323Z_337
Keybox-rkp.xml  (5112 B, mtime 13:54)
```

`Keybox-rkp.xml` is a freshly downloaded Keybox Hub entry (`Keybox ID: #337`, exported `2026-11-24T08:24:28Z`, `DeviceID="t.me/keyboxstrong @evokerr"`), leaf `O=TEE, CN=da993da33b744eab32ccf333a6747412`, chain `Droid CA3 → Droid CA2 → Key Attestation CA1`, valid `2026-11-22 → 2026-12-04`. `.pending-keybox-apply` is set and no `kaorihelper` / integrity process is running:

```
$ ps -A | grep -iE 'kaori|starlight-integrity|helper'
(no output)
$ su -c 'ls -la /data/adb/modules/'
ls: /data/adb/modules/: No such file or directory
```

Baked Kaorios files (`/system/bin/kaorihelper`, `/system/lib64/libkaoripif.so`, `/vendor/bin/starlight-integrity.sh`, `/vendor/etc/init/starlight-integrity.rc`) are present but inert. Note that `FINDINGS.md` §4 already established that the 2026-11-14 BASIC pass did **not** use PIF or KSU modules, so payload inactivity alone does not explain a BASIC regression — it matters only insofar as the staged Pixel 6a identity / pending keybox were never cleanly activated or rolled back.

### 5. NOT THE CAUSE — Yurikey70 expiry

Old Yurikey70 leaf (`88749805f81059c50debc74e1b56a789`) expires **2026-11-25** (tomorrow), but today it is still valid, and the freshly staged keybox #337 is valid to 2026-12-04. More importantly, BASIC never required a keybox: the known-good BASIC pass used no active keybox/PIF at all. Keybox status can only gate DEVICE/STRONG, which are out of reach on this hardware regardless (`keymaster@4.1`, no StrongBox/RKP, unlocked bootloader, uncertified `Starlight-test` build).

### 6. NOT THE CAUSE — kernel cmdline / SELinux

```
/proc/cmdline: androidboot.selinux=permissive androidboot.verifiedbootstate=orange androidboot.secureboot=1
/sys/fs/selinux/enforce = 0
ro.boot.selinux=permissive (prop), ro.boot.verifiedbootstate=green (spoof), ro.boot.flash.locked=1 (spoof)
```

These are **unchanged from the 2026-11-14 known-good state**, when BASIC passed with the same orange/permissive cmdline. Per `fixes.md` §1b/Q6 and `fixes(1).md` §7, the live enforcement bit and cmdline do not leak into the signed attestation record and are not the BASIC gate. Do not touch `setenforce` (previous live `setenforce 1` black-screened system_server/SystemUI; see `sweetin-coloros17-root-hiding-2026-11-15.md` §Summary and `fixes(1).md` §7).

---

## Evidence summary of what changed between known-good (11-14) and now (11-24)

| Item | 11-14 known-good | 11-24 now | Relevance |
|---|---|---|---|
| Checker installer | `com.android.vending` | **`com.uptodown`** | Decisive for `PLAY_RECOGNIZED`/`LICENSED` |
| Play Store | signed in, licensed | updated 12:41, account re-added 08:21 | Licence/ToS state loss likely |
| GMS | working | updated 13:42 | Licence/token cache loss likely |
| Product brand | `Redmi` | **`ONEPLUS`** | Identity conflict |
| Kaorios PIF | real identity | staged Pixel 6a (`bluejay_beta`) | Identity conflict |
| Kaorios keybox | Yurikey70 (valid to 11-25) | new #337 pending apply, nothing running | DEVICE/STRONG only |
| KSU modules | various | `/data/adb/modules/` does not exist | Not a BASIC gate |
| cmdline / SELinux | orange / permissive | orange / permissive | Unchanged → not causal |

**Conclusion:** BASIC regressed because Play stopped licensing the checker app — overwhelmingly because it was (re)installed from Uptodown instead of Play, amplified by the Play Store/GMS reinstall and account re-add earlier the same day. The identity/brand conflict is a secondary aggravator. Nothing in the attestation stack changed in a way that could remove *only* BASIC while it previously passed.

---

## Minimal safe fix sequence (NOT executed — for owner approval)

Do these one at a time and re-test after each. Phone must stay **unlocked** during checks (fresh auth token required; `ErrorCode(-26)`/`-30` otherwise).

1. Pull the already-installed checker APKs (read-only, no data change):

```bash
adb -s dd89fda1 pull /data/app/~~62IelBmZSFrfcwpe8vYPjg==/gr.nikolasspyr.integritycheck-PHAAzQxHE3GFN4obP2Aagw==/base.apk /tmp/opencode/pi/
adb -s dd89fda1 pull /data/app/~~62IelBmZSFrfcwpe8vYPjg==/gr.nikolasspyr.integritycheck-PHAAzQxHE3GFN4obP2Aagw==/split_config.en.apk /tmp/opencode/pi/
adb -s dd89fda1 pull /data/app/~~62IelBmZSFrfcwpe8vYPjg==/gr.nikolasspyr.integritycheck-PHAAzQxHE3GFN4obP2Aagw==/split_config.xxhdpi.apk /tmp/opencode/pi/
```

2. Reinstall the **same** APKs with Play attribution (`-r` preserves app data — no data wipe):

```bash
cd /tmp/opencode/pi && adb -s dd89fda1 install-multiple -r -i com.android.vending base.apk split_config.en.apk split_config.xxhdpi.apk
adb -s dd89fda1 shell 'pm list packages -i | grep integritycheck'
# expected: installer=com.android.vending
```

3. Open the Play Store, accept any Terms of Service dialog, confirm the Google account is signed in, and open the app's store page once so the licence re-fetches (`market://details?id=gr.nikolasspyr.integritycheck`). Re-run the checker.

4. If still all-red, the **only** next isolated, reversible step is to clear the Play Store's *cache only* (Settings → Apps → Google Play Store → Storage → Clear cache — **not** data, **not** GMS) and re-check. Requires explicit owner approval.

5. Only after BASIC returns should identity be revisited (revert the live `ONEPLUS` brand spoof to the real `Redmi` identity using the kit's documented `action.sh identity-off` / `10-restore-baseline.sh`), as a separate isolated test. Do **not** apply the pending Kaorios keybox or Pixel 6a PIF to "fix" BASIC.

---

## Forbidden regression commands (from the reports — do NOT run)

- Reinstalling the checker without Play attribution (`adb install-multiple -r …` missing `-i com.android.vending`), or using `pm set-installer` — confirmed broken here (`SecurityException: Unknown calling UID: 0`).
- `keymint --webui-clear-gms-cache` — wipes Play Store ToS acceptance and licence records (`FINDINGS.md` §2.1, `RECOVERY.md` §5).
- Clearing GMS data, signing out the Google account, or removing/re-adding the account without need (`fixes.md` §5, `RECOVERY.md` §5).
- Adding `com.android.vending` or `com.google.android.gms` to an OMK/keystore scoop — breaks Play Store tokens (`FINDINGS.md` §2.2, `fixes.md` §5).
- Global `ro.product.*` / fingerprint spoofing while the store holds a registration (`FINDINGS.md` §2.3, `docs/LIMITS.md`).
- `setenforce 1`, disabling `starlight_selinux_permissive`, or any reboot with the current permissive boot image — prior live enforce attempt black-screened system_server/SystemUI; reboots may re-apply the permissive module (`fixes(1).md` §7, `sweetin-coloros17-root-hiding-2026-11-15.md`).
- Editing `keybox.xml` without a backup, flashing the prepared Tricky Store experiment, or installing TEESimulator/TrickyStore/OMK live on top of each other (`fixes(2).md` §2e, `RECOVERY.md` §6a).
- Retrying `device_locked=false` / `verified_boot_state=false` (reported `ErrorCode(-33)`), `duckd rkp-device provision` (`QSEECom_start_app -1`), or any prop change to "lock" the bootloader — the check reads cmdline/TEE, not props.

---

## Sources consulted

- `Documents/Starlight Memories/projects/starlight-ports/kaorios-integrity-findings-2026-11-14.md`
- `Documents/Starlight Memories/projects/starlight-ports/duck-toolbox-pif-omk-2026-11-15.md`
- `Documents/Starlight Memories/projects/starlight-ports/sweetin-coloros17-root-hiding-2026-11-15.md`
- `Downloads/fixes.md`, `Downloads/fixes(1).md`, `Downloads/fixes(2).md`
- `release/starlight-integrity-kit-v1.0/{FINDINGS.md,RECOVERY.md,docs/LIMITS.md}`
- Live read-only adb interrogation of `dd89fda1` (2026-11-24): `dumpsys package`, `pm list packages -i`, `dumpsys account`, `getprop`, `/proc/cmdline`, `/sys/fs/selinux/enforce`, `ps -A`, `logcat -d -b all`, Kaorios `Toolbox-data` config files, X.509 decode of `Keybox-rkp.xml`.
