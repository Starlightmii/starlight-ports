# Batch 1 / Agent 3 — About banner audio mixing + last-frame audit (2026-11-27)

Device: `dd89fda1`, ColorOS 17, root adb. Scope: READ-ONLY (no edits to module/device, no install, no reboot, no rebuild). Only this report was written.

## 1. Code paths reviewed

- `ctl.sh`
  - `apply_hold()` lines 205–224: disables all 9 hold overlays, enables one, and copies `hold.mp4`:
    - `stock|starlight` → `assets/hold/$h.mp4` (files currently **missing**)
    - `base|material|big|galaxy|pui_v2|pui_v3|pui_material` → `assets/hold_full/$h.mp4` (silent)
    - `custom:*` → imported file verbatim (audio preserved); `theme` → removes `hold.mp4`
  - `apply_wallpaper()` lines 226–250: banner video from `assets/live/$wp.mp4`, or `assets/live_muted/$wp.mp4` when `mute=1`; bind-mounted over `ColorOS1506*.mp4` and copied to `banner.mp4`.
  - `mute` lines 472–486: switches banner to the silent `live_muted` set (custom wallpapers keep audio).
  - `status` lines 381–415: reports `hold`, `wallpaper`, `mute`, `banner=fixed`, bind state.
- `rro/build.sh` lines 101–122: `build_hold` copies a source MP4 to `res/raw/about_device_easter_egg_video.mp4`. Stock/Starlight still point at `assets/hold/stock.mp4` and `assets/hold/starlight.mp4`; the other 7 use `assets/hold_full/*.mp4`.
- `webroot/app.js`: About page at lines 305–327 (live banner + hold grids), handlers at 461–469 (`data-hold` → `ctl.sh hold`), 518–522 (`mute 0|1`), import at 800–896. WebUI previews are all `muted = true` via `videoEngine.mount()` (lines 44–52), so the WebUI is **not** an audio source.

## 2. Hold RRO audio verification (ffprobe)

### Local repo APKs (`system/product/overlay/`, rebuilt Nov 27 19:20–19:23)

| APK | embedded video bytes | video streams | audio streams |
|---|---:|---:|---:|
| StarlightHoldStock | 1,143,303 | 1 | **0** |
| StarlightHoldStarlight | 13,245,870 | 1 | **0** |
| StarlightHoldGalaxy | 12,533,940 | 1 | **0** |
| StarlightHoldBase | 22,466,253 | 1 | **0** |
| StarlightHoldMaterial | 13,833,697 | 1 | **0** |
| StarlightHoldBig | 56,158,193 | 1 | **0** |
| StarlightHoldPuiV2 | 18,497,644 | 1 | **0** |
| StarlightHoldPuiV3 | 10,851,540 | 1 | **0** |
| StarlightHoldPuiMaterial | 17,336,949 | 1 | **0** |

Full `ffprobe -show_streams` on Stock/Starlight confirms a single h264 video stream and no audio stream. The DeepSeek note is **false for the local rebuilt set**.

### Installed APKs on device (`/data/adb/modules/starlight_colorui_unified/system/product/overlay/`, timestamp 18:12)

| APK | embedded video bytes | audio streams |
|---|---:|---|
| StarlightHoldBase (**ACTIVE**) | 22,859,024 | **1 — AAC 48 kHz stereo** |
| StarlightHoldBig | 57,157,754 | **1 — AAC** |
| StarlightHoldGalaxy | 12,773,885 | **1 — AAC** |
| StarlightHoldMaterial | 14,080,219 | **1 — AAC** |
| StarlightHoldPuiV2 | 18,845,985 | **1 — AAC** |
| StarlightHoldPuiV3 | 11,051,647 | **1 — AAC** |
| StarlightHoldPuiMaterial | 17,652,874 | **1 — AAC** |
| StarlightHoldStarlight | 13,245,870 | 0 (silent) |
| StarlightHoldStock | 1,143,303 | 0 (silent) |

The DeepSeek note is **true for the installed set**: 7 of 9 installed hold RROs still carry an AAC track, including the active `com.starlight.hold.base`. The local silent rebuilds were never installed.

### Data-side videos

- `/data/adb/starlight_colorui/hold.mp4`: 22,466,253 bytes, **0 audio streams** (identical size to local `assets/hold_full/base.mp4`; md5 `fd3e50ca…` local vs device `8666d88e…` for the *embedded* RRO video — different files).
- `/data/adb/starlight_colorui/banner.mp4`: 12,774,189 bytes, **1 AAC stereo stream** (= `assets/live/galaxy.mp4`).
- Config: `hold=base`, `wallpaper=galaxy`, `mute=0`. Active overlays: `[x] com.starlight.hold.base`, `[x] com.starlight.about.clear.galaxy`.

## 3. Mixing mechanism

Settings' About page runs two independent MediaPlayers: the bound live banner (`ColorOS1506*.mp4`, AAC, `mute=0`) and the easter-egg resource overlaid by the active `StarlightHold*.apk` (AAC on device). Neither requests Audio Focus and neither pauses the other, so long-pressing the banner plays both tracks simultaneously. `cmd media_session list-sessions` returns an empty `Sessions:` list — Settings publishes no media session to coordinate through. A `zygisk_lsposed` module directory exists with no disable flag, but no Starlight hook app is installed (`pm list packages` shows only the RRO packages), so the LSPosed `hold.mp4` path is not the live mechanism.

## 4. Fix plan — choose option (a): make every hold RRO video silent

This is the only hook-free, deterministic fix: remove the audio at the resource source so no app-side coordination is needed. (b) would require modifying Settings' MediaPlayer (hook/Xposed — rejected by user); (c) `cmd media_session dispatch`/`media volume` only injects global key events or changes stream volume, and no session exists — cannot arbitrate two players.

Exact changes required (NOT performed — read-only task):

1. Provide silent sources for all 9 RROs. The 7 `assets/hold_full/*.mp4` are already silent. `assets/hold/stock.mp4` and `assets/hold/starlight.mp4` are **missing**, so `rro/build.sh:114–115` currently skips them; add silent sources (e.g. the already-silent embedded Stock/Starlight MP4s extracted above, or regenerate from the silent hold set) and make `build.sh` use only silent inputs. `assets/hold/galaxy.mp4` still has audio and must never be used as an RRO source. Optionally add a build-time assertion: `ffprobe -select_streams a …` must report zero audio for every `StarlightHold*.apk`.
2. Re-run `bash rro/build.sh`; confirm all 9 embedded videos have zero audio streams (the 7 local ones already do).
3. Re-run `bash package.sh`. The only release zip is `release/Starlight-ColorUI-Unified-v2.0.zip` from **18:11**, older than the 19:20–19:23 RRO rebuilds — it contains the old audio-bearing APKs and the near-black last frames.
4. Reinstall/flash the rebuilt zip and reboot (or force-stop Settings and run `ctl.sh apply`) so RRO resources reload. Verify on device: extract each installed hold APK → `ffprobe` audio streams = 0; `cmd overlay list` still shows `com.starlight.hold.base` enabled; long-press About banner → only banner audio.
5. Guardrail: `ctl.sh hold custom` copies imported MP4s verbatim to `hold.mp4`; if a hook is ever enabled, imported holds must also be stripped of audio (or rejected). `ctl.sh mute 1` is an immediate workaround (banner silent) but disables banner audio globally and does not fix the RROs.

## 5. About last-frame state

- Sources `rro/assets/clear/variants/<name>/about_device_top_video_last_frame_17.png` were regenerated Nov 27 19:20 at 82% duration: 526,489 B (base), 574,381 (default), 856,706 (big), 976,613 (galaxy), 844,972 (material), 1,140,966 (pui_v3), 674,049 (pui_material), 754,586 (pui_v2).
- Local rebuilt RROs embed the new bright frames (e.g. `StarlightAboutgalaxy.apk`: 966,731 B, mean brightness 0.729).
- Installed device RROs still embed old frames: active `com.starlight.about.clear.galaxy` has a **1,211-byte pure-black PNG (mean 0.0)**; `base` is 7,167 B (mean 0.008). Others differ from the local rebuilds (e.g. big 954,852 B / 0.381 vs local 839,107 B / 0.414).
- **Reinstall is required.** Rebuilding alone has no effect until the zip is repackaged and flashed; the current 18:11 zip predates the PNG regeneration and RRO rebuild.
