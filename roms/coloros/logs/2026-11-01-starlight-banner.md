# Starlight banner build — 2026-11-01

## State
task: starlight-banner
status: done
last_verified: >-
  ffprobe starlight_banner.mp4 -> h264 High 1080x1080 30fps 825 frames 27.5s
  11,344,685 bytes; 6 sampled frames (0-5s) all variance ~1691-1737, ~90%
  dark-blue pixels, title band 17.4k bright px, gold pill 46,975-46,979 px with
  identical bbox (96,898,647,997); SVG parsed, 1 link with href/target wrapping
  the button; rsvg render matches.
next_step: none (assets in roms/coloros/fixes/starlight-about-branding/assets).

## Plan
- 1080x1080, 30 fps, 825 frames (27.5 s) so the 275-frame GIF loops exactly 3 video frames per GIF frame.
- Static gold Developer pill (last composited layer) at x=96 y=898 w=552 h=100.
- Title band at y=222, subtitle y=336, HUD top-left/top-right, girl right at (730,676).
- Poster captured from uncompressed frame 120 (t=4.0 s).
- SVG generated with gradient vectors, embedded girl PNG, animated stars/orbit, real <a href> on the button.

## Log
- 2026-11-01 inspected reference assets and manifest; fonts DejaVu + JetBrains present; numpy 2.5.3, PIL 12.3.
- 2026-11-01 wrote scripts/make-starlight-banner.py (Pillow+NumPy -> rawvideo -> x264).
- 2026-11-01 fixed GIF premultiplied resize + rim alpha (opaque square bug) and PIL rounded_rectangle xy args.
- 2026-11-01 rendered 1080x1080, 30fps, 825 frames; CRF 16 preset slow; poster at t=4.0.
- 2026-11-01 strengthened shooting-star trail (continuous, glowing head) and added 0.6s/3.4s passes.
- 2026-11-01 generated SVG (520 stars, CSS twinkle, SMIL orbit/pulse, embedded girl PNG, gold button <a href>).
- 2026-11-01 verification: ffprobe h264 High 1080x1080 30/1, 825 frames, 27.5s, 11.3 MB; frames 0-5s nonblank/dark-blue/title/gold all pass.
- 2026-11-01 gold mask in decoded frames: 46976/46975/46975/46975/46979/46979 (spread 4px = 0.009%), bbox (96,898,647,997), centroid (371.0,947.4) in all.
- 2026-11-01 SVG: 1 <a>, href + xlink:href = https://github.com/starlightmii, target=_blank, wraps title/pill/text.
- 2026-11-01 rsvg-convert render 1080x1080: variance 2386, title 17,711 px, gold 47,085 px.
