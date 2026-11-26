# V6 overlay NO_IDMAP investigation

## State
task: v6-overlay-idmap
status: done
last_verified: live NO_IDMAP overlay applies — base framework-res cutout "" vs live dumpsys
  cutout "M 0,0 H -37 V 93 H 37 V 0 H 0 Z" (only source: the NO_IDMAP overlay);
  oplus V3/V2 APKs sha256 d29444ff… signed/aligned/aligned, 5/5 idmap name mappings
next_step: none

## Log
- adb devices -> dd89fda1 device (main OS, Android 17, SDK 37, PLQ110)
- /data/resource-cache -> 64 entries incl. product@overlay@…25022 idmaps (populated)
- cmd overlay list -> 24/130 entries NO_IDMAP incl. stock OPlus overlays
- dumpsys overlay -> mBaseCodePath /my_product/overlay/… but idmaps named product@overlay@…
  => OMS path-alias mismatch; STATE_NO_IDMAP is bookkeeping, not application failure
- aapt2: base framework-res cutout "" ; overlay 24851 cutout "M 0,0 H -37 V 93 …";
  live dumpsys == overlay value => NO_IDMAP overlay applied
- oplus APK: target oplus, static, prio 700, signed CN=Starlight Overlay, zipalign OK,
  arsc/manifest/corners byte-identical to 9fe0d573… backup, only cutout PNG differs
- aon APK: package aon.frameworkres.overlay.product (NOT android.frameworkres.overlay),
  unsigned stock, 4 AON resources, not registered on main OS
- android.frameworkres.overlay = stock framework_res_overlay.network.25022.apk (1 array)
- changed: nothing in DNA_V3_MERGED / DNA_V2_FINAL
- wrote /data/DNA/v2_work/v6-overlay-backup-2026-11-04/ (README, SHA256SUMS, 3 APK snapshot)
- wrote roms/coloros/logs/2026-11-04-v6-overlay-idmap-fix.md
