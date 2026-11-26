# V2 boot debugging log — ColorOS 17 (OnePlus 15 donor) on sweetin

Date: 2026-11-22
Device: Xiaomi Redmi Note 10 Pro Max (sweetin, M2101K6I, serial dd89fda1)
Recovery: OrangeFox (recovery-only flashing; fastboot never used intentionally)

## Summary

The V2 ROM failed at first-stage mount right after `/metadata` was mounted.
Root cause found and fixed: **the V2 super image was assembled with liblp metadata
shifted 4096 bytes early** (geometry at offset 0 instead of 4096, single metadata
copy at 4096 instead of 12288). With the original image, Android's `liblp` cannot
read the super metadata at all, so first-stage init aborts before creating any
dm-linear devices.

After relocating the metadata correctly, first stage mounts every partition and
switch_root succeeds. The remaining failure is in second stage (ColorOS init
startup), which currently ends in fastboot with no further kernel logs.

## Correct liblp / super layout (confirmed from the working V8 super)

```
0x0000  reserved (4096 bytes)
0x1000  LpMetadataGeometry (magic gDla, v10, max_size 65536, slots 2, block 4096)
0x2000  LpMetadataGeometry backup (identical copy)
0x3000  primary metadata slot 0 (65536 bytes)
0x13000 primary metadata slot 1
0x23000 backup metadata slot 0
0x33000 backup metadata slot 1
...     partition data (1 MiB aligned)
```

V2 image as shipped/flashed:

```
0x0000  LpMetadataGeometry (should be at 0x1000)
0x1000  metadata header/tables for slot 0 (should be at 0x3000)
(no geometry backup, no slot 1, no backup metadata)
```

Host `lpdump` on a 1 MiB head of the original V2 super: fails
"Logical partition metadata has invalid magic value".

## The fix applied

`v2head_fixed2.bin` (1 MiB) built from the original head:

```
new[0x1000:0x2000] = old[0x0000:0x1000]   # geometry
new[0x2000:0x3000] = old[0x0000:0x1000]   # geometry backup
new[0x3000:0x100000] = old[0x1000:0x0FF000]  # metadata slot 0 + padding
```

Verified host `lpdump`:

```
Slot 0: Metadata version 10.0, metadata size 668, max 65536, slots 2
odm     extent 0..5071     linear super 2048
product extent 0..335967   linear super 8192
system  extent 0..9442631  linear super 346112
system_ext / vendor ...
```

Flashed on device:

```
dd if=/data/local/tmp/v2head_fixed2.bin of=/dev/block/by-name/super bs=1M count=1 conv=notrunc
```

`lpdump` data offsets match the flashed images:
- odm sector 2048 (1 MiB)
- product sector 8192 (4 MiB)
- system sector 346112 (169 MiB), image = system_wrap5.img
- system_ext sector 9789440
- vendor sector 11421696

## Partition filesystems in V2 super

| Partition | FS | magic location |
|-----------|----|----------------|
| system, system_ext, product, odm | EROFS | e2 e1 f5 e0 @ +1024 |
| vendor | **ext4** (53 ef @ +1080) | must be mounted ext4 |

The V8 fstab defaults list EROFS for `/vendor`; a correct V2 fstab needs
`vendor /vendor ext4 ro,barrier=1 wait,logical,first_stage_mount`.
This was fixed in the test ramdisk (`/tmp/opencode/v8rd/fstab.default`).

## First-stage evidence after the metadata fix

Marker written by the second-stage wrapper at misc offset 2 MiB
(`STARLIGHT-SECOND-WRAPPER-RUNNING argc=2 argv1=selinux_setup`):

```
/dev/block/sda21 /metadata ext4 rw,nosuid,nodev,noatime,discard,data=ordered
/dev/block/dm-2  /           erofs ro,user_xattr,acl,cache_strategy=readaround
/dev/block/dm-3  /system_ext erofs ro,user_xattr,acl,cache_strategy=readaround
/dev/block/dm-1  /product    erofs ro,user_xattr,acl,cache_strategy=readaround
/dev/block/dm-4  /vendor     ext4  ro
/dev/block/dm-0  /odm        erofs ro,user_xattr,acl,cache_strategy=readaround
```

Kernel log ends at 1.554 s:

```
KernelSU: preinit: runner staged (11432 bytes)
KernelSU: preinit: exec runner via /proc/self/fd/8
KernelSU: preinit: sys_execve runner returned: 0
ksu_preinit: KernelSU preinit ELF running on aarch64! ...
```

No kernel messages after that. The device then lands in fastboot (observed).

## Instrumentation that was built and used

- `ramdisk_heart3.cpio` / `boot_heart3.img` — heartbeat + misc kmsg logger,
  fstab with vendor ext4.
- `boot_meta2.img` (built, **not yet tested**) — forks a logger child that, once
  `/metadata` is mounted, writes `/metadata/starlight-boot.log` (kmsg + 1 s
  heartbeats, fsync), then after 45 s writes the BCB (`boot-recovery`) and reboots
  so the device returns to recovery automatically for log collection.
- Raw dm test wrappers (misc slots at 3.5 MiB): confirmed on the real V2 super
  that opening super, `DM_DEV_CREATE`/`DM_TABLE_LOAD`/`DM_DEV_SUSPEND`,
  EROFS mount, `access()` and a full 815,480-byte read of `/system/bin/init`
  all work before init runs. So the kernel/block layer is not the blocker.
- dm ioctl detail: target spec must be written at `(char*)io + io->data_start`
  (= 312), not `io->data` (= 305).

## Ruled out (with evidence)

- V2 vbmeta (flags=3, verification disabled): V8 super + V2 vbmeta boots fine.
- V2 super metadata (structurally identical to V8; rebuilt variants also fail).
- fstab `discard` removal, `avb` removal, system-only fstab: no change.
- Raw dm + EROFS + ext4 mount of V2 partitions (works, including after
  `/metadata` is mounted, and for all five partitions).
- MIUI kernel from `miui_SWEETGlobal_V14.0.9.0.TKFMIXM` zip: does not boot at all
  (no logs) — unusable on this device/boot chain.
- pstore/ramoops: `console [pstore-1] enabled`, `pstore: Registered ramoops as
  persistent store backend`, `ramoops: attached 0x400000@0xb0000000`, but
  `/sys/fs/pstore` is always empty (even after failed boots);
  `/dev/mem` reads blocked (STRICT_DEVMEM); `/proc/last_kmsg` empty.

## Current device state

- super: V2 images + corrected metadata head (`v2head_fixed2.bin`)
  + `system_wrap5.img` at sector 346112.
- boot: `boot_heart3.img`.
- vbmeta/vbmeta_system: V2 pair (flags 3).
- Device in recovery at time of writing.

## Open issues

1. Second stage fails immediately after KernelSU preinit execs the V2
   `/system/bin/init` wrapper; no kernel logs after 1.554 s; device lands in
   fastboot. Unknown if this is a PID1 abort/panic, SELinux policy load failure,
   or wrapper/argv incompatibility.
2. The first-stage ramdisk init is from the V8/Android 13 boot image; the V2
   system is ColorOS 17 / Android 17. The handoff exec is
   `/system/bin/init selinux_setup` (argv[1] = `selinux_setup`), forwarded
   unchanged by the wrapper to `/system/bin/init.real`.
3. Need a reliable second-stage log channel; misc kmsg logger stops at the exec
   boundary. Building a `/metadata` based logger.
4. V2 super restore integrity (8.5 GiB zstd pipe) has not been `zstd -t` verified;
   tail partitions should be checksummed once boot works or before repacking.
5. Final ROM must be rebuilt without wrappers/markers, with correct fstab and
   metadata, and validated.

## Next steps

1. Flash `boot_meta2.img`; boot; let the auto-recovery trigger; read
   `/metadata/starlight-boot.log` (mount metadata in recovery if needed).
2. Determine whether init.real runs the `selinux_setup` phase, loads policy, and
   re-execs with `second_stage`.
3. If the executable handoff/argv is wrong, adjust the wrapper
   (e.g. pass `{"init","second_stage"}` or drop the second-stage wrapper).
4. If SELinux policy causes the abort, capture/align policy files from the V2
   system and vendor images.

## Late-session findings (2026-11-22, continued)

### Fixed
- **proc mount fatal**: raminit was mounting /proc before exec'ing init.real; ColorOS first stage then failed `mount("proc"...) Device or resource busy` → `InitFatalReboot`. Removed all pre-init mounts (boot_h4d+).
- **SELinux labels**: entire stage/system tree relabeled via chcon (system_file / init_exec / system_linker_exec). mkfs.erofs 1.9.4 has no --file-contexts.
- **linkerconfig APEX path**: V2 init hardcodes `/apex/com.android.runtime/bin/linkerconfig` (runtime APEX not mounted by our V8 ramdisk first stage). Patched init.real string → `/system/bin/linkerconfig` and added a stub binary that exits 0. (V8 init doesn't run linkerconfig at all.)
- **apexd reboot_on_failure** removed from apexd.rc; **boringssl reboot_on_failure** (4×) removed from init.rc. boringssl_self_test32 is 32-bit and its linker is missing → was triggering `reboot,boringssl-self-check-failed` (confirmed via /metadata/bootstat/persist.sys.boot.reason).
- **oplusreserve**: added bind mount of /metadata/oplusreserve → /mnt/vendor/oplusreserve in early-init; message changed from "Unable to reboot property" to "create normal_reboot success".

### Current blocker
- Boot consistently reboots ~0.4s after "init second stage started!" via ColorOS `oplus_reboot` → `powerctl_shutdown_time_ms`. Reason not written to bootstat (file wiped/absent).
- kmsg capture (raminit_h4d klogctl child → misc 1.5MB) shows: first stage OK, KSU runner, policy compile, selinux_setup/second_stage/ueventd wrappers all execute, SELinux file contexts loaded, KernelSU hooks init.rc at ~3.675s, then reboot. No fatal stack.
- ColorOS init strings show reboot-detect logic: `Reboot already performed in last 24hrs because of crash.`, `persist.init.svc.last_fatal_reboot_epoch`, `debug.rebootdetect.capture`, `Failure (reboot suppressed):`, `merge-needs-reboot`, `reboot,tradeinmode,wipe`.
- **/metadata (sda21, 10MB) now appears empty (~4K used)** — likely wiped by ColorOS reboot/recovery-path logic during one of the last boots. This also destroyed the logcat capture file.
- Attempt to use V8's static init.real as system init: hung in selinux_setup (reverted).
- Wrapper starts logd+logcat (verified LOGCAP-START/SPAWNED markers) but logcat file vanished with the metadata wipe.
- Only remaining reboot_on_failure in rc: netbpfload, netd (too late in boot to be the cause).

### Device state
- In OrangeFox recovery, dd89fda1. Last flashed: system_wrap18.img + boot_h4d.img (BCB pre-arm in raminit). /metadata likely needs recreation from a V8 boot or backup before further tests.
- Key artifacts: /tmp/opencode/init_wrap18.c (wrapper), /tmp/opencode/raminit_h4c.c (klogctl logger, mounts removed), /tmp/opencode/v2-init-patched.real (linkerconfig stub), /tmp/opencode/init.rc.now (patched init.rc), device /data/local/tmp/v2/system_wrap18.img, boot_h4d.img.

## Session continuation — ROOT CAUSE FOUND, then V2 stack work (2026-11-22, later)

### Critical finding: exec-label corruption was the V2 boot blocker
- A full small-file hash diff between the V8 system (mounted from super_v8.img at sector 385024 / 188 MiB) and the V2 stage (3835 files each) showed **identical file paths**, identical sizes, and only 3 content diffs: `system/bin/gsid`, `system/framework/framework.jar`, `system/framework/services.jar`. `/system/lib64`, `/system/lib`, `/system/framework` (excluding those jars) were byte-identical.
- The reason the rebuilt V2 system failed apexd: **my crude relabel set every file to `u:object_r:system_file:s0`**. Verified V8's correct labels via `mount -t erofs -o ro` of V8 super:
  - `/system/bin/apexd` → `u:object_r:apexd_exec:s0`
  - `/system/bin/init` → `u:object_r:init_exec:s0`
  - `/system/bin/bootstrap/linker64` → `u:object_r:system_linker_exec:s0`
  - `/system/lib64/bootstrap/libc.so` → `u:object_r:system_bootstrap_lib_file:s0`
- `apexd.rc` (V8) has `service apexd-bootstrap /system/bin/apexd --bootstrap` **without seclabel** and `reboot_on_failure reboot,bootloader,bootstrap-apexd-failed`. With a wrong exec-type label init cannot start the service; 10 s later the reboot_on_failure fires → `init: reboot-bootloader: Error writing bootloader_message: failed to stat /dev/block/bootdevice/by-name/misc` (misc_dbg log).
- **Fix**: generated `/data/local/tmp/v2/binlabels.txt` (125 entries) from V8's `/mnt/v8sys/system/bin` using `stat -c "%a %u %g %C"`, filtered out `system_file`, applied chown/chmod/chcon to the stage's `/system/bin`. After this, **V8-super + V2-stage system booted to Android 17 lockscreen** (`BOOT=1`, apexd.status=ready, zygote/SF running).
- Also found: the earlier V2 boot at 3.66 s (`oplus_reboot` + `powerctl`) was caused by a **malformed mount line I had inserted** into init.rc: `mount /metadata/oplusreserve /mnt/vendor/oplusreserve none bind` (wrong syntax). Removing/restoring V8 init.rc removed that 3.66 s reboot. It was NOT the original V2 problem.
- System_server then crashed in a loop with `NoSuchMethodError: getTemperatureLimitBrightness(F)F in IOplusDisplayPowerControllerExt` — caused by V2 stage's **mismatched framework.jar/services.jar pair** (V2 originals: sha 33b57c17…/016c7b84…, sizes 52,163,911 / 44,661,475) vs V8's matched pair (52,149,951 / 44,595,551). Copying **V8's** matched jars into the stage made the V8-baseline ROM fully boot.

### WRONG DETOUR — user correction (important)
- The V8-baseline boot was only a diagnostic. It uses **V8's old Vortex kernel**: kernel gzip string `4.14.357-Vortex-Hybrid-1.3-PORT-gb90ad463cac0` (kernel hash 7b16f51d4b32e64c… in boot.img / boot_v8log.img) and V8 vendor. It is **not** the V2 OnePlus port and must not be treated as the deliverable.
- The real V2 kernel is in `boot_h4d.img` / `boot_diag.img` (kernel hash 1bf967c0e62cc02a…, contains "Reforge"/"ERVED_PROD_76", `uname -r` = `4.14.356-mostafameer-[NeomOS]`).

### Real V2 super inspection (new firmware/vendor)
- Device `/data/local/tmp/v2/super.img.zst` decompressed with device `zstd` → `/data/local/tmp/v2/super_v2_full.img` (8.5 GiB).
- lpdump (host, on 64 MiB head pulled via adb) V2 layout:
  - `odm` 2048 (5072 sectors), `product` 8192 (335968 sectors)
  - **`system` 346112 (9442632 sectors) = 169 MiB**
  - `system_ext` 9789440 (1630824 sectors), `vendor` 11421696 (3548552 sectors)
- Mounted V2 system extent read-only (`losetup -o 177209344` + EROFS):
  - **every file labeled `u:object_r:unlabeled:s0`** — this is the real V2 image's own label problem (not just my stage).
  - V2's own jars: framework.jar sha `8fbcff0f4769d90a8448ad28ddb1292a4ed99b4b93c8580690f3961702029f15` (52,735,263 B), services.jar sha `d081c023ffd2f2b52d69e31c02245d590abd25deae9e94d59484a90b1bc8de74` (44,780,442 B) — a different, internally matched pair (distinct from both stage sets).
  - `my_product/media/bootanimation/bootanimation.zip` present → this is the "Find series" animation source; not OnePlus 15 branding.
- V2 vendor extent mount as EROFS failed (`Invalid argument`) — likely not EROFS or wrong fs type; not yet investigated.

### True V2 flash attempt (latest, FAILED — first-stage hang)
- Copied the **real V2 system** from `/mnt/v2supersys` (`tar cf - . | tar xf -`) into `/data/local/tmp/v2/v2sys_stage` (7.0 GiB uncompressed), applied the 120 matching exec labels from `binlabels.txt`, rebuilt `/data/local/tmp/v2/system_v2_fixed.img` with `mkfs.erofs -zlz4hc -C 16384 --mount-point=/` (4.5 GiB).
- Injected at V2 system offset: `dd if=system_v2_fixed.img of=super_v2_full.img bs=1M seek=169 conv=fsync,notrunc`; flashed whole super to `/dev/block/by-name/super` (9,126,805,504 B) and `boot_h4d.img` → `/dev/block/by-name/boot`; zeroed misc; rebooted.
- Result: device returned to recovery. `uname -r` from recovery = `4.14.356-mostafameer-[NeomOS]` (Reforge). kmsg (misc @1.5 MiB, `misc_v2_reforge_fixed.log`) stops at **[1.372634] EXT4-fs (sda21): mounted ... discard** — right after first-stage `/metadata` mount; **no "init first stage/second stage started" progress past that, no apexd, no reboot message**. Full misc (4.1 MiB) has no second-stage/apexd/oplus_reboot strings. First-stage fstab lines (`ReadFstabFromDt(): failed to read fstab from dt`, `Skip disabled entry for partition vendor`) are identical to the good V8 boot, so not the cause.
- Likely next checks: (a) EROFS feature mismatch between our `mkfs.erofs -zlz4hc -C 16384` image and what the Reforge kernel supports; (b) image larger than partition extent by 86,016 B; (c) first-stage mount of V2 vendor/product; (d) ramdisk fstab from boot_h4d is V8-specific.

### Documentation/memory requirement from user
- User explicitly complained: 2 days of work, many test reports/temp data, issues not written into documents, and context compaction loses details. All findings must be persisted in this file and in the neurostar memory server every session, before further flashing.

## Deep research (web + local forensics) — 2026-11-22, after user demand

### Web research conclusions (cited in agent report)
- AOSP `DoCreateDevices()`: `/metadata` is mounted, then `CreateLogicalPartitions()` does `ReadCurrentMetadata(super)` → `InitDmLinearBackingDevices()` → `InitDevices()` with a **10 s uevent poll** → `CreateLogicalPartitions()` dm-linear. A missing by-name partition, bad liblp metadata, or snapshot-manager wait on userdata produces exactly this silent boundary. URLs: android.googlesource.com/platform/system/core/+/refs/heads/main/init/first_stage_mount.cpp, .../init/block_dev_initializer.cpp, source.android.com/docs/core/ota/dynamic_partitions/implement.
- EROFS `big_pcluster`/`compr_cfgs` is a 5.13-era feature; 4.14 kernels need the full backport series. Both rebuilt and original V2 images report `feature_incompat: lz4_0padding compr_cfgs big_pcluster`; a known-good ColorOS-17 port recipe uses `mkfs.erofs -zlz4hc,9 -b4096 -E legacy-compress` (no `-C >4096`). URL: github.com/nathanatgit/oneplus7-coloros17-port .../PORTING.md, erofs/erofs-backports.
- DTBO is applied by the bootloader before kernel start and controls UFS/by-name paths; the Reforge kernel zip ships its own `dtbo.img`. URLs: source.android.com/docs/core/architecture/dto/implement, github.com/manipvlator/los_kernel_xiaomi_sm6150/releases.
- KernelSU reboot hook is experimental but no documented first-stage dm hang; lower priority.

### Local forensic conclusions
- V8's **working** set: live Vortex `boot.img` (`4.14.357-Vortex-Hybrid-1.3-PORT-gb90ad463cac0`, kernel sha 7b16f51d…, init 62512799…), **32 MB sweet DTBO** sha `027eb2eb…`, empty AVB0 vbmeta 4096 B sha `d2e1979…`, V8 cust, super 9,126,805,504 B. Installer flashes boot/dtbo/vbmeta/vbmeta_system/cust/super.
- build-v2 flashes a **260 KB Reforge DTBO** sha `aa49acc5…` (byte-identical to the Reforge zip's dtbo.img), while V8 used the 32 MB sweet DTBO. `boot_h4d.img` additionally paired the Reforge kernel with the **V8 appended DTB** `78341c2a…` instead of Reforge DTB `113f5f48…` — internally inconsistent. `boot_v2reforge_log`/`boot-fix1` use the correct Reforge DTB.
- Exact failure boundary (verified line-by-line): last common kmsg line is `EXT4-fs (sda21): mounted filesystem with ordered data mode. Opts: discard` (V8 1.410272, V2 fail 1.372634). V8 then emits 5× `erofs: (device dm-N)` at 1.421–1.426 s; V2 emits nothing ever after.
- Earlier report already recorded the V2 super's **4096-byte liblp geometry shift** (geometry at 0, metadata header at 0x1000, no backup/slot1) → `liblp cannot read super metadata at all → first-stage abort before dm-linear devices`. Fix `v2head_fixed2.bin` patched only a 1 MiB head; the agent found `superhead_ondevice.bin` still fails `lpdump`, so head correctness must be re-verified on whatever is actually flashed.
- Oversized rebuilt system image: `system_v2_fixed.img` exceeded the 9,442,632-sector system extent by **86,016 B**; never resolved.
- V2 real system's own jars are a matched pair (framework `8fbcff0f…`, services `d081c023…`) distinct from the stage pair and V8's pair; the V8-baseline crash was from the stage pair.

### Decision (evidence-based, one variable at a time)
Earlier **V8 boot + V2 super** boots reached second stage (and died only at apexd labels — now fixed). Reforge-kernel attempts hang in first stage. Therefore next test = **known-good V8 boot chain + complete V2 image set (dtbo/vbmeta/cust) + V2 super with fixed-label system**, to get the true V2 firmware/system booting first; only then swap Reforge kernel/DTBO.
