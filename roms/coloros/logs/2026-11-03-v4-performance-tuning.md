# V4 performance tuning — 2026-11-03 (from V3 live baseline)

Task: use the measured V3 baseline (roms/coloros/logs/2026-11-03-v3-performance-metrics.md)
to safely tweak V4 for smoothness/performance. Work by ds-flash session 99
(ses_e5dad6c79ffeAlahSiF4scym6r). The orchestrator wrote the first draft after the
subagent was interrupted; this is the completed/verified version from the resume.
Tree edit only: no flash, DSU, reboot, or /data wipe.

Trees (V4 source):
- system: `/data/DNA/DNA_V3_MERGED/system` (hardlink mirror of V2_FINAL/system)
- system_ext/product/vendor/odm: `/data/DNA/DNA_V2_FINAL`

## 1. Existing perf mods (TASK-017) — audited, kept

### vendor/build.prop (md5 `36d5010c49a1fb7fa5d790f1f7ff1eda`, unchanged)
- `dalvik.vm.dex2oat-threads=6`
- `dalvik.vm.image-dex2oat-threads=6`
- `dalvik.vm.boot-dex2oat-threads=6`
- `debug.performance.tuning=1`
- Stock QTI perf plumbing already present: `ro.vendor.extension_library=libqti-perfd-client.so`,
  `ro.vendor.perf-hal.ver=2.2`.

### vendor/bin/starlight-perf.sh + vendor/etc/init/starlight-perf.rc
- One-shot `late_start` root service (`u:r:init:s0`), existing TASK-017 pattern.
- schedutil on both policies: `up_rate_limit_us=0`, `down_rate_limit_us=10000`,
  `hispeed_load=80` (stock 90/85).
- `read_ahead_kb=512` on `sd*/mmcblk*/dm-*` queues.
- `vm.swappiness=60`.
- Thermal/GPU/governor intentionally stock.

### system_ext/overlay/StarlightAnimOverlay.apk (unchanged)
- 8,536 B, sha256 `40165b00324dfcb22f1a0f0dfea5074985a47b451bfe45cc4f2c658d4d6a3ec3`,
  md5 `8dbe0b27c6c799f0e4033052d2291f15`; signed `CN=Starlight Overlay`.
- Static RRO target `com.android.providers.settings`; `def_window_animation_scale=50%`,
  `def_window_transition_scale=50%` (confirmed by `aapt2 dump resources`).
- This ColorOS SettingsProvider defines only those two animation fractions; it has no
  `def_animator_duration_scale`, so there is no third resource to overlay here.

### Pre-existing display props (not TASK-017, not touched)
`ro.surface_flinger.set_idle_timer_ms=2147483647`,
`set_touch_timer_ms=2147483647`, `set_display_power_timer_ms=2147483647`,
`persist.sys.smartfps=0`, `ro.vendor.fps.switch.default=true`,
`ro.surface_flinger.use_content_detection_for_refresh_rate=true`,
`ro.vendor.smart_dfps.enable=false`, `ro.vendor.fps.switch.thermal=false`,
`debug.sf.frame_rate_multiple_threshold=0`, `debug.sf.disable_refresh_rate_switching=1`,
`ro.surface_flinger.enable_frame_rate_override=false`. These already keep the panel at
its 120 Hz native mode (V3 baseline: rendering 120 Hz).

## 2. V4 change applied (only one functional change)

### `vendor/bin/starlight-perf.sh`
- **UFS devfreq `polling_interval`: 60 -> 30 ms**
  (`/sys/class/devfreq/*ufshc/polling_interval`, guarded by `setnode`).
  Governor stays `simple_ondemand`; min 50 MHz / max 200 MHz unchanged, so the idle
  floor is not raised. Rationale: at 120 Hz a frame is 8.3 ms; a 60 ms poll can delay
  the 50->200 MHz step by several frames on a launch/scroll I/O burst.
- `vendor/etc/init/starlight-perf.rc`: comment updated to mention the UFS devfreq poll;
  no functional/rc change.

No new build.prop property was added to vendor or my_product (see skipped items).

## 3. Why only this (grounded in the baseline)

- PSI memory `some/full = 0.00`; MemAvailable 1.86 GB; SwapFree 1.84 GB -> no memory
  pressure to fix.
- CPU idle load ~1.0 and no runaway process; schedutil was already correct.
- 120 Hz is native and already selected; SystemUI/launcher RSS is high but no jank
  source was measured.
- UFS was the one place with a conservative, measurable ramp-latency gap (60 ms poll).

## 4. Skipped, with reasons

- **LMK / zram / overcommit / vfs_cache_pressure**: PSI memory is 0 and swap is healthy.
  Aggressive LMK or zram changes would add risk with no measured benefit. `swappiness=60`
  is retained from TASK-017.
- **GPU**: `msm-adreno-tz` is the correct governor; idle 180 MHz / max 800 MHz. This kernel
  exposes no `adrenoboost`; `devfreq/polling_interval=10 ms`, `idle_timer=67`,
  `wake_nice=-7` are already aggressive. No safe "faster ramp without raising idle floor"
  knob exists, so no change. Forcing min/max globally was rejected (battery/thermal).
- **CPU governor / hispeed_freq / migration thresholds**: QTI perf HAL is running and
  `vendor/etc/perf/perfboostsconfig.xml` (sdmmagpie, soc id 365) already applies
  vertical/horizontal scroll, pre-fling, animation, launch/resume and rotation boosts
  (big min `0xFFF`, little 1248, etc.). `/proc/sys/kernel/sched_boost` does not exist on
  this kernel. The vendor `sched_upmigrate=65` / `sched_downmigrate=71` were left as-is;
  changing them risks battery/heat and conflicts with the HAL boosts. `hispeed_freq`
  (1248/1324 MHz) was not raised for the same reason.
- **Display / 120 Hz**: already pinned at 120 by the pre-existing props above; baseline
  confirms rendering 120 Hz. No `persist.sys.oplus.refreshrate`-style prop exists in this
  ROM, and adding an unrecognised prop would be a no-op. Did not force 60 Hz and did not
  alter idle/touch timers. Frame-rate overrides were left stock.
- **Animation scales**: already 0.5x via `StarlightAnimOverlay.apk`; kept. No third
  animator-scale resource exists in this provider to overlay.
- **I/O scheduler**: `sda` stays `kyber` (read_lat 2 ms / write 10 ms already tight);
  `dm-*` stays `none`; read-ahead 512 KiB from TASK-017. No switch to performance/maple/zen.
- **Thermal**: no thermal service/config touched; throttling remains active.
- **`debug.sf.*`, Vulkan, HWUI caches**: left at the port's existing values; no
  evidence-backed gain and real risk of composition regressions.

## 5. Verification (no flash / DSU / reboot)

- Fixes #1-#7 + A-E md5 unchanged (checked on device):
  `ebd777d6...` my_product/build.prop (#1); `9684a491...` dms-hal-2-0.rc (#2);
  `c95b503e...` dms@2.0-service.rc (#2); `30671382...` starlight-cts.sh (#3);
  `e3f09cfa...` starlight-cts.rc (#3); `bae56e90...` oplus_forceota_dexopt.xml (#4);
  `b105b482...` starlight-torchd.sh (#6); `acdb5584...` starlight-torchd.rc (#6);
  `4357fccb...` torch privapp-permissions (#6); `38b3923a...` compatibility matrix (#7,
  both trees); `f18c0c85...` vendor compatibility matrix (#7); `76bead3b...`
  starlight-about.sh (A); `59c51a22...` starlight-about.rc (A); `831cf7a7...`
  StarlightAboutOverlay.apk (B); `ae1083f9...` Settings.apk (B); `b5c95b48...`
  StarlightSettingsOverlay.apk (C/D).
- Only two files changed under V2_FINAL after 22:29:
  `vendor/bin/starlight-perf.sh` (2,705 B, 0755 root:root) and
  `vendor/etc/init/starlight-perf.rc` (366 B, 0644 root:root).
  `vendor/build.prop` md5 is still `36d5010c49a1fb7fa5d790f1f7ff1eda`.
- `sh -n` on both host copy and device copy -> OK.
- `aapt2 dump resources` on the overlay still shows 0.5 fractions; signature/sha256 match.
- No writes to `*.img`, no DMS/cts rc edits, no build.prop edits for fixes #1/#6/#A.

## 6. Expected effect

- Slightly faster UFS clock ramp on launch/scroll I/O bursts (<=30 ms vs up to 60 ms),
  which can trim first-frame/asset latency; polling overhead is negligible and the
  50 MHz idle floor is retained.
- CPU/GPU/thermal/battery envelope unchanged; 120 Hz and 0.5x animations retained;
  all V4 fixes untouched.
- Runtime check after the V4 build boots (not run here): `logcat -s starlight-perf`,
  `cat /proc/pressure/memory`, `dumpsys gfxinfo`, and a UFS `trans_stat` sample.
