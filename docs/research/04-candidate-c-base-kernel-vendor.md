# Report — Candidate C prep: extract and verify base-kernel boot + base vendor inputs

- Task: TASK-20261023T191200Z-candidate-c-prep-extract-and-verify-base-kernel
- Agent: mercury (claimed)
- Date: 2026-10-23
- Device: sweetin (M2101K6I) — read-only session, no flash, no fastboot (per task rules)

## 1. Base images staged under `roms/coloros/merged/base/` (sha256 recorded)

| Image | Size (bytes) | SHA-256 |
|---|---|---|
| boot.img | 134,217,728 | `2316fbd3aa0bede52ccbcaf3c65f05e5268e5a872bacfdd35f0d6581c9b22175` |
| vendor.img | 1,387,966,464 | `48439d877a78b74d179af5d9ab9bb1843e8e4613c8d430c5ffe92ba1804e274c` |
| dtbo.img | 33,554,432 | `2b8ab2e4f922a3b35d0a1276c5653f0fa1c6cfc578d62656d46c20e6f6efab7c` |
| mi_ext.img | 282,624 | `40f193b590bdc4ee0b2c6fe4a377f1da8b270d03c419174e09784ad02c1ecaaf` |
| vbmeta.img | 8,192 | `15ea929702d741be60e5872234cb05c8ceb4211b989d5e338eaa9893601296cf` |
| vbmeta_system.img | 4,096 | `a9bb628923760fd2147b88d5d9ed3ea36f66bd3215713135bb2ab50a7f312c92` |

## 2. Boot kernel vermagic (from `boot.img`, header v2, gzip-compressed kernel)

Decompressed the gzip kernel from the boot image (18,156,599 B -> 25,722,880 B ARM64 Image).

- **Full vermagic string:** `4.14.190-perf-g019d15b3d168 SMP preempt mod_unload modversions aarch64`
- **Linux version line:** `Linux version 4.14.190-perf-g019d15b3d168 (builder@pangu-build-component-vendor-57549-9mvqs-bmgdd-gdkdh) (clang version 10.0.7 for Android NDK, GNU ld (binutils-2.27-bd24d23f) 2.27.0.20170315) #1 SMP PREEMPT Mon Mar 27 07:20:51 UTC 2023`
- **Result:** matches the expected Candidate C base kernel (`4.14.190-perf-g019d15b3d168`). ✅

## 3. Vendor modules vermagic check (all 37)

`vendor.img` is **ext4** (volume name "vendor", extents). Modules live flat in `/lib/modules/` (37 `.ko`, none compressed).

- Dump each `.ko` via `debugfs -R "dump ..."`, then scanned for vermagic needle `4.14.190-perf-g019d15b3d168`.
- **matching = 37, mismatch = 0, dump-fail = 0.**
- Module list (37): audio_adsp_loader, audio_apr, audio_aw882xx, audio_bolero_cdc, audio_hdmi, audio_machine_talos, audio_mbhc, audio_native, audio_pinctrl_lpi, audio_pinctrl_wcd, audio_platform, audio_q6, audio_q6_notifier, audio_q6_pdr, audio_rx_macro, audio_snd_event, audio_stub, audio_swr_ctrl, audio_swr, audio_tx_macro, audio_usf, audio_va_macro, audio_wcd934x, audio_wcd937x, audio_wcd937x_slave, audio_wcd9xxx, audio_wcd_core, audio_wcd_spi, audio_wglink, audio_wsa881x, audio_wsa_macro, exfat, fpc1540, mpq-adapter, mpq-dmx-hw-plugin, qca_cld3_wlan, rdbg.
- **Result:** all 37 modules match the base kernel vermagic. ✅

## 4. Inputs ready vs missing for the Candidate C build

### Ready ✅
- Base MIUI `boot.img` — verified base kernel (4.14.190-perf) + matching modules.
- Base MIUI `vendor.img` — verified ext4, 37/37 modules vermagic-match.
- `dtbo.img`, `vbmeta.img`, `vbmeta_system.img`, `mi_ext.img` — staged, hashes recorded.

### Missing / need decisions ⚠️
1. **odm — NOT staged.** Base ROM is an OTA payload (`base/108a920669ac416ea67ea492150575d9.zip` → `payload.bin`), so no separate `odm.img` exists yet. Current ColorOS `super` contains an `odm` logical partition (16 MB). Candidate C must decide: base MIUI odm (SDK 30, matched to base vendor) vs ColorOS odm. Recommend base odm for device-layer consistency; requires payload extraction.
2. **Recovery installer — absent.** `recovery_zip_ready: false` in `manifest.yaml`. The packaged `ColorOS17.0.0-sweetin-20261023.zip` holds only images + `flash.sh`; there is **no `META-INF/com/google/android/update-binary` / `updater-script`**. `tools/build/` is empty (no recovery-zip-template yet). Needed to deliver a sideload/recovery-flashable package (definition of done).
3. **Stale build artifacts.** `build/super.img` / `build/super.raw` are the previous Candidate-B super. Its `vendor` partition is NOT the staged base vendor (different size; base=1,387,966,464 B vs super vendor extent=1,361,305,600 B). Must be rebuilt for C with base vendor (and base odm, per #1).
4. **mi_ext.img** — staged from base, but ColorOS uses `my_product/my_region/my_manifest` instead. Confirm whether `mi_ext` should be carried at all in the C super.
5. **cust** — no `cust` partition in the super table; not needed.

## 5. Constraints honored
- Read-only toward device: no flashing, no fastboot, no `/data` changes.
- Writes only under `roms/coloros/merged/` (sha256 record + `extracted/modules-check/`) and this `agents/results/` dir.
