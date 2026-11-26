# V2-08 — SELinux / AVB preparation

## State
task: V2-08
status: done (candidate rules staged; no compile-test, no pack, no boot test)
tree: /data/DNA/DNA_V2_MERGED
report: roms/coloros/logs/2026-11-20-v2-selinux-avb.md
last_verified: getenforce Enforcing; baseline cmdline has no permissive token; staged 5 files under _glue_system/sepolicy; secilc not installed; avbtool installed.
next_step: V2-09 pack — MUST ask owner before super/system.img/final ZIP packing.

## Log
- 2026-11-20 read V2-07 STATE and V8 enforcing failure reports
- converted earlyboot allow rules to candidate CIL, staged with torch CIL + property contexts
- staged vbmeta flags=3 plan; no vbmeta image generated yet
- no flash, no wipe, no reboot, no live partition writes
