# V2 bootloop fix — corrected boot + super mode patch (2026-11-21)

Nothing was flashed, wiped, or rebooted. No live partition was written from this
host. The device stayed in recovery (`dd89fda1`, `sweetin`, root shell).

## Artifact

| Item | Value |
|---|---|
| ZIP | `/home/starlight/Projects/Starlight Ports/build-v2/ColorOS17-Starlight-V2-fix1-sweetin-recovery.zip` |
| ZIP size | 19,009,157 B |
| ZIP SHA-256 | `8e3e333e7089d85cf5a1fc84c8ce5e0ec78ed99b606a603e343c565a3359f37c` |
| Boot image | `build-v2/images/boot-fix1.img` |
| Boot SHA-256 | `a97d57f7d48c54afaff31c6c3ef840bdea8624ff6152446d456fe6ced2f6fa6f` |
| Kernel | V2 Reforge `4.14.357-reforge-gc216b1fe2466`, 17,007,498 B, sha `1bf967c0…0b2d5d` |
| DTB | V2/b1, 346,982 B, sha `113f5f48…33c69` |
| Ramdisk | V8 b1 API36, patched fstab, 1,510,369 B, sha `e6559935…d8795a` |
| Expected super | V2 super, sha `4df3af836e66860c5fcd21816bd78244845b035019c3a835588108f9f9d3b648` |

The ZIP contains only the boot image, two 2-byte mode files, and a `dd` patch
script. It does **not** rewrite the super; it patches four bytes in the existing
V2 super.

## Root causes

1. **EROFS mount options were invalid.** The V2 boot fstab used
   `ro,barrier=1,discard` for `system`, `system_ext`, `product`, and `odm`.
   On-device test against the V2 EROFS system:
   - `mount -t erofs -o ro` → success
   - `-o ro,barrier=1` → `EINVAL`
   - `-o ro,discard` → `EINVAL`
   - `-o ro,barrier=1,discard` → `EINVAL`

   The V1 working fstab used `erofs ro` only.

2. **The V2 boot ramdisk was Android 11 / API 30** (MIUI Global boot), while the
   known-good V8 ramdisk (`b1`) is API 36 and contains EROFS support. The V2
   kernel itself is fine (`gc216b1fe2466`, EROFS/big-pcluster). The fix uses the
   V2 kernel + V2 DTB with the API 36 b1 ramdisk.

3. **`/system/bin` and `/system/etc` were mode 0644 inside the system image.**
   Device stat:
   ```
   /mnt/system/system/bin  644 root:root
   /mnt/system/system/etc  644 root:root
   ```
   The prepack tar has 0751/0755, so the image build dropped the modes. Inodes:
   - `/system/bin` nid 123323488, absolute super offset 4,123,560,960, `i_mode` at +4
   - `/system/etc` nid 125661600, absolute super offset 4,198,380,544, `i_mode` at +4

   Both bytes are `a4 41` (`0o40644`); the fix writes `ed 41` (`0o40755`).
   The EROFS inode checksum field is zero, so no checksum update is needed.

4. **SELinux labels are absent from the V2 system/system_ext/product/odm EROFS
   images.** This fix keeps `androidboot.selinux=permissive` for first boot. The
   `30.0.cil` mapping is present. Enforcing requires a super rebuild with
   `--file-contexts`; the host currently lacks libselinux headers, so it is not
   part of this fix.

5. **The system image root is the outer SAR root, not the inner `/system` tree.**
   It contains `system/`, `my_*`, and the root symlinks (`bin -> /system/bin`,
   etc.). This is the correct SAR layout used by the V8/V6 outer-tree images;
   rebuilding from the inner `system/system` tree would drop `my_*` and break
   SAR. The boot fstab mounts the image at `/system` and the first stage switches
   to it; the V2 boot failed before that because of causes 1–3.

## Verification performed

- Device super hash: `4df3af83…d3b648` — matches the built V2 super.
- ZIP `unzip -t`: **No errors detected** (6 entries).
- `update-binary` in the fix ZIP is byte-identical to the original ZIP’s
  (`9655ab24…d8fd9`).
- `unpack_bootimg` on `boot-fix1.img`:
  - header v2, kernel 17,007,498 B, ramdisk 1,510,369 B, DTB 346,982 B
  - kernel load 0x00008000, ramdisk 0x01000000, tags 0x00000100, DTB 0x01f00000
  - cmdline: b1 cmdline + `androidboot.fstab_suffix=default androidboot.selinux=permissive loglevel=8`
- Patched fstab lines (both `fstab.default` and `fstab.emmc`):
  ```
  system     /system     erofs ro                  wait,logical,first_stage_mount
  system_ext /system_ext erofs ro                  wait,logical,first_stage_mount
  product    /product    erofs ro                  wait,logical,first_stage_mount
  vendor     /vendor     ext4  ro,barrier=1,discard wait,logical,first_stage_mount
  odm        /odm        erofs ro                  wait,logical,first_stage_mount
  ```
  `avb` / `avb_keys` removed.
- Mode bytes on device: `a4 41` at both offsets (read back with `dd | od`).

## Operator steps

1. Copy the ZIP to the phone, e.g.
   `adb push build-v2/ColorOS17-Starlight-V2-fix1-sweetin-recovery.zip /sdcard/Download/`
2. In OrangeFox/recovery, install
   `ColorOS17-Starlight-V2-fix1-sweetin-recovery.zip`.
   The script flashes the boot image, then patches the two directory modes in
   the super.
3. Reboot to system. First boot is permissive and may take 5–15 minutes.
4. **Do not flash the original V2 ZIP afterwards** — it rewrites the super and
   reverts the mode patch. Re-running this fix ZIP is safe.

If the mode patch is skipped (the script prints the unexpected bytes), the boot
is still flashed. Patch manually in the same recovery session:
```
dd if=/dev/block/by-name/super bs=1 skip=4123560964 count=2 2>/dev/null | od -An -tx1   # expect a4 41
dd if=/tmp/bin_mode.bin of=/dev/block/by-name/super bs=1 seek=4123560964 count=2 conv=notrunc
dd if=/tmp/etc_mode.bin of=/dev/block/by-name/super bs=1 seek=4198380548 count=2 conv=notrunc
```
The ZIP extracts `/tmp/bin_mode.bin` and `/tmp/etc_mode.bin`; if the recovery
was rebooted, extract them from the ZIP or write `ed 41` with
`printf '\xed\x41'`.

If it still bootloops, collect `adb shell dmesg`, `adb logcat`, and the recovery
log. Do not use fastboot.

## Caveats

- The fix assumes the V2 super from the original ZIP (hash above). If a different
  super was flashed, the mode patch will skip; the boot fix still applies.
- SELinux is permissive for first boot because the images lack labels.
- The V2 kernel is paired with the API 36 V8 ramdisk; if Android 17 init.rc
  parsing is incompatible, the next step is a V2/API 37 ramdisk, not a full
  super rebuild.
- No full super/ZIP was rebuilt; the fix is intentionally minimal and reversible
  by re-flashing the original V2 ZIP.

## Fix2 — zygote import failure (2026-11-21)

Fix1 was applied on the device: boot hash matches `a97d57…`, and the super mode
bytes are now `ed 41`. It still bootloops, and OrangeFox still reports no ROM.

### New root cause

The V2 system image is missing `/system/etc/init/hw/init.zygote64_32.rc`.
The V2 vendor `default.prop` sets `ro.zygote=zygote64_32`; the V2 system
`init.rc` imports `/system/etc/init/hw/init.${ro.zygote}.rc`, i.e. the missing
file. The system has `init.zygote32.rc` and `init.zygote64.rc`, but not the
combined `init.zygote64_32.rc`. Without the import, the zygote service is not
defined, system_server never starts, and the device stays on the Mi logo.

Evidence:
- `/mnt/v/default.prop`: `ro.zygote=zygote64_32`
- `/mnt/system/system/etc/init/hw/init.rc`: `import /system/etc/init/hw/init.${ro.zygote}.rc`
- `/mnt/system/system/etc/init/hw/`: `init.zygote32.rc`, `init.zygote64.rc` only
- Vendor image ext4: `/default.prop` inode 501, block 58635, 892 B;
  `_32` at file offset 122; super absolute `6,088,077,434`
- Device super at that offset: `5f 33 32` (`_32`)

### Fix2 artifact

| Item | Value |
|---|---|
| ZIP | `build-v2/ColorOS17-Starlight-V2-fix2-sweetin-recovery.zip` |
| Size | 560,495 B |
| SHA-256 | `4286c20afe9141f861bd502ee3f8d9762b6a7be6a227265347418bbd9e88de73` |
| Patch | 3 bytes at super `6,088,077,434`: `5f 33 32` -> `0a 00 00` |
| Effect | `/vendor/default.prop` becomes `ro.zygote=zygote64`; init imports existing `init.zygote64.rc` |

Fix2 does not touch boot, system, or the mode patch. It writes only those three
bytes. The boot image from fix1 stays in place.

### Trade-off

Only the 64-bit zygote starts. 32-bit apps will not run until the missing
`init.zygote64_32.rc` is added to the system image. That is the proper fix, but
it requires rebuilding the 4.8 GB outer system image (or a targeted EROFS
rebuild), not a 3-byte super patch. The V1/V8 system has the file; it can be
copied from `/run/media/.../DNA_DNA_WORKING_COS_17_SEP/system/system/etc/init/hw/init.zygote64_32.rc`.

### Verification

- Simulated the 3-byte patch on a copy of the vendor image:
  `debugfs cat /default.prop` -> `ro.zygote=zygote64` (no `_32`)
- ZIP `unzip -t`: **No errors detected**
- Device super at `6,088,077,434`: `5f 33 32` (patch target confirmed)

### Operator steps

1. Copy `ColorOS17-Starlight-V2-fix2-sweetin-recovery.zip` to the phone.
2. Install it in recovery. It patches only the vendor `default.prop` bytes.
3. Reboot to system. Do not re-flash the original V2 ZIP or fix1 afterwards
   (fix1 would rewrite boot and revert the mode patch; fix2 would be reverted
   by the original ZIP).
4. If it still bootloops, the next suspect is the V2 kernel/b1-ramdisk pair or
   missing vendor HALs; the proper `init.zygote64_32.rc` system-image fix is
   still pending.

### Remaining caveats

- 32-bit apps unavailable with `ro.zygote=zygote64`.
- SELinux remains permissive; labels still absent.
- OrangeFox's `No ROM` is a non-SAR recovery limitation and is not evidence of
  the boot failure; the V2/V8/V1 images are outer SAR roots.
