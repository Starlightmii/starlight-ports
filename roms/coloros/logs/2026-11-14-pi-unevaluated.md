# Play Integrity on the Starlight ROM — 2026-11-14 (root cause + fix kit)

**Device:** dd89fda1 (Redmi Note 10 Pro Max / sweetin, SM7150, 6/128, Android 17 / API 37)
**ROM:** `CP2A.260605.016` "Starlight build" (ColorOS 17 CN donor ported to sweetin)
**Trigger:** the user installed the new integrity kit from
`/sdcard/Download/Nekogram/integrity/` (OhMyKeymint 1.3.5, PlayIntegrityFix v4.9-inject-s,
Duck ToolBox 0.2.2) plus two keyboxes and a certified-props JSON, then asked for STRONG
integrity. Working backwards from the logs, this file records what actually broke and why.

## The headline

At 09:49 the device returned

```
appRecognitionVerdict PLAY_RECOGNIZED | deviceRecognitionVerdict [MEETS_BASIC_INTEGRITY]
appLicensingVerdict LICENSED | playProtectVerdict NO_ISSUES
appsDetected [KNOWN_INSTALLED, KNOWN_CONTROLLING, UNKNOWN_INSTALLED]
```

After the kit was installed and configured it returned **UNEVALUATED for everything**, with
**no `deviceRecognitionVerdict` field at all** — including `appRecognitionVerdict` and
`appLicensingVerdict`, which are *app-level* verdicts that have nothing to do with the
hardware attestation.

**That pattern is the fingerprint of a Play Store licensing failure, not an attestation
failure.** When the store stops licensing apps, Google withholds every other verdict as well.

## Root causes, in the order they bit

### 1. `keymint --webui-clear-gms-cache` wiped the Play Store's licensing state
It removed 8 cache dirs / 59 entries from GMS, including the Play Store's accepted Terms of
Service and its cached license records. The store then showed a **Terms of Service** dialog
for `pankajbagariya800@gmail.com` and licensed nothing. Fix: accept the ToS in the store;
the verdicts come back.

### 2. Oh My Keymint was serving the Play Store's Keystore traffic
OMK's injector log:
```
event=reply OMK getKeyEntry failed for uid=10209 pid=13599:
  ServiceSpecific(7): .../service.rs:326 while trying to load key info
```
`uid=10209` = **com.android.vending**. The Play Store keeps its account tokens in the
Android Keystore; OMK's *software* keystore could not read them, so the store lost its
credentials. Fix: keep `com.android.vending`, `com.google.android.gms`,
`com.google.android.gms.unstable` and `com.google.android.gsf` **out** of OMK's `scoop`
and `touch /data/adb/omk/restart.all`. Verified afterwards: routing shows `route=System`.

### 3. The build identity was spoofed globally as another device
A global `resetprop -n` spoof (`ro.product.model=Pixel 6a`, manufacturer `Google`,
device `bluejay`) changes what the **Play Store** sees; the store loses its device
registration for the real model and stops licensing. It also conflicts with OMK's own
attestation identity when the two disagree. Fix: keep the real ROM identity.

### 4. A locked phone makes the request fail
OMK keystore log:
```
ErrorCode(-26) matching auth token ... is expired (71s old > timeout=10s)
ErrorCode(-26) No suitable auth token for SID count 1 type Some(HardwareAuthenticatorType(3))
ErrorCode(-30) boringssl\src\aes.rs:276 Hal(VerificationFailed, "failed to finalize")
```
The attestation needs a fresh user-auth token; with the keyguard up there is none. The
`-26`/`-30` errors disappear the moment the keyguard is dismissed. **Always unlock the
phone before running a Play Integrity check.**

### 5. OMK `[trust]` landmine
`device_locked = false` + `verified_boot_state = false` makes OMK's keymaster fail fatally
with `ErrorCode(-33)`. Keep both **true**.

### 6. OhMyKeymint 1.3.5 ships an invalid `injector.toml`
Its `scoop = [...]` array elements are neither comma-separated nor quoted. OMK's lenient
parser accepts it, Duck's strict TOML parser does not. Correct form:
```toml
scoop = [
  "com.google.android.gms",
  "com.android.vending",
]
```

## Keybox findings
| File | Result |
|---|---|
| `evokerrkey49.xml` | **corrupt** — Duck rejects it ("matching counts, PEM keys and certificate chains"); a base64 fragment is injected into one certificate so the chain signature no longer verifies |
| `Yurikey70.xml` | **valid** — leaf `O=TEE, CN=88749805f81059c50debc74e1b56a789`, chain leaf → Droid CA3 → Droid CA2 → Key Attestation CA1 (Google root), `source=google_remote`, `level=tee`, `certificate_signatures_valid=true`, revocation `not_listed`. Leaf valid 2026-11-11 → **2026-11-25** (expires soon) |

## Why DEVICE / STRONG is not reachable here
* Google (May 2025, Android 13+): `MEETS_DEVICE_INTEGRITY` needs **hardware-backed proof of
  a locked bootloader** plus a certified manufacturer image. This device's bootloader is
  unlocked and Xiaomi does not allow relocking a custom ROM.
* Community consensus (droidrooter, magiskguide, PlayIntegrityFork v19 notes):
  *"Basic integrity is the realistic target for a rooted phone"*. The v19 notes also say some
  devices only pass with the **bluejay / felix / tangorpro Pixel Canary fingerprints** plus
  an RKP keybox — the exact files in the user's kit.
* ROM-specific blockers:
  * SELinux is really **permissive** (kernel cmdline `androidboot.selinux=permissive`; the
    property is only a lie) with ~500 `avc: denied` records.
  * **KernelSU-Next here has no metamodule** (`ksud module metamodule` → Unsupported), so a
    module's `system/` folder is never overlaid — any tool that must replace a system APK
    (Duck's PI engine "full" mode) cannot work.
  * The GMS on this ROM is the **CN build** `26.43.30 (260400-1006944126)`.
  * Zygisk Next injects only into `com.android.vending` and `com.google.android.gms.unstable`;
    the **main `com.google.android.gms` process** that performs the attestation gets **no**
    zygisk library, so neither PIF nor OMK can spoof the identity inside it.
  * No `android.hardware.strongbox_keystore` feature; OMK diagnostics report
    `tee: unavailable`, `strongbox: unavailable`, `rkp_tee: unavailable`.
  * `duckd device-ids provision` fails: `QSEECom_start_app failed with status -1`.
* Available for a future attempt: `duckd rkp-device status` → `prerequisites_met: true`,
  `rkp_only` — the device could issue its own RKP ECDSA keybox.

## Fix kit produced (see `roms/coloros/fixes/`)
| Path | What it is |
|---|---|
| `pi-baseline/Starlight-Integrity-Baseline-v1.0.zip` | KernelSU module applying the OEM lock-state properties on every boot (no identity spoof) |
| `pi-baseline/scripts/10-restore-baseline.sh` | Live script that restores the known-good BASIC state (backed up, no reboot) |
| `pi-baseline/scripts/20-licensing-recovery.sh` | Repairs a broken Play Store / licensing state |
| `pi-baseline/scripts/FINDINGS.md` | Full research write-up |
| `pi-baseline/scripts/RECOVERY.md` | How to undo everything |
| `pi-global-spoof/Starlight-PI-Global-Spoof-v1.0.zip` | Optional global certified fingerprint, driven from OMK's PIF profile (off by default — it breaks the Play Store) |
| `kaorios-remover/Starlight-Kaorios-Remover-v1.0.zip` | Recovery-flashable Kaorios Toolbox uninstaller (verified in OrangeFox) |

## Current device state (left by this session)
* Real ROM identity restored; all lock-state properties applied.
* OMK's `scoop` no longer contains any Google/Play-Store package → they use the real
  TEE keystore again.
* Duck's Play Integrity engine disabled (it conflicts with a standalone PIF module).
* `starlight_pi_baseline` module installed so the lock-state properties survive reboots.
* `starlight_pi_spoof` module uninstalled (it was fighting the other components).
* Play Store and Play Services data were cleared and re-synced; the store works and the
  three Google accounts are intact.
* **Outstanding (needs the user's password):** the store has not re-licensed the test app
  yet. The remaining step is to open the Play Store, accept the ToS if shown, sign in if
  asked, and open the app's store page once — or remove and re-add the Google account.

---

## 2026-11-14 (later) — resolved and consolidated

**Status: BASIC restored and verified.** Checker JSON: `PLAY_RECOGNIZED`,
`MEETS_BASIC_INTEGRITY`, `LICENSED`, `NO_ISSUES`, `deviceActivityLevel=LEVEL_1`,
`appsDetected=[KNOWN_INSTALLED, UNKNOWN_CONTROLLING]`.

The missing piece was **installer attribution**, not attestation: the checker
had been sideloaded (`installer=null`). Reinstalling the same APKs with
`adb install-multiple -r -i com.android.vending ...` restored
`PLAY_RECOGNIZED`/`LICENSED`. This is now a hard requirement in the kit.

### What is still true
- The store's "lock the bootloader" message is the real hardware fact:
  `/proc/cmdline` has `androidboot.verifiedbootstate=orange`,
  `androidboot.selinux=permissive`, and no `androidboot.flash.locked=1`.
  The `ro.boot.*` props are already `1`/`green`/`locked`; PI's hardware check
  does not read them.
- BASIC is the ceiling on this unlocked, custom `Starlight-test` image.
- CN GMS is not a blocker; `duckd rkp-device provision` fails at
  `QSEECom_start_app -1`; TEESimulator does not support this legacy HIDL
  `keymaster@4.1` / `km_compat` path; OMK whole-UID routing breaks licensing.
- Stale `/data/system/gms_certified_props.json` (Pixel 6a Canary) remains a
  reference-only mismatch; the kit can back it up and move it.

### Consolidated kit
`release/starlight-integrity-kit-v1.0/Starlight-Integrity-Kit-v1.0.zip`
(id `starlight_integrity_kit`, source
`roms/coloros/fixes/starlight-integrity-kit/`) replaces the split baseline and
spoof modules. It applies the lock-state props, never lets OMK route
`com.android.vending` / `com.google.android.gms` / `.unstable` / `gsf`, repairs
`[trust]`, validates/installs keyboxes, offers an opt-in identity mode (off by
default), cleans the stale GMS props with a backup, re-licenses only the store
cache, and reports status. Every write is backed up under
`/data/local/tmp/pi-fix-backup-<timestamp>/`.

### STRONG
`strong/` contains Tricky Store 1.4.1 repacked with the valid Yurikey70
keybox, a clean `target.txt`, and `security_patch.txt`. Not flashed. It is a
keystore/attestation-chain interceptor, **not** a TEE key injection; it
conflicts with OMK, needs a reboot, is officially tested only through Android
16 (this is API 37), and its keybox leaf expires 2026-11-25. It is a controlled
experiment with a documented rollback, not a supported fix.

## Final artifact verification (2026-11-14)

- Source `roms/coloros/fixes/starlight-integrity-kit/`; scripts `sh -n` clean.
- Module zip `release/starlight-integrity-kit-v1.0/Starlight-Integrity-Kit-v1.0.zip`
  size 13571, sha256 `2e80fec920625732b25bc30b67944d5b69c6deb904bedfc7b1d469f2dc8ba5fe`.
- `MANIFEST.md` 31 rows, 0 mismatches; `SHA256SUMS` 32 files, all OK.
- Live test from the zip: `action.sh status` rc=0; mode OFF; real fingerprint;
  lock props 1/green/locked; no Google package in OMK scoop; `keybox_validate`
  accepts Yurikey70 (rc=0).
- STRONG experiment prepared in `release/.../strong/` and **not flashed**;
  `prepare.sh` / `rollback.sh` are device-side, require explicit approval.

### Tricky Store compatibility notes (2026-11-14)

- XDA Tricky Store thread (pages 388/392) reports closed-source TS 1.3+ on an
  A11-launch device detecting Keymaster 4.0/4.1 HAL and using those versions
  for attestation. The HIDL backend itself is therefore not disqualifying.
- TrickyStoreOSS issue #120 (2026-11-09) reports `keystore2` injection failure
  on a Pixel 10 Pro XL running Android 17. Closed-source 1.4.1 release notes
  only claim Android 16. API 37 is the experiment's largest risk.
- `/data/adb/tricky_store/hbk` is 32 random bytes, mtime 2026-11-06; no module
  or script references it. It is not a keybox and 1.4.1 does not use it.
