# TASK-018 — AiRetouchUnlock

## State
task: TASK-018
status: done (documented post-ROM install; NOT baked)
last_verified: 2026-11-02 21:25 — APK is an Xposed module
  (`assets/xposed_init` -> `io.github.airetouchunlock.MainHook`); gallery gate
  decompiled from tree APK; tree du unchanged (`10823032 KiB`).
next_step: none for the image. After the ROM boots and a compatible LSPosed
  exists, run `roms/coloros/fixes/ai-retouch-unlock/install-after-boot.sh`.

## Verdict
`AiRetouchUnlock_1.0.apk` is **not** a core patch, Magisk/KSU module, overlay,
or prop/config setter. It is an **LSPosed/Xposed in-process hook module**
targeting `com.coloros.gallery3d`. Without an Xposed framework it does nothing;
baking it as a system app would only add 4.1 MB and no functionality.

## Evidence
- APK entries: `assets/xposed_init` = `io.github.airetouchunlock.MainHook`;
  manifest has `<meta-data android:name="xposedmodule" android:value="true"/>`,
  description "强制开启相册「AI修图师」，取消机型/系统限制", scope array.
- Package `com.panl.hook.airetouchunlock`, versionCode 1 / versionName 1.0,
  minSdk 35, targetSdk 37, compileSdk 37, 4,171,292 B,
  sha256 `5f4d3ff76814407ef593ce4c40ae346ef566d3baf3567003b7024c804c573eb1`.
- Hook 1: finds no-arg boolean/Boolean/Object methods using string
  `os.graphic.gallery.photoeditor.ai_retoucher` and replaces them with `true`
  (fallback anchor: log string `[isSupportAiRetouch] unsupported, osVersion:`).
- Hook 2: hooks `com.oplus.gallery.framework.abilities.config.storage.OtherSystemStorage`
  dispatcher; when the key object yields `feature_is_support_ai_retouch`, forces
  the result `true`.
- Gallery (tree APK, 375,452,138 B) at
  `my_stock/priv-app/OppoGallery2/OppoGallery2.apk`:
  - `OtherSystemStorage.java:3619` constructs the gate with
    `os.graphic.gallery.photoeditor.ai_retoucher`;
  - `OtherSystemStorage.java:3694` logs the anchor;
  - `OtherSystemStorage.java:7181` dispatches `feature_is_support_ai_retouch`
    to `U1()` -> `M3.getValue()`;
  - the gate requires `d4t.b(39)` (`OplusBuild.getOplusOSVERSION() >= 39`),
    `vm4.f()` (`ro.product.first_api_level > 34`), `is_product_light != true`,
    a product_series in {1,6,2,18}, **and** a region in the whitelist
    (BY/PS/SO/UA/US) unless a series/region flag applies.
- Live device: `ro.product.first_api_level=30`, `persist.sys.oplus.region=CN`,
  `ro.vendor.oplus.regionmark=CN`, `ro.oplus.product.series=OnePlus_Ace_Series`.
  So the gate fails on multiple independent conditions; a single prop or
  config write cannot safely unlock it.
- LSPosed is unavailable on this OS level per project state (goal.md §TASK-020:
  official LSPosed supports Android <= 14 / SDK 34; this port is SDK 37).

## Fit decision
**Do NOT bake.** Reasons:
1. Runtime Xposed module — the APK is inert without an Xposed/LSPosed runtime.
2. Any image-level equivalent would be a core patch of a 375 MB gallery APK
   (dex edit + re-sign + oat invalidation) or a multi-prop spoof
   (first_api_level + region + product_series) that affects Play/GMS and other
   gallery features. Neither is small or safe.
3. 4.1 MB would fit, but size is not the blocker; functionality is.

## Deliverables
- `roms/coloros/fixes/ai-retouch-unlock/README.md` — findings + install steps.
- `roms/coloros/fixes/ai-retouch-unlock/manifest.yaml` — fix record.
- `roms/coloros/fixes/ai-retouch-unlock/install-after-boot.sh` — adb installer.
- `roms/coloros/manifest.yaml` — new `ai-retouch-unlock` entry
  (`status: deferred-post-rom`).
- `goal.md` — TASK-018 result lines.

## Verification
- `adb -s dd89fda1 shell du -sk /data/DNA/DNA_V2_FINAL` -> `10823032`
  (unchanged; no files added to the image tree).
- APK sha256 recomputed with `sha256sum`.
- Manifest package/SDK values read from decoded `AndroidManifest.xml`.
- Gallery gate evidence from jadx of `classes2.dex` and `classes.dex`.

## Log
- 2026-11-02 20:50 inspected APK zip -> Xposed module, `assets/xposed_init`.
- 2026-11-02 20:52 jadx `MainHook.java` -> hooks `com.coloros.gallery3d` only.
- 2026-11-02 20:56 pulled tree gallery APK to /tmp -> 375.4 MB, 9750 entries.
- 2026-11-02 20:58 jadx `classes2.dex`/`classes.dex` -> gate at
  `OtherSystemStorage` lines 3619/3694/7181; helpers `d4t`, `vm4`, `u7j`.
- 2026-11-02 21:02 live props -> first_api_level=30, region=CN; gate fails.
- 2026-11-02 21:05 tree du unchanged; fix record + installer written.

## Final verification (2026-11-02 21:25)
- `bash -n roms/coloros/fixes/ai-retouch-unlock/install-after-boot.sh` -> SCRIPT_OK
- `python3 -c yaml.safe_load(...)` -> YAML_OK for
  `roms/coloros/manifest.yaml` (fixes=9, last id `ai-retouch-unlock`) and
  `roms/coloros/fixes/ai-retouch-unlock/manifest.yaml`
- `sha256sum "My Collected data/AiRetouchUnlock_1.0.apk"` ->
  `5f4d3ff76814407ef593ce4c40ae346ef566d3baf3567003b7024c804c573eb1`
- `adb -s dd89fda1 shell du -sk /data/DNA/DNA_V2_FINAL` -> `10823032`
  (unchanged; nothing added to the image tree)
- Files: `install-after-boot.sh` 0755, `manifest.yaml` 0644, `README.md` 0644
- goal.md TASK-018 updated with the documented result (no image change)
- No reboot, no flash, no image repack.

## Outcome
TASK-018 accepted as **documented** (goal.md: "AI retouch unlocked or
documented"). Baking is deferred because the asset is a runtime Xposed module
and LSPosed is not available on SDK 37; the installer is ready for the day a
compatible framework exists.
