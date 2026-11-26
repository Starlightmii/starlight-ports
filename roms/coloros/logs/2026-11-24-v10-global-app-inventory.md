# V10 global app inventory — 2026-11-24

Read-only audit. No device writes, no fastboot, no installs. Report only.

## Sources and method

| Source | Use |
|---|---|
| `/run/media/starlight/Data Storage/StarlightPorts-backup/ports/DNA_V2_FINAL.tar.zst` (5.0 GB) | Targeted `tar --zstd -tf` TOC, then **one** `tar --zstd -xf -T` pass extracting only the 392 APK members (5.7 GB) — no whole-archive extract |
| APK `AndroidManifest.xml` (binary AXML string pool) | Exact package names for all 392 donor APKs |
| `roms/coloros/FEATURE_DECISIONS.md` (FROZEN 309/309) | Owner KEEP / REMOVE / REPLACE / SKIP / ADD authority |
| `/run/media/starlight/Windows-SSD/v10/logs/v10-donor-v2.md` | Donor-v2 staging manifest (241 KEEP app dirs, byte sizes, source paths) |
| `roms/coloros/debloat.yaml` | Confirms no per-package debloat; only partition-level exclusions |
| Live device (read-only) | `pm list packages` = 470 installed (461 system + 9 user); `pm list packages -u` = same 470 → **zero uninstalled records**; `pm list packages -d` = 7 disabled |

Package names were read from the APKs, not guessed from directory names. "Present" means the package is installed on live V10 right now.

## Headline result

- 392 donor APKs → **379 packages already installed on live V10; only 13 missing.**
- Of the 13 missing, **only one is a useful global app** (`AppBooster`), one is a GMS split-component that is only useful inside GmsCore, and eleven are Chinese AI plugins, Sogou IME, RROs, or fsverity metadata.
- **No SAFE candidate exists:** every restorable useful donor app is a system/priv-app, so none can be restored by plain `adb install` without touching system partitions. Restore = MANUAL file push with permissions/SELinux, or simply enabling an already-installed disabled package.
- Conclusion: V10's useful-app backfill list is effectively **empty**. Do not run a broad "install from donor" campaign. Only item #1 is a genuine restore candidate.

## Ranked inventory (40 useful global apps)

Ranked by restore priority, then usefulness. `FD` = FEATURE_DECISIONS status; `unlisted` = gate default KEEP (not a decision row). Mark: **MANUAL** = push/enable required, **SAFE** = plain `adb install` sufficient, **SKIP** = no action (already present).

| # | App (donor dir) | Package | MB | Source path in archive | FD | Live | Mark |
|--:|---|---|--:|---|:--:|:--:|:--:|
| 1 | AppBooster | `com.oplus.appbooster` | 4.5 | `DNA_V2_FINAL/system_ext/priv-app/AppBooster/AppBooster.apk` | KEEP | **MISSING** | **MANUAL** |
| 2 | GMS policy sidecar (GmsCore split) | `com.google.android.gms.policy_sidecar_aps` | 28.2 | `DNA_V2_FINAL/my_product/priv-app/GmsCore/m/independent/AndroidPlatformServices.apk` | KEEP | **MISSING** | **MANUAL** |
| 3 | AndroidAutoStubCN | `com.google.android.projection.gearhead` | 3.9 | `DNA_V2_FINAL/my_product/priv-app/AndroidAutoStubCN/AndroidAutoStubCN.apk` | KEEP | DISABLED | **MANUAL** |
| 4 | Velvet / Google app (CTS) | `com.google.android.googlequicksearchbox` | 337.4 | `DNA_V2_FINAL/my_product/priv-app/Velvet/Velvet.apk` | REMOVE¹ | installed | SKIP |
| 5 | Play Store | `com.android.vending` | 103.7 | `DNA_V2_FINAL/my_product/priv-app/PlayStore/PlayStore.apk` | KEEP | installed | SKIP |
| 6 | GoogleServicesFramework | `com.google.android.gsf` | 1.1 | `DNA_V2_FINAL/my_product/non_overlay/priv-app/GoogleServicesFramework/GoogleServicesFramework.apk` | KEEP | installed | SKIP |
| 7 | ConfigUpdater | `com.google.android.configupdater` | 3.6 | `DNA_V2_FINAL/my_product/priv-app/ConfigUpdater/ConfigUpdater.apk` | KEEP | installed | SKIP |
| 8 | GooglePrintRecommendationService | `com.google.android.printservice.recommendation` | 0.2 | `DNA_V2_FINAL/my_product/non_overlay/app/GooglePrintRecommendationService/GooglePrintRecommendationService.apk` | KEEP | installed | SKIP |
| 9 | ARCore | `com.google.ar.core` | 1.1 | `DNA_V2_FINAL/my_stock/app/ARCore/ARCore.apk` | KEEP | installed | SKIP |
| 10 | OPSynergy | `com.oplus.linker` | 67.0 | `DNA_V2_FINAL/my_stock/priv-app/OPSynergy/OPSynergy.apk` | KEEP | installed | SKIP |
| 11 | FileManager | `com.coloros.filemanager` | 43.3 | `DNA_V2_FINAL/my_stock/app/FileManager/FileManager.apk` | KEEP | installed | SKIP |
| 12 | Calculator2 | `com.coloros.calculator` | 19.0 | `DNA_V2_FINAL/my_stock/app/Calculator2/Calculator2.apk` | KEEP | installed | SKIP |
| 13 | Clock | `com.coloros.alarmclock` | 47.1 | `DNA_V2_FINAL/my_stock/app/Clock/Clock.apk` | KEEP | installed | SKIP |
| 14 | OppoCompass2 | `com.coloros.compass2` | 10.8 | `DNA_V2_FINAL/my_stock/app/OppoCompass2/OppoCompass2.apk` | KEEP | installed | SKIP |
| 15 | Aod | `com.oplus.aod` | 37.8 | `DNA_V2_FINAL/my_stock/app/Aod/Aod.apk` | KEEP | installed | SKIP |
| 16 | Screenshot | `com.oplus.screenshot` | 55.1 | `DNA_V2_FINAL/my_stock/priv-app/Screenshot/Screenshot.apk` | KEEP | installed | SKIP |
| 17 | OplusScreenRecorder | `com.oplus.screenrecorder` | 17.1 | `DNA_V2_FINAL/my_stock/priv-app/OplusScreenRecorder/OplusScreenRecorder.apk` | KEEP | installed | SKIP |
| 18 | OppoGallery2 | `com.coloros.gallery3d` | 358.1 | `DNA_V2_FINAL/my_stock/priv-app/OppoGallery2/OppoGallery2.apk` | KEEP | installed | SKIP |
| 19 | VideoGallery | `com.coloros.video` | 23.2 | `DNA_V2_FINAL/my_stock/priv-app/VideoGallery/VideoGallery.apk` | KEEP | installed | SKIP |
| 20 | PhoneManager | `com.coloros.phonemanager` | 103.1 | `DNA_V2_FINAL/my_stock/priv-app/PhoneManager/PhoneManager.apk` | KEEP | installed | SKIP |
| 21 | SmartSideBar | `com.coloros.smartsidebar` | 26.3 | `DNA_V2_FINAL/my_stock/app/SmartSideBar/SmartSideBar.apk` | KEEP | installed | SKIP |
| 22 | SecurePay | `com.coloros.securepay` | 14.0 | `DNA_V2_FINAL/my_stock/app/SecurePay/SecurePay.apk` | KEEP | installed | SKIP |
| 23 | RemoteControl (IR) | `com.oplus.remotecontrol` | 54.8 | `DNA_V2_FINAL/my_product/priv-app/RemoteControl/RemoteControl.apk` | KEEP | installed | SKIP |
| 24 | SystemClone | `com.coloros.systemclone` | 14.5 | `DNA_V2_FINAL/my_product/priv-app/SystemClone/SystemClone.apk` | KEEP | installed | SKIP |
| 25 | WifiBackupRestore | `com.oplus.wifibackuprestore` | 11.7 | `DNA_V2_FINAL/my_stock/app/WifiBackupRestore/WifiBackupRestore.apk` | KEEP | installed | SKIP |
| 26 | FindMyPhone | `com.coloros.findmyphone` | 43.2 | `DNA_V2_FINAL/my_stock/priv-app/FindMyPhone/FindMyPhone.apk` | unlisted | installed | SKIP |
| 27 | GlobalSearch | `com.heytap.quicksearchbox` | 67.0 | `DNA_V2_FINAL/my_stock/priv-app/GlobalSearch/GlobalSearch.apk` | KEEP | installed | SKIP |
| 28 | AICallAssistant | `com.oplus.aicall` | 46.0 | `DNA_V2_FINAL/my_product/priv-app/AICallAssistant/AICallAssistant.apk` | KEEP | installed | SKIP |
| 29 | AIWriter | `com.oplus.aiwriter` | 31.8 | `DNA_V2_FINAL/my_stock/app/AIWriter/AIWriter.apk` | KEEP | installed | SKIP |
| 30 | OBrain | `com.oplus.obrain` | 5.1 | `DNA_V2_FINAL/my_stock/non_overlay/app/OBrain/OBrain.apk` | KEEP | installed | SKIP |
| 31 | AISeal | `com.oplus.aiseal` | 3.3 | `DNA_V2_FINAL/my_stock/priv-app/AISeal/AISeal.apk` | KEEP | installed | SKIP |
| 32 | DeepThinker | `com.oplus.deepthinker` | 28.7 | `DNA_V2_FINAL/system_ext/priv-app/DeepThinker/DeepThinker.apk` | KEEP | installed | SKIP |
| 33 | AIWidgets | `com.oplus.aiwidgets` | 3.8 | `DNA_V2_FINAL/my_stock/app/AIWidgets/AIWidgets.apk` | unlisted | installed | SKIP |
| 34 | Wallpapers | `com.oplus.wallpapers` | 105.7 | `DNA_V2_FINAL/my_stock/priv-app/Wallpapers/Wallpapers.apk` | KEEP | installed | SKIP |
| 35 | WallpaperChooser | `com.android.wallpaper.livepicker` | 32.5 | `DNA_V2_FINAL/my_stock/app/WallpaperChooser/WallpaperChooser.apk` | KEEP | installed | SKIP |
| 36 | KeyguardClockBase | `com.oplus.keyguard.clock.base` | 8.5 | `DNA_V2_FINAL/system_ext/app/KeyguardClockBase/KeyguardClockBase.apk` | KEEP | installed | SKIP |
| 37 | KeyguardPersonalityClocks | `com.oplus.keyguard.personality.clocks` | 16.1 | `DNA_V2_FINAL/system_ext/app/KeyguardPersonalityClocks/KeyguardPersonalityClocks.apk` | KEEP | installed | SKIP |
| 38 | KeyguardStyleWidget | `com.oplus.keyguard.style.widgets` | 11.1 | `DNA_V2_FINAL/system_ext/app/KeyguardStyleWidget/KeyguardStyleWidget.apk` | KEEP | installed | SKIP |
| 39 | LinktoWindows | `com.microsoft.appmanager` | 79.6 | `DNA_V2_FINAL/my_stock/priv-app/LinktoWindows/LinktoWindows.apk` | KEEP | installed | SKIP |
| 40 | OShare | `com.coloros.oshare` | 24.9 | `DNA_V2_FINAL/my_stock/priv-app/OShare/OShare.apk` | KEEP | installed | SKIP |

¹ Velvet is a REMOVE decision in FEATURE_DECISIONS (`GoogleVelvet_CTS`, 321 MB), but `com.google.android.googlequicksearchbox` is installed on live V10 and `2026-11-23-v9-deep-audit-gap-closure.md:29` records it as restored for Circle-to-Search. Do not remove it from live without re-verifying CTS.

## Restore notes for the three candidates

1. **AppBooster** — the only clean useful gap. KEEP in FEATURE_DECISIONS but absent from live. It is a `system_ext/priv-app`, so a plain `adb install` may fail on privileged permissions/signature. Preferred: push `AppBooster.apk` to `/system_ext/priv-app/AppBooster/`, match owner/mode/SELinux context of a sibling priv-app, `restorecon`, reboot, then `pm path com.oplus.appbooster`. Verify one change at a time per the V10 vision rules.
2. **GMS policy sidecar** — a split of GmsCore, not a standalone useful app. It only belongs inside the existing GmsCore split tree (`GmsCore/m/independent/`). Push only if GMS logcat shows a missing policy sidecar; otherwise SKIP. Installing it as a normal app will not help.
3. **AndroidAutoStubCN** — already installed but **disabled**. No install needed: `pm enable com.google.android.projection.gearhead`, then verify Android Auto. Not a donor-file restore.

## Disabled-but-installed (enable, do not install)

`com.oneplus.backuprestore`, `com.oplus.ohome`, `com.google.android.projection.gearhead`, `net.oneplus.forums`, `com.google.android.gms.supervision`, `com.android.virtualization.terminal`, `com.android.nfc`. Only Gearhead is a useful global feature; BackupAndRestore/OPForum come from the SYS prepack (not the DNA archive). NFC is intentionally disabled on sweet.

## Excluded from ranking (per task scope)

- **Owner debloated (REMOVE/REPLACE):** Maps, Gmail2, Photos, YouTube, Meet, GPay3, GoogleWallet, Chrome64, CalendarGoogle, GoogleDialer→InCallUI, Messages→COS Messages, GooglePackageInstaller→InstallerX, Browser→Via, GoogleFindMyDevice, GoogleFitbit, GoogleHome, GoogleOne, Drive, Videos, YTMusic, KeKeThemeSpace, KeKeUserCenter, OplusGames, EAOnePlusStore, OplusDocumentsReader, OppoNote2, OppoTranslation, OcrScanner, Pictorial, NewSoundRecorder, Cota, Omacp, MDSService, OplusGestureUI, UpgradeGuide, PostmanService, atfwd, NfcEngineerTest, satellite/NTN/Rsmc/TTSat, Facebook trio.
- **Device-specific camera / HAL / ODM / vendor / CSRMs:** OplusCamera, CameraExtensionsProxy, all `odm/etc/camera` and camera libs, Qualcomm CNE/IFAAService/Soter/TimeService/UIM, `com.gms.android.ncm.overlay.common`, fingerprint/cutout RROs, `com.google.ar.lens` (not a usable Lens app here).
- **Chinese bloat / region AI plugins:** SogouInput (`com.sohu.inputmethod.sogouoem`, 95 MB, missing on live — deliberately), `com.oplus.aiunit.plugin.pcr` (14.1 MB), `plugin.fullsearchllm` (5.3 MB), `plugin.livephotomatting` (2.5 MB), `plugin.cloudEntityExtraction` (2.2 MB) — all four missing on live and CN-region only; `com.oplus.promoniter` (16.2 MB), `com.coloros.regservice`, `com.opos.ads`, `KeKeOplusThemeStore-CN`.
- **Metadata/overlays with no user value:** `BuildManifest.apk`, `BuildManifestSystemExt.apk`, `com.qti.overlay.framework.nonmodem`, `aon.frameworkres.overlay.product`.

## Accuracy caveats

- Sizes are raw APK bytes extracted from the archive; FEATURE_DECISIONS sizes are `du -sm` of whole app dirs (APK + oat/lib), so they are a few MB larger.
- Several FEATURE_DECISIONS REMOVE rows are nevertheless **installed** on live V10 (`com.oplus.upgradeguide`, `com.oplus.postmanservice`, `com.oplus.engineernetwork`, `com.oplus.vip`, `com.oplus.pay`, `com.oplus.themestore`, `com.coloros.soundrecorder`). Live V10 derives from the V8 base plus goal tree, not strictly from the frozen decision set. Treat live `pm` state as authoritative for this report.
- Apps sourced from the SYS/REST prepacks (e.g. LatinImeGoogle/Gboard, GoogleGemini, GoogleLens, GoogleFiles, Wellbeing, Phonesky-equivalent, KeyChain, Fido2Client, MoseyApp) were checked against live packages and are all installed; they are omitted from the table to keep source paths inside the named DNA archive.
