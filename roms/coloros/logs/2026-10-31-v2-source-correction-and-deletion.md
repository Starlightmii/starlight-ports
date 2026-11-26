# 2026-10-31 — v2 source correction and invalid build deletion

Status: **completed / waiting for user**
Device: Xiaomi Redmi Note 10 Pro Max (`sweetin`), 6/128, Indian variant
Current boot: stock ColorOS 17 (`OnePlus/PLQ110/...`, not a DSU)

## Summary

The v2 DSU booted, but it was built from the other developer's v1 working tree,
`/data/DNA/DNA_DNA_WORKING_COS_17_SEP`, instead of the X9U donor,
`/data/DNA/DNA_DNA_PORT_ROM`. It therefore was not the requested X9U Find X
port and contained none of the requested goal features, including MiuiCamera.

The user identified the source mistake. The invalid v2 DSU and its build
intermediates were deleted, the phone was returned to stock COS17, and the
correction was recorded in `goal.md`.

No new build was started.

## Evidence of the wrong source

- `/tmp/opencode/build_system*.sh`, `build_other_parts.sh`, and `build_odm.sh`
  used `R=/data/DNA/DNA_DNA_WORKING_COS_17_SEP`.
- The scripts packaged that tree's `system`, `system_ext`, `product`, `vendor`,
  and `odm` with `e2fsdroid`.
- The installed package list had no `com.android.camera` / MiuiCamera package.
  Only `com.android.cameraextensions`, `com.google.android.GoogleCameraEngR18F1`,
  and `com.oplus.engineercamera` were present.
- The v2 runtime identity came from the v1 tree, not the X9U donor.

## Actions completed

1. Added an explicit warning to `goal.md`:
   - v2 used `DNA_DNA_WORKING_COS_17_SEP`;
   - it must be rebuilt from `DNA_DNA_PORT_ROM`;
   - the working tree must never be used as the v2 system source;
   - a booting base is not a finished port.
2. Rebooted to the phone's stock COS17 after user approval.
3. Deleted the invalid DSU and intermediates:
   - `/data/gsi/dsu`
   - `/metadata/gsi/dsu`
   - `/data/local/tmp/v2build`
4. Preserved:
   - `/data/DNA/DNA_DNA_PORT_ROM`
   - `/data/DNA/DNA_DNA_WORKING_COS_17_SEP`
   - `/data/DNA/DNA_X9U_DSU`
   - `/data/DNA/STARLIGHT_V2`
   - v1 ZIP / protected ZIPs / NFC backups
5. Inspected the donor read-only and found:
   - the extracted donor tree is incomplete/corrupt (`my_stock` has many
     zero-byte APKs despite a 4.3 GB `my_stock.img`);
   - donor EROFS images mount correctly and contain the full APKs;
   - donor `my_product` reports `ro.oplus.product.series=Find_series`;
   - donor `odm/build.prop` reports `ro.vendor.oplus.market.name=PMA120`.

## Verification

- Stock boot completed: `sys.boot_completed=1`.
- Stock fingerprint:
  `OnePlus/PLQ110/OP6113L1:17/CP2A.260605.016/B.494a592-2357897-2353257:user/release-keys`.
- `/data` after deletion: 107 GB total, 90 GB used, 17 GB free.
- `/sdcard/Download/ColorOS17-Sweet-V2-DSU-test.zip` was not found.
- `/data/gsi` and `/metadata/gsi` parent directories were recreated empty by the
  system; their invalid DSU contents are gone.
- No new v2 image or ZIP was created after deletion.

## Current state

- Phone is on stock COS17, not a DSU.
- No v2 DSU is installed or armed.
- Work is paused pending the user's instruction.
- The next build must use donor EROFS images, not the donor extracted tree or the
  v1 working tree.

## Next step after explicit approval

Mount/extract the X9U EROFS images, verify the donor `PMA120` contents, and build
the corrected v2 base from those images with the sweet-compatible vendor.
