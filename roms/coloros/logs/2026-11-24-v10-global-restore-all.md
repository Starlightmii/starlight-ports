# V10 global app restore — live device `dd89fda1` (2026-11-24)

Live V10 ColorOS 17 (`CP2A.260605.016 Starlight build`, `sweetin`). Restore source:
`/run/media/starlight/Data Storage/StarlightPorts-backup/ports/DNA_V2_FINAL.tar.zst`
(5,278,812,125 bytes, global OnePlus 15 `CPH2747_17.0.1.201(EX01)` staging tree).

Constraints honoured: **no** flash, reboot, fastboot, wipe, format, system repack, `/system` push,
KSU/LSPosed/Magisk/Zygisk module, SELinux, display/cutout, boot or super change. Only
`adb install`, `pm` queries, and file reads.

## Method (independent re-derivation, not a copy of the earlier audit)

1. `tar --zstd -tf` → 19,716 members, **392 `.apk`** members (18 s, no extraction).
2. One streaming pass `tar --zstd -xf --wildcards '*.apk' --to-command=…` spooled each APK one at a
   time and read the binary `AndroidManifest.xml` string pool (no `aapt` on host) → package,
   versionCode, versionName. **392/392 parsed, 390 unique packages.** Disk high-water mark was one
   APK (≤ 353 MB); the 5.7 GB tree was never materialised.
3. `adb shell pm list packages` → 471 packages at audit time (472 after this task's one install);
   `pm list packages -u` → identical, i.e. **zero uninstalled-but-remembered packages**.
4. Set difference donor-packages − live-packages → **13 missing** (identical set to
   `2026-11-24-v10-global-app-inventory.md`).
5. versionCode comparison for all 377 common packages → 3 donor-newer (see §6).

## 1. Installed (1)

| Package | Version | Source member | Verification |
|---|---|---|---|
| `com.google.android.gms.policy_sidecar_aps` | 251330800025.748366938.748366938 (code 251330806) | `DNA_V2_FINAL/my_product/priv-app/GmsCore/m/independent/AndroidPlatformServices.apk` | see below |

```
$ adb install -r .../AndroidPlatformServices.apk
Performing Streamed Install
Success

$ adb shell pm path com.google.android.gms.policy_sidecar_aps
package:/data/app/~~x9lD4C-ZZTjb5YaRbgMJtg==/com.google.android.gms.policy_sidecar_aps-8VRlQ1_eOluCN2Eeh3HFBA==/base.apk

$ adb shell dumpsys package com.google.android.gms.policy_sidecar_aps
    versionCode=251330806 minSdk=28 targetSdk=36
    versionName=251330800025.748366938.748366938
    User 0: ... installed=true ... enabled=0 (default state; no components to enable)

$ adb shell pm list packages -u | grep policy_sidecar
package:com.google.android.gms.policy_sidecar_aps
```

Notes: Google-signed, declares no `sharedUserId` and no `split` name, so it is a standalone sidecar
package (not a GmsCore split), which is why plain `adb install` works. Post-install GMS health:
`com.google.android.gms` 26.11.36 (260400-892401869) still running (pid 12826); crash buffer shows
no new GMS fault after 16:06. The only 16:0x crashes in `-b crash` are `com.coloros.weather2`
(`UnsatisfiedLinkError: libprivate-constants-v3.so`), pre-existing and unrelated.

## 2. Blocked (1) — baked-only, cannot be installed as a data app

| Package | Version | Exact adb error |
|---|---|---|
| `com.oplus.appbooster` | 17.0.5 (1700005) | `INSTALL_PARSE_FAILED_BAD_SHARED_USER_ID: Reconciliation failed...: Non-preload app com.oplus.appbooster signed with platform signature and joining shared uid: android.uid.system` |

```
$ adb install -r .../AppBooster.apk
Performing Streamed Install
adb: failed to install .../AppBooster.apk: Failure [INSTALL_PARSE_FAILED_BAD_SHARED_USER_ID:
Reconciliation failed...: Reconcile failed: Reconcile failed: Non-preload app com.oplus.appbooster
signed with platform signature and joining shared uid: android.uid.system]
```

Manifest confirmed: `sharedUserId = android.uid.system`. Per task rule 5 this is recorded as
**BLOCKED / baked-only** — no `/system_ext` push, no module. To ship it, it must be baked into the
`system_ext` image at build time (it is a KEEP row in `FEATURE_DECISIONS.md:190`).

## 3. Skipped (11) — with reasons

| Package | Version | Size | Source member | Reason |
|---|---|--:|---|---|
| `com.sohu.inputmethod.sogouoem` | 10.32.0722.2609151149 | 97 MB | `my_product/app/SogouInput_U_Product/…` | Sogou IME — explicitly excluded (CN input method) |
| `com.oplus.aiunit.plugin.pcr` | 1.0.60 | 14.5 MB | `my_stock/etc/aisubsystem/Plugin/plugin-pcr_code-…` | CN-only AI plugin (PCR code) |
| `com.oplus.aiunit.plugin.fullsearchllm` | 15.0.17 | 5.4 MB | `my_region/etc/aisubsystem/Plugin/plugin-full_search_llm_cn-…-CN.apk` | CN-only AI plugin (full-search LLM) |
| `com.oplus.aiunit.plugin.livephotomatting` | 1.0.6 | 2.6 MB | `my_region/etc/aisubsystem/Plugin/plugin-cloud_livephoto_matting-…-domestic-…` | CN-only AI plugin (live-photo matting) |
| `com.oplus.aiunit.plugin.cloudEntityExtraction` | 1.0.8 | 2.2 MB | `my_product/etc/aisubsystem/Plugin/plugin-cloud_entity_extraction-…-domestic.apk` | CN-only AI plugin (entity extraction) |
| `com.oplus.promoniter` | 12.0.80 | 16.6 MB | `my_product/apps_extension/RentalForConcert/…/PromonitorBallConcert.apk` | CN concert-promo floating ball; region bloat |
| `com.coloros.regservice` | 17.0.15 | 624 KB | `my_stock/app/RegService/RegService.apk` | CN region registration service; not a user app |
| `com.android.security.fsverity_metadata.system` | 17 | 28 KB | `system/system/etc/security/fsverity/BuildManifest.apk` | fsverity build metadata, not an app |
| `com.android.security.fsverity_metadata.system_ext` | 17 | 32 KB | `system_ext/etc/security/fsverity/BuildManifestSystemExt.apk` | fsverity build metadata, not an app |
| `com.qti.overlay.framework.nonmodem` | 17 | 12 KB | `product/overlay/FrameworksResNonModem_Sys.apk` | RRO overlay — excluded |
| `aon.frameworkres.overlay.product` | 17.0.00 | 2 KB | `my_product/overlay/aon.frameworkres.overlay.product.apk` | RRO overlay — excluded |

No device-specific HAL/camera/ODM/vendor app, fingerprint/cutout overlay, or owner-debloated package
(`systemclone`, `operationManual`, `consumerIRApp`, `remotecontrol`, `forums`) was installed.

## 4. Already present — summary (378 of 390 donor packages)

- **378/390** donor packages already installed and were left untouched (no reinstall, no downgrade).
- Includes the whole useful-global set from the inventory report: Play Store `com.android.vending`
  (data-app 53.3.21-24 over the `my_product` stub), GMS 26.11.36, GSF, ConfigUpdater, Velvet,
  TalkBack, Switch Access, ARCore, OPSynergy, FileManager, Calculator2, Clock, Compass, AOD,
  Screenshot, ScreenRecorder, Gallery, Video, PhoneManager, SmartSideBar, SecurePay, RemoteControl,
  SystemClone, WifiBackupRestore, GlobalSearch, AI call/writer/seal/obrain/deepthinker, Wallpapers,
  Keyguard clocks, LinkToWindows, OShare.
- Donor contains **no Google consumer apps**: only 19 `com.google.*` APKs (GMS sidecar, GSF,
  ConfigUpdater, Velvet, TalkBack, SwitchAccess, ARCore, WebView, print recommendation, gearhead,
  GMS-config RROs, cellbroadcast/networkstack/wifi/UWB overlays). Maps, Gmail, Photos, YouTube,
  Chrome, Calendar, Drive, Meet, YT Music, Wallet, GPay, Lens are **not in this archive** — they are
  REMOVE rows of the frozen gate, so they cannot be restored from this source.
- `adb shell pm list packages` → 471 at audit start, **472** after the one install; `-u` matches.
  Diff of the package list before/after this task = exactly one line, the installed sidecar.
  (`com.phonepe.app` appeared at 16:03:30 from outside this task — not installed by this agent.)

## 5. Disabled / enabled state review (rule 6)

`pm list packages -d` → 8 disabled, all reviewed, **none enabled**:

| Package | State | Decision |
|---|---|---|
| `com.google.android.projection.gearhead` | **already enabled** (`enabled=1`, v1.2.566220-stub) | nothing to do |
| `com.coloros.systemclone` | disabled | owner debloat — leave |
| `com.coloros.operationManual` | disabled | owner debloat — leave |
| `com.oplus.consumerIRApp` | disabled | owner debloat — leave |
| `com.oplus.remotecontrol` | disabled | owner debloat — leave |
| `com.android.nfc` | disabled | sweetin has no NFC hardware — leave |
| `com.android.virtualization.terminal` | disabled | needs AVF/pKVM; SM7150 unsupported — leave |
| `com.oplus.ohome` | disabled | base-ROM state, not a global feature gap — leave |
| `com.google.android.gms.supervision` | disabled | Family-Link component, inert unmanaged — leave |

## 6. Donor-newer packages (3) — none installed

| Package | Donor | Live | Decision |
|---|---|---|---|
| `com.coloros.operationManual` | 17.20.25 (17020025) | 17020023 | owner-debloated — skipped |
| `com.oplus.colorx` | 17.0.31 (17003100) | 17.0.22 (17002200) | installed already; a data-app install would shadow the privileged system copy with an unprivileged one — skipped |
| `com.tencent.soter.soterserver` | 1.2.0 (10200, `system_ext`) | 30 (`vendor`) | device-specific fingerprint/payment security service — skipped |

## 7. Final counts

| Bucket | Count |
|---|--:|
| Donor APK members parsed | 392 |
| Unique donor packages | 390 |
| Already installed (untouched) | 378 |
| **Installed by this task** | **1** |
| **Blocked / baked-only** | **1** |
| **Skipped with reason** | **11** |
| Enabled by this task | 0 (target already enabled) |
| Live packages before → after | 471 → 472 |

## 8. Confirmations

- No flash, fastboot, reboot, wipe, format, `adb root` remount, `/system`/`/system_ext`/`/product`
  write, image repack, SELinux change, or super/boot/display/cutout change.
- No KSU/LSPosed/Magisk/Zygisk module installed or used.
- No package uninstalled or downgraded. Only reversible data-app install (`adb uninstall
  com.google.android.gms.policy_sidecar_aps` reverts it).
- Extraction stayed under `/tmp/opencode/global-restore/`; the archive was read-only.
