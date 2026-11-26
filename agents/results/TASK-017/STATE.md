# TASK-017 — Performance and smoothness

## State
task: TASK-017
status: done
last_verified: 2026-11-02 20:47 — props once each, script RC=0 + logcat writes,
  overlay apksigner verify OK + dump shows 0.5 fractions, config diffs additions-only,
  du -sk 10823032.
next_step: none (await image build + clean-data boot test)

## Applied (tree /data/DNA/DNA_V2_FINAL)
1. vendor/build.prop (+343 B, mode 0644 root:root)
   dalvik.vm.dex2oat-threads=6
   dalvik.vm.image-dex2oat-threads=6
   dalvik.vm.boot-dex2oat-threads=6
   debug.performance.tuning=1
2. vendor/bin/starlight-perf.sh (2032 B, 0755, label vendor_qti_init_shell_exec)
   schedutil: up_rate_limit_us=0, down_rate_limit_us=10000, hispeed_load=80
   (both policy0/policy6); read_ahead_kb=512 on sd*/mmcblk*/dm*; vm.swappiness=60.
   Thermal/GPU/governor left stock.
3. vendor/etc/init/starlight-perf.rc (346 B, 0644, label vendor_configs_file)
   service starlight-perf /system/bin/sh /vendor/bin/starlight-perf.sh
   class late_start, user root, group root system, seclabel u:r:init:s0, oneshot.
4. system_ext/overlay/StarlightAnimOverlay.apk (8536 B, 0644, label vendor_overlay_file)
   pkg com.starlight.overlay.anim, static RRO target com.android.providers.settings,
   def_window_animation_scale=50%, def_window_transition_scale=50%.
   signed with ~/.cache/work/keys/overlay.jks (CN=Starlight Overlay), sha256 40165b00...
5. config: 4 fs_config + 4 file_contexts entries appended (diff additions-only).

## Mod verdicts
- Another Smooth UI 7.2 — PASS (partial): ART thread props baked; runtime setprop +
  opaque bin/ASU not needed.
- BatteryOptimizer 1.0 — FAIL/rejected: randomize_va_space=0, debug.sf.hw, generic
  SoC props; borrowed only debug.performance.tuning.
- Encore Tweaks 4.6 — FAIL/rejected: root daemon, /data/adb config, per-app profiles.
- Battery Honey 7.1 — FAIL/rejected: opaque static stripped binaries.
- Disable Thermal (MTK) — FAIL/rejected: MediaTek-only, wrong SoC.
- Shizurei Thermal — FAIL/rejected: MediaTek-only.
- Vulkan Optimized 2.0 — FAIL/rejected: opaque wrapper, forcing Vulkan boot risk.
- HyperSpeed.apk — FAIL/not perf: network speed test app.
- Fill And Clear RAM — FAIL/not perf: RAM cleaner app.
- EnforcerGKI / Permissiver_GKI2 / apex / vndk30 — not perf; untouched.

## Verification
- `grep -c '^key=' vendor/build.prop` = 1 for each key.
- `sh -n starlight-perf.sh` -> SH_SYNTAX_OK; executed on live device RC=0,
  logcat shows writes (then live values restored to 90/85/0/128/100).
- `apksigner verify` -> VERIFY_OK; `aapt2 dump` -> overlay target correct,
  fractions 0.500000; `minSdk/targetSdk 37`.
- `diff` backup vs after -> only appended lines, nothing removed.
- `du -sk` 10823032 (was 10823017).

## Caveats
- RRO only sets provider defaults -> applies on clean /data; existing DB keeps 1.0.
- No EAS capacity-margin / touchboost / uclamp / stune nodes on this kernel.
- On-device labels show system_data_* because the tree lives in /data; the config
  entries above are authoritative at image build.
- No reboot/flash performed.
