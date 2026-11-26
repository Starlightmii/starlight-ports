# 00 - Project state, owner profile, what has been tried

Tags: **[F]** first-hand from owner uploads, **[U]** owner-reported, **[V]** public source, **[I]** inference, **[?]** unknown.
Update this file's facts (not the history) as the project moves; keep `PORT_STATE.md` for the running log.

## Owner profile and working style
- Independent technical tinkerer; **new to ROM porting**; has been delegating the work to AI agents. Wants copy-paste boxes and plain language.
- Works mostly **on the phone**: DNA Android app (English build with `.zip2` extensions), MT Manager, OrangeFox recovery, Termux possible.
  Also has a **Linux PC** (host repo `/home/starlight/Projects/Starlight Ports/`) with `lpmake lpunpack lpdump mkbootimg unpack_bootimg avbtool simg2img img2simg debugfs` but **no sudo** (cannot mount images; use `debugfs -R rdump`, `fsck.erofs --extract`) [U: handoff].
- Host `/tmp` is tmpfs and often full; external work volume nearly full; USB drops on long transfers (chunked push + sha256 per chunk worked) [U: handoff].
- Phone storage seen in screenshots: `/data/DNA/DNA_COS17/` (also reachable as `/storage/emulated/0/DNA/DNA_COS17/`), MT Manager shows `Disk: 54.42G/107.07G` (used vs free not stated) [F: screenshots].

## Goal
Boot **ColorOS 17 (Android 17, SDK 37)** from the **OPPO Find X9 Ultra CN** payload on **Redmi Note 10 Pro / Pro Max (sweet/sweetin)** and deliver a
**recovery-flashable ZIP**. The Find X9 Ultra is a 2026 flagship with a Snapdragon 8 Elite Gen 5 [V: GSMArena/launch coverage, see 11-sources]; sweet is an SM7150
phone from 2021, so the donor SoC/HAL set is entirely different from sweet's - everything SoC-specific must be removed or faked.

## Hard constraints (owner)
1. No `fastboot` flashing for the deliverable: OrangeFox recovery / `adb sideload` only.
2. `HOS4.0.0.9_CN_Sweet_A17-v1(HotFix).zip` is a **read-only reference** (a working Android 17 ROM on this phone). Never flash from that zip.
3. No `/data` wipe without approval.
4. USB is unstable; large transfers must be chunked and hash-verified.

## Device state facts
- Phone: **M2101K6I**, sweetin (India), SM7150, non-A/B single slot, header v2 boot (kernel+ramdisk+dtb in `boot`; no init_boot, no vendor_boot) [U: handoff, verified there].
- Base firmware originally on phone: **MIUI 14 V14.0.1.0.TKFINXM** (India, Android 13) [U]. Newest official India build [V].
- **HOS4's vendor/firmware base = V14.0.9.0.TKFMIXM** (MIUI 14 Global, Android 13/SDK 33, patch 2023-11-01, fingerprint `Redmi/sweet_global/sweet:13/TKQ1.221013.002/V14.0.9.0.TKFMIXM`) [F: owner OTA-metadata paste]. Official CDN zip for it: see `01-device-facts.md`.
- An older `fw_sweetin...V14_0_1_0_TKFINXM` firmware zip had been pushed to the phone by an agent; HOS4 was built against 14.0.9.0 [U].
- vbmeta on device at the time of the handoff: `Algorithm NONE, Flags 3, no descriptors` [U]; device unlocked; `androidboot.veritymode=enforcing` appears in cmdline but is a bootloader token and does not by itself mean dm-verity is active [I].

## History (what was tried -> what it taught)
1. **Option A (2026-10-24)**: HOS4 `boot.img`(+patched fstab with 3 extra `my_*` lines), `dtbo`, `cust`, `vendor`, `odm`, `mi_ext` + ColorOS `system`, `system_ext`, `product`, `my_product`, `my_region`, `my_manifest` converted to ext4 in a rebuilt `super` (9,126,805,504 B; all 9 partitions byte-verified; mount OK in recovery).
   Result: **reboots straight to fastboot, no boot animation.**
   - Evidence that the flash was correct: hashes matched; `lpdump` fine; ext4 clean.
   - **Evidence that was over-read:** the `hwservicemanager` lines in recovery `dmesg` belong to OrangeFox's own boot (dmesg does not survive reboots; pstore/last_kmsg were empty). So there is *no* proof the ColorOS userspace ever ran.
   - Strong suspect [I]: **layout mismatch** (ColorOS system is SAR: image root contains `system/`, owner saw `/init` labelled `init_exec` at the image root; HOS4's boot fstab mounts `system` at `/system`, so first-stage init cannot find `/system/bin/init`) plus the missing glue in `03-treble-glue.md`. Not yet proven.
   - Mistakes to avoid: changing several variables per boot; trusting "installer succeeded".
2. **Axion 2.9 NOESIS 20261020 (OFFICIAL-GMS) flashed via OrangeFox**: installer log `script succeeded: result was [1.000000]`, ~60 s; `mount: /dev/block/dm-0 -> /mnt/system: Invalid argument` in the backuptool step (likely EROFS in a recovery without EROFS [I]); Axion's notes say GMS builds are EROFS and "MIUI 14 FW recommended" [V]. The patch lines (`Patching dtbo/vbmeta ... unconditionally`, `AVB 2.0 has been patched`) look like OrangeFox's own post-install patching [I]. A previous agent's claim that this "fixes the ColorOS fastboot" is **unsupported**.
3. **2026-10-26/27 (owner reports)**: owner is now working in `/data/DNA/DNA_COS17/` with the Find X9 Ultra payload extracted: `system 995.86M, system_ext 891.16M, product 152.87M, my_product 1.43G, my_stock 4.39G, my_region 6.92M, my_manifest 696K, my_bigball/my_carrier/my_engineering/my_heytap 328K each, payload.bin 9.83G` (MT Manager sizes; EROFS or ext4 not yet confirmed) [F: screenshots].
   Applied: VNDK/sepolicy glue per the research notes, ran DNA plugin **"Merge my_ partition into system"**, says edits are done and wants to pack a single flashable ROM.
4. **A different developer's ColorOS-17 port for sweet exists**: `ColorOS-17-Sweet-V1.zip` containing `bin/`, `META-INF/`, `images/{boot.img, cust.img.zst, dtbo.img, super.img.zst, vbmeta.img, vbmeta_system.img}`. His unpacked super gives `odm, vendor, system(with all my_*), system_ext, product`. The owner plans to **use that developer's custom kernel/boot**, keep his vendor/odm, and replace system/system_ext/product with their own [U].
   => This is **PATH R** in `SKILL.md`. It also explains why HOS4's boot never worked with a SAR ColorOS image.
5. **Branding**: owner wants "sweet" and their own developer name on the ColorOS About-device page, like another phone's banner "17.0 | KayokoProject" (donor values currently shown: model `PLQ110`, `Snapdragon 8 Elite Gen 5`) [U]. See `10-polish-and-tweaks.md`.

## Open decisions to put to the owner (ask one at a time)
1. Which ROM is running on the phone *right now* and from which source did the reference boot come?
2. Is the reference port's `super.img` ext4 or EROFS (`fs_probe.py`)? Is his kernel EROFS-capable (`zcat /proc/config.gz`)?
3. Do you want a flashable zip modelled on the reference zip's installer (recommended) or a fresh installer?
4. Which firmware (INXM 14.0.1.0 vs MIXM 14.0.9.0) does the reference port's README ask for?
5. Is it a 64 MP (S5KGW3) or 108 MP unit? (`getprop ro.boot.cert`: `M2101K6I` = 108 MP; unified vendor ships both libs, so `ls /vendor/lib64/camera` is not proof) - decides whether the camera tint module applies.

## Safety notes
- Files uploaded by the owner included a file named `api` with live-looking credentials; never use or repeat them; recommend rotation. Do not store credentials in memory files, logs or scripts.
- Do not publish `persist`, `modemst*`, `fsg` dumps (device identifiers).
