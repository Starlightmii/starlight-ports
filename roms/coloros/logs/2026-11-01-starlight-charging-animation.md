# Starlight quickboot charging animation — 2026-11-01

## Result

> SUPERSEDED 2026-11-01: reverted to OPPO originals. See
> `2026-11-01-quickboot-revert-and-text-research.md`.
The normal wired quickboot gauge in `/data/DNA/DNA_V2_FINAL/my_product/media/quickboot`
is now Starlight-themed. OPPO originals are backed up; `system_ext` is untouched.

## Asset schema
- Lookup: `libquickboot.so` uses `/my_product/media/quickboot/` (product
  override) then `system_ext/etc/media/quickboot/`. `_back.png` names exist in
  the binary but not in either shipped dir.
- Normal wired hero: `boot_charger_01..25.png` + `boot_charger_empty.png` +
  `boot_charger_full.png`, 1440x3168 RGBA, ring centre (719.5,1581.5),
  radius 218, stroke 12, green arc growing clockwise from top (frame i =
  i/25*360). Percentage digits are separate 60x96 sprites at the centre.
- `_s_` VOOC, `_s_v_` SUPERVOOC, `_s_v_2_` SUPERVOOC 2.0, `_f_v_`/`_f_s_v_`
  FLASHCHARGE (system_ext, 1080x2400), `_wireless_*` wireless. sweet has no OPPO
  charge IC, so quickboot uses the normal set ("open fastcharger failed, set
  normal anim").

## Generated
- 27 RGBA PNGs, 1440x3168, ~8.1 MB total. Deep nebula, ~190 twinkling stars,
  7 sparkles, gold `33W FAST CHARGE` pill, gold gradient arc with comet head,
  `Starlight` wordmark, `STARLIGHT` header, `sweetin // SM7150` footer.
- Script: `fixes/starlight-charging-animation/scripts/make-quickboot-frames.py`.

## Backup
`/data/DNA/v2_work/quickboot_oppo_original/{my_product,system_ext}` (193 + 238
files) plus `replaced_files.sha256` (27 originals).

## Verification
- 27/27 placed files sha256-match the host render.
- 27/27 backup originals pass `sha256sum -c replaced_files.sha256`.
- `system_ext` 238/238 files byte-identical to backup.
- Pulled samples: PNG 1440x3168 RGBA.
- All `boot_charger_*.png`: 0644 root:root `u:object_r:system_file:s0`.
- File count unchanged: 193. `du -sk`: 14127 (was 7343).

## Not done
No reboot, no flash, no runtime test: the live v1 DSU `/my_product` is
read-only. Repack the v2 image and test a charger boot to see the frames.
