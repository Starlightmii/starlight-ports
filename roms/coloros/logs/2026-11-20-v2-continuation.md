# V2 continuation — non-packing work (2026-11-20)

No `system.img`, `super.img`, or final ZIP was packed. No flash, wipe, reboot, fastboot,
or live-partition write occurred.

## 1. `my_*` merge — VERIFIED
All kept `my_*` are merged into `system/`:
- `my_product` 4,664 files; `my_stock` 397; `my_region` 815; `my_manifest` 17.
- Empty stubs (`my_bigball`, `my_heytap`, `my_carrier`, `my_engineering`, `my_company`,
  `my_preload`, `my_reserve`) present but empty.
- `system/system/build.prop` imports `/my_product`, `/my_region`, `/my_manifest`, `/my_stock`.

## 2. Kaorios 2.0.6.2 — RESOLVED and BAKED
Previously BLOCKED (V8 jars were a different build). Fully patched the **donor** jars using
Kaorios upstream guide + apktool 2.11/smali 3:
- `framework.jar`: imported 71 payload classes (`android/security/kaorios`,
  `com/kousei/framework`) as `smali_classes7`; patched Instrumentation (2 overloads),
  ActivityThread.handleBindApplication, ApplicationPackageManager.hasSystemFeature,
  AndroidKeyStoreKeyPairGeneratorSpi.generateKeyPair, AndroidKeyStoreSpi.engineGetCertificate.
- `services.jar`: patched SystemServer.run before final `Looper.loop()`.
- Rebuilt, `unzip -t` OK, hooks verified present in classes.dex/3/7.
- Baked into `/data/DNA/DNA_V2_MERGED/system/system/framework/`; originals kept under
  `_glue_system/kaorios/framework/original/`.
- Hashes: framework `8fbcff0f4769d90a8448ad28ddb1292a4ed99b4b93c8580690f3961702029f15`,
  services `d081c023ffd2f2b52d69e31c02245d590abd25deae9e94d59484a90b1bc8de74`.

## 3. Torch SystemUI — STAGED / BLOCKED (signature)
- Donor SystemUI and Settings are signed with the OPlus platform cert
  (`e4980240...`); the V8 patched SystemUI uses a different Starlight key (`2713bcfc...`),
  so it cannot be dropped in.
- Patched the **donor** `FlashlightControllerImpl.smali` (setLevel → `vendor.torch.set`)
  and staged the decoded tree; rebuilding the full APK with apktool failed on ColorOS
  private resource links. No replacement APK was baked.
- Requirement for V2-09: either assemble `classes2.dex` only and replace it inside the
  donor APK (preserving resources/signature), or generate/re-sign a consistent platform key
  across all `android.uid.system` apps. Do not use the V8-signed APK as-is.

## 4. About banner — STAGED / BLOCKED (signature)
- V8 assets staged under `_glue_system/about_banner/` including the verified 1080×1080
  default (`ce590f7a...`).
- The new glass video/GIF banner needs a platform-signed Settings repack; no platform
  private key exists locally. Do not fake the signature.

## 5. SELinux / AVB — CANDIDATE, not compiled
- Staged `earlyboot_rules.cil`, torch CIL/property contexts, and `avb-plan.txt` under
  `_glue_system/sepolicy/`.
- `secilc` is not installed → compile-test deferred to V2-09.
- `avbtool` is installed; vbmeta flags=3 plan recorded. No permissive cmdline token exists.

## 6. Native COS17 Messages — UNAVAILABLE
XDA attachment remains behind Bunny Shield 403; no local copy. Google Messages stays as the
documented fallback. Old `com.oneplus.mms` was not used.

## 7. Status
Ahead of packing, all safe features are baked: identity, Dolby, Kaorios, CTS, AOD,
InstallerX, Via, telephony/RIL, theme/lockscreen, perf. Remaining blockers are signature
dependent (torch/banner), CIL compile, and native Messages. They are documented, not hidden.

Next permitted action: owner decision on V2-09 packing — not performed here.

## 8. Deep permissions / props audit (2026-11-20, continued)
- All newly baked APKs are `0644 root:root`; `fs_config` entries verified for
  framework/services jars, LunarisDolby, InstallerX, Via, CTS overlay.
- On-phone labels show `system_data_file` because the working tree lives under `/data`;
  image packing must apply `config/*_file_contexts`. Missing explicit entries for
  `framework.jar` / `services.jar` were **added** to `config/system_file_contexts`.
- Props verified: `Redmi / Xiaomi / sweetin / M2101K6I`, display id
  `CP2A.260605.016 Starlight 1.0`, `ro.secure=1`, `ro.debuggable=0`,
  `ro.adb.secure=1`, `persist.sys.oplus.region` absent,
  `persist.vendor.radio.mt_sms_ack=` empty, `wifi_calling_mode=0`.
- No donor identity strings (`CPH2745/CPH2747/PMA120/SM8850/ossi/canoe/OnePlus`) remain
  in the audited build.props.
- `getenforce` still Enforcing. No images or ZIP created.

## 9. Torch dex-only attempt (documented, not baked)
- Patched donor `FlashlightControllerImpl.smali` (`setLevel` → `vendor.torch.set`) in the
  decoded SystemUI tree; full APK rebuild failed on ColorOS private resource links.
- Built smali 3.0.10 CLI deps and a custom `AssembleDex` helper; compatibility mismatch
  between apktool 2.11's bundled smali and standalone jars prevents clean `classes2.dex`
  assembly (`IllegalAccessError` / dex-version error). No replacement APK was baked.
- V2-09 must either finish dex-only assembly with a matched smali toolchain or accept that
  variable torch ships as a known issue. The V8-signed APK is NOT usable (cert mismatch).
