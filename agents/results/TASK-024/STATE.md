# TASK-024 — display cutout overlay (v2 tree, version 25022)

## State
task: TASK-024
status: done
last_verified: 2026-11-01 tree copy decodes with sweet cutout + rect; sha256 b49596a8...; -rw-r--r-- root root u:object_r:vendor_overlay_file:s0
next_step: none (DSU validation belongs to TASK-008)

## Result
- Tree overlay: /data/DNA/DNA_V2_FINAL/my_product/overlay/android_framework_res_overlay.display.product.25022.apk
- ORIGINAL cutout was `M -42,0 L -42,160 L 42,160 L 42,0 Z` (NOT the -37/93 rectangle goal.md/doc claims for 24851; 25022 differs).
- Original had NO config_mainBuiltInDisplayCutoutRectApproximation string.
- Patched: cutout -> `M -24.5 51.75 a 24.5 24.5 0 1 0 49 0 a 24.5 24.5 0 1 0 -49 0 Z`,
  added rect approx -> `M 0,0 H -33 V 93 H 33 V 0 H 0 Z`.
- Signed APK: /home/starlight/.cache/work/display_overlay_25022_sweet.apk
  sha256 b49596a83424fd410814c589e9eb36f0350a9a47f27b1dd65666150e6ab07e0f
- Donor backup (host): /home/starlight/.cache/work/android_framework_res_overlay.display.product.25022.donor.apk
  sha256 0217da8de54ca144db3b3d45ebf4814a5a87d2d8bab4798eb83d7953d4a16c58
- oplus_framework_res_overlay.display.product.25022.apk: decoded -> targetPackage "oplus", only drawable oplus_rc_cutout; NO cutout config strings. Unchanged
  (sha256 9fe0d573e7d68d152e067fdfa677443086ae9d66753f30f90b22118b0af0f495).
- find /data/DNA/DNA_V2_FINAL for *display.product* -> only those two files.

## Log
- 22:18 pulled both 25022 APKs; sha256 android 0217da8d..., oplus 9fe0d573...
- 22:18 apktool d android_25022_donor.apk -> current cutout `M -42,0 L -42,160 L 42,160 L 42,0 Z`; no rect approx key
- 22:19 rewrote res/values/strings.xml with sweet cutout + rect approx; apktool b -> 3225 B unsigned
- 22:20 zipalign -p 4 + apksigner (overlay.jks) -> display_overlay_25022_sweet.apk 12632 B
- 22:20 apksigner verify OK (CN=Starlight Overlay); apktool re-decode shows both sweet values
- 22:20 pushed to tree, chown 0:0, chmod 0644, chcon vendor_overlay_file; device sha256 matches host
- 22:21 pulled tree copy back + decoded: cutout + rect approx are sweet values
