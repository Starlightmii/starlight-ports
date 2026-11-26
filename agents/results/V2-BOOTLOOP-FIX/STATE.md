## State
task: V2-BOOTLOOP-FIX
status: done
last_verified: fix1 applied (device boot first 18 MiB = a97d57f7…2f6fa6f; super mode bytes at 4123560964/4198380548 = ed 41); still bootloops; V2 system lacks /system/etc/init/hw/init.zygote64_32.rc while vendor default.prop has ro.zygote=zygote64_32; device super at 6088077434 = 5f 33 32; fix2 ZIP sha 4286c20afe9141f861bd502ee3f8d9762b6a7be6a227265347418bbd9e88de73; simulated patch yields ro.zygote=zygote64; unzip -t OK.
next_step: operator copies build-v2/ColorOS17-Starlight-V2-fix2-sweetin-recovery.zip to /sdcard/Download and installs it in recovery; reboot. If still bootloops, next is adding init.zygote64_32.rc to the system image or testing b1 kernel.

## Log
- device dd89fda1 in recovery, root shell; nothing flashed/wiped/rebooted from host
- confirmed EROFS mount options: `ro` OK; `ro,barrier=1`, `ro,discard`, both -> EINVAL
- V2 boot ramdisk init is Android 11 API30; V8 b1 ramdisk is API36 known-good; V2 kernel gc216b1fe2466 supports EROFS/big-pcluster
- V2 system image root is outer SAR root (system/, my_*, root symlinks); V8/V6 outer images confirm; inner rebuild would drop my_* and break SAR
- /system/bin and /system/etc in inner image are mode 0644 (inodes 123323488 / 125661600; abs 4123560960 / 4198380544; mode at +4)
- built boot-fix1.img: V2 kernel + V2 DTB + b1 API36 ramdisk with fstab patched to erofs `ro` only, avb removed, cmdline permissive; sha a97d57f7d48c54afaff31c6c3ef840bdea8624ff6152446d456fe6ced2f6fa6f
- built ZIP: boot + bin_mode.bin/etc_mode.bin (ed 41) + patch_super.sh; sha 8e3e333e7089d85cf5a1fc84c8ce5e0ec78ed99b606a603e343c565a3359f37c; 19,009,157 B
- report: roms/coloros/logs/2026-11-21-v2-bootloop-fix.md
- fix1 sideloaded by operator; boot first 18 MiB matches a97d57f7…; mode bytes now ed 41; still bootloops on Mi logo
- OrangeFox log: cannot find /system/build.prop; No ROM; /super Size 0MB; non-SAR recovery limitation, not proof of image corruption
- V2 system /system/etc/init/hw has init.zygote32.rc and init.zygote64.rc, missing init.zygote64_32.rc; vendor default.prop has ro.zygote=zygote64_32; init.rc imports /system/etc/init/hw/init.${ro.zygote}.rc -> missing file -> no zygote -> bootloop
- vendor ext4 /default.prop inode 501 block 58635 size 892; _32 at file offset 122; super abs 6088077434; device bytes 5f 33 32
- built fix2 ZIP: patch/vendor_prop.bin (0a 00 00) + patch_super.sh + fix1 update-binary; 560,495 B; sha 4286c20afe9141f861bd502ee3f8d9762b6a7be6a227265347418bbd9e88de73; simulated on vendor.img -> ro.zygote=zygote64; unzip -t OK
- fix2 trades 32-bit apps for boot; proper fix is adding init.zygote64_32.rc to the 4.8 GB outer system image
