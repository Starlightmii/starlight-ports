# Revert Starlight quickboot restyle + research minimal text branding — 2026-11-01

## State
task: quickboot-revert-and-text-research
status: done (Part 1 complete; Part 2 research complete, text change NOT applied)
last_verified: `cd .../my_product/media/quickboot && sha256sum -c
  /data/DNA/v2_work/quickboot_oppo_original/replaced_files.sha256` -> 27 OK, 0 FAILED
next_step: none — awaiting user approval for any text branding

## Log
- ls /data/DNA/v2_work -> quickboot_oppo_original + quickboot_starlight present
- donor vs backup sha256 -> 27/27 MATCH (backup is true OPPO original)
- FINAL boot_charger_{01..25,empty,full} vs backup -> 27/27 DIFF (restyled in place)
- copied 27 originals from backup -> FINAL, chown 0:0, chmod 0644
- sha256 -c replaced_files.sha256 -> 27 OK / 0 FAILED
- whole-dir name+hash diff FINAL vs donor -> no DIFF lines (byte-identical set)
- du -sk quickboot -> 7343 (was 14127 when restyled)
- no restyle artifacts found anywhere under DNA_V2_FINAL

## Part 1 — REVERT (DONE)
- Source: `/data/DNA/v2_work/quickboot_oppo_original/my_product/` (verified == donor
  `/data/DNA/DNA_DNA_PORT_ROM/my_product/media/quickboot/` for all 27).
- Target: `/data/DNA/DNA_V2_FINAL/my_product/media/quickboot/`
- 27 files, 0644 root:root, `u:object_r:system_file:s0`, count 186 `boot_charger_*.png`.
- system_ext (`/data/DNA/DNA_V2_FINAL/system_ext/etc/media/quickboot`) never touched.
- Backup kept at `/data/DNA/v2_work/quickboot_oppo_original/` (my_product + system_ext
  + replaced_files.sha256).
- Restyled copies kept at `/data/DNA/v2_work/quickboot_starlight/` (27 files).

## Part 2 — TEXT RESEARCH (done, nothing applied)

### Asset reality (normal wired path on sweetin)
- Draw list is a static table in `libquickboot.so` .data @ 0xb967e0..0xb96b00:
  `boot_charger_01..25.png` + `boot_charger_empty.png`, then `boot_charger_number_0..9.png`
  (60x96) and `boot_charger_number_percentage.png` (60x56, the "%" glyph).
- `boot_charger_01..25` + `empty` = 1440x3168 RGBA, **ring gauge only, zero text**.
- `boot_charger_full.png` = static state, **"100%" baked into the PNG**.
- `_back.png` variants = dual-screen/back display, not shipped.
- `_p` digit set (`boot_charger_number_p_*`) = second digit style, not shipped.

### Where brand text actually lives
- Brand text is **baked into the frame PNGs per charge type**, not rendered:
  - `boot_charger_s_v_*` (system_ext, 1256x2760) -> "SUPERVOOC" drawn in the ring centre.
  - `boot_charger_s_*` (VOOC), `_s_v_p_*` (SUPERVOOC 2.0) -> same pattern.
  - The **normal** set carries no brand text at all, which is what sweetin uses
    (`open fastcharger failed, set normal anim`).
- `libquickboot.so` does **no runtime text rendering**:
  - app code's only draw calls: `ui_draw_background`, `ui_draw_type_icon`,
    `ui_update_screen`, `ui_clear_screen`, `ui_fill_color` (see `ChargeUi::update`).
  - zero `drawTextBlob`/`SkFont` calls from app code; no `fonts.xml` path anywhere;
    Skia/hwui/minikin/ft2 are statically linked only for image effects
    (`OplusMaterialEffect`, gradient blur, precache).
- Logo hook is dead:
  - `Config::getLogoName()` (0x53ead8) = `getResPath()` + `SystemProperties::get(
    "ro.qboot.logo.name", "oppp_logo.png")` -> `/my_product/media/quickboot/oppp_logo.png`.
  - but `ui_show_logo(int)` (0x5418a0) is `bti c; ret` — a no-op stub, and the asset
    does not ship in either quickboot dir.
  - `boot_charger_logo_myproduct.txt` string exists in .rodata but is **unreferenced**
    in .text (0 hits on adrp/add scan). Donor ships it 0 bytes.
- `ro.quickboot.custom` easter egg: value `"pikachu"` swaps the asset table to the
  `boot_charger_s_v_p_*` (SUPERVOOC 2.0) set. Not a text hook.
- `quickboot` binary is a 14 KB loader (dlopen libquickboot + `_main`), no strings.
- No wattage ("33W"/"65W") string exists anywhere in libquickboot or quickboot.

### Conclusion
There is **no asset-only or property-only slot** that adds text without editing frames.
To show "Starlight" + "33W max" while keeping the animation untouched, either:
  (a) edit frame PNGs -> changes animation visuals (rejected by user), or
  (b) patch `libquickboot.so` to draw a text/bitmap overlay -> needs binary patch/rebuild, or
  (c) accept a text-only edit of the single static `boot_charger_full.png` (100% screen only).

Least-invasive recommended path (needs approval): (c) only — add a small
"Starlight · 33W max" caption to `boot_charger_full.png` (1 static PNG, not part of the
25-frame loop), leaving all 25 animation frames byte-identical to OPPO. If a caption on
the animated screen is required, that is (a) or (b) and must be chosen explicitly.

## Not done
- No text branding applied.
- No reboot, no flash.
- Repo fix folder `roms/coloros/fixes/starlight-charging-animation/` left in place
  (tracked source; deletion needs approval).
