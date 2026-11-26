# 01 - sweet / sweetin device facts

Tags: [V] public source (see 11-sources), [F] owner file checked, [U] owner/community, [I] inference, [?] unknown.

## Identity
- Codenames: `sweet` (Redmi Note 10 Pro, Global/EEA/etc.) and `sweetin` (India Redmi Note 10 Pro / Pro Max). LineageOS asserts `sweet,sweetin` [V: BoardConfig `TARGET_OTA_ASSERT_DEVICE`].
- Owner's unit: **M2101K6I**, India, "Max" variant [U]. Model-number to market mapping beyond that is general knowledge; confirm with `getprop ro.product.model` / `ro.product.name`.
- SoC: Qualcomm **SM7150 (Snapdragon 732G)**, kernel 4.14.x. Community kernels (Lineage 23.2-based) are 4.14.356; HOS4's kernel string is `4.14.357-reforge` [V: XDA DVSTRG thread; U: handoff].
- Panel (general knowledge, verify): 6.67" 1080x2400 AMOLED, 120 Hz, punch-hole centred, **4G only (no 5G)**, side-mounted fingerprint, no alert slider, stereo speakers. LineageOS density = **440 dpi** [V: `TARGET_SCREEN_DENSITY := 440`].
- Cameras: two main-sensor variants in the community: **64 MP S5KGW3** and **108 MP S5KHM2** [U: sweetin_camera_tint_fix module targets GW3]. The unified vendor ships **both** sensor libs, so `ls /vendor/lib64/camera` cannot tell them apart — use `getprop ro.boot.cert` (**M2101K6I = 108 MP Pro Max**) and the HAL log `CHIUSECASE ... physical camera 0 name WIDE=Samsung_s5khm2_I` (vs `s5kgw3_I`).

## Partition table facts [V: LineageOS BoardConfig, lineage-21]
| item | value |
|---|---|
| boot | 134,217,728 B (128 MiB) |
| dtbo | 33,554,432 B (32 MiB) |
| recovery | 134,217,728 B (128 MiB), partition exists (non-A/B) |
| **super (device)** | **9,126,805,504 B** (8.5 GiB) |
| **dynamic group `qti_dynamic_partitions` max** | **9,122,611,200 B** (super - 4 MiB) |
| userdata | 114,980,532,224 B |
| vendor security patch | 2023-11-01 (matches V14.0.9.0.TKFMIXM) |
Others [U: handoff]: `cust` 1,073,741,824 B; vbmeta and vbmeta_system 131,072 B each; boot header **v2** (page 4096, kernel_offset 0x8000, ramdisk_offset 0x1000000, tags 0x100, dtb_offset 0x1f00000, os_version 11.0.0 patch 2023-01 on HOS4's); single slot `/dev/block/bootdevice/by-name/boot -> sde49`; `androidboot.bootdevice=1d84000.ufshc`, `androidboot.fstab_suffix=default`.
`lpdump` of HOS4's super: metadata v10.0, 2 slots, group `qti_dynamic_partitions` [U]. Partitions in HOS4's super: system, system_ext, product, vendor, odm, mi_ext (+ ported my_*). Always **copy the geometry from `lpdump` of a booting super** (`scripts/lp_from_lpdump.py`).

## Firmware versions and downloads
| build | status | note |
|---|---|---|
| **V14.0.1.0.TKFINXM** (India) | newest official India build [V] | what the phone shipped with at the start; recovery zip `miui_SWEETININGlobal_V14.0.1.0.TKFINXM_022ce09a45_13.0.zip` [F]; fastboot `sweetin_in_global_images_V14.0.1.0.TKFINXM_20230327.0000.00_13.0_in_254cb6ea06.tgz`, MD5 `254cb6ea06755d9601b8f40e74b4bfe9` [V] |
| **V14.0.9.0.TKFMIXM** (Global) | LineageOS wiki firmware for the global variant [V]; HOS4's vendor base [F] | official zip: `https://bn.d.miui.com/V14.0.9.0.TKFMIXM/miui_SWEETGlobal_V14.0.9.0.TKFMIXM_b774d114f4_13.0.zip` (the filename hash is the first 10 hex chars of the MD5, e.g. V14.0.8.0 file `3e19ed98ed` = MD5 `3e19ed98edfbc83244098ace50e3255a` [V]); not listed on XM Firmware Updater (its Global list stopped at 14.0.8.0) [V]; Xiaomi.eu hybrid `xiaomi.eu_multi_HMNote10Pro_V14.0.9.0.TKFMIXM_v14-13.zip` 3.71 GB MD5 `a39868fd853ac7d874d11c87dd94cc42` (unofficial) [V: mifirm] |
| V14.0.9.0.TKFEUXM (EEA) | exists [V] | |
Region caveat: Global firmware on India hardware can change modem/band/VoLTE profiles. After flashing firmware check calls, data and VoLTE on the owner's carrier. Keep the INXM package as the way back. **Anti-rollback**: never flash a firmware older than what is installed unless you have checked; Xiaomi rollback protection is the one real hard-brick risk [I - sweet's ARB status not verified].
XM Firmware Updater renders its firmware tables with JavaScript, so scripted fetches show empty tables; fw-only zips there are small (~50 MB) [V], full ROM zips ~4 GB.
Axion's notes for sweet: "MIUI 14 FW recommended", GMS build is EROFS, vanilla ext4 [V: Axion channel posts, v2.3]. LineageOS wiki: Global variant firmware **V14.0.9.0.TKFMIXM**, India variants **V14.0.1.0.TKFINXM** [V].

## Recoveries and tools on the device
- OrangeFox R11.1_x unofficial builds for sweet; the **`-EROFSCompression`** build is for ROMs with sdcardfs removed, FUSE passthrough, **EROFS**, F2FS compression [V: droidwin guide]. Using the plain build with an EROFS ROM gives "Invalid argument" on mounts [I].
- OrangeFox patches dtbo/vbmeta/boot ("AVB 2.0") after installs by default [I from install log]; this can change images you flashed. Know it when comparing hashes.

## Community landscape (Oct 2026) [V: t.me/s/RedmiNote10ProChannel]
- Android 17 AOSP-ish ROMs for sweet: **DerpFest 17 OFFICIAL (08/10/2026, "No EROFS build")**, **VoltageOS v6.2 Android 17 (16/10/2026)**; Axion 2.x (Android 16/17 lineage) exists.
- Custom kernels with Android 13-17 support: **AGNI Kernel Reborn** (A14-17; has an "OEM-KSU" build "for ported ROMs"), **Neon Perf Kernel** (A13-17, updated 25/10/2026) [V: channel listing; exact feature sets [?]].
  Use these only after reading their release notes (EROFS? KSU? cmdline?).

## Quirks worth remembering
- `ln8000` charger driver must be handled when building kernels (disabled in some trees) [V: RooGhz720 kernel README].
- Camera tint after porting MIUI-global-vendor ROMs on the 64 MP unit: owner has a module (`sweetin_camera_tint_fix.zip`, replaces `vendor/lib(64)/camera/*s5kgw3*` libs) [F].
- Touch/double-tap node paths and charging-control nodes on sweet are **unknown**: use `baseline_capture.sh` (`touch_nodes.txt`, `battery_nodes.txt`) on a working ROM before trusting any script.
