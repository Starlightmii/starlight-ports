# V2-07 — Feature / Fix Bake

## State
task: V2-07
status: done
tree: /data/DNA/DNA_V2_MERGED (device dd89fda1, adb root)
last_verified: 2026-11-20 — `getenforce` -> Enforcing; 26/26 new paths have exactly one fs_config + one file_contexts entry; no packed `.img`/`super`; no module artifacts; all payload hashes captured.
next_step: V2-08 boot test; V2-09 applies `_glue_vendor/vendor/*` and decides torch SystemUI / Settings repack / Kaorios jars.

## Result table
| Item | Status | Exact path | V2-09 must do |
|------|--------|------------|----------------|
| Identity/region | BAKED | 8 build.props + regulatory XML + launcher XMLs + settings config processor | nothing (verify `getprop` after boot) |
| Dolby | BAKED app / STAGED vendor | `product/priv-app/LunarisDolby/LunarisDolby.apk`; `_glue_vendor/vendor/*` | copy vendor files; verify `audio_effects.xml` DAP UUID `9d4921da-8225-4f29-aefa-39537a04bcaa` |
| Kaorios toolbox | BAKED safe / BLOCKED jars | `system/system/priv-app/KaoriosToolbox/*`, bin/lib/rc; jars `_glue_system/kaorios/framework/` | retry only with matching-build jars |
| CTS / Circle to Search | BAKED | `system/my_product/overlay/StarlightCtsFrameworkOverlay.apk`; `system/system/bin/starlight-cts.sh`; `etc/init/starlight-cts.rc`; CN_VERSION=false | test after boot; fallback hook target in report |
| Torch native | STAGED | `_glue_system/torch-native/*` | compare versionCode/signer/resources/9 dex before replacing donor SystemUI |
| About banner | STAGED | `_glue_system/about_banner/*` | repack Settings (platform-signed) or runtime overlay |
| AOD | BAKED | `system/system/bin/starlight-aod.sh`; `etc/init/starlight-aod.rc` (single location; vendor duplicate removed) | test boot_completed service under enforcing |
| InstallerX | BAKED | `system/my_product/priv-app/InstallerX/InstallerX.apk`; perms + hiddenapi | none |
| Via | BAKED | `system/my_product/del-app/Via/Via.apk` | none |
| Perf/theme | BAKED keep | 284 theme/wallpaper files kept; existing anim_level=1/ComposeUni; no aggressive tweaks | none |

## Hashes (sha256)
```
2e719472e488ba4f6d970dc70782b7183704769db698e03f6fc3d2a62b8f2fdd  product/priv-app/LunarisDolby/LunarisDolby.apk
b368b836cb1527f14c7b251586c056fa6d8a2e73b97e1917da32255267481c40  system/my_product/overlay/StarlightCtsFrameworkOverlay.apk
fe7ac4737885a0426042222e27ed0a637e481e72c742ebe09142fd51448ae85b  system/my_product/priv-app/InstallerX/InstallerX.apk
7fa027c266f0d956e490a9da9c6fba630d988e9f7fbcbd8d189fbba6b57c4f41  system/my_product/del-app/Via/Via.apk
e2136201cd2acf0aea1960aac2c2fa720d068bce86a98a51b0947fe177491c7c  _glue_system/torch-native/SystemUI.apk
10a31647df7175299e20a88073ac1bee0ee749e53ce0c694cfc2e342c3ee584a  _glue_system/torch-native/classes2.dex
3801ca6940bff9115842a371423f9d22226545fa338a7866ee4caa716d40a8f0  _glue_system/about_banner/StarlightAboutLink.apk
ce590f7ab1898fd9b30fee4315060ced9e34de45a23b24c7602ba6c4fec79f3c  _glue_system/about_banner/starlight_default.mp4
bf5003e81989e2ab4f965a36b9b1ad8156cae02faaeb0ee799afc896a171d65a  _glue_system/kaorios/framework/framework.jar
8d72e21ba1b04df241e682dfe2659b36706ccd24b417f3ceac2ff46576462cbb  _glue_system/kaorios/framework/services.jar
edf5c97f6bf6b3886557b26cce0428c2c4061b46ff2ed224eb15e5485f295a8f  system/system/priv-app/KaoriosToolbox/KaoriosToolbox.apk
153ebe54d3b0ec3e4835521c5c172ec0c4f7ea10c6cb36eecdda6065ea9b7edc  system/system/lib/libkaoripif.so
559eae650fbecc87db4c434a463dbb88dd67bb2ee5bf0b0674a9aa6a97b85136  system/system/lib/libkaoripif_diagnostic.so
01545baca35c0b2f95a78d7a27d4a1f632b97a66114e6ba1cc87474c687c0d84  system/system/lib64/libkaoripif.so
ea2d37a97838752f04b77af4ff53fca19cd39d934a268ff4ae9ae6b8f9bc85ba  system/system/lib64/libkaoripif_diagnostic.so
c1c7d0fda89dc79d826805cf9155c111d766786382cd15c636ab86c9058bb67b  system/system/bin/starlight-cts.sh
bd06107bc9fc8eba309abff8264368b9902992d5dc11860e88d431a8681c71a7  system/system/bin/starlight-aod.sh
a8d3fac48960bc9ba295faecaae8aad25eb0237dde2f982f02a8bf1e0fb82e99  system/system/bin/starlight-kaorios.sh
```

## Log
- Identity pass: edited 8 build.props + regulatory XML + 9 launcher workspace XMLs + settings config processor; backups in `/data/DNA/v2_work/v2-07-backup/`; `CPH2745/CPH2747/SM8850/PMA120/ossi/canoe` absent from build.props; `area=exp`; `persist.sys.oplus.region` and forced timezone removed.
- Found and fixed display-id merge order: `system/system/build.prop`, `product/etc/build.prop`, `odm/build.prop` now all `CP2A.260605.016 Starlight 1.0`.
- Dolby app + perms + sysconfig baked; vendor payload staged and hash-verified against V8 SHA256SUMS.
- Kaorios safe parts baked; framework/services jars staged with BLOCKED.txt (different build).
- CTS overlay + role script + rc baked; CN_VERSION=false at app-features line 104; donor feature XMLs already present.
- Torch payload staged; donor SystemUI left untouched.
- About banner staged with README (Settings repack required).
- AOD scripts baked (system paths); vendor duplicate removed to avoid double service definition.
- InstallerX + perms + hiddenapi baked; no stock installer present.
- Via baked under `del-app`.
- Perf/theme: 284 files kept; no aggressive props added; existing anim_level=1/ComposeUni retained.
- Verify: `getenforce` Enforcing; 26/26 config coverage; no images/modules; tree 17,189,712,688 B; no reboot/flash.
