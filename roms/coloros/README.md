# ColorOS 17 Port — Redmi Note 10 Pro Max (sweetin)

> **Live-ROM resource collection:** [`coloros17-sweet-17.0.0.181-live/`](coloros17-sweet-17.0.0.181-live/) is a **5.4 GB reference build** pulled from the running device (`CPH2573_17.0.0.181(EX01)`, OnePlus 12-family ColorOS 17 on Xiaomi sweet vendor). It contains the vendor/boot chain, framework jars, OPLUS/Google apps, configs, permissions, VINTF, SELinux, integrity stack, OTA system, cutout/Dynamic-Island, perf tuning, and donor-ABI analysis. Use it as the "what a working port ships" reference.

> **Current goal and constraints:** See the canonical `PROJECT.md` at the repository root. Work is **recovery/sideload only**; do not use fastboot. HOS4 is a working `sweetin` reference and must not be flashed.
>
> **Deliverable:** `build/ColorOS17-CandidateC-sweetin-recovery.zip` — a recovery-native package (real `update-binary` + `updater-script`) that installs through OrangeFox "Install ZIP" or `adb sideload`. No fastboot, no data wipe. It is already staged on the device at `/data/` and `/sdcard1/Download/`.
>
> **Do not flash `build/ColorOS17.0.0-sweetin-20261023.zip`** — its `flash.sh` calls `fastboot flash` and `fastboot -w`. It is retained only as a build reference.

**Status:** Candidate C package built and staged; **X9U ColorOS 17 DSU boot verified on 2026-10-30 but unstable**. No reboot since the successful DSU boot; the DSU one-shot is consumed.
**Package:** `build/ColorOS17-CandidateC-sweetin-recovery.zip` (3.67 GB, sha256 `37c899fc…93cb7`)
**Build log:** `logs/2026-10-23-candidate-c-build.md`
**Boot report:** `logs/2026-10-30-x9u-dsu-boot-success.md`

| Field | Value |
|-------|-------|
| Target ROM | ColorOS 17.0.0 (OPPO/OnePlus PMA120, `ossi`) |
| Target Android | 17 / API 37 |
| Target build | `CP2A.260605.016` |
| Target security patch | 2026-09-01 |
| Source OTA | `base/108a920669ac416ea67ea492150575d9.zip` (A/B payload OTA, 10.5 GB) |
| Base firmware | MIUI 14 `V14.0.1.0.TKFINXM` (sweetin, Android 13 / API 33) |
| Kernel | Base sweetin `4.14.190-perf-g019d15b3d168` retained |
| Dynamic group | `qti_dynamic_partitions`, max 9,122,611,200 B |

## Current DSU status (2026-10-30)

The OPPO X9U ColorOS 17 DSU boots on `sweetin` with the stock sweet vendor and
the Vortex 4.14 kernel. ColorOS Setup completed and a KernelSU root shell is
available over Termux SSH. This is an unstable baseline, not a release:

- WiFi and the pre-Setup GPU/QSPM watchdog are resolved.
- DSU `/data` is 99% full (~30 MB free); stream logs to the host.
- `mi_ric_run` and `vendor.atfwd` crash loops were runtime-stopped only.
- `com.qti.phone`, the default OPPO camera, and NFC still fail.
- No reboot was performed after boot; the DSU one-shot is consumed.

Do not reboot without explicit approval. See
`logs/2026-10-30-x9u-dsu-boot-success.md` and `fixes/x9u-dsu-bringup/`.

## Why this port is a rebuild, not a file copy

- The sweetin 4.14 kernel has **no EROFS support**; every target image that was
  EROFS was converted to ext4 with `tools/image/erofs-to-ext4.sh`.
- Target `vendor`, `vendor_dlkm`, `system_dlkm`, `boot`, `init_boot`,
  `vendor_boot`, and firmware images are for `canoe`/SM8850 and a 6.12 kernel;
  they were dropped. Base sweetin vendor/boot/dtbo are retained.
- Target `my_stock` (4.7 GB), camera model blobs, `my_bigball`, `my_heytap`,
  `my_carrier`, and `my_engineering` were excluded.
- Target `odm` was trimmed to `build.prop`, `framework`, `overlay`, and
  `vendor` (16 MB instead of 4.3 GB).
- Target VINTF device/7 matrices were replaced with minimal matrices; the base
  vendor manifest and kernel target-level were raised 5 → 7. The base
  vendor device compatibility matrix was also reduced to an empty matrix
  because it required HIDL system HALs that Android 17 no longer provides.
- Base vendor and boot-ramdisk fstab were rewritten for ext4 and the target
  `my_product` / `my_region` / `my_manifest` mounts. AVB flags and MIUI
  `mi_ext` overlays were removed.
- New unsigned vbmeta images use AVB flags=3 (verity and verification
  disabled); the boot cmdline adds `androidboot.selinux=permissive`.

## Built partitions

| Partition | Size (bytes) | Source |
|-----------|--------------|--------|
| system | 1,887,436,800 | ColorOS 17 (ext4, VINTF patched) |
| system_ext | 1,992,294,400 | ColorOS 17 (ext4) |
| product | 188,502,016 | ColorOS 17 (ext4) |
| vendor | 1,361,305,600 | MIUI 14 base (fstab/manifest/matrix patched) |
| odm | 16,777,216 | ColorOS 17 minimal ODM |
| my_product | 2,621,440,000 | ColorOS 17 (ext4) |
| my_region | 22,474,752 | ColorOS 17 (ext4) |
| my_manifest | 1,941,504 | ColorOS 17 (ext4) |

`super.img` is an Android sparse image (logical size 9,122,611,200 B, 6.4 GB on
disk). `boot.img` is the base boot image repacked with the patched ramdisk.
`dtbo.img` is unchanged base. `vbmeta*.img` are unsigned disabled-AVB images.

## Verification performed

- Every rebuilt ext4 image passes `e2fsck -fn`.
- `super.img` metadata parses; every partition extent is correct.
- Extracted vendor from `super.img` passes `e2fsck` and contains the emptied
  vendor device compatibility matrix.
- The `system` partition extracted back out of `super.img` has the same SHA-256
  as the built `system.img`, passes `e2fsck`, and contains the patched minimal
  VINTF matrix.
- `boot.img` was unpacked again: header v2, gzip ramdisk, the new fstab, and
  the `androidboot.selinux=permissive` cmdline are present.
- **Not verified:** booting, setup wizard, calls/data, Wi-Fi/BT, audio,
  camera, fingerprint, sensors, SELinux policy load, or any HAL behaviour.

## Build pipeline (repeatable outline)

```bash
# 1. Extract target payload (A/B OTA)
payload-dumper-go -o merged/extracted -p system,system_ext,product,odm,my_product,my_region,my_manifest \
  base/108a920669ac416ea67ea492150575d9.zip

# 2. Convert EROFS -> ext4 (erofsfuse + mke2fs -d; preserves labels/uid/gid)
PATH=/tmp/erofs/bin:$PATH tools/image/erofs-to-ext4.sh merged/extracted/system.img build/system.img 1800M

# 3. Patch VINTF/fstab/boot, build sparse super
lpmake -S --metadata-size 65536 --super-name super --metadata-slots 2 \
  --device super:9122611200 --group qti_dynamic_partitions:9122611200 \
  --partition system:readonly:<size>:qti_dynamic_partitions -i system=build/system.img \
  ... --output build/super.img

# 4. Package boot/dtbo/super/vbmeta + flash.sh
```

Actual sizes and the full patch list are recorded in `manifest.yaml`. The
target OTA is kept under `base/` for now (it belongs in `target/` by repo
convention) and is covered by `.gitignore`; it is 10.5 GB and must not be
committed.

## Known risks

This is a **technical preview**, not a daily driver. The Android 17 system,
Android 13 vendor, and 4.14 kernel leave large VINTF/HAL/SELinux gaps. Expect
camera, audio, fingerprint, Wi-Fi/BT, sensors, keymaster, and OPPO services to
fail until device logs are available. On the other porter's port, IMS/VoLTE
registration and incoming calls are verified with the `ims-radio-hidl` v1.4
module; this DSU has also validated v1.4 live with two zygote64 processes, and
outgoing-call/SMS-over-IMS tests are still pending. v1.4 selects the zygote
that parented `com.qti.phone`; v1.3 added the Starlight KSU Next banner and a
recovery-flashable module installer. Settings → About device is rebranded
by `fixes/starlight-about-branding` with a 55-second animated Starlight banner,
GitHub HUD, wordmark, dancing girl, and a tappable `Developer: starlight` pill
that opens `https://github.com/starlightmii`; it is a runtime fabricated
overlay plus video bind and accessibility helper, and must be reapplied after a
reboot. There is no OTA support, no Play Integrity,
and no AVB chain of trust.
Keep the MIUI fastboot ROM for rollback.

## Next steps

1. Persistently disable or repair `mi_ric_run` and `vendor.atfwd`; the runtime
   stop does not survive a reboot.
2. Keep `ims-radio-hidl` v1.4 active (validated live on this DSU) and fix the
   `com.qti.phone` telephony-null failure.
3. Fix the default OPPO camera's missing `CameraAdapterUtils`, then re-test NFC.
4. Investigate `init.svc.traced` and the missing `perf2`/`cwb`/GNSS services.
5. Free or resize DSU userdata before more on-device work; keep captures on the host.
6. Reapply branding, AI-button, and AOD customization only after the baseline is stable.
7. Do not package or flash this DSU baseline as a release. Ask before any reboot.
