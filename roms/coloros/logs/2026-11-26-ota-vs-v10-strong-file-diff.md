# OTA vs V10 — Play Integrity file diff, root cause and DSU test plan

Date: 2026-11-26
Device: Redmi Note 10 Pro Max (sweet / sweetin), live build V10 (commit-era `Starlight-test`)
Reference OTA: `ColorOS17-sweet-v176-20261124.zip` (full) + `v176-to-v177` delta from `https://ota.serverhive.in`

## Objective

Make the V10 port reach `MEETS_DEVICE_INTEGRITY` (and ideally `MEETS_STRONG_INTEGRITY`) so UPI/banking apps (PhonePe, Navi, Paytm) work, using only files/patches that exist inside the official OTA zip and its updates. All work is live-only (no reboot) unless the user schedules a rebuild/DSU test.

## Method

Extracted OTA `system.img` -> `sys_all/system/` and `vendor.img` -> `vendor_all/`, then compared SHA-256 of every integrity-related file against the live partition via `adb shell sha256sum`. Text diffs stored in `logs/diffs/`.

## Comparison table

| File (OTA path -> live path) | OTA SHA-256 (prefix) | Live SHA-256 (prefix) | Result |
|---|---|---|---|
| `system/etc/security/cos_attest.xml` | `c30c81e3…` | `7e7a30c6…` | Different serialization, **same da993 keybox identity** |
| `system/framework/cos-keybox.jar` | `817d457f…` | `817d457f…` | MATCH |
| `system/bin/cos_early_data.sh` | `ec6543e9…` | `ec6543e9…` | MATCH |
| `system/bin/cos_post_boot.sh` | `4b4c5514…` | `4b4c5514…` | MATCH |
| `system/bin/oplus_hal_stubs` | `3ac50012…` | `3ac50012…` | MATCH |
| `system/lib64/libcos_appcompat.so` | `e8e13961…` | `e8e13961…` | MATCH |
| `system/lib64/libcppcose_rkp.so` | `a3730d01…` (119176 B) | `446e5931…` (82296 B) | **DIFFERENT RKP library version** |
| `system/lib64/libsoft_attestation_cert.so` | `34bfcec5…` | `34bfcec5…` | MATCH |
| `system/lib64/libkeystore-attestation-application-id.so` | `e11526c0…` | `e11526c0…` | MATCH |
| `system/etc/selinux/plat_sepolicy.cil` | `a97cf74e…` | `eb483c77…` | **DIFFERENT — keybox policy block missing live** |
| `system/etc/selinux/plat_property_contexts` | `d4a1ee4a…` | `771ebae4…` | **DIFFERENT — appcompat prop context missing live** |
| `system/etc/selinux/plat_file_contexts` | `c8a64642…` | `ed76f5c1…` | **DIFFERENT — keybox file labels missing live** |
| `system/etc/selinux/plat_seapp_contexts` | `fa8f5655…` | `fa8f5655…` | MATCH |
| `system/etc/selinux/plat_keystore2_key_contexts` | `5255d736…` | `5255d736…` | MATCH |
| `system/etc/init/keystore2.rc` | `8e8688dd…` | `8e8688dd…` | MATCH |
| `system/etc/init/odsign.rc` | `2a7ef75a…` | `2a7ef75a…` | MATCH |
| `system/build.prop` | `b6bd4c06…` | `aaa93aeb…` | **DIFFERENT — identity + security patch + secure flags** |
| `vendor/etc/selinux/vendor_sepolicy.cil` | `4f9ed7bb…` | `0ff359d6…` | **DIFFERENT — OPLUS `202604` vs Xiaomi `30_0` base, ~25k diff lines** |
| `vendor/etc/selinux/vendor_file_contexts` | `2b17ac26…` | `9d661d0b…` | **DIFFERENT — vendor base mismatch** |

## Detailed findings

### 1. Missing `p2604_ext` SELinux block (system)
OTA `plat_sepolicy.cil` ends with a `p2604_ext_s … p2604_ext_e` block that live lacks entirely. Relevant statements:

```
(type cos_keybox_file)
(typeattributeset file_type (cos_keybox_file))
(allow gmscore_app cos_keybox_file (file (read open getattr)))
(allow priv_app_all cos_keybox_file (file (read open getattr)))
(type oplus_hal_data_file)
(allow gmscore_app oplus_hal_data_file (dir (search getattr)))
(allow init oplus_hal_data_file (dir (create getattr setattr read write open search add_name remove_name relabelfrom relabelto)))
(type hal_oplus_port) / (type cos_post_boot) + service_manager/hwbinder rules
```

OTA file contexts map:
```
/system/etc/security/cos_attest\.xml   u:object_r:cos_keybox_file:s0
/data/misc/oplus_hal/keybox\.xml       u:object_r:cos_keybox_file:s0
/data/misc/oplus_hal(/.*)?             u:object_r:oplus_hal_data_file:s0
```

Without these, GMS cannot read the COS keybox through the framework hook, even though `cos-keybox.jar` is byte-identical.

### 2. Missing property context
OTA adds `ro.appcompat_override.` -> `exported3_system_prop`; live does not, so the appcompat props (`verifiedbootstate=green`, `flash.locked=1`, `vbmeta.device_state=locked`, `selinux=enforcing`) written by our module carry a default label.

### 3. Missing keybox data file on live
`/data/misc/oplus_hal/` contained only `keybox.xml.bak`, no `keybox.xml`. The `v10-oplus-hal-integrity` module had the source (`files/keybox.xml`, 059a99e9 = da993 alt serialization) but the live file was absent.

### 4. Vendor partition base mismatch (largest structural gap)
- OTA vendor policy uses `*_202604` types; live uses Xiaomi-derived `*_30_0` (~25 000 diff lines).
- OTA defines `hal_keymint`, `hal_keymint_default`, `hal_keymint_client/server` and ships `android.hardware.security.keymint-V1-ndk.so`; live has **none** (only `android.hardware.keymaster@4.1-service-qti`).
- Live `remote_provisioning` service exists but no vendor KeyMint HAL -> RKP provisioning fails (`rkp-device provision` -> `all_methods_failed`), matching earlier findings.
- `libcppcose_rkp.so` is a different (smaller/older) build on live.

### 5. Build identity mismatch
| Prop | OTA | Live V10 |
|---|---|---|
| `ro.build.fingerprint` (generated) | `qti/qssi_64/qssi_64:17/CP2A.260605.016/1793246579074:user/release-keys` | `Redmi/sweetin/sweetin:17/CP2A.260605.016/Starlight-test:user/release-keys` |
| `ro.build.version.security_patch` | `2026-11-01` | `2026-09-01` (module forces 2026-11-05) |
| `ro.secure` | `1` | `0` |
| `ro.debuggable` | `0` | `1` |
| `ro.adb.secure` | `1` | `0` |
| `ro.build.flavor` | `qssi_64-user` | `qssi-user` |

Play Store reports **"Device is not certified"** on live.

### 6. Keybox itself is not the problem
Both OTA and live carry the **da993** keybox (leaf valid 2026-11-22 -> 2026-12-04). The mirror `https://evoker.qzz.io/key` serves the same da993. `evokerrkey49.xml` is a different, expired (2026-11-25) keybox. Live kernel **does** have SUSFS v2.4.0 built in (`ksu_susfs show version`), with cmdline boot-state spoof applied; the earlier "no SUSFS" note was wrong and has been corrected in the consolidated report.

## Live remediation applied (no reboot)

1. Removed the stale bind mount that had relabelled `/system/etc/security/cos_attest.xml` as `shell_data_file` (original `system_file` restored).
2. Injected the minimal OTA keybox rules into the live policy with `ksud sepolicy patch`:
   - added types `cos_keybox_file`, `oplus_hal_data_file`
   - allowed `gmscore_app`/`priv_app_all` to read the keybox, `gmscore_app` to search the dir
   - verified: `/data/misc/oplus_hal` = `u:object_r:oplus_hal_data_file:s0`, `/data/misc/oplus_hal/keybox.xml` = `u:object_r:cos_keybox_file:s0`
3. Restored `/data/misc/oplus_hal/keybox.xml` from the module files (hash `059a99e9…`, da993).
4. Set global props to the exact OTA identity: fingerprint `qti/qssi_64/.../1793246579074`, patch `2026-11-01`, OTA build id/description/flavor/uuid/host/date.
5. SUSFS live config: spoofed cmdline (`verifiedbootstate=green`, `flash.locked=1`, `veritymode=enforcing`, `vbmeta.device_state=locked`, `selinux=enforcing`), `hide_sus_mnts_for_non_su_procs 1`, `add_sus_path /data/adb`, `/data/local/tmp`.

## Verification results

- Play Store -> Developer options -> Play Integrity: still `[MEETS_BASIC_INTEGRITY]`.
- The dialog's displayed fingerprint/brand/device/model stay at the pre-change values (`ZP11.260918.007`, Redmi / sweetin / M2101K6I) across GMS/vending restarts and cache clears -> client/server-side cached device attributes; not a reliable identity readout.
- `gr.nikolasspyr.integritycheck` returns all `UNEVALUATED` (its API request fails) -> not a usable verdict source.
- `Play Protect certification`: "Device is not certified".
- Conclusion: live-only prop/policy patches are insufficient because the **vendor base** (KeyMint/TEE policy) differs from the OTA. A genuine fix requires rebuilding the ROM with the OTA's system SELinux policy, OTA vendor, OTA `libcppcose_rkp.so`, and OTA build identity.

## DSU verification plan (user-side)

1. User flashes/installs the official OTA zip on the device as the reference; confirm Play Integrity shows DEVICE/STRONG and banking apps work. Capture:
   - `getprop | grep -Ei 'fingerprint|security_patch|secure|debuggable'`
   - `ls -Z /system/etc/security/cos_attest.xml /data/misc/oplus_hal/keybox.xml`
   - `grep cos_keybox_file /system/etc/selinux/plat_sepolicy.cil | head`
   - Play Integrity dialog screenshot
2. Sideload the V10 ROM via DSU sideloader; boot into it and capture the same data plus:
   - `ksu_susfs show version|enabled_features`, `cat /proc/cmdline`
   - `service list | grep -i keymint`, `ls /vendor/lib64/android.hardware.security.keymint*`
   - Play Integrity dialog screenshot and Play Protect certification status
3. Diff the two captures; port the exact missing vendor/system files and policy and rebuild the V10 `system.img`/`vendor.img` (do not bind-mount or live-patch for the final build).
4. Re-test UPI apps after rebuild.

## References

- `logs/2026-11-26-v10-strong-consolidated.md` (main working log, Addendum 4)
- `logs/2026-11-26-v10-strong-working-log.md`
- `logs/2026-11-26-v10-vs-ota-strong-rootcause.md`
- `logs/2026-11-26-v10-integrity-ceiling.md`
- `logs/2026-11-14-strong-integrity-blockers.md`
- `logs/diffs/ota-vs-v10-*.diff` (raw text diffs)
- OTA site: `https://ota.serverhive.in`
