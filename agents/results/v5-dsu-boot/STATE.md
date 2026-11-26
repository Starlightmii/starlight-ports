# V5 DSU install + boot — sweetin (dd89fda1)

## State
task: v5-dsu-boot
status: in_progress
last_verified: install script finished (all 5 partitions "Please reboot to use the GSI."); `gsi_tool enable -s` rc=0; `gsi_tool status` = installed / enabled / [0] dsu + 6 partitions
next_step: `adb reboot`; wait for device; verify dsu props + post-boot evidence

## Log
- 2026-11-04 start: read install-dsu-v5.sh + README; installer exits 2 unless status line1 == normal, so wipe first.
- `gsi_tool wipe` -> "Could not remove GSI install: error code 1", rc=70 (v3 userdata files already deleted). BUT after it: `gsi_tool status` -> "normal", rc=0. Stale registration gone.
- Second `gsi_tool wipe` (idempotence check) -> same error code 1; status still normal. lpdump has no *_gsi partitions; /data/gsi/dsu absent before install.
- `sh install-dsu-v5.sh` (nohup, log /data/local/tmp/v5-install.log) -> preflight OK (sha256 all OK, boot sha OK, gsid sha OK, free 26,291,863,552 >= need 9,147,846,656); installed system/system_ext/product/vendor/odm; ends "Leave DISARMED"; status installed/disabled, rc=0.
- `gsi_tool enable -s` -> "Live image install successfully enabled.", rc=0. status = installed/enabled/[0] dsu, 6 partitions listed, rc=0.
- /data/gsi/dsu now holds 6 `*.img.0000` (8.0G): system 4,493,123,584 / system_ext 882,819,072 / product 166,801,408 / vendor 916,578,304 / odm 4,169,728 / userdata 2,147,483,648.
- Pre-boot main OS: ro.build.display.id=PLQ110_17.0.0.100(SP01CN01). df /data 17,253,848 KiB free.
