# Deep collect — 2026-11-29 (live `CPH2573_17.0.0.181(EX01)`, OTA `CPH2573_11.H.88_3880_202611261700`)

Second pass over the running device. Scope: everything the porting guide + issue ledger
treats as load-bearing that was **not** in this folder after the first collection
(`collection-log.md`). Read-only device access (`getprop`, `ls`, `adb pull`).

## State
task: deep-collect-2026-11-29
status: done
last_verified: `find . -type f | wc -l` -> 26068 files / 1.7G; `ruby -ryaml Psych.parse_file(manifest.yaml)` -> valid; new dirs all non-empty (only device-empty files are 0 bytes)
next_step: none (owner review; nothing committed)

## New this pass

| Path | Source | Why it matters for porting |
|------|--------|----------------------------|
| `props/build-props/*.build.prop` (9) | `/system`, `/my_product`, `/my_stock`, `/my_region`, `/my_manifest`, `/my_bigball`, `/my_carrier`, `/my_engineering`, `/my_heytap` (vendor's copy already exists at `vendor-boot/vendor/props/vendor_build.prop`, byte-identical) | Raw per-partition build.prop. `all_props.txt` is the merged runtime view and loses which partition *owns* a prop — which is exactly what the "ODM-first leak" and identity fixes depend on. `my_manifest.build.prop` (61 lines) holds the per-partition image version/`ro.oplus.image.*` map. |
| `vintf/system/` (manifest.xml, manifest/ 10 fragments, compatibility_matrix.{device,6.android17,7,8,202404,202504,202604}.xml) | `/system/etc/vintf` | Treble contract #3 from the framework side. The folder previously had **only** the vendor side; the framework manifest + matrices are what "Internal problem with your device" is resolved against. `compatibility_matrix.202604.xml` pairs with the vendor's `plat_sepolicy_vers.txt`=202604. |
| `vintf/system_ext/` (manifest.xml + 7 fragments), `vintf/product/` (1) | `/system_ext/etc/vintf`, `/product/etc/vintf` | The OPLUS HAL declarations (cos extras, OPLUS hardware services) live here, not in `/system/etc/vintf`. Without them the OPLUS framework services can fail VINTF checks. |
| `selinux/system/` (plat_sepolicy.cil, plat_*.contexts, plat_mac_permissions.xml, `mapping/` 13 CILs, genfs CILs, sha256) | `/system/etc/selinux` | Contract #1. `mapping/` contains **202404 / 202504 / 202604** (+ 31.0–34.0) — the build no longer ships 30.0 because the vendor was re-stamped to 202604. Note `plat_sepolicy.cil` is the compiled plat policy the port's `.cil` edits must stay consistent with. |
| `selinux/system_ext/` (system_ext_sepolicy.cil, all system_ext_*.contexts, mac_permissions, `mapping/`) | `/system_ext/etc/selinux` | Where the OPLUS types (`cos_extras_*`, `oplus_hal_data_file`, …) actually live; `system_ext_property_contexts` is the 87 KB file the integrity stack edits. |
| `selinux/product/` (product_sepolicy.cil, product_*.contexts, `mapping/`) | `/product/etc/selinux` | Third sepolicy source that must be updated in lockstep when remapping versions. |
| `permissions/{system,system_ext,product,vendor}/` (27+81+21+45 files) | `/etc/permissions` on each partition | `platform-oplus.xml`, `privapp-permissions-oplus.xml`, `com.oplus.features_config.xml`, `oplus-smart-sidebar.xml`, `vendor-oplus-hardware-*.xml`, `qti_*.xml`. Missing any of these = OPLUS priv-apps get denied signature|privileged perms (silent feature death, not a crash). `cos-extras` perms were already kept in `sweet-extras/`. |
| `config/sysconfig/{system,system_ext,product}/` (17+16+10 files) | `/etc/sysconfig` | `preinstalled-packages-platform-oplus.xml` (what must be installed at first boot), `hiddenapi-allowlist-oplus-*`, `qti_whitelist*`, `framework-sysconfig.xml`. Directly relevant to debloat/restore decisions. |
| `config/my_partitions/…` (18 dirs: default-permissions, permissions, sysconfig, config, settings, security, extension, startup) | `/my_product/etc`, `/my_stock/etc`, `/my_region/etc`, `/my_engineering/etc` | The `my_*` halves of the same permission/feature story — default-grant lists, carrier/region extension XMLs (`my_region/etc/extension/1044_Jio` …), OPLUS settings defaults. Previously only `my_product/etc/extension` was collected. |
| `framework/services.jar` (44.7 MB), `framework.jar` (52.2 MB), `framework-res.apk` (35.2 MB), `oplus-service-jobscheduler.jar`, `boot-oplus-framework.vdex`, `arm64/boot-oplus-framework.{art,oat}` | `/system/framework` | Ledger row "framework/services.jar mismatch → system_server crash loop": the matched trio (framework.jar + services.jar + framework-res.apk) from **this** build is now on disk, so a port can be diffed/re-paired instead of guessed. `boot-oplus-framework.vdex` is the pre-optimised OPLUS boot classpath entry. |
| `system_ext-framework/` (188 files, 64 MB) | `/system_ext/framework` | Complete shared-library set: `oplus-framework-res.apk` (12 MB — the OPLUS resource package, separate from framework-res), `oplus-telephony-common.jar`, `oplus-wifi-service.jar`, `oplus-subsystem-service{,-ext}.jar`, `oplus_bluetooth_common_ext.jar`, `subsys-scene-plugin.jar`, QTI IMS/UCE/CNE jars, `oplusex/` plugin tree. These are what OPLUS apps link against; a port that copies apps but not these gets `NoClassDefFoundError`. |
| `apex/apex_list.txt` | `/system/apex`, `/system_ext/apex`, `/product/apex` | Contract #2/#6 inventory. Confirms the live build ships **only `com.android.vndk.v34.apex`** in `system_ext/apex` (no v30), and lists the 37 GMS `*_compressed` APEXes + 6 AOSP ones. |
| `apps/package_list.txt` (535 pkgs), `apps/package_list_3rdparty.txt` (35) | `pm list packages -f` | Full installed inventory with APK paths — lets a port diff "what should exist" against `apps/` without the device. |
| `apps/oplus/OplusGestureUI.apk` (31 MB), `apps/oplus/SystemUIPlugin.apk` (9 MB) | `/system_ext/app/…` | `com.oplus.gesture` (the "Gestures" Settings row the ledger removes) and `com.oplus.systemui.plugins` (SystemUI plugin host for the dynamic-island/capsule resources). |
| `init/system-core/` (84: 72 rc + `hw/` tree with `init.rc`, `init.zygote64.rc`, `init.usb*.rc`, `init.boringssl.*`), `init/system_ext-core/` (57 rc), `init/product-core/` (6 rc) | `/system/etc/init`, `/system_ext/etc/init`, `/product/etc/init` | The first pass kept only the 24 OPLUS-specific rc files. These are the rest: `init.rc`, `init.zygote64.rc`, `hwservicemanager.rc`, `vold.rc`, `wificond.rc`, plus OPLUS daemons (`ostatsd`, `perfservice`, `self_init_*`, `supersize`, `tcmd`, `cotad`). Ledger rows on zygote and on missing-binary services reference these. |
| `vendor-boot/vendor/lib64-hw/{camera.qcom.so, android.hardware.camera.provider@2.4-impl.so}` | `/vendor/lib64/hw` | The camera provider **implementation** pair. `vendor/camera/` had the sensor/tuned modules but not the HAL that loads them. |
| `vendor-boot/vendor/etc-camera/` (33 files, 16 MB) | `/vendor/etc/camera` | sweet's camera tuning data (`CFR_para_*`, `LDC_*`, `almalence_sr_*`, morpho/arcsoft configs). Required for a working camera bring-up; previously absent. |
| `overlays/product/` (105 files/dirs, 6.8 MB), `overlays/system_ext/` (12), `overlays/my_stock/` (3), `overlays/my_region/` (1), `overlays/my_product_cust_IN/` (1), `overlays/vendor/` (7), `overlays/odm/` (1) | all overlay dirs | Donor RROs that were never pulled: `FrameworksResCommon_Sys`, `SettingsResCommon_Sys`, `SystemUIResCommon_Sys`, `WifiResCommon*`, `TelephonyResCommon_Sys`, `CarrierConfigOverlay.*`, `OplusFwkResOverlay`, `OplusSystemuiResOverlay`, `OplusDolbyResCommon`, `android_framework_res_rro_export_oneplus`, `market_exp_overlay`, `dtpb-dw-overlay-signed`, SafetyCenter/PermissionController overlays, plus the `DisplayCutoutEmulation*` and `GmsConfigOverlay*` trees. |
| `overlays/overlay_list.txt` (replaced), `overlays/overlay_apks.txt` (replaced), `overlays/overlay_inventory.tsv` | `cmd overlay list` + `find` | The old `overlay_list.txt` was a single `cmd: Failure calling service overlay` line and `overlay_apks.txt` was empty. Now: 251-line live overlay state, 201 device overlay APK paths, and a collected yes/no table. |
| `identity/identity_props.txt` | `getprop` | Keyed version of the previously **unlabeled** 34-line `identity.txt` dump (no key names, so unusable without guessing). |

## Verified already present (not duplicated)
- `props/all_props.txt` — full 2720-line getprop dump; all per-prop values are there (partition ownership was not).
- `framework/oplus-framework.jar`, `oplus-services.jar`, `cos-keybox.jar`, 8 `vendor.oplus.hardware.*-java.jar`, `system_ext_property_contexts`.
- `integrity/` keybox + `cos-keybox.jar` + `oplus_hal_stubs` + `selinux/plat_{file,property,service}_contexts` + `plat_sepolicy_debug.cil`.
- `vendor-boot/vendor/` — build.prop, fstab, all HAL binaries/rc, vintf, seccomp, selinux, `camera/` sensor+component modules.
- `live-fix-reference/overlays/overlay_list_active.txt` — same 251-line live state as the new `overlays/overlay_list.txt`.
- Fingerprint animation overlays (all 22 Icon/Press) and the PUI theme set.
- `sweet-extras/` app + privapp-permissions + dumpsys.

## Not collected (and why)
- `KeKeThemeSpace.apk` (124 MB), `OplusGames.apk` (163 MB), `OppoGallery2.apk` (388 MB), `PhoneManager.apk` (114 MB) — over the 100 MB per-file cap. README lists them, so README is corrected below rather than silently wrong.
- `/product/overlay/Setting.apk` (40 MB) and the 14 `Starlight*` overlays — these are **this project's own** RROs (mtime 2026-11-29), not donor data; they live in the repo's overlay sources.
- `/product/overlay/SystemUIFingerprintRes_*_Press.apk` (already in `overlays/oplus/`), `/my_product/overlay/` (duplicate set of the product overlays).
- Whole partitions / apex payloads / `framework/oat` — out of scope by instruction; only listings taken.

## Findings worth acting on
1. **`ro.vndk.version` is empty** on the live build, `ro.board.api_level=202604`, `ro.product.first_api_level=30`, `ro.zygote=zygote64`, and `system_ext/apex` ships **only `com.android.vndk.v34.apex`**. So the "VNDK 30 APEX" recipe line no longer applies to this OTA; the vendor was re-stamped to 202604 instead. Contract #2 is satisfied by v34 + the 202604 mapping.
2. **`precompiled_sepolicy` does not exist** anywhere on `/system`, `/system_ext`, `/product` — the port must let init compile from the `.cil` sources (matches the ledger's "regen precompiled_sepolicy hashes" row).
3. **`ro.boot.vbmeta.digest` is empty** on this build, so the attestation boot-hash tag (704) has nothing to bind to; the README's "must be non-empty" note is aspirational for this install.
4. Live cutout prop is `515,30:565,80` and density 440 — differs from the `507,7:573,90` value quoted in the ledger; both are integer `l,t:r,b`.
5. `apps/oplus/OplusCamera.apk` is 191 MB (pre-existing in this folder, over the 100 MB cap).

## Log
- 2026-11-29 `adb devices` -> dd89fda1 device; `getprop ro.build.display.id` -> CPH2573_17.0.0.181(EX01)
- audit `find . -type f | wc -l` -> 24853 / 1.4G before; 26068 / 1.7G after
- `adb pull` of 9 build.props (vendor dup skipped), 27 VINTF files, 74 sepolicy files, 174 permission files, 43 sysconfig files, 131 my_* etc files
- `adb pull` framework trio + system_ext/framework (188 files) + 2 camera hw libs + 33 vendor camera configs + 130 overlay APKs
- `cmd overlay list` -> 251 lines (old file was a failure message); overlay APK inventory -> 201 device / 186 collected / 15 are our own
- no device writes, no commits

---

# Phase 2 — AI / Google / account app deep-collect (2026-11-29)

Scope: read-only pull of ROM-shipped APKs from read-only partitions only
(`/system`, `/system_ext`, `/product`, `/my_*`, `/odm`). `/data/app` copies excluded.
Per-file cap 100 MB.

## Collected — `apps/oplus/` (+20, 51 total)
| package | device path | file | size |
|---|---|---|---|
| com.coloros.assistantscreen | /product/app/AssistantScreen/AssistantScreen.apk | AssistantScreen.apk | 58,633,186 |
| com.oplus.atlas | /system_ext/app/OplusAtlasService/OplusAtlasService.apk | OplusAtlasService.apk | 772,432 |
| com.oplus.obrain | /my_stock/non_overlay/app/OBrain/OBrain.apk | OBrain.apk | 4,701,142 |
| com.oplus.smartengine | /product/app/SmartEngine/SmartEngine.apk | SmartEngine.apk | 23,258,564 |
| com.oplus.aiwriter | /product/app/AIWriter/AIWriter.apk | AIWriter.apk | 31,695,516 |
| com.oplus.colorx | /product/app/Colorx/Colorx.apk | Colorx.apk | 23,374,495 |
| com.oplus.aiseal | /product/priv-app/AISeal/AISeal.apk | AISeal.apk | 3,441,206 |
| com.oplus.gleanerservice | /product/app/Gleaner/Gleaner.apk | Gleaner.apk | 32,609,265 |
| com.oplus.metis | /product/priv-app/Metis/Metis.apk | Metis.apk | 35,772,200 |
| com.oplus.engineercamera | /system_ext/app/OplusCommercialEngineerCamera/OplusCommercialEngineerCamera.apk | OplusCommercialEngineerCamera.apk | 34,125,737 |
| com.android.appsearch.aiseal.config | /system/app/AppSearchAiSealConfig/AppSearchAiSealConfig.apk | AppSearchAiSealConfig.apk | 12,585 |
| com.coloros.floatassistant | /product/app/FloatAssistant/FloatAssistant.apk | FloatAssistant.apk | 38,255,961 |
| com.coloros.accessibilityassistant | /product/app/ColorAccessibilityAssistant/ColorAccessibilityAssistant.apk | ColorAccessibilityAssistant.apk | 56,910,620 |
| com.oplus.aod | /product/app/Aod/Aod.apk | Aod.apk | 43,720,266 |
| com.oplus.aiunit | /product/priv-app/AIUnit/AIUnit.apk | AIUnit.apk | 88,366,768 |
| com.oplus.aiassistant | /product/priv-app/aiassistant/aiassistant.apk | aiassistant.apk | 45,974,986 |
| com.coloros.lockassistant | /product/priv-app/LockAssistant/LockAssistant.apk | LockAssistant.apk | 14,805,397 |
| com.oplus.safecenter | /system_ext/app/SafeCenter/SafeCenter.apk | SafeCenter.apk | 29,077,546 |
| com.heytap.cloud | /product/app/CloudService/CloudService.apk | CloudService.apk | 31,497,400 |
| com.heytap.mcs | /product/app/MCS/MCS.apk | MCS.apk | 27,421,805 |

## Collected — `apps/google/` (new dir, 30 APKs)
AICore(21,019) · AndroidPlatformServices(29,543,426) · GoogleServicesFramework(1,124,332) ·
SpeechServicesByGoogle(74,917,114) · LatinImeGoogle(80,776,843) · talkback(44,435,283) ·
Wellbeing(30,550,057) · CalendarGoogle(30,656,269) · FamilyLinkParentalControls(31,345,884) ·
GoogleFiles(27,389,657) · SetupWizard(19,607,420) · EuiccGoogle(16,728,321) ·
DocumentsUIGoogle(9,940,828) · SearchSelector(6,761,276) · Gemini(5,358,868) ·
AndroidAutoStub(4,097,016) · GooglePackageInstaller(3,976,288) · ConfigUpdater(3,778,530) ·
GoogleLens(3,402,918) · GoogleLocationHistory(2,700,122) · GoogleAssistantShell(2,422,293) ·
GooglePartnerSetup(1,661,605) · CaptivePortalLoginGoogle(1,559,712) · NetworkStackGoogle(1,206,797) ·
GoogleFeedback(544,588) · GooglePrintRecommendationService(197,164) ·
modulemetadata(49,703) · mainline.adservices(21,026) · mainline.telemetry(20,958) · GoogleExtShared(16,854)

Index: `apps/APPS-MANIFEST-2026-11-29.tsv`. Skips + reasons: `apps/_skipped_large.txt`.

## Findings
1. `com.oplus.aiunit` / `com.oplus.aiassistant` / `com.google.android.aicore` active copies are
   `/data/app` Play updates; collected files are the ROM-shipped bases. Package identity confirmed
   by grepping UTF-16 strings in each APK's `AndroidManifest.xml`.
2. No Breeno/Osense/Dolphin/speech-assist packages on this global build; the AI stack is
   AIUnit + AIAssistant + AICore + Atlas + Gemini/GSA.
3. No `com.oplus.account` / `com.heytap.usercenter` / `com.heytap.openid` / `com.coloros.account`.
   Account surface = `com.oneplus.account` (KeKeUserCenter, already held) + `com.oplus.pay` (KeKePay).
4. No Messages / Google Dialer / Wallet / Pixel Launcher on this build.
5. Permission XMLs needed by the new packages were already collected
   (`privapp-permissions-oplus-common.xml`, `-com.oplus.ota.xml`, `privapp-permissions-google-aicore.xml`,
   `fingerprint_auth_prompt_skip_list.xml`) — no re-pull.
6. Flattening pass: previous `adb pull <dir>/ <dest>/` calls had produced a duplicate level.
   Fixed `permissions/*/permissions/*` (168 files), `vintf/{system_ext,product}/vintf/*`,
   `init/product-core/init/*`, `overlays/*/overlay/*`, `overlays/product/*/*/*`, and
   `config/sysconfig/*/sysconfig/*`. File counts after flatten: perms 27/81/21/45 (vendor has `sku_sweet/`),
   overlays intact, no data loss.

## Log
- `adb pull` 20 AI/account APKs -> apps/oplus (all ok)
- `adb pull` 30 Google APKs -> apps/google (all ok)
- `find apps -size +99M` -> only pre-existing `apps/oplus/OplusCamera.apk` (191 MB) and `apps/oplus/Settings.apk` (279 MB)
- `find . -type f | wc -l` -> 26124 ; `du -sh apps` -> 2.1G (oplus 1.7G, google 415M)
- `ruby -ryaml` -> manifest.yaml parses and loads (apps_oplus 51, apps_google 30)
- no device writes, no commits

## Large-APK pass (2026-11-29, Git LFS enabled)
The earlier 100 MB per-file cap is lifted. Every >100 MB system-partition APK is now collected
and md5-verified against the live device (adb id dd89fda1, CPH2573 / 17.0.0.181).

Device scan (`find ... -size +100M` over system/app, system/priv-app, system_ext/{app,priv-app},
product/{app,priv-app}, my_* , odm/app) returned 19 unique APKs. All are held locally.

### Previously skipped, now pulled
| size | package | source | collected |
|---|---|---|---|
| 311,367,348 | com.heytap.browser | /product/app/Browser/Browser.apk | apps/oplus/Browser.apk |
| 309,737,620 | com.google.android.googlequicksearchbox | /product/priv-app/GoogleVelvet_CTS/GoogleVelvet_CTS.apk | apps/google/GoogleVelvet_CTS.apk |
| 168,791,041 | com.google.android.apps.maps | /product/app/Maps/Maps.apk | apps/google/Maps.apk |
| 166,075,746 | com.google.android.gm | /product/app/Gmail2/Gmail2.apk | apps/google/Gmail.apk |
| 160,953,251 | com.google.android.apps.photos | /product/app/Photos/Photos.apk | apps/google/Photos.apk |
| 117,556,138 | com.google.android.youtube | /product/app/YouTube/YouTube.apk | apps/google/YouTube.apk |
| 114,741,318 | com.google.android.apps.tachyon | /product/app/Meet/Meet.apk | apps/google/Meet.apk |
| 113,662,429 | com.oplus.phonemanager | /product/priv-app/PhoneManager/PhoneManager.apk | apps/oplus/PhoneManager.apk |
| 103,357,349 | com.oplus.aimemory | /product/app/AIMemory/AIMemory.apk | apps/oplus/AIMemory.apk |

### Defects found and fixed
1. `apps/google/Phonesky.apk` was a truncated 7,929,856-byte partial of a 107,705,344-byte APK
   (`unzip -l` -> "End-of-central-directory signature not found"). Re-pulled from
   `/product/priv-app/Phonesky/Phonesky.apk`; md5 `e8222b2aa192250c835ada614f9e949e` now matches.
2. Gmail had been saved as `Gmail2.apk`; renamed to the agreed `apps/google/Gmail.apk`
   (md5 `4a32d9429d2dd29413f3757ef646070e` == device).

### Also >100 MB, already collected (md5-verified this pass)
com.oneplus.gallery 387,753,338 · com.android.settings 279,189,777 ·
com.google.android.webview 254,600,335 · com.oneplus.note 230,298,987 ·
com.google.android.trichromelibrary 198,873,531 · com.oplus.camera 191,677,812 ·
com.oplus.games 163,176,218 · andes.oplus.documentsreader 145,252,433 ·
com.oplus.stdsp 126,871,026 · com.oplus.themestore 124,055,576 ·
com.heytap.market 123,963,145 · com.coloros.ocrscanner 120,019,975 ·
com.android.systemui 116,517,969 · com.coloros.translate 113,144,180

Notes: OppoNote2, OppoTranslation, OcrScanner and OplusDocumentsReader ship in
`/my_stock/del-app/` (staged-deleted), not app/priv-app. Package names for all big APKs were
read from their binary AndroidManifest.xml (no aapt on host; /tmp script), not guessed.

### Verification
- 9 target pulls: `stat` size == device `stat` size, md5 identical, `unzip -l` OK.
- 23 APKs >100 MB, 3.86 GB total; apps/ = 5.6 GB, 103 APKs.
- `APPS-MANIFEST-2026-11-29.tsv`: 74 rows, all rows re-stat'd against disk -> 0 mismatches,
  no duplicate packages.
- `_skipped_large.txt`: all reason-1 rows cleared; /data/app (reason 2) rows retained.
- No device writes (adb pull/stat/md5 only), no commits.

### LFS follow-up
`.gitattributes` only covered OplusCamera.apk and Settings.apk. Added explicit LFS rules for the
other 21 >100 MB APKs (all were untracked, so no history rewrite needed). Verified with
`git check-attr filter` over every >100 MB file -> all `lfs`. ROM-level `manifest.yaml`
`apps_oplus.count` 51->64, `apps_google.count` 30->39, and the stale "not collected" claims
replaced with `large_apks_collected` / `over_100mb_collected`.

## State
task: large-apk-collect (no task id in prompt)
status: done
last_verified: 2026-11-29 — `stat`/`md5sum` of 9 targets == device; `unzip -l` OK x9;
  `Phonesky.apk` re-pulled (107705344, md5 e8222b2a...) after truncated partial found;
  `Gmail2.apk` -> `Gmail.apk` (md5 4a32d942...); device `find -size +100M` = 19 unique APKs,
  all present locally (23 files incl. 4 from /my_stock/del-app, 3.86 GB); manifest 74 rows,
  0 stat mismatches; `.gitattributes` 24 lines, all >100 MB APKs LFS-covered.
next_step: none — ready for the owner to `git add` + LFS push (not done here).
