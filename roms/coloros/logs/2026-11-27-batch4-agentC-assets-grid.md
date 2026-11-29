# Batch 4 / Agent C — asset cleanup + PUI theme grid (2026-11-27)

Scope: cosmetic cleanup in `assets/bootanimation/` only; read-only device. No reboot, no new
screenshots, no device commands, no edits to scripts / `webroot` / `rro` / other assets. Only the
two approved outputs were written: the grid PNG and this report, both under `roms/coloros/logs/`.

Module: `roms/coloros/fixes/starlight-colorui-unified/`

Prior logs read first (all nine): `2026-11-27-batch1-agent{1,2,3}-*`,
`2026-11-27-batch2-agent{A,B,C}-*`, `2026-11-27-batch3-agent{A,B,C}-*`.

---

## 1. Cosmetic cleanup — nothing to remove (both targets already clean)

| Target | Prior finding (Batch 3 / Agent B §4) | Observed now | Action |
|---|---|---|---|
| `assets/bootanimation/tachibana/` | `desc.txt` declares a `part2` segment with 0 frames (dangling entry **inside the zip**) | Directory contains only `bootanimation.zip` + `rbootanimation.zip`; **no extracted `part2/` dir exists** | none — "if present" condition false |
| `assets/bootanimation/redminote/` | loose extracted leftovers (`desc.txt`, `part0/` 84 JPGs) beside the two zips | Root contains exactly `bootanimation.zip`, `rbootanimation.zip`, `desc.txt`, `part0/`; `part0/` has 84 files, **all `.jpg`**, no subdirs, no other files (87 regular files total) | none — contents already equal the keep-list |

The tachibana empty `part2` is a **zip-internal** entry, not a filesystem directory; removing it
would require rebuilding two ~83 MB animation zips, which is outside this cosmetic task. No files
were deleted or modified anywhere under `assets/bootanimation/`.

## 2. PUI theme comparison grid

Output: `roms/coloros/logs/pui-themes-grid.png` — **1636 × 1284 px, 304,584 B**.
Layout: 4 columns × 1 row of scaled (380 × 844) labeled source screenshots, title/subtitle header,
per-card captions, and an embedded footer with the missing-theme note, the difference table, and the
invalid-capture warning. Built with PIL 12.3.0 (DejaVuSans fonts); numpy 2.5.5 used for analysis.

### Screenshots available in `logs/themes/`

| Theme | File | Bytes | Time | Mean luma / stddev |
|---|---|---:|---|---|
| material | `material.png` | 221,774 | 19:23 | 242.45 / 35.51 |
| normal | `normal.png` | 220,887 | 19:26 | 241.78 / 38.87 |
| v1 | `v1.png` | 40,528 | 19:29 | 246.09 / 22.24 |
| v1_setting | `v1_setting.png` | 187,237 | 19:30 | 243.40 / 33.81 |

**Missing: `v1_systemui.png`, `v2.png`, `base.png`** (capture loop aborted). Embedded in the image as a
text note; those three cells cannot be shown from existing files. No screenshots were re-taken.

### Pixel differences (independently recomputed; method: `ImageChops.difference`, count pixels with
any RGB channel > 0 over 1080 × 2400 = 2,592,000 px; mean over the full diff array)

| Pair | Changed px | % changed | Mean RGB diff |
|---|---:|---:|---:|
| material vs normal | 81,427 | **3.14%** | 1.30 |
| material vs v1_setting | 451,340 | **17.41%** | 12.01 |
| normal vs v1_setting | 464,216 | **17.91%** | 12.43 |
| material vs v1 | 2,486,798 | **95.94%** | 16.15 |
| normal vs v1 | 2,486,633 | **95.93%** | 16.54 |
| v1 vs v1_setting | 2,486,728 | **95.94%** | 15.22 |

These reproduce Batch 1 / Agent 1 §3 exactly.

### Interpretation / caveats

- `v1.png` is an **invalid capture** — a mostly white/blank transition frame with a sliver of the
  previous screen at the left edge. Its ~96% differences are an artifact, not a theme result; the
  grid marks it with a red border and a "do not use as evidence" caption.
- The only valid comparisons are material ↔ normal (3.14%) and each of those ↔ v1_setting
  (17.41% / 17.91%): small, mostly typography/card-layout/row-spacing changes on the Settings home
  page, consistent with Batch 1 / Agent 1's conclusion that the advertised colour themes do not
  resolve on ColorOS 17 / SDK 37.
- Correction to Batch 1 / Agent 1 §3 visual notes: `normal.png` **does** show a "Quick glance" card
  (as does `material.png`); its diff bbox spans rows 36–2381, not just the title. The grid captions
  describe only what is directly visible: material has a lighter grey "Settings" title, normal a
  bold black one; v1_setting has no Quick-glance card and starts with the account row.

## 3. Constraints honored

- No device reboot, no screenshot capture, no device commands of any kind.
- No edits to `ctl.sh`, `service.sh`, `post-fs-data.sh`, `package.sh`, `webroot/**`, `rro/**`,
  `system/product/overlay/**`, manifests or README.
- No files changed under `assets/bootanimation/` (both cleanup targets were already compliant).
- Outputs written only to `roms/coloros/logs/pui-themes-grid.png` and this report file.
