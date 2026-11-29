# Batch 2 / Agent B — RRO + assets implementation (2026-11-27)

Module: `roms/coloros/fixes/starlight-colorui-unified/`

Scope respected: edited only `rro/build.sh`, `rro/assets/**`, `assets/hold/**`. No edits to
`ctl.sh`, `post-fs-data.sh`, `service.sh`, `package.sh`, `webroot/**`, `assets/theme/**`,
`assets/live/**`, `assets/live_muted/**`. No reboot, no install, no release-zip rebuild.
`system/product/overlay/*.apk` changed only as the requested output of `bash rro/build.sh`.

---

## 1. AUDIO — all nine hold RROs now silent

### 1.1 Sources created / replaced in `assets/hold/`

| Path | Size (B) | Audio streams | Provenance |
|---|---:|---:|---|
| `assets/hold/stock.mp4` | 1,143,303 | 0 | extracted from existing silent `system/product/overlay/StarlightHoldStock.apk` (`res/raw/about_device_easter_egg_video.mp4`), 984x840, 180 frames, 3.000 s, h264 |
| `assets/hold/starlight.mp4` | 13,245,870 | 0 | extracted from existing silent `StarlightHoldStarlight.apk`, 1080x1080, 1650 frames, 55.000 s, h264 |
| `assets/hold/galaxy.mp4` | 12,533,940 | 0 | replaced the 27,458,098 B AAC-bearing file with silent `assets/hold_full/galaxy.mp4` (same video, audio stripped) |

`assets/hold_full/*.mp4` (7 files, 10,851,540–56,158,193 B) were already silent — unchanged.
`assets/live/` and `assets/live_muted/` were not modified; all `live_muted/*` and `live/default.mp4`
probe 0 audio, the other 7 `live/*` still carry AAC and were left alone (banner audio is intentional).

### 1.2 `rro/build.sh` changes

- Added `FFPROBE=${FFPROBE:-ffprobe}` (line 9).
- `build_hold()` (lines ~108–113) now:
  - fails loudly on a missing source (was: silent skip), so all 9 RROs must build;
  - runs `ffprobe -v error -select_streams a ...` on the source and aborts if any audio stream is present.
- All 9 `build_hold` sources are zero-audio: `hold/stock`, `hold/starlight`, `hold_full/{galaxy,base,material,big,pui_v2,pui_v3,pui_material}`.

### 1.3 Build + per-APK verification

`bash rro/build.sh` completed: 9 About + 9 Hold APKs built, all signed and `targetSdkVersion='37'`.
Each embedded video was extracted with `unzip -p <apk> res/raw/about_device_easter_egg_video.mp4`
and probed with ffprobe:

| APK (`system/product/overlay/`) | APK bytes | embedded video bytes | video streams | audio streams |
|---|---:|---:|---:|---:|
| StarlightHoldStock.apk | 1,151,409 | 1,143,303 | 1 | **0** |
| StarlightHoldStarlight.apk | 13,255,089 | 13,245,870 | 1 | **0** |
| StarlightHoldGalaxy.apk | 12,542,385 | 12,533,940 | 1 | **0** |
| StarlightHoldBase.apk | 22,475,185 | 22,466,253 | 1 | **0** |
| StarlightHoldMaterial.apk | 13,844,913 | 13,833,697 | 1 | **0** |
| StarlightHoldBig.apk | 56,168,881 | 56,158,193 | 1 | **0** |
| StarlightHoldPuiV2.apk | 18,506,161 | 18,497,644 | 1 | **0** |
| StarlightHoldPuiV3.apk | 10,863,025 | 10,851,540 | 1 | **0** |
| StarlightHoldPuiMaterial.apk | 17,346,993 | 17,336,949 | 1 | **0** |

**Failures: none.** Local rebuilds are silent (device-installed APKs remain audio-bearing until repackage/reinstall).

---

## 2. THEMES — verified, not rebuilt (no source)

- 35 APKs in 7 packs (`base` 2, `material` 6, `normal` 6, `v1` 6, `v1_setting` 6,
  `v1_systemui` 6, `v2` 3); sizes 8,339–40,416,485 B.
- `aapt2 dump badging` parsed **35/35** successfully. All are static RROs
  (`isStatic=true`, `priority=1`, `versionCode=1`) with `minSdkVersion=31`,
  **`targetSdkVersion=36`, `compileSdkVersion=31` (codename 12)** — none targets SDK 37.
- "Works" check: device (read-only) reports `com.android.systemui.overlay` `STATE_ENABLED`,
  `mPriority=61`, `mBaseCodePath=/product/overlay/SystemUI.apk`; Batch 1 / Agent 1 recorded 25
  successful + 18 failed IDMAP mappings on this CO17/SDK 37 ROM. So APKs install/enable but many
  advertised colour resources do not resolve. This is a resource-name mismatch, not an APK parse failure.
- `apksigner verify` on samples (`base/Launcher.apk`, `material/Setting.apk`, `v2/BannerSet.apk`)
  reports **DOES NOT VERIFY — APK Signature Scheme v3 CHUNKED_SHA256 digest mismatch** (pre-existing,
  also noted by Agent 1; Android still loads them here).
- **No build source exists**: `/tmp/opencode/colorui_merge/build_unified.py` is explicitly
  `DEPRECATED` and only copies prebuilt APKs from `/tmp/opencode` overlay folders; the repo has no
  theme `res/`+manifest source (only unrelated `overlay-src` dirs). `/tmp/opencode/ax/*` are
  apktool *decode* artifacts, not build sources. Per instruction, no theme APK was fabricated or rebuilt.
- **Fingerprint check: clean.** Across all 35 APKs: 0 filenames containing `fingerprint`,
  0 manifest/package/target strings containing `fingerprint`, 0 APK entry names containing
  `fingerprint`. No theme pack ships a fingerprint overlay.
- Release zip (`release/Starlight-ColorUI-Unified-v2.0.zip`, 895,110,797 B) contains 35 theme APKs;
  **35/35 md5-identical** to `assets/theme/`. So they are not stale/mismatched *relative to the
  working tree*, but they are SDK 36 and carry the v3 signature mismatch.

---

## 3. ABOUT CLEAR — last frames visible, all rebuilt

`rro/assets/clear/variants/*/about_device_top_video_last_frame_17.png` were already the regenerated
bright frames (526,489–1,140,966 B, all 1080x1080). Mean brightness = PIL `convert("L")` mean / 255:

| Variant source PNG | Bytes | Mean brightness |
|---|---:|---:|
| variants/base/... | 526,489 | 0.3874 |
| variants/big/... | 856,706 | 0.4092 |
| variants/default/... | 574,381 | 0.3970 |
| variants/galaxy/... | 976,613 | 0.7151 |
| variants/material/... | 844,972 | 0.5919 |
| variants/pui_material/... | 674,049 | 0.4222 |
| variants/pui_v2/... | 754,586 | 0.3240 |
| variants/pui_v3/... | 1,140,966 | 0.3270 |

One extra failure found and fixed: the generic `rro/assets/clear/about_device_top_video_last_frame_17.png`
used by `StarlightAboutClear.apk` was dark (76,708 B, brightness **0.0911**, RGB). It was replaced
with the regenerated visible `variants/default` frame (574,381 B, brightness 0.397). `bash rro/build.sh`
was then re-run so all 9 About APKs embed current frames.

| APK (`system/product/overlay/`) | APK bytes | embedded last-frame PNG bytes | Mean brightness |
|---|---:|---:|---:|
| StarlightAboutClear.apk | 582,339 | 505,357 | **0.3970** |
| StarlightAboutdefault.apk | 729,795 | 505,357 | 0.3970 |
| StarlightAboutbase.apk | 1,065,667 | 498,069 | 0.3874 |
| StarlightAboutbig.apk | 1,405,635 | 839,107 | 0.4092 |
| StarlightAboutgalaxy.apk | 1,639,107 | 966,731 | 0.7151 |
| StarlightAboutmaterial.apk | 1,712,835 | 814,961 | 0.5919 |
| StarlightAboutpui_material.apk | 1,442,499 | 673,952 | 0.4222 |
| StarlightAboutpui_v2.apk | 1,462,979 | 734,818 | 0.3240 |
| StarlightAboutpui_v3.apk | 1,401,539 | 1,113,273 | 0.3270 |

All 9 embedded frames are 1080x1080 and **> 0.1** brightness. Embedded PNGs are slightly smaller
than the source PNGs because aapt2 recompresses resources; pixels are identical. **Failures: none.**

---

## 4. Remaining caveats (out of scope / for the release owner)

1. `package.sh` was not run and the zip was not rebuilt: the 18:11 release zip still contains the
   old audio-bearing hold APKs and near-black last frames. Repackaging + reinstall is required.
2. Device-installed APKs are unchanged (no install/reboot performed).
3. `ctl.sh hold custom:*` still copies imported MP4s verbatim with audio (Batch 1 / Agent 3 guardrail);
   outside this agent's ownership.
4. Theme APKs cannot be upgraded to SDK 37 without upstream source (or a deliberate resource-name
   rebuild against ColorOS 17), and the v3 signature mismatch needs a re-sign step if they are rebuilt.
