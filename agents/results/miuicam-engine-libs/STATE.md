# MiuiCamera engine libs bundling

## State
task: miuicam-engine-libs
status: in_progress
last_verified: baseline APK sha256 = c61a927c1e7d0735a718cfd13db5b683f8a93f0c899678f6e4bc658a11c91eed (matches prompt); 23 entries under lib/arm64-v8a/ in -FIXED.apk; only abi is arm64-v8a; all 8 vendor libs confirmed present on dd89fda1
next_step: adb pull the 8 vendor .so into /home/starlight/.cache/work/

## Log
- 2026-11-01 adb devices -> dd89fda1 device (online)
- 2026-11-01 sha256sum axion_miuicamera-FIXED.apk -> c61a927c...1eed (matches)
- 2026-11-01 unzip -l -> 23 lib/arm64-v8a entries, none of the 8 engine deps
- 2026-11-01 adb shell ls -la /vendor/lib64 -> all 8 target libs exist (sizes recorded below)

### Closure analysis (critical finding)
- app namespace = [system] section of /linkerconfig/ld.config.txt -> search.paths = /system/${LIB}, /system_ext/${LIB} ONLY.
  No /vendor/lib64 anywhere in permitted.paths. Apps CANNOT dlopen vendor libs. APK bundling is the only host-side route.
- APK manifest: extractNativeLibs=false, primaryCpuAbi=arm64-v8a, installed at /data/app/~~zFhoW9O6.../base.apk
- all 23 existing lib entries are "Stored" (uncompressed) -> new ones must be stored + page aligned.
- libmialgoengine.so DT_NEEDED is a 33-entry kitchen sink. The 8 libs named in the task are NOT sufficient:
  a partial bundle would fail with "dlopen failed: library libhvx_interface.so not found".
- Computed full closure: 33 libs to bundle (8 + 25 vendor).
  Skipped as system-visible: libc/m/dl/z/log/utils/cutils/hardware/nativewindow/EGL/GLESv2/GLESv3,
  libhidlbase, libvndksupport, libgralloctypes, libion, libc++.so, libc++_shared.so,
  android.hardware.graphics.{common@1.2,mapper@2.0,2.1,3.0,4.0}.so  (all present in /system/lib64)
- signing cert of FIXED.apk == installed app cert (2713bcfc...5a062b, CN=Starlight Overlay) -> update install OK
- bundle size: 8 engine = 36M, 25 vendor = 352M, total ~388M -> output APK ~500MB

### Build
- staged 33 libs via hardlinks in work/stage/lib/arm64-v8a (no extra disk)
- cp FIXED.apk -> FIXED2-unsigned.apk ; cd stage && zip -0 -X ../FIXED2-unsigned.apk lib/arm64-v8a/*.so
- zipalign -f -p 4 FIXED2-unsigned.apk FIXED2-aligned.apk   (1m31s)
- apksigner sign --ks keys/overlay.jks --ks-key-alias overlay --v4-signing-enabled true --out axion_miuicamera-FIXED2.apk FIXED2-aligned.apk
- rm FIXED2-unsigned.apk FIXED2-aligned.apk

### Verification (all passed)
- unzip -l -> 56 lib/arm64-v8a entries (23 original + 33 new), all "Stored"
- zipalign -c -p 4 axion_miuicamera-FIXED2.apk -> exit 0 ("Verification succesful")
- apksigner verify -> "Verifies", v3 true, v1/v2 false  (IDENTICAL scheme profile to FIXED.apk)
- signer cert 2713bcfc20acb0272e78772f12b0770dd61521e334b10a533d57b7d2705a062b == installed app cert
- unzip -t -> "No errors detected"
- all 33 embedded libs sha256 == source files (fail=0); libmialgoengine.so = e02c1945...87eff (== device /vendor)
- entry diff FIXED vs FIXED2: 4777 -> 4810 entries; only 3 changed = META-INF/{MANIFEST.MF,OVERLAY.SF,OVERLAY.RSA} (inherent to re-signing). Nothing else touched.
- output: /home/starlight/.cache/work/axion_miuicamera-FIXED2.apk  sha256 8a08f588c406b9b56f0998b8d02ac5d92f7fe9009b15659ad3c10182ef96dab8  514,270,737 bytes

### Caveat / recommended follow-up
- APK is now 514MB because libmialgoengine.so's DT_NEEDED is a 33-entry aggregator (~388MB of blobs).
- Proper long-term fix: put these 33 libs in /system/lib64 or /product/lib64 during the port build and add them to
  /system/etc/public.libraries.txt, then ship a ~108MB APK. Needs an image rebuild, out of scope here.
