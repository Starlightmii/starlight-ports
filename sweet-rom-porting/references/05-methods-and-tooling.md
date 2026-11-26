# 05 - Methods and tooling cookbook (pick the machine, then the recipe)

Tags: [V] public source, [F] first-hand, [U] owner/community, [I] inference. Commands marked **(verify)** have flags that differ between tool versions - run `--help` first.

## A. Linux PC (best for repeatable work, diffs, hashing)
```
sudo apt update
sudo apt install erofs-utils android-sdk-libsparse-utils android-tools-fsutils e2fsprogs zstd lz4 xz-utils unzip zip p7zip-full python3 git
# lpmake/lpunpack/lpdump/mkbootimg/unpack_bootimg/avbtool: the owner's PC already has them. Otherwise take the AOSP otatools package
# (it ships lpmake, lpunpack, simg2img, mkfs.erofs, fsck.erofs) [V: AOSP build/tools/otatools_package].
# payload.bin:  payload-dumper-go (github.com/ssut/payload-dumper-go) or the python payload_dumper
```
Unpack and inspect a reference zip (`ColorOS-17-Sweet-V1.zip`) **read-only**:
```
mkdir -p work/ref && cd work/ref && unzip -q ../../ColorOS-17-Sweet-V1.zip && ls images META-INF bin
zstd -d images/super.img.zst -o super.img            # also cust.img.zst
python3 ../../scripts/fs_probe.py super.img images/
simg2img super.img super.raw.img                     # only if fs_probe says android-sparse
lpdump super.raw.img > ref.lpdump.txt                # geometry + partition list
lpunpack super.raw.img parts/ && python3 ../../scripts/fs_probe.py parts/
python3 ../../scripts/bootimg_info.py images/boot.img --cat fstab        # HOW does his boot mount system?
cat META-INF/com/google/android/updater-script 2>/dev/null | head -80    # how does his installer flash? (or the update-binary notes)
```
Read trees without root (labels are lost - good enough for forensics):
```
debugfs -R "rdump / ../tree/system" parts/system.img          # ext4
fsck.erofs --extract=../tree/system parts/system.img           # EROFS (verify flag spelling)
```
Pack (verify flags; DNA does the same reliably on the phone):
```
# EROFS for old kernels (community report: lz4, not lz4hc, + legacy-compress) [U]
mkfs.erofs -zlz4 -E legacy-compress -T 1230768000 --mount-point=/system \
   --fs-config-file=config/system_fs_config --file-contexts=config/system_file_contexts system.img tree/system
# ext4 with SELinux labels and perms without mounting (android-tools-fsutils) (verify)
mke2fs.android -t ext4 -b 4096 -O ^has_journal -L system -d tree/system system.img <size_in_bytes>
e2fsdroid -e -T 1230768000 -C config/system_fs_config -S config/system_file_contexts -f tree/system -a /system system.img
# super with geometry copied from a booting super
python3 scripts/lp_from_lpdump.py ref.lpdump.txt --images packed/ --output super.img > make_super.sh && sh make_super.sh
python3 scripts/fs_probe.py super.img && lpdump super.img | head -50
```
Robust USB: the owner's `tools/agents/push-chunks.sh` (300 MB chunks, sha256 per chunk, retry) [U]; restart adb (`adb kill-server && adb start-server`) after drops. Keep large artifacts on the big volume; `/tmp` is tmpfs [U].

## B. Termux, no root (phone)
```
termux-setup-storage
sh /sdcard/sweet-rom-porting/scripts/termux_setup.sh      # installs python, zstd, lz4, e2fsprogs(debugfs), android-tools, maybe erofs-utils
python3 /sdcard/sweet-rom-porting/scripts/selftest.py
python3 .../scripts/audit_tree.py --project /sdcard/DNA/COS17 --vendor /sdcard/DNA/BASE/vendor
```
`/data/DNA/...` is root-only; copy or bind the project under `/sdcard/DNA` for non-root audits, or run with `su` (section C). Termux cannot loop-mount or touch block devices. Missing `lpmake`/`mkfs.erofs`? use the DNA app's bundled tools or `proot-distro` Ubuntu (`apt install erofs-utils android-sdk-libsparse-utils`) [I].
`debugfs -R "rdump / dir" image.img` works without root for ext4 [V: e2fsprogs].

## C. Termux/adb + root (read-mostly)
```
su -c "sh /sdcard/sweet-rom-porting/scripts/backup_partitions.sh /sdcard/sweet-backup"
MODE=su sh /sdcard/sweet-rom-porting/scripts/baseline_capture.sh axion        # run inside Termux
MODE=adb sh scripts/baseline_capture.sh axion                                  # from the PC with USB debugging
```
- **Never `dd` into `super`/`boot` from a running Android.** Flash from recovery, or use DSU for tests.
- The owner's `Super-Boot-DTBO-Dump.sh` writes `super` (9 GB) to `/sdcard`; `backup_partitions.sh` is the safer default (critical small partitions; `--super` optional).

## D. DNA Android app + MT Manager (what the owner does, with exact menus from the notes) [U]
- Create project (e.g. `/sdcard/DNA/COS17`), copy `payload.bin`, **Project menu -> Unpack payload.bin** (tick *Automatically unpack extracted IMGs*). Working dir becomes `/data/DNA/<name>`.
- Edit with MT Manager (root): text editor for `build.prop`, `*.rc`, XML; **Properties -> modify permissions + owner/group** (root = 0); long-press APK -> **View** -> `resources.arsc` -> **ARSC Editor** for overlays.
- Pack: **Repack single partition**: ext4 (or EROFS), read/write, size auto, format IMG, br compression step 3, EROFS(f2fs) compress step 8 type lz4hc (**see `04` sec. 6 - lz4hc is the setting a community report blames on old kernels**), "compress ext4 img space" unticked.
- Pack super: **Repack super.img**: type (A-only for sweet; the MTK tutorial used `ab`), format raw (or sparse if the installer wants it), **super size in bytes (9126805504)**, cluster/group name **`qti_dynamic_partitions`**.
- Extensions installed from the English pack by kakashi1v1 (`.zip2`): `my_partition_merge` (merge my_* into system), `patch_vbmeta` (`del_vbmeta`), `patch_selinux`, `boot_patch` (magiskboot unpack/patch/flash), `dtbo_patch`, `objdump` (vendor library dependencies), `Log_Catcher_adb`, `unpack_zstd`, `dex2oat` (MIUI odex) [F: extension scripts read].
- Pitfalls: files added in MT Manager are not in `config/<part>_fs_config`/`_file_contexts` -> run `config_sync.py` from Termux (root) before packing; keep `.bak`/`_debloated` folders out of the packed tree.

## E. DSU Sideloader (safe boot test) [V: VegaBobo/DSU-Sideloader README + XDA article]
Requirements: Android 10+ with dynamic partitions, unlocked bootloader, free userdata (the README says DSU needs **>= 40 % free** space), host ROM with DSU support (stock recommended; custom ROMs "not supported" but often work) [V].
```
adb shell getprop ro.boot.dynamic_partitions            # expect true
adb shell df -h /data                                    # >= 40% free
```
1. Install DSU Sideloader (GitHub release / F-Droid / IzzyOnDroid).
2. Build the DSU package: a ZIP with the partition images at the root named by partition (`system.img`, `system_ext.img`, `product.img`, `vendor.img`, `odm.img` ...). The owner's tutorial zipped *stock vendor + port system/product/system_ext* with MT Manager and booted it [U]. Follow the app's README for the exact accepted layout [?].
3. App -> pick the zip -> set userdata size -> Install -> tap the notification to reboot into the DSU system. One boot attempt; a reboot returns to the host ROM (not sticky) [I - verify in app settings].
4. Logs: DSU boots on **fresh userdata** => adb off until you enable it in the DSU system. For crashes before UI, reboot to the host and read `/sys/fs/pstore/*` and `/proc/last_kmsg` (works only if ramoops is active) [I].
5. Remove: DSU notification -> Discard, or `adb shell gsi_tool wipe` (verify).
**What DSU does and does not tell you**: DSU swaps dynamic partitions only; the **host's boot.img/kernel/ramdisk/fstab stay**. So a DSU result proves glue/userspace/SELinux/HAL status against the host kernel; it does *not* prove your own boot image. Control experiment E1: DSU-install the **reference port's own** vendor+system trio on your host: if it boots, the host can run a SAR ColorOS; if it fails the way yours fails, the failure is host/layout, not your edits [I].

## F. OrangeFox flashing (deliverable)
- Use the **EROFSCompression** build when any partition is EROFS [V].
- Keep a pristine `boot/dtbo/vbmeta` backup; remember OrangeFox may re-patch them after an install (`Patching ... unconditionally` in the log) [I].
- Reading an install log: success = `script succeeded: result was [1.000000]`; `Updater process ended with ERROR: 1` after "1 parse errors" = the Xiaomi.eu-style updater missed `metadata`, `metadata.pb` or `otacert` in META-INF (fixed in the previous attempt by copying them byte-identical from the HOS4 zip) [U].
- adb push of 4 GB over flaky USB: chunk it (section A) or use `adb sideload` (OrangeFox: Advanced -> ADB sideload).

## G. Recommended combination for this owner
PC for hashing/diffing/lpmake, phone (DNA + MT Manager) for editing, Termux+root for audits and baselines, **DSU first, OrangeFox last**.
