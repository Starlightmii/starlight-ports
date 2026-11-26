# V8 super images — zstd compression (final recovery ZIP prep)

## State
task: 2026-11-05-v8-super-compress
status: done
last_verified: 2026-11-05 17:03 —
  5 raw images hashed on device before AND after: `diff` empty (RAW_UNCHANGED);
  5 per-image `zstd -t` pass and `zstd -dc | sha256sum` equals raw sha256;
  `super.img` built with lpmake (9,126,805,504 B, raw full image) and each of
  the 5 partition extents byte-identical to its raw image (sha256 match);
  `super.img.zst` `zstd -t` pass and decompressed sha256 = raw super sha256;
  device `sha256sum -c SHA256SUMS.zst` -> all OK.
device: dd89fda1, uid=0, main OS, `sys.boot_completed=1`, uptime 5:31 (no reboot).
  No flash, no gsi_tool, no raw image write.
next_step: none. Optional: after final ZIP is assembled, prune
  `images/compressed/*.zst` if device space is needed (device is at 99%).

## Outputs (on device)

`/data/DNA/DNA_V8_MERGED/images/compressed/`

| file | zst bytes | zst sha256 |
|---|---|---|
| system.img.zst | 3,609,673,870 | f9572e8cb79a5c84f757d30ed4b9768051ec228d380a07f1c6ae2f02577fa831 |
| system_ext.img.zst | 662,432,847 | a2508c38135a62031e718aa7912b016de828856815dd4d308944722c5c5bfa13 |
| product.img.zst | 135,124,122 | 53c67f7320c0b10d8d527535b8686f523a5769360ce2b414f762a7e2e57ba960 |
| vendor.img.zst | 689,833,428 | b3285cdc6c8f1f30ab34cf2a31e5bc614b54d5e2045521c5b8c288a30caa0308 |
| odm.img.zst | 2,930,728 | fafa51089d1226d467120d749e155e881e52f894833f9ef5103e2f60f3ae6dcd |
| **super.img.zst** | **5,100,022,629** | **3fffad3d7d63842006ad9402b88a492900e863563e7ec23d37581965e50828ce** |
| SHA256SUMS.zst | 487 | (checksum list) |

Per-image zst total: 5,099,994,995 B (4.75 GiB).  super zst is only
27,634 B larger because the 2.66 GB of lpmake padding/zero-fill inside the
super compresses to almost nothing.

## Raw vs zst (level 19, `zstd -T0 -19`, host zstd 1.5.7)

| image | raw bytes | raw sha256 | zst bytes | ratio |
|---|---|---|---|---|
| system.img | 4,493,127,680 | 5906fc0c9b7280f5c08be31c54f43d8eff5ed510fb82e54810c6ab3674c81ec1 | 3,609,673,870 | 80.34% |
| system_ext.img | 882,819,072 | 002bc268b2557a7cf212b2c009d1ef24f1061e595cc12d9356b7fe72e34ef0de | 662,432,847 | 75.04% |
| product.img | 166,801,408 | 4bb23eabdf1fd9c206de7ced115f63005b6110e3fae0f67186594d0e27e08eee | 135,124,122 | 81.01% |
| vendor.img | 916,578,304 | b502adc249726485cb7f48af2ce51535cf090c22ca491c343710556721d6b85a | 689,833,428 | 75.26% |
| odm.img | 4,169,728 | b7f10f324f672576ca8d07d524ec153c13fdb5125c2f2a0ce30df1348df4f1a6 | 2,930,728 | 70.29% |
| **total** | **6,463,496,192** | | **5,099,994,995** | **78.9%** |

Ratios are close to 1 because the EROFS images are already lz4hc-compressed;
the gain comes mostly from EROFS metadata/padding. Level 19 chosen for best
ratio; `-T0` used 12 cores.

### Combined super

| item | bytes | sha256 |
|---|---|---|
| super.img (raw, built) | 9,126,805,504 | 79775c427460428b43c54733da6612dfbf79caa2036667c053dfd6d77a197124 |
| super.img.zst | 5,100,022,629 | 3fffad3d7d63842006ad9402b88a492900e863563e7ec23d37581965e50828ce |

`super.img` is a **raw (non-sparse) full-device image**, not an Android sparse
file, because the recovery installer dd's the decompressed file to the `super`
block device. It decompresses to exactly 9,126,805,504 B.

## How super.img was built

`lpmake` (host, Android tools) with the live V8/v1 geometry read from the
device's super (5 partitions, group `qti_dynamic_partitions`, metadata 10.0,
2 slots, 64 KiB metadata, 1 MiB alignment). Attributes `none` match the live
metadata exactly. `--force-full-image` writes the full 9.1 GB raw file; then the
5 images were `dd conv=notrunc` into their extents.

```
lpmake --device-size=9126805504 --metadata-size=65536 --metadata-slots=2 \
  --block-size=4096 --alignment=1048576 \
  --group=qti_dynamic_partitions:9126805504 \
  --partition=odm:none:26148864:qti_dynamic_partitions \
  --partition=product:none:169353216:qti_dynamic_partitions \
  --partition=system:none:5209960448:qti_dynamic_partitions \
  --partition=system_ext:none:1800081408:qti_dynamic_partitions \
  --partition=vendor:none:1863098368:qti_dynamic_partitions \
  --force-full-image --output=super.img

dd if=odm.img        of=super.img bs=1M seek=1    conv=notrunc
dd if=product.img    of=super.img bs=1M seek=26   conv=notrunc
dd if=system.img     of=super.img bs=1M seek=188  conv=notrunc
dd if=system_ext.img of=super.img bs=1M seek=5157 conv=notrunc
dd if=vendor.img     of=super.img bs=1M seek=6874 conv=notrunc
```

`lpdump super.img` is byte-for-byte identical to `lpdump /dev/block/by-name/super`
on the device except for the extra `Slot 0:` label line that file-mode prints
(`LAYOUT_IDENTICAL_TO_LIVE`). Extents:

```
super: 2048 .. 53120: odm (51072 sectors)
super: 53248 .. 384016: product (330768 sectors)
super: 385024 .. 10560728: system (10175704 sectors)
super: 10561536 .. 14077320: system_ext (3515784 sectors)
super: 14077952 .. 17716816: vendor (3638864 sectors)
```

Partition-content check (dd extent from super -> sha256):

```
odm        b7f10f32…4f1a6  (match)
product    4bb23eab…e08eee (match)
system     5906fc0c…4c81ec1 (match)
system_ext 002bc268…4ef0de  (match)
vendor     b502adc2…d6b85a  (match)
```

## Verification log

```
# per-image
zstd -t system.img.zst      -> 4493127680 bytes
zstd -dc system.img.zst | sha256sum -> 5906fc0c…  (raw)
system_ext -> 002bc268…  product -> 4bb23eab…  vendor -> b502adc2…  odm -> b7f10f32…
# super
zstd -t super.img.zst       -> 9126805504 bytes
zstd -dc super.img.zst | sha256sum -> 79775c42…  (raw super)
# on device
sha256sum -c SHA256SUMS.zst -> 6x OK
# super metadata slots (both copies written by lpmake -F)
lpdump -s 0 super.img -> OK
lpdump -s 1 super.img -> OK (same 5 partitions, group qti_dynamic_partitions)
```

## Raw images untouched

Device hashes before compression and after all pushes are identical
(`diff` empty, `RAW_UNCHANGED`). No raw `.img` was written, moved, or deleted.

```
5906fc0c…4c81ec1  system.img
002bc268…4ef0de   system_ext.img
4bb23eab…e08eee   product.img
b502adc2…d6b85a   vendor.img
b7f10f32…4f1a6    odm.img
```

## Staging / space

Host `/tmp` (9.5 G) and `/` (3.3 G free) cannot hold raws + 9.1 G super + zst,
so `/tmp/opencode/v8super` is a symlink to
`/run/media/starlight/Data Storage/opencode-v8super` (NTFS, 32 G free).
It currently keeps: 5 raw pulls, 5 per-image zst, `super.img`, `super.img.zst`.

Device `/data` free:
- before: 11,178,080 KiB
- after 5 image zst: 6,188,400 KiB
- after super.img.zst + SHA256SUMS: **1,202,556 KiB (~1.15 GiB), 99% used**

## Notes / risks

- Device is at 99% `/data` usage after this task. Nothing was deleted; the
  6.46 GB of raw images are intact. If more space is needed, the raw images
  must stay; consider pruning the `.zst` copies only after the ZIP is built.
- The combined `super.img.zst` is the artifact the recovery installer needs
  (dd-friendly raw super). The per-image `.zst` files are kept as the
  per-partition alternative / fallback.
- No reboot, no fastboot, no flash, no `gsi_tool` invocation in this task.
