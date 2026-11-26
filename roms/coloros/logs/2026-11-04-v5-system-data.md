# V5 ColorOS 17 DSU — Live System / Performance Data

**Collected:** 2026-11-04 ~19:36–19:38 IST
**Device:** `dd89fda1` — Redmi M2101K6I (`sweetin`), uid=0 root (no su), adb over USB
**Boot:** DSU/GSI (`ro.gsid.image_running=1`), uptime **5875.04 s** (~1 h 37 m), `sys.boot_completed=1`
**Kernel:** `4.14.357-Vortex-Hybrid-1.3-PORT-gb90ad463cac0` (ZyC clang 17, PREEMPT, Oct 2 2026)
**SELinux:** `Permissive`
**Method:** read-only shell reads; nothing on device was modified, no reboot.

> Snapshot values are instantaneous at collection time. CPU freqs / loadavg drift between commands; the two loadavg samples are both listed.

---

## 1. CPU

| Item | Value |
|---|---|
| Online / possible | `0-7` / `0-7` — all 8 cores online |
| Governor (all cores) | `schedutil` |
| Available governors | `powersave vorpal reflex performance schedutil` |
| Cluster 0 (cpu0–5) | min `300000` / max `1804800` kHz |
| Cluster 1 (cpu6–7) | min `300000` / max `2304000` kHz |
| Hardware | `Qualcomm Technologies, Inc SDMMAGPIE` |
| Implementer / arch / variant | `0x51` / `8` / `0xd` |
| CPU parts | cpu0–5 `0x805`, cpu6–7 `0x804`, revision `14` |
| BogoMIPS | `38.00` per core |

**Per-core snapshot (scaling_cur_freq):**

| core | online | gov | min kHz | max kHz | cur kHz |
|---|---|---|---|---|---|
| cpu0 | 1 | schedutil | 300000 | 1804800 | 1017600 |
| cpu1 | 1 | schedutil | 300000 | 1804800 | 576000 |
| cpu2 | 1 | schedutil | 300000 | 1804800 | 576000 |
| cpu3 | 1 | schedutil | 300000 | 1804800 | 1248000 |
| cpu4 | 1 | schedutil | 300000 | 1804800 | 576000 |
| cpu5 | 1 | schedutil | 300000 | 1804800 | 1248000 |
| cpu6 | 1 | schedutil | 300000 | 2304000 | 1555200 |
| cpu7 | 1 | schedutil | 300000 | 2304000 | 1555200 |

**Frequency tables**
- cpu0–5: `300000 576000 768000 1017600 1248000 1324800 1497600 1612800 1708800 1804800`
- cpu6–7: `300000 652800 806400 979200 1094400 1209600 1324800 1555200 1708800 1843200 1939200 2169600 2208000 2304000`

**/proc/loadavg**
- sample A: `1.48 1.14 1.04 2/4824 16245`
- sample B: `1.15 1.08 1.02` (dumpsys cpuinfo header)

**/proc/cpuinfo features (identical on all 8):**
`fp asimd evtstrm aes pmull sha1 sha2 crc32 atomics fphp asimdhp cpuid asimdrdm lrcpc dcpop asimddp`

---

## 2. GPU (kgsl-3d0, Adreno 618)

| Item | Value |
|---|---|
| Device | `/sys/class/kgsl/kgsl-3d0` (only kgsl node) |
| Model | `Adreno618v1` |
| Frequency table | `180000000 267000000 355000000 430000000 565000000 650000000 800000000` (180/267/355/430/565/650/800 MHz) |
| Current freq | `180000000` Hz (180 MHz) — `clock_mhz=180`, `gpuclk=180000000` |
| Min / max freq | `180000000` / `800000000` |
| Min / max clock | `min_clock_mhz=180`, `max_clock_mhz=800` |
| Devfreq governor | `msm-adreno-tz` |
| Available governors | `msm-adreno-tz powersave performance` |
| GPU busy (instant) | `6 %` |
| `devfreq/load`, `devfreq/utilization` | not exposed (`<none>`) |

**gpu_clock_stats** (cumulative time per frequency, in µs; sum ≈ 448.7 s, consistent with ~7.5 min GPU-active since boot):
`180203228 31641355 38049596 30151061 66803792 19141118 92681556`
→ 180 MHz dominant (180.2 s), 800 MHz 92.7 s, 565 MHz 66.8 s.

**GPU thermal zones:**

| zone | type | temp |
|---|---|---|
| thermal_zone30 | gpuss-0-usr | 38800 (38.8 °C) |
| thermal_zone31 | gpuss-1-usr | 40700 (40.7 °C) |
| thermal_zone44 | gpuss-max-step | 40700 (40.7 °C) |
| thermal_zone60 | gpuss-0-lowf | 38800 (38.8 °C) |

Also present in devfreq: `soc:qcom,kgsl-busmon`, `soc:qcom,gpubw`, `5000000.qcom,kgsl-3d0`.

---

## 3. RAM / Memory

| /proc/meminfo | Value |
|---|---|
| MemTotal | `5653616 kB` (5.39 GiB) |
| MemFree | `660644 kB` |
| MemAvailable | `2534484 kB` |
| Cached | `1929472 kB` |
| SwapTotal | `3145724 kB` (3 GiB) |
| SwapFree | `2298192 kB` |
| SwapCached | `7028 kB` |
| Buffers | `3320 kB` |
| Dirty / Writeback | `424 kB` / `0 kB` |
| Shmem | `30912 kB` |
| KReclaimable | `269588 kB` |
| Slab / SReclaimable | `348572 kB` / `80768 kB` |

**zram (`/dev/block/zram0`)**
- `disksize` = `3221225472` (3 GiB)
- `comp_algorithm` = `[lzo] lz4 deflate` → **active algorithm: lzo**
- `mm_stat` = `866484224 215344059 270327808 0 362274816 21170 50411 8619 20998`
  (orig_data 826.4 MiB, compr_data 205.4 MiB, mem_used_total 257.8 MiB, mem_limit 0, mem_used_max 345.5 MiB, same_pages 21170, pages_compacted 50411, huge_pages 8619, huge_pages_since 20998)
- `/proc/swaps`: `partition 3145724 KiB used 839344–847532 KiB prio 32758` (~820–827 MiB swapped)
- Compression ratio ≈ 4.02× (orig/compr)

**PSI**
- memory: `some avg10=0.00 avg60=0.00 avg300=0.00 total=16384335` / `full avg10=0.00 avg60=0.00 avg300=0.00 total=7639378`
- cpu: `some avg10=1.10 avg60=2.05 avg300=2.13 total=344407090` (no `full` line — expected for cpu)
- io: `some avg10=0.00 avg60=0.05 avg300=0.06 total=31609075` / `full avg10=0.00 avg60=0.01 avg300=0.00 total=13979425`

**Top 15 processes by PSS (`dumpsys meminfo` → "Total PSS by process")**

| # | PSS | process |
|---|---|---|
| 1 | 401,606K | system (pid 1677) |
| 2 | 323,445K | com.android.systemui (4650) |
| 3 | 175,235K | com.google.android.googlequicksearchbox:googleapp (28739) |
| 4 | 147,652K | com.coloros.assistantscreen (3293) |
| 5 | 126,673K | com.android.launcher (5347) |
| 6 | 115,588K | android.hardware.camera.provider@2.4-service_64 (1082) |
| 7 | 101,380K | com.google.android.inputmethod.latin (8275) |
| 8 | 97,095K | surfaceflinger (1334) |
| 9 | 87,650K | android.hardware.biometrics.face-service.facehal (940) |
| 10 | 72,902K | com.google.android.gms.persistent (9098) |
| 11 | 72,545K | com.oplus.pantanal.ums (7350) |
| 12 | 55,810K | com.google.android.webview:sandboxed_process0 (14412) |
| 13 | 55,473K | com.oplus.subsys (4882) |
| 14 | 53,458K | com.oplus.metis (9882) |
| 15 | 50,988K | org.lunaris.dolby (4708) |

---

## 4. Display

| Item | Value |
|---|---|
| Physical size | `1080x2400` |
| Density | `440` dpi (logical 2.75×), xdpi `394.705`, ydpi `394.307` |
| Supported modes | id 1 → `1080x2400 @ 120.00001 Hz` (sfModeId 0); id 2 → `1080x2400 @ 60.000004 Hz` (sfModeId 1) |
| Supported refresh rates | `[120.00001, 60.000004]` |
| Default / active mode | `mDefaultModeId=1`, `mActiveModeId=1`; `mActiveSfDisplayMode` id 0 @ **120.00001 Hz** |
| Current render frame rate | `120.00001` |
| HDR types | `[2, 3, 4]`; maxLuminance 420.0, avg 210.16, min 0.323 |
| Color mode | 0 (only mode) |
| Rounded corners | radius `132` at all 4 corners |
| Brightness range | min 0.016 / max 1.0 / default 4570.802 |

**Cutout**
- Insets: `Rect(0, 93 - 0, 0)` → top inset **93 px**
- boundingRect: `Rect(507, 0 - 573, 93)` (66 px wide, 93 px tall), all other rects empty
- cutoutSpec: `M -24.5 51.75 a 24.5 24.5 0 1 0 49 0 a 24.5 24.5 0 1 0 -49 0 Z`, density `{2.75}`
- waterfall insets all 0

**Density props**
- `ro.sf.lcd_density` = **440**
- `vendor.display.lcd_density` = **440**
- `persist.sys.display_density` / `qemu.sf.lcd_density` = empty

---

## 5. Thermal (82 zones)

`dumpsys thermalservice`: **Thermal Status: 0** (none), HAL Ready `true`, ThermalHAL 2.0 connected `yes`, 215 cooling devices.

**Key zones (°C):**
| zone | type | raw | °C |
|---|---|---|---|
| 18–23 | cpu-0-0…cpu-0-5-usr | 43700 / 42000 / 42700 / 42700 / 42700 / 44300 | 43.7 / 42.0 / 42.7 / 42.7 / 42.7 / 44.3 |
| 26–29 | cpu-1-0…cpu-1-3-usr | 44000 / 44300 / 41700 / 44000 | 44.0 / 44.3 / 41.7 / 44.0 |
| 24,25 | cpuss-0/1-usr | 41100 / 40100 | 41.1 / 40.1 |
| 30,31 | gpuss-0/1-usr | 38800 / 40700 | 38.8 / 40.7 |
| 35 | ddr-usr | 38800 | 38.8 |
| 63 | ddr-lowf | 38800 | 38.8 |
| 42,43 | lmh-dcvs-00/01 | 75000 | 75.0 |
| 73 | xo_therm | 40065 | 40.065 |
| 74 | pa_therm0 | 39923 | 39.923 |
| 75 | cpu_therm | 40721 | 40.721 |
| 76 | quiet_therm | 38153 | 38.153 |
| 77 | conn_therm | -40000 | -40.0 (invalid/sentinel) |
| 78 | charger_therm0 | 39487 | 39.487 |
| 79 | wifi_therm | 39143 | 39.143 |
| 80 | bms | 36900 | 36.9 |
| 81 | battery | 36900 | 36.9 |
| 0,10 | pm6150-tz / pm6150l-tz | 37000 | 37.0 |
| 17 | aoss-0-usr | 41700 | 41.7 |
| 32 | aoss-1-usr | 41400 | 41.4 |
| 33 | cwlan-usr | 40700 | 40.7 |
| 34 | audio-usr | 41700 | 41.7 |
| 36 | q6-hvx-usr | 41700 | 41.7 |
| 37 | camera-usr | 41400 | 41.4 |
| 38,39 | mdm-core/mdm-dsp-usr | 41100 / 41400 | 41.1 / 41.4 |
| 40 | npu-usr | 41700 | 41.7 |
| 41 | video-usr | 41400 | 41.4 |
| 9 | soc | 274000 | sentinel/max-step (not a temp) |
| 72 | quiet-therm-step | -274000 | sentinel (not a temp) |

Full raw list (zone index, type, raw temp):
```
0 pm6150-tz 37000            1 pm6150-ibat-lvl0 546        2 pm6150-ibat-lvl1 -78
3 pm6150-vbat-lvl0 4384      4 pm6150-vbat-lvl1 4384       5 pm6150-vbat-lvl2 4384
6 pm6150-bcl-lvl0 0          7 pm6150-bcl-lvl1 0           8 pm6150-bcl-lvl2 0
9 soc 274000                 10 pm6150l-tz 37000           11 pm6150l-vph-lvl0 0
12 pm6150l-vph-lvl1 0        13 pm6150l-vph-lvl2 0         14 pm6150l-bcl-lvl0 0
15 pm6150l-bcl-lvl1 0        16 pm6150l-bcl-lvl2 0         17 aoss-0-usr 41700
18-29 cpu usr zones as above 30 gpuss-0-usr 38800         31 gpuss-1-usr 40700
32 aoss-1-usr 41400          33 cwlan-usr 40700            34 audio-usr 41700
35 ddr-usr 38800             36 q6-hvx-usr 41700           37 camera-usr 41400
38 mdm-core-usr 41100        39 mdm-dsp-usr 41400          40 npu-usr 41700
41 video-usr 41400           42 lmh-dcvs-00 75000          43 lmh-dcvs-01 75000
44 gpuss-max-step 40700      45 cpu-0-max-step 43000       46 cpu-1-max-step 43700
47-52 cpu-0-*-step 40700-43000  53-56 cpu-1-*-step 41700-43300
57 aoss-0-lowf 42000         58 cpu-0-0-lowf 41700         59 cpu-1-0-lowf 43000
60 gpuss-0-lowf 38800        61 cwlan-lowf 40700           62 audio-lowf 42000
63 ddr-lowf 38800            64 q6-hvx-lowf 41700          65 camera-lowf 41700
66 mdm-core-lowf 41100       67 mdm-dsp-lowf 41700         68 npu-lowf 41700
69 video-lowf 41400          70 npu-step 41700             71 q6-hvx-step 41700
72 quiet-therm-step -274000  73 xo_therm 40065            74 pa_therm0 39923
75 cpu_therm 40721           76 quiet_therm 38153          77 conn_therm -40000
78 charger_therm0 39487      79 wifi_therm 39143           80 bms 36900
81 battery 36900
```

---

## 6. Storage

| Item | Value |
|---|---|
| UFS devfreq node | `/sys/class/devfreq/1d84000.ufshc` |
| UFS cur / min / max | `50000000` / `50000000` / `200000000` Hz (50 / 50 / 200 MHz) |
| UFS freqs | `50000000 200000000` |
| UFS governor | `simple_ondemand` |
| UFS avail governors | `cdspl3 compute mem_latency bw_hwmon vidc-ar50-llcc vidc-ar50-ddr msm-vidc-llcc msm-vidc-ddr gpubw_mon bw_vbif msm-adreno-tz userspace powersave performance simple_ondemand` |
| read_ahead_kb | `512` on sda, sdb, sdc, sdd, sde, sdf |

**Mounted partition filesystems**

| mount | device (dm name) | fstype | flags |
|---|---|---|---|
| `/` | `/dev/block/dm-6` | **erofs** | ro,seclabel,relatime,user_xattr,acl,cache_strategy=readaround |
| `/system_ext` | `dm-7` (`system_ext_gsi`) | **erofs** | ro |
| `/product` | `dm-8` (`product_gsi`) | **erofs** | ro |
| `/vendor` | `dm-9` (`vendor_gsi`) | **erofs** | ro |
| `/odm` | `dm-10` (`odm_gsi`) | **erofs** | ro |
| `/data` | `dm-5` (`userdata_gsi`) | **f2fs** | rw,lazytime,seclabel,inlinecrypt,atgc,discard… |
| `/metadata` | `/dev/block/sda21` | **ext4** | rw,discard |
| `/vendor/firmware_mnt` | `/dev/block/sde52` | vfat | ro |
| `/vendor/dsp` | `/dev/block/sde48` | ext4 | ro |
| `/vendor/bt_firmware` | `/dev/block/sde27` | vfat | ro |
| `/product/overlay` | `overlay-overlay` | overlay | lowerdir `/my_region:/my_product:/my_stock:/product` |

> All system partitions are **erofs, read-only**. Root `/` is `dm-6`; `/system` is a bind of `/`.
> `dm-5` = `userdata_gsi` → this is a **DSU/GSI boot**; `/data` is the DSU userdata image, not the physical `/data`.

**Space**
- `/` (dm-6): 4.1 G total, 4.1 G used, 0 avail (100%, erofs compressed)
- `/system_ext`: 842 M / 842 M / 0 (100%)
- `/product`: 159 M / 159 M / 0 (100%)
- `/vendor`: 874 M / 874 M / 0 (100%)
- `/odm`: 3.9 M / 3.9 M / 0 (100%)
- `/data` (dm-5): 2,095,104 KiB total, 1,439,816 KiB used, **655,288 KiB free (640 MiB, 69%)**
- `/metadata`: 10 M total, 1.5 M used, 8.3 M free (16%)

---

## 7. Features / ROM identity

| Prop | Value |
|---|---|
| `ro.build.display.id` | `CP2A.260605.016 Starlight build` |
| `ro.build.display.id.show` | `PMA120_17.0.0.106(CN01) Starlight build` |
| `ro.build.version.release` | **17** (Android 17) |
| `ro.build.version.sdk` | **37** |
| `ro.build.version.incremental` | `B.30d6865-a9327b-aae421` |
| `ro.build.fingerprint` | `Redmi/sweetin/sweetin:17/CP2A.260605.016/Starlight-test:user/release-keys` |
| `ro.build.date` | `Sun Oct  4 10:04:25 CST 2026` |
| `ro.build.type` / `tags` | `user` / `release-keys` |
| `ro.product.model` / `device` / `name` | `M2101K6I` / `sweetin` / `sweetin` |
| `ro.product.brand` / `manufacturer` | `Redmi` / `Xiaomi` |
| `ro.gsid.image_running` | `1` (DSU boot) |
| `persist.sys.oplus.ota_ver_display` | `PMA120_17.0.0.106(CN01) Starlight build` |

All component fingerprints (`system`, `system_ext`, `product`, `vendor`, `odm`, `bootimage`) match the Starlight fingerprint above.

**Starlight fix props — status: ALL PRESENT ✅**
| Prop | Value |
|---|---|
| `ro.oplus.display.screenhole.positon` | `507,40:573,123` |
| `ro.sf.lcd_density` | `440` |
| `vendor.display.lcd_density` | `440` |
| `ro.oplus.image.system_ext.area` | `domestic` |

**Dolby props:** `ro.vendor.audio.dolby.dax.support=true`, `ro.vendor.dolby.dax.version=DAX3_3.6.0.12_r1`, `vendor.audio.dolby.ds2.enabled=false`, `vendor.audio.dolby.ds2.hardbypass=false`.

---

## 8. Boot / services health

| Item | Value |
|---|---|
| `sys.boot_completed` / `dev.bootcomplete` | `1` / `1` |
| `init.svc.bootanim` | `stopped` |
| Uptime | `5875.04 s` (kernel), ~1 h 37 m |
| `init.svc.dms-hal-2-0` | **running** (pid 2004 = `vendor.dolby.hardware.dms@2.0-service`, user `media`) |
| `init.svc.starlight-cts` | `stopped` (oneshot; ran at boottime 100.353 s) |
| `init.svc.starlight-about` | `stopped` (oneshot; ran at boottime 100.347 s) |
| `init.svc.starlight-perf` | `stopped` (oneshot; ran at boottime 37.837 s) |
| `com.starlight.aboutlink` | installed, running (pid 13666, uid u0_a139) |

> `stopped` for `starlight-*` is expected: they are init `oneshot` services. Their `ro.boottime.*` props confirm they executed successfully; they are not crash-looped.

**Top CPU consumers (`dumpsys cpuinfo`, 187.5 s window, 99% awake)**

| % | process |
|---|---|
| 8.0 | `system_server` (1677) — 5.2 user + 2.8 kern |
| 7.9 | `surfaceflinger` (1334) — 6.2 user + 1.7 kern |
| 3.7 | `com.google.android.googlequicksearchbox:googleapp` (28739) |
| 3.0 | `com.android.systemui` (4650) |
| 2.0 | `init` (1) |
| 1.4 | `vendor.qti.hardware.display.composer-service` (1179) |
| 1.3 | `logd` (666) |
| 1.2 | `com.android.launcher` (5347) |
| 1.1 | `servicemanager` (668) |
| 0.9 | `kworker/u16:1` (14172) |

Load header: `1.15 / 1.08 / 1.02`.

### ⚠ Crash loop detected: `vendor.atfwd`

`dmesg` shows a continuous 5-second loop:
```
init: starting service 'vendor.atfwd'...
init: Service 'vendor.atfwd' (pid X) received SIGSYS
init: Sending SIGKILL to service 'vendor.atfwd' ... process group
init: process with updatable components 'vendor.atfwd' exited 4 times in 4 minutes
init: processing action (sys.init.updatable_crashing=1) from (/system/etc/init/flags_health_check.rc:10)
init: starting service 'exec NNN (/system/bin/flags_health_check UPDATABLE_CRASHING)'...
```
- Service def: `/vendor/etc/init/hw/init.qcom.rc:896` → `service vendor.atfwd /vendor/bin/ATFWD-daemon` (class late_start, user system, group system radio)
- Binary **exists**: `/vendor/bin/ATFWD-daemon` (37888 bytes, root:shell, 2026-10-31)
- Failure mode: **SIGSYS** (seccomp kill), not missing binary → ABI/seccomp mismatch in the port
- Knock-on: init forks `flags_health_check` each cycle; init second_stage aborts every ~5 s
- Dropbox: **499 × `SYSTEM_TOMBSTONE`** + **499 × `SYSTEM_TOMBSTONE_PROTO_WITH_HEADERS`** = 1000 files (dropbox cap reached). Tombstones are `/system/bin/init second_stage` SIGABRT in `Service::RunService`.

**Other failures**
- `/data/system/dropbox/system_app_crash` ×2:
  - 19:09:23 `Process: .qtidataservices` (UID 10108, pkg `vendor.qti.hardware.cacert.server` v1 / `com.qualcomm.qti.cne`)
  - 19:14:34 `Process: com.mobiletools.systemhelper` (UID 10207, v3.0.1-20260313, runtime 310,846 ms)
- **No** dropbox crashes for `org.lunaris.dolby` or `com.android.settings` ✅
- VINTF gaps (benign/service-lazy): `vendor.qti.gnss.ILocAidlGnss/default`, `vendor.oplus.hardware.cwb.ICwbService/default`, `vendor.qti.hardware.perf2.IPerf/default` not found / not in VINTF manifest.
- SELinux is **Permissive**; many `avc: denied ... permissive=1` entries (e.g. `flags_health_check` property reads, `hal_allocator_default` netlink/sysfs, `crash_dump64` ptrace init) — not enforcing.

---

## 9. Active overlays

`cmd overlay list`: **31 enabled / 33 disabled**.

**Starlight overlays — all ENABLED ✅**
| Overlay | State |
|---|---|
| `com.starlight.overlay.anim` | `[x]` enabled |
| `com.starlight.overlay.settingsabout` | `[x]` enabled |
| `com.starlight.overlay.settingsupdates` | `[x]` enabled |

**Framework / OPlus cutout overlays — ⚠ enabled but NO IDMAP (not actually applied)**
| Overlay | List state | `mIsEnabled` | `mState` | Target | APK |
|---|---|---|---|---|---|
| `android.frameworkres.overlay` | `---` | `true` | **`STATE_NO_IDMAP`** | `android` | `/my_product/overlay/framework_res_overlay.network.25022.apk` |
| `oplus.frameworkres.overlay.display.product` | `---` | `true` | **`STATE_NO_IDMAP`** | `oplus` | `/my_product/overlay/oplus_framework_res_overlay.display.product.25022.apk` |
| `android.frameworkres.overlay.Network` | `[x]` enabled | — | — | `android` | — |

Both dump as `<missing idmap>` → the display.product (cutout) overlay is **enabled in state but has no compiled idmap**, so its resources are not applied. The live cutout (`Rect(507,0-573,93)`) must therefore come from the baked framework/oplus config plus `ro.oplus.display.screenhole.positon`, not from this overlay.

Cutout-emulation overlays (all **disabled** `[ ]`): `com.android.internal.display.cutout.emulation.{corner,double,hole,tall,waterfall}`.

**Other enabled overlays (31 total):** `com.android.uwb.resources.overlay.common`, `com.newcall.overlay`, `com.google.android.networkstack.overlay`, `com.android.connectivity.resources.overlay.oplus`, `com.android.carrierconfig.oplus.overlay`, `com.android.carrierconfig.overlay.common`, `com.android.carrierconfig.overlay.product.platform`, `com.android.carrierconfig.overlay.product`, `android.overlay.common`, `android.overlay.target`, `com.oplus.framework_bluetooth.overlay`, `com.android.internal.systemui.navbar.gestural`, `com.android.systemui:neutral`, `com.android.systemui:accent`, `com.android.systemui:dynamic`, `com.android.nfc.resources.overlay.common`, `com.android.wifi.resources.overlay.common`, `com.android.wifi.resources.overlay.oplus`, `com.android.ncm.overlay.common`, `com.android.wallpaper.livepicker.overlay`, `com.android.settings.overlay.common`, `com.android.phone.overlay.common`, `com.android.systemui.overlay.common`, `com.android.SystemUIResOverlay`, `com.android.systemui.overlay.fingerprint.anim.jijian.icon`, `com.android.systemui.overlay.fingerprint.anim.huanying.press`, `com.android.bluetooth.oplus.overlay`.

---

## Summary of notable findings

1. **Healthy core system** — boot completed, all 8 cores online at `schedutil`, Adreno 618 at `msm-adreno-tz`, 120 Hz active, thermal status 0, dms-hal-2-0 running, all Starlight overlays + fix props present.
2. **Crash loop: `vendor.atfwd`** — SIGSYS every ~5 s since boot; 1000 dropbox tombstones (cap). Root-cause candidate: seccomp/ABI mismatch for `/vendor/bin/ATFWD-daemon` in this port. Only clear defect found.
3. **Cutout overlay inert** — `oplus.frameworkres.overlay.display.product` and `android.frameworkres.overlay` are flagged enabled but `STATE_NO_IDMAP` (missing idmap). Cutout works from baked config + prop, not the overlay.
4. **DSU/GSI storage** — `/data` is `userdata_gsi` (2.0 GiB, 640 MiB free); all system partitions erofs; this is not the physical `/data`.
5. **Memory pressure low** — 2.53 GiB MemAvailable, PSI memory 0.00, but zram 827 MiB used (lzo, 4.02× ratio).
6. **SELinux permissive** — expected for a port in bring-up; many non-fatal avc denials.
