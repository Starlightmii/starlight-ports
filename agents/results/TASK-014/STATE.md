## State
task: TASK-014
status: in_progress
last_verified: measured packed sizes with device mkfs.erofs -zlz4hc -C 16384:
  system 1,017,454,592 / system_ext 967,442,432 / vendor 916,566,016 /
  my_product 1,253,195,776 / my_stock(prev, unchanged) 3,609,497,600 /
  product 166,801,408 / region+odm+manifest 11,960,320 -> total ~7.943 GB
  vs 8.90 GB budget -> ~0.96 GB headroom.
next_step: add PlayStore + GMS to my_product (priv-app), extend allowlists

## Findings
- Tree Google: my_product/priv-app/GmsCore (com.google.android.gms.policy_sidecar_aps
  AndroidPlatformServices.apk 29,543,426 B stub), GooglePlayServicesUpdater stub 25,247 B,
  my_product/non_overlay/priv-app/GoogleServicesFramework (1.1 MB), WebViewGoogle64CN,
  ExtShared, PrintRecommendationService, GMS overlays.
- NO baked com.google.android.gms, NO com.android.vending in tree.
- Live ROM (PLQ110_17, sweet, root): GMS 26.11.36 and Play Store 53.3.21 are
  user apps under /data/app (not baked).
- Sources: vending base.apk 108,782,693 B; GMS 10 APKs 252,397,956 B total.
- Allowlists: vending 39 entries (100 requested -> 64 extra), gms 120 (273 -> 153 extra).
  ro.control_privapp_permissions unset, ro.build.type=user => enforce
  -> must cover every requested perm or use non-priv app/.
- Per-partition packed measurements stored at /data/DNA/v2_work/pack/measure/
  (created by this task; safe to delete later).

## Log
- 2026-11-02 started; device dd89fda1 root; tree /data/DNA/DNA_V2_FINAL
- built measurement images (product/system/system_ext/vendor/my_product/odm/region/manifest)
- parsed AXML manifests for vending/gms requested permissions on host /tmp/opencode/t014
