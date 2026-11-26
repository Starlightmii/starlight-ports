# V2-FIXALL

## State
task: V2-FIXALL
status: done
last_verified: `unzip -t` -> No errors; extracted boot sha256 = a97d57f7d48c54afaff31c6c3ef840bdea8624ff6152446d456fe6ced2f6fa6f; `unpack_bootimg` -> kernel 17007498, ramdisk 1510369, dtb 346982, header v2, permissive cmdline; patch script simulated on sparse super -> ed41, ed41, 0a0000; second run skipped all three (idempotent)
next_step: user flashes build-v2/ColorOS17-Starlight-V2-fixall-sweetin-recovery.zip in recovery; if it still bootloops, collect pstore/last_kmsg/dmesg and consider a data format only with explicit approval

## Log
- 2026-11-21 12:20 inspected V2/V8 EROFS system, vendor, product, system_ext, odm; confirmed V2 modes only wrong for /system/bin and /system/etc; other dirs 0755.
- 2026-11-21 12:21 confirmed V2 system lacks /system/etc/init/hw/init.zygote64_32.rc; V8 has it (780 B); V2 has init.zygote32.rc and init.zygote64.rc.
- 2026-11-21 12:21 found V2 init.rc `on zygote-start` has `wait_for_prop odsign.verification.done 1`; V8 has the same wait and boots.
- 2026-11-21 12:22 found V2 uses compressed APEXes (com.google.android.art_compressed.apex) while V8 uses uncompressed com.android.art.apex; apexd/apexd-bootstrap have reboot_on_failure.
- 2026-11-21 12:23 built combined ZIP: fix1 boot image + fix1 mode patches + fix2 vendor ro.zygote patch + combined idempotent patch_super.sh.
- 2026-11-21 12:24 `unzip -t` -> No errors detected; boot sha matches a97d57f7…; zip sha256 = 05b8e4b0403ba346f5b381eb843a5709dc015bfd66a2d3d1ed509f24d9aff48c.
- 2026-11-21 12:25 patch script simulated on sparse 9,126,805,504 B super: run 1 patched all three offsets, run 2 skipped all three.
- 2026-11-21 12:26 wrote roms/coloros/logs/2026-11-21-v2-fixall.md and updated build-v2/CHECKSUMS.sha256.
- No device partition was flashed or written; no reboot; no /data wipe.
