# Task 1 — V2 display + cutout fix (2026-11-20)

No flash, no reboot, no packing, no live-partition write. Tree: `/data/DNA/DNA_V2_MERGED`.

## Sources used
- V8: `2026-11-03-screenhole-fix-v4.md`, `2026-11-03-statusbar-tint-diagnosis.md`,
  `2026-11-04-camera-ring-overlay-fix.md`, `fixes/camera-cutout-mask/`,
  `fixes/display-cutout-sweet/`, gap audit D1–D3.
- LIVE Lunaris AOSP (read-only): `dumpsys display` cutout =
  `Rect(507,0-573,93)`, `cutoutSpec={M -24.5 51.75 a 24.5 24.5 ... 49 0 ...}`,
  density 440, rounded corners 90px; `dumpsys window` insets `Rect(0,93-0,0)`.
- V8 values were already centred and matched the live ROM; kept as source of truth.

## Changes baked
1. `system/my_product/build.prop`:
   - line 99 `ro.oplus.display.screenhole.positon` `595,42:677,124` → **`507,40:573,123`**
     (misspelling `positon` preserved — SystemUI reads that exact key).
   - line 113 `ro.oplus.density.fhd_default` `480` → **`440`**.
   - line 115 `ro.sf.lcd_density` `560` → **`440`**.
2. `system/my_product/overlay/oplus_framework_res_overlay.display.product.24863.apk`
   → replaced with V8 `camera-cutout-mask/patched/...25022.apk` renamed to `.24863.apk`
   (sha256 `d29444ff…d040b`). Its `oplus_rc_cutout.png` is the transparent V8 asset,
   removing the black ring. Manifests verified identical between V2 and V8 overlays
   (package `oplus.frameworkres.overlay.display.product`, static, priority 700,
   target `oplus`); resource sets verified identical. This covers the collapsed-island
   case because the same drawable is used in both expanded/collapsed ScreenDecor paths.
3. `system/my_product/overlay/android_framework_res_overlay.display.product.24863.apk`
   → replaced with V8 `display-cutout-sweet/patched/...24851.apk` renamed to `.24863.apk`
   (sha256 `79841bb5…0532`). This carries the sweet cutout dims/status-bar heights.
4. `config/system_file_contexts`: added explicit entries for both `.24863.apk` overlays.
5. `config/system_fs_config`: entries for both overlays already present (0644).

## Not needed
- New MIUI Global vendor `build.prop` already has `ro.sf.lcd_density=440`; no
  `init.qcom.early_boot.sh` exists in this vendor, so no vendor density edit was staged.
- No change to `com.android.SystemUIResOverlay.24863.apk` — it contains no cutout drawable.

## Verification
- grep confirmed all three prop values.
- APKs hashed; manifests/resources compared with V8 originals.
- Live ROM values recorded above; V8 + live agree on centred 49 px hole.
- `getenforce` remains Enforcing. No images/ZIP created.

## Residual risk
Collapsed-island behaviour can only be fully confirmed after first boot; the same
transparent drawable is used by both states, but V8's earlier report noted the expanded
state was correct. If a collapsed-state ring remains, the next step is to dump
`cmd overlay dump oplus.frameworkres.overlay.display.product` and `dumpsys statusbar`
on the first boot and patch the specific SystemUI ImageView dimension.
