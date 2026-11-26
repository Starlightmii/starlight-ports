# V2 porting rules — distilled from all guides + owner decisions

Date: 2026-11-19 (V2-03). Author: ds-flash. Scope: ColorOS 17 Global (OnePlus 15 CPH2747 donor)
→ sweet / sweetin, recovery/sideload only.
Read in full: `sweet-rom-porting/references/00,01,04,05,06,07,08,09,10,11,12`,
`docs/rom-porting-research.md`, `docs/verified-facts.md`, `docs/device-sweet.md`,
`docs/HANDOFF-coloros17-sweetin-2026-10-24.md`, `docs/recovered-session-2026-11-13.md`,
`goal-v2.md` §1–§17, plus V2-01/V2-02 state files.
Tags: **[MUST]** hard requirement, **[TRAP]** proven failure in this project, **[CHECK]** verify before flash.

---

## 0. Non-negotiables

1. **[MUST] No fastboot, no DSU, no data wipe.** Recovery / `adb sideload` only
   (`goal-v2.md:9`, `:199`, `:409`; `00-project-state.md:19`).
2. **[MUST] No KSU/LSPosed/Zygisk module may be required by any shipped fix.** Kernel may carry
   KSU; every fix is baked into an image (`goal-v2.md:10-13`, `:146`).
3. **[MUST] A live-only fix is not a fix.** Fix live as root → verify → copy the changed files into
   the build tree → repack (`goal-v2.md:12-13`).
4. **[MUST] Preserve originals.** Work in `merged/`/`build/`; never overwrite `base/`
   (`goal-v2.md:201`, `AGENTS.md`).
5. **[MUST] Never ship an unverified build.** Host-verify every image + rollback plan first
   (`goal-v2.md:18-19`, `:255-257`).
6. **[MUST] One change at a time**, recorded in `manifest.yaml` + `logs/`
   (`goal-v2.md:14`, `:203`, `:263`).
7. **[MUST] Never use `/data/DNA/DNA_DNA_WORKING_COS_17_SEP` as a system source**
   (`AGENTS.md` hard rule); donor is `/data/DNA/DNA_coloros_17_one_plus_15` (`goal-v2.md:35`).

---

## 1. Layout and system-as-root (settle this first)

1. **[MUST] The ColorOS image is SAR.** Image root is `/`; the real /system is `system/system/`,
   and `/init` sits at the image root with label `init_exec`
   (`04-layout-boot-kernel.md:5-6`; `00-project-state.md:36`).
2. **[MUST] The boot fstab must mount the system image at `/`**, not at `/system`. A SAR image with
   a non-SAR boot makes first-stage init `execv("/system/bin/init")` fail → init abort → Xiaomi
   fastboot screen (`04:9-15`; this is the ranked cause of the Option A failure,
   `00-project-state.md:36`).
3. **[MUST] Pick ONE `my_*` design and make boot/fstab agree.**
   - Merged (V2 choice): `my_product`, `my_stock`, `my_region`, `my_manifest` are directories at the
     system image root (`goal-v2.md:44-48`).
   - Do **not** also add fstab lines for the same names — mounts shadow each other
     (`04:19-21`; Option A added only 3 of 8, `04:20`).
4. **[CHECK] Verify the layout before packing:** `debugfs -R "ls -l /" system.img` or
   `fsck.erofs --extract`; `scripts/audit_tree.py` prints the detected layout (`04:8`).
5. **[MUST] Merge `config/*_file_contexts` and `*_fs_config` into the system ones** when merging
   `my_*`; otherwise labels/UID/GID are lost (`goal-v2.md:46-48`; `08-asset-catalog.md:29`).
6. **[MUST] Clean donor identity before first boot.** ODM is first in `property_source_order`;
   `odm/build.prop` says `CPH2745`/`OPSM8850` while `my_manifest` says `CPH2747` → leak at runtime
   (`goal-v2.md:35`, `:394`). Do not copy AOSP identity from the live Lunaris ROM
   (`goal-v2.md:441-445`).

## 2. Boot image, fstab, AVB

1. **[MUST] sweet is single-slot, boot header v2, no `init_boot`/`vendor_boot`**; kernel+ramdisk+dtb
   in `boot` (`01-device-facts.md:22`; `04:23`; `HANDOFF:51-53`).
2. **[MUST] `boot` ≤ 134,217,728 B and zero-padded to exactly that** before `dd`; an unpadded image
   leaves the previous tail (`04:24`; `HANDOFF:152-153`; `09:54`).
3. **[MUST] fstab is 5 whitespace fields.** A 4-field line demotes `logical,first_stage_mount` from
   flags to options and blocks first-stage mounting — this happened (`HANDOFF:146-151`).
4. **[MUST] vbmeta flags = 3** (verification + verity off); device state is orange/unlocked
   (`01:29`; `HANDOFF:66-67`). `androidboot.veritymode=enforcing` is a bootloader token, not proof
   verity is active (`01:29`; `04:25`).
5. **[MUST] `androidboot.selinux=permissive` is ignored by user-build init** — it is not a fix, only
   a bring-up aid (`04:34`).
6. **[MUST] Never `dd` into `super`/`boot` from a running Android** (`05:59`).
7. **[CHECK] OrangeFox may re-patch vbmeta/boot/dtbo after install** — hash what is on the device,
   not what you shipped (`01:37`; `04:48`; `05:85`).
8. **[MUST] Kernel must have EROFS**: `CONFIG_EROFS_FS` (+`EROFS_FS_ZIP`), `EXT4_FS`, `FUSE_FS`,
   `BPF_SYSCALL`/`CGROUP_BPF`, `SECURITY_SELINUX`, binderfs (`04:39-40`). Use Reforge KSU-OEM
   10112026; never swap/downgrade boot blindly (`goal-v2.md:387-388`, `:50`).

## 3. VNDK / SELinux / VINTF (the compatibility seam)

1. **[MUST] New MIUI Global vendor is VNDK 30 / `plat_sepolicy_vers` 30.0 / VINTF target-level 5 /
   `ro.apex.updatable=true` / no `/vendor/apex`** (`V2-02 STATE`; `verified-facts.md:46-47`).
2. **[MUST] Carry `mapping/30.0.cil` (+ compat) and `com.android.vndk.v30.apex` into the donor
   system/system_ext.** The donor only ships 31.0–34.0 + 202404/202504/202604 mapping
   (`V2-02 STATE`); init reads `/vendor/etc/selinux/plat_sepolicy_vers.txt`
   (`11-sources.md:9`; `06:50`).
3. **[MUST] Delete other VNDK APEXes once v30 is verified** (~125 MiB saved)
   (`08-asset-catalog.md:8`; `09:21`).
4. **[MUST] VINTF first, never suppress with props.** "Internal problem with your device" was a
   matrix mismatch (`goal-v2.md:391-392`). Trim donor SM8850 HAL manifests (camera, fingerprint,
   NFC, cwb, performance) (`goal-v2.md:347-348`). On conflict, the base vendor's own file wins over
   any tutorial value (`07:68`).
5. **[MUST] SELinux order: labels → narrow allows → enforce.** Fix `file_contexts`/`fs_config`/
   `property_contexts` first, then the smallest allow rules; never `allow self:*`
   (`goal-v2.md:361-366`, `:412`; `09:36-41`).
6. **[MUST] Enforcing attempt in v1 is gated by boot risk.** Remove `androidboot.selinux=permissive`
   only after 60 s stable + `CTS SELinuxHostTest`; otherwise revert to permissive and document
   (`goal-v2.md:86-95`, `:430`). Known blockers: `IPerf` + `hal_audio_hwservice` denials → audio
   deinit → SIGKILL/reboot (`goal-v2.md:88-91`).
7. **[TRAP] IMS must bind after boot only.** Binding the APK in `post-fs-data` bootlooped v1.0;
   signature/`sharedUserId` matter (`goal-v2.md:395-396`).
8. **[TRAP] Disable crash loops in rc**: `mi_ric_run` + `vendor.atfwd`; runtime `ctl.stop` does not
   survive reboot (`goal-v2.md:397-398`).
9. **[TRAP] Dolby needs DMS HAL rc + correct `seclabel` + matching `audio_effects`**; CPDP mismatch
   caused a 789-crash loop (`goal-v2.md:399-400`). V2-02 found the new vendor's DMS binary hash
   equals V8's but `dax-default.xml` differs (85013 vs 90261) → port the matching dax/effects.

## 4. EROFS and packing

1. **[MUST] EROFS, not ext4.** Donor is ≈16 GB extracted vs 9.12 GB group; ext4 grows 1.8–2.5×
   (`goal-v2.md:320-324`; `09:8`; `04:44`).
2. **[MUST] Keep images read-only and timestamp-consistent** (`mkfs.erofs -T <epoch>`), and pack
   with `--mount-point`, `--fs-config-file`, `--file-contexts` (`05:32-33`; `09:34`).
3. **[WATCH] Compression: `lz4` vs `lz4hc`.** `goal-v2.md:324` says lz4hc; `04:45`, `09:33` and
   `11-sources.md:28` report lz4hc failing on an old kernel while `lz4` + `-E legacy-compress`
   booted. Measured: the V8 images that did boot are EROFS, `feature_incompat=0x3`
   (LZ4_0PADDING + COMPR_CFGS), `available_compr_algs=0x1` (LZ4) — i.e. the on-disk format is LZ4
   either way. Rule: match V8's superblock flags, verify `CONFIG_EROFS_FS_ZIP` on the Reforge
   kernel, and fall back to `-E legacy-compress` if first-stage mount fails. Do not treat the two
   flags as different formats.
4. **[MUST] `super` geometry comes from a booting `lpdump`** (metadata v10, 2 slots, group
   `qti_dynamic_partitions`), not from memory (`01:23`; `09:44`).
5. **[MUST] Never copy donor `odm` or `my_stock` wholesale** (`goal-v2.md:324`).
6. **[MUST] Delete `_debloated/`, `*.bak`, editor swap files before packing** — the packer ships
   them (`09:19`, `:41`; `05:68`).
7. **[MUST] Do not strip `*.odex/*.vdex/*.art`** unless slow first boot is accepted (`09:25`).

## 5. Labels, permissions, xattrs

1. **[MUST] Run `config_sync.py --prune` then `--apply` for every partition before packing**
   (`09:36-41`). Files added by MT Manager are not in `*_fs_config`/`*_file_contexts` unless synced
   (`05:68`).
2. **[MUST] Labels are lost if xattrs are not preserved** — a folder of files is not an image;
   verify `security.selinux` on `/init` etc. (`rom-porting-research.md:90-92`; `goal-v2.md:208`).
3. **[MUST] Preserve UID/GID/modes/xattrs** when merging `my_*` (`goal-v2.md:46-48`).
4. **[MUST] Merge `property_contexts`/`service_contexts` too**, not just file contexts
   (`goal-v2.md:343-348`).

## 6. Size budget

1. **[MUST] Group max = 9,122,611,200 B; super = 9,126,805,504 B.** All logical partitions together
   must fit (`01:18-19`; `09:6`).
2. **[MUST] Aim ≥150 MiB headroom** (`09:16`); §15 target ≈8.90 GB with ~220 MB margin
   (`goal-v2.md:383`).
3. **[MUST] Trim ladder, cheapest first:** donor del-app lists → whole low-value `my_stock` folders →
   extra VNDK APEXes → languages/fonts/wallpapers → EROFS → cust overflow last (`09:18-24`).
4. **[MUST] `cust` (1 GiB) is a separate non-dynamic partition**; using it for system apps needs
   init/sepolicy work and breaks OTA assumptions (`09:24`). V8 cust base exists
   (`goal-v2.md:368-369`).
5. **[CHECK] Compute with `size_budget.py` / `fit-check.py`, never by eye** (`09:10-14`).

## 7. Pre-flash gate (all must be green)

1. **[MUST] Backup off-phone** (`backup_partitions.sh` + sha256) — V2-01 done: 13 images, all hashes
   OK (`09:60`; `V2-01 STATE`).
2. **[MUST] Battery > 60 %, stable USB / sideload; chunked push for multi-GB files**
   (`09:61`; `05:41`, `:87`).
3. **[MUST] `audit_tree.py` 0 FAIL, `size_budget.py` fits, `config_sync.py` clean, `fs_probe.py` on
   every image, `lpdump super.img` correct, hashes recorded** (`09:62-63`; `goal-v2.md:390`).
4. **[MUST] Installer must contain `metadata`, `metadata.pb`, `otacert`** or OrangeFox aborts with
   `1 parse errors / ERROR: 1` (`HANDOFF:119-127`; `09:51`).
5. **[MUST] One installer only** — a second installer boot-crashed V8 (`goal-v2.md:410`).
6. **[MUST] OrangeFox build must match the filesystem** (`-EROFSCompression` if EROFS)
   (`01:36`; `09:65`; `06:28`).
7. **[MUST] Owner confirms the plan in one sentence; rollback = previous known-good zip / MIUI
   Global firmware + OrangeFox** (`09:66`; `goal-v2.md:257`).
8. **[MUST] Record secure flags per image** — V8 shipped `0/0/1` vs live `1/0/1`
   (`goal-v2.md:408`).

## 8. Feature gate

1. **[MUST] No removal/replacement without an owner decision.** Until answered, leave the donor
   as-is (`12-feature-inventory-and-owner-decisions.md:3`). Tools refuse to act while any row is
   `ASK` (exit 3) (`12:18-20`).
2. **[MUST] This freeze has 0 ASK rows** — all 309 rows decided in
   `roms/coloros/FEATURE_DECISIONS.md`.
3. **[MUST] Telephony/IMS is never removed** (`12:55`; `goal-v2.md:428`).
4. **[MUST] Boot-critical glue is not a feature** — the agent fixes VNDK/sepolicy/APEX and reports
   afterwards; if it switches off something user-visible, ask (`12:66`).
5. **[MUST] OTA removal requires About-overlay parity**, else the About banner breaks
   (`goal-v2.md:411`).
6. **[TRAP] CTS/torch need real code**: stock SystemUI is an empty stub; overlays/props cannot fix;
   bake smali signed with our platform key (`goal-v2.md:401-402`).
7. **[MUST] Integrity: BASIC + UPI only**; no keybox/strong, no GMS-cache clearing, no repeat
   Kaorios experiments that broke Play licensing (`goal-v2.md:403-404`).
8. **[MUST] No forced region/timezone** — remove `persist.sys.oplus.region=US`; setup wizard picks
   (`goal-v2.md:407`, `:279-283`).
9. **[CHECK] Quick Share is GMS Nearby, no discrete app**; test the native path first
   (`goal-v2.md:350-351`, `:406`).

## 9. Restore / rollback / triage

1. **[MUST] A failed boot is a question, not an answer.** Read `pstore`/`console-ramoops` from
   recovery; never read recovery's own `dmesg` as the failed boot's log (`06:33-38`, `:43`;
   `00-project-state.md:35`).
2. **[MUST] Evidence ranking:** failing-boot logs > known-good ROM on the same phone > static audit >
   tutorial > intuition (`07:67`).
3. **[MUST] 3-strike self-revert is test-only, never a shipped module** (`goal-v2.md:93-94`).
4. **[MUST] Rollback assets kept off-phone:** V2-01 backup (13 images, hashes verified) + MIUI
   Global firmware + OrangeFox (`09:66`; `goal-v2.md:257`).
5. **[MUST] Never flash firmware older than installed** (Xiaomi anti-rollback is the real
   hard-brick risk) (`01:31`).

## 10. Conflicts / watch items (report, do not silently pick)

1. **lz4hc vs lz4** — see §4.3. Resolution is empirical: match V8 superblock flags, test mount.
2. **`GoogleVelvet_CTS` removal (321 MB)** — it is the CTS-capable Google app variant. The gate
   removes it per owner rule; Circle-to-Search is baked into SystemUI instead. Risk: CTS entrypoint
   may resolve only inside Velvet. Verify in V2-07; if CTS breaks, re-add Velvet (decision stays
   REMOVE, risk logged).
3. **`CalendarGoogle`** — listed under SKIP in the task rules and REMOVE in §13. Resolved as REMOVE
   (it is donor content; "SKIP" means no calendar is ported). `CalendarProvider` stays.
4. **§13 APK counts vs this inventory** — §13 counts APK files (overlays included: system 61,
   system_ext 136, product 45, my_product 173, my_stock 102); this table counts app directories
   (297 rows). Donor `system` has **no** `app/`/`priv-app/` dirs at all (verified: apps live in
   system_ext/product/my_*), so §13's "system 61" is not a directory count. No decision changes.
5. **Donor `system/` already contains empty `my_*` mount-point dirs** (`system/my_product`,
   `system/my_stock`, `system/my_bigball`, …) — verified 2026-11-19: all 11 are 0 entries
   (`ls -A | wc -l`), so the merge will not nest duplicates (`goal-v2.md:44-48`).
