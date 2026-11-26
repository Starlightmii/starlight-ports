# State
task: cts-quickshare-fix
status: in_progress — enforcing-boot root cause found (init aborts on /data/tombstones
  encryption=Require setattr); fix rules deployed, reboot test pending.
last_verified: 2026-11-09 11:31 — `ksud sepolicy apply` parsed 22/22 rules on the
  running permissive boot; device module sepolicy.rule updated; attempts reset to 0.
next_step: `adb reboot`, then verify uptime passes 30.8s, boot_completed=1,
  getenforce=Enforcing, and KSU logcat extends past 30.8s.
note: Quick Share work is done (7/8 CTS). This thread is now the SELinux item.

## Device facts (live DSU)
- fingerprint: Redmi/sweetin/sweetin:17/CP2A.260605.016/Starlight-test:user/release-keys
- sdk=37 release=17 type=user tags=release-keys flavor=qssi-user
- ro.debuggable=1  ro.secure=0  ro.adb.secure=0  getenforce=Permissive
- /proc/cmdline: androidboot.selinux=permissive, androidboot.product.hardware.sku=pro,
  no androidboot.hardware.sku -> ro.boot.hardware.sku empty -> Build.SKU empty.
- ro.vendor.build.version.sdk=30  ro.vndk.version=30  ro.board.api_level=<empty>
- ro.crypto.state=unsupported  ro.crypto.type=<empty> (DSU userdata; verify on real boot)
- ro.boot.verifiedbootstate=orange  ro.boot.flash.locked=0
- verifier = com.android.vending; verifier_verify_adb_installs=0; getenforce=Permissive.
- GMS 26.11.36 (261136035), targetSdk 37; `disabledComponents` includes
  nearby.sharing.{main.MainActivity, ReceiveSurfaceService, DirectShareService,
  SharingSliceProvider, NotificationActionActivity} -> GMS self-disables Quick Share.
- framework-res config_defaultNearbySharingComponent = ""; GMS overlay
  com.google.android.overlay.gmsconfig.common (disabled) sets ShareSheetActivity,
  which is absent from GMS 26.11.36.

## CTS verdicts (AOSP main)
- BuildHostTests#testIsSecureUserBuild: FAIL (ro.debuggable=1, ro.secure=0)
- BuildTest#testBuildFields: FAIL (Build.SKU empty)
- SELinuxHostTest#testGlobalEnforcing/#testAllDomainsEnforcing: FAIL (permissive)
- MetadataEncryptionTest: UNVERIFIED (DSU userdata unencrypted; check fstab)
- BuildVersionTest fingerprint: PASS structurally
- adb.secure=0: release hardening FAIL

## Live device changes (restored)
- `setprop ro.boot.hardware.sku pro` — ephemeral, cannot be unset; harmless.
- Quick Share components re-disabled; `settings delete secure nearby_sharing_component`
  -> reads null; `am force-stop com.google.android.gms` done.

## Log
- 2026-11-08 read goal.md + existing cts-* fixes (Circle-to-Search, not CTS).
- Dumped device props, framework-res resources, GMS overlay, IntentResolver dex.
- 21:14 `pm enable .../main.MainActivity` -> component resolves; chooser shows Quick Share.
- 21:14 tap -> com.google.android.gms.ui FATAL SHARING_API unavailable.
- 21:16 enabled all sharing components -> same crash (GMS API gate, not components).
- 21:19 reverted component/setting changes.
- Wrote roms/coloros/fixes/cts-quickshare-fix/ (manifest, README, props, apply/verify
  scripts, SELinux boot-cmdline patcher, opt-in Quick Share service + static RRO).
- `scripts/apply-to-trees.sh` tested on a fake tree: dry-run, apply, idempotent; syntax
  check passed for all 5 shell scripts.

## Release bundle (2026-11-08)
- tag: starlight-rom-fixes-v1.0 @ release-showcase (6fc4d1d)
- URL: https://github.com/Starlightmii/starlight-ports/releases/tag/starlight-rom-fixes-v1.0
- assets (all uploaded, sizes verified):
  - Starlight-PlayStore.apk 66117984  sha256 9a0bf690...537b98
    (com.android.vending 53.9.23-24, system app UPDATED_SYSTEM_APP, Google cert
     7ce83c1b...05053; base of a split install, requiredSplitTypes=base__abi)
  - Starlight-PlayStore-splits.zip 79188344  sha256 9f418745...a005aa (38 splits)
  - Starlight-CtsProps-fix.zip 2328  sha256 67a4170c...35eaaf
  - Starlight-Selinux-Permissive.zip 1950  sha256 8825919f...c91af5
  - Starlight-QuickShare.zip 2399  sha256 4352bb09...eca40d
  - CHECKSUMS.sha256, README.md
- Verification: `ksud module install` succeeded for all 3 modules on dd89fda1,
  then removed from /data/adb/modules_update (no reboot); `apksigner verify` shows
  Google cert; `unzip -t` clean; remote module sha256 re-checked after download.
- Documented tradeoffs in release notes: permissive != enforcing (CTS SELinux test
  fails by design), Quick Share GMS API gate, Play Store split/system-app install.
- No git commit, no reboot, camera release untouched.

## Log (2026-11-08 evening)
- Root cause of the hook failure #1: d8 dexed Hook.class only -> LSPosed log
  `NoClassDefFoundError: Hook$1`. Rebuilt dex with all classes.
- Root cause of the hook failure #2: stub `XposedHelpers.findAndHookMethod`
  returned Object; real API returns XC_MethodHook.Unhook -> NoSuchMethodError.
  Fixed stubs, rebuilt APK.
- Installed v4 (later rebuilt as v1.3); LSPosed log shows
  `StarlightQSHook: forced ModuleInitializer.a() = true` for gms + gms.persistent.
- `am start .../nearby.sharing.unified.UnifiedActivity` -> Quick Share UI
  ("Ready to receive", Send/Receive), no FATAL, no SHARING_API CANCELED.
- `cmd package query-activities -a SEND -t image/jpeg` lists MainActivity;
  generic share sheet shows the Quick Share icon. User confirmed gallery + share
  list work.
- Saved source/stubs/build.sh/APK/README under
  roms/coloros/fixes/cts-quickshare-fix/quickshare-hook/ (+ SHA256SUMS).
- CTS: added `ro.crypto.metadata.enabled=true` (evidence:
  /vendor/etc/fstab.default /data metadata_encryption=... + /metadata partition);
  set live with `setprop` (property was unset). Wrote scripts/verify-cts.sh,
  saved evidence/cts-verifier-2026-11-08.txt (7 pass, 1 fail, 0 skip).
- Remaining CTS fail: SELinuxHostTest#testGlobalEnforcing — getenforce=Permissive,
  user-requested; not a bug.
- README + manifest.yaml updated (v1.1); no release created; no git commit.

## Deliverables saved
- roms/coloros/fixes/cts-quickshare-fix/quickshare-hook/ — Hook.java, Xposed API
  stubs, AndroidManifest.xml, assets/xposed_init, build.sh, README.md,
  artifacts/Starlight-QuickShare-Hook-v1.3.apk (+ SHA256SUMS).
- roms/coloros/fixes/cts-quickshare-fix/modules/starlight-cts-props/ —
  KSU module v1.1 (metadata prop included) + Starlight-CtsProps-v1.1.zip.
- evidence/: cts-verifier-2026-11-08.txt, quickshare-hook-log.txt,
  quickshare-ui-verified.png, quickshare-share-sheet.png.
- Extra archive (outside git): /home/starlight/tmp/release_fixes/
  cts-quickshare-fix-2026-11-08.tar.gz (sha256 0d585a1e...b8110) and
  quickshare-hook/.
- No release, no commit, no reboot.

## Final hook rebuild (23:29)
- First build.sh archive put the dex at dex/classes.dex -> install failed
  INSTALL_FAILED_INVALID_APK "code is missing". build.sh now copies it to the
  archive root.
- Rebuilt, installed v1.3 (versionCode=4, versionName=1.3),
  sha256 7b4b433f1aaffd5d5ec1d5cb66a4fa49d5178bdd22c0a142bf68db3f2fa331f4.
- Verified again: UnifiedActivity opens (Quick Share / Ready to receive),
  no FATAL/SHARING_API in logcat, MainActivity resolves for SEND image/jpeg.
- Artifact + SHA256SUMS updated in quickshare-hook/artifacts and
  /home/starlight/tmp/release_fixes/quickshare-hook/.

## 2026-11-09 bootloop incident (resolved in /data, device in OrangeFox)
status: blocked on reboot confirmation
- Symptom: after the live `setenforce 1` test the device rebooted and hung on
  the OPPO Find X logo (recovery reachable, adb root).
- Partitions are intact and match V8 exactly:
  boot/dtbo/vbmeta/vbmeta_system sha256 == images/*.img in
  ColorOS-17-Starlight-V8.zip (boot 6f8d04de…c961d4).
- Root cause (proven): the CTS props module applied `ro.adb.secure=1` at
  post-fs-data. `OplusEngineerServiceUtils.isRootVersion()` is
  `!ro.adb.secure`; `OplusEngineerFwService.onBootPhase(480)` then calls
  `ServiceManager.waitForService("vendor.oplus.hardware.engineer.IEngineer/default")`.
  sweetin's vendor has no engineer HAL (no binary/rc in /vendor, no VINTF entry;
  `/system/my_engineering` empty), so the call blocks forever.
  Evidence: `/data/anr/anr_*` main stack at
  `OplusEngineerFwService.getEngineerService`, repeated
  `Could not find 'aidl/vendor.oplus.hardware.engineer.IEngineer/default'` in
  /data/adb/ksu/log/dmesg.log, decompiled oplus-services.jar
  (`isRootVersion()` = `!SystemProperties.getBoolean("ro.adb.secure")`).
- Fix applied (module v1.2, device + repo):
  post-fs-data no longer sets ro.adb.secure; service.sh waits for
  sys.boot_completed=1 then sets it. All other props unchanged.
  Device files pushed and `sh -n` clean; module.prop now v1.2/3.
- Repo artifact: modules/Starlight-CtsProps-v1.2.zip
  sha256 d33dd26d0ee53b1f464c4bff18a16a5461fccdd3cc38438afb9b9aca618cd421.
- Reboot NOT performed: user asked to confirm the path first.
- Next: reboot recovery -> system, confirm boot completes and sys.boot_completed=1,
  then resume SELinux enforcing via SSH/tsu (Termux, u:r:ksu:s0), NOT via
  early props. Fallback if it still hangs: disable KSU modules, then sideload
  V8 (preserves /data).

## 2026-11-09 enforcing-probe incident (root cause found, device stuck)
status: blocked on reboot confirmation
- Probe at uptime 578.57s (09:29:39): `setenforce 1` with 6s auto-revert and
  dmesg/logcat capture (script /data/local/tmp/enforce_probe.sh,
  logs pulled to /home/starlight/tmp/selinux/{avc,logcat}_enforce.log).
- Under enforcing the ONLY fatal-class denial observed:
  `avc: denied { find } for interface=android.hardware.soundtrigger::ISoundTriggerHw
   sid=u:r:system_server:s0 ... tcontext=u:object_r:hal_audio_hwservice:s0
   tclass=hwservice_manager permissive=0` (54x in 300ms, then kernel rate-limit).
  system_server main thread wedged -> Watchdog "Blocked ... for 68s" ->
  "*** WATCHDOG KILLING SYSTEM PROCESS" (09:33:26) -> restart loop.
- Cause of the unrecoverable black screen after the SS restart:
  ro.adb.secure is now 1 (module v1.2 service.sh set it post-boot), so the NEW
  system_server's OplusEngineerFwService.onBootPhase(480) blocks forever in
  waitForService(vendor.oplus.hardware.engineer.IEngineer/default) ->
  09:34:13/14/15 "Waited one second for ...engineer.IEngineer/default",
  "Blocked in handler on main thread (main) for 15s" (pre_watchdog), no UI,
  BootAnimation "system is not ready". No engineer HAL exists in the port.
- Secondary enforcing denials (non-fatal but should be allowed):
  logd/servicemanager/hwservicemanager/batteryd/charge_logger `search` on
  dm-2 (= / system erofs) tcontext unlabeled:dir; hal_allocator_default read
  netlink_kobject_uevent_socket; vendor_dpmd find vendor_hal_dpmqmi_hwservice;
  surfaceflinger find vendor_hal_perf_hwservice. (See uniq list in logcat log.)
- Current device state 09:35: adb works (uid 2000, no root), getenforce
  Permissive, system_server watchdog loop (pid changes 21664->23293...),
  SystemUI absent, mCurrentFocus=null, sys.boot_completed stale 1, SSH
  172.20.10.3:8022 unreachable (network stack down with system_server).
- Recovery requires a FULL reboot (a soft `stop/start` would re-read
  ro.adb.secure=1 and hang again). Reboot NOT yet performed - awaiting user OK.
- Next plan: reboot -> fix probe strategy (never runtime-flip without prior
  allows), add sepolicy.rule for system_server hal_audio_hwservice find (+ the
  secondary rules), and drop/relocate ro.adb.secure=1 so a system_server crash
  cannot brick the UI; then test enforcing from an early-boot flip or boot
  cmdline, not a live flip.

## 2026-11-09 10:15 — boot-hang root cause correction + diagnostics v1.2
- Re-examined /home/starlight/tmp/selinux/earlyboot2/logcat.log (attempt 2):
  log ends at kernel t=30.72s, right after `early enforce attempt 2: Enforcing`
  (t=30.46s). Only 8 `permissive=0` lines, all benign (tombstones setattr,
  generate_runtime_prop read cache symlink). No fatal denial captured.
- Hypothesis corrected: the old zzz post-fs-data background watchdog/logcat
  (`( sleep 240; ... ) &` + `logcat &`) are torn down with the script's process
  group, so they die at script exit; the 30s cutoff is the capture dying, not a
  proven boot freeze. service.sh also never logged (boot_completed never set or
  rebooted first).
- Also: the 6s live flip at 10:04 ran with the module DISABLED (no rules),
  so it correctly reproduced the stock soundtrigger/system_server death and
  Watchdog shutdown 60s later. It does not invalidate the rules.
- ksud source check (KernelSU-Next master userspace/ksud/src/sepolicy.rs):
  `*` parses to PolicyObject::All; apply_rules_batch warns on partial apply via
  log::warn; no partial warning seen in /data/adb/starlight_enforce/log tail.
  So `allow * unlabeled dir { search getattr }` likely applies kernel-side.
- v1.2 changes (repo modules/starlight-selinux-enforcing):
  * post-fs-data.sh: no background processes; apply rules, 3-strike, setenforce,
    publish log to /data/local/tmp/starlight/log.txt, exit.
  * service.sh: at KSU service stage, snapshot dmesg + logcat avc to
    /data/adb/starlight_enforce/boot_diag.log every 10s while boot_completed
    unset (max 240s), publish to /data/local/tmp/starlight/boot_diag.log
    (adb-readable without root/SSH); include /proc/last_kmsg on first snapshot;
    revert to permissive if boot_completed never arrives; then settle+verify.
  * module.prop v1.2 / versionCode 3.
- SSH is down after the reboot (Termux activity not launchable: `am start`
  Error type 3 despite package present, uid 10382). Plan: use recovery adb
  (root) to deploy scripts, remove disable, reset attempts, reboot.

## 2026-11-09 11:31 — ROOT CAUSE: init aborts boot when tombstones encryption setattr is denied
- Evidence source: KSU rotated logs /data/adb/ksu/log — `.old` = failed enforcing
  attempt 3, current = permissive boot after 3-strike. Pulled to
  /home/starlight/tmp/selinux/ksu_{logcat,dmesg}_{old,final}.log.
- Failed boot: logcat.old 3175 lines, ends 03:31:08.885 (ktime ~30.885s), right
  after setenforce 1; dmesg.old ends t=24.5s. Final boot: logcat.log 35336 lines
  ends ktime 59.289675s = boot_completed/SystemServer ready.
- Decisive diff at the cutoff: the same avc on /data/tombstones setattr is
  permissive=0 on the failed boot (line 3162) and permissive=1 on the successful
  permissive boot (line 3198). All other denials/log lines match.
- AOSP init doc: `mkdir <dir> <mode> <uid> <gid> encryption=Require` — "abort
  boot process if encryption fails". Applying the fscrypt policy is a dir
  setattr. Enforcing denies it -> init aborts (PID1 panic/hang) -> logs stop at
  ~30.8s -> hardware watchdog reboot ~73s uptime. Permissive succeeds -> boot.
- Fix appended to module sepolicy.rule (repo + device):
  allow vendor_init|init tombstone_data_file dir setattr
  allow vendor_init|init anr_data_file dir setattr
  allow generate_runtime_prop|init cache_file lnk_file { getattr read }
  (/data/anr uses the same encryption=Require idiom; cache symlink denial was
  the other permissive=0 line in the window.)
- Validation: `su -c "/data/adb/ksud sepolicy apply /data/local/tmp/sepolicy.rule.new"`
  -> NormalPerm for all 22 rules, no parse/apply errors. attempts file = "0".
- Ready for reboot test. Success criteria: uptime > 60s, boot_completed=1,
  getenforce=Enforcing, KSU logcat past 30.8s, no reboot at ~73s.

## 2026-11-09 12:20 — setattr fix disproven; hang is a kernel-level lockup, not a denial
- Reboot test with the 22-rule set (incl. tombstone/anr setattr): still failed.
  The failed-boot log had **zero** `permissive=0` lines yet the boot still died,
  so the setattr theory is dead.
- Debunked the "30.9s freeze": KSU's own capture is `timeout -s 9 30s logcat`
  / `dmesg -w -r` (defs::BOOTLOG_TIMEOUT="30s"), so a 30s-cut log proves nothing.
- Diag v1.3 (blocking 240s script) proved the wrong thing: blocking the script
  blocks ksud, and init blocks in `exec_start ksud` (no init messages past
  19.7s). Not the real hang.
- Diag v1.4 (non-blocking + detached monitor) -> 3 attempts = 3 x ~43s, then a
  permissive boot. Evidence in /home/starlight/tmp/selinux/diag2 and .../grab:
  * ps at up 30.1s: **init PID 786 state S, wchan do_epoll_wait, syscall
    epoll_wait**, 2 threads. init is healthy, NOT deadlocked; zygote absent.
  * ksud exits normally (`ksu fd released` at 30.402, post-mount stage logged).
  * init logs the tombstone mkdir warning at 30.252, execs services
    (setresuid 0->1000 x2, save_version_ota exit 1, cotad, PmicHistoryClear),
    then avc denials for hal_allocator_default reading /vendor/bin and
    libcamera2ndk_vendor.so (audit 91/92, permissive=0) and a linker failure of
    the face HAL at 30.727.
  * Last message of ANY kind: `KernelSU: handle_setresuid 0->1001` at 30.526
    (line ts 30.736); then **all logcat and kernel output stops**; reset ~12s
    later. In the blocking run the kernel stayed alive to 177s (charger spam),
    so the lockup is specific to continuing past the post-fs-data exec chain.
  * /misc BCB = boot-system0 only, /sys/fs/pstore empty,
    ro.boot.bootreason=reboot,shell.
  * New tombstones in this window are zygote32 app_process32 SIGRTMIN dumps from
    debuggerd (older boots), not the failing attempts; no new /data/tombstones
    file was written by the failing attempts.
- Conclusion: flipping SELinux mid-post-fs-data triggers a hard SoC-level lockup
  (kernel stops printing, watchdog resets ~12s later). Not fixable by adding
  allow rules at this stage.
- NEW APPROACH (deployed): flip after boot instead of during it.
  * post-fs-data.sh v2.0: rules only, no setenforce.
  * boot-completed.sh (new): runs from KSU's `on property:sys.boot_completed=1`
    stage; 3-strike counter, `setenforce 1`, then supervises 120s (health +
    avc snapshot to /data/local/tmp/starlight/postboot/watch.log), clears
    attempts on a healthy enforcing session, else reverts to permissive.
  * service.sh: single snapshot only (was a 240s loop + 90s sleep).
  * Verified in ksud source: KERNEL_SU_RC has `on property:sys.boot_completed=1
    exec ... ksud boot-completed`, and run_stage("boot-completed", NoWait).
- Reason to expect success: every previous live `setenforce 1` probe at runtime
  survived; the lockup only happens in the early-boot window.

## State
task: cts-quickshare-fix / SELinux enforcing
status: in_progress
last_verified: 2026-11-09 12:12 — 3-attempt enforcing cycle self-rebooted; 4th
  boot permissive, sys.boot_completed=1; diag2+grab pulled; ksud exits normally
  at 30.4s and all logging stops at 30.74s before the reset.
next_step: deploy v2.0 module (rules only + boot-completed flip), reboot, confirm
  getenforce=Enforcing with boot_completed=1 and 120s stability, then run
  roms/coloros/fixes/cts-quickshare-fix/scripts/verify-cts.sh for 8/8.

## State
task: cts-quickshare-fix / SELinux enforcing
status: in_progress — enforcing is NOT yet viable; live flip kills zygote/system_server/HALs
  within 2s, boot-completed flip crash-loops; module left DISABLED (device permissive, healthy)
last_verified: 2026-11-09 12:40 — uptime 283s, getenforce=Permissive, boot_completed=1,
  both disable flags present, attempts/ok files present
next_step: decide whether to continue iterative sepolicy completion (see plan) or stop

## Log (2026-11-09 12:20-12:41)
- 12:26:34 module boot-completed flipped enforcing (attempt=1) -> system rebooted
- 12:29:09/12:29:27 tombstones 29/30/31 (SystemUI, launcher, system_server) ALL abort with
  `EGL_NOT_INITIALIZED` ("Failed to create context") at 2-17s uptime, i.e. BEFORE any
  flip -> pre-existing intermittent graphics-stack failure, independent of SELinux
- 12:33:5x boot; live probe exp.sh: at up 133.6 `setenforce 1`
  -> 12:34:35.083-35.167 system_server denied `find` on vendor.qti.hardware.perf::IPerf
     (vendor_hal_perf_hwservice) ~22x in 0.1s + hal_audio_hwservice (soundtrigger)
  -> 12:34:35.128 audio HAL deinit (audio_flinger/policy die)
  -> [134.28] init SIGKILLs atlasservice, criticallog, zygote_tango, loc_sys_service,
     mmlistservice WITHOUT preceding "exited" logged (kmsg ratelimited: "3123 output
     lines suppressed")
  -> bluetooth pre-shutdown, camera shutdown: system entered a shutdown-ish sequence but
     did NOT reboot (uptime ran 133->195 with enf=1); adb lost ~12:36, auto-reboot ~12:37
- 12:41 findings: `/proc/oplus_init_watchdog/kick` does NOT exist on this kernel
  (`self_init_theia.rc:57` action is a no-op) -> OPLUS init watchdog NOT the killer
- /data/adb also unreadable by adb shell (700); use ssh+su
- tombstone copies: /home/starlight/tmp/selinux/tb/tb/tombstone_{29,30,31}

## Remaining plan (if approved)
1. one instrumented live flip: `echo 0 > /proc/sys/kernel/printk_ratelimit`, `dmesg -w` to
   file, flip, 60s, revert -> get the init service-stop/exit lines that ratelimiting ate
2. add rules for the real blockers revealed (start: system_server vendor_hal_perf_hwservice
   hwservice_manager find; system_server hal_audio_hwservice hwservice_manager find)
3. repeat 2-4 rounds until 60s enforcing is stable; then boot-level test
4. only then re-enable module boot-completed flip
