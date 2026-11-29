# Boot-animation injection + MP4 bake handoff (Starlight ColorUI 17)

- Date: 2026-11-26
- Device: CPH2573IN / CPH2573 / OP595DL1, ColorOS 17 / Android 17
- Research: two read-only general subagents. No ROM, module, or device files were modified.
- Purpose: give this to the next AI so it can correctly add new boot animations baked from MP4 videos into our KernelSU module.

## 0. Bottom line

- Boot animations are **not live-swappable**. They are stored as two ZIPs in the module overlay path and read once by `/system/bin/bootanimation` at boot:
  - `bootanimation.zip` → normal boot
  - `rbootanimation.zip` → shutdown/reboot (`bootanimation -r`)
- Our module installs them at:
  - module source: `system/my_product/media/bootanimation/`
  - runtime overlay destination: `/my_product/media/bootanimation/`
- Mountify provides the overlay; no flashing, fastboot, or direct `/system` write is needed.
- A correct MP4 bake must produce **stored (uncompressed) ZIPs** containing `desc.txt`, `part0/`, `part1/` with PNG frames, `0644 root:root u:object_r:system_file:s0`.
- Current `ctl.sh bootanim` accepts only `oneplus|oppofx`. The current WebUI Boot tab shows only those two and its "Import Boot Animation" button is a stub — backend custom import is pending.

## 1. Existing boot-animation ZIP inventory

Four unique binaries; 16 on-disk copies collapse to these four hashes.

| ID | Size (B) | SHA-256 | `desc.txt` g-line | Frames | Pattern | Resolution | fps |
|---|---:|---|---|---|---|---|---|
| OnePlus boot | 2,130,482 | `b155e10c8e7c261296ff58fec7e83d24518858c3a3dc736a55f5dc5e68ba6a08` | `g 1272 423 0 706 60 ` | part0=133 (`OnePlus_000`–`132`), part1=88 (`OnePlus_000`–`087`) | `OnePlus_%03d.png` | 1272×423 | 60 |
| OnePlus rboot | 595,373 | `46ad5dadaff9dd9728a3b9154b5b6a8195e67af290d1f029659ed8d390a58bfe` | `g 1272 423 0 706 60 ` | part0=60, part1=1 | `OnePlus_%03d.png` | 1272×423 | 60 |
| OPPO FX boot | 3,636,209 | `e472b2ba835e1b46b10cc6822b2f290e5683ff57a86f930499255ab181de882d` | `g 1256 677 0 599 60 ` | part0=142 (`FINDX_000`–`141`), part1=86 (`FINDX_000`–`085`) | `FINDX_%03d.png` | 1256×677 | 60 |
| OPPO FX rboot | 381,929 | `7c8417499f2ecd577876d39613bb77e9cafbe908114e089238506ef09fb7370b` | `g 1216 177 0 813 60 ` | part0=60, part1=1 | `OPPO_%03d.png` | 1216×177 | 60 |

`p 1 0 part0` = play intro once. `p 0 0 part1` = loop forever. At 60 fps: OnePlus boot ≈2.217 s + 1.467 s loop; OPPO FX boot ≈2.367 s + 1.433 s loop.

### Exact ZIP paths (all verified identical to the hashes above)

Module source:

```text
roms/coloros/fixes/starlight-colorui-unified/assets/bootanimation/oneplus/bootanimation.zip
roms/coloros/fixes/starlight-colorui-unified/assets/bootanimation/oneplus/rbootanimation.zip
roms/coloros/fixes/starlight-colorui-unified/assets/bootanimation/oppofx/bootanimation.zip
roms/coloros/fixes/starlight-colorui-unified/assets/bootanimation/oppofx/rbootanimation.zip
roms/coloros/fixes/starlight-colorui-unified/system/my_product/media/bootanimation/bootanimation.zip   # active OnePlus pair
roms/coloros/fixes/starlight-colorui-unified/system/my_product/media/bootanimation/rbootanimation.zip
```

AI handoff copy:

```text
/tmp/opencode/starlight-under50/assets/bootanimation/oneplus/{bootanimation,rbootanimation}.zip
/tmp/opencode/starlight-under50/assets/bootanimation/oppofx/{bootanimation,rbootanimation}.zip
/tmp/opencode/starlight-under50/system/my_product/media/bootanimation/{bootanimation,rbootanimation}.zip
```

Upstream extracted modules:

```text
/tmp/opencode/colorui_merge/v3/oneplus/my_product/media/bootanimation/{bootanimation,rbootanimation}.zip
/tmp/opencode/colorui_merge/v3/oppofx/my_product/media/bootanimation/{bootanimation,rbootanimation}.zip
```

Upstream source zip:

```text
/home/starlight/Downloads/ColorUI 17.0 @KayokoProject - @FifthSnow(3).zip
```

Embedded copies exist in:

```text
roms/coloros/fixes/starlight-colorui-unified/release/Starlight-ColorUI-Unified-v2.0.zip
/tmp/opencode/starlight-under50/starlight-under50.zip
```

## 2. MP4 candidates for baking into boot animations

These are the real MP4 sources available. An AI can bake any of them into a new boot animation variant.

| Path | Size (B) | Resolution | fps | Duration |
|---|---:|---|---|---|
| `roms/coloros/fixes/starlight-colorui-unified/assets/wallpapers/base.mp4` | 47,695,583 | 1080×1080 | ~60 | 23.475 s |
| `roms/coloros/fixes/starlight-colorui-unified/assets/wallpapers/material.mp4` | 29,846,918 | 1080×1080 | ~60 | 14.582 s |
| `roms/coloros/fixes/starlight-colorui-unified/assets/wallpapers/big.mp4` | 123,478,176 | 1080×1080 | ~60 | 60.411 s |
| `roms/coloros/fixes/starlight-colorui-unified/assets/wallpapers/galaxy.mp4` | 27,458,098 | 1080×1080 | ~60 | 14.489 s |
| `roms/coloros/fixes/starlight-colorui-unified/assets/hold/galaxy.mp4` | 27,458,098 | 1080×1080 | ~60 | 14.489 s |
| `roms/coloros/fixes/starlight-about-branding/assets/ColorOS1506.mp4` | 13,245,870 | 1080×1080 | 30 | 55.000 s |
| `roms/coloros/fixes/starlight-about-branding/assets/starlight_banner.mp4` | 11,344,685 | 1080×1080 | 30 | 27.500 s |
| `roms/coloros/fixes/starlight-about-branding/assets/archive-v1.1/ColorOS1506.mp4` | 3,898,188 | 1080×1080 | 30 | 27.500 s |

Notes:

- `big.mp4` exists in the module source but **not** in `/tmp/opencode/starlight-under50/assets/wallpapers/` (the under-50 MB copy excluded it).
- `assets/wallpapers/starlight.mp4`, `assets/hold/stock.mp4`, and `assets/hold/starlight.mp4` were deleted by user request. Do not re-add them without asking. Their data still exists embedded in prebuilt RROs and the stale release zip, but source files are not present.
- WebUI preview MP4s under `webroot/assets/videos/` are small 4-second previews, not installable boot animations.

## 3. How injection works

### Current module logic

`roms/coloros/fixes/starlight-colorui-unified/ctl.sh:259-270`:

```sh
bootanim)
  case "${2:-}" in
    oneplus|oppofx)
      mkdir -p "$MODDIR/system/my_product/media/bootanimation"
      rm -f "$MODDIR"/system/my_product/media/bootanimation/*.zip
      cp -af "$MODDIR"/assets/bootanimation/"$2"/*.zip "$MODDIR/system/my_product/media/bootanimation/"
      setv bootanim "$2"; need_reboot
      echo "Bootanimation set to $2; reboot required"
      ;;
    *) echo "usage: ctl.sh bootanim oneplus|oppofx" ;;
  esac
```

- `setv` writes `bootanim=NAME` to `/data/adb/starlight_colorui/config.conf`.
- `need_reboot` writes `/data/adb/starlight_colorui/reboot_needed`.
- `post-fs-data.sh:11` clears `reboot_needed` at next boot.
- `service.sh` only calls `ctl.sh apply`, and `ctl.sh apply` applies wallpaper/hold/about — **bootanim is not re-applied at runtime**. It is already baked into the module tree at install or `ctl.sh bootanim` time.

### Upstream behavior

Only `v3/customize.sh:244-285` had a boot-animation menu:

```sh
SRC_DIR="oppofx/my_product/media/bootanimation"   # VOLUME UP
SRC_DIR="oneplus/my_product/media/bootanimation"  # VOLUME DOWN
TARGET_DIR="$MODPATH/system/my_product/media/bootanimation"
mkdir -p "$TARGET_DIR"
cp -rf "$MODPATH/$SRC_DIR/"* "$TARGET_DIR/"
rm -rf "$MODPATH/oppofx" "$MODPATH/oneplus"
```

Our module keeps both variants permanently in `assets/bootanimation/` and exposes a runtime WebUI/CLI switch instead of an installer volume-key choice.

### Device/runtime paths

Read-only device findings:

```text
/data/adb/modules/starlight_colorui_unified/system/my_product/media/bootanimation/
  bootanimation.zip   0644 root:root u:object_r:system_file:s0
  rbootanimation.zip  0644 root:root u:object_r:system_file:s0

/my_product/media/bootanimation/
  bootanimation.zip   0644 root:root u:object_r:system_file:s0
  rbootanimation.zip  0644 root:root u:object_r:system_file:s0
```

Mountify exposes:

```text
overlay /my_product/media ... lowerdir=/mnt/vendor/mountify/my_product/media:/my_product/media
```

`/system/etc/init/bootanim.rc` defines one-shot services:

```text
service bootanim   /system/bin/bootanimation
service rbootanim  /system/bin/bootanimation -r
```

The bootanimation binary resolves `/my_product/media/bootanimation/bootanimation.zip` and `/my_product/media/bootanimation/rbootanimation.zip` first on this build. `/system/media`, `/data/local/bootanimation.zip`, `/product/media`, and other `/my_*` boot paths are absent. No other installed module supplies a bootanimation.

## 4. Correct MP4 → bootanimation bake spec

A new variant must produce a folder like:

```text
assets/bootanimation/<new_name>/
  bootanimation.zip
  rbootanimation.zip
```

Each ZIP must contain, at archive root:

```text
desc.txt
part0/
part1/
```

No wrapper folder. All entries must be **stored**, not deflated (`zip -0 -r`). Reference ZIPs have 100% stored entries.

### `desc.txt` format

Exact reference shape; note trailing space after fps and trailing blank/whitespace lines:

```text
# global width height offsetx offsety fps
#
g 1272 423 0 706 60 

p 1 0 part0
p 0 0 part1
    
 
```

Syntax:

```text
g <width> <height> <offsetX> <offsetY> <fps>
p <play_count> <pause_frames> <part_dir>
```

- `p 1 0 part0` = play intro once
- `p 0 0 part1` = loop forever
- rboot uses a short hold (60 frames + 1 still frame)

### Frame requirements

- PNG, 8-bit colormap, non-interlaced.
- Zero-padded sequential names: `NAME_000.png`, `NAME_001.png`, …
- Dimensions must exactly match the `g` line.
- fps 60 to match existing assets.

Reference dimensions:

| Variant | boot dimensions | rboot dimensions |
|---|---|---|
| OnePlus-style | 1272×423 | 1272×423 |
| OPPO FX-style | 1256×677 | 1216×177 |

### Permissions / SELinux

After generating:

```sh
chmod 0644 bootanimation.zip rbootanimation.zip
chcon u:object_r:system_file:s0 bootanimation.zip rbootanimation.zip
```

If placed via module `system/my_product/media/bootanimation/`, KernelSU/Mountify + `customize.sh` `set_perm_recursive 0 0 0755 0644` handles mode; `cp -af` preserves context. If regenerating on-device, re-apply `chcon`.

## 5. What the next AI should implement

### Required deliverables

1. **A bake script** (e.g., `tools/bake-bootanimation-from-mp4.sh`) that:
   - takes `INPUT_MP4`, `VARIANT_NAME`, `STYLE` (`oneplus` or `oppofx`), and optional duration/fps;
   - extracts PNG frames with ffmpeg at 60 fps;
   - scales/pads to the correct dimensions for the chosen style;
   - splits frames into `part0/` intro and `part1/` loop/hold;
   - writes `desc.txt` with the exact g-line and p-lines;
   - creates `bootanimation.zip` and `rbootanimation.zip` with `zip -0 -r`;
   - writes them to `roms/coloros/fixes/starlight-colorui-unified/assets/bootanimation/<VARIANT_NAME>/`.

2. **Backend update** in `ctl.sh:259-270`:
   - add the new variant name to the accepted `case` list;
   - keep the same copy/reboot behavior;
   - update help text at `ctl.sh:316`.

3. **UI update** in `/tmp/opencode/starlight-under50/webroot/app.js`:
   - add the new variant to `BOOTS` with a real preview MP4 in `webroot/assets/videos/`;
   - keep the Boot tab layout;
   - do not remove `oneplus` or `oppofx`.

4. **Manifest/report update**:
   - add the new variant to `manifest.yaml` and a report under `roms/coloros/logs/`.

### Suggested ffmpeg outline

Normalize to the chosen g-line dimensions, extract at 60 fps, then split frames. Example for OnePlus-style boot:

```sh
ffmpeg -i input.mp4 -vf "scale=1272:423:force_original_aspect_ratio=decrease,pad=1272:423:(ow-iw)/2:(oh-ih)/2,format=rgb24" -r 60 frames/NAME_%03d.png
```

Then build stored ZIPs:

```sh
cd build_dir
zip -0 -r bootanimation.zip desc.txt part0 part1
```

Generate a 2–4 second 480px preview MP4 for the WebUI from the same source:

```sh
ffmpeg -i input.mp4 -t 4 -vf "scale=480:-2" -an -c:v libx264 -crf 30 -movflags +faststart webroot/assets/videos/<name>.mp4
```

## 6. Guardrails

- Do **not** flash, fastboot, write `/system`, or modify ROM partitions.
- Do **not** use deflate compression in the boot ZIPs; all entries must be stored.
- Do **not** change the existing oneplus/oppofx ZIPs unless explicitly asked.
- Do **not** re-add deleted user-removed assets (`assets/hold/stock.mp4`, `assets/hold/starlight.mp4`, `assets/about/*.png`, `assets/wallpapers/starlight.mp4`).
- Boot animation changes require reboot; there is no live reload path.
- Keep `0644 root:root` and `u:object_r:system_file:s0`.
- The current WebUI "Import Boot Animation" button is cosmetic only; a real custom import needs backend support and should not be promised until implemented.

## 7. Acceptance checks

After a new MP4-baked variant is added:

```sh
unzip -l assets/bootanimation/<name>/bootanimation.zip | head
unzip -p assets/bootanimation/<name>/bootanimation.zip desc.txt
sha256sum assets/bootanimation/<name>/*.zip
ls -lZ system/my_product/media/bootanimation/
adb shell 'ls -lZ /my_product/media/bootanimation/'
adb shell 'cat /data/adb/starlight_colorui/config.conf'
```

Expected:

- `desc.txt` at ZIP root, `part0/` and `part1/` at root.
- All ZIP entries stored.
- Frame dimensions equal the g-line.
- Files are `0644 u:object_r:system_file:s0` in both module overlay source and `/my_product/media/bootanimation/`.
- `ctl.sh bootanim <name>` copies both ZIPs, writes config, and sets `reboot_needed`.
- WebUI Boot tab shows the new variant with a working preview.

## 8. Implemented bake tool and dynamic backend support

- Bake script: `roms/coloros/fixes/starlight-colorui-unified/tools/bake-bootanimation.sh` (executable).
  - Usage: `tools/bake-bootanimation.sh <input.mp4> <variant_name> [oneplus|oppofx] [intro_seconds] [loop_seconds]`.
  - Writes `assets/bootanimation/<variant_name>/{bootanimation.zip,rbootanimation.zip}` with header comments in `desc.txt`, style-specific offsets, 60 fps PNG frames, stored ZIP entries, and rboot hold frames from the end of the source.
- `ctl.sh` now accepts any sanitized variant name that has both ZIPs under `assets/bootanimation/`, not only `oneplus|oppofx`. No backend edit is needed after baking a new variant; only add a WebUI preview entry in `app.js` `BOOTS`.
