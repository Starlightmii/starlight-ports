# Starlight ColorUI 17 — Session Report (2026-11-28)

This file is a handoff report for the next model/agent. It summarises the module
architecture, everything implemented this session, the logging/debug system, the
current on-device state, and how to verify/rebuild.

## 1. Repo / module root
```
/home/starlight/Projects/Starlight Ports/roms/coloros/fixes/starlight-colorui-unified/
```
- `ctl.sh`            — root control backend (all runtime logic).
- `post-fs-data.sh`   — early boot: wallpaper bind, boot animation bind, theme staging.
- `service.sh`         — late boot: apply, bootanim rebind guard, playlist daemon start.
- `customize.sh` / `uninstall.sh` — install/uninstall.
- `tools/`            — `bake-bootanimation.sh` (MP4/GIF→zip engine),
                         `bootstudio.sh` (GIF/zip boot import backend),
                         `playlistd.sh` (hold video cycling daemon).
- `rro/build.sh`      — builds the About-clear and Hold RRO APKs.
- `webroot/`          — Nova/KernelSU WebUI (index.html, app.js, style.css, bg.js, glass.js).
- `assets/bootanimation/` — Gemini, Huiyeji, OnePlus, OPPO FX (universal).
- `assets/theme/`     — material + normal full PUI theme sets.
- `assets/live/`, `assets/live_muted/`, `assets/hold_full/` — videos.
- `release/Starlight-ColorUI-Unified-v2.0.zip` — distributable build.

## 2. Build + install state (current)
- Release zip: `release/Starlight-ColorUI-Unified-v2.0.zip` (≈758 MB)
- SHA-256 (last build): `9ef4ae6a0d8f3f482a7440ddb921162b55a9138911286877f863b703fa33b57d`
- Installed via `ksud module install`, boot completed ~70 s.
- Device: sweetin / CPH2573, ColorOS 17, KernelSU 3.0.0, Mountify v2.0.5.

## 3. Key features implemented
- Universal PUI theme switch: `material` (vibrant) and `normal` (stock). Static RROs
  swapped by `apply_theme()`; invalid saved theme falls back to `material`.
- About live banner: file bind-mount + per-video About-clear RRO (last frame not black),
  mute toggle (`mute 0|1`), custom import.
- Hold videos: silent (0 audio streams) so banner/hold audio never mix; cycling daemon
  (`playlistd.sh`) advances hold through all default live walls; custom hold = single.
- Boot logos: only device-agnostic variants (Gemini, Huiyeji, OnePlus, OPPO FX).
  ROG/Tachibana/Redmi-Note removed for universality.
- Boot logo on/off feature (`boot_logo`): off restores stock ColorOS/OnePlus logo.
- `bootstudio.sh` (ported from sweet-logo-studio): import a `bootanimation.zip`
  (adopt, recenter to 1080×2400, repack STORED) and build a GIF from uploaded frames
  (loop/loopboot/hold). WebUI has "Import bootanimation.zip" + "Import GIF" (editor
  with live preview, position/scale/background/fps/mode).
- Super-permissive logging/debug: `debug()` helper mirrors to `debug.log` + `starlight.log`;
  every subsystem action is logged; `ctl.sh debug-dump` dumps full state.

## 4. Logging / debugging
- Main log: `/data/adb/starlight_colorui/logs/starlight.log`
- Debug log: `/data/adb/starlight_colorui/logs/debug.log`
- Boot logs: `post-fs-data.log`, `service.log`, `overlay_check.log`
- Dump command: `sh {MODDIR}/ctl.sh debug-dump`  (config, status, variants, mounts,
  overlays, theme base paths, log tails, version).
- `DEBUG=1` is the default; `debug()` writes `[DBG]` lines and mirrors to INFO.
- `trap 'debug "EXIT rc=$?"' EXIT` logs every ctl.sh exit code.

## 5. How to verify on-device
```
adb shell
sh /data/adb/modules/starlight_colorui_unified/ctl.sh status
sh /data/adb/modules/starlight_colorui_unified/ctl.sh debug-dump
cmd overlay list --user current | grep -iE "starlight|pui|about.clear|hold"
ls -l /my_product/media/bootanimation/bootanimation.zip      # boot bind
ls -lZ /my_product/decouping_wallpaper/common/wallpaper_group/00_ColorOS15/ColorOS1506.mp4  # wallpaper bind
```

## 6. GIF import — recent failure and fix
- Symptom (in `starlight.log`):
  `Import failed: *.gif -> bootgif: Cannot read properties of null (reading 'frameCount')`
- Cause: WebUI used `new ImageDecoder({data, type:'image/gif'})` and read
  `dec.tracks.selectedTrack.frameCount`; on this WebView `selectedTrack` was null.
- Fix in `webroot/app.js` `decodeGifToFrames()`:
  - Try ImageDecoder with `type:'image/gif'`, then retry WITHOUT type (sniff).
  - Guard `track`/`frameCount` null.
  - Final fallback renders the first frame via `<img>` (so import still succeeds).
  - Logs decoded frame count via `uiLog`.
- After reinstall, hard-refresh / reopen the WebUI so the new `app.js` is used.

### 6.1 GIF editor UI restyle (source only, 2026-11-28)
- The GIF editor now uses the standard webroot components: `card()`, `title()`,
  `item()`, `btn()`, `control-list`, `liquid-btn`.
- New stage preview (9:20 device frame with name/frame-count badge), styled
  sliders with live value chips, styled colour picker and playback select.
- Added `Reset` and `Cancel` buttons (`gifreset`, `gifcancel` commands), fps
  changes restart the preview timer, static GIFs skip the timer, editor scrolls
  into view after decoding.
- Boot tab import buttons wrap cleanly (`gif-import-row`).
- NOT yet rebuilt into `release/*.zip`; live module still serves the previous UI
  until the user approves a rebuild + install.

### 6.2 Universal boot paths + animation/theme fixes (2026-11-28, applied on-device)
Root causes found & fixed this round:

1. **"boot logo tool missing"** — `ctl.sh` tested `[ -x tools/bootstudio.sh ]`, but
   module files install as `0644` (customize.sh only chmod'd `*.sh` at root). Now uses
   `[ -f ]` (still invoked via busybox sh) and customize.sh chmods `tools/*.sh`.
2. **Gemini/Huiyeji cut mid-way** — `restart_bootanim_after_bind()` did
   `setprop ctl.restart bootanim` on every boot, restarting the animation mid-play.
   Now gated on `BIND_CHANGED` (only restart when content actually changed at runtime,
   never on the normal boot path where post-fs-data already bound identical files).
   Verified: `getprop starlight.bootanim.restarted` = 0 and `bind_changed` = 0 after
   a normal boot.
3. **Boot animation playback** — repacked all asset zips STORED (oneplus/oppofx were
   deflated, which the decoder refuses), stripped CRLF from gemini's desc.txt, and
   converted interruptible `p` parts to non-interruptible `c` (preserving count/pause)
   so the full sequence plays before looping the final part. New gemini desc:
   `c 1 1 part0 / c 1 0 part1 / c 1 0 part2 / c 1 0 part3 / p 0 0 part4`.
4. **Universal boot paths** — new `tools/bootpaths.sh` (`boot_detect_targets`)
   discovers every `bootanimation.zip`/`rbootanimation.zip`/`bootanimation-dark.zip`
   across ColorOS/OPPO/realme/OnePlus/AOSP paths (`/my_product/my /oppo_product`,
   `/my_heytap`, `/product`, `/system`, `/vendor`, `/odm`, `/apex/...` ...), falling
   back to `/data/local/bootanimation.zip`. `ctl.sh` + `post-fs-data.sh` now bind and
   Mountify-mirror every detected path. New `ctl.sh bootanim detect` prints them.
   Verified on-device: detects `/my_product/media/bootanimation/{bootanimation,rboot}.zip`.
5. **Material PUI theme not working** — every `assets/theme/{material,normal}/*.apk`
   failed `apksigner verify` (v3 CHUNKED_SHA256 mismatch, edited after signing). Added
   `tools/sign-theme-apks.sh` (dev keystore `~/.starlight-theme.keystore`, not
   committed) and re-signed all 12 APKs; `package.sh` now fails the build if any
   overlay doesn't verify. Verified on-device: `/product/overlay/Setting.apk` hash
   matches the signed asset; `com.android.settings/systemui/launcher.overlay` all
   `STATE_ENABLED` with idmaps, and Settings actively maps 20 `coui_color` resources
   (material theme applied); no signature errors in logcat.
6. **Pure-JS GIF decoder** — added LZW + GCE/disposal/interlace decoder in
   `webroot/app.js` (ImageDecoder first, then JS, then static fallback). Tested in
   Node against the 32-frame `/tmp/test.gif` → 32 frames @ 50 ms.
7. **Logging** — `debug()` now mirrors to logcat (`log -t StarlightColorUI`);
   `debug-dump` reports boot targets, bootanim service state, theme APK zip integrity,
   and per-overlay idmap warning counts.

Applied to the live module (files pushed to `/data/adb/modules/...`), rebooted, verified.
Release `*.zip` not rebuilt (awaiting user approval).

### 6.3 Feature round 2 (2026-11-28, applied on-device + rebooted)
1. **Gemini lag fixed** — re-encoded all 420 frames PNG→JPEG (q88); zip shrank
   76.7MB→20.7MB and JPEG decodes much faster during boot. Kept the full
   `c 1 1 part0 / c 1 0 part1 / c 1 0 part2 / c 1 0 part3 / p 0 0 part4` desc.
2. **GIF importer / boot menu fit** — added responsive CSS: `.control-item`,
   `.btn-row`, `.gif-control` wrap; sliders flex; stage uses `min(64vw,210px)`;
   text wraps. Boot/GIF editor now fits narrow Android WebUI cards.
3. **PUI theme previews** — `material.jpg`/`normal.jpg` were dark/blue-tinted
   (avg RGB ~39,38,93 / 25,27,34). Regenerated proper banners: material = dark
   surface with vibrant dynamic-color blobs + swatch chips; normal = neutral stock
   look. Preview cards now show a meaningful representation.
4. **Custom UI sounds** — new `tools/soundpaths.sh` maps 9 slots to the actual
   ColorOS sound files (lock/unlock/tick/lowbattery/usb/volume/battery_critical/
   battery_normal/feedback_slight). `ctl.sh sound list|import SLOT FILE|reset SLOT|
   reset-all|reinstall|verify`; import accepts OGG/WAV/MP3/M4A/FLAC/Opus and
   copies over the module overlay file; reset restores the module default; service
   re-installs custom sounds at boot so they survive module updates. WebUI Features
   tab gained an import/Default row for every slot. Verified: import+reset round-trip.
5. **C17 clock feature** — ships `assets/enhance/iosstatusbar.settings.json` (the
   provided C17-settings-clock.json for dev.puitheme.iosstatusbar). New `clock`
   toggle in Features menu; when on it writes the JSON to
   `$DATA/enhance/` and to the app's `shared_prefs` if installed. Verified toggle
   + file placement.
6. **Gestural navigation** — verified working: `settings get secure navigation_mode`
   = 2 (gesture) and `com.android.internal.systemui.navbar.gestural` overlay is
   enabled on-device. The module's own gestural overlay dir is not surfaced by
   Mountify, so the toggle now also drives `settings put secure navigation_mode`
   (2 on / 0 off) to be functional regardless. Round-trip verified: off→0, on→2.
7. **Polish/verification (same day)** — `ctl.sh status` now reports per-slot sound
   state (`sound_<slot>=default|custom`) so the UI shows which sounds are custom;
   help text lists the new `sound`/`detect`/clock-for commands. Package-integrity
   checks pass on current assets: all boot zips STORED, no desc CRLF,    all 12 theme
   APKs `apksigner` clean, clock JSON present.

### 6.4 Release rebuilt + installed (approved by user, 2026-11-28)
- Built `release/Starlight-ColorUI-Unified-v2.0.zip` with `package.sh` (~678 MB,
  sha256 `5c72797676083050348244a1addeb3f120f4dd44a01d6ed9c928e3eb5a46f44e`).
- Installed via `ksud module install` (hot install; partition files applied on
  next boot) and rebooted. Post-boot verified: config preserved (theme=material,
  bootanim=gemini, gestural=1, clock=1), boot animation = new JPEG gemini
  (c-c-c-c-p0 desc), no mid-boot restart, nav_mode=2, Settings/SystemUI/Launcher
  overlays enabled, material maps 20 coui colors, sound feature available.

### 6.5 Bug-fix round 3 (2026-11-28, source only — no release rebuild)
1. **GIF editor preview (CRT/scanline look)** — the preview was CSS-shrinking a full
   1080x2400 canvas to the small stage, causing downscale moiré that read as CRT
   scanlines. `renderGifFrame()` now renders at half resolution (540x1200) in
   1080x2400 space with `imageSmoothingEnabled=true` + `quality='high'`.
2. **GIF build slow** — `buildGifBoot()` was writing each frame through a shell
   `printf | base64 -d >` round-trip (slow, many trips) then calling the shell
   STORED-zip writer. Now it renders JPEG frames in-browser, assembles the final
   STORED zip in JS via `zipStore()` (crc32 + local/central/EOCD; validated with
   Python zipfile: method-0, correct CRC), uploads the single zip, and installs
   with `ctl.sh bootanim frames` (same fast path as MP4 import).
3. **Sounds menu showing literal CSS** — `item()` escapes its `name`, and the state
   badge was passed as HTML in that field. Moved the `default/custom` chip and buttons
   into the `control` area. Also added a per-sound **Play** button: `ctl.sh sound
   listen <slot>` exports the effective sound to `webroot/assets/sounds/current/`,
   and a hidden `<audio id="soundPlayer">` plays it.
4. **C17 status bar clock not applying** — verified `dev.puitheme.iosstatusbar` is
   NOT installed on this device, so the JSON can't change QS/status bar. Presets are
   still saved and pushed to the app's prefs when present; `status` now reports
   `clock_host=installed|missing` and the Features UI shows a warning when missing.
   (Cannot apply until the host status-bar module is installed.)

### 6.6 GPU GIF engine port (2026-11-28) — from sweet-logo-studio
- Added `webroot/gpu.js` (WebGL2 `StarlightGpu`): composite + DCT/quantise in
  shaders; `pixels()` kept for self-test.
- Added `webroot/sl-jpegw.js` (Huffman JPEG Worker): validated in Node — zero-DCT
  planes encode to a 1080x2400 JPEG that decodes to flat mid-gray (128,128,128).
- `index.html` now loads `gpu.js` before `app.js`; `BASE` is derived from
  `document.currentScript.src` so the Worker resolves to the webroot dir.
- Shared compositor `gifRenderFrame()` (fit/cover/stretch, brightness/contrast/
  saturation/exposure, intro/outro transitions, animated text layer) is used for
  BOTH the live preview and every encoded frame → preview == output.
- GIF editor gained controls: Fit, Brightness/Contrast/Saturation/Exposure,
  Intro/Outro, and Text overlay (text/colour/size/anim). Reset resets them all.
- `buildGifBoot()` now: try `StarlightGpu.create()` + PSNR self-test >30 dB →
  GPU composite + `transform()` + `workerEncode()` per frame; else CPU
  `canvas.toBlob`. Both produce 1080x2400 JPEGs → JS `zipStore()` → single upload →
  `ctl.sh bootanim frames`. GPU is a progressive enhancement with silent fallback.

### 6.6.1 Verification fixes (same round)
- `gifPlaceRect()` `stretch` now returns the full 1080x2400 canvas (was drawing at
  source size; contain/cover verified correct: 512x448 → contain keeps aspect 1080x945,
  cover 2742x2400).
- `buildGifBoot()` GPU path now calls `gpu.setLayout()` (fit rect + bg) for the
  non-fx branch — previously the raw frame was composited with default layout, so
  fit/position/bg were ignored on GPU. The fx branch already re-encoded via
  `gifRenderFrame()` into a full canvas.
- Added per-frame GPU→CPU fallback: if any GPU composite/encode throws (context lost,
  worker failure, timeout), the frame and all remaining frames render on CPU.
- `gifWorkerEncode()` now has a 20s timeout and guards double-settle, so a hung
  worker cannot stall the build.
- All webroot JS pass `node --check`; placement math unit-tested; worker round-trip
  validated (flat-gray decodes to 128,128,128).

## 7. Notes / known limitations
- The full Sweet Logo Studio logo-partition/guard/backup features were NOT ported;
  only the GIF + bootanimation-zip boot engine was requested and ported.
- Custom MP4 boot import still uses the older `bake-bootanimation.sh`; the Boot menu
  "Import GIF / Import bootanimation.zip" are the new GIF/zip paths.
- Boot logo on this ColorOS relies on Mountify overlay sync + late rebind guard; a
  manager install is the reliable path (CLI install does not set up magic mounts).
- `bootstudio.sh` must run under the root manager's busybox (`/data/adb/ksu/bin/busybox sh`)
  because `/system/bin/sh`'s `printf` hangs on octal null escapes in the stored-zip writer.
- Hand-rolled STORED zip writer used (bootanim decoder refuses deflated zips).
- Module is "universal" for ColorOS/OnePlus/realme/Oppo-ish rooted devices; it does not
  touch keybox/boot-state/appcompat (Play Integrity STRONG preserved).
