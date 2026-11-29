# ROM Optimization / Performance Settings & Configs (for sweet/sweetin)

> Collected from the live build `CPH2573_17.0.0.181(EX01)`. These are the **performance
> optimization props, settings, and config files** baked for sweet/sweetin to make the
> ROM smooth (120Hz, HWUI tuning, LMK/OOM, thermal, vrr/refresh-rate, perf service, etc.).

## Contents

### `props/perf_props_all_partitions.txt` — the perf props per partition (68 lines)
Captured from `/system`, `/vendor`, `/my_product`, `/my_stock`, `/my_region`,
`/my_manifest`, `/odm` build.prop files. Highlights:

**system/build.prop:**
```
persist.mm.enable.prefetch=true
ro.hwui.texture_cache_size=96        # HWUI cache tuning
ro.hwui.layer_cache_size=64
ro.hwui.r_buffer_cache_size=12
ro.hwui.path_cache_size=32
ro.hwui.gradient_cache_size=1
ro.hwui.drop_shadow_cache_size=6
ro.hwui.texture_cache_flushrate=0.4
debug.hwui.renderer=skiavk
security.perf_harden=1
ro.surface_flinger.game_default_frame_rate_override=120   # 120Hz game override
dalvik.vm.dexopt.secondary=true
pm.dexopt.post-boot=speed-profile
pm.dexopt.install=speed-profile     # app install dexopt = speed-profile
```

**vendor/build.prop:**
```
ro.surface_flinger.enable_frame_rate_override=false
vendor.display.enable_optimize_refresh=1
ro.vendor.extension_library=libqti-perfd-client.so
debug.sf.frame_rate_multiple_threshold=120
ro.surface_flinger.set_touch_timer_ms=4000
ro.surface_flinger.use_content_detection_for_refresh_rate=true
ro.hwui.use_vulkan=true
ro.zram.mark_idle_delay_mins=60
ro.zram.first_wb_delay_mins=1440
ro.zram.periodic_wb_delay_hours=24
debug.hwui.renderer=skiavk
```

**my_product/build.prop:**
```
persist.sys.oplus.anim_level=2      # animation level
ro.sf.lcd_density=440
ro.display.brightness.new.animation=1
sys.oplus.display.refreshrate_thread=true
debug.vendor.perf.smart_touch=1      # smart touch
sys.oplus.nw.optimize=1
persist.sys.oplus.anim_level=2
ro.hwui.texture_cache_size=96
```

### `configs/` — 42 config files
- **OOM/LMK**: `sys_oomadj_config.xml` (my_product + my_stock + mystock), `mystock_sys_oomadj_config.xml`
- **Thermal**: `sys_thermal_config.xml`, `thermal-*.conf` (normal/phone/mgame/tgame/video/youtube/navigation/map/nolimits/chg-only/class0/camera), `thermald-devices.conf`
- **Perf service**: `sys_perf_config.json`, `oplus_perfetto.conf`, `oplus_performance_bench.rc`, `perfservice.rc`, `perfservice.policy`, `android.hardware.power-service.lineage-libperfmgr.rc`, `and.hardware.thermal-service.qti.rc`
- **Refresh rate / VRR**: `refresh_rate_config.xml`, `oplus_vrr_config.json`
- **Media perf**: `media_codecs_performance_c2.xml`
- **OBrain thermal agent SQL**: `ThermalAgent_*.sql` (4)

### Runtime (verified live)
- Refresh: `renderFrameRate 120.00001` (120Hz active)
- Animation: `window/transition/animator_duration_scale = 1.0`
- Density: 440

## Reuse
Apply these props to the target build.prop and drop the configs into the matching partition
(`/my_product/etc`, `/my_stock/etc`, `/vendor/etc`, `/system/etc`, `/system_ext/etc`) to
get the same performance tuning. AOD app is already in `apps/oplus/Aod.apk`.
