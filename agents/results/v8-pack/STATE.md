# V8 pack — state

## State
task: v8-pack
status: done — 5 images built + verified 50/50, DSU package assembled.
  NOT installed, NOT armed, NOT booted, no reboot, no gsi_tool mutation.
device: dd89fda1 (sweetin HW, MAIN OS ColorOS17 PLQ110 identity, root adb, no su)
output: /data/DNA/DNA_V8_MERGED/images
pack: /data/DNA/v2_work/pack/dsu-v8
last_verified: 2026-11-05 10:53 —
  mkfs rc=0 x5 (build 10:47:12 -> ALL_DONE 10:51:29);
  fsck.erofs rc=0 x5; loop mount rc=0 x5; verify_v8_images.sh pass=50 fail=0;
  sha256sum -c OK x5 in package; package nlink=2; no leftover mounts;
  gsi_tool status installed/disabled; /data free 10,851,580 KiB (10.35 GiB) at
  final check (10,866,896 KiB at pack time).
next_step: none. Install/arm/boot need separate approval + `gsi_tool wipe`
  of the old v3 DSU first.

## Images (bytes / sha256)
- system.img    4,493,127,680  5906fc0c9b7280f5c08be31c54f43d8eff5ed510fb82e54810c6ab3674c81ec1
- system_ext.img  882,819,072  002bc268b2557a7cf212b2c009d1ef24f1061e595cc12d9356b7fe72e34ef0de
- product.img     166,801,408  4bb23eabdf1fd9c206de7ced115f63005b6110e3fae0f67186594d0e27e08eee
- vendor.img      916,578,304  b502adc249726485cb7f48af2ce51535cf090c22ca491c343710556721d6b85a
- odm.img           4,169,728  b7f10f324f672576ca8d07d524ec153c13fdb5125c2f2a0ce30df1348df4f1a6

## Log
- preflight: sources/configs/hashes OK; V8 tree edits in place (CN_VERSION line 9,
  navbar line 262).
- build_v8_images.sh pushed + run (nohup), all rc=0.
- verify_v8_images.sh (v7 + 3 V8 checks) -> pass=50 fail=0.
- package: hardlinks, installer `sh -n` OK, README/sizes/SHA256SUMS written.
- log: roms/coloros/logs/2026-11-04-v8-pack.md
