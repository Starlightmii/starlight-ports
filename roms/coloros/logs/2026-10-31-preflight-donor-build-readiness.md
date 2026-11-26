# 2026-10-31 — preflight: donor build file and space check

Status: **sources sufficient; storage conditional; no build started**
Device: Xiaomi Redmi Note 10 Pro Max (`sweetin`)
Current boot: stock COS17
Mode: read-only verification

## Verdict

The X9U donor **images are complete enough to build from**. The extracted donor
tree is not trustworthy, but every donor image mounted successfully and contains
nonzero APKs. Two conditions remain before a build:

1. **Do not use the v1 working vendor tree as-is.** It is missing 729 files that
   exist in the live stock sweet vendor, including DSP audio firmware, Bluetooth
   firmware, and firmware backups. Use the live stock `/vendor` as the complete
   source and apply the v1 property patches (telephony, density, NFC removal).
2. `/data` free space is tight for a full build with a 4 GB DSU userdata image.

## Donor images

All under `/data/media/0/DNA/DNA_DNA_PORT_ROM/` and all mounted read-only as
EROFS.

| Image | Mounted bytes | APKs | Zero-byte APKs |
|---|---:|---:|---:|
| system | 1,518,135,791 | 46 | 0 |
| system_ext | 1,669,991,562 | 135 | 0 |
| product | 167,687,092 | 34 | 0 |
| my_product | 2,100,247,688 | 64 | 0 |
| my_stock | 7,510,339,724 | 151 | 0 |
| my_region | 13,410,873 | 2 | 0 |
| my_manifest | 1,316,407 | 0 | 0 |
| my_heytap | 361 | 0 | 0 |
| my_carrier | 1,826 | 0 | 0 |
| my_engineering | 12,090 | 0 | 0 |
| my_bigball | 363 | 0 | 0 |
| odm | 5,756,547,081 | 1 | 0 |

- `my_product` contains `OplusCamera.apk` and reports
  `ro.oplus.product.series=Find_series`.
- Donor `odm/build.prop` reports `ro.vendor.oplus.market.name=PMA120`.
- Sample APKs in `my_stock` (`Browser.apk` 260 MB, `ADS.apk`, `SandboxRuntime.apk`)
  pass `unzip -t`.
- The extracted donor tree under `/data/DNA/DNA_DNA_PORT_ROM` is incomplete:
  many `my_stock` APKs are zero bytes. Do not use it.

## Sweet-compatible pieces

- **`vendor` source must change:** the v1 working vendor
  (`/data/DNA/DNA_DNA_WORKING_COS_17_SEP/vendor`, 1.84 GB, 3,221 files) is a
  subset of the live stock `/vendor` (1.8 GB, 3,949 files). The v1 tree is
  missing 729 stock vendor files:
  - 636 `firmware_mnt`
  - 71 `dsp` (ADSP/CDSP audio and sensor libraries)
  - 10 `bt_firmware`
  - 4 `lib64`, 4 `etc`, 2 `firmware`, 2 `bin`
  - 11 of the missing files are NFC; 718 are non-NFC.
  - v1 has only one unique file: `bin/install-recovery.sh`.
  - v1 build.prop carries the needed patches: `ro.telephony.default_network=9,9`,
    `ro.sf.lcd_density=480`, and NFC props removed.
  - Use live stock `/vendor` as the source and apply those v1 prop changes; do
    not flash/copy the live vendor directly without patching.
- `odm`: `/data/DNA/DNA_DNA_WORKING_COS_17_SEP/odm`, 8.28 MB, 109 files. The live
  stock `/odm` has 404 files; all 295 missing files are NFC-related. This means
  the v1 ODM is a complete NFC-removed ODM, not a damaged one.
- Configs: `/data/DNA/DNA_DNA_WORKING_COS_17_SEP/config` and the donor
  per-partition `config/` files; donor has fs_config/file_contexts for system,
  system_ext, product, odm, and every `my_*` partition.
- The 47 zero-byte files in the working vendor and 4 in the working ODM also
  exist as zero-byte files in the live stock vendor/ODM, so they are intentional
  placeholders, not extraction damage.

## Tools

Phone:

- `e2fsdroid`, `mke2fs`, `make_f2fs`, `mkfs.ext4`, `e2fsck`, `resize2fs`
- `fsck.erofs`, `dump.erofs`, `lpdump`, `unzip`
- Missing on phone: `zip`, `simg2img`, `lpmake`, `python3`

Host has `zip`, `python3`, `7z`, `simg2img`, `lpmake`, `e2fsdroid`, `mke2fs`.
Raw DSU images do not need `simg2img` or `lpmake`.

## Host-side feature files

Present:

- `My Collected data/MiuiCamera_6.8_Sweet_R1_By_mostafameesr.apk` — 190 MB
- `My Collected data/AOD_Fix_HOS4.zip` — 136 KB
- `My Collected data/FixVideos_X_Tg_Ig.zip` — 164 KB
- `My Collected data/Battery.apk` — 24 MB
- `My Collected data/LunarisDolby.apk` — 46 MB

These are on the host, not on the phone; they must be pushed when feature work
starts. They are not required for the base build.

## Space

- `/data` free: 4,531,764 × 4096 = **18.56 GB (17.29 GiB)**.
- Full donor content plus partition overhead: about 14.83 GB before userdata
  (this includes the `del-app` staging trees).
- With 4 GB userdata and 3% filesystem overhead: about **19.40 GB**.
- With 3 GB userdata: about **18.37 GB**.
- With 2 GB userdata: about **17.34 GB**.

So the full build with 4 GB userdata is about 0.84 GB short. A 3 GB DSU
userdata is only about 0.19 GB under the free-space line — too risky. A 2 GB
data image fits but leaves the DSU data partition very tight.

## `del-app` finding

`my_stock/del-app` is 2.303 GB and contains 33 APKs (Calculator2, Calendar,
Clock, FileManager, Music, etc.). `my_product/del-app` is 0.387 GB with 5 APKs.
This is a removal/staging directory, not the active app list.

Excluding both `del-app` trees removes **2.690 GB** of build payload. A 4 GB
userdata build then totals about **16.64 GB**, leaving about **1.92 GB**
headroom on the current 18.56 GB free.

Donor active apps remain: `my_stock/app` 59 APKs, `my_stock/priv-app` 57 APKs,
`my_product/app` 64 APKs, plus system/system_ext/product apps.

## Open decisions

1. Build without `del-app` and keep all sources (recommended for space), or
2. Delete the incomplete donor extracted tree (12.06 GB) and build with
   `del-app` included, or delete the old X9U DSU tree (13.11 GB) after checking
   it has no unique data.
3. Confirm the vendor source switch to live stock `/vendor` + v1 prop patches,
   instead of the incomplete v1 working vendor tree.

No deletion or build was performed during this preflight.
