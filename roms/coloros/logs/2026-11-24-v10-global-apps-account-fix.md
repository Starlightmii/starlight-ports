# V10 global apps + account-centre fix — 2026-11-24

Task: install/overwrite the 20 supplied global APKs (choosing OnePlus-15-global
donor builds where newer), keep AI/account services working, and fix the account
centre error *"%s cannot work on this device because it is designed to run only
on certain devices."*

Device: `dd89fda1` — Redmi Note 10 Pro Max (`sweetin`), V10 ColorOS 17
(`CP2A.260605.016 Starlight build`).

## Rules honoured

No flash / fastboot / reboot / wipe / format / repack. No `/system` or
`/system_ext` writes. No KSU / LSPosed / Magisk / Zygisk modules (the
`KernelSU_*.apk` and `LSPosed_1.9.2.apk` files in Downloads were **not**
installed). No global identity/region/timezone spoofing. Only `adb install -r`,
`pm` queries, read-only `dumpsys`/`logcat`, and app launches were used.

## Method

- Package name + numeric `versionCode` read from each APK's binary
  `AndroidManifest.xml` (`/tmp/opencode/global-restore/axml_pkg.py`), never from
  file names.
- Live versions read from `dumpsys package <pkg>` — it lists the current data
  entry **and** the original system entry (`codePath=/my_stock/...`), so the
  before/after pair is verifiable.
- Donor comparison used the OnePlus 15 global archive
  `DNA_V2_FINAL.tar.zst` (8 candidate APKs extracted to
  `/tmp/opencode/oneplus-compare/`).
- The donor archive is **not newer for any requested package** — all eight
  matching donor APKs are older than or equal to the Downloads builds:

| Package | DNA (OnePlus 15 global) | Downloads | Result |
|---|---|---|---|
| com.oplus.metis | 17031439 | 17032453 | Downloads newer |
| com.coloros.gallery3d | 17010007 | 17024084 | Downloads newer |
| com.oplus.encryption | 170030005 | 170050002 | Downloads newer |
| com.oplus.pay | 80350 | 80651 | Downloads newer |
| com.oplus.gleanerservice | 17005010 | 17008000 | Downloads newer |
| com.oplus.pantanal.ums | 17020025 | 17024000 | Downloads newer |
| com.coloros.weather.service | 17006020 | 17008000 | Downloads newer |
| com.oplus.phonemanager | 1700006008 | 1700009003 | Downloads newer |

## Decision + result table (19 unique packages from 20 APKs)

`OSee_17.3.2.apk` (170302) is a duplicate of `OSee_17.4.2.apk` (170402) — same
package `com.coloros.ocrscanner`; the higher build was installed.

| # | APK | Package | Live before | Chosen | Result |
|--:|---|---|--:|--:|---|
| 1 | Private Safe_17.5.2 | com.oplus.encryption | 170030005 | 170050002 | **installed** (upgrade) |
| 2 | Secure Payment_8.6.5.1 | com.oplus.pay | 80350 | 80651 | **installed** (upgrade) |
| 3 | SearchService_17.20.01 | com.oplus.dmp | 17018030 | 17020001 | **installed** (upgrade) |
| 4 | Smart Data Sensing_17.8.0 | com.oplus.gleanerservice | 17005010 | 17008000 | **installed** (upgrade) |
| 5 | Smart Suggestion Service_17.24.0 | com.oplus.pantanal.ums | 17020025 | 17024000 | **installed** (upgrade) |
| 6 | Quick Glance_17.15.40 | com.coloros.assistantscreen | 17000056 | 170150040 | **installed** (upgrade) |
| 7 | Weather Services_17.8.0 | com.coloros.weather.service | 17006020 | 17008000 | **installed** (upgrade) |
| 8 | Metis_17.32.453 | com.oplus.metis | 17031439 | 17032453 | **installed** (upgrade) |
| 9 | App Market_26.11.4_IN | com.heytap.market | — | 261104 | **installed** (new) |
| 10 | Breeno Shortcuts_17.7.2 | com.coloros.shortcuts | — | 17007002 | **installed** (new) |
| 11 | OSee_17.4.2 | com.coloros.ocrscanner | — | 170402 | **installed** (new) |
| 12 | Translate_17.3.6 | com.coloros.translate | 170304 | 170306 | **installed** (upgrade) |
| 13 | Photos_17.24.84 | com.coloros.gallery3d | 17024084 | — | skipped (equal) |
| 14 | Game Assistant_11.0.4 | com.oplus.games | 510000004 | — | skipped (equal) |
| 15 | Mind Space_17.3.302 | com.oplus.aimemory | 17003302 | — | skipped (equal) |
| 16 | Weather_17.9.10 | net.oneplus.weather | 17009010 | — | skipped (equal) |
| 17 | Phone Manager_17.9.3 | com.oplus.phonemanager | not installed | — | **blocked** |
| 18 | Calculator_17.3.2 | com.oneplus.calculator | not installed | — | **blocked** |
| 19 | My Files_17.10.2 | com.oneplus.filemanager | not installed | — | **blocked** |

All 12 installs returned `Success` and were re-verified with `pm path` +
`versionCode` from `dumpsys package` (numbers above are the live values).

Package count: 475 → **478** (9 upgrades replaced existing packages; 3 were new).
`pm list packages -u` = 478, `-d` = 9 (unchanged set; none account-related).

## Blocked (exact installer errors)

1. `com.oplus.phonemanager` 1700009003 (17.9.3)
   `INSTALL_FAILED_CONFLICTING_PROVIDER: ... provider name
   com.oplus.phonemanager.search.indexing (in package com.oplus.phonemanager)
   is already used by com.coloros.phonemanager`
   → the live Phone Manager is the ColorOS build `com.coloros.phonemanager`
   17.9.x, which already owns that provider. The two packages cannot coexist.
   Installing it would require removing/replacing the live Phone Manager — not
   done (destructive, not requested).

2. `com.oneplus.calculator` 17003002 (17.3.2)
   `INSTALL_FAILED_CONFLICTING_PROVIDER: ... com.android.calculator2.calculator
   ... already used by com.coloros.calculator`
   → live `com.coloros.calculator` 17002016 owns the same provider authority.

3. `com.oneplus.filemanager` 417010002 (17.10.2)
   `INSTALL_FAILED_DUPLICATE_PERMISSION: ... com.oplus.filemanager.permission.DFM_PROVIDER
   already owned by com.coloros.filemanager`
   → live `com.coloros.filemanager` 17009016 declares the same signature
   permission.

All three are CN-package → global-package renames, not version problems. They are
only fixable in a baked build (drop the CN package, ship the global one).

## Account centre — root cause (BLOCKED, code-based device whitelist)

Symptom: opening Account Centre shows the dialog *"Account Centre cannot work on
this device because it is designed to run only on certain devices."* and the
account UI closes.

### Code path

`com.oplus.account` (live `versionCode=1000114`, `versionName=CN_10.00.114_74460cb`,
data app over the `my_stock` copy), decompiled with jadx to
`/tmp/opencode/acct-jadx/`:

1. `com.platform.account.userinfo.ui.AcUserCenterActivity.D()`:
   ```java
   BrandEnvSdk.init(this);
   if (BrandEnvSdk.checkBrandEnv(this)) { finish(); return; }
   ```
   `checkBrandEnv` returns **true when the brand is NOT whitelisted**, so the
   activity finishes immediately.
2. `com.heytap.msp.sdk.brand.BrandEnvSdk.checkBrandEnv(Context)` (line 31) calls
   `com.heytap.msp.sdk.brand.a.a.a()` and, on failure, starts
   `BrandEnvActivity` (the non-cancelable dialog; its button finishes the
   activity and the process is killed).
3. `com.heytap.msp.sdk.brand.a.a` compares
   `md5(Build.BRAND.toUpperCase())` against four hard-coded hashes:

| MD5 | Brand |
|---|---|
| `67843bc0e7e7b09cc369beabf05e9d30` | `OPPO` |
| `60c89617499cd5202c71062b5f22087d` | `REALME` |
| `5836b6c1f251363d1ebc8e1c2e1fb9b9` | `ONEPLUS` |
| `aa322c17aafd058d5253126fe5d3ef60` | not in our candidate list (4th alias) |

4. Live device: `ro.product.brand = Redmi` →
   `md5("REDMI") = 8c61001837de09d9f4e204d324d1e1c3` → not whitelisted.

### Runtime proof (2026-11-24 17:31)

```
am start -n com.oplus.account/com.platform.account.userinfo.ui.AcUserCenterActivity
→ topResumedActivity = com.oplus.account/com.heytap.msp.sdk.brand.BrandEnvActivity
```
The account activity never stays resumed; the brand dialog takes over. Earlier,
`UserCenterContainerActivity` also finished in `onCreate` and the brand dialog
was left on top. Device was returned to the launcher and the account process
force-stopped afterwards.

### Why no native fix exists here

- The gate is a compile-time MD5 whitelist on `Build.BRAND`, evaluated inside the
  app; it is not a setting, prop, region flag, or server switch. Nothing in
  `Settings`/`device_config`/`persist.*` changes `Build.BRAND`.
- `checkBrandEnv` returning true is what closes the UI, so disabling
  `BrandEnvActivity` (to hide the dialog) does **not** help — the activity still
  finishes.
- Region props are irrelevant to this check: `persist.sys.oplus.region=17.0`,
  `ro.oplus.regionmark=ROW`, `ro.oplus.image.my_stock.type=domestic_OPPO` were
  verified and none participate.
- No disabled account/authenticator package exists: `pm list packages -d` =
  `com.oplus.remotecontrol`, `com.oplus.consumerIRApp`, `com.coloros.systemclone`,
  `com.heytap.speechassist`, `com.oplus.ohome`,
  `com.google.android.gms.supervision`, `com.android.virtualization.terminal`,
  `com.android.nfc`, `com.coloros.operationManual`. `com.oplus.account`,
  `com.heytap.cloud`, `com.heytap.tas`, `com.heytap.openid` have **no** disabled
  components.
- The OnePlus 15 global archive contains **no** account APK (58 OnePlus paths,
  0 account packages); its only account-adjacent app is `KeKeUserCenter`
  (`com.oplus.vip`, membership centre). So there is no "global account app" to
  swap in.

### Proposed fix (needs owner approval, cannot be done live)

- **Option A (baked prop):** ship `ro.product.brand` (+ `ro.product.system.brand`,
  `ro.product.vendor.brand`, `ro.product.odm.brand`, `ro.product.product.brand`)
  as `OPPO` or `ONEPLUS`. This passes the whitelist but is a **global identity
  change** — explicitly out of scope for this task, and it would alter every
  app's view of the device.
- **Option B (patched APK):** smali-patch
  `com.heytap.msp.sdk.brand.a.a` so the brand test always succeeds, re-sign and
  bake into `my_stock`. The package has **no** `sharedUserId`, so re-signing is
  technically possible, but `com.oplus.account` serves account AIDL/tokens to
  other OPPO apps under signature permissions — a re-signed build would break
  those callers. Not recommended without a full signature-compat plan.
- **Option C (do nothing):** keep the CN account app for cloud/backup sync
  (`com.heytap.cloud` 11.0.24 and `com.heytap.tas` 5.50.9 are installed and
  working), and use Google sign-in for Play/contacts where possible.

Recommendation: **Option C now**, Option A only if the owner accepts the brand
change as a deliberate product decision for the final build.

## Post-install health checks

- `logcat -b crash` since 17:00: **no new crashes** from the 12 installed apps.
- Launch test (`monkey -p <pkg> 1` + `pidof`): `com.coloros.translate` (18394),
  `com.coloros.ocrscanner` (18597), `com.coloros.shortcuts` (19037),
  `com.heytap.market` (19241) — all started, processes alive, no crash entries.
- Only launchable activities among the 12: translate, ocrscanner, shortcuts,
  market (the rest are services/settings-only).
- Pre-existing unrelated crash loop unchanged: `com.coloros.weather2`
  (`NoClassDefFoundError … libprivate-constants-v3.so`).

## Caveats

- The 12 apps are now **data apps** shadowing their `my_stock`/`oem` system
  copies. Privileged features that depend on `priv-app` placement or platform
  signature (Private Safe integration, Secure Payment, Quick Glance) may be
  limited until these versions are baked into the image.
- `com.heytap.market` 26.11.4_IN is the India/global App Market; it will
  self-update and may re-add CN-only entries.
- Nothing was committed to git; no ROM images were modified.

## Final counts

- Installed/upgraded: **12** (9 upgrades, 3 new)
- Skipped (live equal or newer): **4** (+1 duplicate APK discarded)
- Blocked: **3** (conflicting provider/permission — baked-build items)
- Account centre: **blocked by in-app brand whitelist** (exact code above)
- Packages: 475 → 478; disabled 9 (unchanged)
