# V3 merge build — merge my_* into system, 5 EROFS images, DSU package

## State
task: v3-merge-build (no external id)
status: done (built + verified; DSU install/arm/reboot NOT run by design)
device: dd89fda1 (sweetin, running v1 port)
tree: /data/DNA/DNA_V3_MERGED (hardlink mirror of DNA_V2_FINAL)
images: /data/DNA/DNA_V3_MERGED/images
pack: /data/DNA/v2_work/pack/dsu
last_verified: 5x fsck.erofs rc=0; all 5 images loop-mounted and read; merged system.img carries my_* content, patched gsid and Starlight fingerprints; `sha256sum -c SHA256SUMS` OK for all 5 images + zip
next_step: (owner approval) `sh /data/DNA/v2_work/pack/dsu/install-dsu-5.sh`, then `gsi_tool enable -s` + reboot

## Results (2026-11-03)

### Tree / merge
- `cp -al DNA_V2_FINAL/system DNA_V3_MERGED/system`, then replaced the 8 empty
  my_* mountpoint dirs with hardlinked donor trees.
- Hardlinks proven: e.g. my_stock/build.prop dev:inode 66322:211243 nlink=2 in
  both trees. `du -sk DNA_V2_FINAL` = 10822836 before and after (byte-identical).
- gsid replaced by `rm` + `cp -a` (new inode 239247, nlink=1):
  a1dfbbd536b97c936344048b45ffa9da8e728f86e7fc249a04b9f505e76a8f48
  V2_FINAL copy still stock 9d6983167c6e9046… .
- my_bigball/my_carrier/my_engineering/my_heytap are empty in V2_FINAL (1 dir
  each, donor images ship empty), so they stay empty mountpoint dirs as in v1.

### Config reconciliation (plan fix)
MERGE_PLAN §4.3 said the config prefixes already match the merged root. They do
not: donor fs_config/contexts are partition-prefixed, so nested files are keyed
`system/system/...` and `/system/system/...`. For a mount-point=/ pack of
DNA_V3_MERGED/system the correct keys are one level shorter. Rebuilt:
- fs_config: strip one leading `system/`, prepend mandatory `/ 0 0 0755`.
- contexts: strip one leading `/system`.
- my_* keys kept (they are already `/my_*` in the merged root).
Result: 11,706 fs entries / 11,711 context entries; reconciliation MISSING
fs=0, ctx=1 (only `/system/bin/[` whose config is correctly regex-escaped).
Extras (49/56) are stale entries for the four empty my_* trees; mkfs ignores.

### Images (mkfs.erofs 1.8.3, -zlz4hc -C 16384)
| image | bytes | fsck |
|---|---|---|
| system.img | 4,614,434,816 | rc=0 |
| system_ext.img | 967,446,528 | rc=0 |
| product.img | 166,801,408 | rc=0 |
| vendor.img | 916,574,208 | rc=0 |
| odm.img | 4,169,728 | rc=0 |
| **total** | **6,669,426,688 (6.21 GiB)** | |

sha256:
- system 751dc76ac1fb999bd55aaaf08b4ade476461d8060df166e0d49a435c7dedf8c0
- system_ext 5998bcc5698b28982d5d8378e60f950766d062ee8162e7ae6df6e1f39eb0bf9c
- product e7d265fc9be063152fe16ff1f284d8e54836c7544bf57544ee162632f9279993
- vendor 4b773f4c900aabcc2ab213436d1736ea33a0dddbf24ca588479168e10f4fb1cc
- odm 594a66803c521231bfcd3afa9a6fb6db811a0e54ab3a2096449781c37130654b

Super fit (v1 extents on /dev/block/sda25): system 5,209,960,448 · system_ext
1,800,081,408 · product 169,353,216 · vendor 1,863,098,368 · odm 26,148,864.
All images fit; product margin 2.55 MB.

### Merged system image verification
- root contains: my_bigball my_carrier my_company my_engineering my_heytap
  my_manifest my_preload my_product my_region my_reserve my_stock (+ system,
  system_ext, product, vendor, odm mountpoint dirs), 11,657 inodes total.
- /system/bin/gsid = a1dfbbd5…, label u:object_r:gsid_exec:s0, 0755 root:shell.
- fingerprints (all five images):
  Redmi/sweetin/sweetin:17/CP2A.260605.016/Starlight-test:user/release-keys
  for ro.{system,system_ext,product,vendor,bootimage,odm,system_dlkm}.build.fingerprint
  and the merged /system/build.prop ro.build.fingerprint.

### Boot
CONFLICT RESOLVED (prompt step 2 vs MERGE_PLAN §5): the live v1 boot
(sha256 6f8d04deea1f496d03a026096e0c13ad5f2633484f8ca29cd4ed0b78e8c961d4) already
has exactly 5 first-stage rows — system, system_ext, product, vendor, odm — and
zero my_* rows. The v2 boot (DNA_V2_FINAL_build/boot.img) is the one with the 8
my_* rows and is intentionally not used. DSU boots with the live boot, so no
boot.img was rebuilt or shipped.

### DSU package
/data/DNA/v2_work/pack/dsu/
- starlight-cos17-v3-5part-dsu.zip 6,669,427,618 B (STORE; verified with
  `unzip -t` → no errors; entries are root-level system.img, system_ext.img,
  product.img, vendor.img, odm.img = the DSU Sideloader Plus `<part>.img` layout)
- system/system_ext/product/vendor/odm.img (hardlinks to the build images)
- install-dsu-5.sh (preflight + gsi_tool install, ends with `gsi_tool disable`)
- README.md, SHA256SUMS, sizes.txt
Not run: install, `gsi_tool enable -s`, reboot.

### Space
- free after build+zip: 15,298,310,144 B (14.25 GiB), df 14,939,756 KiB.
- DSU install need: 6,669,426,688 + 2,147,483,648 (userdata) = 8,816,910,336 B;
  +512 MiB margin = 9,353,780,992 B → fits with ~5.95 GiB spare.
- A full 9,126,805,504 B super.img was NOT built: the numbered steps only ask
  for DSU packaging, and a 9.1 GB super would leave ~6.2 GiB, less than the
  DSU install need. Super can be built after the DSU test (or on the host).
- Live super untouched: lpdump still shows odm, product, system, system_ext,
  vendor, size 9,126,805,504 B.

## Log
- 12:08 read goal.md / MERGE_PLAN.md / FIXES_V3.md; adb root OK.
- 12:09 pulled live + v2 boot; fstab compared (5 rows vs 13).
- 12:10 hardlinked V2_FINAL/system → V3 (0.2 s), folded 8 my_* trees.
- 12:11 gsid replaced (rm+cp), V2 hash rechecked.
- 12:13 mkfs fs_config semantics tested on device: keys are pack-root relative,
  `/` root entry mandatory.
- 12:18 rebuilt merged configs with one-level prefix strip; missing=0.
- 12:20–12:25 packed 5 images (system first, others parallel); all rc=0.
- 12:26 fsck all rc=0; loop-mounted all 5; verified content.
- 12:27–12:29 built DSU zip (zip 3.0, store), verified with unzip -t.
- 12:31 wrote install script/README/hashes; final space + lpdump check.
