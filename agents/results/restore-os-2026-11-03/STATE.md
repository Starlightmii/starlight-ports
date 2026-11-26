# Restore OS from verified backup — sweetin

## State
task: restore-os-2026-11-03
status: done
last_verified: both readback hashes match (boot 6f8d04de…, super e5242700…); userdata untouched (still rw-mounted, space unchanged)
next_step: none — reboot issued

## Facts
- boot  -> /dev/block/sde49  (134,217,728 B source, bs=4096 -> 32768 blocks)
- super -> /dev/block/sda25  (9,126,805,504 B source)
- userdata -> /dev/block/sda34 — MUST NOT BE TOUCHED
- /data is mounted (userdata, 107G, 94% used); backups readable by absolute path

## Log
- 05:15Z adb devices -> dd89fda1 recovery
- 05:15Z adb root -> "adbd is already running as root"; adb shell id -> uid=0(root)
- 05:16Z by-name symlinks confirmed boot/super/userdata -> sde49/sda25/sda34
- 05:16Z stat backup sizes -> 134217728 / 9126805504 (exact match expected)
- 05:16Z sha256 boot -> 6f8d04deea1f496d03a026096e0c13ad5f2633484f8ca29cd4ed0b78e8c961d4 ✓
- 05:17Z sha256 super -> e524270054c0e0d25d6b57899a0ab3f2c195c7b581f6fbc5f49b33b04c000743 ✓ (22.3s)
- 05:18Z dd boot img -> /dev/block/sde49 bs=4096 conv=fsync -> 32768+0 in / 32768+0 out / 134217728 B in 1.21s (toybox echoed "conv=1" but exit 0; data verified by readback)
- 05:18Z readback dd if=/dev/block/sde49 bs=4096 count=32768 | sha256sum -> 6f8d04deea1f496d03a026096e0c13ad5f2633484f8ca29cd4ed0b78e8c961d4 ✓
- 05:18Z blockdev --getsize64 /dev/block/sde49 -> 134217728 (exact)
- 05:18Z blockdev --getsize64 /dev/block/sda25 -> 9126805504 (exact, 1:1 image)
- 05:19Z dd super img -> /dev/block/sda25 bs=4096 conv=fsync -> 2228224+0 in / 2228224+0 out / 9126805504 B in 60.8s, exit 0
- 05:20Z readback dd if=/dev/block/sda25 bs=1M | sha256sum -> e524270054c0e0d25d6b57899a0ab3f2c195c7b581f6fbc5f49b33b04c000743 ✓
- 05:20Z userdata check: /dev/block/sda34 mounted rw f2fs on /data and /sdcard; touch/rm on /data OK; backup dir mtimes unchanged (03:27-03:38); df /data 7.2G avail (same as pre-restore) -> sda34 never written
- 05:20Z by-name re-check -> boot->sde49, super->sda25, userdata->sda34
- 05:20Z sync -> SYNC_DONE
- 05:21Z adb reboot -> exit 0; device left recovery (adb empty immediately after)
- 05:24Z device reappeared as `adb device` (not recovery) ~60s after reboot
- 05:24Z sys.boot_completed=1; ro.build.display.id=PLQ110_17.0.0.100(SP01CN01); ro.build.version.release=17; model=PLQ110
- 05:24Z dm-0..dm-4 mounted from super (/ /system_ext /product /vendor /odm) -> restored super is valid and parses
- 05:24Z /sdcard listing intact (DCIM, DNA, Download, ColorOS-17-Sweet-V1.zip) -> userdata preserved

## Result
DONE. boot=sde49 and super=sda25 restored 1:1 from verified backups; readback sha256 both match; userdata (sda34) untouched; device rebooted into ColorOS 17 (PLQ110_17.0.0.100 SP01CN01) with boot_completed=1.
Note: toybox `dd` echoed a spurious "conv=1" line for conv=fsync; exit 0 and byte-exact readback hashes confirm the writes were correct. Explicit `sync; sync` ran before reboot.
