# Batch 5 / Agent B — About + audio post-install verify (2026-11-27)

Device `dd89fda1` (CPH2573 / OP595DL1, ColorOS 17, SDK 37), root adb.
READ-ONLY: no reboot, install, rebuild, package change or mute toggle was executed.
The only device action was `am start` of the About activity plus `screencap`; the only
files written are this report and `about_after_final.png`.
All batch 1–4 logs (9 files) were read first.

Config on device after final install/reboot: `hold=base`, `wallpaper=galaxy`,
`mute=0`, `theme=v1_systemui`.

Overall verdict: **all 7 tasks PASS. No blocking issue found.**

---

## 1. Installed hold RROs — 9/9 silent (PASS)

APKs at `/product/overlay/StarlightHold*.apk` (mtime 20:11) were pulled, the entry
`res/raw/about_device_easter_egg_video.mp4` was extracted verbatim and probed with
`ffprobe`. The module-local copies under
`/data/adb/modules/starlight_colorui_unified/system/product/overlay/` have identical
byte sizes.

| APK | APK bytes | embedded MP4 bytes | video | audio | codec / dims |
|---|---:|---:|---:|---:|---|
| StarlightHoldStock.apk | 1,151,409 | 1,143,303 | 1 | **0** | h264 984x840 |
| StarlightHoldStarlight.apk | 13,255,089 | 13,245,870 | 1 | **0** | h264 1080x1080 |
| StarlightHoldGalaxy.apk | 12,542,385 | 12,533,940 | 1 | **0** | h264 1080x1080 |
| StarlightHoldBase.apk | 22,475,185 | 22,466,253 | 1 | **0** | h264 1080x1080 |
| StarlightHoldMaterial.apk | 13,844,913 | 13,833,697 | 1 | **0** | h264 1080x1080 |
| StarlightHoldBig.apk | 56,168,881 | 56,158,193 | 1 | **0** | h264 1080x1080 |
| StarlightHoldPuiV2.apk | 18,506,161 | 18,497,644 | 1 | **0** | h264 1080x1080 |
| StarlightHoldPuiV3.apk | 10,863,025 | 10,851,540 | 1 | **0** | h264 1080x1080 |
| StarlightHoldPuiMaterial.apk | 17,346,993 | 17,336,949 | 1 | **0** | h264 1080x1080 |

**9/9 PASS — 0 audio streams, 1 video stream each.** Every APK and embedded-video
size is byte-identical to the silent rebuild verified in batch 2/3, so the final
install replaced the old AAC-bearing device set (batch 1 / Agent 3 §2) with the
silent set.

## 2. Active hold + data-side hold.mp4 (PASS)

- `cmd overlay list --user current`: `[x] com.starlight.hold.base` (all other 8 hold
  overlays disabled). `cmd overlay dump com.starlight.hold.base` →
  `STATE_ENABLED`, `mBaseCodePath=/product/overlay/StarlightHoldBase.apk`,
  `mIsMutable=true`, priority 2147483647.
- That APK's embedded easter-egg video is silent (row above: 22,466,253 B, h264, 0 audio).
- `/data/adb/starlight_colorui/hold.mp4`: **22,466,253 B**, 1 h264 1080x1080 stream,
  duration 23.467 s, **0 audio streams** — same byte size as the embedded active RRO video.
- `/data/adb/starlight_colorui/banner.mp4` and `wallpaper.mp4` are both 12,774,189 B
  (= audio-bearing `assets/live/galaxy.mp4`) and were left untouched.

## 3. About banner bind + last frame (PASS)

- Target: `/my_product/decouping_wallpaper/common/wallpaper_group/00_ColorOS15/ColorOS1506.mp4`
  — mode **0644** (`-rw-r--r--`), label **`u:object_r:system_file:s0`**, size **12,774,189 B**.
- Size matches repo `assets/live/galaxy.mp4` = **12,774,189 B** exactly
  (`assets/live_muted/galaxy.mp4` is 5,909,097 B, i.e. not the active one — consistent with `mute=0`).
- `/proc/self/mountinfo` line `2000000004` confirms the live bind:
  `/adb/starlight_colorui/wallpaper.mp4` → the `ColorOS1506.mp4` target above.
- `cmd overlay list`: `[x] com.starlight.about.clear.galaxy`; dump →
  `STATE_ENABLED`, `mBaseCodePath=/product/overlay/StarlightAboutgalaxy.apk`.
- Embedded `res/drawable/about_device_top_video_last_frame_17.png`: **966,731 B**,
  1080x1080, mean luma **182.3/255 = 0.7151** — bright visible art, not black
  (batch 1 had a 1,211-byte pure-black frame on device).

## 4. About page screenshot + logcat (PASS)

- `am start -n 'com.android.settings/com.oplus.settings.OplusSettingsActivity$DeviceInfoSettingsActivity'`
  at 20:14:33; `dumpsys activity activities` confirmed it as `topResumedActivity`.
- Screenshot written to `roms/coloros/logs/about_after_final.png`
  (1080x2400 PNG, 986,479 B).
- **Banner shows the live galaxy video**, not black theme art: bright anime artwork with
  the `17.0` / `ColorUI 17.0` overlay. Banner crop (38,290–1042,1180) mean luma **174.7**;
  Pearson correlation **0.813** against `frame_09.png` (~9 s) extracted from
  `assets/live/galaxy.mp4` (next best 0.144), confirming the same video content.
  Galaxy last-frame mean luma was 182.3 (§3).
- logcat around and after the open: **no EACCES, no "Video path null", no Settings crash**.
  Settings pid 5546 logs: `MediaPlayer` created 20:14:33.756, `MediaPlayer start called`
  20:14:33.881, `MediaPlayerNative info/warning (3,0)` (rendering start — benign).
- Unrelated/pre-existing noise observed (not caused by the About banner):
  - `.qtidataservices` `FATAL EXCEPTION: DataService` /
    `NoSuchMethodError ... android.hardware.radio.V1_4.DataProfileInfo` at 20:13:12–14,
    before the About open.
  - `Settings_MemInfoPreferenceController` NPEs at 20:14:33.475/511 (storage/mem info).
  - SystemUI pid 4302 `Failed to open APK '/product/overlay/{StarlightAboutgalaxy,
    StarlightHoldBase,PuiThemeSettingsNoLine}.apk': I/O error` during the transition;
    the same class of message appears for a stock PUI overlay, the APKs are readable
    PK zips with mode 0644 / `system_file`, and the banner rendered correctly — benign
    preload noise, not an EACCES or playback failure.

## 5. Mute toggle — present in UI + backend, NOT executed (PASS)

- UI: `webroot/app.js:316-317` renders `btn('mute 0','Unmute banner')` when
  `status.mute === '1'`, else `btn('mute 1','Mute banner')`; handler at
  `webroot/app.js:520-524` calls `sh ${MODDIR}/ctl.sh mute 0|1`. Hidden for `custom:` wallpaper.
- Backend: `ctl.sh:10` defines `LIVE_DIR_MUTED=$MODDIR/assets/live_muted`;
  `apply_wallpaper()` at `ctl.sh:277-278` selects that directory when `mute=1`;
  `ctl.sh:515-528` (`mute` case) writes the value, re-applies the wallpaper and refreshes,
  refusing mute for custom wallpapers.
- Source check: `assets/live/galaxy.mp4` = streams `video, audio`;
  `assets/live_muted/galaxy.mp4` = stream `video` only. The switch is real.
- Config still reads `mute=0` after verification — the toggle was **not** run.

## 6. Remaining sound-mixing risk

- **Structural mechanism is unchanged.** The About page still runs two independent
  MediaPlayers (bound live banner + easter-egg video from the active hold RRO), and
  neither coordinates via Audio Focus: `cmd media_session list-sessions` → empty
  `Sessions:`; `dumpsys audio` shows `AudioFocus isolation ... <Flag disabled>` and no
  active focus request from `com.android.settings`. So a two-player conflict is still
  possible in principle on long-press.
- **Fully mitigated for the shipped configuration.** The banner is the only audible
  track (`mute=0`, galaxy AAC), while every hold source is silent: 9/9 installed RROs
  have 0 audio streams, the active `com.starlight.hold.base` RRO is silent, and data-side
  `hold.mp4` is silent. The second MediaPlayer therefore contributes no audio — nothing
  to mix. WebUI previews are also all `muted`. No hook/LSPosed app is installed
  (`pm list packages | grep starlight` → only the 18 RRO packages), so the legacy
  hook-driven `hold.mp4` path is not active.
- **Residual risk (not covered by silent built-ins):** `ctl.sh:261` accepts
  `hold custom:*` and `ctl.sh:265` copies the imported MP4 verbatim to `hold.mp4`,
  preserving any audio track. If a user imports an audio-bearing hold, long-press will
  again mix that audio with the banner. A future RRO rebuild using an audio-bearing
  source would reintroduce the same issue. `mute 1` hides any such mix by silencing the
  banner but is a workaround, not a fix. Optional guardrail: strip audio from imported
  holds (or reject audio-bearing imports) in `apply_hold`.

## 7. Files written by this agent

- `roms/coloros/logs/2026-11-27-batch5-agentB-about-audio-verify.md` (this report)
- `roms/coloros/logs/about_after_final.png`

No module file, asset, script, zip, package, device config or reboot state was changed.
