# V4 pack + DSU boot

## State
task: v4-pack-dsu-boot
status: in_progress
last_verified: device dd89fda1 adb root; /data free 12G; V3 DSU installed+disabled; DNA_V4_MERGED absent
next_step: move DNA_DNA_WORKING_COS_17_SEP + BASE_MIXM to host Data Storage backup

## Log
- 2026-11-04 start; read goal.md V4 map + v3 merge log.
- 08:33 pulled BASE_MIXM/vendor.img (1496313856 B, sha 5d3e175c..., matched) -> host backup/BASE_MIXM/, source removed.
- 08:48 streamed SEP tree via adb exec-out tar -> SEP.tar 9612996608 B rc=0; extracted.
- 08:50 verified 15677 files sha256 (LC_ALL=C sort diff MATCH), 690 symlinks MATCH, modes MATCH (chmod boot.img 660, boot/header 666); source removed.
- last_verified: /data free 22G (df 23211344 KiB).
- 09:11 first pack run: system failed rc=1 "failed to find system/adb_keys"; root cause mount-point must be `/` (config keys root-relative). Other 4 built.
- 09:16 system rebuilt with --mount-point=/ rc=0 4493127680 B, 11641 inodes.
- 09:17-09:20 verified: fsck all rc=0; sizes 4096-aligned; gsid sha a1dfbbd5 + label gsid_exec; screenhole 507 at /my_product/build.prop; dms rc+binary labels correct; AssistantScreen APK; product /etc/build.prop; odm manifest; about/cts in vendor.
- sha: system e06a864f..., system_ext bf85e4ba..., product 8b4a6583..., vendor 3ced24ea..., odm 54ab1ed2...
- 09:19 created /data/DNA/v2_work/pack/dsu-v4 (hardlinks to images) + install-dsu-v4.sh.
- 09:21 gsi_tool wipe V3 DSU (rc=1 but status normal; freed 8.2G). free 24G.
- 09:22 V4 install OK all 5 parts, userdata 2G; gsi_tool enable -s -> enabled. free 16G.
- pre-reboot display.id=PLQ110_17.0.0.100(SP01CN01), gsid.image_running empty.
next_step: adb reboot; wait; verify gsid.image_running=1 + boot_completed
