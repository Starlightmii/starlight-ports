# 2026-11-01 — MiuiCamera v2 bake-in reference

## State
task: miuicamera-v2-bake-in (no task id supplied by prompt; using log path)
status: done
last_verified: |
  sha256sum roms/coloros/fixes/miuicamera-ksu/system/priv-app/MiuiCamera/MiuiCamera.apk
    -> 21de5c4c6e57883a2c3f76c6743c6a9cf8841b3f0f79e1abf2576dee959cd04c
  sha256sum /home/starlight/.cache/work/axion_miuicamera.apk
    -> 21de5c4c6e57883a2c3f76c6743c6a9cf8841b3f0f79e1abf2576dee959cd04c  (equal)
  both XMLs present, 777 B / 122 B, sha256 match the Axion originals.
  ./bake-in.sh --dry-run -> exit 0 without a tree.
  ./bake-in.sh /tmp/opencode/miuicam-test (twice) -> run 1 installed, run 2 "unchanged" x3.
  ./bake-in.sh /tmp/opencode/miuicam-test2 (partition-root layout) -> installed.
  ./bake-in.sh /tmp/opencode/not-a-tree -> exit 1 with clear error.
  python3 yaml.safe_load -> both manifests parse.
next_step: v2 build owner reconciles the sweet vs sweetin identity conflict, then
  runs `./bake-in.sh <v2 extracted system tree>` and repacks with fs_config/labels.

## Deliverables
- system/priv-app/MiuiCamera/MiuiCamera.apk  (108,368,332 B, Axion APK, unmodified)
- system/etc/permissions/privapp-permissions-MiuiCamera.xml (777 B)
- system/etc/sysconfig/miuicamera-hiddenapi-package-allowlist.xml (122 B)
- bake-in.sh   (idempotent image-tree installer + prop emitter)
- README.md    (what/where/props/verification)
- manifest.yaml, module.prop, build.sh updated to the Axion build
- roms/coloros/manifest.yaml: registered fix id miuicamera-ksu (prepared)

## Log
- 2026-11-01 listing fix folder -> APK was absent; only 2 XMLs + scripts present.
- 2026-11-01 copied axion_miuicamera.apk -> fix folder; sha256 equal to source.
- 2026-11-01 parsed source -> package com.android.camera, versionName 4.5.003000.2,
  versionCode 450030002, minSdk 29, targetSdk 31, extractNativeLibs=false, no sharedUserId.
  NOTE: prompt said "6.8-ish"; the Axion APK is actually 4.5.003000.2. The 6.8 build
  is the old mostafameesr APK and is NOT used.
- 2026-11-01 wrote bake-in.sh; bash -n ok; dry-run exit 0.
- 2026-11-01 idempotency test on /tmp/opencode/miuicam-test -> installed then unchanged.
- 2026-11-01 wrote manifest.yaml + README.md; fixed a YAML plain-scalar parse error in
  vendor_readiness (quoted the entries); yaml.safe_load ok.
- 2026-11-01 updated module.prop + build.sh to the Axion APK and added the sysconfig
  allowlist; ./build.sh produced a module with matching sha256.
- 2026-11-01 registered fix in roms/coloros/manifest.yaml; YAML parses.

## Deviations / risks
- APK was missing from the fix folder although the prompt said it existed -> copied in.
- Actual version is 4.5.003000.2, not 6.8 -> recorded the verified value.
- goal.md §3.1 locks ro.product.device=sweetin / model M2101K6I, while the camera guard
  only accepted sweet / M2101K6G. Not silently resolved: the script emits the guard set
  as a separate snippet and manifest/README flag the conflict for the v2 build owner.
