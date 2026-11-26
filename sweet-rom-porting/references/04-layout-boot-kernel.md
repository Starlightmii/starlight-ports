# 04 - Layout, boot image, fstab and kernel (the part previous attempts skipped)

Tags: [V] public source, [F] first-hand, [U] owner, [I] inference, [?] unknown.

## 1. System-as-root (SAR) vs non-SAR - the first thing to settle
- **SAR image**: the image root is `/`. Contents: `system/` (the real /system), `init` (symlink or file), `apex`?, mount-point dirs, and - after the DNA merge - `my_*` directories. The extracted tree therefore has `system/system/bin/init` and `system/system/build.prop` [F: owner's notes mention `system/system/apex`, merge plugin writes `system/system/build.prop`; the handoff saw `/init` with label `init_exec` at the ColorOS image root].
- **Non-SAR image**: image root *is* `/system`: `bin/init`, `build.prop` at the top. HOS4's boot.img fstab uses `system /system ext4 ... first_stage_mount` [U: handoff].
- `scripts/audit_tree.py` and `portlib.detect_system_layout()` classify an extracted folder. For a raw image: `debugfs -R "ls -l /" system.img` (ext4) or `fsck.erofs --extract` / `dump.erofs --ls`.
- **Consequence [I - strong]**: SAR donor image + non-SAR boot (HOS4's) = first-stage init mounts the image at `/system`, then tries `/system/bin/init` (second stage) which is really `/system/system/bin/init` -> `execv` fails -> `LOG(FATAL)` -> abort of init (PID 1): kernel panic on a user-build init, reboot-to-target on a development init -> the Xiaomi bootloader's fastboot screen **immediately** (this is what the owner saw) [I]. Use a boot image written for the layout: the reference port's.
- How first-stage finds things: fstab in the ramdisk (`/fstab.<suffix>` with `androidboot.fstab_suffix=default`) lists `logical,first_stage_mount` entries; for SAR the `system` entry's mount point is `/` [I - verify on the reference boot]. Dump it:
  ```
  python3 scripts/bootimg_info.py reference/boot.img --cat fstab
  python3 scripts/bootimg_info.py reference/boot.img --ls | grep -E "fstab|init|my_"
  ```
  (gzip ramdisks work out of the box; lz4/zstd need the `lz4`/`zstd` CLI.)

## 2. What the ramdisk/fstab must say for a merged-my_* ColorOS image
Two valid designs - **find out which the reference port uses**:
1. **Merged** (what the owner did with the DNA plugin): `my_*` are directories inside the system image root; `/my_product` exists because `/` is the system image. Needs SAR boot. `system` line mounts at `/`.
2. **Separate logical partitions**: `my_*` are their own entries in `super`, fstab lists `my_product /my_product ext4 ro,... wait,logical,first_stage_mount,nofail` for each one the ROM needs (all eight in the owner's payload: bigball, carrier, engineering, heytap, manifest, product, region, stock). The earlier Option A fstab had only three of them [U].
Mixing designs (merged system + fstab lines for the same names) makes mounts shadow each other: avoid.

## 3. Boot image anatomy (sweet: header v2) [U: handoff]
- kernel + ramdisk + dtb in one `boot` partition; **no** `init_boot`, **no** `vendor_boot`. Image must be <= 134,217,728 B. Pad with zeros (`truncate -s 134217728`) when flashing with `dd` so a stale tail of the previous image cannot remain; check `bootimg_info.py` for an AVB footer: OrangeFox's post-install log patched at offset `0x07FFFFBC`, i.e. in the last bytes of a 128 MiB image, consistent with an AVB footer being present on Axion's boot [I].
- vbmeta: device had `Flags: 3` (verification + verity disabled) [U]. DNA's `del_vbmeta` plugin patches vbmeta flags to 2 (verity off) via `magiskboot hexpatch` [F: script read]. `androidboot.veritymode=enforcing` in `/proc/cmdline` is a token from the bootloader and not evidence that verity is on [I].
- `vbmeta_system` can carry descriptors for system/system_ext/product; top-level `vbmeta` flags override verification, but keep `vbmeta_system` consistent with whatever the reference port ships (it ships `vbmeta.img` and `vbmeta_system.img` [U]).
- `dtbo`: take the reference port's (matched to its kernel). DNA's `dtbo_patch` plugin can decompile/rebuild dtbo [F].

## 4. Kernel cmdline switches and what they really do (AOSP init) [V: reboot_utils.cpp, read in full this session]
| token | effect |
|---|---|
| `androidboot.init_fatal_reboot_target=<t>` | target used by `InitFatalReboot()` (default `bootloader`). Read from `/proc/cmdline` or bootconfig. **`InitFatalReboot` is only reached from signal handlers that the source comments describe as development-build behaviour** ("Instead of panic'ing the kernel as is the default behavior when init crashes, we prefer to reboot to bootloader on development builds"). A user-build init therefore ignores it and panics [V comment; I: compile guard]. |
| `androidboot.init_fatal_panic=true` | on the same path, writes `c` to `/proc/sysrq-trigger` (kernel crash with stack) instead of rebooting; again only on builds with the handler |
| `androidboot.selinux=permissive` | honoured only by userdebug/eng init (`ALLOW_PERMISSIVE_SELINUX`); DNA `patch_selinux` writes it |
| `critical window=<m> target=<t>` (rc option) | per-service fatal target for critical services |
Patch the cmdline field without repacking (safe, sizes unchanged): `python3 scripts/bootimg_info.py boot.img --add-cmdline "androidboot.init_fatal_reboot_target=recovery" --out boot_dbg.img` (the original is never modified). **Experiment, not assumption**: flash the debug image once; if the failure now lands in recovery, the init has the handler and you have a cheap log path; if it still ends in fastboot/panic, drop the idea and use pstore + DSU. `strings init | grep init_fatal` cannot tell you (the code is compiled into every build; only the call sites are guarded).
Caveat: a failure *before* init (bootloader/kernel/dtbo) is unaffected by any token.

## 5. Kernel features to verify on a **working** ROM (`baseline_capture.sh -> kernel_config.txt`)
`CONFIG_EROFS_FS` (+ `EROFS_FS_ZIP` for compressed), `EXT4_FS`, `F2FS_FS`, `OVERLAY_FS`, `FUSE_FS` (FUSE passthrough for newer storage), `BPF_SYSCALL` + `CGROUP_BPF` + `NETFILTER_XT_MATCH_BPF` (netd/bpfloader), `PSI` (lmkd), `DM_VERITY`, `DM_LINEAR`, `PSTORE`/`PSTORE_RAM`/`PSTORE_CONSOLE`, `SECURITY_SELINUX`, binder (`ANDROID_BINDERFS`), `UCLAMP_TASK`. A missing one often shows up as one service failing, not as a clean error.
Sweet kernels: community builds at 4.14.356/357; Android 17 userspace on 4.14 works only because kernel maintainers backport features [I]. Candidate kernels (check release notes first): AGNI Kernel Reborn ("OEM-KSU for ported ROMs"), Neon Perf Kernel, the reference port's kernel [V: channel listing].

## 6. EROFS vs ext4 (decide once)
- ext4: always mountable by sweet kernels/recoveries; ~1.8-2.5x bigger than the EROFS originals; resizable.
- EROFS: small; needs kernel + recovery support; images are read-only and *timestamp sensitive*; a community report says packing with `lz4hc` failed on an old kernel while **`lz4` + "legacy/old-kernel" compression (mkfs.erofs `-E legacy-compress`)** booted [U: t.me/s/tbyool/520]. DNA's pack dialog "Erofs(f2fs) compress: 8 step, Type: lz4hc" is the setting that report warns about [U].
- The reference port's own `super.img` tells you what its kernel accepts: `fs_probe.py` on its partitions.

## 7. OrangeFox
Use the **EROFSCompression** build when any partition is EROFS [V]. In recovery, `mount ... Invalid argument` on a dynamic partition node (e.g. `/dev/block/dm-0`) is the classic EROFS-without-EROFS-recovery message [I]. OrangeFox may re-patch vbmeta/boot/dtbo after installing a zip (it did after Axion) - turn the AVB/dtbo/vbmeta patch options off if you want bit-exact images [I].
