# V6 bug scan — state

task: v6-bug-scan
status: in_progress (analysis complete; report not yet written)
scope: READ-ONLY analysis of /data/DNA/DNA_V6_MERGED/images (5 EROFS, device dd89fda1)
writable: only /home/starlight/Projects/Starlight Ports/roms/coloros/logs/2026-11-04-v6-bug-scan.md
constraints: no reboot, no flash, no gsi_tool, no modification of images/trees

## Mounts (device, read-only loop)
- /data/local/tmp/v6ro/{system,system_ext,product,vendor,odm} <- V6 images (loop39-43)
- /data/local/tmp/v5ro/* <- V5 images (comparison)
- /data/local/tmp/donor_sys <- /data/media/0/DNA/DNA_DNA_PORT_ROM/system.img
- /data/local/tmp/donor_odm <- /data/media/0/DNA/DNA_DNA_PORT_ROM/odm.img
All `-t erofs -o ro,loop`. Cleanup (umount) pending.

## Key verified findings

### CRITICAL 1 — SELinux policy is plat-only (hybrid vendor/ODM precompiled rejected)
- V6 architecture: OPPO QSSI 17 system/system_ext/product + sweet MIUI vendor/ODM (trimmed).
  - V6 vendor: `ro.vendor.build.id=RKQ1.210614.002`, incremental `V14.0.5.0.TKFEUSF`, SDK 30, `MI_RIC`/`MI_IC`.
  - V6 odm: only 4.17 MB (100% full), contains sweet policy (mi_ric/mi_ic/ffu).
- Actual mapping hashes in V6: plat `ff615285…`, product `e85752dc…`, system_ext `85c4430e…`.
- vendor precompiled expects plat `7f96867a…`, product `fba4e782…`, system_ext `5f5698cc…` -> mismatch.
- odm precompiled expects plat `5325b17f…`, product `c7f7239b…`, system_ext `2cf0ad0c…` -> mismatch.
- Both precompiled policies rejected; init falls back to plat-only CIL
  (`/system/etc/selinux/plat_sepolicy.cil` has 0 hits for mi_ric/mi_ic/ffu/poweroffm64).
- Consequence: all sweet vendor/ODM domains/rules absent; only works because permissive.
- `mi_ric`/`mi_ic`/`ffu` exist ONLY in rejected `/odm/etc/selinux/precompiled_sepolicy` (counts 3/4/5).
- `poweroffm64` exists in no policy source (undefined everywhere).
- Donor OPPO odm precompiled does NOT contain mi_ric; donor is not a drop-in fix.
- Enforcing goal cannot be met without a merged OPPO-plat + sweet vendor/ODM policy.

### CRITICAL 2 — mi_ric_run crash loop (symptom of #1)
- `/vendor/etc/init/mi_ric.rc`: `on property:sys.boot_completed=1 start mi_ric_init; start mi_ric_run`;
  services `disabled` but started by property; seclabel `u:r:mi_ric:s0`.
- `setexeccon` EINVAL -> init child SIGABRT; dropbox `SYSTEM_TOMBSTONE` every ~5 s;
  `init.svc.mi_ric_run=restarting`; 58+ tombstones in V6 DSU boot log.
- `mi_ric_init` oneshot aborts once; `poweroffm64` (minidump.rc, on charger / late_start, oneshot)
  aborts once; `mi_ic`/`ffu` disabled/property-gated (idle).
- Short-term fix: disable/remove `mi_ric.rc` starts + `minidump.rc` poweroffm64; long-term: merge policy.

### MAJOR — CTS still non-functional
- `framework-res.apk` string `config_defaultContextualSearchPackageName` is EMPTY
  (`fw/resources/res/values/strings.xml:636`, public id 0x01040298).
- V6 feature `com.google.android.feature.CONTEXTUAL_SEARCH` present in
  `/my_product/etc/permissions/oplus_google_cn_gms_features.xml`; `ro.oplus.image.system_ext.area=exp`
  in system_ext build.prop; not sufficient.
- SystemUI `OplusCircleToSearchManagerExImpl` is an empty stub; base methods no-op.
- V6 DSU manual launch: GSA `LensientActivity` shows "Circle to Search isn't available";
  log `cacj: Omnient is not available - no invocation type`.
- Nav long-press on home handle does not start assist (launcher stays focused).
- V7 candidate: framework-res RRO setting the package to `com.google.android.googlequicksearchbox`
  + verify GSA Omnient; may still be server/region gated.

### MAJOR — init/exec gaps
- Enabled services whose binaries are missing (CR-stripped audit): wlschgd, ufcsd,
  rusWifiBootCheck, wfdhdcphalservice, nqnfcinfo, ptt_socket_app, qvop-daemon,
  qseeproxydaemon, esepmdaemon, sec_nvm, spdaemon, qfp-daemon, energy-awareness,
  remosaic_daemon, displayfeature, poweroffm64, fwcheck.
- `displayfeature` rc points `/system/bin/displayfeature`; binary is `/vendor/bin/displayfeature`.
- Missing trigger execs: `/system/bin/snapshotctl`, `/vendor/bin/init.qti.can.sh`.
- CRLF rc files (`minidump_raise_to_olc.rc`, `vold_raise_to_olc.rc`, `midasd.rc`) are tolerated by init.

### MAJOR — runtime vendor HAL gap
- Live main OS/DSU logs: `Could not find vendor.qti.hardware.perf2.IPerf/default` x472
  (surfaceflinger/system_server) and `android.hardware.graphics.allocator.IAllocator/default` x2.
- V4 removed perf2 from FCM to silence VINTF dialog; client calls remain. Stub or accept.

### Verified OK
- Dolby DMS: `dms-hal-2-0.rc` seclabel `hal_audio_default`, binary 11752 B, label
  `hal_audio_default_exec`; `init.svc.dms-hal-2-0=running`, process alive.
- atfwd disabled (`init.qcom.rc:896-904`, seccomp SIGSYS comment).
- VINTF: no "Internal problem" dialog expected. Android 17 `HalManifest::checkCompatibility`
  checks only type/vendor-ndk/system-sdk/sepolicy; vendor CM system-sdk 30, FCM sepolicy 30,
  framework manifest 29/30/31, vendor-ndk absent. HAL presence not enforced at boot.
- 5 image sha256 OK; verify.log pass=24 fail=0; super 9,126,805,504 vs images 6,463,492,096.
- Overlays (StarlightAbout/Settings/Anim) signed, 644 root:root, label vendor_overlay_file.
- APEX: 35, no zero-size; 7 mtime 2026-11-01 (art, mediaprovider, permission, tethering,
  uprobestats, virt, wifi) vs 2026-10-04 rest — verify signatures before release.
- No broken symlinks; no missing DT_NEEDED among *hw HALs.
- Debloat: Sogou/LogTrial/OplusCamera/EngineerCamera/OplusGestureUI/StarlightTorch dirs gone.
- Density 440; screenhole `507,40:573,123`; `ro.build.display.id=CP2A.260605.016 Starlight build`.

### MINOR / open
- Donor identity props remain: `ro.build.display.id.show=PMA120_17.0.0.106(CN01)`,
  `ro.build.display.full_id=PMA120domestic_11_…`, `ro.build.version.ota=PMA120_11.C.20_…`,
  `ro.build.display.ota=PMA120_11_C.20`, `ro.oplus.product.series=Find_series`,
  `ro.com.google.clientidbase=android-oppo`; `ro.build.version.ota` also `PMA120_11.A.01_001…`
  in my_product. User goal is contradictory (line 2 "no OPPO identity" vs line 10 "keep OPPO build identity").
- Debloat leftovers: `/system_ext/bin/cotad` + cotad.rc (disabled), cota permission/extension XMLs,
  engineermode config, bootreg cota icon jsons; camera packagelists still list
  `com.oneplus.camera,com.oplus.camera,com.oplus.engineercamera`.
- NFC: framework matrix still lists NFC HALs (VTS-only); `secure_element` + `esepowermanager`
  remain in V6 odm (NFC-adjacent); `nqnfcinfo` enabled but binary missing.
- Props: `ro.secure=0 ro.adb.secure=0 ro.debuggable=1` with `ro.build.type=user ro.build.tags=release-keys`
  (intentional per v6-secure-flag; Play Integrity fails). Vendor patch `2023-10-01` vs system `2026-09-01`;
  vendor SDK 30 / release 15 inconsistent with donor 16 / system 17.
- ODM image 100% full (3.9M/4.17M) — no room for additions.
- `mi_ric_exec` file label absent from `vendor_file_contexts` (baked xattr only).

## Next step
- Write `/home/starlight/Projects/Starlight Ports/roms/coloros/logs/2026-11-04-v6-bug-scan.md`
  with the findings table + recommendations; then unmount temp mounts and report.
- Ask user: enforcing vs permissive, donor identity retention, CTS acceptable.
