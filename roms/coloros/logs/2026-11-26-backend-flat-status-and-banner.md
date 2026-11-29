# Starlight ColorUI 17 — backend fix + v1 banner (2026-11-26)

## Backend issue found from on-screen screenshot
Nova's `ksu.exec(cmd)` returns only the **last non-empty output line** (confirmed
from decompiled `cq6.exec` → `s03.B`, which returns the last line). The old
multi-line `ctl.sh status` therefore parsed as empty in the WebUI: all status
cards showed `—` / Off / Disabled even though the shell returned correct values.

Fix (backend only): `ctl.sh status` still prints readable multi-line output for
shell use, then appends a final `flat=<base64>` line containing the same data.
The WebUI decodes that last line with `atob`. On-device verification:
- `flat=` line decodes to full key/value set (theme, wallpaper, hold, about,
  bootanim, sounds, pui, gestural, banner=fixed, webui=1, bind=1, banner_file…).
- `hold stock|starlight|galaxy|theme` toggles the correct RRO and calls refresh.
- `about 0|1` toggles the About RRO at runtime.
- `wallpaper material|starlight` rebinds and refreshes the About page.
- `ctl.sh banner PATH` is absent (prints help) — banner-change feature removed.

## Banner
Per user request, the shipped fixed module banner is now the v1 banner from
`/home/starlight/Documents/banner.png` (1672x941 PNG, 2,239,715 B, under the
4 MB manager limit). Copied to module `banner.png` and to the live module dir;
Nova manager cache was cleared with `am force-stop com.sukisu.nova`.

## Artifact
`release/Starlight-ColorUI-Unified-v2.0.zip` rebuilt:
size 564,499,648 bytes, SHA-256
`5def7f5d8aef609c6d4183ffc905fb28a05709cb1276ea6115093e4e98e4052d`.
Shell/JS syntax checks pass. No UI files were changed in this round beyond the
already-pushed flat-status decoder in `app.js`.
