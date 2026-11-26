# Device-specific research — sweetin / ColorOS 17 Starlight V10 (2026-11-24)

**Scope:** research only. No device command, install, download, flash, wipe, prop change, reboot or module install was performed. No paid or leaked keybox was used or recommended; no DEVICE/STRONG claim is made. Downloads referenced are all < 15 MB. Report path: `roms/coloros/logs/2026-11-24-v10-device-research.md`.

**Target:** Redmi Note 10 Pro Max `sweetin`/M2101K6I · ColorOS 17 Starlight V10 · Android 17 / API 37 · `Starlight-test:user/release-keys` · unlocked, `androidboot.verifiedbootstate=orange`, `androidboot.selinux=permissive` (real), no StrongBox, no remote-provisioning HAL · KernelSU Next, 0 modules · baked Kaorios 2.0.6.2 payload · Play Integrity currently all three FAIL per task statement (local evidence shows BASIC was restored 2026-11-14 and must be re-verified) · goal: BASIC + runtime SELinux Enforcing for PhonePe.

---

## Bottom line

**BASIC is realistically recoverable and was already recovered on this exact port** (2026-11-14: `PLAY_RECOGNIZED`, `MEETS_BASIC_INTEGRITY`, `LICENSED`, `NO_ISSUES`, `LEVEL_1`). It is the realistic ceiling. BASIC does **not** require a locked bootloader or a certified ROM; on Android 13+ it requires only that the **attestation root of trust is provided by Google** ([developer.android.com verdicts](https://developer.android.com/google/play/integrity/verdicts)). The 2026-11-14 loss of all verdicts was caused by Play Store licensing/install attribution, not by attestation, and was fixed by `adb install-multiple -r -i com.android.vending ...`.

**The single most urgent risk is key lifetime:** the working `Yurikey70` leaf expires **2026-11-25** (tomorrow) and Google's server-side rules changed twice in October/November 2026. Never claim a verdict without a fresh checker JSON.

**PhonePe Guardian is PhonePe's own risk/fraud engine**, not a Play Integrity verdict label; its `GUARDIAN_EVAL_COMPLETED success:true` was already observed on this device after HMA-OSS removal. There is **no evidence** PhonePe hard-requires BASIC or SELinux Enforcing; the Oct/Nov 2026 PhonePe crashes are widely reported app-side regressions. Fix install attribution and root-hiding hygiene first; do not flip SELinux to "fix" an app-side crash.

**Enforcing is achievable but not persistently safe yet.** A 180 s live test with only two `chcon` labels passed with zero new EGL crashes and stable PIDs; Dolby `AudioEffect` FATALs remain (58/181 s). Persistence requires baked labels + regenerated `precompiled_sepolicy` + boot cmdline change + DSU soak, none of which is done.

---

## 1. What actually makes BASIC pass in 2026 (server-side signals)

Official rule, Android 13+ (May 2025 rollout, still current):

| Label | Requirement | Reachable here? |
|---|---|---|
| `MEETS_BASIC_INTEGRITY` | Google-provided attestation root of trust; bootloader may be unlocked, boot state unverified, ROM may be uncertified; optional label, returned **only to Play-licensed apps** | **Yes** |
| `MEETS_DEVICE_INTEGRITY` | Hardware-backed proof of locked bootloader + certified manufacturer image | No (unlocked, custom ROM) |
| `MEETS_STRONG_INTEGRITY` | DEVICE + security patch in last year on every partition | No (no DEVICE) |

Sources: [Play Integrity verdicts](https://developer.android.com/google/play/integrity/verdicts), [overview/tiered enforcement](https://developer.android.com/google/play/integrity/overview), [Android Blog: improved verdicts](https://developer.android.com/blog/posts/stronger-threat-detection-simpler-integration-protect-your-growth-with-the-play-integrity-api), [droidrooter guide, updated 2026-11-05](https://www.droidrooter.com/blog/play-integrity-fix-rooted-android), [magiskguide, checked 2026-10-26](https://magiskguide.com/guides/pass-play-integrity/).

Signals that matter, in observed order of importance on this port:

1. **Play licensing + install attribution (hard gate for BASIC).** BASIC/STRONG are optional labels returned only if the requesting app is Play-installed/updated. Local evidence: sideloaded checker (`installer=null`) produced UNEVALUATED for *every* field including app-level verdicts; reinstalling with `-i com.android.vending` restored `PLAY_RECOGNIZED`/`LICENSED`/BASIC. Play Store must be signed in with ToS accepted and its licence cache intact — `keymint --webui-clear-gms-cache` wiped it and collapsed all verdicts.
2. **Google-rooted attestation chain.** BASIC needs "attestation root of trust provided by Google". Here `Yurikey70` chains leaf → Droid CA3 → Droid CA2 → Key Attestation CA1 (Google root). It is structurally valid but *not* hardware-backed (`trust_verified:false`), works through OMK's software Keymint, and expires 2026-11-25. `evokerrkey49` is corrupt (base64 injected into a certificate), despite an earlier report claiming it produced BASIC.
3. **PIF fingerprint / props — secondary for BASIC here.** PIFork spoofs Build fields/props only to DroidGuard (`com.google.android.gms.unstable`); it targets the legacy <A13 verdict, Wallet and RCS. On this device BASIC returned with the **real** Redmi identity; a global Pixel 6a `resetprop -n` spoof broke Play Store device registration and licensing. PIFork v19 notes some devices now need bluejay/felix/tangorpro Pixel Canary fingerprints — that is a maintainer observation, not a BASIC rule.
4. **ROM identity / GMS version — mostly cosmetic once licensing works.** CN GMS `26.43.30` was *not* a blocker; `PLAY_RECOGNIZED`/`LICENSED` returned with it. Play Store `54.0.09-34`. Keep the real `Redmi/sweetin/sweetin:17/.../Starlight-test` identity; do not bake a stale `/data/system/gms_certified_props.json` Pixel fingerprint. Lock-state props (`ro.boot.flash.locked=1`, `ro.boot.verifiedbootstate=green`) are lies and are ignored by the hardware check — useful for some app-side checks, not for PI.
5. **No visible attack to DroidGuard.** OMK whole-UID routing of Google packages caused `getKeyEntry failed for uid=10209` and licensing collapse; Zygisk Next injects into `gms.unstable`/vending but not the main `gms` process. Keep Google packages out of OMK `scoop`; never run two PIF forks; unlock the keyguard when checking (fresh auth token; `-26`/`-30` errors vanish when unlocked). `device_locked`/`verified_boot_state` in OMK `[trust]` must stay `true`.
6. **Server-side volatility.** 2026-10-14/16 Google changed checks so non-RKP devices fell to BASIC-only regardless of keybox/fingerprint ([PixelOS](https://blog.pixelos.net/blogs/2026-11-09-November-Update/), [TEESimulator discussion #319](https://github.com/JingMatrix/TEESimulator/discussions/319)). PixelOS's November update regained DEVICE/STRONG by fixing hardware device-ID attestation fallback and DroidGuard-scoped certified props — a reminder that a verdict is a server snapshot, not a device state. This port has no RKP/QSEECom TA (`QSEECom_start_app -1`) so it cannot follow that path.

**Minimum signal set for BASIC on this port:** Play-licensed app with `-i com.android.vending` attribution + signed-in Play Store + Google-rooted attestation chain (currently Yurikey70) + real ROM identity + no Google UID routed through OMK + unlocked keyguard at check time. No PIF fingerprint and no genuine hardware keybox are strictly required, but *some* Google-rooted chain appears necessary in practice: before the kit, all three verdicts failed.

---

## 2. Module/fork compatibility on Android 17 / API 37 with KernelSU Next (no metamodule)

| Component | API 37 / 2026 status | Verdict for this port |
|---|---|---|
| **PlayIntegrityFork (osm0sis) v19** (2026-11-03) | v17 fixed Build-field spoofing on Android 17; v19 updated autopif4 for new prop check/RKP keybox requirement; README explicitly supports KernelSU Next **with** Zygisk Next/ReZygisk/NeoZygisk | **Compatible, optional.** Use at most one fork, scoped to DroidGuard. Does not give A13+ DEVICE. |
| **PIF inject-s (KOWX712) v4.9-inject-s** | KSU registry lists Android 8–17; WebUI config | **Compatible, optional.** Was previously installed here. Conflicts with PIFork — never both. |
| **PlayIntegrityFix (chiteroman)** | Repository gone (404 on 2026-11-05); any copy is an unverifiable reupload | **Dead end.** |
| **OhMyKeymint (OMK)** | v1.2.5 (2026-10-30) adds Android 17 KeyMint v5/ML-DSA; v1.3.0 (2026-11-22) requires Android 13+, moves to native Binder, needs SDK Build Tools 37.0.0; issue #76 (HyperOS 4, Android 17) showed software props spoofed but real RootOfTrust leaked until `LD_LIBRARY` preferred `/system/lib64` | **Best-fit keystore backend** — but keep `com.android.vending`, `com.google.android.gms`, `.unstable`, `gsf` **out of `scoop`**; keep `[trust] device_locked=true`, `verified_boot_state=true`; fix invalid TOML in `injector.toml`. It supplies the Google-rooted chain for BASIC. |
| **Duck ToolBox 0.2.2-Stable** (2026-11-09) | Manager/WebUI for Tricky Store, TEESimulator and OMK; API 26+ arm64, KSU-compatible; **Lite** edition is Zygisk-free. Verification was on API 36 AVD + KSU 3.3.0 + OMK 1.2.0 — not physical API 37 | **Useful manager only**, not an injector. Its own "Play Integrity engine"/prop handler must not fight a standalone PIF or the baked integrity props. |
| **Tricky Store 1.4.1 (closed source)** | Release notes only claim Android 16; TSOSS #120 (Pixel 10 Pro XL, API 37) injection failure was traced to Magisk preinit/SELinux rules, not the injector | **Dead end for DEVICE/STRONG here.** Requires reboot + valid keybox; conflicts with OMK; no metamodule means its `system/` files never mount; km_compat HIDL 4.1 backend unverified. Do not chase. |
| **TrickyStoreOSS v3.1.0** | API 37 fixes are CI-only; #106 needed a compat-binding patch and still yielded DEVICE only | **Unproven on API 37**; not needed for BASIC. |
| **TEESimulator v4.0** | Officially Android 10–17, AOSP `kmr-ta` in-process, `keystore2` `AIBinder_transact` hook. But #309: Android 17 Canary 2610 bundles libbinder into `libcore_bundle.so`, so the hard-coded `/libbinder.so` hook silently fails; #216 legacy HIDL `km_compat` wrapper not handled | **Dead end on this port** (Keymaster 4.0/4.1 HIDL + km_compat, QSEECom broken). |
| **Kaorios 2.0.6.2** | Official release 2026-11-10, `targetSdk 37`, `minSdk 31`; README claims framework patching Android 13–17. Local: upstream patcher V2.0.4 failed on ColorOS 17 (`MediaRouter2$PackageNameUserHandlePair` / `SingleKeyGestureDetector$MessageObject` missing, `.locals`/`.param` smali cannot be rebuilt). Host-side patch worked and self-tested but **did not improve integrity**; 2.0.6.2 APK/native libs are baked in V9/V10 but not live-verified | **Dead end as an integrity fix.** Its useful surviving role is the baked `kaorihelper` resetprop driver for lock/boot props via init. |
| **KaoriosHelper (Zygisk)** | ALPHA, `DEVICE_NOT_TESTED` | Dead end. |
| **HMA-OSS** | Removed 2026-11-15; its own detection triggered Navi's root sheet | Dead end here; do not reinstall. |

Sources: [PlayIntegrityFork README/releases](https://github.com/osm0sis/PlayIntegrityFork/), [PIFork v17](https://github.com/osm0sis/PlayIntegrityFork/releases/tag/v17), [PIFork v19](https://github.com/osm0sis/PlayIntegrityFork/releases/tag/v19), [TEESimulator v4.0](https://github.com/JingMatrix/TEESimulator/releases/tag/v4.0), [TEESimulator #309](https://github.com/JingMatrix/TEESimulator/issues/309), [TEESimulator #300](https://github.com/JingMatrix/TEESimulator/issues/300), [TSOSS #120](https://github.com/beakthoven/TrickyStoreOSS/issues/120), [OMK releases](https://github.com/qwq233/OhMyKeymint/releases), [OMK #76](https://github.com/qwq233/OhMyKeymint/issues/76), [Duck ToolBox releases](https://github.com/eltavine/Duck-ToolBox/releases), [Kaorios 2.0.6.2 release API](https://api.github.com/repos/hzzmonetvn/Kaorios-Toolbox/releases/latest), [Kaorios README](https://github.com/hzzmonetvn/Kaorios-Toolbox), [NeoZygisk/ReZygisk Android 17 notes](https://thecustomrom.com/guides/rezygisk-vs-neozygisk).

---

## 3. Is BASIC realistically recoverable without a valid keybox?

**Yes — BASIC is recoverable, and on this port it has been demonstrated.** "Without a valid keybox" needs qualification:

- BASIC requires a Google-rooted attestation chain. A hardware Google-provisioned factory key on an unlocked device can satisfy that; a non-revoked software chain rooted at Google can too. On this device there is no RKP, no StrongBox, `QSEECom_start_app -1`, and no provisioning HAL, so the demonstrated working chain is `Yurikey70` through OMK.
- The initial all-FAIL state was **not** a keybox problem: it was Play licensing + installer attribution (and an OMK routing conflict). That part is fixable with no keybox at all.
- Do not assume hardware-only BASIC works here without testing: it has not been verified on this port. The compliant experiment (owner-controlled, no purchase) is to re-check with no keybox injected and see whether BASIC still returns; if it does, the port is no longer dependent on an expiring keybox.
- `Yurikey70` leaf expires **2026-11-25**; with `evokerrkey49` corrupt and no licensed replacement permitted, the keybox path has a hard expiry cliff. Re-validate before any claim.
- DEVICE/STRONG remain out of reach: locked-bootloader proof cannot be produced by any module on this hardware, and the constraints prohibit claiming them.

---

## 4. Does PhonePe Guardian on Android 17 require BASIC and/or SELinux Enforcing?

**No evidence of a hard requirement for either.**

- Guardian is PhonePe's in-house risk/fraud decision platform ("Guardian ... runs more than 3,000 crore evaluations daily" — [PhonePe annual report](https://www.phonepe.com/press/annual-report/PhonePe-Annual-Report-FY-23-24.pdf); [marketplace listing](https://marketplace.microsoft.com/en-us/product/web-apps/phonepeprivatelimited1680089054724.guardian_2024); [trust & safety blog](https://www.phonepe.com/blog/trust-and-safety/phonepes-guardrails-foundations-of-trust-and-safety/)). `GUARDIAN_EVAL_COMPLETED success:true` is that engine's own result, not a Play Integrity label.
- Local: after HMA-OSS removal + OMK install, `com.phonepe.app` logged `GUARDIAN_EVAL_COMPLETED success:true` and reached the mobile-number login screen. Earlier `EXIT_SELF` exits were not proven root detection. OMK `scoop` does **not** include PhonePe, so it is not even in the attestation-spoof scope.
- External: [APatch #1455](https://github.com/bmax121/APatch/issues/1455) (2026-04) has one commenter attributing a PhonePe crash to Permissive SELinux and another saying "switch to enforcing" — anecdotal, no logs, reporter switched back to KernelSU. Against that, [GrapheneOS discussion #42831](https://discuss.grapheneos.org/d/42831-phonepe-stopped-working) (Oct–Nov 2026, stock enforcing) reports widespread PhonePe crashes after the 13 Oct update, resolved for users by a beta build, enabling location, exploit-protection compatibility mode and **not** blocking Play API checks — i.e. app/server-side. [PrivSec issue #134](https://github.com/PrivSec-dev/banking-apps-compat-report/issues/134) confirms Play Integrity enforcement was reported in Sept 2025 and bank-linking verification is the failure point; workaround was nearby-devices permission + compatibility mode + cellular data.
- Practical reading: PhonePe evaluates a mix of Play licensing/app recognition, maybe a device verdict, its own device/risk model (IMEI, location, emulator hooks), and local root/hook detection. BASIC is plausibly *sufficient but not proven necessary*; SELinux Enforcing is hygiene that reduces local detections (DuckDetector etc.), not a documented gate.
- **Most likely local blocker:** install attribution. On Android 13+ BASIC is withheld from non-Play apps. Verify `pm list packages -i com.phonepe.app` — if `installer=null` or `com.android.shell`, reinstall from Play before any other change.

---

## 5. Safest persistent path to SELinux Enforcing on this ColorOS 17 kernel

Evidence: [2026-11-24-v10-enforcing-decision.md](2026-11-24-v10-enforcing-decision.md), [2026-11-24-v10-live-modification-vision.md](2026-11-24-v10-live-modification-vision.md), [2026-11-09-selinux-enforcing-status.md](2026-11-09-selinux-enforcing-status.md), [2026-11-20-v2-selinux-avb.md](2026-11-20-v2-selinux-avb.md), [2026-11-23-v9-prep-status.md](2026-11-23-v9-prep-status.md).

- **Known failure chain:** earlier bare `setenforce 1` black-screened SystemUI (`EGL_NOT_INITIALIZED`) and triggered `org.lunaris.dolby` `AudioEffect: set/get parameter error` in `DolbyEffectService.onCreate`. Root causes were wrong labels (`/dev/ion` = `device:s0`, `/data/vendor/dolby` = `vendor_data_file:s0`) plus missing sepolicy allow rules for `IPerf`/`hal_audio_hwservice`, unlabeled EROFS root inode (zygote `mounton` abort), and fscrypt setattr on `/data/tombstones`/`/data/anr`.
- **What works live now:** `chcon u:object_r:ion_device:s0 /dev/ion` and `chcon -R u:object_r:vendor_audio_data_file:s0 /data/vendor/dolby`, then `setenforce 1`. 180 s strict test: PIDs 2711/3260 unchanged, `boot_completed=1`, focus never null, **0 new EGL**, 0 fatal UI/camera/GMS; 58 Dolby + 3 `com.oplus.vip` FATALs remain. This is Stage 1 labels only; Stage 2 CIL gap is still open.
- **Persistence recipe (bake, then DSU-test — not performed here):**
  1. Append `vendor_file_contexts.patch` to `/vendor/etc/selinux/vendor_file_contexts` and install `vendor_init_enforcing.rc` as `/vendor/etc/init/enforcing-labels.rc` (`restorecon_recursive /data/vendor/dolby`; verify ueventd labels `/dev/ion` at creation). Include the `gralloc.sm6150.so` label fix, impossible live on read-only erofs.
  2. Append `enforcing_native_delta.cil` to `/vendor/etc/selinux/vendor_sepolicy.cil`, regenerate `precompiled_sepolicy` with the **corrected** command: include `/vendor/etc/selinux/plat_pub_versioned.cil`, **exclude** `mapping/30.0.compat.cil`; then remove/regenerate the three `precompiled_sepolicy.*.sha256` files (a recompile is not byte-identical to the shipped binary).
  3. Remove `androidboot.selinux=permissive` from boot cmdline/defaultprop. Keep the baked Kaorios integrity kit's rule that never sets `ro.boot.selinux` — props cannot make Enforcing real. Keep `starlight_selinux_permissive` and `starlight_selinux_enforcing` modules disabled.
  4. Enable the staged 3-strike self-revert harness (currently disabled) for a DSU test, capture AVCs, then soak long Dolby playback, Bluetooth audio, video, suspend/resume, camera, and at least one reboot already in Enforcing before any live flip.
- **Do not** flip Enforcing on the current live build without the two labels; do not treat a 180 s pass as persistent; do not use a KSU module to set `ro.boot.selinux`; do not flash/wipe/relock.

---

## Top 5 ranked actions (for owner approval; none executed)

1. **Protect and re-verify the BASIC state first (time-critical).** Capture a fresh Play Integrity checker JSON before touching anything; check `Yurikey70` leaf validity/expiry (2026-11-25), Play Store sign-in/ToS/licence, `pm list packages -i` attribution, OMK `scoop` excluding all Google packages, `[trust]` true, no stale `gms_certified_props.json`, no second PIF fork. No paid/leaked keybox, no `--webui-clear-gms-cache`, no global identity spoof.
2. **Triage PhonePe at the app layer before blaming integrity or SELinux.** Verify Play install attribution for `com.phonepe.app`, capture `GUARDIAN_EVAL_COMPLETED`/`EXIT_SELF` logcat, check location + Play API connectivity + exploit-protection compatibility mode, and try the current Play/beta build. Treat the Oct/Nov 2026 crash as an app-side regression unless logs prove otherwise.
3. **Keep the module stack minimal.** OMK as the only keystore backend (current Google packages out of scoop); Duck ToolBox 0.2.2 as manager only; optionally one PIFork v19 for DroidGuard props. Keep Tricky Store, TEESimulator, Kaorios Zygisk/HMA modules off. Do not add modules to chase DEVICE/STRONG; accept BASIC as the ceiling.
4. **Bake the enforcing fix, don't flip live persistently.** Stage 1 file contexts + init restorecon + `/dev/ion` ueventd label, Stage 2 CIL delta with the corrected `secilc` command and regenerated hashes, cmdline permissive-token removal; DSU soak with 3-strike auto-revert and explicit Dolby/BT/camera tests. If chosen live meanwhile, use only the two `chcon` labels + the 180 s guarded test recipe, with `setenforce 0` restore ready.
5. **Freeze claims and document volatility.** Report only what a fresh JSON shows; re-check after any Google server-side change; record every change in `manifest.yaml` and `roms/coloros/logs/`. Never claim DEVICE/STRONG, never relock the bootloader, never factory reset.

## Principal risks

- Keybox expiry/revocation (2026-11-25) can remove BASIC overnight; Google's decisions are server-side and change without a device change.
- OMK whole-UID routing or a global identity spoof breaks Play licensing; two PIF forks or a stale GMS cache produce UNEVALUATED.
- `setenforce 1` without the two labels reproduces the SystemUI black-screen; without the Stage 2 CIL the Dolby AudioEffect FATAL loop continues.
- No metamodule + HIDL Keymaster 4.1 + no RKP/QSEECom makes Tricky Store/TEESimulator/RKP provisioning dead ends on API 37 here.
- Banking-app risk engines are opaque; passing BASIC does not guarantee PhonePe payments.
