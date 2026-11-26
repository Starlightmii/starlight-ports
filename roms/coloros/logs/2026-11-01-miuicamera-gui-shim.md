# MiuiCamera — inject libgui_shim_miuicamera.so (FIXED4)

## State
task: miuicamera-gui-shim
status: done
last_verified: 2026-11-01 `zipalign -c -p 4 axion_miuicamera-FIXED4.apk` exit 0; `apksigner verify` exit 0 (v3 true, CN=Starlight Overlay, cert sha256 2713bcfc…a062b — same key as FIXED3, so upgrade-install works); entry diff vs FIXED3 = +1 lib + 3 META-INF only
next_step: device test — install FIXED4 over FIXED3, open camera, `logcat -b all | grep -E "can not load library|dlopen failed|MiCamAlgoInterfaceJNI"`
blocked_on: none

## Result
- Output: /home/starlight/.cache/work/axion_miuicamera-FIXED4.apk
  - size 514,442,944 B
  - sha256 8cd735a4a8bfd1378432bb5510e76b17f8c07b3262973231c6efb8be755ba3e9
  - 4811 entries, 58 lib/arm64-v8a libs (was 57)
- New entry: lib/arm64-v8a/libgui_shim_miuicamera.so, ZIP_STORED, 10,656 B, CRC b498aa0
  - data offset 513,572,864 (mod 4096 = 0)
  - extracted bytes sha256 b993a31cdd4fb383b20daaf0dd0f79251faa1730a9b59e48af5702d90b03db58 (matches source)
  - ELF64 AArch64 DYN, "for Android 36", p_align 0x1000, DT_NEEDED libc++/libc/libm/libdl only
  - exports exactly one symbol: _ZN7android18BnProducerListener16onBufferDetachedEi (4-byte `ret` stub)
- Entry diff vs FIXED3: added=[libgui_shim_miuicamera.so], removed=[], changed=[META-INF/MANIFEST.MF, META-INF/OVERLAY.RSA, META-INF/OVERLAY.SF]
- All 4810 pre-existing entries byte-identical (CRC + file_size + compress_type compared)
- All 58 bundled .so are ZIP_STORED and 4096-byte aligned (required: manifest has extractNativeLibs=false)

## Load path
- AndroidManifest: package com.android.camera, versionName 4.5.003000.2, minSdk 29, targetSdk 31, compileSdk 30, extractNativeLibs=false
- smali_classes2/com/xiaomi/engine/MiCamAlgoInterfaceJNI.smali: LIB_NAME = "camera_algoup_jni.xiaomi";
  <clinit> calls System.loadLibrary("camera_algoup_jni.xiaomi") inside a try/catch(UnsatisfiedLinkError)
  that logs "can not load library:camera_algoup_jni.xiaomi : <stacktrace>" and swallows it.
  => name maps to libcamera_algoup_jni.xiaomi.so (verified: that .so exports all 12
     Java_com_xiaomi_engine_MiCamAlgoInterfaceJNI_* entry points, incl. _init). No smali change needed.
- Consequence of the catch: a failed loadLibrary does NOT surface at class-init; the app later calls
  init() and gets "No implementation found for …MiCamAlgoInterfaceJNI.init(String)". That is exactly
  the reported symptom, so the real dlopen cause must be read from the "can not load library" log line.

## Dependency audit (libcamera_algoup_jni.xiaomi.so DT_NEEDED, minus bionic/NDK)
- Platform libs it needs: libandroid, libandroid_runtime, libbase, libbinder, libcamera_client,
  libcamera_metadata, libcutils, libgui, liblog, libmedia_jni_utils, libnativehelper,
  libnativewindow, libui, libutils, libvndksupport, android.hidl.token@1.0-utils, libc++.so
- libc++.so is bundled in the APK; the rest must exist in /system/lib64 on the ColorOS target.
- Highest-risk ones on a ColorOS 17 (Android 16/17) base: libmedia_jni_utils.so and
  android.hidl.token@1.0-utils.so (framework-private, subject to removal), then libgui.so /
  libui.so ABI (see vtable note below).
- NOT verifiable on host: roms/coloros/base only holds an OTA zip with payload.bin (10.5 GB);
  there is no extracted ColorOS system tree on this machine and only ~1.1 GB free on /.
  Presence of these libs on the target must be checked on-device.
- Remaining DT_NEEDED of libgui_shim_miuicamera.so itself: libc++.so (bundled), libc.so, libm.so,
  libdl.so — all satisfied.

## Residual risk
- The shim only supplies the one symbol ColorOS libgui lacks. If libgui's BnProducerListener vtable
  layout differs, a virtual call could land on the wrong slot. The shim's implementation is a no-op
  `ret`, so buffer-detach notifications are dropped rather than handled.
- shim p_align is 4096, fine for sweet (4 KB pages); it would not load on a 16 KB-page device.

## Log
- 2026-11-01 verified FIXED3 = 514,430,571 B, sha256 a52bd190…01f5, 4810 entries, no dupes, no shim, no zip comment
- 2026-11-01 shim source = 10,656 B, sha256 b993a31c…db58 (matches brief)
- 2026-11-01 rebuilt with /tmp/opencode/rebuild_apk.py -> FIXED4-unsigned.apk 513,927,216 B (drops FIXED3's 503 KB signing block), "copied 4810 entries, appended …", 0.87 s
- 2026-11-01 entry diff unsigned vs FIXED3 -> added=[lib], removed=[], changed=[] (all 4810 identical)
- 2026-11-01 `zipalign -f -p 4` -> FIXED4-aligned.apk 514,048,096 B, exit 0 (0.25 s; +120,880 B of page padding)
- 2026-11-01 `apksigner sign --ks keys/overlay.jks --ks-key-alias overlay --out axion_miuicamera-FIXED4.apk` exit 0 (2.5 s)
- 2026-11-01 `zipalign -c -p 4` exit 0; `apksigner verify --verbose` -> Verifies, v3 true, v1/v2 false (same profile as FIXED3)
- 2026-11-01 `unzip -t -q` -> "No errors detected in compressed data"
- 2026-11-01 58/58 bundled .so STORED + offset%4096==0 (shim off 513,572,864; algoup off 513,425,408)
- 2026-11-01 copied signed APK to /home/starlight/.cache/work/axion_miuicamera-FIXED4.apk, sha256 re-verified
- 2026-11-01 intermediates FIXED4-unsigned/-aligned deleted from /tmp (tmpfs); reproducible from FIXED3 + shim
- 2026-11-01 WARNING host disk full: / went 1.1 GB -> 76 KB free during the session. Cause is NOT this
  task: /home/starlight/.local/share/opencode is 48 G (snapshot/ 26 G, opencode.db, tmp_pack_*).
  Nothing deleted. Next agent must free space before any further APK work (needs >=1.6 GB per pass).
