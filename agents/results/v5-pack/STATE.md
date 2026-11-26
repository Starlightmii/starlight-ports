# STATE — v5-pack

## State
task: v5-pack
status: done
last_verified: 5x fsck.erofs rc=0; 5x loop mount rc=0; key content checks all
  passed; `sha256sum -c SHA256SUMS` OK (5/5); package images nlink=2 to build
  images; final df /data = 25,677,160 KiB free
next_step: only with approval — `gsi_tool wipe` (drops disabled v3 DSU), then
  `sh /data/DNA/v2_work/pack/dsu-v5/install-dsu-v5.sh`; arm/boot separate.

## Artifacts
- images: /data/DNA/DNA_V5_MERGED/images/{system,system_ext,product,vendor,odm}.img + SHA256SUMS.images
- package: /data/DNA/v2_work/pack/dsu-v5/ (5 hardlink images, install-dsu-v5.sh, README.md, SHA256SUMS, sizes.txt)
- stray backup: /data/DNA/DNA_V5_MERGED/stray-system-system_ext-20261104/ (3 files, moved not deleted)
- log: roms/coloros/logs/2026-11-04-v5-pack.md

## Log
- 17:46 data/dna build; system failed on stray system_ext subtree
- 17:48 moved stray to backup; system rebuilt rc=0
- 17:51 all 5 build rc=0; fsck rc=0
- 17:52-17:55 verify content, hashes, package; gsi_tool status read-only
