# V4 performance tuning — state

## State
task: v4-performance-tuning (no external id)
status: done
last_verified: 2026-11-03 22:31 (device dd89fda1) — only starlight-perf.sh + .rc
  modified in V2_FINAL; fixes #1-#7 + A-E md5 unchanged; sh -n OK; overlay 0.5x/sha256 OK.
next_step: none. On V4 boot, optionally sample logcat -s starlight-perf, PSI, gfxinfo.

## Applied
- /data/DNA/DNA_V2_FINAL/vendor/bin/starlight-perf.sh (0755 root:root, md5 4adabb5eef2e552d9f872dc72ab5f926)
  UFS devfreq polling_interval 60 -> 30 ms, guarded; governor/min/max unchanged.
- /data/DNA/DNA_V2_FINAL/vendor/etc/init/starlight-perf.rc (0644 root:root, md5 e7b0b10c3cadf4861da856866e0deb1a)
  comment only.
- backup: /data/DNA/v2_work/perf-v4-backup-2026-11-03/

## Kept (TASK-017, audited)
- vendor/build.prop perf props (md5 36d5010c49a1fb7fa5d790f1f7ff1eda, unchanged).
- schedutil up=0/down=10000/hispeed_load=80, read_ahead 512, swappiness 60.
- StarlightAnimOverlay.apk 0.5x (sha256 40165b00..., md5 8dbe0b27...).

## Log
- 2026-11-03 22:31 applied UFS devfreq poll 30 ms; pushed sh/rc.
- 2026-11-03 22:43 replaced incomplete orchestrator draft with verified full log:
  roms/coloros/logs/2026-11-03-v4-performance-tuning.md
- 2026-11-04 08:06 resume final check: device reconnected; full fix-hash table
  matches; only two tree files newer than 22:29; sh -n OK; overlay verified.
