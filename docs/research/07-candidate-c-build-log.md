# Candidate C build — 2026-10-23

## Result

Candidate C recovery package **built, hash-verified, and staged on the device**.
Not yet flashed; boot outcome unknown.

- Package: `roms/coloros/build/ColorOS17-CandidateC-sweetin-recovery.zip`
- Size: 3,853,076,106 B (3.67 GB)
- sha256: `37c899fc76ee92a321946f7b4199a74a3ad27dcb80500012f6f273fd96a93cb7`
- Staged on device at:
  - `/data/ColorOS17-CandidateC-sweetin-recovery.zip`
  - `/sdcard1/Download/ColorOS17-CandidateC-sweetin-recovery.zip`
  - device-side sha256 verified identical to host on both copies

## Why Candidate C

Kernel modules bind only on exact vermagic match. Measured from the artifacts:

| Candidate | Kernel vermagic | Vendor module vermagic | Result |
|---|---|---|---|
| A (flashed) | `4.14.357-reforge-ga85af24ae62e-dirty` | `4.14.190-perf-g019d15b3d168` | MISMATCH |
| B (planned) | `4.14.357-reforge-ga85af24ae62e-dirty` | `4.14.190-perf-g6d6db67fd446` | MISMATCH |
| C (as built) | `4.14.190-perf-g019d15b3d168` | `4.14.190-perf-g019d15b3d168` | **MATCH** |

HOS4 is internally inconsistent (reforge kernel vs its own modules), indicating
its drivers are built into the kernel rather than loaded from `vendor/lib/modules`.
Candidate C is the combination the ROM was originally built with; it was
overwritten on-device by the HOS4 test boot without being recorded.

## Installer

Recovery-native. No fastboot, no `fastboot -w`, no `/data` wipe.

`META-INF/com/google/android/update-binary` (ARM64 ELF, reused from the HOS4
reference package as the standard AOSP bootstrap) plus `updater-script`:

- `package_extract_file` → `boot`, `dtbo`, `vbmeta`, `vbmeta_system`
- `package_unsparse_file` → `super` (confirmed Android sparse image v1.0)

The earlier package `ColorOS17.0.0-sweetin-20261023.zip` is **superseded and must
not be flashed**: its `flash.sh` invokes `fastboot flash` and `fastboot -w`.

## Verification performed

### Image integrity (zip contents vs `roms/coloros/build/`)

| Image | sha256 | Result |
|---|---|---|
| boot.img | `8a21e9ecc4a73d4035354c28dc16d0d05ae4d52c98d1389bb7bec09e4049d19c` | OK |
| super.img | `6459984fababb65f4a7edcfd34183b6658b32d516df7455bacb7a04e95ee4b75` | OK |
| dtbo.img | `2b8ab2e4f922a3b35d0a1276c5653f0fa1c6cfc578d62656d46c20e6f6efab7c` | OK |
| vbmeta.img | `e3d588725a2f03424b0a425f0cd2c544d09223a0ab3413f0ff9fc9380ea159d8` | OK |
| vbmeta_system.img | `f2f8e86ff804ec03806e03a73b9f0a56ce01256b76b5e7fc24d5b5a410db0c09` | OK |

`unzip -t` reports no errors.

### Live device state (read from OrangeFox recovery)

- `/dev/block/bootdevice/by-name/{boot,dtbo,super,vbmeta,vbmeta_system}` all present.
- Device super vendor contains **37/37 modules**, every one with vermagic
  `4.14.190-perf-g019d15b3d168`.
- All 37 modules are **byte-identical** (sha256) to the staged base MIUI
  `vendor.img`; `build.prop` is also identical
  (`ad7f3be282f5d5d9af5f1d7563391f8754c6cf57b598c7394c16831f3839437a`).
  The smaller vendor extent inside super (1,361,305,600 B vs 1,387,966,464 B
  raw) is filesystem slack from the rebuild, not different content.
  Conclusion: the existing super already carries base vendor content and needs
  no rebuild for Candidate C.
- C boot kernel vermagic `4.14.190-perf-g019d15b3d168` → matches the device.
- C boot fstab confirmed: `system`, `system_ext`, `product`, `vendor`, `odm`,
  `my_product`, `my_region`, `my_manifest` all `logical,first_stage_mount`;
  the `my_*` entries additionally `nofail`.

## Deliberate choices

- `odm` stays ColorOS (16 MB logical partition) to isolate the kernel/module
  variable in this first test. Base MIUI odm remains the next suspect if the
  boot fails; extracting it requires unpacking the base OTA `payload.bin`.
- `mi_ext` is dropped — the ColorOS layout uses `my_*` partitions instead.
- `vbmeta`/`vbmeta_system` use AVB flags=3 (verification disabled), and
  `androidboot.selinux=permissive` remains a bring-up setting only.

## Next steps (admin-driven)

1. OrangeFox "Install ZIP" → `/sdcard1/Download/ColorOS17-CandidateC-sweetin-recovery.zip`
   (or `adb sideload` the same file).
2. Reboot to system. **Admin triggers the reboot** — the bash-guard blocks
   `adb reboot`.
3. Capture boot evidence: `pstore`, `/proc/last_kmsg`, `logcat`.
4. Record the result here and in `roms/coloros/manifest.yaml`.

## Notes / environment

- USB is unstable (`2717:ff68`, `error -71`); the device drops and re-enumerates.
  `adb kill-server && adb start-server` reliably restores enumeration.
- Host `/tmp` is tmpfs and was 80% full (another agent's `/tmp/opencode` holds
  9.0 GB). Large artifacts are staged on `/run/media/starlight/Data Storage`.
- The HOS4 reference package was read only; nothing from its system was flashed.
