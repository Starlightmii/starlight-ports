# Starlight About branding — ColorOS 17 Settings

Replaces the large ColorOS banner on **Settings → About device** with a
Starlight space banner, adds the Starlight wordmark and the user-provided
dancing-girl animation, makes the banner more animated, and changes the OTA
status pill to `Developer: starlight`.

Tapping `Developer: starlight` opens
[github.com/starlightmii](https://github.com/starlightmii).

This folder is a standalone artifact set for the current ColorOS 17 sweetin
port and for reuse in a future ColorOS port. It is **not** a KernelSU module.
The runtime overlay, video bind, and link helper are applied with scripts.

## Result

- Full-width About card with layered nebulae, constellation network, aurora,
  starfield, star streaks, a rotating orbital HUD, three orbiting satellites,
  expanding pulse rings, a particle vortex, a large four-point Starlight core,
  light sweep, twinkling stars, recurring shooting stars, and the
  `huiyeji.gif` dancing girl on the right.
- Top-left glass HUD: `STARLIGHT // DEVELOPER`,
  `github.com/starlightmii`, and a scanning `TAP DEVELOPER TO CONNECT` line.
- Top-right telemetry chip: `SWEETIN // COS 17` / `STARLINK BUILD 2.0`.
- ColorOS wordmark replaced with a transparent Starlight wordmark (cyan →
  lavender gradient, glow, and underline).
- `Version up to date` replaced with `Developer: starlight`.
- Tapping the developer pill opens the Starlight GitHub profile through a
  small accessibility helper. The whole OTA card is not hijacked.
- The ColorOS `17.0` version label remains, so the result reads
  **STARLIGHT / 17.0 / Developer: starlight**.
- **Custom banner video:** tap the About banner **three times quickly** to open
  the gallery video picker. The selected video loops in an overlay placed over
  the banner bounds, using the accessibility overlay type — no root at tap
  time and no `SYSTEM_ALERT_WINDOW` grant. It closes when you leave Settings.
  The `Developer: starlight` pill still opens GitHub.

## Custom banner video (helper v1.2)

The helper (`com.starlight.aboutlink`, versionCode 3) now listens for both
`TYPE_VIEW_CLICKED` and `TYPE_WINDOW_STATE_CHANGED` from `com.android.settings`.
Three clicks within 900 ms on a banner node (ImageView/VideoView, or a view id
containing `about_device_top`, `banner` or `video`) launch `VideoPickActivity`.
That activity opens `ACTION_GET_CONTENT` with `video/*`, keeps a persistable
read grant, stores the URI in `about_prefs`, and broadcasts back to the service.
The service then adds a looping `VideoView` with
`TYPE_ACCESSIBILITY_OVERLAY` at the banner's screen bounds and removes it when
Settings loses foreground.

Re-run `scripts/apply.sh` after updating the helper APK; `pm install -r`
upgrades v1.1 to v1.2 and the accessibility service is re-enabled. Selected
URI persists across reboots in the helper's SharedPreferences; tap three times
again to replace it.
- The dancing girl is composited into both the static background and the video,
  with a cyan aura, pulsing ground light, and orbital motes. The original
  275-frame GIF is preserved at `assets/huiyeji.gif`.
- The original `ColorOS1506.mp4` About animation is temporarily bind-mounted
  with the 55-second Starlight animation (two full GIF loops); the original file
  stays untouched on disk.
- v1.1 assets are preserved in `assets/archive-v1.1/` for rollback or comparison.

Screenshots:
- `screenshots/about-starlight-v1.png` — first verified static version.
- `screenshots/about-starlight-pre-girl.png` — enhanced result before the girl.
- `screenshots/about-starlight-enhanced.png` — v1.1 live result with the girl.
- `screenshots/about-starlight-v2.png` — v2 live result with the HUD.
- `screenshots/about-starlight-animation-contact-v2.png` — six v2 live captures
  at 0.8 s intervals showing the dance, orbit, pulse, and scan.
- `screenshots/about-starlight-github-link.png` — verified GitHub destination
  after tapping the developer pill.
- `screenshots/banner-effect-frame.png` — a v1.1 raw animation frame.

## Why this uses a fabricated overlay

The target `com.android.settings` APK is OPPO-signed and has no
`<overlayable>` declarations. A normal user RRO signed with a different key is
rejected with:

```
Overlay ... and target ... signed with different certificates,
and the overlay lacks <overlay android:targetName>
```

`cmd overlay fabricate` is a root-only Android shell path that creates a
`FabricatedOverlay` under `com.android.shell`. It bypasses the APK signing
problem and can override drawables and strings without modifying or re-signing
`Settings.apk`. The tested mappings are:

| Target resource | Replacement |
|---|---|
| `drawable/about_device_top_bg_normal` | `assets/background.png` |
| `drawable/about_device_top_video_last_frame_17` | `assets/background.png` |
| `drawable/about_device_top_video_placeholder_17` | `assets/placeholder.png` |
| `drawable/brand_logo` | `assets/logo.png` |
| `string/about_phone_already_last_version` | `Developer: starlight` |

The card's animated background does not come from the last-frame drawable
alone: `AboutDeviceOtaUpdatePreference` plays
`/my_product/decouping_wallpaper/common/wallpaper_group/00_ColorOS15/ColorOS1506.mp4`.
`scripts/apply.sh` bind-mounts `assets/ColorOS1506.mp4` over that file inside
the `zygote64` mount namespace, then restarts Settings.

## Why the link needs a helper

`Developer: starlight` is the `update_text` `COUIButton` inside
`about_device_ota_item.xml`. It is clickable but has no click listener in the
no-update path. The surrounding card opens
`com.oplus.ota/com.oplus.otaui.activity.EntryActivity` through
`OtaUpdateController`, so replacing that action would redirect the whole OTA
card and break system-update access.

A fabricated overlay can replace drawables and strings, but not layouts.
Testing `target="layout/about_device_ota_item"` returned
`Error: For input string: "layout"`; numeric type attempts failed on the file
path. The working solution is a minimal accessibility service in `helper/`:

- Package: `com.starlight.aboutlink`
- Service: `com.starlight.aboutlink.AboutLinkService`
- Listens only for `TYPE_VIEW_CLICKED` from `com.android.settings`.
- Matches the `Developer: starlight` button text/description; it does not read
  window content.
- Opens `https://github.com/starlightmii` with a normal `ACTION_VIEW`.
- Has no launcher activity and collects no data.
- Installed by `apply.sh`; `cmd package unstop` clears the stopped state that a
  fresh install sets, then the service is enabled through
  `enabled_accessibility_services`, preserving any existing services.
- If the helper is already enabled, `apply.sh` removes and re-adds it to clear a
  stale crash/bind state, and retries the secure-setting write for up to 5 s.
- `remove.sh` removes only this service from the enabled list.

The helper is a normal user app. It does not need root after installation and
does not need a reboot. The `apply.sh` script handles installation and the
secure-setting update; `SKIP_HELPER=1` skips it.

## Apply

Copy this folder to the device (or use it directly from the repo), then:

```sh
su -c 'sh /data/local/tmp/starlight-about-branding/scripts/apply.sh'
```

Useful overrides:

```sh
TARGET_PACKAGE=com.android.settings
OVERLAY_NAME=StarlightAbout
VIDEO_PATH=/my_product/decouping_wallpaper/common/wallpaper_group/00_ColorOS15/ColorOS1506.mp4
SKIP_VIDEO=1
SKIP_HELPER=1
ASSETS_DIR=/path/to/assets
HELPER_APK=/path/to/StarlightAboutLink.apk
```

`SKIP_VIDEO=1` applies only the static banner and developer text. This is useful
when the target port has no `ColorOS1506.mp4` or when video playback is broken.
`SKIP_HELPER=1` leaves the GitHub link inactive while keeping the visual
branding.

Verify:

```sh
su -c 'sh scripts/verify.sh'
```

The verifier checks the overlay string/drawables, helper package, accessibility
service, root-namespace original video, and zygote64-namespace Starlight video.

Revert:

```sh
su -c 'sh scripts/remove.sh'
```

`remove.sh` disables the overlay, disables the link service, unmounts the video,
and removes the staging directory. It keeps the helper APK installed; remove it
with `pm uninstall com.starlight.aboutlink` if desired.

The overlay is runtime-only. Re-run `apply.sh` after a reboot, or integrate the
same `cmd overlay fabricate`, bind-mount, and helper-enable steps into the
port's boot flow. There is deliberately no KSU module in this fix.

## Regenerate assets

Requires Python 3, Pillow, NumPy, and FFmpeg:

```sh
python3 scripts/make-assets.py
```

It overwrites `assets/background.png`, `assets/placeholder.png`,
`assets/ColorOS1506.mp4`, and `assets/logo.png`, reading the dancing girl from
`assets/huiyeji.gif`. The GIF is kept as the editable source; replace it with
another transparent GIF to change the character. The script uses a fixed seed
so the generated art is deterministic. The current generator makes a
1080×1080, 30 fps, 55-second H.264 video from two GIF loops.

The script also preserves the static HUD in `background.png`; the animated
scan line, satellite trails, pulse rings, and girl motes are runtime overlays
on top of that base.

## Build the link helper

The helper source is in `helper/`. It needs Android build tools:

```sh
AAPT2=/path/to/aapt2 \
ANDROID_JAR=/path/to/android.jar \
D8_JAR=/path/to/d8.jar \
APKSIGNER_JAR=/path/to/apksigner.jar \
bash helper/build.sh
cp helper/build/StarlightAboutLink.apk assets/
```

The build keeps `helper/debug.keystore` across rebuilds so the signing key does
not rotate. Keep that key locally for upgrades; do not commit it. If the key is
lost or a different key is used, `apply.sh` falls back to
uninstall/reinstall and then rejoins the accessibility service.

## Adapting to another ColorOS build

1. Pull and decode the target Settings APK.
2. Check the resource names in `res/values/public.xml` and the About layout.
3. Update `assets/overlay.xml.in` if any resource name differs.
4. Replace `VIDEO_PATH` if the About video has a different filename/path.
5. Rebuild the helper only if the button package/class/text changes.
6. Run `apply.sh` and verify with `cmd overlay lookup` and `verify.sh`.
7. If a future build adds a proper overlayable, a signed RRO is cleaner; this
   fabricated overlay remains a safe fallback because it does not touch the
   Settings APK.

Do not replace `Settings.apk` directly: the package is OPPO-signed and runs in
`android.uid.system`. Re-signing it can break the shared UID and the boot.
