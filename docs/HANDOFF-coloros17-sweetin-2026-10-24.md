# ColorOS 17 Port on sweetin — Status & Open Problem (handoff for external review)

Date: 2026-10-24
Author: pi (coding agent)
Device in hand: accessible via `adb` in OrangeFox recovery (unstable USB, re-plug often needed)

---

## 1. Goal

Boot **ColorOS 17 (Android 17 / SDK 37)** on a **Redmi Note 10 Pro Max (`sweetin`, model M2101K6I,
Snapdragon 732G / SM7150, non-A/B single slot)** and deliver a **recovery-flashable ZIP**.

Hard constraints from the device owner:
- **No `fastboot` for flashing.** OrangeFox recovery / `adb sideload` only.
- HOS4 (`HOS4.0.0.9_CN_Sweet_A17-v1(HotFix).zip`) is a **read-only reference** — it is a *working*
  Android 17 ROM on this exact phone, and must never be flashed from that zip.
- No `/data` wipe without approval (owner already formatted data once during testing).

---

## 2. Chosen approach ("Option A")

Owner explicitly asked: *"collect all data from HOS like fw, kernel and other all stuff and port the
COS 17 and merge a zip file like that HOS4 zip so I can flash it."*

So the design is:

| Layer | Source |
|---|---|
| `boot.img` | **HOS4** kernel + dtb + ramdisk (patched fstab only) |
| `dtbo.img` | **HOS4** (byte-identical) |
| `cust.img` | **HOS4** (byte-identical) |
| `vendor` | **HOS4** (Android 13, SDK 30, `V14.0.9.0.TKFMIXM`, sm6150) |
| `odm` | **HOS4** |
| `mi_ext` | **HOS4** |
| `system` | **ColorOS 17** |
| `system_ext` | **ColorOS 17** |
| `product` | **ColorOS 17** |
| `my_product` | **ColorOS 17** |
| `my_region` | **ColorOS 17** |
| `my_manifest` | **ColorOS 17** |

Rationale: HOS4 is the only *proven-working* Android 17 package on this hardware, so it supplies the
device layer (kernel + drivers + vendor HALs). ColorOS supplies the userspace/UI.

---

## 3. Key hardware/format facts (verified)

- **Single slot.** `/dev/block/bootdevice/by-name/boot` → `/dev/block/sde49`. No `_a`/`_b` suffixes.
- **No `init_boot`, no `vendor_boot` partition.** Boot image uses **header_version 2** with
  kernel + ramdisk + dtb inside `boot` (legacy non-GKI layout).
- Partition sizes:
  - `boot` = 134,217,728 B (128 MiB)
  - `dtbo` = 33,554,432 B (32 MiB)
  - `cust` = 1,073,741,824 B
  - `super` = 9,126,805,504 B
  - `vbmeta` = 131,072 B, `vbmeta_system` = 131,072 B
- `devinfo` magic `ANDROID-BOOT!`, `is_unlocked = 0x21`, `is_unlock_critical = 0`.
- **`misc` partition is entirely zeros** (no BCB / no "boot to fastboot" command latched).
- Kernel boot cmdline observed in recovery includes:
  `androidboot.verifiedbootstate=orange`, `androidboot.vbmeta.device_state=unlocked`,
  **`androidboot.veritymode=enforcing`**, `androidboot.fstab_suffix=default`,
  `androidboot.bootdevice=1d84000.ufshc`, `androidboot.selinux=permissive`.
- vbmeta on device: `Algorithm: NONE`, **`Flags: 3`**, `Descriptors: (none)`
  (3 = disable-verity + disable-verification).

Base ROM originally on phone: MIUI 14 `V14.0.1.0.TKFINXM` (Android 13).
Host tools available: `lpmake`, `lpunpack`, `lpdump`, `mkbootimg`, `unpack_bootimg`, `avbtool`,
`simg2img`, `img2simg`, `debugfs` (no `sudo` — mounting host images is not possible; `debugfs` used).

---

## 4. What was built (all verified)

### 4.1 `super.img` — rebuilt, 9,126,805,504 B exactly

Built with `lpmake` using HOS4's geometry, single group `qti_dynamic_partitions`:
`system, system_ext, product, vendor, odm, mi_ext, my_product, my_region, my_manifest`.

Total content 8,580,521,984 B → slack 546,283,520 B. Fits.

**Verification:** every one of the 9 partitions was compared **byte-for-byte**
(sha256 of the region extracted from `super.img`) against its source image → **all 9 MATCH**.

- `super-optA.img` sha256 `bb3294e817f9f6c78bfdccb7431e45ae3508d13d3f6b551f9a22ad8951097aa1`
- All 9 logical partitions are **ext4** (no EROFS — the 4.14 kernel has no EROFS support).
- `lpdump` parses it correctly; metadata v10.0, 2 slots.

### 4.2 `boot.img` — HOS4 kernel + patched ramdisk

- Kernel sha256 `041cd9fd150897b227bb232b669e91374bca5e8d03909c99f9af3a33e6b0d06a`
  — **identical to HOS4's kernel**.
- Header params reproduced from HOS4 (header v2, pagesize 4096, kernel_offset 0x8000,
  ramdisk_offset 0x1000000, tags_offset 0x100, dtb_offset 0x1f00000, `os_version 11.0.0` /
  `os_patch_level 2023-01`, cmdline byte-identical incl. `androidboot.selinux=permissive`).
- **Only change: 3 extra lines appended to `fstab.default`** for `my_product`, `my_region`,
  `my_manifest` (ColorOS needs them; HOS4's fstab has none). All other fstab lines are
  byte-identical to HOS4's, **including the `avb=...` flags**.
- Boot images produced:
  - v1 `boot-optA.img` — 23,011,328 B (unpadded)
  - v2 `boot-optA2-padded.img` — 134,217,728 B (a **broken** intermediate; its patched fstab
    lines were collapsed to 4 fields — see §6)
  - v3 `boot-v3-padded.img` — 134,217,728 B, sha256
    `92af4154b768aefc80b05f7fa34863126dfc36a9119d50458ab9fa9d2949fc3b`
- `fstab.default` logical mounts in v3 (5-field format, correct):
  ```
  system      /system      ext4  ro,barrier=1,discard  wait,avb=vbmeta_system,logical,first_stage_mount,avb_keys=...
  system_ext  /system_ext  ext4  ro,barrier=1,discard  wait,avb=vbmeta_system,logical,first_stage_mount
  product     /product     ext4  ro,barrier=1,discard  wait,avb=vbmeta_system,logical,first_stage_mount
  vendor      /vendor      ext4  ro,barrier=1,discard  wait,avb,logical,first_stage_mount
  odm         /odm         ext4  ro,barrier=1,discard  wait,avb,logical,first_stage_mount
  my_product  /my_product  ext4  ro,barrier=1,discard  wait,logical,first_stage_mount,nofail
  my_region   /my_region   ext4  ro,barrier=1,discard  wait,logical,first_stage_mount,nofail
  my_manifest /my_manifest ext4  ro,barrier=1,discard  wait,logical,first_stage_mount,nofail
  ```

### 4.3 Installer — mirrors HOS4's `META-INF` exactly

`update-binary` (Xiaomi.eu updater, 1,207,256 B), `metadata`, `metadata.pb`, `otacert` are
**byte-identical to HOS4's originals** (sha256 verified against the HOS4 zip).

Earlier failure (now fixed): first attempt shipped `update-binary` **without** `metadata` /
`metadata.pb` / `otacert`, and OrangeFox aborted with
`Xiaomi.eu Updater ... 1 parse errors / Updater process ended with ERROR: 1`.
Adding the missing files fixed the **installer** (subsequent flashes ran and wrote data).

---

## 5. Symptom (the open problem)

After flashing, the owner rebooted to system. Result, reproducibly:

> **The phone does not show any boot animation. It reboots and lands directly in fastboot.**

This happens both with the ported `boot.img` and (per the owner) after retrying.

---

## 6. Bugs already found and fixed

1. **Installer missing `metadata`/`metadata.pb`/`otacert`** → `ERROR: 1`, nothing written.
   *Fixed* — installer now writes all partitions (verified: device `dtbo` and `boot` content
   matched the intended images byte-for-byte after flashing).
2. **fstab field collapse (v2 only).** In one intermediate build the fstab lines were emitted as
   **4 whitespace fields** instead of **5**, merging field 4 (mount options) with field 5
   (`fs_mgr_flags`). That would demote `logical,first_stage_mount` from flags to plain options and
   prevent first-stage mounting of `/system`. Detected by field-count audit:
   v1 = 5 fields ✅, v2 = 4 fields ❌, v3 = 5 fields ✅.
   **v3 fixes this.**
3. **Unpadded boot image.** v1 was 23 MB written into a 128 MiB partition, leaving ~105 MB of the
   previous boot image's tail in place. v3 is padded with `truncate -s 134217728`.

---

## 7. Evidence that the flash itself is fine

Collected in recovery **after** the failed boot attempts:

- Device `boot` prefix (first 23,011,328 B) sha256 == my `boot-v1` sha256 exactly
  → the boot image was written correctly.
- Device `dtbo` sha256 == HOS4's `dtbo` sha256 exactly → written correctly.
- Device `super` **first 512 KB == my `super-optA.img` first 512 KB** (byte-identical)
  → LP metadata/geometry written correctly.
- `lpdump` on device `super` lists all 9 expected partitions.
- All 9 mapped partitions **mount successfully read-only** in recovery.
  ```
  OK   system
  OK   system_ext
  OK   product
  OK   vendor
  OK   odm
  OK   mi_ext
  OK   my_product
  OK   my_region
  OK   my_manifest
  ```
  No ext4 errors in `dmesg`.
- `dmesg` contains genuine **userspace init** lines from a boot attempt, e.g.
  `init: Control message: Could not find 'android.hardware.keymaster@4.0::IKeymasterDevice/default'
   for ctl.interface_start from pid: 544 (/system/bin/hwservicemanager)`
  → this indicates the **kernel did boot and `/system/bin/init` started** at some point
  (pid 544 = `hwservicemanager`), i.e. the failure is in **userspace HAL bring-up**, not in the
  bootloader rejecting the image.
  *(Caveat: it is not 100% certain whether those lines came from the failed ColorOS attempt or from
  a previous HOS4/MIUI boot; timestamps place them well before the current recovery uptime.)*
- `misc` = all zeros (no latched reboot-to-fastboot command).
- `pstore` / `console-ramoops` / `/proc/last_kmsg` are **empty** — no kernel panic captured.

---

## 8. Environment friction (not bugs, but relevant)

- USB is unreliable: device drops and re-enumerates (`2717:ff68`, `error -71`) during long
  transfers. Mitigations in use: `adb kill-server && adb start-server`, and a chunked push script
  (`tools/agents/push-chunks.sh`) that splits a large zip into 300 MB chunks and verifies sha256
  per chunk, retrying on drop. This worked (reassembled zip hash matched host).
- Host `/tmp` is tmpfs and frequently full (large artifacts from other agents). Large files are
  staged on an external volume `/run/media/starlight/Data Storage/` which is also nearly full
  (~2–5 GB free). Hardlinks are used inside that volume to avoid duplicating the 8.5 GB super.

---

## 9. Hypotheses for the fastboot fall-through (ranked)

1. **VINTF / HAL version incompatibility.**
   ColorOS 17 userspace (SDK 37) expects Android 17 HAL interfaces; HOS4's vendor is
   **Android 13 / SDK 30** and declares **72 `<hal>` entries** in
   `/vendor/etc/vintf/manifest.xml`. HOS4 itself boots because HOS4's `system` is built to match
   its own vendor, but ColorOS's `system` is not. A `VINTF` / `checkvintf` failure or a required
   HAL missing (e.g. `keymaster`, `gatekeeper`) can abort init very early. The observed
   `keymaster@4.0` "could not find" message supports this.
2. **`androidboot.veritymode=enforcing` + dm-verity.**
   Boot cmdline shows `veritymode=enforcing` even though `vbmeta` reports `Flags: 3`.
   If the bootloader still activates dm-verity for `system`/`vendor`, our unsigned ColorOS images
   would fail verification and the device may fall through to fastboot. Lower confidence, because
   `Flags: 3` should disable verification, and HOS4's fstab (kept as-is) carries the same `avb=`
   flags HOS4 uses successfully.
3. **`fstab` `avb=` flags should be removed for our rebuilt partitions.**
   HOS4's fstab has `avb=vbmeta_system` on `system`/`system_ext`/`product` and `avb` on
   `vendor`/`odm`. Those descriptors do not exist for our images. Both approaches were tried in
   different iterations (keep vs strip); **v3 keeps them (HOS4-identical)** and has not yet been
   booted by the owner.
4. **SELinux xattr / file-context loss in the rebuilt ext4 partitions.**
   Affects userspace, not the bootloader, so it would not normally cause an immediate
   fastboot fall-through — deprioritised. (`security.selinux` xattrs *were* verified present on the
   ColorOS images, e.g. `u:object_r:init_exec:s0` on `/init`, so this is likely fine.)
5. **Kernel-level incompatibility** between the HOS4 `4.14.357-reforge` kernel and ColorOS 17
   userspace. Deprioritised because HOS4 boots that same kernel successfully with *its* system.

---

## 10. Control experiment NOT yet run (important)

I have HOS4's **pristine, byte-exact `boot.img`** on the device
(`/data/hos4boot.img`, sha256 `e1e4577ece96e25605a7df85b4166fc1aa0c194ff0466b8c8dc51db1d65b7f81`)
and I wrote it into the `boot` partition (verified hash matches after write).

**But the owner has not rebooted with it since.** Running this control separates the two remaining
possibilities:

- If **HOS4-pristine-boot + ColorOS-super → still fastboot**, then the device state or the
  ColorOS super is the problem (device layer is exonerated).
- If **HOS4-pristine-boot + HOS4-super → boots**, then the ColorOS super/userspace is confirmed as
  the incompatibility, and the fix is a userspace/VINTF-level one, not a boot-image one.

Note: HOS4's original `super.img` (9,126,805,504 B, sha256
`648d59cfe499a5a5f3d7f983b8bb72615b8377c1209d0ac6e63605879ddef080`) is available on the host at
`/home/starlight/Projects/Starlight Ports/roms/coloros/merged/optA/super.img`
→ flashing that + HOS4's boot is the **known-good reference boot** on this device right now.

---

## 11. Files / locations

Host (repo): `/home/starlight/Projects/Starlight Ports/`
- `PROJECT.md`, `roms/coloros/manifest.yaml`, `roms/coloros/logs/2026-10-23-candidate-c-build.md`
- `tools/image/unpack-boot.py` (boot header parse/extract)
- `tools/agents/push-chunks.sh` (resilient chunked adb push)
- `tools/analysis/fit-check.py` (geometry fit calculator)

Work volume: `/run/media/starlight/Data Storage/cos17-work/optA/`
- `super-optA.img` — the built ColorOS/HOS4 super (9,126,805,504 B)
- `boot-v3-padded.img` — current best boot image
- `boot-optA.img` — v1 (what the owner actually flashed in `all.zip`)
- `hos4/boot.img` — HOS4 pristine boot (control)
- `ColorOS17-OptionA-sweetin.zip` — the zip corresponding to `all.zip` (3.87 GB)

Reference (READ-ONLY, do not modify, do not flash): HOS4 zip at
`/run/media/starlight/TINY11 2311/Hyper os 4/HOS4.0.0.9_CN_Sweet_A17-v1(HotFix).zip`

---

## 12. What is being asked of the reviewer

1. Is hypothesis **#1 (VINTF / SDK 30 vendor + SDK 37 system mismatch)** the correct top suspect for
   an **immediate fastboot fall-through** (no bootlogo, no animation)? What is the minimal,
   highest-signal way to confirm it from recovery (without a working boot)?
2. Given `androidboot.veritymode=enforcing` coexisting with vbmeta `Flags: 3`, could dm-verity still
   be the cause? If so, what exactly must change (vbmeta content, `--disable-verity` at flash time,
   fstab, or `avb=` removal)?
3. Is combining **HOS4's Android-13 vendor with a ColorOS-17 `system`** fundamentally unworkable, or
   is it the standard technique (the porting manual in `/home/starlight/Downloads/
   coloros_rom_porting_manual_for_sweet_sweetin.md` describes exactly this "BASE vendor + PORT
   system" method)? If workable, what is the usual missing piece?
4. Recommended **next concrete step** and, if possible, a way to obtain a **kernel/userspace log**
   for an image that never reaches a state where `adb` is available.
