# Batch 2 / Agent C — WebUI + docs (2026-11-27)

Scope honored: only `webroot/app.js`, `webroot/index.html`, `webroot/style.css`,
`manifest.yaml` and `README.md` were edited. No shell scripts, `rro/build.sh`,
assets, installs, rebuilds or reboots were touched. Batch 1 logs (agent 1 themes,
agent 2 boot logo, agent 3 audio) were read first.

## 1. Themes — honest labels + dashboard info line

`webroot/app.js` `THEMES` descriptions now describe the actual APK subsets copied
by `ctl.sh theme` (per agent 1's table), instead of the aspirational "V3
cyan/lavender" wording:

- `material` / `normal` — full sets (Settings / SystemUI / Launcher / Battery).
- `v1`, `v1_setting`, `v1_systemui`, `v2`, `base` — explicitly marked **partial**,
  naming which screens each covers.
- `base` = "Minimal: launcher + SystemUI only"; `v2` = "banner + launcher/SystemUI
  only"; `v1` = "no full SystemUI".

Dashboard "PUI Theme Sets" card info line now reads: switching copies the
selected RRO APKs, then **reboot to apply**; packs target different subsets
(Settings / SystemUI / Launcher / battery), some are partial, so differences may
be subtle and not every theme changes every screen. No claim that all themes
change all screens.

## 2. Boot menu — all 8 variants

Verified `BOOTS` contains every variant present in `assets/bootanimation/`:
`oneplus`, `oppofx`, `cherry_blossom`, `huiyeji`, `redminote`, `rog`, `tachibana`,
`gemini`. `Logo For ColorUI.zip` was NOT added (not a valid boot animation — no
desc/frames). Preview assets exist for the first four; `redminote`, `rog`,
`tachibana`, `gemini` intentionally use an empty preview (`''`). ROG description
corrected from the stale "1080x2340" to "Anakin ROG 1080x2400 centered animation"
(agent 2 verified the centered 1080x2400 asset). Labels are clear and distinct.

## 3. Audio / mute + import progress

- Mute button confirmed present and correct in the About tab: `btn('mute 0',
  'Unmute banner')` when `status.mute === '1'`, otherwise `btn('mute 1', 'Mute
  banner')`; custom wallpapers still show the "keeps its own audio" note. Handler
  at app.js:518 calls `ctl.sh mute 0|1`.
- Added a description/tooltip on the About-video card for the mute toggle and on
  the Hold-video card: built-in hold videos are silent so their audio does not
  mix with the banner (title attribute + visible text), while imported holds keep
  their own audio — matches agent 3's finding that all built-in hold RRO videos
  have 0 audio streams.
- Import progress UI verified intact: `showImportProgress`/`hideImportProgress`
  in `app.js`, `#importProgress*` elements in `index.html`, `.import-progress` /
  `.ip-*` styles in `style.css`. No changes were needed to these three UI pieces.

## 4. Docs

`README.md`:
- "four boot animation variants" → eight; Boot tab lists all eight by name.
- About tab documents Mute/Unmute banner, silent built-in holds, and file-picker
  import; Advanced tab documents the Copy logs button.
- Theme note explains full vs partial sets, reboot requirement and subtle/per-screen
  differences.
- New "Video presentation" section: crop-fill (`object-fit: cover`) previews and
  live About banner, matching last frame, silent holds, mute toggle and custom
  wallpaper audio.
- "Persistence, imports and fallbacks": file-manager import with chunked base64
  + progress bar; universal fallback path chain; missing boot/wallpaper assets
  fall back to built-in defaults.
- Added `ctl.sh mute 1|0` to the shell reference.

`manifest.yaml`:
- purpose updated to eight boot variants; `mute 0|1` added to control_commands.
- New `module.features` block documenting silent hold videos, mute toggle, all
  eight boot animations, crop-fill banner videos, copy-logs, file-manager import
  and universal fallbacks.
- `import_fallback` expanded to the full path chain.
- Three `recent_fixes` entries added (batch2-webui-docs, silent-hold-videos,
  boot-variants).

## 5. Verification

- `node --check webroot/app.js` → **PASS**.
- Boot array count = 8; mute buttons = 2 branches + handler; import progress
  elements present in js/html/css.
- `manifest.yaml` indentation/structure reviewed by hand (PyYAML not installed in
  this environment); flow-list `boot_animations` and all scalar strings are valid.

No reboot/install/rebuild/flash was performed. Release zip is unchanged and
still stale relative to the source fixes (per Batch 1) — repackaging remains a
separate owner's step.
