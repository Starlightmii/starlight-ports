# Deep scan — additional live-ROM resources — 2026-11-30

## State
task: deep-scan-more-2026-11-30
status: done
last_verified: live device dd89fda1, build `CPH2573_17.0.0.181(EX01)`, `adb shell su -c` root;
  extracted 12 new trees into the collection and checked key files exist non-empty.
next_step: none (follow-ups listed at end)

## Why
Previous collection covered identity/props/selinux/vintf/framework trio/apps/overlays/
integrity/boot+vendor-HAL. The **per-partition `/etc` config trees** (audio, media,
camera tuning, sensors, GNSS, WiFi, NFC, Dolby, thermal, display calibration, RRO
default-permissions/sysconfig) were largely missing, as were the smaller partitions
(`/odm`, `/my_stock`, `/my_product`, `/product`) and the non-`hw` vendor libs.

## Collected (all pulled with `adb exec-out su -c 'tar cf - ...'`, no device writes)

| New dir | Live source | Files | Size | Why it matters for a port |
|---------|-------------|-------|------|---------------------------|
| `vendor-boot/vendor/etc/` | `/vendor/etc` (excl. `recovery.img`) | 372 | 36M | **Complete vendor config layer.** Audio policy + effects + mixer paths, media codecs/profiles, camera tuning, sensors, GNSS/izat/lowi, WiFi, NFC, Dolby, thermal, CNE/data/configstore, ACDB, display panel calibration, `ueventd.rc`, `usb_compositions.conf`, `powerhint.json`, permissions, vintf, selinux, seccomp, init. Replaces the previous 2-file `etc/` (extension only). |
| `odm/etc/` + `odm/{bin,lib,lib64,overlay}/` | `/odm` (whole, 8.8M partition) | 59 | 19M | Dolby DMS/DMS360/DAX HALs + codec2 shims (`odm/lib64`), **4 SKU build props** (`GLOBAL`, `INDIA-pro`, `INDIA-std`, `JAPAN`), `precompiled_sepolicy` (+ sha256 glue), odm vintf/init/selinux. ODM is the first prop source on this device. |
| `my_product/etc/` | `/my_product/etc` | 387 | 18M | OPLUS audio policy overrides (`audio_policy_configuration.xml`, `audio_policy_volumes.xml`, `virtual_audio_policy_configuration.xml`), camera LUTs (`camera/meishe_lut`), vibrator config, refresh-rate/VRR, SAR configs, WiFi product config, extension features, default-permissions, sysconfig. |
| `my_stock/etc/` | `/my_stock/etc` | 51 | 656K | power_profile, ThermalServiceConfig, Omoji, gamespace fallback, startup, sysconfig. |
| `system/etc/` | `/system/etc` (whole) | 443 | 26M | `audio_effects.xml`, `apns-conf.xml` (radio), `bluetooth/` (bt_stack/le_audio), full `permissions/`, full `sysconfig/`, `security/cacerts` + otacerts, `displayconfig/`, `libnfc-nci.conf`, `motion_predictor_*`, `storage_health*`, `aconfig`, `bpf_compat`, `vintf`, `selinux`, `init`. |
| `system_ext/etc/` | `/system_ext/etc` (excl. `recording-prompt`, `media/quickboot`) | 564 | 18M | OPLUS system_ext configs: display brightness/screen-effect, cameraserver proxy, connectivity/WiFi QoS, thermal/perf, obrain, horae, hdr_config, oplusfss, plus the **24 init rc** and **7 permissions / 4 sysconfig** that were missing from the earlier partial pull. |
| `product/etc/` | `/product/etc` (whole) | 73 | 700K | product permissions, sysconfig, security, vintf (qvirt), build.prop. |
| `framework/more/` | `/system/framework` (43 missing jars) | 43 | 15M | `telephony-common`, `ims-common`, `voip-common`, `framework-telecom`, `subsystem-framework`, `tcmclient`/`tcmiface`, `ifaamanager`, `framework-location`/`-nfc`/`-graphics`, `QPerformance`/`QXPerformance`/`UxPerformance`, `WfdCommon`, `ext`, `am`/`content`/`sm`/`svc`/…, `android.hardware.*` + `android.hidl.*` Java stubs. |
| `vendor-boot/vendor/lib64-key/` | `/vendor/lib64` (63 curated libs) | 63 | 40M | Display (`vendor.display.config@*`, gralloc, `libdisplay*`), sensors (`sensors.*`, `libsensor*`), GNSS (`libgnss`, `libgps.utils`), QMI/RIL (`libqmi*`, `libril*`), DRM, keymaster, vibrator, audio helpers, camera impl. Full 619-file list kept in `inventory/vendor_lib64_list.txt`. |
| `vendor-boot/vendor/dsp/` | `/vendor/dsp` | 71 | 24M | ADSP/CDSP audio DSP modules (`AlacDecoder`, `AudioSphere`, `Ldac`, `Heaac`, …) + CHRE modules. Audio decoding/offload depends on these. |
| `vendor-boot/vendor/lib-modules/` | `/vendor/lib/modules` | 5 | 28K | `mmc_test.ko` + module metadata (this build ships almost no external modules). |
| `kernel/` | `/proc/config.gz`, `/proc/cmdline`, `/proc/version`, `/sys/firmware/devicetree/base` | 10 | 228K | Kernel config (6140 lines), cmdline, DT model/compatible/qcom board+msm id. |
| `inventory/` | `ls` of lib/bin/app dirs | 8 | 124K | Full lists for `/vendor/lib64` (619), `/vendor/lib` (294), `/vendor/bin` (251), `/vendor/lib64/hw`, `/system/lib64` (938), `/system/lib` (46), `/system/{app,priv-app}` APKs, `/system_ext`+`/product` APKs. |

Collection total after this pass: **5.4G**.

## Checked — already present (no re-pull)
- `vendor-boot/vendor/init/` (62 rc) == `/vendor/etc/init` (now also in `etc/init`, identical).
- `vendor-boot/vendor/seccomp_policy/` (11) == live.
- `vendor-boot/vendor/selinux/`, `vendor-boot/vendor/vintf/` == live.
- `vendor-boot/vendor/hal-bin/` 32 == live `/vendor/bin/hw` 32.
- `config/sysconfig/system` (17) == `/system/etc/sysconfig` (17).
- `init/system-core` (73) == `/system/etc/init` (72 + hw).
- `permissions/system` (27) == `/system/etc/permissions` (27).
- `/vendor/etc/permissions`, `/vendor/etc/vintf`, `/vendor/etc/selinux`, `/vendor/etc/seccomp_policy` were already in `permissions/vendor`, `vintf/`, `selinux/`, `vendor-boot/vendor/seccomp_policy/`; now also in the full `etc/` tree.
- Firmware (`firmware_mnt/image` 385 live vs 406 collected) — already covered.
- `/vendor/etc/camera` == `vendor-boot/vendor/etc-camera` (kept both; full tree now canonical).

## Gaps not collected (and why)
- `/vendor/etc/recovery.img` — 128 MB recovery image; recovery already in `vendor-boot/firmware-boot/recovery.img`. Excluded from tar.
- `/system_ext/etc/recording-prompt/` — 136 PCM voice-prompt files (10 MB), not port-relevant. Excluded.
- `/system_ext/etc/media/quickboot/` — already collected at `media/quickboot` (193 files). Excluded to avoid duplication.
- Full `/vendor/lib64` (429 MB) and `/vendor/lib` (61 MB) — too large; full **lists** kept, 63 key 64-bit libs pulled. `lib-hw`/`lib64-hw`/`lib-deps-32` already held the HAL impl + 32-bit deps.
- `/vendor/bin` (8.9 MB) — list kept; the 32 HAL binaries are already in `hal-bin`.
- `/vendor/dsp` lost+found — skipped (filesystem artefact).
- No `qcril_database/`, no `spn-conf.xml`, no `/vendor/etc/bluetooth/` on this build (BT stack config is `system/etc/bluetooth/` + `/vendor/etc/init`). Confirmed by `find`.

## Notable port-relevant findings
1. **Running kernel is NOT stock ColorOS.** `uname -a` = `4.14.357-openela-VantomKernel #14 ... aarch64` (built by ServerHive). `/proc/config.gz` is therefore the VantomKernel config, not the donor boot image's. The stock boot image remains `vendor-boot/boot-img/boot.img.zst` + `kernel.bin`.
2. **`/vendor/etc/audio` is a self-referential symlink** `sku_sweet -> /vendor/etc`. All audio policy files physically live at `/vendor/etc/*.xml`; do not expect a separate `audio/` dir.
3. **Audio has two policy layers:** vendor (`/vendor/etc/audio_policy_configuration.xml`, `mixer_paths_idp.xml`, `audio_platform_info_intcodec.xml`) and OPLUS override (`/my_product/etc/audio_policy_configuration.xml`, `audio_policy_volumes.xml`, `virtual_audio_policy_configuration.xml`). Both now collected.
4. **ODM is SKU-aware:** 4 build props (`GLOBAL/INDIA-pro/INDIA-std/JAPAN`) + Dolby DMS/DMS360/DAX HALs + `precompiled_sepolicy`. Prop load order is odm→vendor→product→system_ext→system, so odm wins.
5. **Display calibration** ships two panel variants (`qdcm_calib_data_xiaomi_k6_38_0c_0a` and `_0e_0b`, ~5 MB each) — keep both for panel/color correctness.
6. **DSP audio modules are on `/vendor/dsp`** (adsp/cdsp), separate from `firmware_mnt/image`; audio offload/decoders need them.
7. `/vendor/lib/modules` contains only `mmc_test.ko` — this build has no out-of-tree vendor modules worth porting.
8. `system_ext/etc` earlier pull was **incomplete** (57/80 init rc, 74/81 permissions, 12/16 sysconfig); the full tree now closes those gaps.

## Follow-ups (not done, out of scope)
- Optional: pull the tiny OPLUS APKs not in `apps/oplus` (`OnePlusCameraTrampoline`, `CameraExtensionsProxy`, `AppSearchAiSealConfig`, `ONS`) if future fixes reference them.
- Optional: decompile `telephony-common.jar` if a QTI/OPLUS telephony port needs it.
