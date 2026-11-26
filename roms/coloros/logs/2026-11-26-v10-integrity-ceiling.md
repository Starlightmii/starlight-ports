# V10 Play Integrity ceiling — final findings (2026-11-26)

Device: `dd89fda1` (sweetin) · ColorOS 17 Starlight V10 · OTA donor `ColorOS17-sweet-v176-20261124.zip` (official `ota.serverhive.in`).

## What we achieved (verified)
1. **SELinux Enforcing** + labels (`/dev/ion=ion_device`, `/data/vendor/dolby=vendor_audio_data_file`) — stable.
2. **Play Integrity BASIC restored** (was `NO_INTEGRITY` at session start). Verdict now `MEETS_BASIC_INTEGRITY` with a coherent identity.
3. **The OTA `KeyStoreCompatHook` loader is now working** — I built a Zygisk module (`cos_keybox_loader`) that loads `/system/framework/cos-keybox.jar` and calls `KeyStoreCompatHook.install(true)`. Fixes that made it load on ReZygisk: compile with `-static-libstdc++` **and** `-llog` (the earlier build had an unresolved `__android_log_print` and a missing `libc++_shared`). Verified the module maps into GMS DroidGuard (`com.google.android.gms.unstable`) and vending with `cos-keybox.jar`.
4. **OTA keybox** `059a99e9…` is present in `/data/adb/tricky_store/keybox.xml`, `/data/misc/oplus_hal/keybox.xml`, and `/system/etc/security/cos_attest.xml` (made world-readable so the hook can read it).
5. Global identity is now coherent **Redmi / M2101K6I / sweetin** (persisted via cos17 `service.sh` resetprop), matching the Redmi/OEM keybox.

## The ceiling
Even with every coherent combination, Play Integrity returns **BASIC only**:
- Pixel 6a identity + public keybox → BASIC
- Redmi identity + OTA keybox + KeyStoreCompatHook loader → BASIC

The OTA hook's own `CosKeybox: Installed CompatProvider…` log never appears, implying `install()` is not completing the AndroidKeyStore provider swap inside DroidGuard, so attestation falls back to the real hardware chain, which Google rejects on this ported/unlocked device → BASIC.

## Implication for UPI
UPI apps (PhonePe, GPay, Paytm, …) require **DEVICE/STRONG** verdicts. With only BASIC, they allow a short session then the server re-check logs them out (~1–2 min). This is the universal UPI failure.

## How the OTA differs
On the real OTA ROM, the device is a genuine, locked build whose hardware attestation + baked keybox/image accepted by Google, so DEVICE (and STRONG if StrongBox existed) works out of the box. V10 is a port on an unlocked/custom environment; Google rejects our re-signed/emulated chains.

## Devices way forward (in order of likely success)
1. **Obtain a valid, non-revoked keybox** (private, unburned) matching the claimed identity — the public keys are burned; the extracted OTA keybox isn't accepted by Google on this build. A working keybox is what makes DEVICE/STRONG pass.
2. Make the `KeyStoreCompatHook` provider swap actually complete in DroidGuard (confirm `CosKeybox: Installed CompatProvider … hasKeybox=true` logs). Until that log appears, the OTA hook path is incomplete.
3. Bake the integrity stack (keybox + hook loader + enforcing labels) into the ROM image at build time rather than at runtime.
4. If UPI must work now with only BASIC available, note it will keep exiting sessions.

## Files / assets
- Loader module source: `/tmp/opencode/cos_keybox_loader/` (`main.cpp`, `module.prop`)
- Loader module zip: `/tmp/opencode/cos_keybox_loader.zip`
- OTA extracts: `/tmp/opencode/full_ota/sys_all` (system), `ota_x/` (product/system_ext/odm/…)
- This report: `roms/coloros/logs/2026-11-26-v10-integrity-ceiling.md`

## Update (2026-11-26, after further testing)
Tested 4 keyboxes with the working `KeyStoreCompatHook` loader + coherent identity:
| Keybox | Identity | Verdict |
|---|---|---|
| OTA `059a…` | Redmi/sweetin | BASIC |
| public `7e7a…` (t.me/keyboxstrong) | Pixel 6a | BASIC |
| OTA `cos_attest.xml` `c30c…` | Pixel 6a | BASIC |
| `evokerrkey49.xml` `2a4cd97a` | Pixel 6a | NO_INTEGRITY |

The loader re-signs chains (`Re-signed attestation chain len=5`) in all cases; the verdict is decided server-side by Google and every chain is rejected on this unlocked/ported build. Concluded: DEVICE/STRONG cannot be reached on V10 with local config; the missing asset is a keybox Google accepts on this build.
