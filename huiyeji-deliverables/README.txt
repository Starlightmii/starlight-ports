Huiyeji boot animation — deliverables
======================================
1) huiyeji_1080x2400.gif
   The animation as currently rendered at boot size (1080x2400).
   Use this as a size/layout reference.

2) huiyeji_1080x2400_frame_preview.png
   One frame (mid animation) at final size so you can see the medium centered fit.

3) huiyeji_source_frames_1272x423.zip
   The ORIGINAL low-res frames (60 part0 + 60 part1 PNG, 1272x423).
   These are the real artwork. Re-render / redraw these at a higher resolution
   (ideally >=1080x2400) and send them back, and we will bake them into the
   module at native quality (no upscale pixelation).

Why it looks pixelated
======================
The source artwork is only 1272x423; scaling it up ~2.6x to fill the
1080x2400 canvas inevitably softens/edge-steps. We rebuilt the module frames
with high-quality no-chroma-subsample JPEG to reduce block artifacts, but the
only real fix is a higher-resolution source. Give us a bigger GIF/MP4/PNG
sequence (>=1080x2400) and we'll rebuild cleanly.
