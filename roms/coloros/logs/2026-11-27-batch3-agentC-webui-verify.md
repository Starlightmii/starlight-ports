# Batch 3 / Agent C — WebUI + docs verification (read-only) (2026-11-27)

Module: `roms/coloros/fixes/starlight-colorui-unified/`
Task: independently verify Batch 1 (agent1/2/3) and Batch 2 (agentA/B/C) work.
Constraints honored: no edits to module files/assets/scripts, no git push, no reboot,
no install, no rebuild. Only this report file was created. Prior logs read first:
`2026-11-27-batch1-agent{1,2,3}-*`, `2026-11-27-batch2-agent{A,B,C}-*`.

---

## 1. `node --check webroot/app.js` — PASS

```
$ node --check webroot/app.js
NODE_CHECK_EXIT=0
```
No syntax errors.

## 2. app.js commands vs `ctl.sh` case labels — NO MISMATCH

`ctl.sh` top-level dispatch (`case "${1:-}"`, ctl.sh:461) labels:
`status, theme, wallpaper, mute, hold, bootanim, feature, import, refresh, verify,
apply, reboot, log|ui-log, logs, help|*`.

Commands issued by `webroot/app.js` (all `sh ${MODDIR}/ctl.sh …` call sites):

| Command app.js sends | ctl.sh label | Result |
|---|---|---|
| `status` (app.js:899, 170) | ctl.sh:462 | OK |
| `theme NAME` (455, 535, 543) | ctl.sh:468 | OK |
| `wallpaper NAME` (428), `wallpaper off` (524), `wallpaper custom PATH` (868) | ctl.sh:479 | OK |
| `hold NAME` (464), `hold theme` (529), `hold custom PATH` (869) | ctl.sh:529 | OK |
| `mute 0\|1` (520) | ctl.sh:513 | OK |
| `bootanim NAME` (472), `bootanim frames ZIP` (836) | ctl.sh:558 | OK |
| `feature KEY VAL` (558) | ctl.sh:635 | OK |
| `apply` (489) | ctl.sh:671 | OK |
| `refresh` (495) | ctl.sh:664 | OK |
| `reboot` (500, 990) | ctl.sh:677 | OK |
| `logs` (376, 502, 942) | ctl.sh:698 | OK |

`copylogs` (512) and `open-about` (516) are local WebUI actions (clipboard / `am start`),
not ctl.sh commands — correct.

Backend-only labels never invoked by the WebUI: `import PATH` (ctl.sh:651) and
`verify` (ctl.sh:668). Both exist and are valid; their absence from app.js is not a
mismatch (the task's expected-label list includes them, and they are present in ctl.sh).

## 3. Reboot badge logic — REAL backend OK; MOCK has one false positive

**Real backend (correct).** `need_reboot()` (ctl.sh:85-86, writes
`$DATA/reboot_needed`) is called only at:
- `theme` (ctl.sh:472)
- `bootanim frames` (582), `bootanim custom` (607), `bootanim NAME` (628)
- `feature` (642)

`wallpaper` (incl. `custom`/`off`), `hold` (incl. `theme`/`custom`) and `mute`
cases do **not** call `need_reboot`. `bootanim rebind` (560) also does not. So banner
/ hold / mute changes do not set `reboot_needed` in the real backend. Confirmed.

**Mock (`mockExec`, app.js:169-189).** Line 185:
```js
if (cmd.includes('ctl.sh reboot') || cmd.includes('theme') ||
    cmd.includes('bootanim') || cmd.includes('feature')) mock.reboot_needed = '1';
```
Matches the intended set (theme / bootanim / feature / reboot) — **but** the checks
are bare substrings, not `ctl.sh <cmd>`. Concrete false positive: the rendered
**"Disable Hold Video"** button (app.js:322, handler 528-529) issues
`sh ${MODDIR}/ctl.sh hold theme`, which contains the substring `theme`, so in
Preview/mock mode (`!window.ksu`) clicking it sets `reboot_needed='1'` and the
"Reboot needed" badge appears (app.js:903) even though this is a hold change and
the real backend does not flag a reboot. Any `log UI …` message containing
`theme`/`bootanim`/`feature` would likewise trip it in mock mode (e.g.
`uiLog('Material You theme set to …')`, app.js:546 — a theme change anyway).

Impact: mock/preview only. On-device (`window.ksu` present) `execAsync` uses
`window.ksu.exec` and mockExec never runs; badge comes from real `status`, which
is correct. Still a deviation from "mock should only set on theme/bootanim/
feature/reboot" and worth a one-line fix (`cmd.includes('ctl.sh theme')` etc.,
or explicitly exclude `hold theme`).

## 4. BOOTS array / mute button / import progress — OK

- `BOOTS` (app.js:124-133) has exactly **8** entries:
  `oneplus, oppofx, cherry_blossom, huiyeji, redminote, rog, tachibana, gemini`.
  All 8 have `assets/bootanimation/<name>/` with **both** `bootanimation.zip`
  and `rbootanimation.zip` present. No `Logo For ColorUI` entry anywhere in the
  module (`grep -ri 'Logo For ColorUI'` → no matches).
  Four previews reference `assets/videos/{boot_oneplus,boot_oppofx,cherry_blossom,
  huiyeji}.mp4` (all exist); `redminote`, `rog`, `tachibana`, `gemini` use `''`
  intentionally. ROG description is the corrected "Anakin ROG 1080x2400 centered
  animation".
- Mute button intact: app.js:313-315 renders `mute 0`/`Unmute banner` when
  `status.mute === '1'`, else `mute 1`/`Mute banner`; hidden for `custom:` wallpaper;
  handler at 518-522 calls `ctl.sh mute 0|1`. Matches backend behavior (ctl.sh:513-527,
  mute refused for custom wallpaper).
- Import progress intact: `showImportProgress`/`hideImportProgress` (app.js:781-795),
  `#importProgress{Label,Fill,Meta}` (index.html:48-52), `.import-progress/.ip-*`
  (style.css:186-198), wired into chunked base64 upload (app.js:847-866, 881-882).

## 5. README.md / manifest.yaml claim audit

### Accurate
- 7 theme sets, 8 wallpaper videos, 8 boot variants, hold switching — match
  `THEMES`/`WALLS`/`BOOTS`/`HOLDS` and `assets/` tree.
- Silent holds: `assets/hold/{stock,starlight,galaxy}.mp4` now exist and
  `hold_full/*.mp4` = 7 files; batch2-B verified all 9 hold RROs have 0 audio
  streams. README/manifest claims hold.
- Mute toggle, Copy logs button, manager file picker + chunked base64 upload +
  live progress bar — all present in code.
- `resolve_file` chain (ctl.sh:128-143) exactly matches README:44-47 and
  manifest:74/76: literal path → `/data/local/tmp` → `IMPORTS` (`…/imports`) →
  `$DATA` (`/data/adb/starlight_colorui`) → `/sdcard/Download` → `/sdcard/Starlight/import`.
- `object-fit: cover` on `.video-preview` (style.css:160) supports "crop-fill"
  claim (brand logos intentionally use `contain`).
- banner.png = 2,239,715 B ≈ 2.2 MB — matches manifest:35.

### Inaccuracies / caveats
1. **Phantom tabs** (README:19-27): README lists seven tabs including **Theme**
   and **Wallpaper**. `TABS` (app.js:87-90) has only five:
   `dashboard, about, boot, features, advanced`. Theme selection lives in the
   Dashboard "PUI Theme Sets" card; wallpaper selection lives in the About tab.
   No Theme or Wallpaper tab exists.
2. **Advanced tab contents** (README:27): says "re-apply, refresh, **reboot**".
   Advanced renders `apply`, `refresh`, `logs`, `copylogs` (app.js:358,364) — no
   reboot button there (Reboot is a Dashboard quick action, app.js:304).
3. **Wallpaper fallback overstated** (README:48-50, manifest:74 `universal_fallbacks`):
   "missing … wallpaper asset … falls back to the built-in default (default
   wallpaper)". In reality `apply_wallpaper` falls back to the previously saved
   `$DATA/wallpaper.mp4` (ctl.sh:278) and returns failure if that is also absent
   (ctl.sh:279); the `wallpaper NAME` case prints "Missing wallpaper asset"
   (ctl.sh:490) and never substitutes `assets/live/default.mp4`. Boot fallback to
   OnePlus *is* real (ctl.sh:208-210). So the boot half is correct, the wallpaper
   half is not.
4. **Blanket "non-static overlays" claim** (README:109, manifest:14): true for
   About/Hold RROs built by `rro/build.sh` (`isStatic="false"`, priority 600,
   build.sh:14,49-51), but the seven theme packs are **static** RROs
   (`isStatic=true`, per Batch 1 Agent 1 / Batch 2 Agent B). The unqualified
   statement is overbroad.
5. **Manifest artifact metadata stale/wrong** (manifest:18-19): `size_bytes:
   549650441`, `sha256: 25163788…` do not match the on-disk
   `release/Starlight-ColorUI-Unified-v2.0.zip` = **895,110,797 B**,
   sha256 `50a07cc4d91e7f8e483b6cf1f5547ab0d19eaf8747ac01f683149d65efaee270`
   (mtime 18:11, predates all Batch 1/2 fixes). `recent_fixes` "ZIP reduced
   916MB -> 525MB" (manifest:55) likewise contradicts the current 895 MB zip.
   Already flagged by Batch 1/2 as needing repackage; docs should be updated when
   the zip is rebuilt.

## 6. Dead references — NONE FOUND

- Every `assets/…` path referenced in `app.js`, `index.html`, `style.css`, `bg.js`,
  `glass.js` resolves to an existing file (41/41 unique references checked;
  all icons, theme JPGs, wallpaper/hold/boot preview MP4s, `logo_star.svg`).
- All 8 boot-asset directories contain both required ZIPs.
- All 3 source holds (`hold/stock.mp4`, `hold/starlight.mp4`, `hold/galaxy.mp4`)
  now exist; `hold_full` (7), `live` (8), `live_muted` (8), `wallpapers` (8) counts
  match the UI arrays. Theme packs: base 2, material 6, normal 6, v1 6,
  v1_setting 6, v1_systemui 6, v2 3 APKs — matches Batch 1 Agent 1's table.
- No `Logo For ColorUI` (invalid boot-animation) entry in code or menus.

## 7. Summary

- Syntax: PASS. Command/label parity: PASS (11 WebUI commands, all valid labels).
- Real backend reboot semantics: PASS. Mock: one minor false positive
  (`hold theme`) in Preview mode only.
- BOOTS = 8 valid variants, no invalid entry; mute + import progress intact.
- Docs: mostly accurate; 5 issues listed in §5 (2 tab-description errors, 1
  overstated wallpaper fallback, 1 overbroad RRO claim, 1 stale artifact
  metadata block).
- Dead references: none.

No module files were changed by this agent; repackaging/reinstall remains a
separate owner's step (release zip is still stale).
