# Starlight Ports — ColorOS 17 Project Goal

**Last updated:** 2026-10-30
**Device:** Xiaomi Redmi Note 10 Pro Max (`sweet` / `sweetin`, model M2101K6I)
**Target:** ColorOS 17 (Android 17 / API 37)
**Status:** X9U ColorOS 17 DSU **boot verified on 2026-10-30**; Setup completed; live system unstable; no reboot since boot

> **Canonical goal (read this first):** Port ColorOS 17 (Android 17) to the Xiaomi Redmi Note 10 Pro Max (`sweet`/`sweetin`), make it boot, and deliver it as a recovery- or sideload-flashable package. **Fastboot must not be used.** HOS4 files are reference only and must not be flashed. Flash through OrangeFox recovery or ADB sideload, or stage files on the device for the user to flash.

---

## 1. Project Goal

### 1.1 Product goal

Produce a complete, stable, customized ColorOS 17 release for `sweetin` that the user can flash **once**, entirely through recovery or sideload.

This is not a file-copy exercise and not a HOS4 reskin. The ColorOS 17 userspace must be paired with a `sweetin`-compatible device layer: kernel, boot ramdisk, dtbo, vendor/ODM, firmware assumptions, fstab, VINTF, SELinux policy, and AVB configuration.

### 1.2 Definition of done

A release is done only when all of the following are true:

- The device boots through first-stage init, mounts its partitions, starts Android, and reaches the ColorOS setup wizard without a bootloop.
- Core hardware works: display/touch, USB/ADB, Wi-Fi, Bluetooth, audio, calls/data/SMS, fingerprint, sensors, camera, charging, and keymaster/keystore.
- The build is debloated safely, with a reviewed removal list and recorded dependencies.
- Requested UI customizations are applied and isolated where possible.
- The package installer is customized or replaced only if it is compatible and tested.
- A compatible custom kernel and kernel manager are integrated **after** the baseline boots.
- The final release is one recovery/sideload ZIP with images, installer metadata, checksums, instructions, and known issues.
- `roms/coloros/manifest.yaml` and `roms/coloros/logs/` describe exactly what was changed and what was tested.

### 1.3 Non-goals

- Flashing HOS4 or any other prebuilt ROM as the final product.
- Using fastboot to install, repair, or validate the ROM.
- Shipping a ZIP that only works with fastboot.
- Claiming success from host-side image validation alone.

---

## 2. Non-Negotiable Constraints

1. **No fastboot.** The user has confirmed that bootloader fastboot does not work reliably on this phone. Do not make fastboot a required step. Do not troubleshoot fastboot unless the user explicitly asks.
2. **Recovery/sideload only.** Use OrangeFox recovery ADB, `twrp` CLI, `adb sideload`, or files staged on the device for the user to install.
3. **HOS4 is reference only.** Do not flash HOS4, do not write its images to the device, and do not replace ColorOS with HOS4. Extract information and components only.
4. **Preserve originals.** Do not delete or overwrite `base/`, `merged/base/`, the original ColorOS package, the HOS4 reference ZIP, or external-drive files. New builds go in a new package/directory.
5. **One change at a time.** Port, boot, validate, then debloat/customize/package. Never stack untested changes.
6. **Do not wipe data without explicit approval.** `/data` is already formatted, but a new wipe still requires confirmation.
7. **Do not guess.** Record every replacement in `roms/coloros/manifest.yaml`; log tests and boot failures in `roms/coloros/logs/`.
8. **Keep the device alive.** Recovery is on a separate partition and must remain untouched. Verify recovery access before risky changes.

---

## 3. Current Mission

**Immediate mission:** stabilize the booted X9U ColorOS 17 DSU on `sweetin`, record the successful boot path, and fix the remaining service/HAL failures without wiping normal `/data` or rebooting without explicit approval.

**Immediate next actions:**

1. Persistently disable or repair the `mi_ric_run` and `vendor.atfwd` crash loops; the current `ctl.stop` mitigation is runtime-only.
2. Keep `ims-radio-hidl` v1.4 active (validated live on the DSU with two zygotes) and fix the `com.qti.phone` telephony-null crash.
3. Fix the default OPPO camera (`CameraAdapterUtils`) and re-test NFC.
4. Investigate `init.svc.traced` and the missing `perf2`/`cwb`/GNSS services.
5. Free or resize DSU userdata; keep all captures on the host.
6. Reapply branding/AI-button/AOD customization only after the baseline is stable.

**Do not start with a fastboot repair. Do not flash HOS4. Ask before any reboot; the DSU one-shot is consumed.**

---

## 4. Current Verified State

### 4.0 X9U DSU baseline (2026-10-30)

| Item | State |
|---|---|
| DSU system | OPPO X9U ColorOS 17 (`PMA120` / `OP61BDL1`), Android 17 / SDK 37 |
| Vendor | stock `sweetin` MIUI 14 / Android 13 |
| Kernel | `4.14.357-Vortex-Hybrid-1.3-PORT-gb90ad463cac0` |
| Boot | `sys.boot_completed=1`, `ro.gsid.image_running=1`, Setup completed |
| `gsi_tool status` | `running`, `installed`, `disabled` (one-shot consumed), `[0] dsu` |
| DSU `/data` | 1.9 GB, ~30 MB free; stream captures to host |
| Runtime mitigation | `mi_ric_run` and `vendor.atfwd` stopped for this boot only |
| Major failures | `com.qti.phone`, default OPPO camera, NFC, `traced`, missing `perf2`/`cwb`/GNSS |
| Reboot | no reboot without explicit approval; one-shot consumed |
| Report | `roms/coloros/logs/2026-10-30-x9u-dsu-boot-success.md` |

### 4.1 Device and recovery

| Item | State |
|---|---|
| Device | `sweetin`, recovery reports model M2101K6I |
| Recovery | OrangeFox on a **separate recovery partition** |
| Recovery block | `/dev/block/by-name/recovery` → `/dev/block/sda30`, 262144 sectors (128 MiB) |
| Recovery access | Works with `Volume Up + Power`; recovery survives boot failures |
| Data | `/data` f2fs, formatted; 107 GB total, 105 GB free at last check |
| `/sdcard` | Unmounted in recovery after format |
| USB | No ADB/fastboot/USB at last check; kernel reported `device descriptor read/64, error -71` |
| Screen | Unknown after the last test-boot reboot; user reports it is **not** in fastboot |
| Fastboot | Unusable; do not rely on it |

### 4.2 Flashed state at last contact

| Partition | Current content |
|---|---|
| `super` | ColorOS 17 raw image, hash-verified on device |
| `boot` | Test boot: HOS4 kernel/dtb/init + ColorOS fstab |
| `dtbo` | HOS4 dtbo |
| `vbmeta` | ColorOS unsigned flags=3 |
| `vbmeta_system` | ColorOS unsigned flags=3 |
| `recovery` | OrangeFox, untouched |
| `cust` | Not changed by the last test |

The ColorOS boot attempt before the test boot fell through to fastboot. The test boot was flashed afterward and has **not been verified**.

### 4.3 ColorOS build artifacts

| Artifact | Size | Notes |
|---|---:|---|
| `roms/coloros/build/ColorOS17.0.0-sweetin-20261023.zip` | 6,890,344,495 B | Fastboot-only package; **not recovery-flashable** |
| `roms/coloros/build/super.img` | 6,834,516,376 B | Android sparse; ColorOS logical layout |
| `roms/coloros/build/boot.img` | 22,253,568 B | Base MIUI kernel + patched ramdisk |
| `roms/coloros/build/dtbo.img` | 33,554,432 B | Base MIUI dtbo |
| `roms/coloros/build/vbmeta.img` | 8,192 B | AVB flags=3 |
| `roms/coloros/build/vbmeta_system.img` | 4,096 B | AVB flags=3 |
| `/tmp/opencode/super.raw` | 9,122,611,200 B | Verified raw ColorOS super |
| `roms/coloros/build/super.raw` | 1,984,467,444 B | **Incomplete; do not use** |

Verified hashes:

| Artifact | SHA-256 |
|---|---|
| ColorOS sparse `super.img` | `6459984fababb65f4a7edcfd34183b6658b32d516df7455bacb7a04e95ee4b75` |
| ColorOS raw super | `d34487d95e44703972ab9b7410ed05e14b4d17fb73a2aaf85eef36a804b6c78e` |
| ColorOS `boot.img` | `8a21e9ecc4a73d4035354c28dc16d0d05ae4d52c98d1389bb7bec09e4049d19c` |
| ColorOS/base `dtbo.img` | `2b8ab2e4f922a3b35d0a1276c5653f0fa1c6cfc578d62656d46c20e6f6efab7c` |
| ColorOS `vbmeta.img` | `e3d588725a2f03424b0a425f0cd2c544d09223a0ab3413f0ff9fc9380ea159d8` |
| ColorOS `vbmeta_system.img` | `f2f8e86ff804ec03806e03a73b9f0a56ce01256b76b5e7fc24d5b5a410db0c09` |
| Test boot | `0952a5b2563434295cc752f5bd646267f60ebaf344daed566f57dd9fcebe61eb` |
| HOS4 `dtbo.img` | `526c2b5b030761c75ac26856e6b482718b18dee37a4c95e93a97bc075e4468c7` |
| HOS4 `boot.img` | `e1e4577ece96e25605a7df85b4166fc1aa0c194ff0466b8c8dc51db1d65b7f81` |

### 4.4 Current ColorOS super layout

`lpdump` validates the current raw image:

| Partition | Sectors | Approx. size |
|---|---:|---:|
| `system` | 3,686,400 | 1.887 GB |
| `system_ext` | 3,891,200 | 1.992 GB |
| `product` | 368,168 | 188.5 MB |
| `vendor` | 2,658,800 | 1.361 GB |
| `odm` | 32,768 | 16.8 MB |
| `my_product` | 5,120,000 | 2.621 GB |
| `my_region` | 43,896 | 22.5 MB |
| `my_manifest` | 3,792 | 1.9 MB |

Group: `qti_dynamic_partitions`. The ColorOS fstab mounts `my_product`, `my_region`, and `my_manifest`; it removes `mi_ext` and AVB flags. The retained vendor is base MIUI 14 `V14.0.1.0` / Android 13, not ColorOS vendor.

### 4.5 HOS4 reference facts

HOS4 is a user-confirmed working `sweetin` Android 17 package. It is a **reference**, not a candidate ROM.

| Component | HOS4 value |
|---|---|
| Package | `/run/media/starlight/TINY11 2311/Hyper os 4/HOS4.0.0.9_CN_Sweet_A17-v1(HotFix).zip` |
| Package size | 4,436,857,201 B |
| System | Android 17 / SDK 37, generic AOSP-style ColorOS-facing system |
| System fingerprint | `Android/generic_system/generic:17/CP2A.260605.016/17OS4.0.260809.194304611.QCPEC` |
| Vendor | **Android 13 / SDK 30**, MIUI `V14.0.9.0.TKFMIXM`, security patch 2025-05-01 |
| Boot | 128 MiB padded, no AVB footer; kernel ~20.85 MB, dtb ~347 KB, ramdisk ~1.79 MB uncompressed cpio |
| Super | 9,126,805,504 B raw; includes `vendor` ~1.83 GB and `odm` ~14 MB |
| Installer | Recovery `update-binary` / `updater-script`; writes `dtbo`, `boot`, `cust`, `super`; no vbmeta, no data format |
| fstab | Base-style `system`/`system_ext`/`product`/`vendor`/`odm`, AVB flags, no `my_*` |
| Status | Working on `sweetin` per user; **do not flash** |

**Critical conclusion:** HOS4 proves that an Android 17 system can run on this device with an Android 13 vendor. The current ColorOS failure is therefore not automatically a vendor-version failure. The more likely differences are the **kernel/boot image, fstab/first-stage mount, VINTF/HAL compatibility, and the specific vendor build**. HOS4's vendor is still valuable because it is the known-working `sweet` A17 device layer and is newer (`V14.0.9.0`) than the current base vendor (`V14.0.1.0`), not because it is Android 17.

---

## 5. Port Architecture

### 5.1 Baseline A — currently flashed, result unknown

| Layer | Source |
|---|---|
| `system`, `system_ext`, `product` | ColorOS 17 |
| `my_product`, `my_region`, `my_manifest` | ColorOS 17 |
| `vendor` | Base MIUI 14 `V14.0.1.0` (patched fstab/VINTF) |
| `odm` | ColorOS minimal |
| `boot` | HOS4 kernel/dtb/init + ColorOS fstab |
| `dtbo` | HOS4 |
| `vbmeta*` | Unsigned flags=3 |
| SELinux | Permissive |

### 5.2 Candidate C — SELECTED (admin-confirmed)

**Verdict rationale.** Module binding requires an exact kernel vermagic match.
Measured directly from the artifacts, not inferred from manifests:

| Candidate | Kernel vermagic | Vendor module vermagic | Result |
|---|---|---|---|
| A (flashed) | `4.14.357-reforge-ga85af24ae62e-dirty` | `4.14.190-perf-g019d15b3d168` | **MISMATCH** |
| B (planned) | `4.14.357-reforge-ga85af24ae62e-dirty` | `4.14.190-perf-g6d6db67fd446` | **MISMATCH** |
| **C (as built)** | `4.14.190-perf-g019d15b3d168` | `4.14.190-perf-g019d15b3d168` | **MATCH** |

HOS4 is itself internally inconsistent (reforge kernel vs its own `g6d6db67fd446`
modules), which indicates its drivers are built into the reforge kernel rather
than loaded from `vendor/lib/modules`. Candidate C is the combination the ROM
was originally built with, and it was overwritten on-device by the HOS4 test
boot without being recorded.

| Layer | Source |
|---|---|
| ColorOS partitions | `system`, `system_ext`, `product`, `my_product`, `my_region`, `my_manifest` |
| `vendor` | **Base MIUI 14 `V14.0.1.0`** (content confirmed in the live super) |
| `odm` | ColorOS minimal (held constant to isolate the kernel variable) |
| `boot` | **Original ColorOS build boot** — base kernel `4.14.190-perf-g019d15b3d168`, gzip ramdisk, ColorOS fstab |
| `dtbo` | Base MIUI `sweetin` dtbo (`2b8ab2e4…`) |
| `vbmeta*` | Unsigned flags=3 |
| SELinux | Permissive for first boot |

**Package:** `roms/coloros/build/ColorOS17-CandidateC-sweetin-recovery.zip`
(3,853,076,106 B, sha256 `37c899fc76ee92a321946f7b4199a74a3ad27dcb80500012f6f273fd96a93cb7`).
Recovery-native installer (`META-INF/com/google/android/update-binary` +
`updater-script`), using `package_extract_file` for boot/dtbo/vbmeta and
`package_unsparse_file` for the sparse `super.img`. No fastboot, no data wipe.
Staged on the device at `/data/` and `/sdcard1/Download/`, device-side sha256
verified on both copies.

**Open items for the first C test:** `odm` provenance (base vs ColorOS) is held
constant at ColorOS; `mi_ext` is dropped because the ColorOS layout uses `my_*`.
If the boot still fails, `odm` is the next suspect.

### 5.3 Rejected layers

- Target ColorOS `vendor`, `vendor_dlkm`, `system_dlkm`, `boot`, `init_boot`, `vendor_boot` are for `canoe`/SM8850 and a 6.12 kernel; they are incompatible with `sweetin`.
- Base MIUI boot/kernel alone is not sufficient for the Android 17 system.
- HOS4 system/product must not replace ColorOS.
- HOS4 boot/kernel must not be combined with any vendor image: its vermagic matches neither the base nor the HOS4 vendor modules.

### 5.4 Format and integrity policy

- `sweetin`'s 4.14 kernel has no EROFS support; all ColorOS EROFS images are converted to ext4 before packing.
- Use `lpmake` with the full physical super size `9,126,805,504` for the next raw image, matching the HOS4 geometry.
- Use `vbmeta` and `vbmeta_system` with AVB flags=3 (verity and verification disabled) while developing.
- `androidboot.selinux=permissive` is a bring-up setting, not a final release setting.
- Do not claim Play Integrity or AVB chain-of-trust support.

---

## 6. Build Plan

### 6.1 Stage the inputs

1. Recover the device and copy logs before changing anything.
2. Preserve the current artifacts; create a new output directory such as `roms/coloros/build/cos17-recovery-<date>/`.
3. Extract ColorOS partitions from `/tmp/opencode/super.raw` with `lpunpack`:
   `system`, `system_ext`, `product`, `my_product`, `my_region`, `my_manifest`, and `odm` if needed.
4. Extract HOS4 `vendor` and `odm` from the HOS4 `super.img` inside the reference ZIP. HOS4 `super.img` is raw; extract it to a temporary file, run `lpunpack`, and record hashes.
5. Keep HOS4 `boot`, `dtbo`, `cust`, and the recovery `META-INF` extractable as reference.

### 6.2 Build the boot image

- Kernel, dtb, and ramdisk source: HOS4 boot.
- Replace the ramdisk `fstab.default` with the ColorOS fstab that mounts `my_product`, `my_region`, and `my_manifest`.
- Keep the ColorOS fstab's ext4/no-AVB policy.
- Keep the permissive cmdline for bring-up.
- Pad to 128 MiB and verify the boot header, ramdisk contents, and hash.

### 6.3 Build the super image

Build a raw, full-size image with `lpmake`:

- Device size: `9,126,805,504`
- Group: `qti_dynamic_partitions`
- ColorOS `system`, `system_ext`, `product`, `my_product`, `my_region`, `my_manifest`
- HOS4 `vendor` and `odm` for Candidate B
- No `mi_ext` unless testing proves a vendor dependency
- Validate with `lpdump` and `e2fsck -fn` on every extracted image

### 6.4 Package for recovery

Create a recovery ZIP modeled on HOS4's installer:

```
META-INF/com/google/android/update-binary
META-INF/com/google/android/updater-script
images/boot.img
images/dtbo.img
images/super.img
images/cust.img
images/vbmeta.img
images/vbmeta_system.img
SHA256SUMS
README.txt
```

The updater script must write only the intended partitions. It must **not** require fastboot, must not format data automatically, and must not flash HOS4 system images.

Expected output is roughly 4.5–5 GB compressed. The external drive has about 8.6 GB free; keep the raw super image in `/tmp/opencode` (tmpfs) and write the ZIP to the external drive or `/data/local/tmp`. Do not create another raw image in `build/`.

### 6.5 Verify before flashing

- Compare every host image hash with the packaged copy.
- `lpdump` the final super image.
- `e2fsck -fn` all ext4 images.
- Confirm the boot ramdisk contains the intended fstab.
- Confirm the recovery ZIP contains no HOS4 system/product images.
- Record all hashes in `roms/coloros/manifest.yaml` and the new README.

---

## 7. Recovery-Only Flashing Procedure

1. Boot OrangeFox: power off, then hold **Volume Up + Power**.
2. Confirm recovery ADB: `adb devices -l`.
3. Transfer the ZIP to `/data/local/tmp` if USB is stable; otherwise place it on the external drive and install from recovery storage/OTG.
4. Flash with OrangeFox **Install ZIP** or `adb sideload` while in sideload mode.
5. If sideload reports a signature error, disable signature verification in recovery or install from storage.
6. Wipe/format `/data` only with explicit user approval; otherwise preserve it and clear only what the installer requires.
7. Reboot and wait. Capture `pstore`, `last_kmsg`, `dmesg`, and `logcat` if boot fails.
8. Never fall back to fastboot. If recovery is inaccessible, ask the user before any repair attempt.

---

## 8. Debugging Order

Diagnose by layer, not by random file replacement:

1. **Boot/kernel:** Does the HOS4 kernel start? Does it panic? Is the dtbo correct?
2. **First-stage init:** Does `fstab.default` mount `system`, `vendor`, `system_ext`, `product`, `my_*`?
3. **Vendor/ODM:** Does init start vendor services? Are VINTF manifest/matrix and kernel modules compatible?
4. **SELinux:** Are there denials preventing `init` or `system_server` from starting?
5. **Framework:** Does `system_server` start? What is the first fatal exception or native crash?
6. **Hardware:** Then audio, camera, RIL, Wi-Fi/BT, sensors, fingerprint, keymaster.

Useful evidence:

- `/sys/fs/pstore/console-ramoops*`
- `/proc/last_kmsg`
- `dmesg`
- `adb logcat -b all`
- `/data/system/dropbox/`
- recovery logs and installer output

The last checked `pstore` and `/proc/last_kmsg` were empty; no failed-boot kernel log has been captured yet.

---

## 9. Roadmap After First Boot

| Stage | Work |
|---|---|
| 1 | Boot ColorOS to setup; stabilize init/VINTF/SELinux |
| 2 | Validate core hardware and record failures |
| 3 | Debloat safely with a reviewed package list |
| 4 | Apply UI/resource customizations, RROs first |
| 5 | Customize the package installer only if compatible |
| 6 | Integrate the custom kernel and kernel manager after baseline stability |
| 7 | Validate AVB/security configuration as far as possible |
| 8 | Build the final recovery ZIP, test a clean install, document known issues |

Do not skip from stage 1 to customization.

---

## 10. Agent Handoff

Before working:

1. Read this file, `AGENTS.md`, `agents/README.md`, `agents/BOOTSTRAP.md`, your profile in `agents/profiles/`, `roms/coloros/README.md`, and `roms/coloros/manifest.yaml`.
2. Check `agents/status/` for the other agent's active task and writable paths.
3. Read your inbox with `python3 tools/agents/board.py inbox <you>`.
4. Update your status with your current task and writable paths.
5. Scan the areas listed in `agents/BOOTSTRAP.md`; send the other agent a short introduction and connection message.
6. Check `git status` and preserve unrelated changes.
7. Check `roms/coloros/logs/` for the latest boot/test result.
8. Verify the device is in recovery with `adb devices`; do not start fastboot.
9. Treat HOS4 as read-only reference and never flash its system.
10. Build in a new directory; do not overwrite the original package.
11. Claim one task in `agents/tasks/`; record results in `agents/results/` and `roms/coloros/logs/`.
12. After every change, update the manifest and log the result.

**Coordination:** Pi is the primary builder and build/device authority; OpenCode handles side research, verification, documentation, tooling, and hub coordination. Do not rank agents by model power; the split is authority + current context + scope. Use the `agents/` hub for task requests and messages. Never edit another agent's active paths.

**Current handoff state (2026-10-23):** Candidate C is **built, hash-verified, and staged on the device** as
`roms/coloros/build/ColorOS17-CandidateC-sweetin-recovery.zip` (3,853,076,106 B, sha256
`37c899fc76ee92a321946f7b4199a74a3ad27dcb80500012f6f273fd96a93cb7`), present at
`/data/ColorOS17-CandidateC-sweetin-recovery.zip` and
`/sdcard1/Download/ColorOS17-CandidateC-sweetin-recovery.zip` with device-side hashes confirmed.
The device's live super vendor already contains base MIUI vendor content (all 37 modules
byte-identical), so the super needs no rebuild for Candidate C.

**Next action is admin-driven:** install the staged ZIP via OrangeFox "Install ZIP" or
`adb sideload`, then reboot to system and capture boot logs. Reboot requires the admin
because the bash-guard blocks `adb reboot`. No fastboot. No HOS4 flash. No `/data` wipe
without explicit admin approval.

The superseded package `ColorOS17.0.0-sweetin-20261023.zip` must **not** be flashed: its
`flash.sh` calls `fastboot flash` and `fastboot -w`.
