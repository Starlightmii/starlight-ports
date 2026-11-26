# V10 STRONG integrity — working log & state (2026-11-26)

Author: OpenCode · Device `dd89fda1` (sweetin) · V10 = Oppo Find X9 Ultra port · OTA source `ColorOS17-sweet-v176-20261124.zip` (OnePlus 12 port for sweet/sweetin, ota.serverhive.in).

## Goal
Meets_strong / device integrity + UPI apps staying open on this live V10.

## What works (verified on live ROM)
1. SELinux Enforcing + labels (`/dev/ion=ion_device`, `/data/vendor/dolby=vendor_audio_data_file`).
2. Play Integrity BASIC (restored from NO_INTEGRITY).
3. OTA `KeyStoreCompatHook` loader injected into GMS DroidGuard via Zygisk module (`cos_keybox_loader`), confirmed `Installed CompatProvider at pos=1 hasKeybox=true` and `Re-signed attestation chain len=5`.
4. Loader build fixes: `-static-libstdc++` + `-llog` (resolved dlopen failures).

## Keybox analysis (all decoded)
| File/source | Leaf device ID | Leaf valid | Status |
|---|---|---|---|
| OTA `cos_attest.xml` (c30c81e3) | `da993da3…6747412` | … Dec 4 2026 | SHARED/revoked |
| live/oplus_hal `059a…` | `da993da3…6747412` | … Dec 4 2026 | same keybox |
| public `7e7a…` | `da993da3…6747412` | … Dec 4 2026 | same keybox |
| `evokerrkey49` / `Yurikey70` | `88749805…b56a789` | expired Nov 25 2026 | expired |

Conclusion: repo+OTA contain only (a) one public/revoked keybox, (b) one expired keybox. No valid non-revoked keybox is present.

## Why STRONG not reached
Google rejects the attestation chain server-side. All available keyboxes are revoked or expired. No local config/hook/identity change can change Google's acceptance.

## Best live state (kept stable)
- Redmi coherent identity (or Pixel coherent when testing), enforcing, hook loaded, OTA keybox in world-readable `cos_attest.xml` (shadow `/data/misc/oplus_hal/keybox.xml` removed to avoid EACCES).

## Actionable path
1. Obtain a valid non-revoked keybox (private extract from own device TEE, or fresh private leak).
2. Deploy into `/system/etc/security/cos_attest.xml`; remove shadow file; recycle GMS/Play (no reboot).
3. Match identity to the keybox's leaf expectations.
4. Verify Play integrity → DEVICE/STRONG → UPI holds.
