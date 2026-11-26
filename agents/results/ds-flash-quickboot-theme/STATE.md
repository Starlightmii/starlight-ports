# Starlight quickboot charging animation

## State
task: ds-flash-quickboot-theme
status: done
last_verified: >-
  my_product/media/quickboot = 193 files, 14127 KB; 27/27 placed frames sha256
  match host render; 27/27 backup originals pass sha256sum -c; system_ext (238
  files) byte-identical to backup; pulled samples PNG 1440x3168 RGBA; all
  boot_charger png 0644 root:root u:object_r:system_file:s0.
next_step: none here — repack the v2 my_product image and charger-boot test.

## Findings
- libquickboot.so lookup: /my_product/media/quickboot/ (product override) then
  system_ext/etc/media/quickboot/; _back.png names referenced but absent.
- Normal wired hero: boot_charger_01..25 + empty + full, 1440x3168 RGBA, ring
  centre 719.5,1581.5 r=218 stroke=12, green arc 0->360 clockwise over 25
  frames, digits composited at centre. sweet has no OPPO charge IC -> normal.
- Other sets: _s_ VOOC, _s_v_ SUPERVOOC, _s_v_2_ SUPERVOOC 2.0, _f_v_/_f_s_v_
  FLASHCHARGE (system_ext 1080x2400), _wireless_*.

## Approach
(a) restyle the active normal wired set in my_product; keep OPPO originals in
/data/DNA/v2_work/quickboot_oppo_original and leave system_ext untouched as the
OPPO fallback. Theme: deep nebula, 190 twinkling stars + 7 sparkles, gold
33W FAST CHARGE pill, gold gradient arc with comet head, Starlight wordmark,
STARLIGHT header and sweetin/SM7150 footer. Centre 300x180 kept clear.

## Log
- 2026-11-01 pulled both quickboot dirs; measured schema/geometry; confirmed
  hero set and 25-frame arc progression.
- 2026-11-01 backed up both dirs (193/238 files) + replaced_files.sha256.
- 2026-11-01 wrote roms/coloros/fixes/starlight-charging-animation/scripts/
  make-quickboot-frames.py; first render exposed arc-not-masked bug and an
  over-bright nebula; fixed arc*=stroke and dimmed the palette.
- 2026-11-01 rejected palette PNG (median dropped cyan/violet brand text,
  maxcoverage banded, custom dithered crosshatched the ring); kept RGBA.
- 2026-11-01 rendered 27 frames (8.1 MB), staged on device, sha256-verified,
  copied over the 27 my_product originals, chown/chmod/chcon applied.
- 2026-11-01 verified: placed hashes match, backup 27/27 OK, system_ext 238/238
  unchanged, count 193, du 14127 KB, pulled samples 1440x3168 RGBA.

## Backup
/data/DNA/v2_work/quickboot_oppo_original/{my_product,system_ext}
+ replaced_files.sha256 (27 entries)

## Repo
roms/coloros/fixes/starlight-charging-animation/{manifest.yaml,README.md,
scripts/make-quickboot-frames.py,assets/preview.png,assets/contact-sheet.png}
roms/coloros/manifest.yaml -> fixes entry appended
