# Why Play Integrity works on the installed OTA and not on V10

Date: 2026-11-26 (live device `dd89fda1`, after user installed the official ColorOS 17 OTA)
Investigation: read-only (adb root for props/labels only; no device modifications).

## Live verdict (proof)

Play Store → Developer options → Play Integrity shows:

```
Labels: [MEETS_BASIC_INTEGRITY, MEETS_DEVICE_INTEGRITY, MEETS_STRONG_INTEGRITY]
Build fingerprint: google/bluejay_beta/bluejay:CANARY/ZP11.261016.008/16754936:user/release-keys
Brand: OnePlus
Device: OP595DL1
Model: CPH2573
```

Evidence: `assets/2026-11-26-ota-live-strong/play-integrity-strong.png`.

Important: the identity is deliberately **mixed** — Pixel 6a Canary fingerprint (from the override) + real OnePlus brand/device/model — and Google still grants DEVICE/STRONG. The earlier theory that a "fingerprint vs brand mismatch" was fatal is therefore wrong.

## Live OTA facts

| Item | Live value |
|---|---|
| Kernel | `4.14.357-openela-VantomKernel #3 SMP PREEMPT Wed Nov 25 07:44:17 UTC 2026` |
| Real cmdline | `androidboot.verifiedbootstate=orange`, `androidboot.selinux=enforcing`, real serial |
| Real identity | `OnePlus/CPH2573IN/OP595DL1:17/CP2A.260605.016/U.R4T3.22751b6_43faa1_435e14:user/release-keys`, brand OnePlus, device OP595DL1, model CPH2573 |
| Real flags | `ro.secure=1`, `ro.debuggable=0`, `ro.adb.secure=1`, patch `2026-11-01` |
| Appcompat overrides | **147 props** set at early-init, including green verified boot, locked bootloader/vbmeta, enforcing SELinux, Pixel 6a Canary fingerprint and patch `2026-11-05`, `ro.secure=1`, `init.svc.adbd=stopped`, `sys.usb.state=mtp` |
| Property label | `ro.appcompat_override.` → `u:object_r:exported3_system_prop:s0` (present in live `plat_property_contexts`) |
| Keybox | `/system/etc/security/cos_attest.xml` = `c30c81e3…` (da993, valid 2026-11-22 → 2026-12-04), labelled `u:object_r:cos_keybox_file:s0` |
| SELinux policy | `(type cos_keybox_file)` + `(allow gmscore_app cos_keybox_file (file (read open getattr)))`, `priv_app_all`, `oplus_hal_data_file`, `hal_oplus_port`, `cos_post_boot` — all present |
| cos-keybox.jar | `7b3070a5…` (newer than the `817d457f…` in v176 zip — the installed OTA includes v177-delta updates) |
| Vendor KeyMint | `/vendor/lib64/android.hardware.security.keymint-V1-ndk.so` present |
| Root | KernelSU present (`u:r:ksu:s0`); modules: `nomount`, `rezygisk`, `zygisk_lsposed` only |
| SUSFS tool | no `ksu_susfs` binary and no `/proc/fs/susfs` — yet STRONG passes |

Evidence files: `appcompat_props.txt`, `selinux_evidence.txt`, `device_state.txt` in the same asset folder.

## Why it works — the actual chain

1. **Early-init appcompat override** (`/system/etc/init/z_debug_oops.rc`, hash `0664b6ac…`, 147 `setprop ro.appcompat_override.*` lines) presents a coherent certified-looking device to GMS: green boot, locked bootloader, Pixel 6a Canary fingerprint, 2026-11-05 patch, secure flags, adb/root hidden. This is baked into the OTA's init rc and runs before zygote/GMS.
2. **Correct property label**: OTA `plat_property_contexts` maps `ro.appcompat_override.` to `exported3_system_prop`, so those props are readable by the right domains. Our V10 lacked this label, so module-set overrides had the wrong context.
3. **Keybox with working SELinux rules**: the OTA policy gives `gmscore_app` and `priv_app_all` explicit read/open/getattr on `cos_keybox_file`; the jar is labelled accordingly. `cos-keybox.jar` then re-signs the KeyStore attestation chain with the da993 keybox. The keybox is valid and Google-accepted.
4. **OPLUS vendor + KeyMint**: the vendor partition provides `hal_keymint`, KeyMint NDK library and the 202604 policy/TEE path required for hardware-backed attestation.
5. **Certified base identity**: the OnePlus CPH2573IN/CPH2573 build is Play Protect certified; the appcompat layer adds the Pixel fingerprint on top. No PIF/TEESimulator module is needed — the only modules are `nomount`, `rezygisk`, `zygisk_lsposed`.
6. Root (KernelSU) and an unlocked real cmdline do **not** block STRONG, because the appcompat override hides those states and the keybox re-signing supplies the attestation.

## Why V10 failed (gap-by-gap)

| Requirement | OTA | V10 (before fixes) |
|---|---|---|
| Early-init appcompat rc with 147 props | baked into `z_debug_oops.rc` | absent; module scripts ran later with wrong label |
| `ro.appcompat_override.` property context | `exported3_system_prop` | absent |
| `cos_keybox_file` type + gmscore allows | present in `plat_sepolicy.cil` | absent (`grep -c` = 0) |
| Keybox file label / data file label | correct | `system_file` / `system_data_file` |
| `cos-keybox.jar` | newer `7b3070a5…` | older `817d457f…` |
| Vendor / KeyMint | OPLUS 202604, keymint NDK present | Xiaomi 30_0, no keymint HAL/NDK lib |
| Play Protect certification | certified OnePlus base | "Device is not certified" (Starlight-test custom fingerprint) |

Live-only patches on V10 (injected policy, restored keybox, resetprop identity) could not reproduce this because the rc/property-context/vendor pieces must exist **at boot**, before GMS starts.

## Porting checklist for V10 (bake into images, not modules)

1. Copy OTA `system/etc/init/z_debug_oops.rc` (or the appcompat portion) into V10 `system/etc/init/`.
2. Merge OTA `plat_property_contexts` line `ro.appcompat_override.` → `exported3_system_prop`.
3. Merge OTA `p2604_ext` block from `plat_sepolicy.cil` plus the `plat_file_contexts` labels.
4. Use OTA `cos_attest.xml` (c30c81e3) and the newer `cos-keybox.jar` (7b3070a5).
5. Use the OPLUS vendor partition (202604 policy + `android.hardware.security.keymint-V1-ndk.so`).
6. Keep the certified OnePlus/CPH2573IN identity; do not use the custom `Starlight-test` fingerprint.

Raw diffs already saved: `logs/diffs/ota-vs-v10-*.diff`; earlier analysis: `2026-11-26-v10-strong-consolidated.md` (Addendum 4), `2026-11-26-ota-vs-v10-strong-file-diff.md`.
