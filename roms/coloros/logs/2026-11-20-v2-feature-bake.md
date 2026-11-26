# V2-07 — Feature / Fix Bake (2026-11-20)

Task: bake every decided non-module feature/fix into `/data/DNA/DNA_V2_MERGED`
(device `dd89fda1`, `adb root`). No image packing, no flash, no reboot.
Tree root is a super-root; the real `/system` is `system/system`.

- Tree: `/data/DNA/DNA_V2_MERGED`
- Size before: 16,872,860,353 B; after: 17,189,712,688 B (`du -sb`)
- SELinux: `getenforce` → `Enforcing` (unchanged)
- Images in tree: none packed (only `system/system/etc/apexd/empty_erofs.img`,
  a stock apexd payload — not a partition image)
- Module artifacts (`module.prop`, `xposed_init`, `*.ksu`, `service.sh`): none
- Config coverage: all 26 new active paths have exactly 1 `fs_config` line and
  1 `file_contexts` line (case-exact match, product files in product configs)
- Backups of every edited prop/XML: `/data/DNA/v2_work/v2-07-backup/*.orig`

## Status table

| # | Item | Status | Path(s) in tree | Source / hash |
|---|------|--------|-----------------|---------------|
| 1 | Identity / region | **BAKED** | 8 `build.prop` + `regulatory_info_config_product.xml` + RU/ex regional launcher XML + `config_processor_com.android.settings.xml` | host rewrite, hashes below |
| 2 | Dolby | **BAKED** (app) / **STAGED** (vendor) | `product/priv-app/LunarisDolby/LunarisDolby.apk` + perms/sysconfig; 14 files in `_glue_vendor/vendor/` | V8 `fixes/lunarisdolby-v2/files/v8/` |
| 3 | Kaorios Toolbox | **BAKED safe parts** / **BLOCKED jars** | `system/system/priv-app/KaoriosToolbox/`, `etc/permissions/com.kousei.kaorios.xml`, `bin/kaorihelper`, `bin/kaorios-toolbox`, `bin/starlight-kaorios.sh`, `etc/init/starlight-kaorios.rc`, `lib{,64}/libkaoripif*.so`; jars in `_glue_system/kaorios/framework/` | module 2.0.6.2 |
| 4 | CTS / Circle to Search | **BAKED** | `system/my_product/overlay/StarlightCtsFrameworkOverlay.apk`, `system/system/bin/starlight-cts.sh`, `etc/init/starlight-cts.rc`, `CN_VERSION=false` | `fixes/cts-framework-rro` + `cts-role-fix` |
| 5 | Torch native | **STAGED** | `_glue_system/torch-native/{SystemUI.apk,classes2.dex,FlashlightControllerImpl.smali,torch.rc,torch.cil,vendor_property_contexts.add}` | `fixes/torch-native`; donor SystemUI NOT overwritten |
| 6 | About banner | **STAGED** | `_glue_system/about_banner/{StarlightAboutLink.apk,assets/,starlight_default.mp4,README.txt}` | `fixes/starlight-about-branding`, `fixes/starlight-banner` |
| 7 | AOD | **BAKED** | `system/system/bin/starlight-aod.sh`, `etc/init/starlight-aod.rc` (single location; no vendor duplicate) | `fixes/aod-cos17` (paths adapted) |
| 8 | InstallerX | **BAKED** | `system/my_product/priv-app/InstallerX/InstallerX.apk` + privapp perms + hiddenapi allowlist | 26.09 APK |
| 9 | Via browser | **BAKED** | `system/my_product/del-app/Via/Via.apk` | `~/.cache/work/Via.apk` (5.9.0) |
| 10 | Perf / theme / lock | **BAKED (keep + record)** | Keyguard/PersonalityClocks/Wallpapers/theme left intact (284 files counted) | donor |
| 11 | Verify / report | **DONE** | this file + `agents/results/V2-07/STATE.md` | — |

## 1. Identity / region

Effective values (verified by `grep` on tree):

- `ro.product.brand=Redmi`, `ro.product.manufacturer=Xiaomi`,
  `ro.product.device=sweetin`, `ro.product.name=sweetin`,
  `ro.product.model=M2101K6I`
- `ro.vendor.oplus.market.name=Redmi Note 10 Pro Max` (lines 37 and 72 of
  `system/my_manifest/build.prop` — donor duplicate retained)
- `ro.build.display.id=CP2A.260605.016 Starlight 1.0` on all four partitions
  that define it (system, product, odm, my_manifest). Before this pass
  `system/system/build.prop` said `... release-keys` and would have won the
  init property merge; that was corrected.
- `ro.starlight.version=1.0`, `ro.starlight.build=Starlight 1.0`
- `ro.oplus.image.system_ext.area=exp` (gdpr gone; only remaining `area=` line)
- `persist.sys.oplus.region=US` removed; forced `persist.sys.timezone` removed
- `CPH2745`, `CPH2747`, `SM8850`, `PMA120`, `ossi`, `canoe` no longer present
  in any build.prop; donor `MODEL_CPH2747` / `MODEL_CPH2749` legal blocks
  removed, only `MODEL_M2101K6I` remains
- Launcher default-workspace `OnePlus` path comments replaced with `Starlight`
   in all 9 regional copies; RU `folderTitle` already `Starlight`

Hashes (sha256):

```
7aa0d73da3f5ae6cd44bdd1c5c568169fa129de73abd48e8e1e7034ae03c4ad5  system/my_manifest/build.prop
fdd3c9b370b3883ccd6adfc755e485b08d19b3680666cca3d5b9f146914305ea  system/my_product/build.prop
e877e50930ba8681e831ca22d9d88151e0bd440cb840dcc6eeb0c1835b46780c  system/my_stock/build.prop
b11673e842ef8b9ed3f7566c22cb93fcc262b08d463555d347014adf78750cb1  odm/build.prop
ba236c6db4ef45455da616e6f9c02ad78fcf87d6a8c10c86f8d81aff269d0927  system/system/build.prop
7c04d7b0e69322ec87eb48f4937268e70dc6439a9949e7041242570dcc31b209  system/system/system_dlkm/etc/build.prop
b538b29b9423e07dd25aeace2de9ff8d30765989bfae25c827c04a184bf3875d  system_ext/etc/build.prop
ecef1740a4076660a0cf7625291fde52a1e94d92cfa18f5456bb62acfc029e87  product/etc/build.prop
e4c7113a9d5e82c5f3c8071b1c21976047f6c5f30b9562e29ed675543054039d  system/my_product/etc/extension/regulatory_info_config_product.xml
cd2405d3bfb72f915afc355b4ac67757bb2acd43f361f0ee0a35b696ac1fc2c8  system/my_region/etc/extension/com.oplus.app-features.xml
3ed27e7e1a794a97150206bfc12f4c756dc8b6fddf31622a257349f13a8fd976  system/my_stock/etc/extension/config_processor_com.android.settings.xml
```

Explicitly kept (functional, not identity):
`OnePlus_new_feeling.ogg` ringtone props (asset exists only under that name),
`google_aicore_SM8850.xml` (`AICORE_QC_SM8850` feature flag; AICore is
functional, and sweetin has no SM8850 NPU), giant model list in
`my_stock/etc/extension/com.oplus.app-features.xml`, `com.oneplus.*` package
names in app configs / privapp allowlists, `OnePlus Sans` font alias,
`sys_alipay_model_list.json`, fusionlight/dolby profile blobs, Bluetooth and
init files that reference OPlus partitions.

## 2. Dolby

- `product/priv-app/LunarisDolby/LunarisDolby.apk` — 37,189,305 B,
  sha256 `2e719472e488ba4f6d970dc70782b7183704769db698e03f6fc3d2a62b8f2fdd`
- `product/etc/permissions/privapp-permissions-dolby.xml`
- `product/etc/sysconfig/hiddenapi-whitelist-dolby.xml`
- 14 vendor files pushed to `_glue_vendor/vendor/` (hash-verified against
  `fixes/lunarisdolby-v2/files/v8/SHA256SUMS`; bins 0755, rest 0644)
- `_glue_vendor/README.v2-07.txt`, `vendor_fs_config.add`,
  `vendor_file_contexts.add` created; product entries appended to
  `config/product_fs_config` and `config/product_file_contexts`

V2-09: copy `_glue_vendor/vendor/*` onto the new vendor tree, then confirm
`vendor/etc/audio_effects.xml` has DAP UUID
`9d4921da-8225-4f29-aefa-39537a04bcaa` and that the DMS service starts.

## 3. Kaorios Toolbox (no module)

Baked: toolbox APK
(`edf5c97f...295a8f`), permission XML, `kaorihelper`, `kaorios-toolbox`,
`starlight-kaorios.sh` (0755), `starlight-kaorios.rc` (post-fs-data),
`libkaoripif.so` / `libkaoripif_diagnostic.so` in `lib` and `lib64`.
The script uses `kaorihelper --init` for prop staging and deliberately excludes
`ro.boot.selinux` and `ro.control_privapp_permissions`.

**BLOCKED**: prebuilt `framework.jar` / `services.jar` in
`_glue_system/kaorios/framework/` are from a different build:

```
framework.jar  52,513,424 B  bf5003e81989e2ab4f965a36b9b1ad8156cae02faaeb0ee799afc896a171d65a
donor framework 52,163,911 B  33b57c1750189a76a58ed00563fa5fa7bfe7860187055754fc32ad32b7db89dc
services.jar   44,688,441 B  8d72e21ba1b04df241e682dfe2659b36706ccd24b417f3ceac2ff46576462cbb
donor services  44,661,475 B  016c7b843d52c69531f4713361076b40228f2fe49d0404f76e2bd4f5c7483306
```

Forcing them risks a system_server bootloop and the 2026-11-14 experiment did
not improve Play Integrity. Jars are staged, not active; `BLOCKED.txt` explains
how to retry with a matching build.

## 4. CTS / Circle to Search

- `StarlightCtsFrameworkOverlay.apk` — 8,536 B,
  sha256 `b368b836cb1527f14c7b251586c056fa6d8a2e73b97e1917da32255267481c40`
- Target ID `0x01040298` (`config_defaultContextualSearchPackageName`) was
  confirmed present in the donor `framework-res.apk` before baking.
- `system/system/bin/starlight-cts.sh` (ASSISTANT role + secure assist flags,
  marker-gated) and `starlight-cts.rc` (sys.boot_completed).
- `com.android.launcher.CN_VERSION args="boolean:false"` added at line 104 of
  `system/my_region/etc/extension/com.oplus.app-features.xml`.
- Donor already ships `feature_contextualsearch.xml` (CONTEXTUAL_SEARCH and
  LIVE_TRANSLATE) and `my_product/etc/extension/feature_contextualsearch_navbarhidden.xml`
  (+ `_reddot`). No duplicate feature XML was added.

Hook fallback (no LSPosed): donor SystemUI contains
`ACCESS_CONTEXTUAL_SEARCH` and a non-stub
`OplusCircleToSearchManagerExImpl` with `onLongPressed`; if runtime CTS still
fails, V2-08 must hook
`com.oplus.systemui.navigationbar.gesture.otherbusiness.circlesearch.OplusCircleToSearchManagerExImpl`
(`interceptStartAssistInternal(Landroid/os/Bundle;)Z`), base
`com.android.systemui.navigationbar.otherbusiness.circlesearch.OplusCircleToSearchManagerEx`.

## 5. Torch native

Staged in `_glue_system/torch-native/`: `SystemUI.apk` (98,637,041 B,
`e2136201...91c7c`), `classes2.dex` (`10a31647...584a`),
`FlashlightControllerImpl.smali`, `torch.rc`, `torch.cil`,
`vendor_property_contexts.add`, `README.txt`.

Donor SystemUI (116,966,274 B, `94738a1e...d0f3`) was **not** overwritten.
Both report versionName `17.99.02`, but the 18 MB size gap means V2-09 must
compare `versionCode`, signer, resources and all 9 dex files, plus grep the
donor for the torch prop/service, before deciding to replace.

## 6. About banner

`_glue_system/about_banner/` contains `StarlightAboutLink.apk`
(`3801ca69...a8f0`), branding assets, and `starlight_default.mp4`
(12,777,617 B, `ce590f7a...79f3c`), with `README.txt`.

Settings is OPPO/platform-signed; repack was not attempted (no platform key /
resource compiler). V2-09 must repack Settings to inject the About entry, or
fall back to a runtime overlay. The video/GIF banner needs that repack.

## 7. AOD

`system/system/bin/starlight-aod.sh` and
`system/system/etc/init/starlight-aod.rc` (system paths, `system_file` label,
mode 0755/0644). The vendor-target copies were removed to avoid a duplicate
`service starlight-aod` if both trees were packed. No LSPosed / module payload; the script
sets the AOD secure keys at `sys.boot_completed=1` and writes a `/data/system`
marker.

## 8. InstallerX

`system/my_product/priv-app/InstallerX/InstallerX.apk` — 6,058,248 B,
sha256 `fe7ac4737885a0426042222e27ed0a637e481e72c742ebe09142fd51448ae85b`;
privapp permissions at
`system/system/etc/permissions/privapp-permissions-com.rosan.installer.x.revived.xml`;
hiddenapi allowlist at
`system/system/etc/sysconfig/installerx-hiddenapi-allowlist.xml`.
No stock package installer remains in the active tree, so this is the only
installer.

## 9. Via

`system/my_product/del-app/Via/Via.apk` — 2,990,123 B,
sha256 `7fa027c266f0d956e490a9da9c6fba630d988e9f7fbcbd8d189fbba6b57c4f41`
(versionName 5.9.0).

## 10. Perf / theme / lock screen

- Kept: `system_ext/app/KeyguardClockBase` (2 files),
  `KeyguardPersonalityClocks` (5), `KeyguardStyleWidget` (5),
  `system/my_stock/priv-app/Wallpapers` (2), `WallpaperChooser` (2),
  `my_product/decouping_wallpaper` (270) — 284 theme/wallpaper files.
- Existing safe basics retained: `persist.sys.oplus.anim_level=1`,
  ComposeUni (`ro.oplus.sys.unirender.composeuni.enable=1` +
  `persist.sys.unirender.composeuni.enable=1`), native panel resolution props
  (`ro.oplus.resolution.low=1080,2354`, high=1272,2772 as donor), no
  overclock/VM/heap/LMK guesses added. No aggressive tweaks were introduced:
  adding values for an SM7150/6 GB device without measurement would be
  guessing, and the donor already carries the basic animation/Compose flags.

## 11. Verification performed

```
getenforce                                  -> Enforcing
find tree -name '*.img' (excluding apexd)   -> none
find active -name module.prop/xposed_init   -> none
config coverage (26 new paths)              -> 26/26 fs_config + 26/26 contexts
sha256 of every baked/staged payload         -> recorded above / in STATE
grep identity strings in all build.props    -> no CPH2745/2747/SM8850/PMA120
```

## V2-09 carry-over

1. Apply `_glue_vendor/vendor/*`; verify Dolby DAP UUID + DMS service.
2. Decide torch `SystemUI.apk` replacement after versionCode/signature/dex
   comparison.
3. Repack Settings for the About banner (or runtime overlay).
4. Retry Kaorios jars only with a matching build; otherwise ship toolbox
   without the framework jar override.
5. Test AOD/CTS/Kaorios init scripts under enforcing; check `dmesg`/`logcat`
   for `avc: denied` on `system_file:file execute` if a service fails.
6. No 32-bit system lib set exists in this donor (64-bit-only build); the two
   `my_product/lib` 32-bit libs were left untouched. Do not delete them.
