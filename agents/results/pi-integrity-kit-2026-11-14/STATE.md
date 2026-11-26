# State — Play Integrity consolidation (2026-11-14)

## State
task: pi-integrity-kit-2026-11-14
status: in_progress — pass-2 fixes.md §4 steps 1-6 executed; DEVICE still fails; awaiting decision on using the already-present `/data/adb/tricky_store/keybox.xml`
last_verified: `uiautomator` command-only dump after step 6 -> BASIC Pass / DEVICE Fail / STRONG Fail;
  OMK fresh KeyAttestation -> `GetKeyEntry` rewritten, no `ResponseCode(7)`;
  Google status endpoint -> Yurikey70 serial `88749805f81059c50debc74e1b56a789` not revoked/suspended;
  OMK injector log -> Play callers `com.google.android.gms`/`com.android.vending` rejected `RejectedNotInScope`;
  `/data/adb/tricky_store/keybox.xml` -> chain verifies to Google HW root #2, no serial revoked;
  GMS `umount_modules=false` -> PIF+OMK visible in `com.google.android.gms.unstable` and Vending maps;
  report now 1255 lines / 57155 bytes with `## 10.` at line 1117.
next_step: ask user whether the existing `/data/adb/tricky_store/keybox.xml` may be tested as the active OMK keybox; do NOT swap it without approval.
blocked: the only remaining non-destructive lever found is switching from Yurikey70 (OnePlus tablet keybox, provisioning extension says TABLET) to the already-present classic Google HW-root keybox in `/data/adb/tricky_store/keybox.xml`; this conflicts with the "no replacement keybox" rule.

## Artifacts
- Module source: `roms/coloros/fixes/starlight-integrity-kit/`
- Module zip: `release/starlight-integrity-kit-v1.0/Starlight-Integrity-Kit-v1.0.zip`
  - size 13571, sha256 `2e80fec920625732b25bc30b67944d5b69c6deb904bedfc7b1d469f2dc8ba5fe`
- Prepared STRONG zip: `release/.../strong/Starlight-TrickyStore-STRONG-1.4.1.zip`
  - sha256 `2c069182584dd8d80a1af8c35c20447f10cd2b1730a839ee9741ed1d4f9008ba`
- Prepared device scripts: `strong/prepare.sh`, `strong/rollback.sh` (not run)
- Docs: kit `FINDINGS.md`, `RECOVERY.md`, `INSTALL.md`, `MANIFEST.md`, `SHA256SUMS`

## Log
- 2026-11-14 baseline restored; checker BASIC; lock message is real hardware.
- 2026-11-14 licensing fixed via `adb install-multiple -r -i com.android.vending`.
- 2026-11-14 keyboxes: Yurikey70 valid until 2026-11-25; evokerr invalid.
- 2026-11-14 one-module kit built; source scripts `sh -n`; live status/apply tested.
- 2026-11-14 strong experiment built (official TS 1.4.1 + `starlight-config/`);
  corrected premise: certificate-chain interceptor, not TEE key injection.
- 2026-11-14 added early-return guards to `omk_trust_fix`/`omk_clean_scoop`;
  rebuilt zip; all hashes refreshed.
- 2026-11-14 wrote consolidated blocker report:
  `roms/coloros/logs/2026-11-14-strong-integrity-blockers.md` (50,637 B, 1,113 lines, sections 1-8).
- 2026-11-14 pass-2 steps 1-6:
  - overlay check: no module `system/` overlays; `ksud module metamodule` unsupported.
  - revocation: HTTP 200, 181137 B, 1775 entries; Yurikey70 serial not revoked/suspended.
  - OMK restart: `retire_stale_keybox_bound_keys=true`, `found 0 stale keybox-bound keys to retire`;
    KeyAttestation `GetKeyEntry` rewritten, no `ResponseCode(7)`.
  - scope: ZN denylist empty; GMS App Profile was default; main GMS deliberately lacks PIF/OMK,
    but `gms.unstable` and Vending carry them.
  - Play Store cache clear: cache 1.3M -> 3.5K; verdict unchanged (BASIC only).
  - `/data/system/gms_certified_props.json` test: renamed away, GMS restarted, verdict unchanged;
    restored byte-identical (`5ca1f625...`, 417 B, system_data_file).
  - `uiautomator` checker null-root was caused by AboutLink accessibility service; disabling it
    temporarily makes command-only dumps work; service restored.
  - GMS App Profile now `use_default:false, umount_modules:false` (stored true) to keep PIF/OMK
    injected; restoring the default stored profile hid modules.
  - Candidate: `/data/adb/tricky_store/keybox.xml` is a 3-cert classic chain to Google HW root #2
    (`1ef1a04b...`), serials not revoked; active Yurikey70 is a OnePlus tablet keybox with
    provisioning extension `TABLET`. Do not swap without user approval.
  - Critical: OMK injector log shows Play's callers `com.google.android.gms` (uid 10327) and
    `com.android.vending` (uid 10209) `allowed=false reason=RejectedNotInScope`; only KeyAttestation
    is in scoop. Play never sees the keybox. This is the actual DEVICE blocker under the safe scoop.
  - Appended `## 10. Pass-2 execution results` to the report (line 1117).
