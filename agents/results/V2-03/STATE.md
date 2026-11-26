# V2-03 — Feature gate freeze

## State
task: V2-03
status: done
last_verified: |
  - adb root scan of donor app dirs (app, priv-app, non_overlay/*, del-app, del-app-pre):
    297 app rows, 9,419 MB; `system/app` + `system/priv-app` do not exist (verified)
  - `system/my_*` are empty mount-point dirs: 11 dirs, 0 entries each (verified)
  - FEATURE_DECISIONS.md: 309/309 rows decided, 0 ASK; KEEP 5,598 / REMOVE 3,249 /
    REPLACE 572 / SKIP 4,868 / ADD 95 MB (du -sm, rounded)
  - Part A rules report written with file:line evidence (13 sections + conflicts)
next_step: V2-04 (new vendor glue audit) — NOT started. Owner: OpenCode.
             Read `docs/verified-facts.md:46-47` + `agents/results/V2-02/STATE.md` first.

## Log
- 2026-11-20 read goal-v2.md (445 lines) + refs 00,01,04,05,06,07,08,09,10,11,12 +
  docs/rom-porting-research.md, verified-facts.md, device-sweet.md, HANDOFF-2026-10-24,
  recovered-session-2026-11-13; extracted rules with line numbers
- 2026-11-20 device online: dd89fda1, sweetin, M2101K6I; donor tree present
- 2026-11-20 scan app/priv-app (268 rows) + del-app/del-app-pre (22) + non_overlay (7) = 297
- 2026-11-20 partition totals (du -sm): system 1,195 · system_ext 1,628 · product 165 ·
  my_product 4,206 · my_stock 4,631 · odm 4,035 · vendor 810 · my_region 117 · init_boot 19
- 2026-11-20 V8 erofs superblock check: incompat=0x3 (LZ4_0PADDING+COMPR_CFGS), algs=0x1 (LZ4)
  on all 5 V8 images — resolves the lz4/lz4hc wording (same on-disk format)
- 2026-11-20 wrote roms/coloros/logs/2026-11-19-v2-porting-rules.md
- 2026-11-20 wrote roms/coloros/FEATURE_DECISIONS.md (summary + 4 partition sections + SKIP + ADD)
- 2026-11-20 verified: 309 rows, 0 ASK, no duplicate (app,source) pairs, every row 5 columns

## Files
- `roms/coloros/logs/2026-11-19-v2-porting-rules.md` — Part A distilled MUST-DO rules
- `roms/coloros/FEATURE_DECISIONS.md` — Part B frozen gate (309 rows)

## Blockers / notes for next tasks
- **Camera gap:** OplusCamera REMOVE and no ADD camera row — V2-07 must bake LMC84 GCam or
  Aperture, else the ROM ships with no camera app.
- **CTS risk:** GoogleVelvet_CTS REMOVE (321 MB); Circle-to-Search must be verified in V2-07.
- **Messages:** REPLACE:COS17 Messages 17.62.50 (XDA OnePlus_Dialer_v3.0.0.zip) — if the APK is
  unusable, fall back to KEEP Google Messages (row already carries the fallback).
- **VNDK:** donor ships mapping 31.0–34.0 only; new vendor is 30.0 → carry `30.0.cil` +
  `com.android.vndk.v30.apex` (V2-04/V2-05).
- No device writes, no flash, no reboot, no data change in this task; all adb commands were
  read-only (`ls`, `du`, `find`).
