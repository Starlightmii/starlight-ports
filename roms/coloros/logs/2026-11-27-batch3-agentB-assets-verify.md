# Batch 3 / Agent B — independent RRO + assets verification (2026-11-27)

READ-ONLY audit. No module file, device state, package, zip, install, reboot or rebuild was touched.
Only this report was written. Prior logs read first: batch1 agent1/2/3 and batch2 agentA/B/C
(`2026-11-27-batch1-agent1-pui-themes.md`, `...agent2-bootlogo.md`, `...agent3-audio.md`,
`...batch2-agentA-backend.md`, `...agentB-rro-assets.md`, `...agentC-webui-docs.md`).

Module: `roms/coloros/fixes/starlight-colorui-unified/`
Tools: `unzip`/`zipinfo`, `ffprobe`, Python 3 + PIL 12.3.0 + numpy 2.5.5, `sha256sum`/`md5sum`.
All inspected APKs are the working-tree copies in `system/product/overlay/` (mtime 19:52).

Overall verdict: **all six tasks PASS; no blocking mismatch found.** Two cosmetic anomalies noted
(§4, §5).

---

## 1. Nine `StarlightHold*.apk` — embedded easter-egg video

Entry probed: `res/raw/about_device_easter_egg_video.mp4`, extracted verbatim with Python `zipfile`,
then `ffprobe -show_entries stream=codec_type,codec_name,width,height,duration`.
Pass criterion: `audio_streams == 0` **and** `video_streams == 1`.

| APK | APK bytes | embedded video bytes | video | audio | codec / dims | duration | result |
|---|---:|---:|---:|---:|---|---:|---|
| StarlightHoldStock.apk | 1,151,409 | 1,143,303 | 1 | **0** | h264 984x840 | 3.000 s | PASS |
| StarlightHoldStarlight.apk | 13,255,089 | 13,245,870 | 1 | **0** | h264 1080x1080 | 55.000 s | PASS |
| StarlightHoldGalaxy.apk | 12,542,385 | 12,533,940 | 1 | **0** | h264 1080x1080 | 14.500 s | PASS |
| StarlightHoldBase.apk | 22,475,185 | 22,466,253 | 1 | **0** | h264 1080x1080 | 23.467 s | PASS |
| StarlightHoldMaterial.apk | 13,844,913 | 13,833,697 | 1 | **0** | h264 1080x1080 | 14.600 s | PASS |
| StarlightHoldBig.apk | 56,168,881 | 56,158,193 | 1 | **0** | h264 1080x1080 | 60.400 s | PASS |
| StarlightHoldPuiV2.apk | 18,506,161 | 18,497,644 | 1 | **0** | h264 1080x1080 | 20.767 s | PASS |
| StarlightHoldPuiV3.apk | 10,863,025 | 10,851,540 | 1 | **0** | h264 1080x1080 | 11.800 s | PASS |
| StarlightHoldPuiMaterial.apk | 17,346,993 | 17,336,949 | 1 | **0** | h264 1080x1080 | 19.100 s | PASS |

**9/9 PASS — 0 audio streams, 1 video stream each.** All APK and
embedded-video sizes are byte-identical to Batch 2 / Agent B's reported rebuild, so those APKs are
the current silent set, not the old audio-bearing device-installed set.

Silent stock / starlight / galaxy replacements in `assets/hold/` (the sources Batch 2 created):

| Source | bytes | video | audio | codec / dims | duration | result |
|---|---:|---:|---:|---|---:|---|
| `assets/hold/stock.mp4` | 1,143,303 | 1 | **0** | h264 984x840 | 3.000 s | SILENT — matches embedded Stock |
| `assets/hold/starlight.mp4` | 13,245,870 | 1 | **0** | h264 1080x1080 | 55.000 s | SILENT — matches embedded Starlight |
| `assets/hold/galaxy.mp4` | 12,533,940 | 1 | **0** | h264 1080x1080 | 14.500 s | SILENT — byte-identical to `hold_full/galaxy.mp4` |

All three embedded videos are byte-identical in size to these silent sources; the AAC-bearing
originals are gone from the working tree. Confirmed.

---

## 2. Nine `StarlightAbout*.apk` — embedded last-frame brightness

Entry: `res/drawable/about_device_top_video_last_frame_17.png`. Brightness = PIL
`convert("L")` mean / 255. Pass criterion: **> 0.1**.

| APK | APK bytes | PNG bytes | dims | brightness | result |
|---|---:|---:|---|---:|---|
| StarlightAboutClear.apk | 582,339 | 505,357 | 1080x1080 | 0.3970 | PASS |
| StarlightAboutdefault.apk | 729,795 | 505,357 | 1080x1080 | 0.3970 | PASS |
| StarlightAboutbase.apk | 1,065,667 | 498,069 | 1080x1080 | 0.3874 | PASS |
| StarlightAboutbig.apk | 1,405,635 | 839,107 | 1080x1080 | 0.4092 | PASS |
| StarlightAboutgalaxy.apk | 1,639,107 | 966,731 | 1080x1080 | 0.7151 | PASS |
| StarlightAboutmaterial.apk | 1,712,835 | 814,961 | 1080x1080 | 0.5919 | PASS |
| StarlightAboutpui_material.apk | 1,442,499 | 673,952 | 1080x1080 | 0.4222 | PASS |
| StarlightAboutpui_v2.apk | 1,462,979 | 734,818 | 1080x1080 | 0.3240 | PASS |
| StarlightAboutpui_v3.apk | 1,401,539 | 1,113,273 | 1080x1080 | 0.3270 | PASS |

**9/9 PASS. min = 0.3240 (`pui_v2`), max = 0.7151 (`galaxy`).** All frames 1080x1080. Values match
Batch 2 / Agent B exactly; no near-black frame remains.

---

## 3. Theme APK presence / hash — `assets/theme` vs `system/product/overlay`

- `assets/theme/`: **35 APKs in 7 packs** (base 2, material 6, normal 6, v1 6, v1_setting 6,
  v1_systemui 6, v2 3).
- `release/Starlight-ColorUI-Unified-v2.0.zip`: all **35 theme APKs present, 35/35 md5-identical**
  to `assets/theme/` (re-verified this batch; confirms Batch 2's claim).
- `system/product/overlay/` can hold only **one** theme at a time (APK basenames collide across
  packs). Currently staged: **`material`**, 6 APKs. Each staged APK SHA-256 matches
  `assets/theme/material/` exactly:

| Staged APK | bytes | sha256[:16] | match in assets/theme |
|---|---:|---|---|
| Battery.apk | 12,567 | c12e565e9888e1a3 | material (also identical in normal/v1/v1_setting/v1_systemui) |
| Launcher.apk | 107,107 | 04ad4d70580d07d2 | **material only** |
| Notificationmanager.apk | 12,794 | cc5a9dfa2103b960 | material (+ 4 others) |
| PhoneManager.apk | 12,567 | 9736a75d3b375e93 | material (+ 4 others) |
| Setting.apk | 40,416,485 | 1c083cd8650f64ae | **material only** |
| SystemUI.apk | 17,463 | e79db2f75707e057 | material (+ v1_systemui) |

`Launcher.apk` and `Setting.apk` uniquely identify `material`; per-set exact match is 6/6 for
material (base 0/2, normal 3/6, v1 3/6, v1_setting 3/6, v1_systemui 4/6, v2 0/3 — those extra
"matches" are only shared identical files, not a full set).

**Mismatches: none.** Note the "all 35 in both locations" condition is structurally impossible in
`system/product/overlay` (one active theme by design); all 35 are present in `assets/theme` and in
the release zip, and the 6 currently staged are hash-clean.

Fingerprint scan of all 35 theme APKs: **0** filenames containing "fingerprint", **0** zip entries
containing "fingerprint", **0** XML resources containing the string. **Clean** — no theme pack ships
a fingerprint overlay, consistent with Batch 1 / Agent 1 (the 22 fingerprint overlays are stock
`/product/overlay` files).

---

## 4. Boot animation variants (8)

All eight variants have both `bootanimation.zip` and `rbootanimation.zip`; every zip passes
`zipfile.testzip()`; every `desc.txt` parses; all sampled frame dimensions sane.

| Variant | boot bytes | rboot bytes | desc W/H/FPS | segments | frames / sampled dims | result |
|---|---:|---:|---|---|---|---|
| oneplus | 1,776,049 | 141,701 | 1080x2400 @60 (g 0 0) | p part0, p part1 | 133+88, 1080x2400 | PASS |
| oppofx | 9,425,128 | 360,733 | 1080x2400 @60 (g 0 0) | p part0, p part1 | 142+86, 1080x2400 | PASS |
| cherry_blossom | 16,569,705 | 4,391,832 | 1272x423 @30 (g 0 706) | p part0, p part1 | 62+62, 1272x423 | PASS |
| huiyeji | 3,126,256 | 811,458 | 1272x423 @30 (g 0 706) | p part0, p part1 | 60+60, 1272x423 | PASS |
| redminote | 2,623,125 | 2,623,125 | 1080x2400 @24 (g 0 0) | p part0 | 84, 1080x2400 | PASS |
| rog | 1,573,463 | 1,573,463 | 1080x2400 @30 (g 0 0) | p part0 | 81, 1080x2400 | PASS |
| tachibana | 83,214,670 | 83,214,670 | legacy `1080 2400 60` | c part0/1/2 | 169+336+0, 1080x2400 | PASS* |
| gemini | 76,735,300 | 76,735,300 | 1080x2400 @60 (g 0 0) | c0,c1,p120,p1,p0 | 1+259+1+37+122=420, 1080x2400 | PASS |

**ROG centering (independent re-check):** 81 frames, 76 non-black (luma > 20). Centroid x mean
**563.7** (screen centre 540, +23.7 px), y mean **1179.6** (centre 1200, -20.4 px), ranges
x 479.1–660.8 / y 1109.7–1235.3. Logo is centred — the old top-right corner defect is gone. Matches
Batch 1 / Agent 2's verdict (their threshold gave 544.7 / 1185.4).

**Tachibana specs:** legacy (no `g ` prefix) `1080 2400 60`, three `c 1 0` segments, 505 JPEG
frames all 1080x2400, both zips byte-identical.
**Gemini specs:** `g 1080 2400 0 0 60`; `c 1 1 part0` (1 frame), `c 1 0 part1` (259),
`p 120 0 part2` (1), `p 1 0 part3` (37), `p 0 0 part4` (122) = 420 PNG frames, all 1080x2400,
both zips byte-identical.

Cosmetic anomalies (non-blocking):
1. Tachibana `desc.txt` declares `part2` but `part2/` contains **0 frames** (empty dir entry only)
   — a dangling segment; harmless at playback.
2. `redminote/` contains loose extracted leftovers (`desc.txt`, `part0/` with 84 JPGs) beside the
   two zips; not inside the zips and not packaged by `desc` logic. Harmless clutter.
3. `cherry_blossom` / `huiyeji` use a 1272x423 design with y-offset 706 on a 1080x2400 screen
   (wide/short banner layout, internally consistent W/H/frames). Reported as spec, not an error.

---

## 5. `assets/live` vs `assets/live_muted` vs `assets/hold_full`

All video streams are h264 **1080x1080**; every file has exactly 1 video stream.

| Dir | files | audio-bearing | silent | codecs / dims | durations |
|---|---:|---:|---:|---|---|
| `assets/live` | 8 | **7** (AAC 48 kHz stereo, ~125–129 kbps) | 1 (`default.mp4`) | h264 1080x1080 | 4.000–60.400 s |
| `assets/live_muted` | 8 | **0** | 8 | h264 1080x1080 | identical to `live` counterparts |
| `assets/hold_full` | 7 | **0** | 7 | h264 1080x1080 | identical to `live` counterparts |

Per-name durations match across `live` → `live_muted` → `hold_full` (base 23.467, big 60.400,
galaxy 14.500, material 14.600, pui_material 19.100, pui_v2 20.767, pui_v3 11.800 s), confirming
the muted/hold files are the same videos with the audio track removed, not different content.

Anomalies:
- `assets/live/default.mp4` is already silent (3,424,941 B) and `live_muted/default.mp4` is
  byte-identical to it — expected, not a defect.
- The 7 audio-bearing `live/*` are **intentional** (banner audio when `mute=0`), matching Batch 1 /
  Agent 3 and Batch 2 / Agent B. No RRO/hold source has audio.
- No dimension, stream-count or duration mismatch found across the three sets.

---

## 6. Scope / constraints

Read-only throughout: `unzip -p`/`zipfile.read`, `ffprobe`, PIL/numpy analysis, SHA-256/MD5,
`ls`/`stat` only. No edit, push, reboot, install, rebuild, flash, or device command. Only this
report file was created.
