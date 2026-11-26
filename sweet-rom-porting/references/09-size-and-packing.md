# 09 - Size budget, filesystems, packing and the flashable zip

Tags: [V] public source, [F] first-hand, [U] owner/community, [I] inference.

## 1. The budget
- `super` = **9,126,805,504 B**; dynamic group `qti_dynamic_partitions` max = **9,122,611,200 B** [V: LineageOS BoardConfig]. **All** logical partitions together must fit the group (including the base vendor, odm, mi_ext, and any `*_dlkm`).
- The owner's donor images (MT Manager sizes, 1024-based): `system` 995.86 M, `system_ext` 891.16 M, `product` 152.87 M, `my_product` 1.43 G, `my_stock` **4.39 G**, `my_region` 6.92 M, `my_manifest` 696 K, four 328 K stubs (`my_bigball`, `my_carrier`, `my_engineering`, `my_heytap`) [F: screenshot]. Sum of the ColorOS partitions = **about 7.8 GiB (8.4 GB)** before the base vendor/odm (+ a GB or more) are added.
- Whether those sizes are EROFS-compressed or already ext4 is not yet known - **`fs_probe.py` first**. If they are EROFS and you must use ext4, expect 1.8-2.5x growth (compression ratio dependent): the donor then **cannot** fit unless `my_stock` is mostly removed.
- The owner's tutorial reported 8.02 GB for system+product+system_ext after porting an MTK OxygenOS and testing with the stock vendor via DSU [U]; their donor was smaller.
- Always compute with the tool, never by eye:
  ```
  python3 scripts/size_budget.py --img vendor=base/vendor.img --img odm=base/odm.img \
          --tree system=/data/DNA/DNA_COS17/system --tree system_ext=.../system_ext --tree product=.../product
  python3 scripts/size_budget.py --fs erofs --erofs-ratio 0.55 --tree system=...      # rough EROFS estimate
  ```
  Aim for >= 150 MiB headroom; ext4 images need no free space for read-only use.

## 2. Trimming ladder (cheapest, safest first)
1. Remove the owner's debloat list from `my_stock/{app,priv-app,del-app}` and `my_product/{app,priv-app,del-app,del-app-pre}` (`debloat_plan.py`, reversible `_debloated/`). **Delete `_debloated/` before packing** or it ships.
2. Delete whole low-value folders in `my_stock` (China-only stores, wallets, game center, themes, cloud...). `my_stock` is preinstalled apps: removing it entirely is possible but removes apps users expect (Camera, Gallery, Clock?) - those live in `my_product`/`system` on most builds: check where `Camera`, `Gallery`, `Clock`, `Phone` live with `find . -maxdepth 4 -iname "Camera*"`.
3. Remove extra VNDK APEXes once v30 is verified (~125 MiB) and unused Mainline APEXes only if the reference port does.
4. Languages/fonts/ringtones/wallpapers/live-wallpaper APKs and `oplus` theme packs.
5. Re-pack EROFS (if the kernel allows) instead of ext4.
6. Last resort, risky [U]: use the 1 GiB `cust` partition for overflow via bind mounts/symlinks. It is a separate non-dynamic partition mounted at `/cust`; moving system apps there needs init/sepolicy work and breaks OTA-like flashing assumptions.
Do not strip `*.odex/*.vdex/*.art` (dexopt) to save space unless you accept slow first boot.

## 3. ext4 vs EROFS
| | ext4 | EROFS |
|---|---|---|
| mounts on sweet recovery/kernel | always | only if kernel+recovery have EROFS (OrangeFox `-EROFSCompression`) [V] |
| size | ~2x bigger | small |
| edit after pack | resize2fs, mount rw | rebuild only |
| risk | none | kernel mismatch -> first-stage mount failure -> fastboot; lz4hc reported to fail on an old kernel, `lz4` + `-E legacy-compress` booted [U: t.me/s/tbyool/520] |
Pack ext4 images **without a journal, 4096 block size, 0 reserved blocks**; pack minimal-size images then `e2fsck -fy` + `resize2fs -M` if you need to squeeze (verify with `fs_probe.py` and a mount test in recovery). DNA's dialog: ext4, Read/Write (`rw`) as in the notes - the image is still mounted `ro` by fstab [U].

## 4. Labels and permissions before packing (R5)
```
python3 scripts/config_sync.py --tree DNA/system --part system --fs-config DNA/config/system_fs_config --contexts DNA/config/system_file_contexts --prune
python3 scripts/config_sync.py ... --apply          # review labels for APEX/HAL/rc first; defaults are system_file
```
Repeat for `system_ext`, `product`, and every non-merged `my_*`. Remove `*.bak`, `_debloated/`, and editor swap files from the trees (the tool prints them as "missing" entries - delete the files instead).

## 5. Building `super`
1. Take geometry from the **reference port's** super: `lpdump super.raw.img > ref.lpdump.txt` (metadata size/slots, group name+max, partition attributes) [owner's HOS4 super: v10.0, 2 slots, group `qti_dynamic_partitions`].
2. Put your packed images in one folder named exactly by partition: `system.img system_ext.img product.img vendor.img odm.img ...` (base vendor/odm/mi_ext come from the base/reference unpack).
3. `python3 scripts/lp_from_lpdump.py ref.lpdump.txt --images packed/ --output super.img > make_super.sh && sh make_super.sh` (add `--sparse` only if the installer expects sparse; the reference ships `super.img.zst`, check whether the decompressed file is sparse with `fs_probe.py`).
4. Verify: `lpdump super.img` lists every partition; compare group max; `size_budget.py`; compare `sha256` of each unpacked partition (`lpunpack`) with the source images; **all 9 partitions byte-identical** was the standard of the previous handoff [U].
5. The previous agent's Option A used `lpmake` with HOS4's geometry; all partitions matched byte-for-byte and mounted in recovery - a correct super does not prove a bootable system.

## 6. The flashable zip
Preferred: **clone the reference port's installer** (his `META-INF/` and `bin/`) and replace only `images/*`. The owner's HOS4 experience: an installer without `metadata`, `metadata.pb`, `otacert` aborts with `1 parse errors / Updater process ended with ERROR: 1`; byte-identical copies of those files fixed it [U].
- Layout to mirror (from the reference zip): `META-INF/com/google/android/{update-binary,updater-script?}`, `bin/`, `images/{boot.img, cust.img.zst, dtbo.img, super.img.zst, vbmeta.img, vbmeta_system.img}` [U]. Compress `super.img` with `zstd -19 -T0` (the updater decompresses `.zst`); store the zip with `zip -0` (already compressed) so building does not take hours; >4 GiB needs zip64 (`zip` does it automatically).
- Read how his updater flashes: if it uses `dd` to `/dev/block/bootdevice/by-name/super`, sparse or raw matters; if it uses `lpflash`/`snapshotctl`, geometry matters more.
- **Boot image**: copy the reference `boot.img` bit-exact for the first run; pad if the installer uses plain `dd` (`truncate -s 134217728`); optionally the debug-cmdline variant from `bootimg_info.py` for the very first test.
- **vbmeta**: take his `vbmeta.img` and `vbmeta_system.img`, or flags-3 vbmeta (`avbtool make_vbmeta_image --flags 3 ...`) [I].
- Hash everything; put `sha256sum` output next to the zip; keep the previous known-good zip.
- Test plan: (1) DSU the system trio on the host, (2) flash the zip in OrangeFox with the debug boot, (3) if it fails, read pstore and `recovery.log`, (4) change one thing.

## 7. Before every flash (checklist)
- [ ] backup done and copied off the phone (`backup_partitions.sh`)
- [ ] battery > 60 %, USB stable (chunked push or sideload)
- [ ] `audit_tree.py` 0 FAIL, `size_budget.py` fits, `config_sync.py` clean
- [ ] `fs_probe.py` on every image, `lpdump super.img` correct, hashes recorded
- [ ] boot image = reference (or debug variant), vbmeta = reference/flags 3
- [ ] OrangeFox build matches filesystem (EROFSCompression if EROFS)
- [ ] owner confirmed the plan in one sentence; rollback = reference zip / previous zip
