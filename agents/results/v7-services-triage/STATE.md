# V7 fix4 — missing-binary init services triage

```
task: v7-services-triage
status: done — triage complete; NO tree edits needed (all flagged services are inert)
scope: read-only tree/image enumeration of /data/DNA/DNA_V2_FINAL +
       /data/DNA/DNA_V3_MERGED; one transient init-registration probe on the
       default ROM (no live file/setting change); host log only
device: dd89fda1 (sweet hardware, MAIN/default ROM, adb root uid=0, no su)
limits honoured: no reboot, no flash, no gsi_tool, no live-ROM file edits,
                 no AI/perf/feature config touched
backup: NOT REQUIRED — zero port-tree files changed
last_verified:
  - V6 rc md5 == V7 tree rc md5 for all 7 files holding the 17 services
  - 15 primary execs absent in V6 image + V7 tree; poweroffm64 present;
    displayfeature binary present at /vendor/bin but rc points /system/bin
  - donor init md5 1d9f373e87fee282c87a8694b1086fff is identical in
    live default ROM, V6 image and V7 tree; it does not start a service
    whose exec path is absent (dmesg: "Cannot find '/system/bin/displayfeature':
    No such file or directory"; init.svc stays unset)
files_changed: none in /data/DNA/DNA_V2_FINAL or /data/DNA/DNA_V3_MERGED
  (all 7 rc md5s still match V6); host log + this STATE only
next_step: none. V7 pack can proceed unchanged.
```

## Log

- 2026-11-05 08:2x — re-read v6-bug-scan STATE.md, re-enumerated 17 names.
- 2026-11-05 08:2x — `grep -rn "service <name> "` over vendor/system/system_ext/odm init dirs -> 17 blocks found, 7 rc files.
- 2026-11-05 08:2x — `md5sum` V6 mount rc vs V2_FINAL rc -> 7/7 SAME.
- 2026-11-05 08:2x — `find`/`ls` exec paths in V6 mount + V7 trees -> 15 absent, displayfeature at /vendor/bin only, poweroffm64 present.
- 2026-11-05 08:2x — `ctl.start` probes against donor init -> present-exec services accepted; absent-exec services fail pre-fork with "Cannot find '<exec>': No such file or directory"; probes returned to stopped.
- 2026-11-05 08:3x — wrote `roms/coloros/logs/2026-11-04-v7-services-triage.md`.
- 2026-11-05 08:3x — no port-tree edit made; no backup dir required.
