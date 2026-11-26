# State — V10 runtime enforcing retest with PhonePe

## State
task: v10-enforcing-phonepe-retest
status: done
last_verified: `adb -s dd89fda1 shell 'getenforce; cat /sys/fs/selinux/enforce; getprop sys.boot_completed; pidof system_server; pidof com.android.systemui'` -> Enforcing / 1 / 1 / 21985 / 23033
next_step: none (runtime-only; persistence is a separate baked build task)

## Log
- baseline getenforce=Permissive, /sys/fs/selinux/enforce=0
- baseline labels: /dev/ion=ion_device, /data/vendor/dolby(+db)=vendor_audio_data_file
- baseline PIDs: system_server=21985, systemui=23033, boot_completed=1
- baseline counters: avc=1884, egl=0, fatal=0 (crash buffer empty)
- KSU modules: /data/adb/modules does not exist (0 modules)
- PhonePe installed: com.phonepe.app/.launch.core.main.ui.MainActivity
- reversibility probe: setenforce 1 -> Enforcing; setenforce 0 -> Permissive (both rc=0)
- ran harness /tmp/opencode/v10-phonepe/harness.sh -> 234 s, 41 samples, 0 auto-revert trips
- PhonePe monkey rc 0 at t=53s -> LoginActivity pid 7122, "Enter mobile number" screen, 12 KB/s; self-finished 19:52:51, no crash/ANR/tombstone/dropbox
- final: Enforcing, enforce=1, boot=1, ss=21985, ui=23033, avc 1884->2129 (+245), egl 0->0, fatal 0->0
- new denials 472 lines, all permissive=0, 0 execute/entrypoint; top = vendor_hvdcp sysfs 115, midasd/theia/system_server service_manager finds
- evidence copied to roms/coloros/logs/2026-11-24-v10-enforcing-phonepe-evidence/
- report written: roms/coloros/logs/2026-11-24-v10-enforcing-phonepe-retest.md
