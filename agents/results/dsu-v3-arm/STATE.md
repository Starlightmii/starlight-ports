# DSU V3 arm — 2026-11-03

## State
task: dsu-v3-arm (5-partition ColorOS 17 V3)
status: done (installed + armed one-shot; NOT rebooted)
last_verified: 2026-11-03 12:56 — `gsi_tool status` = installed / enabled / [0] dsu;
  gsid.image_installed=1, ro.gsid.image_running=0, ro.gsid.dsu_slot empty;
  /metadata/gsi/dsu/{active=dsu, one_shot_boot=1, install_status=0};
  all 5 installed `.0000` backing files sha256-match the pack SHA256SUMS;
  lp_metadata lists userdata_gsi + the 5 partitions; complete=OK;
  live boot sha 6f8d04de… (v1, unchanged); uptime 2:08 (no reboot); free 6,297,232 KiB.
next_step: owner-approved reboot only — `adb -s dd89fda1 reboot` (or `reboot` on device).
  Rollback before reboot: `gsi_tool disable` (keep images) or `gsi_tool wipe` (free ~8.2 GiB).

## Space decision
- ro.virtual_ab.enabled is **unset** on this boot, so gsid's 9,126,805,504 B VAB reserve
  does NOT apply (earlier 2026-11-03 research wrongly logged it as true).
- Need = 6,669,426,688 (5 images) + 2,147,483,648 (userdata_gsi) + 512 MiB margin
  = 9,353,781,248 B. Free before install = 15,300,071,424 B -> fits (~6 GiB spare).
- If the VAB reserve *had* applied, need would be 17,943,715,840 B and free would have
  been short ~2.64 GiB. gsid's own preflight passed, confirming no reserve.
- Free after install: ~6.0 GiB (df: 6,297,232 KiB).

## Installer bug found + fixed
- `install-dsu-5.sh` used shell `$((...))` for byte totals; Android sh is 32-bit, so
  6,669,426,688 wrapped to -1,920,507,904 and the free-space gate falsely failed.
- `test -ge` also overflowed. Created `/data/DNA/v2_work/pack/dsu/install-dsu-5-fixed.sh`
  (awk for all byte math and comparison). Original script left untouched.

## Log
- 12:41 adb dd89fda1 online; uptime 1:53; boot sha 6f8d04de…; gsi_tool normal; /data/gsi/dsu empty.
- 12:42 install-dsu-5.sh -> false FAIL (32-bit total wrap: -1920507904).
- 12:43 install-dsu-5-fixed.sh v1 -> false FAIL (test -ge overflow).
- 12:43 fixed comparison with awk; rerun -> 5 partitions + userdata installed OK.
- 12:45 `gsi_tool enable -s` -> "Live image install successfully enabled."
- 12:46 verified installed `.0000` sha256 == pack SHA256SUMS for all 5.
- 12:56 final verify: installed/enabled, one_shot_boot=1, image_running=0, no reboot.

## Exact reboot / rollback
```sh
# ARM CONFIRMED. Owner approves:
adb -s dd89fda1 reboot          # one-shot DSU boot
# after DSU is up, next reboot returns to the normal OS (one-shot)
# abort before reboot:
adb -s dd89fda1 shell gsi_tool disable
# remove images + reclaim space:
adb -s dd89fda1 shell gsi_tool wipe
```
