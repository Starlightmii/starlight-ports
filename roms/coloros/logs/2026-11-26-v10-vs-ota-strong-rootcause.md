# V10 vs OTA STRONG integrity — root cause (2026-11-26)

Device: `dd89fda1` (sweetin) · ColorOS 17 Starlight V10 · OTA donor `ColorOS17-sweet-v176-20261124.zip`.

## The question
People on the OTA ROM get **STRONG** integrity with no module, or with AlwaysStrong. On V10 with AlwaysStrong we cannot get STRONG, and that is why UPI apps fail. SELinux must stay Enforcing.

## What OTA has that makes STRONG work natively
The OTA ships the full native attestation stack:
1. A valid keybox / `cos_attest.xml` (we copied: `059a99e9…`, same in `oplus_hal`).
2. Locked, green, trustworthy boot props ` appcompat Pixel 6a identity (we copied ` 147 `ro.appcompat_override.*`).
3. **A loader that activates `cos-keybox.jar`'s `KeyStoreCompatHook.install()`** — this re-signs AndroidKeyStore attestation requests with the baked keybox. This is the *missing* piece on V10: we have the jar, but no code calls `KeyStoreCompatHook`. (Confirmed: no `CosKeybox` log appears — the hook is never invoked.)

Because that hook is active on OTA, the device's attestation chain is the keybox's chain → DEVICE/STRONG verdicts. People adding AlwaysStrong on OTA just supply an alternative keybox into an already-cohesive, locked environment → STRONG.

## Why V10 fails even with AlwaysStrong
- The keybox is picked up (`auto_keybox=0`, `custom_keybox=1`, correct hashes), but the **`KeyStoreCompatHook` loader is not running**. The OTA `app_process64` (51,880 B vs live 23,208 B) and `libzygote.dylib.so` differ in native code but carry **no readable loader strings** — the loader is compiled/hidden. We could not reproduce it by replacing the jar alone.
- Because no hook re-signs attestation, DroidGuard gets the *real* chain from a non-cohesive (unlocked/real-fingerprint) device → **NO_INTEGRITY / FAIL** (not even BASIC). 
- UPI apps (PhonePe etc.) require DEVICE/STRONG verdicts; with no verdict they reject → PhonePe/UPI blocked.

## SELinux
Enforcing + labels are required so keystore/attestation run in the true sandbox (a permissive keystore path is itself a fail signal). Current state: `getenforce=Enforcing`, `/dev/ion=ion_device`, `/data/vendor/dolby=vendor_audio_data_file`.

## The decisive fix
Reproduce the OTA loader: make `KeyStoreCompatHook.install(true)` run inside GMS/DroidGuard (and Play/PhonePe) with the OTA keybox, then confirm the `CosKeybox: Installed CompatProvider ... hasKeybox=true` log. That is the exact bridge to DEVICE/STRONG. Everything else is already in place and persisted.
