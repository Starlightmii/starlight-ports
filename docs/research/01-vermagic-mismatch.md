# Kernel vs Vendor-Module Vermagic Mismatch

**Task:** `TASK-20261023T180553Z-resolve-kernel-vs-vendor-module-vermagic-mismatc`
**Agent:** opencode
**Date:** 2026-10-24
**Scope:** Read-only; result written under `agents/results/`. No ROM or build files modified.

## Answer

### 1. Does sweetin load `vendor/lib/modules/*.ko` at runtime?

**Yes, the vendor layer is configured to load modules at runtime.** It is not a pure built-in kernel.

Evidence:

- `vendor/etc/init/hw/init.target.rc`:
  - `on early-init`: `/vendor/bin/modprobe -a -d /vendor/lib/modules ...` for the audio modules.
  - `on boot`: `insmod /vendor/lib/modules/qca_cld3_wlan.ko`.
- `vendor/etc/init/init.fpc1540_ko.rc`: `on post-fs: insmod /vendor/lib/modules/fpc1540.ko`.
- `vendor/etc/init/exfat.rc`: `on post-fs: insmod /vendor/lib/modules/exfat.ko`.
- Both vendor layers contain `/lib/modules/modules.load` with exactly the same 37 `.ko` names as the 37 files present.

Some drivers are built into the HOS4 kernel, so parts of the vendor module tree are redundant on that kernel:

| Config | Base MIUI kernel | HOS4 kernel |
|---|---|---|
| `CONFIG_MODULES` | `y` | `y` |
| `CONFIG_MODVERSIONS` | `y` | `y` |
| `CONFIG_MODULE_FORCE_LOAD` | not set | not set |
| `CONFIG_QCA_CLD_WLAN` | not set; WLAN supplied by `qca_cld3_wlan.ko` | `y`; WLAN built in |
| `CONFIG_EXFAT_FS` | not set; supplied by `exfat.ko` | `y`; exFAT built in |
| `CONFIG_FINGERPRINT_FPC_TEE` | not set | `y` |
| WCD934x/WCD937x audio codec | not built in; vendor modules used | not built in; vendor modules used |

The important consequence: on the HOS4 kernel, WLAN, exFAT, and likely FPC are covered by built-ins, but the **audio modules still depend on runtime loading**.

### 2. Exact vermagic of the flashed boot kernel

The flashed boot image (`device-boot.img`, SHA-256 `0952a5b2563434295cc752f5bd646267f60ebaf344daed566f57dd9fcebe61eb`) uses the HOS4 kernel with a modified ramdisk.

```text
Linux version 4.14.357-reforge-ga85af24ae62e-dirty
(Manipulator@LineageOS) ... #1 SMP PREEMPT Sun Aug 30 09:23:43 WIB 2026

vermagic: 4.14.357-reforge-ga85af24ae62e-dirty SMP preempt mod_unload modversions aarch64
```

The uncompressed kernel SHA-256 is `041cd9fd150897b227bb232b669e91374bca5e8d03909c99f9af3a33e6b0d06a`; it is byte-identical to the HOS4 boot kernel.

The base MIUI kernel in `roms/coloros/merged/base/boot.img` is:

```text
Linux version 4.14.190-perf-g019d15b3d168
vermagic: 4.14.190-perf-g019d15b3d168 SMP preempt mod_unload modversions aarch64
```

### 3. Exact vermagic of every `.ko`

Both vendor layers contain the same **37** module names. In each layer, **all 37 files have the same vermagic**; there are no exceptions.

| Layer | `.ko` count | Unique vermagic |
|---|---:|---|
| Base MIUI `V14.0.1.0.TKFINXM` | 37 | `4.14.190-perf-g019d15b3d168 SMP preempt mod_unload modversions aarch64` |
| HOS4 `V14.0.9.0.TKFMIXM` | 37 | `4.14.190-perf-g6d6db67fd446 SMP preempt mod_unload modversions aarch64` |
| Flashed boot kernel | — | `4.14.357-reforge-ga85af24ae62e-dirty SMP preempt mod_unload modversions aarch64` |

The 37 module names:

```text
audio_adsp_loader.ko  audio_apr.ko  audio_aw882xx.ko  audio_bolero_cdc.ko
audio_hdmi.ko  audio_machine_talos.ko  audio_mbhc.ko  audio_native.ko
audio_pinctrl_lpi.ko  audio_pinctrl_wcd.ko  audio_platform.ko  audio_q6.ko
audio_q6_notifier.ko  audio_q6_pdr.ko  audio_rx_macro.ko  audio_snd_event.ko
audio_stub.ko  audio_swr.ko  audio_swr_ctrl.ko  audio_tx_macro.ko
audio_usf.ko  audio_va_macro.ko  audio_wcd934x.ko  audio_wcd937x.ko
audio_wcd937x_slave.ko  audio_wcd9xxx.ko  audio_wcd_core.ko  audio_wcd_spi.ko
audio_wglink.ko  audio_wsa881x.ko  audio_wsa_macro.ko  exfat.ko
fpc1540.ko  mpq-adapter.ko  mpq-dmx-hw-plugin.ko  qca_cld3_wlan.ko  rdbg.ko
```

Per-file sizes, hashes, and vermagic for all 74 rows are in `modules.tsv`.

Key hash evidence that the two layers are different builds, not the same files renamed:

```text
base qca_cld3_wlan.ko  9d1aa937f2a2deed89576ee4ba73e8ca0b726a8c940c2c3f949e926c41f7dae7
HOS4 qca_cld3_wlan.ko  da065c4ca25cff1c4774144967e15b0da9bd3e10e27782f7673b36e1d3b0e8fe
base audio_platform.ko 8065158ebf2ad72bdffdc0f33bebf20ce7ace9d82d51bef76fa57e35e27c391f
HOS4 audio_platform.ko c251c5115fb9676c57f528b4dcb00993eade4730c0bad1d958acb249d31d24ed
```

### 4. Which partition supplies loadable modules?

**`vendor`**, at `/vendor/lib/modules`. There is no `vendor_dlkm` or `system_dlkm` partition in either layout.

- HOS4 super: 6 logical partitions (`mi_ext`, `odm`, `product`, `system`, `system_ext`, `vendor`).
- ColorOS build: 8 logical partitions (`system`, `system_ext`, `product`, `vendor`, `odm`, `my_product`, `my_region`, `my_manifest`).
- `vendor.img` contains `/lib/modules` with all 37 `.ko` files plus `modules.load`, `modules.dep`, `modules.alias`, and `modules.softdep`.
- `fstab.default` mounts the logical `vendor` partition at `/vendor`; the init scripts load from `/vendor/lib/modules`.

## What this means for the boot

- The current test boot uses the **HOS4 4.14.357 kernel**. Every module in both the base and HOS4 vendor layers was built for a **4.14.190** kernel, with a different build ID. None can pass the normal vermagic check.
- `CONFIG_MODVERSIONS=y` makes a vermagic-only workaround insufficient: symbol CRCs must also match. `CONFIG_MODULE_FORCE_LOAD` is not enabled, so force-loading is not a supported path either.
- This is **not proven to be the boot blocker**. The HOS4 kernel has WLAN, exFAT, and FPC support built in, so those modules do not need to bind. The audio codec drivers are not built in, so audio will likely fail if those modules are rejected.
- The mismatch is therefore best treated as a **hardware-functionality bug** until a boot log shows a module load failure is fatal.

## Recommended minimum change

Do **not** patch the vermagic string or force-load the modules.

To make the module tree bind to the flashed HOS4 kernel:

1. **Rebuild the 37 vendor modules against the exact HOS4 kernel source/config** (`4.14.357-reforge-ga85af24ae62e-dirty`) and replace `/vendor/lib/modules`. This is the minimum correct fix if Candidate B must keep the HOS4 kernel and HOS4 vendor.
2. If using the **base vendor layer**, the matching pair already exists: flash/use the base `4.14.190-perf-g019d15b3d168` kernel. That restores module binding but gives up whatever HOS4 kernel changes the port needs.
3. For the first Candidate B boot, proceed without module binding. HOS4's built-in WLAN/exFAT/FPC cover the critical boot path; collect `dmesg` and check for `version magic`, `disagrees`, `invalid module`, and `Failed to load module` before spending time rebuilding audio modules.

There is no prebuilt HOS4 kernel in the local artifacts whose vermagic matches the HOS4 vendor modules (`g6d6db67fd446`). The HOS4 boot kernel is `4.14.357`, so HOS4's own vendor modules are also mismatched.

## Evidence files

- `modules.tsv` — all 37 modules, both layers, sizes, exact vermagic, SHA-256.
- `kernel-config.txt` — relevant embedded config for base and HOS4 kernels.
- `roms/coloros/merged/base/vendor.img` — base vendor layer.
- `/run/media/starlight/Data Storage/cos17-work/hos4-vendor.img` — HOS4 vendor layer extracted from the HOS4 super at sectors 14051328..17631304.
- `/run/media/starlight/Data Storage/cos17-work/device-boot.img` — flashed boot image.
- `/run/media/starlight/Data Storage/cos17-work/hos4ref/images/boot.img` — HOS4 reference boot image.
- `/run/media/starlight/Data Storage/cos17-work/base-vendor-etc/etc/init/hw/init.target.rc` — base module load commands.
- `/run/media/starlight/Data Storage/cos17-work/hos4-vendor-etc/etc/init/hw/init.target.rc` — HOS4 module load commands.

## Verification commands used

```bash
modinfo -F vermagic <file>.ko
zcat kernel | strings | rg 'Linux version|SMP preempt mod_unload'
# embedded config: locate IKCFG_ST, zlib.decompress(data[i+8:], 16+MAX_WBITS)
debugfs -R 'cat /lib/modules/modules.load' vendor.img
debugfs -R 'cat /etc/init/hw/init.target.rc' vendor.img
lpdump super-head.img
```

Runtime load success was **not** observed directly: the device was not connected, so there is no `lsmod`/`dmesg` from a booted system. The conclusion about intended runtime loading is from ROM configuration, not a live boot.
