# 07 - Forensics and comparison: firmware, other developers' ports, and your own tree

Purpose: the owner has many sources (stock MIUI firmware, HOS4, Axion, another developer's ColorOS-17 sweet port, the Find X9 Ultra donor). A port succeeds
when you find the **small set of differences** between something that boots and something that does not. This file says what to collect, how, and how to read it.

## 1. Source types and how to open them (read-only)
| source | typical contents | how to inspect |
|---|---|---|
| OPLUS donor `payload.bin` | A/B OTA payload: `system, system_ext, product, my_*, odm, vendor, *_dlkm, boot...` | DNA "Unpack payload.bin" or `payload-dumper-go` |
| Xiaomi recovery zip (`miui_*.zip`) | `payload.bin` **or** `*.new.dat.br` + `*.transfer.list` (+ `dynamic_partitions_op_list`, `firmware-update/`) | `unzip -l`; for dat: `brotli -d x.new.dat.br` then `sdat2img.py` (verify tool) |
| Xiaomi fastboot `.tgz` | `images/{super.img (often sparse), boot, dtbo, vbmeta*, cust, firmware...}`, flash scripts | `tar -tzf`; `simg2img`; `lpdump`; `lpunpack` |
| HOS4 zip (Xiaomi.eu updater) | installer `update-binary` (binary), `metadata`, `metadata.pb`, `otacert`, images/payload | **list only**; never flash; copy installer bytes exactly [U: handoff] |
| Reference port `ColorOS-17-Sweet-V1.zip` | `bin/`, `META-INF/`, `images/{boot.img, cust.img.zst, dtbo.img, super.img.zst, vbmeta.img, vbmeta_system.img}` [U] | see recipe below |
| Axion zip | `.new.dat(.br)` style: the `updater-script` is plain text | `unzip -p axion.zip META-INF/com/google/android/updater-script` - tells you exactly which partitions it writes (does it ship its own vendor?) |
| Live phone | everything | `scripts/baseline_capture.sh` |

Recipe for the reference port (all read-only copies in a scratch dir; hash first):
```
sha256sum ColorOS-17-Sweet-V1.zip | tee -a PORT_STATE.hashes
mkdir -p ref && cd ref && unzip -q ../ColorOS-17-Sweet-V1.zip
zstd -d images/super.img.zst -o super.img ; zstd -d images/cust.img.zst -o cust.img
python3 ../scripts/fs_probe.py super.img cust.img images/            # sparse? raw? ext4/erofs?
simg2img super.img super.raw.img 2>/dev/null || cp super.img super.raw.img
lpdump super.raw.img | tee ref.lpdump.txt                               # geometry + names + sizes (group max, slots)
lpunpack super.raw.img parts/ && python3 ../scripts/fs_probe.py parts/
python3 ../scripts/bootimg_info.py images/boot.img --ls | head -80      # ramdisk contents
python3 ../scripts/bootimg_info.py images/boot.img --cat fstab          # how system/vendor/odm/my_* are mounted
python3 ../scripts/bootimg_info.py images/boot.img                      # cmdline, header, AVB footer
python3 ../scripts/bootimg_info.py images/vbmeta.img 2>/dev/null || python3 ../scripts/fs_probe.py images/vbmeta.img images/vbmeta_system.img
find META-INF bin -maxdepth 3 -type f | head -50                        # installer logic: which tool flashes super?
```
What to extract into your notes: (1) fstab `system` mount point and flags; (2) whether `my_*` are partitions or inside system; (3) filesystem types; (4) cmdline tokens; (5) kernel string and config (`strings kernel | grep "Linux version"`); (6) which partitions its `super` holds and their sizes vs the group max; (7) how the installer flashes `super` (dd? lpflash? sparse?) and whether `cust` is flashed.

## 2. Facts bundle -> matrix (the "compare everything" workflow)
```
python3 scripts/facts_bundle.py --label stock-india  --baseline baseline-stock-...   --out stock.json     # booted phone
python3 scripts/facts_bundle.py --label hos4         --baseline baseline-hos4-...    --out hos4.json
python3 scripts/facts_bundle.py --label axion        --baseline baseline-axion-...   --out axion.json
python3 scripts/facts_bundle.py --label reference    --tree work/ref/tree            --out reference.json   # extracted trees
python3 scripts/facts_bundle.py --label ours         --tree /data/DNA/DNA_COS17      --out ours.json
python3 scripts/facts_matrix.py stock.json hos4.json axion.json reference.json ours.json > matrix.md
```
Rows marked `*` differ between sources. Read them in this order: `layout`, `mounts./` and `fstab_logical_lines`, `cmdline_init_tokens`, `kernel_features.EROFS_FS`,
`plat_sepolicy_vers`, `sepolicy_mapping`, `apex` (VNDK/Wi-Fi), `vendor_target_level`, `props.ro.product.first_api_level`, `props.ro.vndk.version`, `props.ro.apex.updatable`,
`has_hwservicemanager`, `services.critical`, `sizes.*`.

## 3. Targeted diffs between two trees
```
python3 scripts/compare_trees.py --a ref/tree/system --b ours/system --what props --ignore 'oplus|oppo'      # keep noise down
python3 scripts/compare_trees.py --a ref/tree/system --b ours/system --what files --glob 'system/etc/selinux/*'
python3 scripts/compare_trees.py --a ref/tree/system --b ours/system --what apex
python3 scripts/compare_trees.py --a ref/tree --b ours --what rc            # init services; * = critical
python3 scripts/compare_trees.py --a ref/tree/vendor --b base/vendor --what vintf
```
Interpretation rules:
- "only in reference" under `etc/selinux`, `apex`, `etc/vintf`, `etc/init`, `lib*/` = **candidate glue you are missing**.
- "only in ours" under `etc/init` with `vendor.oplus` = **donor services that should be disabled**.
- Props that differ but the reference does not set (e.g. donor `first_api_level`) = remove.
- Do not copy files wholesale from the reference: copy the smallest piece that explains the difference, and log it (`PORT_STATE.md`). His ROM is someone else's work - keep credits and license in mind; copying *his* system partition defeats the owner's goal of a port of the Find X9 Ultra build.

## 4. Firmware comparison (stock vs HOS4 vs reference README)
- Collect from each: `getprop ro.build.fingerprint`, `ro.vendor.build.fingerprint`, `ro.vendor.build.version.sdk`, `ro.vndk.version`, `ro.board.first_api_level`, `ro.bootimage.build.fingerprint`, bootloader/baseband (`getprop gsm.version.baseband`, `ro.boot.bootloader`).
- The reference port's README/Telegram post usually names the firmware it expects. If unknown: ask the owner to quote it; do not guess between INXM 14.0.1.0 and MIXM 14.0.9.0 [HOS4 = 14.0.9.0 MIXM per its OTA metadata; LineageOS wiki: Global 14.0.9.0, India 14.0.1.0].
- Flash firmware only through the recovery-flashable fw zip route (xiaomi-flashable-firmware-creator) and only when needed; one variable at a time.

## 5. When something conflicts
- Evidence ranking: (1) logs from the failing boot, (2) behaviour of a known-good ROM on the same phone, (3) static audit results, (4) tutorial claims, (5) intuition. Record the rank next to every conclusion.
- If a tutorial value disagrees with the base vendor's own file, the vendor's file wins (e.g. `plat_sepolicy_vers`, `ro.vndk.version`).
