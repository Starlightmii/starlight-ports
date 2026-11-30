# ColorOS 17 (sweet) — live build `CPH2573_17.0.0.181(EX01)` resource collection

> **Status:** Collected from the **live** device at build `CPH2573_17.0.0.181(EX01)` (OTA `CPH2573_11.H.88_3880_202611261700`, 2026-11-26). This is the current OS after applying OTA updates on top of the older `ColorOS17-sweet-v176-20261124.zip`. This folder documents what the *running* OS actually ships so other ROMs can reuse the resources.

## Live device identity (the OS that was actually running)

| Field | Value |
|-------|-------|
| Display build | `CPH2573_17.0.0.181(EX01)` |
| OTA version | `CPH2573_11.H.88_3880_202611261700` |
| Fingerprint | `OnePlus/CPH2573IN/OP595DL1:17/CP2A.260605.016/U.R4T3.22751b6_43faa1_435e14:user/release-keys` |
| System fingerprint | `qti/qssi_64/qssi_64:17/CP2A.260605.016/1793246579074:user/release-keys` |
| ODM/vendor fp | `Redmi/sweet_global/sweet:13/TKQ1.221013.002/V14.0.9.0.TKFMIXM:user/release-keys` (Xiaomi sweet vendor) |
| Android / API | 17 / 37 (compileSdk 37) |
| Security patch | 2026-11-01 |
| SoC | SM7150 (Snapdragon 732G), `sm6150`, `ro.soc.model=SM7150` |
| Boot state | `ro.boot.verifiedbootstate=green`, `veritymode=enforcing`, `vbmeta.device_state=locked`, digest `1376ab7e...b7f32` |
| Bootloader | locked (`ro.boot.flash.locked=1`) |
| Ab OTA partitions | abl, aop, aop_config, bluetooth, boot, cpucp, devcfg, dsp, dtbo, featenabler, hyp, imagefv, init_boot, keymaster, modem, my_bigball/carrier/company/engineering/heytap/manifest/preload/product/region/stock, odm, oplus_sec, product, qupfw, recovery, shrm, splash, system, system_dlkm, system_ext, tz, uefi, vbmeta(+system/vendor), vendor, vendor_boot, vendor_dlkm, xbl(+config/ramdump) |

## Live partition layout (all EROFS ro)

`/`=`dm-0`, `/system_ext`=`dm-1`, `/product`=`dm-2`, `/vendor`=`dm-5`, `/odm`=`dm-12`, `/my_product`=`dm-3`, `/my_stock`=`dm-6`, `/my_region`=`dm-7`, `/my_manifest`=`dm-4`, `/my_engineering`=`dm-8`, `/my_carrier`=`dm-9`, `/my_bigball`=`dm-10`, `/my_heytap`=`dm-11`. `/mnt/vendor/persist`=ext4 rw. `/vendor/dsp`=ext4.

Firmware inventory: `firmware/firmware_list.txt` (vendor/firmware, firmware_mnt, dsp), `firmware/firmware_props.txt` (modem/adsp/cdsp/tz/hyp/abl/xbl/keymaster/qupfw props).

## Contents

| Directory | What it holds |
|-----------|---------------|
| `sweet-extras/` | The **Sweet Extras** app + permissions (see below) |
| `integrity/` | The whole attestation/Play Integrity stack the ROM ships |
| `integrity/keybox/cos_attest.xml` | **Built-in ROM keybox** (`/system/etc/security/cos_attest.xml`) |
| `integrity/framework/` | `cos-keybox.jar` (`/system/framework/cos-keybox.jar`) + decompiled sources |
| `integrity/vendor-service/oplus_hal_stubs` | The `oplus_hal_stubs` binary that implements `vendor.cos.extras.ICosExtras` |
| `integrity/selinux/` | SELinux types/rules for `cos_extras_*` and `oplus_hal_data_file` |
| `overlays/` | Overlay inventory (system UI / GMS / carrier / settings) + the donor RRO APKs themselves |
| `overlays/starlight/` | 14 live Starlight Hold/About RROs (from the running module) |
| `props/`, `identity/`, `partitions/`, `selinux/`, `init/`, `firmware/` | Raw live dumps |
| `props/build-props/` | Raw per-partition `build.prop` (which partition *owns* each prop — see deep-collect log) |
| `vintf/` | Framework-side VINTF: `/system`, `/system_ext`, `/product` manifests + compatibility matrices |
| `selinux/{system,system_ext,product}/` | Full sepolicy sources incl. `mapping/*.cil` (202404/202504/202604 + 31.0–34.0) |
| `permissions/{system,system_ext,product,vendor}/` | `platform-oplus.xml`, `privapp-permissions-oplus.xml`, `com.oplus.features_config.xml`, QTI perm XMLs |
| `config/sysconfig/`, `config/my_partitions/` | `preinstalled-packages-*`, hiddenapi allowlists, `my_*` default-permissions/extension/sysconfig |
| `framework/` (trio) | `framework.jar` + `services.jar` + `framework-res.apk` from this exact build (matched pair) |
| `framework/more/` | 43 more framework jars (telephony-common, ims-common, voip-common, framework-telecom, subsystem-framework, QPerformance/QX/Ux, WfdCommon, …) |
| `system_ext-framework/` | `oplus-framework-res.apk` + `oplus-telephony-common`/`oplus-wifi-service`/`oplus-subsystem-service`/QTI IMS jars |
| `apex/apex_list.txt` | APEX inventory (this build ships only `com.android.vndk.v34.apex`) |
| `apps/package_list*.txt` | `pm list packages -f` inventory (535 pkgs / 35 third-party) |
| `apps/oplus/`, `apps/google/` | 51 OPLUS/ColorOS + 30 Google system APKs; index in `apps/APPS-MANIFEST-2026-11-29.tsv`, skips in `apps/_skipped_large.txt` |
| `odm/` | Whole `/odm` (59): Dolby DMS/DMS360/DAX HALs, codec2 shims, 4 SKU build props, `precompiled_sepolicy`, vintf/init/selinux |
| `system/etc/` | 443 files: audio_effects, apns-conf, bluetooth/, full permissions+sysconfig, security/cacerts, displayconfig, motion_predictor |
| `system_ext/etc/` | 564 files: OPLUS configs + the 24 init rc / 7 permissions / 4 sysconfig (missing earlier) |
| `product/etc/` | 73 files: product permissions/sysconfig/security/vintf |
| `my_product/etc/` | 387 files: OPLUS audio policy overrides, camera LUTs, vibrator, VRR/refresh, SAR, wifi product |
| `my_stock/etc/` | 51 files: power_profile, thermal, omoji, gamespace, startup |
| `vendor-boot/` | Boot chain + vendor (boot.img.zst, dtbo, vbmeta, firmware-boot, vendor config/drivers/camera/audio/lib64-hw/lib-hw/hal-bin/etc) — see `vendor-boot/README.md` |
| `kernel/` | `/proc/config.gz` decoded, cmdline, version, DT QCOM ids (kernel = 4.14.357-openela-VantomKernel) |
| `inventory/` | Full lib/bin/app path lists (vendor lib64 619, vendor lib 294, vendor bin 251, system lib64 938, app APKs) |
| `perf-optimization/` | Performance props + 42 configs (oomadj, thermal, perfservice, VRR/refresh-rate) |
| `donor-abi/` | Donor ABI analysis (64-bit OnePlus 12 donor vs 32-bit-capable sweet vendor) |
| `ota/` | OTA system: Cota/OTA/RomUpdate APKs + cotad + server config + build-our-own playbook |
| `cutout-dynisland/` | Camera cutout + Dynamic Island (framework overlay, screenhole props, Seedling plugin + decompiled sources) |
| `logs/` | Collection notes (`collection-log.md`, `2026-11-29-deep-collect.md`, `2026-11-30-*`) |

---

## Sweet Extras app

- Package `com.cos.sweetextras`, label "Sweet Extras", version 1.2 (code 3), minSdk 33 / target 35 / compileSdk 37.
- APK: `/system_ext/priv-app/CosSweetExtras/CosSweetExtras.apk` — `sweet-extras/apk/`.
- Permissions: `sweet-extras/permissions/privapp-permissions-cos-extras.xml` (system_ext).
- Registered in Settings as a "special function" via
  `com.android.settings.MANUFACTURER_APPLICATION_SETTING` + `com.oplus.settings.category.ia.special_function`.
- Decompiled sources: `sweet-extras/decompiled/jadx/`.
- `dumpsys package` snapshot: `sweet-extras/dumpsys_package.txt`.

### What it does
1. **Attestation & Keybox** — import `keybox.xml`, fetch remote keybox over HTTPS, check Google revocation status, reset to built-in. Live status: ROM Built-in, EC key, Google root, chain valid, leaf `CN=da993da33b744eab32ccf333a6747412` (matches the built-in keybox leaf, expiry 2026-12-04).
2. **Play Integrity & Targets** — PIF profile (`pif.json` import/edit/remote/reset, currently ROM's sealed profile), attestation security patch (`patch.txt`), `targets.txt` per-app auto/leaf-hack/skip, restart GMS+Play Store.
3. **System blur + Extra Dim** — blur tiers Off/Light/Medium/High (writes `system_material_blur_enable`, `disable_window_blurs`, SF boot tier via `sys.cos.blur_boot`), and Extra Dim below 2-nit (`reduce_bright_colors_*`). Live: blur level 0 (off), dim off.

## Integrity stack (how it works)

The ROM ships a **custom vendor attestation service** + a **framework jar** that re-signs the OEM attestation chain with a ROM keybox.

- **Vendor binder service:** `vendor.cos.extras.ICosExtras/default`, SELinux domain `cos_extras_service`,
  implemented by `/system/bin/oplus_hal_stubs` (domain `hal_oplus_port_exec` → `hal_oplus_port`).
  Binder transactions (see `ExtrasClient.java`): 1=set keybox, 2=clear keybox, 3=set pif, 4=clear pif,
  5=set targets, 6=clear targets, 7=set patch, 8=clear patch, 9=get config, 10=set blur level, 11=restart SystemUI.
  Config state is returned as `key=value` lines (fields: `keybox_source`, `keybox_size`, `keybox_mtime`, `builtin_keybox1`, `pif_source`, `patch_custom`, `blur_level`, `blur_reboot_needed`, `sf_blur`, `gauss_level`, `debug_gauss`, `anim_level`, `ram_tier`).
- **Built-in keybox:** `/system/etc/security/cos_attest.xml` (1 keybox, `DeviceID="integritybox"`, ECDSA, 4-cert chain ending at Google Droid CA3, leaf = the `da993da3...` cert). This is the "ROM built-in" the UI resets to.
- **Custom user data dir:** `/data/misc/oplus_hal/` (SELinux `oplus_hal_data_file`, from `plat_file_contexts:772`). The service stores `keybox.xml`, `pif.json`, `targets.txt`, `patch.txt` here; config feature-flags are committed as `.cos_sweet_*` marker files (e.g. `.cos_sweet_pkgcache_v16`, `.cos_sweet_blur_v6`).
- **Framework jar:** `/system/framework/cos-keybox.jar` (package `k.*` + `com.oplus.port.compat`). Installs a `KeyStoreSpi` that wraps AndroidKeyStore, blocks DroidGuard unless a keybox is present, and re-signs attestation cert chains using the loaded keybox (`d.p()`). Reads `ro.boot.vbmeta.digest` for the verified-boot hash (tag 704) and bakes `SECURITY_PATCH` into the attestation extension.
- **SELinux rules (from `plat_sepolicy_debug.cil`):**
  - `cos_extras_service` — service_manager type; `hal_oplus_port` can add/find, `priv_app`/`platform_app`/`system_app`/`system_server` can find.
  - `cos_extras_prop` — property type for `sys.cos.blur_apply`, `sys.cos.restart_sysui` (`plat_property_contexts:1981-1982`); `hal_oplus_port` can set/read.
  - `oplus_hal_data_file` — data_file/core_data_file; `hal_oplus_port` and `cos_post_boot` get full dir/file access; `gmscore_app` gets dir search/getattr (so GMS can read the signed material).
  - Service context: `plat_service_contexts:753` → `vendor.cos.extras.ICosExtras/default` = `cos_extras_service`.

### Reuse notes for other ROMs
- The app + `oplus_hal_stubs` + `cos-keybox.jar` + `cos_attest.xml` + `oplus_hal_data_file` SELinux type + `cos_extras_service`/`cos_extras_prop` are all **self-contained** — they do not depend on the rest of ColorOS for integrity.
- GMS/Play only needs the service to be present and the framework jar to be loaded (Zygisk can inject it; see the `cos-keybox-loader` fix). The keybox is a shared/leaked Google-issued key (expires 2026-12-04) — reusable as-is for STRONG attestation on a locked bootloader, but Google may revoke it.
- `ro.boot.vbmeta.digest` must be non-empty for the boot-hash attestation tag; a custom vbmeta digest will be propagated into the attestation certificate.

---

## Everything "special" collected from the live OS

This is the full set of OPLUS/OPPO/ColorOS-unique resources pulled from the running build.
Each is a self-contained, reusable asset (no ROM binary commits — see `.gitignore`; only
the key binaries are kept here as collected references).

### 1. OPPO/OPLUS system apps — `apps/oplus/` (51 APKs)
Original set: `COSA`, `CosSweetExtras`, `KeKeUserCenter`, `KeKePay`, `OplusAppPlatform`,
`OplusBootReg`, `OplusCallRecorder`, `OplusCamera`, `OplusExSystemService`, `OplusGestureUI`,
`OplusLauncher`, `OplusNearComm`, `OplusNrMode`, `OplusOperationManual`, `OplusPhoneActivation`,
`OplusScreenRecorder`, `OplusSecurityKeyboard`, `OplusVirtualComm`, `OppoCompass2`,
`OppoWeather2`, `OppoWeatherService`, `BlurService`, `DeepThinker`, `AvatarPicker`,
`VideoGallery`, `DoubleWakeSettingsV2`, `SystemUIPlugin`.

Settings set: `Settings` (279 MB), `SettingsIntelligence`, `SettingsProvider`, `WirelessSettings`.

AI/assistant stack (2026-11-29): `AIUnit` (`com.oplus.aiunit`, 88 MB — system base; live package
is a `/data/app` Play update), `aiassistant` (`com.oplus.aiassistant`, 46 MB, same caveat),
`AssistantScreen`, `FloatAssistant`, `LockAssistant`, `ColorAccessibilityAssistant`,
`OplusAtlasService`, `OBrain`, `SmartEngine`, `AIWriter`, `Colorx`, `AISeal`, `Gleaner`, `Metis`,
`Aod`, `AppSearchAiSealConfig`, `OplusCommercialEngineerCamera`.

Account/privacy: `SafeCenter` (`com.oplus.safecenter`), `CloudService` (`com.heytap.cloud`),
`MCS` (`com.heytap.mcs`).

Machine-readable index: `apps/APPS-MANIFEST-2026-11-29.tsv` (package → device path → file → size).
Skipped items and reasons: `apps/_skipped_large.txt`.

Not collected (>100 MB per-file cap): `KeKeThemeSpace` 124 MB, `OplusGames` 163 MB,
`PhoneManager` 114 MB, `OppoGallery2` 388 MB, `Browser` 311 MB, `AIMemory` 103 MB.
Full installed inventory: `apps/package_list.txt`.

### 1b. Google system apps — `apps/google/` (30 APKs)
`AICore` (21 KB stub, `com.google.android.aicore`; live copy is a `/data/app` update),
`AndroidPlatformServices` (GMS sidecar `policy_sidecar_aps`, 29 MB — the ROM-shipped GMS piece),
`GoogleServicesFramework`, `SpeechServicesByGoogle`, `LatinImeGoogle`, `talkback`, `Wellbeing`,
`CalendarGoogle`, `FamilyLinkParentalControls`, `GoogleFiles`, `SetupWizard`, `EuiccGoogle`,
`DocumentsUIGoogle`, `SearchSelector`, `Gemini`, `AndroidAutoStub`, `GooglePackageInstaller`,
`ConfigUpdater`, `GoogleLens`, `GoogleLocationHistory`, `GoogleAssistantShell`,
`GooglePartnerSetup`, `CaptivePortalLoginGoogle`, `NetworkStackGoogle`, `GoogleFeedback`,
`GooglePrintRecommendationService`, `modulemetadata`, `mainline.adservices`,
`mainline.telemetry`, `GoogleExtShared`.

Skipped (>100 MB): `GoogleVelvet_CTS` 310 MB (GSA), `Maps` 169 MB, `Gmail2` 166 MB,
`Photos` 161 MB, `YouTube` 118 MB, `Meet` 115 MB. `/data/app` only: `GMS`, `AS`, `AS.oss`,
`Drive`, `Videos`, `YouTube Music`, `Google One`, `Find My Device`, `Google Home`, `ARCore`,
`WebView`, `Verifier`. Not shipped at all on this build: `Messages`, `Google Dialer`, `Wallet`,
`Pixel Launcher`.

### 2. Framework — `framework/` (20 jars + resources)
`oplus-framework.jar`, `oplus-services.jar` (the OPLUS system service core), `cos-keybox.jar`,
the vendor AIDL/HIDL java stubs (`vendor.oplus.hardware.*`): fingerprint, olc2, osense, MixLut3D,
nfcExtns, opluslights, commondcs, rpmh. Plus `oplus/` (arm64 jni) and `system_ext_property_contexts`.

Deep-collect additions: the **matched trio** `framework.jar` + `services.jar` + `framework-res.apk`
from this exact build, `oplus-service-jobscheduler.jar`, `boot-oplus-framework.vdex`,
`arm64/boot-oplus-framework.{art,oat}`.

### 2b. `system_ext-framework/` (188 files) — shared OPLUS/QTI libraries
`oplus-framework-res.apk` (12 MB, the OPLUS resource package), `oplus-telephony-common.jar`,
`oplus-wifi-service.jar`, `oplus-subsystem-service.jar` + `-ext`, `oplus_bluetooth_common_ext.jar`,
`subsys-scene-plugin.jar`, QTI IMS/UCE/CNE/DPM/location jars, and the `oplusex/` plugin tree.
These are the link targets for the OPLUS apps; copying apps without them gives `NoClassDefFoundError`.

### 3. Vendor HAL / native service — `vendor-hal/`
`oplus_hal_stubs` — implements `vendor.cos.extras.ICosExtras` (integrity + blur engine).
`cos_face_hal` — OPLUS face-recognition HAL (runs as `vendor.oplus.hardware.biometrics.face@1.0-service`).

### 4. Init services — `init/` (24 .rc) + `init/system-core/`, `init/system_ext-core/`, `init/product-core/`
All `oplus_*` / `sys.oplus.*` / `cos_*` init scripts: memory management (`oplus_mm_configure`,
`oplus_f2fs_ufs_tune`, `oplus_kswapd_profile`), stability (`oplus_stability`, `oplus_system_debug`,
`oplus_abnormal_reboot_records`), networking (`oplus_net_bpfloader`, `oplus_gaia`,
`oplus_winscope_init`, `opluscvt`), logo/video (`init.oplus.custom_logo`, `init.oplus.video`), perf (`oplus_performance_bench`).

Deep-collect additions: the remaining 72 `/system/etc/init` rc files + `hw/init.rc`, 57
`/system_ext/etc/init` rc files and 6 `/product/etc/init` rc files (zygote, hwservicemanager,
vold, wificond, `ostatsd`, `perfservice`, `self_init_*`, `supersize`, `tcmd`, `cotad`).

### 5. OPLUS/PUI theme overlays — `overlays/pui/` (19) and `overlays/oplus/` (31)
PUI theme RROs (status icons, battery styles, quick panel, QS tiles, task icons, launcher colors,
plugin color, OTA card) + OPLUS system overlays (StockComms framework, Settings/SettingsProvider,
carrier, bluetooth resource, wifi, framework RRO) + the 22 **fingerprint animation overlays**
(`SystemUIFingerprintRes_17_0_New_*`: COSMOS, FIREWORKS, FY, HY, Halo, JJ, MelodicStream, QY,
RIPPLE, STRIPE, SW, NONE — each Icon/Press).

### 6. Feature/config XML — `config/extension/` (17) and `config/oplus/` (9)
Feature gate XMLs (`feature_com.android.systemui.xml`, `feature_com.android.settings.xml`,
`feature_aod.xml`, `feature_op_uxdesign.xml`, `feature_oplus.software.ai_statistic_enable.xml`,
`com.oplus.app-features.xml`, …) + oplus-specific configs (carriers/channel maps, pinfile,
VVR, refresh-rate, SAR, GMS RSA).

### 7. Media/theme — `media/`
`theme/uxicons/hdpi/` (2249 icons), `theme/` metadata XMLs (allApps, drawableMapping, icon_version,
themeInfo), `touchstyle/touch_style_preview.m4v`, `quickboot/` (charger boot images),
`spatializer/`, `HoloAudio/` (audio res + holo movie).

### 8. Props — `props/oplus_props.txt` (440 lines) + `props/all_props.txt`
Full OPLUS property surface: `ro.oplus.*`, `persist.oplus.*`, `ro.oplus.audio.*`,
`ro.oplus.camera.*`, `ro.oplus.display.*`, `ro.oplus.components.list`, `sys.cos.*`,
`sys.cloud.*`, `persist.oplus.theia.*` etc.

### Reuse
All of the above are the "special" bits that make this ColorOS build distinct from AOSP/Lineage —
the OPLUS service framework, the PUI theme engine, the fingerprint animations, the media/quickboot
assets, and the integrity stack. They are independent of sweet's Xiaomi vendor and can be layered
onto other ROMs (GMS or not).

---

## Deep collect 2026-11-29

Second read-only pass over the running device, covering what the porting guide / issue ledger
needs but the first collection did not have: per-partition `build.prop`, framework-side VINTF
(including `system_ext`/`product` fragments), full SELinux sources + `mapping/*.cil`, all
permission and sysconfig XMLs, the `my_*` etc trees, the matched `framework.jar`/`services.jar`/
`framework-res.apk` trio, `system_ext/framework` (188 files), APEX + package inventories, the
core init rc files, camera HAL/tuning data, and 130 donor overlay APKs.

Full rationale, verification and gaps: `logs/2026-11-29-deep-collect.md`.

Two corrections to earlier claims, evidenced on device:
- the live build has **no `precompiled_sepolicy`** and **no VNDK 30 APEX** — `system_ext/apex`
  ships only `com.android.vndk.v34.apex` while the vendor is re-stamped to `202604`;
- `ro.vndk.version` is empty and `ro.boot.vbmeta.digest` is empty on this install.

### Settings apps (added separately)
`Settings.apk` (279MB, LFS), `SettingsIntelligence.apk`, `SettingsProvider.apk`,
`WirelessSettings.apk` — the ColorOS Settings UI + search + provider + wireless settings.

---

## Deep scan 2026-11-30 — full per-partition `/etc` + key libs

Added the complete config layer that earlier passes only partially covered
(details + per-file rationale: `logs/2026-11-30-deep-scan-more.md`):

| New dir | Source | What |
|---------|--------|------|
| `vendor-boot/vendor/etc/` | `/vendor/etc` | audio policy/effects/mixer, media codecs/profiles, camera tuning, sensors, GNSS, WiFi, NFC, Dolby, thermal, ACDB, qdcm panel calibration, permissions/vintf/selinux/seccomp/init |
| `odm/` | `/odm` | Dolby DMS/DMS360/DAX HALs + codec2 shims, 4 SKU build props, `precompiled_sepolicy` |
| `my_product/etc/` | `/my_product/etc` | OPLUS audio policy overrides, camera LUTs, vibrator, VRR/refresh, SAR, WiFi product |
| `my_stock/etc/` | `/my_stock/etc` | power_profile, thermal, omoji, gamespace, startup |
| `system/etc/` | `/system/etc` | audio_effects, apns-conf, bluetooth, permissions, sysconfig, security/cacerts, displayconfig |
| `system_ext/etc/` | `/system_ext/etc` | OPLUS configs + the 24 init rc / 7 permissions / 4 sysconfig previously missing |
| `product/etc/` | `/product/etc` | product permissions/sysconfig/security/vintf |
| `framework/more/` | `/system/framework` | 43 missing jars (telephony-common, ims-common, subsystem-framework, QPerformance, …) |
| `vendor-boot/vendor/lib64-key/` | `/vendor/lib64` | 63 curated display/sensor/GNSS/QMI/RIL/DRM/keymaster libs |
| `vendor-boot/vendor/dsp/` | `/vendor/dsp` | adsp/cdsp audio DSP modules |
| `vendor-boot/vendor/lib-modules/` | `/vendor/lib/modules` | `mmc_test.ko` + metadata |
| `kernel/` | `/proc` + DT | kernel config, cmdline, DT board/msm ids |
| `inventory/` | `ls` | full lib/bin/app path lists |

Notable: the **running kernel is a custom `4.14.357-openela-VantomKernel`**, not the donor
boot image; `/vendor/etc/audio` is a self-symlink (`sku_sweet -> /vendor/etc`); ODM is
SKU-aware (GLOBAL/INDIA-pro/INDIA-std/JAPAN) and first in prop load order.
