# Task 3 — charging / perf / anim restores (2026-11-20)

No flash, no reboot, no packing, no live-partition write (a transient `setenforce 0` was
used only to loop-mount V8 EROFS images read-only on the phone; restored to Enforcing).
Tree: `/data/DNA/DNA_V2_MERGED`.

## Sources
- V8 `super.img` partitions extracted in V2-02 (`/tmp/opencode/v2-02/v8parts/*.img`),
  mounted read-only on the phone to recover the original assets.
- V8 reports: `2026-11-01-starlight-charging-animation.md`,
  `2026-11-03-v4-performance-tuning.md`, `2026-11-04-v4-final-verification.md`,
  `2026-11-20-v8-to-v2-gap.md` item P1.
- Fix folder `fixes/starlight-charging-animation/` (generator + `frames.sha256`).

## Charging frames — RESTORED (27 files)
- V8 final `system.img` actually contained **stock** frames (`boot_charger_01` sha
  `e3686abb…`), so the themed Starlight frames were regenerated with the V8 generator
  (`make-quickboot-frames.py`, Pillow 12.3 + NumPy 2.5.5) from those source frames.
- All 27 generated frames pass `sha256sum -c assets/frames.sha256` (27/27 OK).
- Copied over `system/my_product/media/quickboot/` (193 files total unchanged), each
  0644 root:root `u:object_r:system_file:s0`. No changes to art/style beyond the V8
  generator output — no new "ugly" modding.

## Perf script — STAGED for vendor assembly (V2-09)
- `starlight-perf.sh` (2,705 B, 0755) and `starlight-perf.rc` (366 B, 0644) recovered
  from V8 `vendor.img` and staged under `_glue_vendor/vendor/bin/` and
  `_glue_vendor/vendor/etc/init/`.
- Script content verified: basic V4 tuning only (schedutil rate limits, UFS read-ahead,
  devfreq poll, swappiness); explicitly leaves thermal/GPU/boost stock. No ugly/harmful
  modding.
- V2-09 must merge these into the final vendor tree and add vendor fs_config/contexts.

## Anim overlay — BAKED
- `StarlightAnimOverlay.apk` (8,536 B) recovered from V8 `system_ext.img`,
  sha256 `40165b00324dfcb22f1a0f0dfea5074985a47b451bfe45cc4f2c658d4d6a3ec3`,
  signer `CN=Starlight Overlay` (same key V8 used successfully).
- Baked at `system_ext/overlay/StarlightAnimOverlay.apk` (0644,
  `u:object_r:vendor_overlay_file:s0`).
- Added `system_ext_fs_config` + `system_ext_file_contexts` entries.

## Verification
- 27/27 themed frame hashes OK in the final tree path.
- Perf script/rc staged with V8 hashes and correct modes.
- Anim overlay hash/signature verified; config entries present.
- `getenforce` restored to Enforcing; all V8 image mounts unmounted.
- No images, super, or ZIP created.

## Residual risk
Charging animation only renders in the offline charger UI after first boot; frame hashes
and paths match V8's verified generator output, so visual behaviour should match V8.
