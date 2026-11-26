# TASK-028 / boot rebuild — fstab → new boot.img

## State
task: TASK-028-boot-rebuild
status: done
last_verified: 2026-11-02 — two independent verification passes (`verify-boot.sh`)
  rc=0 both, logs byte-identical (`diff verify-boot-passA.txt verify-boot-passB.txt`
  clean), 14 PASS / 0 FAIL. Device copy sha == host sha. Live boot partition
  read-only hash still `6f8d04de…c961d4` (untouched).
next_step: none — boot.img is built and staged, NOT flashed. Flashing is a
  separate approved task.

## Result
- Original (v1) boot: `/data/local/tmp/boot_current.img`, 134217728 B,
  sha256 `6f8d04deea1f496d03a026096e0c13ad5f2633484f8ca29cd4ed0b78e8c961d4`
  (== live `/dev/block/by-name/boot` first 128 MiB, == backup).
- New boot: `/data/DNA/DNA_V2_FINAL_build/boot.img`, 25202688 B,
  sha256 `3f6eceb02e49fd7eedd99d2a748df029cb24920dffcc0d94264fe6949b911c4b`.
- Backup: `/data/DNA/DNA_V2_FINAL_build/boot_v1_backup.img`, same sha as original.
- `du -sk /data/DNA/DNA_V2_FINAL_build` = 155848.
- Kernel sha256 `7b16f51d…70b51b0` unchanged; dtb sha256 `78341c2a…fe13dd4`
  unchanged, FDT magic `d00dfeed`. Header v2 / page 4096 / all offsets+cmdline
  identical to original (diff of `unpack_bootimg --format mkbootimg` clean).
- fstab.default: 61 → 77 lines, 21 → 37 entries, +16 `my_*` lines
  (8 partitions × ext4+erofs, flags `wait,logical,first_stage_mount,nofail`).
  fstab.emmc patched identically for parity (its only native diff vs default is
  metadata `check` + `emmc_optimized`, preserved).
- Only fstab.default / fstab.emmc differ in the ramdisk; every other cpio entry
  keeps identical name/mode/uid/gid/mtime/size, same order (16 entries incl `.`).

## Rebuild recipe (reproducible)
```
unpack_bootimg --boot_img boot_current.img --out boot_work --format mkbootimg
# patch fstab.default (copy fstab.default.v2) + insert same 16 lines in fstab.emmc after odm erofs
# repack: cd ramdisk_new && cpio -o -H newc --owner=0:0 < cpio_order.txt > ramdisk_new.cpio
mkbootimg --header_version 2 --os_version 14.0.0 --os_patch_level 2024-09 \
  --kernel boot_work/kernel --ramdisk ramdisk_new.cpio --dtb boot_work/dtb \
  --pagesize 4096 --base 0x0 --kernel_offset 0x8000 --ramdisk_offset 0x1000000 \
  --second_offset 0x0 --tags_offset 0x100 --dtb_offset 0x1f00000 --board '' \
  --cmdline 'console=ttyMSM0,115200n8 earlycon=msm_geni_serial,0x880000 androidboot.hardware=qcom androidboot.console=ttyMSM0 androidboot.usbcontroller=a600000.dwc3 service_locator.enable=1 lpm_levels.sleep_disabled=1 loop.max_part=7 androidboot.selinux=permissive' \
  -o boot_new.img
```

## Log
- 00:19 backup created, sha verified (device).
- 00:20 boot unpacked (header v2, 20833815 kernel, 4004608 raw-cpio ramdisk, 347465 dtb).
- 00:20 ramdisk extracted; fstab.default/fstab.emmc at root (61 lines / 21 entries each).
- 00:20 patched both fstab files (+16 lines each, no dups, mtime reset to 1793153412).
- 00:20 repacked cpio newc root:root, same order; metadata diff = fstab sizes only.
- 00:20 mkbootimg -> 25202688 B; header tags identical.
- 00:21 pass A + pass B via verify-boot.sh, both rc=0, logs identical.
- 00:21 pushed to device; sha matches; live boot read-only hash unchanged; chmod 644.

## Artifacts
- `verify-boot.sh` — two-pass verifier (takes orig, new, workdir).
- `verify-boot-passA.txt`, `verify-boot-passB.txt` — identical logs, 14 PASS.

## Notes / risks
- New image is NOT padded to 128 MiB and has no AVB footer (original had none
  either; trailing 109 MB were zeros). Flash tooling must accept a smaller image.
- Device was not rebooted/flashed; no block-device writes were performed.
- Host lacks erofs-utils; unrelated to this boot rebuild.
