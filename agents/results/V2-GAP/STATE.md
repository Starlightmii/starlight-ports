# V2-GAP — V8 → V2 parity audit

## State
task: V2-GAP
status: done
last_verified: `du -sb` on V2 tree -> active tree 8,902,561,414 B (8.903 GB) = goal §15's 8.90 GB (so that figure is the UNCOMPRESSED tree, not packed EROFS); V8 packed images measured 6.46 GB total; `ro.sf.lcd_density=560` / `ro.oplus.density.fhd_default=480` at `system/my_product/build.prop:111-115`; `ro.oplus.display.screenhole.positon=595,42:677,124` at `system/my_product/build.prop:99`; `GoogleVelvet_CTS` in `_removed/my_product/priv-app/` (donor original still at `/data/DNA/DNA_coloros_17_one_plus_15/my_product/priv-app/GoogleVelvet_CTS`); `_removed` total 8,002,465,338 B; `_glue_system` 344,160,796 B, `_glue_vendor` 35,856,100 B; no `vendor/` tree and no `*.img` in V2 tree.
next_step: none — hand report to owner; execute §3 display fixes (D1/D2/D3) before V2-09 packing.

## Log
- 2026-11-20 read V8 manifest + v4/v8 verification, v8 pack/compress/release, v7 identity/services, v6 secure/atfwd, screenhole, about, cts, cust, IMS, telephony logs.
- 2026-11-20 verified DONE in V2: Kaorios jars+toolbox+perms, cts/aod/telephony scripts+rc, CtsFrameworkOverlay, InstallerX, Via, Messages/Phonesky, Aod.apk, Dolby app+perms+hiddenapi, 14 Dolby vendor glue files, atfwd/mi_ric/dms/qcom rc + RIL patch + VINTF in `_glue_vendor`, identity props (display.id, brand/model, OPSM7150, clientidbase, sweetin, CN_VERSION=false), Gboard, theme/wallpaper 270, quickboot 193, AI apps.
- 2026-11-20 verified MISSING: screenhole 595 vs 507; density 560/480 vs 440; opaque cutout png 1,924 B; no camera app / packagelist / camera name prop; engineercamera+cota permission XMLs + 17 residual pkg refs; no GSA/Velvet + no CONTEXTUAL_SEARCH feature xml + SystemUI cts stub; no About/Settings/Anim overlays (banner only staged 42,871,509 B); no aboutlink perms; no perf script; no charging-animation frames (`boot_charger_01` V2 `e3686abb…` vs themed `2c527d34…`); no fixvideos patch (vendor not assembled); IMS still donor `ims.apk` (hybrid not carried).
- 2026-11-20 verified INTENTIONAL differences: secure flags 1/1/0 (V8 0/0/1), enforcing SELinux plan (V8 permissive), kernel 4.14.190 reforge (V8 4.14.357 id), StarlightTorch absent from V8 final super (grep 0).
- 2026-11-20 space: V2 est packed 6.44 GB (system 4.52 + system_ext 0.79 + product 0.21 + vendor 0.91 + odm 0.005), headroom ~2.69 GB of 9.126 GB; cust still unbuilt (V8 827.6 MB).
- 2026-11-20 wrote report `roms/coloros/logs/2026-11-20-v8-to-v2-gap.md` (28,568 B) — 88 rows: DONE 34, STAGED 17, MISSING 28, N/A 8, BLOCKED 1; 12 ordered actions; space table (packed est 6.44 GB vs 9.126 GB super).
