# V10 STRONG / UPI — consolidated final report (2026-11-26)

Device `dd89fda1` (sweetin, SM7150, API 37 / Android 17). V10 = ColorOS 17 port from Oppo Find X9 Ultra. Working goal: `MEETS_DEVICE/STRONG_INTEGRITY` + UPI staying open.

## Verified live state (kept stable)
- SELinux **Enforcing** + labels (`ion_device`, `vendor_audio_data_file`).
- Play Integrity **BASIC** (verdict reaches `MEETS_BASIC_INTEGRITY`).
- OTA `KeyStoreCompatHook` loader active in GMS DroidGuard (Zygisk module), confirmed `Installed CompatProvider at pos=1 hasKeybox=true` + `Re-signed attestation chain len=5`.
- Loader build fixes: `-static-libstdc++` + `-llog` (fixed dlopen).
- Coherent identity + keybox deployed in world-readable `cos_attest.xml` (shadow `/data/misc/oplus_hal/keybox.xml` removed → no EACCES).

## Keybox census (all decoded)
| Keybox | Leaf | Valid | Status |
|---|---|---|---|
| OTA `cos_attest.xml` / live `059a` / public `7e7a` | `da993da3…6747412` | to Dec 4 2026 | shared / public → revoked |
| `evokerrkey49` / `Yurikey70` | `88749805…b56a789` | expired Nov 25 2026 | expired |

No valid non-revoked keybox exists in repo/OTA.

## Why DEVICE/STRONG is unreachable here (corroborated by repo FINDINGS/LIMITS)
- Google (May 2025, Android 13+): DEVICE requires **hardware-backed proof of a locked bootloader** + certified manufacturer image; STRONG additionally requires a recent security patch on every partition + StrongBox/RKP-grade evidence.
- Real hardware: `/proc/cmdline` = `verifiedbootstate=orange`, `selinux=permissive` (real). `ro.boot.*` props are spoofed but the real TEE/cmdline is read. No StrongBox (`android.hardware.strongbox_keystore` absent); `tee/strongbox/rkp: unavailable`.
- Keybox spoof (TrickyStore/AlwaysStrong) intercepts/re-signs the certificate chain — it is a **spoof**, not genuine hardware proof, and requires a valid non-revoked keybox. All available ones are revoked/expired.
- TEESimulator dead end on this legacy HIDL Keymaster 4.1 (`keystore2` wraps km_compat). API 37 TrickyStore injection untested/risky.

## Conclusion
BASIC is the realistic ceiling for this rooted, unlocked-bootloader, uncertified port. DEVICE/STRONG require either (a) genuine hardware state (locked bootloader + certified image + StrongBox) which this port cannot have, or (b) a current, non-revoked keybox — none exists in the repo/OTA. No local config/hook/identity change alters Google's server-side acceptance.

## Actionable path (if a valid keybox becomes available)
1. Replace `/system/etc/security/cos_attest.xml` with the valid keybox; remove shadow file; recycle GMS/Play only (no reboot).
2. Match the complete identity to the keybox's leaf expectations (coherent PIF).
3. Verify Play integrity → DEVICE/STRONG → UPI holds.

## Addendum (2026-11-26 late)
- Decoded a 4th keybox: `Downloads/keybox.xml` DeviceID `bb0d83fa…`, leaf valid to Dec 1 2026 — also a public/shared box; verified via PlayIntegrityAPIChecker visual (all verdict rows red → no pass). Not usable.
- Established: the ONLY keyboxes that exist here are the shared/revoked `da993da3…` family (OTA == public) and the expired `88749805…` family (evokerrkey49 == Yurikey70), plus the revoked/` bb0d.
- PlayIntegrityAPIChecker installed (`gr.nikolasspyr.integritycheck`) for autonomous verdict reading; results still BASIC/all-red because no valid unrevoked keybox.
- Live ROM kept in best coherent state: Enforcing + labels, Pixel identity, OTA/shared keybox in world-readable `cos_attest.xml`, `KeyStoreCompatHook` loader active in DroidGuard.

## Addendum 2 (2026-11-26, ~03:10)
- Attempted device-own keybox extraction via `duckd` (duck-toolbox 0.2.2): `tee-attestation` reports `device_extraction:false` — extraction unsupported on this device.
- Attempted RKP: `rkp-device provision` → `all_methods_failed` (v2/v1 transport SIGABRT, "RKP default service unavailable"). No fresh keybox mintable.
- Kernel is `4.14.357-Spiteful` with KernelSU **and SUSFS v2.4.0 built in** (corrected from earlier note): `ksu_susfs show version|enabled_features` works; live cmdline spoof + hide_sus_mnts + sus paths are applied.
- Confirmed: no path on this live device produces a valid non-revoked keybox or hardware-backed DEVICE/STRONG proof. Ceiling remains BASIC.

### Keybox mirror fetch (AlwaysStrong engine)
- `keybox_fetch.sh` downloads base64 keybox from `KEYBOX_BASE_URL` (default `http://evoker.qzz.io`, redirects to `https://evoker.qzz.io/key`).
- Fetched live: `http=200 size=6280` base64 → decoded 4710-byte keybox = **da993da3…** leaf, valid 2026-11-22 → 2026-12-04 (same as OTA keybox). So the mirror currently serves the OTA keybox, not a newer one.

## Addendum 4 (2026-11-26 ~08:45) — OTA-vs-live file diff (user-directed)
- Compared extracted OTA v176 system/vendor against live V10 for every integrity-related file.
- **Identical** (hash match): `cos-keybox.jar`, `cos_early_data.sh`, `cos_post_boot.sh`, `oplus_hal_stubs`, `libcos_appcompat.so`, `libsoft_attestation_cert.so`, `libkeystore-attestation-application-id.so`, `plat_seapp_contexts`, `plat_keystore2_key_contexts`, `keystore2.rc`, `odsign.rc`.
- **Different / missing**:
  1. `plat_sepolicy.cil`: OTA has a `p2604_ext` block that live completely lacks. It defines `cos_keybox_file` with `(allow gmscore_app cos_keybox_file (file (read open getattr)))` and `priv_app_all`, `oplus_hal_data_file`, `hal_oplus_port`, `cos_post_boot`, and OPLUS HAL service allow-rules for GMS. Live `grep -c cos_keybox_file` = 0.
  2. `plat_file_contexts`: OTA labels `/system/etc/security/cos_attest.xml` and `/data/misc/oplus_hal/keybox.xml` as `cos_keybox_file`, `/data/misc/oplus_hal` as `oplus_hal_data_file`. Live has none of these labels.
  3. `plat_property_contexts`: OTA defines `ro.appcompat_override.` → `exported3_system_prop`; live lacks it (our appcompat props therefore have a wrong/default label).
  4. `vendor_sepolicy.cil` / `vendor_file_contexts`: OTA vendor policy is OPLUS `202604`; live vendor is Xiaomi-based `30_0` (25k-line diff). OTA has a `hal_keymint` domain; live has no `hal_keymint` at all (keymaster 4.1 only, no `android.hardware.security.keymint-V1-ndk.so` in vendor lib64).
  5. `libcppcose_rkp.so`: OTA 119176 B (`a3730d01…`), live 82296 B (`446e5931…`) — different RKP library version.
  6. `build.prop`: OTA identity `qti/qssi_64/qssi_64:17/CP2A.260605.016/1793246579074:user/release-keys`, patch `2026-11-01`; live `Redmi/sweetin/sweetin:17/CP2A.260605.016/Starlight-test:user/release-keys`, patch `2026-09-01`, `ro.secure=0`, `ro.debuggable=1`, `ro.adb.secure=0` (OTA: 1/0/1).
  7. `cos_attest.xml`: both da993 identity but different serialization (OTA c30c81e3..., live 7e7a30c6...).

### Live remediation applied (no reboot)
- Removed stale bind mount that had relabelled cos_attest.xml as `shell_data_file`; original label restored to `system_file`.
- `ksud sepolicy patch` injected the minimal OTA rules live: types `cos_keybox_file`, `oplus_hal_data_file`; allows for `gmscore_app`/`priv_app_all` to read the keybox and `gmscore_app` to search the oplus_hal dir. Verified labels: `/data/misc/oplus_hal` = `oplus_hal_data_file`, `/data/misc/oplus_hal/keybox.xml` = `cos_keybox_file` (file restored from the v10 module; hash 059a99e9 = da993 alt serialization).
- `/system` is read-only so cos_attest.xml could not be relabelled; the data keybox is the first lookup path in cos-keybox.jar, so this should suffice.
- Global props set live to exact OTA identity: `ro.build.fingerprint=qti/qssi_64/qssi_64:17/CP2A.260605.016/1793246579074:user/release-keys`, `ro.build.version.security_patch=2026-11-01`, build id/description/flavor/uuid/host/date aligned to OTA.
- Play Protect certification in Play Store still reports "Device is not certified". Play Store developer-options integrity still reports `[MEETS_BASIC_INTEGRITY]`; its displayed build fingerprint/brand/device/model remain the pre-change cached values (`ZP11.260918.007`, Redmi/sweetin/M2101K6I) even after GMS/vending restarts and cache clears, so the dialog identity is cached server/client-side. `gr.nikolasspyr.integritycheck` returns all `UNEVALUATED` (its API request fails) — not a usable verdict source.
- Remaining structural gap: live vendor base is Xiaomi, not the OPLUS/202604 vendor from the OTA (no KeyMint HAL, different TEE policy). A full fix requires using the OTA vendor/system policy (rebuild/flash) — not achievable with live-only patches.
- User decision (end of session): install the official OTA zip on-device as the certified reference, then sideload V10 with DSU for A/B verification. Full diff/report + capture plan: `logs/2026-11-26-ota-vs-v10-strong-file-diff.md`; raw diffs in `logs/diffs/`.
