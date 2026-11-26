# Starlight Ports — Goal v2: ColorOS 17 Global (OnePlus 15 donor) → sweet / sweetin

Status: **PLANNING**. Supersedes `goal.md` / `PROJECT.md` for this build only.
Owner: OpenCode + user. Re-read after every context compaction.
Created: 2026-11-19.

## 1. Hard rules

- **No DSU this time.** No fastboot. Recovery / sideload only. No data wipe without approval.
- **No KSU modules for fixes.** The kernel may include KSU for root, but every fix must be
  baked into an image and shipped in the ROM. Nothing shipped may depend on a module.
- **Workflow:** fix in the live ROM as root → verify → copy the changed files into the build
  tree → repack → ship. A live-only fix is not a fix.
- **One change at a time.** Preserve originals. Record every replacement in the manifest.
- **Iterative loop:** build v1 → user flashes and uses it → user reports bugs → fix in the
  live ROM as root **and** from donor sources → repack a new OS → flash it back → find and
  fix more bugs → repeat until the ROM is perfect. One validated change set per loop.
- **HARD WARNING — boot risk.** Never ship an unverified build. **v1 must boot and must have
  UPI fixed** so the user can actually use it. Host verification + rollback plan first.
- Pre-fix known issues from the last ROMs' bug lists (`roms/coloros/logs/`,
  `docs/reports/`) in the prebuild; do not wait for the user to rediscover them.
- Target **both sweet and sweetin** (same device family).
- Ask before any device change. User controls reboot / flash. ADB root is available.

## 2. Inputs (paths verified present 2026-11-19)

| Item | Path |
|---|---|
| Donor ROM (8.4 GB) | `roms/coloros/base/one plus 15 global donar rom.zip` |
| New base firmware (3.8 GB) | `/run/media/starlight/Data Storage/miui_SWEETGlobal_V14.0.9.0.TKFMIXM_b774d114f4_13.0.zip` |
| Kernel (20 MB) | `/home/starlight/Downloads/reforge_KSU-OEM-stable-10112026-1208.zip` |
| Last port reference | V8 super + custom cust, `roms/coloros/logs/`, `docs/reports/` |
| V8 reference ZIP (found) | `/run/media/starlight/Data Storage/StarlightPorts-backup/ColorOS-17-Starlight-V8.zip` |
| Kaorios Toolbox fix | `roms/coloros/fixes/kaorios-toolbox-v2.0.6.2/` (upstream `hzzmonetvn/Kaorios-Toolbox`) |
| **Extracted donor (on phone)** | `root:/data/DNA/DNA_coloros_17_one_plus_15` — **verified via ADB root 2026-11-19**: `CPH2747_17.0.1.201(EX01)`, fingerprint `OnePlus/CPH2747/OP611FL1:17/CP2A.260605.016/...`, ColorOS 17 global, SM8850/canoe. Full extracted trees (system, system_ext, product, odm, vendor, my_*, config) present. **Identity conflict to clean:** `odm/build.prop` says `CPH2745` / `OPSM8850` but `my_manifest` says CPH2747 — ODM-first property order will leak it at runtime. |

## 3. Build shape

- **From donor payload:** `system`, `system_ext`, `product`, `odm` (trimmed + cleaned identity),
  `my_product` (trimmed), `my_region`, `my_manifest`, and **trimmed `my_stock`**. Read
  `boot` / `init_boot` / `vendor` only for fstab, init rc, and IMS-stack inspection. Skip
  donor vendor, dlkm, firmware, dtbo, vbmeta, `my_bigball`, `my_heytap`, `my_carrier`,
  `my_engineering`.
- **Merge all kept `my_*` into the `system` image** as root directories `/my_product`,
  `/my_region`, `/my_manifest`, `/my_stock` (same approach as V8 — sweetin's vendor has no
  separate `my_*` fstab mounts). Merge `config/*_file_contexts` and `*_fs_config` into the
  system ones so UID/GID, modes, xattrs and SELinux labels are preserved. Add early-init
  `/mnt/vendor/my_*` binds only if needed. Verify with `ls -Z /my_*` after first boot.
- **From new MIUI Global firmware:** vendor, firmware/modem, dtbo, base ramdisk pieces.
- **Kernel:** reforge KSU OEM stable 10112026.
- Work split: extract / rebuild on PC, live testing and fix iteration on the phone via ADB root.

## 4. Baked feature list (no module dependency)

- CTS working in ROM, not via a hook.
- Google / Play Store / GMS fully working; **Gboard** as keyboard.
- **Via browser (from V8) + new Google Gboard.** Global donor already carries GMS/Google
  services — keep them intact, don't strip the Google stack.
- **Live lyrics: deferred — not in v1.** User will test it in the live ROM first. Upstream
  `Andrea-lyz/ColorOS-Live-Lyrics-Bridge` v4.5.3 (no newer release found); any future
  baking must respect the no-module rule.
- **AOD: build a new working AOD from the OnePlus 15 donor and patch it back into the
  ROM.** Use `roms/coloros/fixes/aod-cos17/` as inspiration only: last time the ColorOS
  17 AOD home depended on 26 OPLUS secure gates (`oplus_keyguard_panoramic_aod_support`,
  `oplus_keyguard_workshop_aod_support`, etc.), not on APK version. Extract the donor's
  `com.oplus.aod` APK — found at donor `my_stock/app/Aod/Aod.apk` — compare it with
  17.001.0024, verify the gates on the new global base, then create a fresh baked fix
  folder (no KSU/LSPosed module in the shipped ROM). **No falling-star/LSPosed AOD this
  time** — only the native OnePlus/ColorOS default AOD app, modified as in V8 so it works
  perfectly. IMS stack also present in donor as `system_ext/priv-app/ims/ims.apk` +
  `ImsDataChannelService.apk`.
- Variable torch.
- **Performance: basic tweaks only in v1.** Keep native 1080×2400 (works on both sweet
  and sweetin) and the 6 GB LMK profile; no high-resolution mode. DPI: V8 used 440
  (sweet native); user is open to trying **480** — treat as an optional live experiment
  in a later loop, not a v1 blocker. Pick whichever is verified smooth on device.
- **AI services core kept** (do not remove): donor has `AICore`, `AICallAssistant`,
  `AIUnit`, `AIMemory`, `OBrain`, `aiassistant`, `AIWriter`, `AISeal`,
  `AndroidSystemIntelligence_Features`. Keep all main-lane AI services.
- **Custom cust:** keep V8's 16-app list as the base (827.6 MB of 1 GiB, 196.4 MB free).
  **Via browser** carried over from V8 (`/home/starlight/.cache/work/Via.apk`).
  Quick Share must work without a module (V8 used an LSPosed hook — find a baked path).
  All donor app decisions are recorded in §13.
- **Custom partition and system main are separate** — keep the mods in both. Do not repeat
  the V8 mistake where all mods were removed.
- **SELinux: attempt enforcing in v1.** V8 failed after a hard live attempt; the remaining
  work is complete AVC/sepolicy allow rules plus AVB/vbmeta alignment, not a runtime flip.
  Deep-scan V8 evidence (`roms/coloros/logs/2026-11-09-selinux-enforcing-status.md`):
  `system_server` denied `find` on `vendor.qti.hardware.perf::IPerf` and
  `hal_audio_hwservice` → audio deinit → SIGKILL/reboot; EGL_NOT_INITIALIZED was a
  separate crash. Edit sepolicy + file_contexts/fs_config, remove
  `androidboot.selinux=permissive` from cmdline, align vbmeta/AVB, then instrumented flip
  until 60 s stable and CTS SELinuxHostTest passes. 3-strike self-revert is test-only,
  never a shipped module. **Boot-risk gate still wins:** if enforcing breaks boot, revert
  to permissive within the loop — never ship an unbootable v1.
- Integrity: Kaorios Toolbox baked. Target **BASIC + UPI apps working**. Strong integrity is
  not enabled by default.

## 5. STARLIGHT About-page banner (glass video/GIF)

**Goal:** reuse the stock ColorOS 17 About-page version card; show a square 1080×1080
glass banner with centred text `COS 17 | STARLIGHT`. STARLIGHT is the brand; port name
can differ. `C17` about-page banner matches ColorOS 17's own frosted-glass design.

**Under the banner (outside it), small and clean:** show the **real ROM version** (donor
name + release: `CPH2747_17.0.1.201(EX01)` / ColorOS 17.0.1 / `CP2A.260605.016`) and the
**Starlight ROM version** (a proper release-style version). **No "testing"/"v1"/"v2"
labels.** Agent decision: use **`Starlight 1.0`** as the clean release string. All other
About-page details are delegated to the agent. Add developer credit, a **Support
developer** button and a **repo** button linking
`https://github.com/starlightmii`. Do not put these inside the banner art.

**Requirements**
- Video plays **with audio**; GIF / image plays silent. Accepted: mp4, webm, mkv, gif,
  webp, images.
- Audio fades in/out over ~1.5 s using dB-linear + smootherstep (not linear amplitude);
  muted on silent/vibrate, while music is playing, in call, in power-save, thermal
  moderate+, and screen off. Sound only while About is open.
- Loop-seam guard: fade over the tail, fade in after wrap. Master the default clip
  gapless.
- **Long-press / hold on the banner opens a glass-button settings menu.** Double-tap also
  opens the file picker: copy pick into app storage, fall back to default if missing.
- Stored in Settings' **device-protected** storage
  (`/data/user_de/0/com.android.settings/files/starlight`) so it works before first
  unlock. Picks don't consume ROM size.
- **Default banner: DONE (2026-11-19).** Source
  `/home/starlight/Downloads/reze-under-the-cherry-blossoms-chainsaw-man-moewalls-com.mp4`
  (3840×2160, 60 fps, 21.3 s, 102 MB) transcoded to
  `roms/coloros/fixes/starlight-banner/assets/starlight_default.mp4` —
  **1080×1080, 30 fps, H.264 High/AAC, 12.8 MB, 21.3 s**, sha256
  `ce590f7ab1898fd9b30fee4315060ced9e34de45a23b24c7602ba6c4fec79f3c`.
  Verified by extracting frames at 5 s and 15 s: square centre crop correct, subject
  centred, blossoms intact. Original 4K60 kept in Downloads for reference.
- User picks: **up to 2K accepted** (≈2560 px long side). Auto-adapters must handle any
  input: centre-crop to square, scale to 1080, adapt frame rate to 30, GIF/WebP
  downsample, and apply the audio policy automatically. No user manual conversion.
  SD732G decodes H.264/H.265/VP8/VP9; no AV1 hardware decode. Runtime gate via
  `MediaCodecInfo.VideoCapabilities`, not a hardcoded resolution/fps.

**Delivery path (research-verified)**
- Build the engine once. Ship by **repacking the donor `Settings.apk`**: add a
  self-initialising `ContentProvider` + smali classes, then re-sign with **our platform
  key**. This is valid because we ship the whole ROM — no framework patch needed.
  Must keep signing consistent across all `android.uid.system` apps.
- Fallback for art only: RRO overlay (static, zero signature risk). LSPosed/Zygisk
  fallback needs root and is **rejected by §1** (no module dependency).
- Do not guess the fragment class: find the card at runtime by text anchor
  (`ColorOS/OxygenOS 17`) and ancestor width/height; confirm with `uiautomator dump`.
- Hazard: `registerForActivityResult` throws from a hook after STARTED — use
  `startActivityForResult` + hooked `onActivityResult` if hooking.

**Research notes (2026-11-19)**
- Donor confirmed genuine ColorOS 17 / Android 17 global: OnePlus 15 CPH2745 (IN),
  CPH2749 (NA), CPH2747 (EU/GLO), build `17.0.0.102(EX01)`; later `17.0.1.201` IN.
  (GSMArena, OnePlus Community, 9to5Google, Android Authority.)
- Kaorios Toolbox `hzzmonetvn/Kaorios-Toolbox` is the 2.0.4+ fork of
  `Wuang26/Kaorios-Toolbox`; 2.0.6.2 provides **framework.jar + services.jar smali
  patching for Android 13–17** — exactly the baked path we need. Do **not** combine it
  with the `KaoriosHelper` Zygisk module. Configure for BASIC + props + UPI; strong
  integrity stays off (no keybox needed).
- Reforge `KSU-OEM` variant is documented for OEM/ported ROMs (HOS/OOS/COS/RUI),
  ships boot + dtbo, supports EROFS and F2FS compression — matches our kernel choice.
- Live lyrics upstream `Andrea-lyz/ColorOS-Live-Lyrics-Bridge` currently v4.5.3 (same as
  last port's bridge); Providers repo v5 matrix, Metrolist baseline 13.6.1, artwork
  provider v1.0.6 (C17). Check GitHub releases again at build time; bake new versions
  if released.
- No public documentation exists for a ColorOS About-page video banner; the engine
  design above is original work.

## 6. Definition of done

1. Boots both sweet and sweetin from a recovery/sideload ZIP, no bootloop, no data wipe.
2. Every feature in §4 + §5 works from the shipped images with zero modules installed.
3. BASIC integrity + UPI apps verified live; strong integrity not required.
4. Manifest and logs describe every change and test.

## 7. Open questions

**CLOSED (2026-11-19).** Final owner answers:
- Kernel: Reforge KSU-OEM 10112026 is fine; **build a new vendor from the new MIUI Global
  firmware** — do not reuse the V8 vendor wholesale.
- Messages: **no old OnePlus Messages app.** Use the **native ColorOS 17 Messages** from
  this ROM generation (XDA module carries `17.62.50` pulled from ColorOS 17 firmware); if
  it is not available/usable, fall back to **Google Messages**.
- Fully use the new firmware, V8 port, and the other developer's COS 17 ROM for parts and
  inspiration. Goal: a fully working ROM with every last-V8 issue fixed and new features +
  AI working.
- All other Q1–Q13 answers were "all OK" (OEM Messages preferred, no OEM calendar, no
  forced region, baked fixes, SELinux enforcing attempt with fallback, BASIC+UPI only,
  native Quick Share test, keep MSPService/StdSP, use sweet-rom-porting scripts, extract
  Lunaris from V8, final ZIP built on the phone, iterative loop).
- **Starlight Lunaris Dolby:** use the **custom-modified V8 app** (branded "Starlight
  Lunaris Dolby"), recovered from V8 `super.img`; glue in
  `roms/coloros/fixes/lunarisdolby-v2/files/v8/`. Bake that same app into `system_ext` —
  not a stock Lunaris build.
- **Kaorios jars RESOLVED (2026-11-20):** donor `framework.jar`/`services.jar` were patched
  from upstream 2.0.6.2 guide and baked with originals kept in `_glue_system/kaorios/`.
- Continuation report: `roms/coloros/logs/2026-11-20-v2-continuation.md`.
  Remaining signature-dependent items (torch SystemUI, About banner) are staged/blocked,
  not silently dropped.

## 8. Porting principles (from AGENTS.md / PROJECT.md / README / skills)

1. **No fastboot, ever.** Recovery / sideload only. Recovery partition stays untouched.
2. **HOS4 is reference only** — never flash it.
3. **Preserve originals.** Work in `merged/` / `build/`; never overwrite `base/`.
4. **One change at a time:** port → boot/validate baseline → debloat → customise →
   integrate kernel → package. Never stack untested changes.
5. **Manifests over assumptions.** Every replacement, fix, and modification recorded in
   `manifest.yaml`; tests in `logs/`.
6. **Do not guess.** All ROM/kernel/device IDs are UNVERIFIED until checked on the actual
   device metadata.
7. **Preserve SELinux labels, filesystem permissions, AVB metadata** on rebuild. A folder
   of modified files is NOT a valid system.img — use proper repacking tools.
8. **No data wipe** without explicit approval. Ask before any device change/reboot.
9. **Definition of done:** boots to setup wizard without bootloop; core hardware works
   (display/touch, USB, Wi-Fi/BT, audio, calls/SMS, fingerprint, sensors, camera,
   charging, keystore); safe debloat with dependency notes; customisations isolated;
   kernel integrated only after baseline boots; one recovery ZIP with images, installer,
   checksums, instructions, known issues.
10. **ROM-specific fixes live under that ROM's folder.** Shared `tools/` only for
    automation; `skill/` only for procedures.
11. **Tools must accept `--help`** and produce machine-readable output. If a manual task
    is repeated twice, write a tool for it.
12. **Agent coordination:** Pi owns build/device work; OpenCode defaults to research,
    verification, documentation, tooling. Multiple agents only on non-overlapping paths;
    one writer per path. Never commit unless explicitly asked.
13. **Device access:** Termux SSH skill `skill/termux-ssh/SKILL.md`; ADB root available.
    Port `8022`, key `~/.ssh/id_ed25519_termux` (verify current IP/user each session).

## 9. Repository folder map (scanned 2026-11-19)

| Path | Purpose |
|---|---|
| `AGENTS.md` | Agent operating rules (authority over this doc's §8) |
| `PROJECT.md` | Old milestone/status (superseded here) |
| `goal.md` / `goal-v2.md` | Old / new port goal and session state |
| `README.md`, `README.developer.md` | Human-facing overview, developer notes |
| `CHECKSUMS.sha256` | Public release hashes |
| `roms/coloros/` | **This port**: `base/`, `build/`, `fixes/`, `logs/`, manifest/debloat |
| `roms/hyperos/` | HOS4 reference only — `fixes/`, `logs/` |
| `tools/analysis/` | `diagnose-optA.sh`, `fit-check.py`, `rom-info.sh`, `sdat2img.py`, `unpack-dat.sh` |
| `tools/image/` | `erofs-to-ext4.sh`, `unpack-boot.py` |
| `tools/rescued/` | 25 recovered scripts (aod-fix, debloater, cts/pi helpers) — audit before use |
| `tools/README.md` | Tool index |
| `skill/termux-ssh/SKILL.md` | Device connection procedure |
| `docs/device-sweet.md`, `docs/references.md` | Device specs, upstream links |
| `docs/rom-porting-research.md`, `docs/verified-facts.md`, `docs/research/` | Reference research |
| `docs/reports/` | Published reports (IMS, no-boot, PhonePe) |
| `docs/HANDOFF-*.md`, `docs/recovered-session-*.md` | Session handoffs |
| `assets/design/`, `assets/screenshots/`, `assets/screen-recording/` | Branding/media for docs |
| `release/` | Published assets (`starlight-integrity-kit-v1.0/`, `docs/`, `assets/`) |
| `agents/results/` | Task results |
| `sweet-rom-porting/` | Extra scripts + references |
| `.opencode/` | Agent config (node_modules regenerable) |

## 10. Iterative delivery loop (v1 first)

1. **Prebuild:** donor + new MIUI Global firmware + Reforge kernel; apply every known fix
   from the accumulated last-ROM bug lists before the first flash.
2. **Boot-risk gate:** host-verify every image (`fsck.erofs`/`e2fsck`, `lpdump`, hashes,
   installer script), keep MIUI Global firmware + OrangeFox rollback. No flash until clean.
3. **v1 deliverable:** a recovery/sideload ZIP that **boots** and has **UPI/calls/SMS +
   BASIC integrity** working, so the user can use it as a daily driver.
4. **Loop:** user uses vN and reports bugs → fix live as root → verify → copy the fix into
   the build tree → also check whether the donor has a cleaner version → repack vN+1 →
   flash back → repeat.
5. Every iteration: one logical change, recorded in `manifest.yaml` + `logs/`. Never stack
   untested changes; never wipe data.
6. Exit the loop only when every item in §6 Definition of done is met.

## 11. Region strategy (V8 → v2 change)

**V8 behaviour** (`goal.md:110`, `:514-517`): India default + global countries,
timezone `Asia/Kolkata`; `my_product/cust` carried `IN, ID, CN, EUEX, US, RU, JP, MEA,
MX, OCA` and `my_region/global` existed. Region was CN in the v1 base and had to be
flipped. The V8 open item records that region was "fixed" but UPI still failed because
integrity was not working (`goal.md:1330`).

**New donor is already global:** `ro.oplus.pipeline.region=ROW`,
`ro.oplus.image.my_region.type=ROW_all`, `ro.product.locale=en-US`,
`ro.vendor.oplus.radio.sar_regionmark=EUEX`, display id `CPH2747_17.0.1.201(EX01)`.

**Decision (2026-11-19):** **no baked default region.** Users pick region in the OS
startup/setup screen. Preserve the donor's `ROW_all` region config and its setup-wizard
region picker; do not force India, CN, or `Asia/Kolkata`. India remains selectable for
UPI at setup. Verify the donor wizard actually exposes the region choice; if it does not,
report before changing any region props.

## 12. Workspace decisions

- **Donor work happens on the phone** from `/data/DNA/DNA_coloros_17_one_plus_15`.
- **New partitions are built on the phone**, and the **final full ROM ZIP is packed on the
  phone** (PC only for firmware extraction and heavy host-side verification if needed).
- **Firmware extraction / other heavy work on PC if there is space, otherwise on the phone.**
- **All further fixes and reports are saved under `Starlight Ports`.**
- The earlier developer's ColorOS 17 ROM used to build V8 may be used as a reference:
  `/run/media/starlight/Data Storage/StarlightPorts-backup/ColorOS-17-Starlight-V8.zip`.

## 13. Donor app decisions (user, 2026-11-19)

Full donor scan: system 61, system_ext 136, product 45, my_product 173, my_stock 102 APKs.

| Decision | Apps |
|---|---|
| **Keep** | Google / GMS / Play Store, Gboard (`LatinImeGoogle`), Gemini + Lens (`GoogleGemini`, `GoogleLens`) |
| **Replace** | Google Dialer + Google Messages → OEM ColorOS Dialer `my_stock/priv-app/InCallUI` + OEM Messages (still locating the UI app; donor has `system_ext/priv-app/MmsService` and `com.android.mms` overlays/precache only) |
| **Remove** | `Gmail2`, `Maps`, `Photos`, `GoogleWallet`, `GPay3`, `Chrome64`; Facebook (`Facebook-appmanager`, `Facebook-installer`, `Facebook-services`, `del-app-pre/Facebook`) |
| **Keep — AI (locked)** | `AICore`, `AICallAssistant`, `AIUnit`, `AIMemory`, `OBrain`, `aiassistant`, `AIWriter`, `AISeal`, `AndroidSystemIntelligence_Features` + all their props. If space is tight, find creative ways to fit (compress / move / trim non-core), never drop AI core. |
| **Keep — COS features** | AOD, AssistantScreen, FileManager, PhoneManager, Gallery (`OppoGallery2`), Weather (`OppoWeather2`), Melody, ScreenRecorder (`OplusScreenRecorder`), SecurePay, SmartSideBar |
| **Keep — connectivity** | Android Auto (`AndroidAutoStub`), Cast (`HeyCast`), cross-device (`CrossDeviceServicesStub`, `CrossDeviceServiceBroker`, `LinktoWindows`), Quick Share |
| **Browser** | Via (carried from V8); remove CN `Browser` |
| **Installer** | Replace stock ROM installer with **InstallerX Revived from the official repo** (`wxxsfxyzm/InstallerX-Revived`). **Decision: ship latest stable 26.09** (v1 boot-safe gate; 26.11.caccb78 is a pre-release). Downloaded and verified: `roms/coloros/fixes/installerx-revived/files/InstallerX-Revived-online-26.09.apk`, 5.8 MB, sha256 `fe7ac4737885a0426042222e27ed0a637e481e72c742ebe09142fd51448ae85b`, zip test OK. |

**Resolved (2026-11-19):** donor has **no OEM Messages UI** (only `MmsService` + overlays).
Found XDA `OnePlus_Dialer_v3.0.0.zip` carrying **ColorOS 17 Messages 17.62.50** APK —
extract and bake it, remove Google Messages. **Calendar:** donor has no OEM calendar, only
`CalendarGoogle` → remove it; keep `CalendarProvider`. **Theme/lockscreen:** all donor
theme + lockscreen assets kept (KeyguardClockBase 9, KeyguardPersonalityClocks 17,
KeyguardStyleWidget 12, Wallpapers 99, WallpaperChooser 32, decouping_wallpaper styles).
If headroom remains after `mkfs.erofs`, add small useful AI/system apps from the kept lists.

## 14. Deep donor + security scan (2026-11-19)

**Partition sizes (extracted trees):** system 1.1 GB, system_ext 1.5 GB, product 164 MB,
**odm 3.9 GB**, vendor 810 MB, **my_product 4.1 GB**, **my_stock 4.5 GB**, my_region 116 MB,
my_manifest 981 KB, my_bigball/heyap/carrier ~22 KB each, my_engineering 60 KB.
Total ≈16 GB — **far above the 9.12 GB super group**. Heavy trimming/compression mandatory;
use `cust` (1 GiB) for kept apps and EROFS lz4hc; never copy donor odm/my_stock wholesale.

**Donor-marked removable dirs (safe removal list):** `my_product/del-app` (ConsumerIRApp),
`my_product/del-app-pre` (Facebook, GoogleHome, GoogleOne, GoogleFitbit, Drive, Videos,
YTMusic, InstagramStub, GoogleFindMyDevice), `my_stock/del-app` (BackupAndRestore,
EAOnePlusStore, NewSoundRecorder, OPBreathMode, OPForum, OPWidget, OcrScanner,
OplusDocumentsReader, OppoNote2, OppoTranslation, Pictorial, RiderMode).
`system/my_preload` and `system/special_preload` are empty.

**Biggest APKs:** OppoGallery2 394 MB, GoogleVelvet_CTS 332 MB, Browser 311 MB (skip, Via),
Settings 280 MB, WebViewGoogle64 255 MB, OppoNote2 230 MB (del), TrichromeLibrary64 199 MB,
Messages 189 MB, OplusCamera 187 MB, Maps 168 MB (remove), OplusGames 169 MB (skip),
Gmail 166 MB (remove), Photos 161 MB (remove), YouTube 134 MB, KeKeThemeSpace 127 MB.

**Region/security props:** `ro.adb.secure=1`, `ro.oplus.pipeline.region=ROW`,
`ro.vendor.oplus.regionmark=ROW`, **`persist.sys.oplus.region=US`** (baked default — conflicts
with "no default region"; decide whether to remove so the setup wizard chooses).
`ro.secure`/`ro.debuggable` not in these build.props — check boot/default.prop.

**SELinux assets present:** donor has full CIL policy in system/system_ext/product
(`plat_sepolicy.cil`, mapping 31–34, 202404/202504/202604), plus per-partition
`file_contexts`/`property_contexts`/`service_contexts`, and `config/*_file_contexts`
(my_product 552 KB, my_region 166 KB). These must be merged into repacked images with
labels/xattrs preserved. VINTF: odm has many SM8850 AIDL HAL manifests (camera, fingerprint,
NFC, cwb, performance) — trim all incompatible ones.

**Quick Share:** no discrete QuickShare app in donor — it is GMS Nearby. V8 needed an
LSPosed hook; with no modules, test native GMS path first.

**Kaorios 2.0.6.2 baked path (research-verified):** patch `framework.jar` (Instrumentation
newApplication ×2, ActivityThread.handleBindApplication, AndroidKeyStoreSpi.engineGetCertificate)
and `services.jar` (SystemServer.run before final Looper.loop, plus package-name filter);
Android 17 optional Build-field spoof edits; `init.kaorios.rc` + `kaorihelper` at post-fs-data
to spoof `ro.boot.flash.locked=1`, `ro.boot.verifiedbootstate=green`, `ro.secure=1`;
native PIF lib; Toolbox priv-app. Keep one owner per class; verify with upstream scripts.
**Never combine with KaoriosHelper Zygisk module.** Only BASIC/UPI needed — no keybox/strong.

**SELinux enforcing method (research-verified):** boot permissive → exercise device → collect
all AVC denials (`dmesg | grep avc`, `logcat -b all | grep avc`) → fix labels first
(file_contexts/genfs/property) then narrow allow rules → repeat until clean → remove
`androidboot.selinux=permissive` and enforce. AVB `vbmeta flags=3` (verity/verification off)
is independent from SELinux mode. V8 known blockers: `IPerf` + `hal_audio_hwservice`
denials and separate EGL crash.

**Cust base:** V8 `cust.img.zst` found at
`/run/media/starlight/Data Storage/StarlightPorts-backup/verify/cust.img.zst`.

## 15. Headroom fill + no-failure checklist (2026-11-19)

**Filled apps (~220 MB added, ~220 MB margin kept):**

| Source | Apps added back | MB |
|---|---|--:|
| `system_ext` | AccessibilityMenu 3, HTMLViewer 12, OplusMultiApp 11, OplusEyeProtect 14, UXDesign 20, SafeCenter 29, DFS 25, NotificationCenter 36 | 150 |
| `my_stock/del-app` | OPWidget 0.8, BackupAndRestore 30, OPForum 26, RiderMode 13 | 69.8 |
| **Total** | | **219.8 MB** |

Intentionally left out (too big / low value): `PostmanService` 33, `NewSoundRecorder` 65,
`OplusGestureUI` 31, `UpgradeGuide` 38, engineer camera/mode/network 68.
**Space corrected by V2-GAP audit (`2026-11-20-v8-to-v2-gap.md`):** the 8.90 GB figure is
the **uncompressed tree** (8,902,561,414 B), not the packed size. Applying V8's measured
EROFS ratios, estimated **packed total ≈6.44 GB** of 9.126 GB → **~2.69 GB slack**.
EROFS is mandatory; re-adding Velvet (~332 MB) and a camera (~150 MB) is affordable.
The ~220 MB "margin" from the earlier estimate was wrong and is superseded.

**No-failure checklist from 48 last-port failure reports:**

1. **Never downgrade/swap the boot image blindly** — v1 no-boot came from 1.3 → 1.0. Use
   Reforge KSU-OEM, verify EROFS + cmdline, hash every flash.
2. **No unverified raw writes** — recovery ZIP with real installer + `sha256sum -c`;
   host-side `fsck.erofs`/`e2fsck`/`lpdump` before every flash.
3. **VINTF first** — "Internal problem with your device" was a matrix mismatch, not a
   fingerprint. Capture `Vendor interface is incompatible`; never suppress with props.
4. **Clean donor identity** — ODM is first in `property_source_order`; last port leaked
   OnePlus/SM8850. Fix `CPH2745` → sweetin identity before first boot.
5. **IMS binding after boot only** — v1.0 bound the APK in `post-fs-data` and bootlooped;
   signature/`sharedUserId` matters. Baked path must respect this.
6. **Disable crash loops in rc** — `mi_ric_run` + `vendor.atfwd`; runtime `ctl.stop` does
   not survive reboot.
7. **Dolby** — bake DMS HAL rc + correct `seclabel` + matching `audio_effects`; the CPDP
   mismatch caused a 789-crash loop.
8. **CTS/torch needs real code** — stock SystemUI is an empty stub; SystemUI/framework-res
   are platform-signed. Overlays/props cannot fix; bake smali signed with our platform key.
9. **Integrity: BASIC + UPI only** — no keybox/strong chase; do not clear GMS cache or
   repeat Kaorios experiments that broke Play licensing.
10. **Never remove mods from both `cust` and system main** — V8 mistake lost all mods.
11. **Quick Share** — V8 needed a hook; test native GMS Nearby first.
12. **No forced region/timezone** — remove `persist.sys.oplus.region=US`; setup wizard picks.
13. **Record secure flags per image** — V8 had packed `0/0/1` vs live `1/0/1`.
14. **No DSU** — insufficient space/service; per-partition build + host `lpmake`.
15. **One installer only** — V8 second installer boot-crashed; InstallerX 26.09 replaces it.
16. **OTA removal needs About overlay parity** — otherwise the About banner breaks.
17. **SELinux** — labels first, then narrow allows; never add wide `allow self:*`.
18. **PhonePe** — app-side `finishAffinity()`, not an integrity bug.

## 16. Small agent task board (one change per task)

Authority: **Pi** = build/device flashes; **OpenCode** = research, verification, docs, tools.
Order is strict. Each task writes a short report under `roms/coloros/logs/` and updates
`roms/coloros/manifest.yaml`. No task may wipe data or use fastboot.

| ID | Task | Owner | Input → Output | Exit check |
|---|---|---|---|---|
| V2-01 | **Sources + backups** | OpenCode + Pi | donor zip, MIUI fw zip, kernel zip, V8 zip/`/data/DNA/DNA_coloros_17_one_plus_15` → hash table, `backup_partitions.sh` output off-phone | all hashes recorded; backup exists |
| V2-02 | **Extract + compare** | Pi | donor trees (phone), firmware (PC), V8 `super.img` via `lpunpack` (Lunaris, installer, glue) → pristine trees + `compare_trees` delta | `fs_probe.py` on every image; delta report |
| V2-03 | **Feature gate freeze** | OpenCode | donor inventory → `FEATURE_DECISIONS.md` with all rows answered from owner decisions | `feature_inventory.py` has 0 ASK |
| V2-04 | **New vendor glue audit** | OpenCode | new MIUI Global vendor → `ro.vndk.version`, `plat_sepolicy_vers.txt`, VINTF target-level, APEX/mapping needs | `audit_tree.py --vendor` 0 FAIL |
| V2-05 | **Build trimmed trees + merge `my_*`** | Pi | donor trees → system (merged `/my_product`, `/my_stock`, `/my_region`, `/my_manifest`), system_ext, product, odm | `config_sync.py` clean; labels preserved |
| V2-06 | **Bake telephony batch** | Pi | IMS APK + RIL patches + Wi-Fi/BT/call/SMS fixes → baked images; native COS17 Messages or Google fallback | calls/SMS/USSD pass on device |
| V2-07 | **Bake feature batch** | Pi | Kaorios, CTS, torch, About banner, AOD, InstallerX 26.09, Via, Lunaris, theme/lockscreen, perf → baked images | each feature verified live, no module |
| V2-08 | **SELinux attempt** | Pi | AVC collection → policy allow rules + AVB/vbmeta alignment; permissive fallback if boot fails | 60 s enforcing stable or documented fallback |
| V2-09 | **Pack super + ZIP** | Pi | EROFS images, `lpmake` geometry from V8, cust.img.zst, V8 installer layout → `ColorOS17-Starlight-V2.zip` | `fsck.erofs`, `lpdump`, `sha256sum -c` all OK; packed ~6.44 GB, ~2.69 GB slack (corrected) |
| V2-10 | **Pre-flash gate** | OpenCode | `audit_tree.py`, `size_budget.py`, `fs_probe.py`, backup, battery, owner sentence → GO/NO-GO | GO only with all checks green |
| V2-11 | **Flash + iterate** | Pi + owner | v1 flash → user bug reports → one fix → repack → flash back | loop until §6 done; logs per cycle |
| V2-12 | **Release** | OpenCode | final ZIP, README, known issues, checksums, reports | all §6 items met; release documented |

## 17. Final state

The goal is complete. Next action: **V2-01** — verify hashes and take the baseline/backups,
then proceed one task at a time. Do not stack untested changes.

**Live device note (owner, 2026-11-19):** the phone currently runs **Lunaris AOSP** (a
working sweet/sweetin ROM with useful props/configs). V2-01 baseline capture will record it
as the known-good device reference — fstab, kernel config, VINTF/APEX, sensors, camera and
display facts may be used as inspiration/verification. **Do not copy AOSP identity or
framework into the final ColorOS ROM.**
