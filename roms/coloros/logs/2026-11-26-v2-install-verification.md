# Starlight ColorUI 17 v2.0 — install verification (2026-11-26)

ADB reattached (`dd89fda1`). Installed the repackaged zip via
`ksud module install /data/local/tmp/Starlight-v2.zip` and rebooted.

## Results
- Boot completed; module `starlight_colorui_unified` enabled, version v2.0.
- Nova native `liblaapkjdiji.so module list` reports for the module:
  `web=true`, `action=true`,
  `banner=/data/adb/modules/starlight_colorui_unified/banner.png`,
  `mount=true`, `enabled=true`. So the fixed banner and the WebUI are both
  discoverable by the manager.
- `webroot/` contains `index.html`, `style.css`, `glass.js`, `app.js`, assets.
- `ctl.sh status` reports `webui=1`, `banner=fixed`, `banner_file=236066`,
  `bind=1`, saved theme/wallpaper/hold restored, `reboot_needed=0`.
- Overlays registered and applied: `com.starlight.overlay.about` and
  `com.starlight.hold.starlight` enabled; stock/galaxy disabled.
- Service log shows configuration applied at boot.

## Note
The manager shows two separate controls: the old action page (`action=true`)
and the new WebUI (`web=true`). Tap the **WebUI** button on the module card to
open the glass UI; the action button opens the legacy shell menu.

Visual screenshot check was blocked by the device lockscreen/NotificationShade
(framebuffer capture is black), so the WebUI render was verified in headless
Firefox plus the manager's own web/banner flags above.
