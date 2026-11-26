# v5-system-data

## State
task: v5-system-data
status: done
last_verified: collected from adb dd89fda1 (root); report written (394 lines, 20488 bytes); sys.boot_completed=1, uptime 5875.04s
next_step: none

## Log
- 2026-11-04 start: device dd89fda1 online, root ok
- CPU: 8 cores online, schedutil, loadavg 1.48/1.14/1.04
- GPU: Adreno618v1, 180MHz/800MHz, msm-adreno-tz, busy 6%
- MEM: 5.39GiB total, 2.53GiB avail, zram 3GiB lzo 827MiB used
- DISPLAY: 1080x2400, 440dpi, 120Hz active, cutout Rect(507,0-573,93)
- THERMAL: 82 zones, status 0
- STORAGE: system erofs, /data f2fs (userdata_gsi), 640MiB free
- IDENTITY: CP2A.260605.016 Starlight build, Android 17/sdk37
- SERVICES: sys.boot_completed=1, dms-hal-2-0 running, starlight-* oneshot done
- CRASH LOOP: vendor.atfwd SIGSYS every ~5s, 1000 dropbox tombstones
- OVERLAYS: 31 enabled; 3 starlight enabled; frameworkres/oplus cutout NO_IDMAP
- 2026-11-04 19:39 wrote roms/coloros/logs/2026-11-04-v5-system-data.md
