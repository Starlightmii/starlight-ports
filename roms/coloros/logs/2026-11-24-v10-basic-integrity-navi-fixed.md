# V10 Basic integrity + Navi fix — 2026-11-24

Device: `dd89fda1` (sweetin / M2101K6I) · ColorOS 17 Starlight V10 · Android 17 / API 37. Owner goal: `MEETS_BASIC_INTEGRITY` + Navi UPI visible in Play Store + runtime SELinux Enforcing.

## Result
- Play Integrity: **MEETS_BASIC_INTEGRITY passed** (confirmed by owner).
- Play Store now shows **Navi UPI** (and other previously hidden UPI apps).
- Runtime SELinux: **Enforcing** (reapplied after each zygote restart; labels `/dev/ion` → `ion_device`, `/data/vendor/dolby` → `vendor_audio_data_file`).
- Device brand left as **ONEPLUS** so ColorOS account manager keeps working.

## Root causes found
1. **Play Store licensing UNEVALUATED** — Google device registration/certification was broken:
   - `gms_certified_props.json` was missing on device (restored from known-good 2026-11-14 backup → fixed Play Store device certification → **Navi became visible**).
   - GSF (`com.google.android.gsf`) was present but unprovisioned (empty gservices DB, no `android_id`).
2. **Attestation verdict still failed** until Kaorios PIF/keybox spoof was applied:
   - Kaorios Toolbox already had Pixel 6a PIF (`Pif-props.json`, bluejay) + STRONG keybox `#337` staged but **pending apply**.
   - Owner applied the pending keybox in Kaorios Toolbox; soft reboot finalized it → **Basic passed**.

## Key state
- Brand: `ro.product.brand=ONEPLUS` (all partitions).
- Play Store: 53.3.21-24 · GMS: 26.11.36.
- `gms_certified_props.json` restored to `/data/system/` (Pixel 6a / bluejay certified identity).
- No KSU module directory present; Kaorios 2.0.6.2 baked payload supplies the PIF/keybox spoof.
- Enforcing entry, chcon labels reapplied, `getenforce = Enforcing`.

## Notes / follow-ups
- Keybox #337 valid to 2026-12-04; Yurikey70 expired/expiring — depends on Kaorios keybox now.
- GSF `android_id` was still empty; Basic passing indicates it was not the decisive blocker for the verdict.
- No flash, no fastboot, no wipe, no factory reset performed. All changes are live/runtime except the baked Kaorios payload already in V10.
