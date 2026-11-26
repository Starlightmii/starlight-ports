# V3 live performance metrics — 2026-11-03 (baseline for V4 tweaks)

Device: dd89fda1 (sweetin), ColorOS 17 V3 DSU. All values read live. Note: measured AFTER
the Dolby crash-loop removal, so these represent the stable baseline.

## CPU
- 8 cores, all online. Little (cpu0-5) max 1804 MHz; big (cpu6-7) max 2304 MHz; min 300 MHz.
- Governor: schedutil on all cores. Available: powersave, vorpal, reflex, performance, schedutil.
- Idle load: 1.02 / 0.84 / 0.93 (4 threaded). Healthy.
- Top CPU (dumpsys cpuinfo): system_server 11%, SystemUI 7.7%, surfaceflinger 5.2%,
  quicksearchbox 1.9%, init 1.7%, networkstack 1.6%, logd 1.6%, launcher 1.3%. No single
  runaway process — the Dolby loop is gone.

## GPU (Adreno 618, kgsl-3d0)
- Freq table: 180/267/355/430/565/650/800 MHz.
- Current idle: 180 MHz. Max: 800 MHz. Min: 180 MHz.
- devfreq governor: msm-adreno-tz.
- GPU temp zones: gpuss 43-44.9 °C (cool).

## RAM / memory pressure
- MemTotal 5.65 GB; MemAvailable 1.86 GB; MemFree 184 MB; Cached 1.78 GB.
- SwapTotal 3.15 GB (zram, lzo), SwapFree 1.84 GB. zram disksize 3 GiB.
- PageTables 149 MB; KernelStack 94 MB; SReclaimable 96 MB.
- PSI (memory): some avg10=0.00, full avg10=0.00 — NO memory stall.
- PSI (cpu): some avg10=1.80 (normal busy, not saturation).
- Top RSS: system 544 MB, SystemUI 429 MB, launcher 287 MB, quicksearchbox 259 MB,
  Velvet googleapp 233 MB + search 197 MB, metrolist(media) 194 MB.

## Thermal
- CPU zones 44-49 °C; aoss 46 °C; ddr 43 °C; audio 46.6 °C. No throttling.

## Display
- 1080x2400, modeId 1 = 120 Hz (native), alternative 60 Hz. Rendering 120 Hz.
- Cutout: centre hole at (507,0-573,93) — correct (fix already applied in tree).

## Storage
- UFS: cur 50 MHz, max 200 MHz (msm simple_ondemand).

## V4 smoothing opportunities (gap analysis)
1. The baseline is ALREADY smooth (PSI ~0, load ~1, cool thermals). Primary remaining
   smoothness lever is enabling 120 Hz consistently + ensuring no jank in SystemUI.
2. Display: run default at 120 Hz (mode 1) — confirm no 60 Hz fallback. Consider
   hardware-accelerated frame timing / peak refresh.
3. Memory: zram 3 GiB is generous; keep. Watch Sogou/quicksearchbox RSS (debloat Sogou
   per Issue 8 already planned).
4. CPU: schedutil is fine. Optionally expose "performance"/"vorpal" governor for
   gaming profiles; do not force globally (battery/heat).
5. GPU: msm-adreno-tz is correct. Could raise min GPU clock slightly in a gaming mode,
   but idle 180 is right.
6. VM: overcommit_memory default, swappiness default — leave. Could tune
   vfs_cache_pressure if cache thrash appears; none observed.
7. The earlier lag (load 5.2, kswapd, 789 dropbox) was the Dolby crash loop — now gone.
   Verify load stays ~1 after a clean V4 boot.
