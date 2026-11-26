# Remaining mods — cust.img vs post-ROM (2026-11-05, V8/V9 pass)

Scope: research + read-only scans. **No device changes, no tree changes, no flashing.**
Question: which collected mods are safe to bake into a custom `cust.img`, and
which must stay post-release KSU/LSPosed modules?

Method:
- Re-verified the live device over adb (`dd89fda1`) with read-only commands.
- Scanned `My Collected data/` (all APK/ZIP) and `/sdcard/Download/Nekogram/`
  (34 unique CN COS17 packages; 44 entries = 36 APK files incl. 2 duplicate copies + 8 images).
- Decoded each APK manifest host-side with `aapt2` (streamed only
  `AndroidManifest.xml`, nothing written to the device).
- Cross-checked `roms/coloros/manifest.yaml` and every `fixes/*/manifest.yaml`.
- Web-checked AOSP priv-app/allowlist rules, ColorOS 17 AI stack, LSPosed modules.

---

## 0. Bottom line

**The decisive finding of this pass:** the V8 release image is a full merged
tree that already contains **`/my_stock/app` (58 dirs), `/my_stock/priv-app`
(49), `/my_stock/non_overlay/app` (OBrain), `/my_product/app` (7) and
`/my_product/priv-app` (14)**. Six of the eight apps in the current 430 MB
`cust` image are duplicated there (Aod, ARCore, Colorx, DigitalWellBeing,
FileEncryption, OplusOperationManual). **Only GCamera (225.8 M) and Gboard
(67.8 M) are unique to `cust`.**

| Decision | Items |
|---|---|
| **Bake into `cust.img`** (static, non-privileged, no boot-critical code) | **GCamera + Gboard only** as the proven base; **Metrolist 13.6.3**, **FrostKeys 2.5.7**, **IR Remote 17.0.35**, **Documents 17.1.34**, **Weather 17.9.10**, **Translate 17.3.4** as the new leaf apps |
| **Optional bake** (needs one runtime grant or user choice) | Oxygen LiveAlert 1.0.0 (12.7 M, `WRITE_SECURE_SETTINGS`), FrostKeys (user must select the IME), Translate (CN cloud) |
| **Drop from cust** (already in V8 `/my_stock`) | Aod, ARCore, Colorx, DigitalWellBeing, FileEncryption, OplusOperationManual — keep only if the owner wants a belt-and-braces fallback (≈133 M) |
| **KSU overlay** (needs priv-app path, platform signer, or system UID) | **AI Service Engine (`com.oplus.aiunit`), Breeno (`com.heytap.speechassist`), Breeno Memory (`com.oplus.aimemory`), Shortcuts (`com.coloros.shortcuts`)**; Battery 1.3.7, MiuiCamera, AOD fix, dt2w, live lyrics |
| **LSPosed** (Xposed hooks) | ColorDuo, ColorOS Live Lyrics Bridge + Provider-Metrolist, **Rove24 ColorOS-Assistant-Restore** (C17), Google search box, AiRetouchUnlock |
| **Skip / user APK only** | Notes (283 M), Music/Melody, Email, Health, Browser/Pictorial, stores/games, wrong-SoC thermal zips, icon packs, speed tests, WeType, System-Launcher, soundpanel |

No AI app qualifies as a plain `/oem/app` item: every AI package is a service
tier, a priv-app, or a headless component. `cust` stays a small, boot-safe app
store; the AI unlock belongs in the post-release KSU module, as the user planned.
**Do not remove or disable any AI APK or feature config already in V8** — the
KSU module only *adds* the four missing packages.

---

## 1. Verified ground truth (2026-11-05, adb read-only)

| Fact | Verified result |
|---|---|
| Device | `dd89fda1`, sweet hardware, COS17 CN donor identity |
| cust block | `cust -> /dev/block/sda33`, size **1073741824** (1 GiB) |
| cust mount | `/dev/block/sda33 on /oem type ext4 (rw,seclabel,relatime)` |
| cust filesystem | **430M size, 425M used, 4.9M avail, 99%** |
| `/oem` layout | `app/`, `cust/` (empty), `etc/`, `lost+found/` — **no `priv-app/`** |
| `/oem` labels | `u:object_r:system_file:s0`; dirs 755, APKs 644, root:root |
| PM scan | 8 app dirs on disk; `pm list packages -f` resolves **7** to `/oem/app` — Colorx is shadowed by a newer `/data/app` 17.0.33 (vs `/oem` 17.0.22) |
| `/oem/etc` | `cust_apps_config`, `business.prop`, `pre_install.appsflyer`, … |
| consumer IR | `pm list features` -> **`android.hardware.consumerir`**; `/vendor/lib64/hw/consumerir.default.so` present |
| AI call | `com.oplus.aicall` **17.7.11** at `/my_product/priv-app/AICallAssistant`, PRIVILEGED |
| AI call perms | `CAPTURE_AUDIO_OUTPUT`, `MODIFY_PHONE_STATE`, `READ_PRIVILEGED_PHONE_STATE` all **granted=true** |
| AISeal host | `/system/bin/aisealhostservice` exists (976 KB). APK **not installed on the live boot**, but **present in V8** at `/my_stock/priv-app/AISeal` |
| Breeno | `com.heytap.speechassist` **NOT installed on the live boot and NOT in V8** (removed in TASK-003) |
| AI engine | `com.oplus.aiunit` **NOT installed on the live boot and NOT in V8** (removed in TASK-003) |
| AON | `com.aiunit.aon` 17.0.05 installed at `/my_product/app/AONService`; `AONService` is in V8 `/my_product` |
| V8 AI present | `AISeal` (priv-app), `AIWidgets`, `AIWriter`, `COSA`, `FloatAssistant`, `BaseOcrScanner`, `AssistantScreen`, `ColorAccessibilityAssistant` (app); `AICallAssistant` (my_product/priv-app) |
| V8 AI missing | `AIUnit`, `HeyTapSpeechAssist`, `AIMemory`, `Shortcuts`, `OcrScanner`, `AIPaper` (the last two are optional AI Scan/Paper) |

### Current `/oem/app` (other developer's 431 MB cust image)

| App | Package | Size (dir) |
|---|---|---:|
| GCamera | com.google.android.GoogleCameraEngR18F1 | 225.8 M |
| LatinImeGoogle | com.google.android.inputmethod.latin | 67.8 M |
| Aod | com.oplus.aod | 43.9 M |
| OplusOperationManual | com.coloros.operationManual | 26.8 M |
| Colorx | com.oplus.colorx | 22.3 M |
| DigitalWellBeing | com.coloros.digitalwellbeing | 22.4 M |
| FileEncryption | com.oplus.encryption | 16.2 M |
| ARCore | com.google.ar.core | 1.1 M |

`du -sh /oem/app` -> **425 MiB**. Eight dirs exist, but only **seven** win the
package scan: the `/oem` Colorx is 17.0.22 and loses to the newer
`/data/app` 17.0.33. That is **version-based data-app replacement**, not proof
of partition scan order; the `/my_stock` vs `/oem` precedence is still open.

**V8 image note:** six of these eight (all except GCamera and LatinImeGoogle)
are also present in V8 `/my_stock`. The cust copy is therefore redundant in the
release image; see §2.5.

Each base app has `oat/` (and Aod a `lib/`) already; new apps do not need it.

### APK signers seen in this pass

| Cert SHA-256 (first bytes) | Apps | Meaning |
|---|---|---|
| `E4:98:02:40:…` | Battery, AI Call Assistant, AI VoiceScribe | **Oplus platform cert** (Battery has `sharedUserId=android.uid.system`) |
| `B0:A9:BB:FC:…` | AI Service Engine (aiunit), IR Remote | Oplus app cert, **not** platform |
| `C9:30:5E:E3:…` | AISeal | Oplus app cert, **not** platform |

---

## 2. What is already in the port (do not duplicate)

| Fix | Manifest status | Venue |
|---|---|---|
| IMS radio HIDL | testing / dual-SIM verified | super (system) |
| LunarisDolby v2 | applied-to-v2-tree | super (product/priv-app + vendor cfg) |
| FixVideos | applied-to-v2-tree | super (codec XMLs) |
| Google Play Store | applied-to-v2-tree | super |
| InstallerX Revived | applied-to-v2-tree | super |
| Camera cutout mask | built-verified-tree-applied | super (overlay) |
| STS framework RRO | tree-applied-pending-boot | super |
| CTS role fix | staged — apply blocked in DSU | super |
| About branding/banner/GitHub | runtime-applied / tree-applied | super (Settings) |
| Charging animation | applied-v2-tree-not-boot-tested | super |
| Torch variable | applied-to-v2-tree | super |
| System updates removal | tree-baked | super |
| GSIDFix | dsu-boot-verified | KSU module |
| MiuiCamera | prepared / **parked** | KSU (not baked) |
| AiRetouchUnlock | deferred-post-rom | LSPosed |
| Camera tint fix | **not-applicable-108mp-unit** | not applied |

`debloat.yaml` lists no per-package removals; TASK-003 removed 15 CN APK dirs
from `my_stock` (AIUnit, HeyTapSpeechAssist, OplusGames + game engine, Pictorial,
AIMemory, KeKeMarket, KeKeUserCenterAccount, Browser, Instant, AssistantScreen,
ColorDirectService, dmp, TasWallet, CloudService), keeping permissions/sysconfig.

**Correction to the earlier draft:** `com.heytap.colorfulengine` **was** in
TASK-003, and the V8 image does **not** contain it (removed from
`my_stock/priv-app`). It is still visible on the *live* boot because that boot
uses a different, older `/my_stock` tree. Likewise `AssistantScreen` was in
TASK-003 but V8 still ships it (`/my_stock/app`) because V8 was rebuilt from the
donor, not from the TASK-003 tree. Live-device `pm path` is therefore **not**
evidence of V8 contents; all V8 claims below were read from the merged image
with `dump.erofs`.

---

## 2.5 Donor → V8 removal inventory (read from the V8 merged image)

Sources:
- Donor: `/data/DNA/DNA_DNA_PORT_ROM/` — extracted OnePlus/OPPO COS17 tree
  (`my_stock` is **metadata-only**: APKs are 0-byte, so sizes marked *prev* come
  from the earlier full-image read and are indicative).
- V8: `/data/DNA/DNA_V8_MERGED/images/system.img` — 4,493,127,680 B merged
  rootfs; `dump.erofs --path=/ --ls` shows `system`, `system_ext`, `product`,
  `my_*`, `odm`, `vendor` and an empty `/oem`.
- The live `dd89fda1` boot uses a **different, older** `/my_stock`
  (17 app / 28 priv-app / 9 del-app), so live `pm path` is not V8 truth.

Counts: `my_stock/app` 59 → 58 (7 removed, 6 promoted from del-app);
`my_stock/priv-app` 57 → 49 (8 removed); `my_stock/del-app` 33 → 0
(6 promoted, 27 dropped); `my_product/app` 8 → 7 (2 removed, 1 added: Via);
`my_product/priv-app` 12 → 14 (PlayStore, Velvet added).

### A. Removed from the system partitions (17)

| Dir | Partition | Size | What it is | Cust-safe? | Verdict |
|---|---|---|---:|---|---|
| AIMemory | my_stock/app | 70.8 M | Breeno memory / AI | No | KSU AI module |
| Browser | my_stock/app | 272.3 M* | CN browser | No | Skip; Via is baked |
| CloudService | my_stock/app | n/a | Oplus cloud sync | No | Account/cloud |
| ColorDirectService | my_stock/app | n/a | Direct-service shim | No | Skip |
| Instant | my_stock/app | 22.7 M | Instant-card framework | No | Skip |
| Pictorial | my_stock/app | 151.0 M* | AI gallery/pictorial | No | Skip |
| TasWallet | my_stock/app | n/a | Wallet | No | Skip |
| AIUnit | my_stock/priv-app | 107.2 M | AI Service Engine | No | KSU AI module |
| ColorfulEngine | my_stock/priv-app | 41.4 M | Theme/color engine | No | Deliberately removed |
| Cota | my_stock/priv-app | n/a | OTA client | No | Updates removed |
| HeyTapSpeechAssist | my_stock/priv-app | 176.4 M | Breeno assistant | No | KSU AI module |
| KeKeMarket | my_stock/priv-app | n/a | OPPO app store | No | Play Store is baked |
| KeKeUserCenterAccount | my_stock/priv-app | n/a | Account provider | No | Skip |
| OplusGames | my_stock/priv-app | n/a | Game center | No | Skip |
| dmp | my_stock/priv-app | 96.5 M | Search/data-mining | No | Privacy removal |
| OplusCamera | my_product/app | 168 MiB | Oplus camera | No | Crashes on port; GCamera is baked |
| SogouInput_U_Product | my_product/app | 96 M | Sogou IME | No | Gboard/FrostKeys |

\* size from the earlier full-image read; the current donor tree is metadata-only.

### B. Donor `del-app` — 33 entries

**Promoted to V8 `my_stock/app` (6):** Calculator2, Calendar, Clock, FileManager,
NewSoundRecorder, OppoCompass2. Already baked — do not duplicate in cust.

**Dropped (27):**

| Dir | Size | What it is | Verdict |
|---|---:|---|---|
| AIPaper | 78.8 M | AI paper/notes | KSU optional |
| BackupAndRestore | 51.9 M | Backup/restore | Skip (system integration) |
| BrowserVideo | n/a | Video browser | Skip |
| FamilyGuard | n/a | Parental controls | Skip |
| FinShellWallet | n/a | Wallet | Skip |
| Gamecenter | n/a | Games | Skip |
| Health | 220.8 M | Health | Skip (size/sensors) |
| KeKeThemeSpace | n/a | Theme component | Skip (`KeKeOplusThemeStore-CN` remains) |
| KeKeUserCenterMember | n/a | Account member | Skip |
| Melody | 28.6 M | Music widget | Skip (Metrolist) |
| Music | 78.3 M | Music player | Skip (Metrolist) |
| OPBreathMode | 57.1 M | Breath training | Skip |
| OPPOStore | n/a | OPPO store | Skip (Play Store) |
| OcrScanner | 116.6 M | AI Scan | KSU optional |
| OplusDocumentsReader | 125.5 M | **Documents** | **Add to cust** |
| OplusEmail | 38.8 M | Email | Skip (Gmail) |
| OplusQuickGame | n/a | Quick game | Skip |
| OppoNote2 | 283 M | Notes | Skip (too big) |
| OppoTranslation | 105.9 M | **Translate** | **Optional add** |
| OppoWeather2 | 78.6 M | **Weather** | **Add to cust** (service only in V8) |
| PhoneManagerLite | n/a | Phone manager | Skip (SecurityGuard) |
| RiderMode | n/a | Riding mode | Skip |
| Shortcuts | 27.5 M | AI shortcuts | KSU AI module |
| SoftsimRedteaRoaming | n/a | eSIM roaming | Skip |
| TickService | n/a | Ticketing | Skip |
| Tips | 11.0 M | Tips | Skip |
| UPTsmService | n/a | TSM service | Skip |

### C. Consequences for the release

- **6 of the 8 current `/oem/app` apps are already in V8 `/my_stock`**
  (Aod, ARCore, Colorx, DigitalWellBeing, FileEncryption,
  OplusOperationManual). Only GCamera and Gboard are unique to cust.
- V8 has real user-facing **gaps**: no Weather UI, no Notes, no Music, no Email,
  no Documents, no Translate, no Health, no theme-space, no game center, no
  OPPO store. Weather/Documents/Translate are the only gaps worth filling in
  cust; Music/Email are covered by Metrolist/Gmail; Notes is 283 M.
- Everything else is either deliberately removed, CN-account-bound, a
  storage-heavy novelty, or belongs in the KSU AI module.

---

## 3. Safety model for `/oem/app` (why most candidates fail)

`/oem` is the OEM partition. AOSP scans `app/` and (on supported builds)
`priv-app/`; on **this** ROM only `/oem/app` is proven (8 dirs, 7 resolved
packages, no `/oem/priv-app`). Apps there are **normal system apps, not
privileged**.

Therefore an app is cust-safe only if **all** of these hold:

1. It is a leaf/user-facing app (launcher activity), not a background service.
2. It requests no `signature`/`signature|privileged` permission and no
   `sharedUserId=android.uid.system`.
3. It has no boot-critical receiver/service and no dependency on a CN account,
   Oplus AI HAL, or a system service that is absent.
4. Its package name is not already present in `system`, `system_ext`,
   `product`, `my_product`, `my_stock`, `my_bigball`, `odm` or `/data`.
   AOSP scans `system` → `system_ext` → `product` → `vendor` → `odm` → `oem`,
   so `/oem` is last and a duplicate normally loses to the earlier copy. Oplus
   inserts its `my_*` partitions in its own order; **the exact position of
   `my_stock` relative to `oem` is not empirically established on this build**.
   The live boot has no duplicate to test, and reading framework code did not
   yield a definitive order. Treat any duplicate as "one copy wins, the other
   is inert" and verify with `pm path` after flashing.
   **Exception:** replacing an APK that already lives in `/oem/app` with a
   newer build of the same package is a legitimate update, not a duplicate —
   but only if the `/oem` copy is the one that wins.
5. It does not need `/oem/priv-app` (unproven on this build).

Anything needing privileged permission, platform signature, shared UID, or a
system-service host belongs in a **KSU overlay module** (mount into
`/system/priv-app` or `/my_product/priv-app` + matching
`etc/permissions/privapp-permissions-*.xml`), not in cust.

---

## 4. `My Collected data/` — decision matrix

| Item | Size | In-port status | KSU/LSPosed needed? | Safe in cust? | Verdict |
|---|---:|---|---|---|---|
| `Metrolist.apk` 13.6.3 | 24 M | not in manifest | No | **Yes** (leaf app) | **Bake (recommended)** |
| `com.orion.kboard_2.5.7` (FrostKeys) | 29 M | Q8 approved | No | **Yes** (leaf IME) | **Bake optional** |
| `base.apk` = Oxygen LiveAlert 1.0.0 | 12.7 M | not in manifest | No | **Yes** (needs one `pm grant WRITE_SECURE_SETTINGS`) | Optional |
| `ColorDuo-0.5.1.apk` | 2.5 M | not in manifest | **LSPosed** (`DuoHook`) | No | Post-ROM LSPosed |
| `开启谷歌搜索框_2.0.apk` | 12 K | goal Q7 | **LSPosed** (`HookInit`) | No | Post-ROM LSPosed |
| `ColorOS-Live-Lyrics-Bridge-v3.7.3` | 7.3 M | goal #5 defer | **LSPosed** (API 102) | No | Post-ROM LSPosed (use upstream v4.5.3, C17) |
| `LyricProvider-Metrolist-v3.7.3` | 1.5 M | — | **LSPosed** (`xposed_init`) | No | Post-ROM LSPosed |
| `AiRetouchUnlock_1.0.apk` | 4.2 M | fix `deferred-post-rom` | **LSPosed** | No | Post-ROM LSPosed |
| `Oplus-Assistant.apk` 1.0.4 | 17 M | goal Q6 #14 skip | **LSPosed** + GSA | No | Skip; use **Rove24 ColorOS-Assistant-Restore** (explicit C17 + Circle-to-Search) instead |
| `Battery.apk` 1.3.7 | 24.9 M | TASK-013 | No, but **platform-signed + system UID** | **No** | Replace `system_ext/app/Battery` or KSU overlay |
| `LunarisDolby [Port v2.0].zip` | 14.6 M | applied-to-v2-tree | No | No (priv-app + DMS HAL) | Already in product |
| `LunarisDolby.apk` loose | 47.8 M | older build | No | No | Ignore; use zip |
| `MiuiCamera_6.8…` | 198.9 M | parked (Q7) | KSU | No | Parked |
| `sweetin_camera_tint_fix.zip` | 7.0 M | **N/A (108 MP unit)** | No | No | Do not bake (conflict) |
| `AOD_Fix_HOS4.zip` | 138 K | goal #1 | recovery/KSU | No | Recovery/KSU (user decision) |
| `FixVideos_X_Tg_Ig.zip` | 167 K | applied-to-v2-tree | No | No | Already baked |
| `dt2w_module.zip` | 1 K | goal #12 | **KSU** | No | KSU |
| `Permissiver_GKI2.zip` | 1.3 M | goal #17 | **KSU** | No | KSU optional |
| `Vulkan Optimized 2.0.zip` | 71 K | Q6 #8 try | **KSU** | No | KSU |
| `Another Smooth UI 7.2.zip` | 182 K | Q6 #10 try | **KSU** | No | KSU |
| `Encore Tweaks 4.6.zip` | 143 K | Q6 #9 try | **KSU** | No | KSU |
| `Battery Honey 7.1.zip` | 613 K | Q6 #11 try | **KSU** | No | KSU |
| `BatteryOptimizer_v1.0.zip` | 19 K | Q6 #11 try | **KSU** | No | KSU |
| `EnforcerGKI.zip` | 1.3 M | not in manifest | **KSU** | No | KSU optional |
| `Shizurei Thermal v1.55.zip` | 129 K | Q6 #13 skip | KSU | No | Skip |
| `Disable Thermal Helio/Dimensity.zip` | 12 K | wrong SoC | KSU | No | Skip |
| `Glass_Wave v4.0.0.apk` | 114 M | — | No | No (icon pack) | User app / skip |
| `ElbowHitColor 2.2.0.apk` | 39 M | — | No | No (visual demo) | Skip |
| `HyperSpeed.apk` 1.3.0 | 69 K | Q6 #9 try | No | No (speed test) | User app / skip |
| `Fill And Clear RAM 1.6.0` | 5.7 M | — | No | No (ads) | Skip |
| `阿巴巴输入法` (WeType 3.3) | 172 M | — | No | No (size/privacy) | Skip |
| `System-Laucher-17.3.9` | 79.6 M | Q6 #6 no | No | No | Reject |
| `soundpanel-1.2.4` | 2.1 M | Q6 #16 skip | No | No | Skip |
| `apex.zip` (VNDK 30–33) | 91 M | 35/35 apex already synced | No | No | Not needed |
| `dna_english_extensions.zip` | 7.3 M | DNA tooling | No | No | Tooling |
| `google apps permissions.zip` | 10 K | Q7 | No | No (product/etc) | product partition, not cust |
| `SystemUI_moudle_Template.zip` | 9 M | template | No | No | Tooling |
| `vndk30.zip` | 24 K | covered by apex sync | No | No | Skip |
| `aod-fix.sh`, `Limit-Charging-Fix.sh`, `Oplus-debloater.sh`, `Super-Boot-DTBO-Dump.sh` | <5 K | tooling | No | No | Tooling |

### 4.1 Items found but not mod candidates

- `api` (1 KB): **not read** — project rule forbids printing/copying secrets
  from `My Collected data/api`. Excluded from analysis and from any report copy.
- `Big Research on Porting roms` (15 KB): notes document, not an APK/module.
- `mio kitchen it is a tool google it.txt` (0 B): empty placeholder.
- `My Collected data/Cos 17 apps cn/` (empty) and the five APKs in
  `~/.local/share/Trash/files/` (AI Call Assistant, AI Service Engine,
  AI VoiceScribe, AISeal, IR Remote): byte-for-byte duplicates of Nekogram
  entries already in the §5 table. No new candidate.
- No additional safe cust candidate was found in the collection. The only
  plausible additions remain the Colorx update, IR Remote, and Documents.

---

## 5. NEW: `/sdcard/Download/Nekogram/` — 34 unique CN COS17 packages

These are **updates to CN system apps**, not user mods. Most are already present
on this boot (system or `/data/app`). For a real system copy, a second copy in
`/oem/app` is a duplicate. For a `/data`-only copy, `/oem/app` would win after a
wipe — but most of those are system-tier and lose their privileged permissions
as plain `/oem` apps, so they belong in a KSU overlay instead (see the
persistence check below).

> Note: the repo folder `My Collected data/Cos 17 apps cn/` is now **empty**.
> Its five APKs (AI Call Assistant, AI Service Engine, AI VoiceScribe, AISeal,
> IR Remote) were moved to `~/.local/share/Trash/files/` at 12:51–12:53 on
> 2026-11-05 (read-only analysis used the Trash copies). Identical copies remain
> in `/sdcard/Download/Nekogram/`. Nothing was restored or deleted by this task.

### Live-boot persistence check (NOT the V8 image)

`pm path` on 2026-11-05 shows the 34 updates are **not** one group. This table
describes the **live boot only**; several "missing" packages are present in V8
(see §2.5 and the corrected rows below).

| Persistence class | Count | Packages |
|---|---:|---|
| Real system copies (survive data wipe) | 9 | aicall (`/my_product/priv-app`), colorfulengine, uiengine, livepicker, obrain, telephony, blur, screenrecorder, sharescreen |
| `/data`-only updates (vanish on data wipe) | 13 | colorx, mediaturbo, personality.clocks, cast, screenshot, dmp, mcs, translate, wallpapers, uxdesign, weather2, owork, keyguard.style.widgets |
| Missing entirely | 12 | aiunit, accessibilityassistant, aiseal, consumerIRApp, speechassist, aimemory, shortcuts, beaconlink, documentsreader, games, gamesettings, instant.card |

The `/data`-only group is present **only because this DSU shares the host
`/data`**. A clean flash or data wipe removes it, and `cust.img` does not
restore it. Those apps are also system-tier (privileged/media permissions), so
they must go into a **KSU overlay mounted at their original `my_product` /
`my_stock` path** (or back into `super`), not `/oem/app`. The "already
installed" column below therefore means "present on this boot", not "present in
the release image".

| APK (Nekogram) | Package | Size | On device now | Tier / blocker | Cust verdict |
|---|---|---|---:|---|---|
| AI Call Assistant 17.7.15 | com.oplus.aicall | 48.2 M | live `/my_product/priv-app` 17.7.11; **V8 `/my_product/priv-app/AICallAssistant`** | priv-app, platform cert, CAPTURE_AUDIO_OUTPUT | **No** — already in V8; update is optional/risky |
| AI Service Engine 17.0.36 | com.oplus.aiunit | 107.2 M | missing (TASK-003 removed) | priv-app, 208 services, AI perms | **No** — KSU priv-app |
| AI VoiceScribe 17.1.26 | com.coloros.accessibilityassistant | 42.7 M | **V8: `/my_stock/app/ColorAccessibilityAssistant`** (live: missing) | already baked | **No** — already in V8, leave untouched |
| AISeal 17.1.5 | com.oplus.aiseal | 3.4 M | **V8: `/my_stock/priv-app/AISeal`** (live: missing, host binary present) | already baked; MANAGE_VIRTUAL_MACHINE is `signature\|development\|preinstalled` | **No** — already in V8, do not duplicate |
| IR Remote 17.0.35 | com.oplus.consumerIRApp | 36.1 M | **not in V8**; live: missing | **leaf app, launcher, IR hw present** | **Bake (recommended)** |
| Breeno 13.3.8 | com.heytap.speechassist | 176.4 M | missing (TASK-003) | assistant service, targetSdk 31 | No — KSU AI module |
| Breeno Memory 17.4.8 | com.oplus.aimemory | 70.8 M | missing (TASK-003) | AI service, launcher | No — KSU AI module |
| Breeno Shortcuts 17.6.4 | com.coloros.shortcuts | 15.1 M | missing | AI service, launcher | No — KSU AI module |
| BeaconLink 17.2.10 | com.oplus.beaconlink | 26.7 M | **V8: `/my_stock/app/BeaconLink`** (live: missing) | system service, privileged perms | No — already in V8 |
| Colorful Engine 17.0.49 | com.heytap.colorfulengine | 41.4 M | **not in V8** (live only); removed by TASK-003 | system service | No — deliberately removed; do not re-add |
| Diverse engine 13.8.14 | com.oplus.uiengine | 13.3 M | /my_stock/app | UI engine | No — already present |
| Documents 17.1.34 | andes.oplus.documentsreader | 125.7 M | **not in V8**; live: missing | **leaf app, no privileged perms, no boot receiver** | **Bake (recommended)** |
| Game Assistant 10.44.5 | com.oplus.games | 159.4 M | missing (Q4) | system service | No |
| Gaming 17.0.32 | com.coloros.gamesettings | 30.5 M | missing | system service | No |
| Graphics Enhancement 17.0.33 (x2) | com.oplus.colorx | 23.4 M | `/oem` 17.0.22 + `/data` 17.0.33; **V8 `/my_stock/app/Colorx`** | already baked in V8; no services/boot/privileged | **No** — do not add a third copy; replace `/oem` only if it is proven to win |
| Intelligent Service Framework | com.nearme.instant.card | 22.7 M | missing (Q13) | Instant family, shared UID | No |
| MediaTurbo 17.00.019 | com.oplus.mediaturbo | 6.8 M | live `/data`; **V8 `/my_stock/priv-app/MediaTurbo`** | system service, shared UID | No — already in V8 |
| Motion wallpaper selector | com.android.wallpaper.livepicker | 34.1 M | live `/my_stock/app`; **not in the V8 my_stock list** | system UI | Skip; verify only if live wallpapers matter |
| OBrain 17.0.24 | com.oplus.obrain | 5.3 M | **V8 `/my_stock/non_overlay/app/OBrain`** | AI service, shared UID | No — already in V8 |
| PersonalityClocks 17.00.060 | com.oplus.keyguard.personality.clocks | 16.9 M | live `/data`; V8 `system_ext` `KeyguardPersonalityClocks` | keyguard integration | No — already in V8 |
| Phone Call/SMS Storage | com.android.providers.telephony | 1.8 M | /system_ext/priv-app | **core provider** | **Never** |
| PostEffect 17.0.8 | com.oplus.blur | 1.2 M | /system_ext/priv-app | SF blur service | No — already present |
| Screencast 17.0.020 | com.oplus.cast | 17.5 M | live `/data`; **V8 `/my_stock/priv-app/HeyCast`** | system, CAPTURE_AUDIO_OUTPUT | No — already in V8 |
| Screen recording 17.6.6 | com.oplus.screenrecorder | 16.3 M | **V8 `/my_stock/priv-app/OplusScreenRecorder`** | INTERNAL_SYSTEM_WINDOW | No — already in V8 |
| Screen sharing 17.0.45 | com.coloros.sharescreen | 35.9 M | **V8 `/my_stock/app/ShareScreen`** | system service | No — already in V8 |
| Screenshot 17.9.0 | com.oplus.screenshot | 57.9 M | live `/data`; **V8 `/my_stock/priv-app/Screenshot`** | WRITE_MEDIA_STORAGE | No — already in V8 |
| SearchService 17.18.30 (x2) | com.oplus.dmp | 96.5 M | **not in V8** (live `/data` only) | data-mining service (Q13 remove) | No — deliberately removed; do not re-add |
| System Messages 5.37.28 | com.heytap.mcs | 28.8 M | live `/data`; **V8 `/my_stock/app/MCS`** | push service, shared UID | No — already in V8 |
| Translate 17.3.4 | com.coloros.translate | 108.1 M | **not in V8** (live `/data` only) | leaf app, DUMP only, no boot receiver | **Bake (optional, CN cloud)** |
| Wallpapers 17.04.0060 | com.oplus.wallpapers | 111.2 M | live `/data`; **V8 `/my_stock/priv-app/Wallpapers`** | system app | No — already in V8 |
| Wallpapers & style 17.0.20 | com.oplus.uxdesign | 18.9 M | live `/data`; V8 `system_ext` `UXDesign` | system app | No — already in V8 |
| Weather 17.9.10 | com.coloros.weather2 | 78.6 M | **not in V8** (live `/data` only; only `OppoWeatherService` is baked) | leaf app, DUMP only, 2 boot refs | **Bake (recommended)** |
| Web Access to Device 17.5.0 | com.oplus.owork | 17.3 M | live `/data`; **V8 `/my_stock/app/OWork`** | system service | No — already in V8 |
| Keyguard style widgets 17.00.060 | com.oplus.keyguard.style.widgets | 11.6 M | live `/data`; V8 `system_ext` `KeyguardStyleWidget` | keyguard integration | No — already in V8 |

**Bottom line:** for the V8 image the cust-safe additions are **IR Remote,
Documents, Weather, Translate, Metrolist, FrostKeys and LiveAlert** — the six
gaps/leaf apps that are *not* already in `/my_stock` or `/my_product`.
AISeal/AIWidgets/AIWriter/COSA/FloatAssistant/BaseOcrScanner/AI
Call/ColorAccessibilityAssistant/BeaconLink/OBrain are **already in V8** and
must be left untouched; AIUnit/speechassist/AIMemory/Shortcuts are the KSU
module. Colorx is already in V8 — do not add a third copy. Everything else is a
privileged service, a duplicate, a `/data`-only update that vanishes on wipe, or
a skip.

---

## 6. AI features — why they are a KSU module, not cust

ColorOS 17's AI is a **system stack**. The important correction is that **V8
already contains most of it**:

| Layer | V8 status |
|---|---|
| AON (`com.aiunit.aon`) | **present** — `/my_product/app/AONService` |
| AI Seal (`com.oplus.aiseal`) | **present** — `/my_stock/priv-app/AISeal` |
| AI Call (`com.oplus.aicall`) | **present** — `/my_product/priv-app/AICallAssistant` |
| AI Widgets / Writer / COSA / FloatAssistant | **present** — `/my_stock/app` |
| OCR base (`com.coloros.baseocrscanner`) | **present** — `/my_stock/app/BaseOcrScanner` |
| Assistant Screen / Accessibility Assistant | **present** — `/my_stock/app` |
| AI Service Engine (`com.oplus.aiunit`) | **missing** (TASK-003) |
| Breeno (`com.heytap.speechassist`) | **missing** (TASK-003) |
| Breeno Memory (`com.oplus.aimemory`) | **missing** (TASK-003) |
| Breeno Shortcuts (`com.coloros.shortcuts`) | **missing** (donor del-app) |
| AI Scan / AI Paper (`com.oplus.ocr`, `com.oplus.aipaper`) | missing (optional) |

**The KSU module must therefore only *add* the four missing packages** (AIUnit,
HeyTapSpeechAssist, AIMemory, Shortcuts) — it must not remove or replace the
present AI APKs or their feature configs. The user's "AI via KSU" plan is
compatible with the V8 image exactly because the framework half is already
there; the module is a completion, not a rebuild.

Two constraints remain:

1. `com.oplus.aiunit` declares ~208 services and AI-only permissions; a normal
   `/oem/app` copy would start them without the allowlist and crash-loop. It
   must be mounted as a **priv-app** (`/my_stock/priv-app/AIUnit`) with its
   `privapp-permissions-*.xml`.
2. Breeno + AIMemory + Shortcuts are CN-account/cloud-gated. Expect the UI to
   appear but cloud answers to fail outside a CN account; that is a data
   dependency, not a boot risk.

**Recommended path (post-release, one module):** mount AIUnit and
HeyTapSpeechAssist into `/my_stock/priv-app`, AIMemory into `/my_stock/app`,
Shortcuts into `/my_stock/app` (or its preinstall path), plus the matching
permission XMLs. Size ≈ 382 MB. Do **not** put any of it in cust.

---

## 7. Recommended `cust.img` contents

Rebuild the ext4 at **1000–1024 MB** (1 GiB partition), not 430 MB.

### Lean image (recommended)

Only the two apps that are **not** in V8 anywhere:

| Item | Size | Risk | Why |
|---|---:|---|---|
| GCamera | 225.8 M | low | The camera that actually works on this port; not in V8 |
| Gboard (LatinImeGoogle) | 67.8 M | low | Default IME; not in V8 |
| **Base subtotal** | **293.6 M** | | |
| Metrolist 13.6.3 | 24.1 M | low | Leaf player; no boot-critical receiver; prerequisite for Provider-Metrolist lyrics |
| FrostKeys 2.5.7 | 29.3 M | low | Q8-approved IME; additive to Gboard; user selects it |
| IR Remote 17.0.35 | 36.1 M | low | Non-privileged launcher; IR HAL present; 5 services, no boot receiver |
| Documents 17.1.34 | 125.7 M | low-medium | Fills V8's missing document viewer/editor (`FileManager` itself is already baked); 94 services, 2 receivers, no boot receiver |
| Weather 17.9.10 | 78.6 M | low-medium | Fills V8's missing weather UI (only `OppoWeatherService` is baked); 2 boot refs |
| Translate 17.3.4 | 108.1 M | medium | Fills a gap; CN cloud; no boot receiver |
| Oxygen LiveAlert 1.0.0 | 12.7 M | low | Leaf app; needs one adb `WRITE_SECURE_SETTINGS` grant, else inert |
| **Total** | **708.2 M** | | ~316 M headroom in 1 GiB |

### Fallback image (keep the 6 duplicates)

If the owner wants a belt-and-braces copy of the apps that also exist in
`/my_stock` (Aod, ARCore, Colorx, DigitalWellBeing, FileEncryption,
OplusOperationManual, ≈133 M), add them and the total becomes **≈841 M**
(≈183 M headroom). They are harmless but are likely shadowed; verify with
`pm path` before assuming the `/oem` copy won.

Do **not** add: any AI APK already in V8, the four missing AI packages
(KSU), system-tier CN services from `/data` as plain `/oem` apps, Xposed
modules, Battery, MiuiCamera, camera tint fix, or a third Colorx copy
(V8 already ships Colorx in `/my_stock`; the Nekogram 17.0.33 APK is only
useful if the owner decides the `/oem` copy must be the winner).

**Aod decision (per user):** AOD belongs to the later KSU/recovery module.
V8 already provides `Aod` in `/my_stock`, so dropping the `/oem` copy does
**not** remove AOD from the running system; the KSU module replaces it when
tested. Keep the lean image.

**Tested vs inspected:** only GCamera and Gboard are proven on this port. The
seven additions are safe-by-inspection (no boot-critical receiver, no
privileged permission, no platform signature), but none has been boot-tested in
cust yet. Boot the lean image once and launch each app before release; a broken
leaf app cannot bootloop the ROM.

### Build/verify recipe (for the build task, not started)

1. `mke2fs -t ext4 -b 4096 -L cust <1000M image>`; populate a staging tree
   `app/<Name>/<Name>.apk` (0755 dir, 0644 APK, root:root).
2. Strip NULs from the configs first (verified read-only: the on-device
   `/data/DNA/DNA_V2_FINAL/config/cust_file_contexts` is 4954 B / 79 lines /
   **79 NUL bytes** — every line ends `\0\n`). Copy them to the host and run
   `tr -d '\000'`.
3. `e2fsdroid -e -a /cust -f <staging> -S <ctx> -C <fs_config> <image>`.
   The mountpoint argument is **`/cust`, not `/oem`** — the context file is
   written as `/cust/app/...` while the image itself contains `/app/...`
   (e2fsdroid prefixes the lookup path). Test-proven host-side on 2026-11-05:
   `-a /oem` aborts with "No such file or directory searching for label
   "/oem""; `-a /cust` writes `/app/Test/Test.apk` with mode 0644, uid/gid 0,
   label `u:object_r:system_file:s0`.
4. Every new path needs a `/cust/...` line in both configs, or e2fsdroid aborts.
   Update `cust_info` from `451432448` (the old 430 MiB build) to the new
   filesystem size (`1073741824` for a 1 GiB image).
5. `img2simg` + `zstd`; flash to `/dev/block/bootdevice/by-name/cust` in the
   recovery ZIP (mirror the `package_unsparse_file` path used for super).
6. Verify after boot:
   - `pm list packages -f | grep /oem` — every baked app must resolve to `/oem`.
   - `pm path com.oplus.aod com.google.ar.core com.oplus.colorx
     com.coloros.digitalwellbeing com.oplus.encryption
     com.coloros.operationManual` — records whether `/my_stock` or `/oem`
     wins the duplicate scan.
   - `pm path com.metrolist.music com.orion.kboard com.oplus.consumerIRApp
     andes.oplus.documentsreader com.coloros.weather2 com.coloros.translate`
     — all six must resolve to `/oem`.
   - `ls -Z /oem/app`, `df -h /oem`, then launch each baked app once.

---

## 8. Risks / open decisions

1. **Base apps in cust** — V8 already provides 6 of the 8 in `/my_stock`
   (Aod, ARCore, Colorx, DigitalWellBeing, FileEncryption,
   OplusOperationManual); only GCamera and Gboard are cust-unique. The lean
   image drops the 6, which also removes the release's dependence on the other
   developer's copies. GCamera/Gboard still need owner approval (the no-reuse
   rule names the v2 *system* tree; cust is a separate decision).
2. **Aod** — user decision: KSU/recovery. V8 `/my_stock` already ships Aod, so
   dropping the `/oem` copy does **not** remove AOD from the running system;
   the KSU module replaces it when tested. Do not keep the `/oem` Aod "just in
   case" unless the owner wants the fallback image.
3. **Prompt vs goal.md conflict** — goal.md Q6/Q10 says AOD/Battery/live
   lyrics are integrated in the first build; the 2026-11-05 instruction says
   leave them for KSU/recovery. This report follows the prompt as the newer
   decision and does not edit goal.md.
4. **Battery** — platform-signed (`E4:98…`) with `sharedUserId=android.uid.system`;
   cannot run from `/oem/app`. Deliver as a `system_ext/app/Battery` replacement
   (KSU overlay) or drop the rebrand.
5. **`/oem/priv-app`** — AOSP supports an OEM priv-app dir, but this ROM only
   proves `/oem/app`. Do not rely on it; use a KSU overlay for privileged apps.
6. **AVB / verity** — verified read-only on 2026-11-05:
   `ro.boot.verifiedbootstate=orange`, `ro.boot.flash.locked=0`; there is no
   `vbmeta_cust` and `cust` is absent from `ro.product.ab_ota_partitions`;
   `/oem` mounts as a plain ext4 block device (no `dm-*` mapping). A rebuilt
   cust image is therefore not verified at boot — but keep the existing
   recovery-ZIP flow and do not touch vbmeta.
7. **Duplicate scan order (unresolved)** — `/oem` is last in AOSP's standard
   order, but Oplus's `my_*` insertion point is not verified. V8 ships 6 of the
   8 cust apps in `/my_stock`; either copy can win and the loser is inert. This
   is why the lean image omits the 6. Verify after flash with the `pm path`
   command in §7; if `/oem` loses, the cust copies cost space only.
7a. **AI must not be removed** — V8 already contains AISeal, AIWidgets,
   AIWriter, COSA, FloatAssistant, BaseOcrScanner, AICallAssistant and
   AONService. The KSU module only *adds* AIUnit / speechassist / AIMemory /
   Shortcuts. Do not delete or disable any baked AI APK or feature XML.
7b. **V8 user-facing gaps** — Weather, Documents, Translate, Notes, Music,
   Email, Health, theme-space, game center and OPPO store are absent. The lean
   image fills Weather/Documents/Translate; Metrolist covers Music and Gmail
   covers Email; Notes is 283 M and skipped.
8. **Camera tint conflict** — goal.md says apply; the fix manifest says N/A for
   the 108 MP HM2 unit. Unresolved; do not bake.
9. **LSPosed on Android 17** — needs JingMatrix Vector 2.2 + ZygiskNext/NeoZygisk.
   All Xposed mods (ColorDuo, Google search box, live lyrics, AiRetouchUnlock)
   depend on this being stable first.
10. **Web note:** the maintained ColorDuo on the LSPosed repo is
    `io.github.chorusfruit_233.colorduo` **0.3.13** (ColorOS 17 battery/Wi-Fi/
    signal); the collected `io.github.colorduo` 0.5.1 is a different package.
    Verify which one the user wants.
11. **Live lyrics version:** the collected Bridge v3.7.3 is a C16-era build.
    The current upstream is **v4.5.3**, which explicitly adds ColorOS 17
    (C17) support and still needs root + LSPosed libxposed API 102. Ship the
    latest Bridge + `Provider-Metrolist` matched to Metrolist 13.6.x, not the
    collected 3.7.3 trio. This stays LSPosed, never cust.

---

## 9. Web research notes (2026-11-05)

- AOSP privileged-permission allowlist: priv-apps must live on a system image
  partition (`/system`, `/system_ext`, `/product`, `/vendor`), and each
  partition's `/etc/permissions/privapp-permissions-*.xml` only grants apps on
  the same partition. Without the allowlist, privileged apps fail to start.
  (source.android.com/docs/core/permissions/perms-allowlist)
- Android package scanning includes the OEM partition `app/` (and `priv-app/`
  where present); `/data/app` is scanned last, so system copies win.
- ColorOS 17 AI is a system stack (AI Service Engine, Breeno/XiaoBu, Persona X,
  AI Mind); OPPO documents CN-only/account/cloud gating for several features.
  (oppo.com newsroom; pandaily.com; gizmochina.com)
- **Breeno/XiaoBu is China-only**; global ColorOS 17 uses AI Mind Pilot with
  Gemini/ChatGPT/Manus and still requires an account + internet for cloud
  features. That is why the AI APKs are a CN-gated KSU experiment, not a
  guaranteed win, and why they must not sit in `cust`. (OPPO community +
  coloros17.com AI feature notes, 2026)
- LSPosed repo lists ColorOS 17 modules (AOD Notify, ColorDuo 0.3.13, Zafiro /
  BVoice for Breeno), all LSPosed-only. (modules.lsposed.org)
- MiuiCamera ports require priv-app + native libs/config; APK-only installs
  crash. This matches the parked status. (macmyths.com, thracium.net)
- ColorOS 17 launched in China around **2026-09-17**; CN builds carry
  Breeno/XiaoBu, while global builds use "AI Mind Pilot" (Gemini/ChatGPT/Manus)
  and still require an account. This is the strongest argument to keep the AI
  stack out of cust and CN-gate expectations in the KSU module.
- **Rove24/ColorOS-Assistant-Restore** explicitly lists ColorOS 17 and
  Circle-to-Search support; the collected `Oplus-Assistant.apk`
  (`io.github.andrea_lyz.assistrestore` 1.0.4, target 35) is a C16-era build.
  Use the Rove24 module for the assistant restore.
- New LSPosed candidates verified on the module repo: **FCMFix ColorOS**
  (C16/C17 push fix) and **coogle** (C17-only Google-ify). Neither is a cust
  item; both belong to the post-ROM LSPosed set.
- Upstream CN C17 app dump (Telegram @oneoxygenos) lists AI Scan
  (`com.coloros.baseocrscanner`, 5.9 M), AI Widgets (`com.oplus.aiwidgets`,
  3.8 M), AI Writer (`com.oplus.aiwriter`, 31.8 M), Assistive Ball, App Cloner
  and Breeno Keyboard (102.8 M). AI Scan/Widgets/Writer are already baked in
  V8; the rest are service/widget tier and are not in the collection.
- `/product/overlay/partition_order.xml` (Qualcomm) sets *overlay* precedence
  `system < system_ext < product < vendor < oem < odm`. It does **not** define
  package scan order, so it does not settle the `/my_stock` vs `/oem` question.

---

## State

task: remaining-mods-cust (V8/V9 re-run, re-verified 2026-11-05)
status: done (research only; no device/tree changes)
last_verified: 2026-11-05 — adb `dd89fda1` read-only:
  `mount | grep cust` -> `/dev/block/sda33 on /oem ext4 rw`;
  `blockdev --getsize64 /dev/block/by-name/cust` -> 1073741824;
  `df -h /oem` -> 430M size / 425M used / 4.9M avail / 99%;
  `du -sh /oem/app` -> 425M; 8 dirs, 7 resolve to /oem (Colorx shadowed by
  /data/app 17.0.33 vs /oem 17.0.22);
  `ls /sdcard/Download/Nekogram` -> 36 APK files + 8 images = 34 unique;
  `pm path` classification -> 9 system / 13 data-only / 12 missing;
  signer check -> Battery, AICall, VoiceScribe = E498 (platform),
  aiunit + IR Remote = B0A9, AISeal = C930;
  manifest checks -> IR Remote (5 svc, 1 rcv, no boot, launcher),
  Documents (94 svc, 2 rcv, no boot, launcher), Metrolist/FrostKeys safe;
  `/system/bin/aisealhostservice` present; com.aiunit.aon present;
  no vbmeta_cust; /oem plain ext4 (no dm-verity).
new_verified_this_pass:
  `dump.erofs --path=/ --ls /data/DNA/DNA_V8_MERGED/images/system.img`
  -> merged rootfs, 4,493,127,680 B, includes system/system_ext/product/my_*/odm;
  V8 my_stock/app=58, priv-app=49, non_overlay/app=OBrain, del-app=0;
  V8 my_product/app=7, priv-app=14; `/oem` empty in the merged image;
  donor tree `/data/DNA/DNA_DNA_PORT_ROM/` is metadata-only (0-byte APKs);
  live /my_stock is a different older tree (17 app / 28 priv-app / 9 del-app);
  donor→V8 removed 7 app + 8 priv-app + 2 my_product/app; 6 del-app promoted;
  V8 still has AISeal/AIWidgets/AIWriter/COSA/FloatAssistant/BaseOcrScanner/
  AssistantScreen/ColorAccessibilityAssistant/AICallAssistant/AONService;
  V8 lacks AIUnit/HeyTapSpeechAssist/AIMemory/Shortcuts/dmp/OcrScanner/AIPaper;
  `pm path` for the 6 base apps on live all resolve to /oem (no duplicate there,
  so the /my_stock-vs-/oem precedence is still unverified).
next_step: owner decisions on (a) lean cust (708 M: GCamera+Gboard+Metrolist+
  FrostKeys+IR+Documents+Weather+Translate+LiveAlert) vs fallback 841 M with
  the 6 duplicates, (b) confirm GCamera/Gboard reuse, (c) approve the four
  missing AI packages as one KSU module, (d) Battery/MiuiCamera/AOD/dt2w stay
  KSU/recovery.
