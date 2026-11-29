# Starlight ColorUI 17

One KernelSU / SukiSU Nova module for ColorOS 17 on sweetin (CPH2573). Two
ColorUI 17 theme sets, eight wallpaper videos, eight boot animation variants and
hold-video switching across the same video sets are controlled from a glass WebUI.
Mountify must be enabled for the RRO overlays to mount. The module banner is a
single fixed `banner.png`.

## WebUI and banner

- WebUI is enabled by `webroot/index.html` (the KernelSU/Nova convention). The
  `webui=true` line in `module.prop` is an informational marker only — Nova
  derives the WebUI flag from the presence of the `webroot` directory, not from
  a module.prop key.
- The module banner is fixed to `banner.png` at the module root, declared as
  `banner=banner.png` in `module.prop`. Nova resolves that relative path to
  `<MODDIR>/banner.png` and requires a valid image under 4 MB. There is no
  banner-change feature; the shipped v1 banner is always used.
- Open the module card in the manager and tap **WebUI**. There are five tabs:
  **Dashboard**, **About**, **Boot**, **Features** and **Advanced**. There is no
  separate Theme or Wallpaper tab.

  - **Dashboard** — live status, quick actions (including **Reboot**) and the
    "PUI Theme Sets" card where you pick one of two full sets: `material` or
    `normal`.
  - **About** — About page video (wallpaper) with a **Mute / Unmute banner**
    toggle: default / base / big / galaxy / PUI V3 / Material You, or import a
    custom MP4. Also the hold video (ColorOS Default / base / big / galaxy /
    PUI V3 / Material You) and hold status. Built-in hold videos are silent so
    their audio never mixes with the banner; imported holds keep their own
    audio. Files can be added with **Import MP4** from the manager's file
    picker.
  - **Boot** — four animations: OnePlus, OPPO FX, Huiyeji and Gemini
    Intelligence, plus on-device GPU import of a GIF/MP4/WebM/MKV logo.
  - **Features** — toggles for sounds, PUI overlays and gestural navigation.
  - **Advanced** — logs with a **Copy logs** button, re-apply and refresh. The
    **Reboot** button is a Dashboard quick action, not in this tab.

Theme, boot animation and feature toggles need a reboot. Wallpaper and hold
video refresh the Settings About page immediately. Both shipped theme packs
(`material` and `normal`) are full sets covering Settings, SystemUI, Launcher
and battery. Visual differences may still be subtle because ColorOS 17 reuses
many stock resources.

## Persistence, imports and fallbacks

User settings live in `/data/adb/starlight_colorui/config.conf`, outside the
module directory, so they survive module updates. Imported assets are stored
under `/data/adb/starlight_colorui/` (`imports/`, `wallpaper.mp4`, `hold.mp4`).

The WebUI imports files straight from the manager's built-in file picker
(file-manager import) and uploads them in base64 chunks behind a live progress
bar — no `adb push` and no `/sdcard` dependency. Universal fallbacks resolve a
supplied path in order: the literal path, then `/data/local/tmp`, the module
import directory, `/data/adb/starlight_colorui`, `/sdcard/Download` and
`/sdcard/Starlight/import`. The same chain backs `wallpaper custom` and
`hold custom` in `ctl.sh`. The fallback behaviour differs by feature: a missing
boot animation asset falls back to the built-in OnePlus animation, while a
missing wallpaper asset falls back to the previously saved
`/data/adb/starlight_colorui/wallpaper.mp4` and fails if that file is also
absent — it does not substitute a built-in default video.

## Video presentation

WebUI previews and the About banner use crop-fill (`object-fit: cover`): each
video or image is scaled to cover its box and the excess is cropped, so mixed
aspect ratios fill the frame without letterboxing. The live banner is bound over
the stock ColorOS `ColorOS1506*.mp4` paths and the About-clear RRO carries the
matching last frame so playback does not drop to a blank frame. Built-in hold
videos are encoded with no audio track to prevent the long-press hold from
mixing with the banner; **Mute banner / Unmute banner** switches built-in banner
videos between the audio and silent (`live_muted`) sets, while custom wallpapers
keep their own audio.

## Shell control

`ctl.sh` is the single backend (`action.sh` and `switch.sh` delegate to it):

```
sh .../ctl.sh status
sh .../ctl.sh theme material
sh .../ctl.sh wallpaper galaxy
sh .../ctl.sh wallpaper default
sh .../ctl.sh wallpaper custom /data/local/tmp/vid.mp4
sh .../ctl.sh hold galaxy
sh .../ctl.sh hold default
sh .../ctl.sh mute 1        # silence built-in banner video (0 = unmute)
sh .../ctl.sh bootanim oneplus
sh .../ctl.sh bootanim custom /data/local/tmp/logo.gif
sh .../ctl.sh bootanim frames /data/local/tmp/gpu_boot.zip
sh .../ctl.sh feature pui 0|1
sh .../ctl.sh refresh
sh .../ctl.sh verify
sh .../ctl.sh apply
sh .../ctl.sh reboot
sh .../ctl.sh log UI "message"
```

`refresh` force-stops `com.android.settings` and relaunches
`.Settings$MyDeviceInfoActivity` (with fallback component and intent) so the
RRO-bound wallpaper video reloads live. `wallpaper` and `hold` call
it automatically. `status` reports WebUI presence, banner size and bind state
for diagnosis.

The WebUI boot importer converts GIF/MP4/WebM/MKV with a GPU-backed canvas into
PNG frames and a stored ZIP on-device; no ffmpeg or zip binary is needed. The
backend command `bootanim frames ZIP` installs that generated ZIP as both
`bootanimation.zip` and `rbootanimation.zip`, replaces the module's
`/my_product/media/bootanimation/` overlay, and flags a reboot. The older
`bootanim custom PATH` shell-bake path remains available for host-side use where
ffmpeg/zip exist. The stock ColorOS/OnePlus boot logo is replaced on next boot;
no system partition write is required.

`ctl.sh logs` aggregates `service.log`, `post-fs-data.log` and
`overlay_check.log` for the Advanced tab.

## Requirements and safety

- Requires Mountify (metamodule) and KernelSU / SukiSU with WebUI support.
- About/Hold RROs built by `rro/build.sh` are non-static (`isStatic="false"`,
  priority 600) and toggleable at runtime, so about/hold switches need no
  reboot. The two theme packs are **static** RROs (`isStatic="true"`): a theme
  switch swaps APK files and needs a reboot. No `cmd overlay fabricate` is used
  because file-type fabricated overlays are broken on ColorOS 17 and static RROs
  cannot be toggled at runtime.
- Does not touch keybox, keystore, boot state or appcompat props. Play
  Integrity STRONG is preserved.
- HOS4 is reference only; never flash it. No fastboot is used anywhere.
