# TASK-019 — Camera tint fix

## State
task: TASK-019
status: done (analyzed; NOT APPLICABLE to this 108 MP unit; not baked)
last_verified: 2026-11-02 21:42 — `ro.boot.cert=M2101K6I` (Redmi Note 10
  Pro Max, 108 MP HM2) and camera HAL log `physical camera 0 name
  WIDE=Samsung_s5khm2_I`; zip payload is 100% S5KGW3 (64 MP). Tree unchanged:
  only the 6 original `*s5kgw3*` files, no `tuned*s5kgw3*`, du `10823032 KiB`;
  fix manifest parses (10 payload entries).
next_step: none for this image. If a 64 MP S5KGW3 sweetin unit is ever
  targeted, install `sweetin_camera_tint_fix.zip` as a KSU/Magisk module
  after first boot (see `roms/coloros/fixes/camera-tint-fix/README.md`), or
  bake its 10 files into that unit's vendor image.

## Verdict
`sweetin_camera_tint_fix.zip` is a **Magisk/MMT-Extended module** (module id
`sweetintintfix`, v1.0, author Avik_Sweetin) that overlays **vendor camera
files for the Samsung S5KGW3 64 MP main sensor**:

- `vendor/lib/camera/` + `vendor/lib64/camera/`
  - `com.qti.sensor.sweet_s5kgw3.so` (replaced; 4760 B / 11008 B)
  - `com.qti.sensormodule.sweet_ofilm_s5kgw3.bin` (1,069,512 B)
  - `com.qti.sensormodule.sweet_sunny_s5kgw3.bin` (1,069,624 B)
  - `com.qti.tuned.sweet_ofilm_s5kgw3_wide.bin` (26,830,440 B, **new**)
  - `com.qti.tuned.sweet_sunny_s5kgw3_wide.bin` (26,830,440 B, **new**)

No props, init scripts, APKs, SELinux changes or HAL patches. `customize.sh`
is the stock MMT template, `REPLACE=""`, no `set_permissions()` calls;
`update-binary` is the standard Magisk v20+ installer.

The module fixes a tint/green-pink cast seen when a **64 MP GW3 sweetin**
runs a global (HM2-oriented) vendor, by supplying GW3-matched sensor driver
and chromatix/AWB wide tuning blobs.

## Why it does not apply here
- Bootloader identity: `ro.boot.cert=M2101K6I` -> Redmi Note 10 Pro Max,
  India, **108 MP Samsung S5KHM2**. `ro.boot.product.hardware.sku=pro`,
  `ro.boot.hwc=INDIA`.
- Camera HAL log: `CHIUSECASE ... GetModuleName() physical camera 0 name
  WIDE=Samsung_s5khm2_I;` plus the vendor module-info prop
  `WIDE=Samsung_s5khm2_I;FRONT=Sony_imx471_I;ULTRA=Sony_imx355_I;`
  `DEPTH=GC_gc02m1_I;MACRO=OV_ov5675_I;`.
- The tree/live `vendor/lib64/camera/` carries **both** `s5kgw3` and `s5khm2`
  sensor libs (unified sweet vendor). Presence of `*s5kgw3*` is **not** proof
  of GW3 hardware; the earlier `ls | grep sweet` check in the references was
  misleading and has been corrected.
- This unit already has its own HM2 tuning:
  `com.qti.tuned.sweet_ofilm_s5khm2_wide.bin` (39,767,224 B) and
  `com.qti.tuned.sweet_sunny_s5khm2_wide.bin` (39,725,168 B). The zip
  contains no HM2 payload, so it cannot fix an HM2 tint.
- Baking it would add ~54 MB of unused GW3 tuning to `vendor` and replace a
  GW3 driver that this camera never loads.

## Files changed
- `roms/coloros/fixes/camera-tint-fix/README.md` (analysis + GW3-only recipe)
- `roms/coloros/fixes/camera-tint-fix/manifest.yaml` (hashes/decision)
- `sweet-rom-porting/references/01-device-facts.md`,
  `08-asset-catalog.md`, `10-polish-and-tweaks.md`,
  `12-feature-inventory-and-owner-decisions.md` — replaced the misleading
  "grep vendor libs" sensor check with `ro.boot.cert`/HAL evidence.
- `goal.md` — TASK-019 status line added.
- Image tree: **no changes** (du `10823032 KiB`, same as TASK-018).

## Log
- 2026-11-02 21:27 `unzip -l` zip -> 31 entries, 111,649,780 B uncompressed;
  10 payload files under `system/vendor/lib[64]/camera/`.
- 2026-11-02 21:28 `sha256sum` payload -> recorded in manifest; tree
  `sensormodule` blobs already match, sensor `.so` differs, tuned GW3 bins
  absent from tree.
- 2026-11-02 21:29 `adb shell getprop ro.boot.cert` -> `M2101K6I`;
  `getprop persist.vendor.camera.mi.module.info` -> `WIDE=Samsung_s5khm2_I;`.
- 2026-11-02 21:29 `adb logcat -d -b all | grep s5khm2` ->
  `CHIUSECASE ... physical camera 0 name WIDE=Samsung_s5khm2_I;`.
- 2026-11-02 21:30 `adb shell du -sk /data/DNA/DNA_V2_FINAL` -> `10823032`.
- 2026-11-02 21:31 wrote fix README/manifest + corrected reference docs;
  no tree files touched, no reboot, no flash.
- 2026-11-02 21:41 `python3 yaml.safe_load(manifest.yaml)` -> OK,
  10 payload entries, status `not-applicable-108mp-unit`.
- 2026-11-02 21:42 final tree check: `find . -name "*s5kgw3*"` -> only the
  6 original files (sensor 4760/11008 B + ofilm/sunny module bins);
  `find . -name "*tuned*s5kgw3*"` -> empty; sensor hashes unchanged
  (lib64 `5c785e…`, lib `d080db…`); `du -sk` -> `10823032`; zip sha256
  `0f337afe…` unchanged. No payload copied into the image.
- 2026-11-02 21:42 `du -sk roms/coloros/fixes/camera-tint-fix` -> `24`;
  `agents/results/TASK-019` -> `8`.
- 2026-11-02 21:47 `ls -Z` on tree camera files -> host label
  `system_data_root_file` (expected for /data); image label is governed by
  `config/vendor_file_contexts` (`u:object_r:vendor_file:s0`). Modes
  `root:root 0644` unchanged. Re-confirmed `du -sk` `10823032`, zero
  `tuned*s5kgw3*` files.
