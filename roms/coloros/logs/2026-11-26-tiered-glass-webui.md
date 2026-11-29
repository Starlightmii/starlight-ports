# Starlight ColorUI 17 — Tiered Glass WebUI update (2026-11-26)

Applied the props/architecture from `/home/starlight/Downloads/glassui.md`.

## What changed
- `webroot/index.html`: starts `<html data-glass="solid">` so the UI is never
  blank while JS boots; added the two host-served stylesheets
  (`mui.kernelsu.org/internal/insets.css` and `colors.css`) with local fallbacks;
  loads new `glass.js` before `app.js`.
- `webroot/glass.js` (new): tiered glass governor — `solid / lite / frost / refract`.
  Respects `prefers-reduced-transparency`, falls back to `lite` without
  `backdrop-filter`, caches the 1-second frame-time calibration per Chrome major
  version, exposes an in-app preference via `localStorage`, and has a timeout
  fallback so the calibration probe can never linger over the UI.
- `webroot/style.css`: manager colour variables with Starlight fallbacks
  (no transparent-surface trap), `--g-*` glass tokens, safe-area inset vars,
  backdrop blur only on chrome (top bar / tabs / footer), opaque-ish plates on
  panels and text, focus-visible ring, reduced-motion handling, probe styles.
- `webroot/app.js`: new "Glass effects" panel in Advanced with Off/Low/Full/Max
  selector and "Re-test glass" button wired to `StarlightGlass`.
- Module banner remains fixed; module-banner changing is still removed.

## Verification
- `node --check` passes for `glass.js` and `app.js`; all shell scripts `sh -n` pass.
- Headless Firefox mock render works; the calibration probe was observed and
  the timeout fallback was added after that check.
- Repackaged zip: `release/Starlight-ColorUI-Unified-v2.0.zip`,
  size 562,508,154 bytes, SHA-256
  `4613781c06fc951f9e50f4d5214b42d56a2ace4b41333c9412223b64d060cecc`.
- On-device check pending (ADB was not attached during this change).
