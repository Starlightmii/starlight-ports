# Task 2 — Starlight camera (2026-11-20)

No flash, no reboot, no packing, no live-partition write. Tree: `/data/DNA/DNA_V2_MERGED`.

## Decision
V8 shipped LMC84/GCam as the working camera; V2 had no camera app. User: use **Starlight
camera**, which lives in the Starlight camera project / custom partition.

## Verified artifact
- `/home/starlight/Projects/Starlight Camera/artifacts/Starlight-Camera-vMax.51.apk`
  (133 MB) — already the patched Starlight build:
  - package `com.google.android.GoogleCameraLMCR17` (LMC 8.4 R17)
  - signer `CN=Starlight Ports` (sha256 `33621606…b574`) — not OPlus platform signed,
    safe as a normal app.
  - sha256 after bake: `cda6344ae47b87fa76c3629e1b7046cba547d1ec84911b79ae94a78c8a2176e8`.
- V8 custom partition also had generic `cust/app/GCamera/GCamera.apk`; Starlight vMax is
  the branded/patched build and was chosen.

## Baked
- APK: `system/my_product/app/StarlightCamera/StarlightCamera.apk` (0644 root:root,
  dir 0755, `u:object_r:system_file:s0`).
- `system/my_product/build.prop` appended:
  - `vendor.camera.aux.packagelist=android,com.google.android.GoogleCameraLMCR17`
  - `ro.oplus.system.camera.name=com.google.android.GoogleCameraLMCR17`
  - `ro.com.google.lens.oem_camera_package=com.google.android.GoogleCameraLMCR17`
- `config/system_fs_config` + `config/system_file_contexts` entries added.
- `Starlight_Master.xml` staged under `_glue_system/camera_profiles/` with the APK for
  first-boot profile setup (LMC reads `/sdcard/LMC8.4/`; user data cannot be baked).

## Cleanup (C2)
- Deleted `system/my_product/etc/permissions/oplus_engineercamera_default_grant_permissions_list.xml`
- Deleted `system/my_product/etc/permissions/priapp-permissions-com.oplus.cota.xml`
- Targeted grep of `my_product/etc`, `system/etc`, `product/etc` found no remaining
  `com.oneplus.camera` / `com.oppo.camera` / `com.oplus.camera` / `engineercamera` /
  `com.oplus.cota` references.

## Residual risk
Camera HAL behaviour with the new global vendor cannot be verified until first boot.
4K60 remains impossible (V8 evidence: HAL ceiling 4K30 / minFrameDuration 33.3 ms).
Profiles must be copied to `/sdcard/LMC8.4/` in V2-11.
