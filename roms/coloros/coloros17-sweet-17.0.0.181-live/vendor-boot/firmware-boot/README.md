# Firmware / Boot Chain (fw, vbmeta, aboot/xbl, tz, hyp, modem, dsp, recovery, …)

> Collected from the live build `CPH2573_17.0.0.181(EX01)`. These are the **boot-time
> partitions below/around boot.img** — the firmware + bootloader + security chain that
> the device needs to boot. Together with `boot-img/`, `dtbo/`, and `vbmeta/` they form
> the complete device boot stack for porting.

## Collected (17 partitions)

| partition | what | size | file |
|-----------|------|------|------|
| `abl` | Android Bootloader (aboot) — runs after xbl, loads boot.img | 2M | `abl.img` |
| `xbl` | eXtensible Bootloader (first-stage, Qualcomm) | 7M | `xbl.img` |
| `xbl_config` | xbl configuration | 0.5M | `xbl_config.img` |
| `tz` | TrustZone OS | 4M | `tz.img` |
| `hyp` | Hypervisor | 8M | `hyp.img` |
| `aop` | Always-On Processor firmware | 0.5M | `aop.img` |
| `devcfg` | Device Config (firmware) | 0.25M | `devcfg.img` |
| `imagefv` | Image Firmware Volume | 2M | `imagefv.img` |
| `keymaster` | Keymaster TA | 1M | `keymaster.img` |
| `cmnlib` / `cmnlib64` | Common libraries TAs | 1M each | `cmnlib*.img` |
| `qupfw` | Qualcomm Platform Firmware | 0.13M | `qupfw.img` |
| `modem` | Modem firmware | **320M** | `modem.img` (LFS) |
| `dsp` | DSP firmware (adsp/cdsp) | 64M | `dsp.img` |
| `splash` | Boot splash/logo image | 32M | `splash.img` |
| `recovery` | Recovery image | **128M** | `recovery.img` (LFS) |
| `vbmeta_vendor` | AVB vbmeta for vendor | 0.13M | `vbmeta_vendor.img` |
| `vbmeta` / `vbmeta_system` | (already in `vbmeta/`) | — | — |

## Why these matter for porting
- **abl (aboot) + xbl**: the actual bootloader. The device's bootloader stays from the
  stock ROM, but knowing its version and that the boot chain works is essential.
- **tz / hyp / aop / keymaster / cmnlib**: the security + TEE chain (TrustZone, hypervisor,
  keymaster TA). These must match the bootloader/firmware.
- **modem**: the cellular firmware (baseband) — critical for calls/data/SMS.
- **dsp**: DSP firmware (audio/sensors/computer vision offload).
- **splash**: the boot splash logo.
- **recovery**: the recovery environment (OrangeFox/stock).
- **vbmeta_vendor**: AVB descriptor for the vendor partition.

## Reuse
For a port, the target runs its own bootloader (abl/xbl/tz/hyp) — you generally keep the
device's stock boot chain. But these give you the reference/correct blobs for matching
firmware versions, and the modem/dsp are essential if you ship a vendor that needs them.
