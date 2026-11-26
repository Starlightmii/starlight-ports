# MiuiCamera — inject libcamera_algoup_jni.xiaomi.so (FIXED3)

## State
task: miuicamera-algoup-jni
status: done
last_verified: 2026-11-01 `zipalign -c -p 4 axion_miuicamera-FIXED3.apk` exit 0; `apksigner verify` exit 0 (v3, CN=Starlight Overlay); zip diff vs FIXED2 = +1 lib + 3 META-INF sig files only
next_step: none (device test: install FIXED3, open camera, check MiCamAlgoInterfaceJNI.init ULE gone)

## Result
- Output: /home/starlight/.cache/work/axion_miuicamera-FIXED3.apk
  - size 514,430,571 B
  - sha256 a52bd19019fb2086edeb7432ad4d70a1c7a9c16fa647b3a04d9fe4f6f33901f5
  - 4810 entries, 57 lib/arm64-v8a libs (was 56)
- New entry: lib/arm64-v8a/libcamera_algoup_jni.xiaomi.so, Stored, 146,417 B, CRC f2d15aae
  - extracted bytes sha256 = e47a5b37d4a2f12c36276e53324b46f711429764b1a7c8748936e72ccc0ce997 (matches source)
  - exports Java_com_xiaomi_engine_MiCamAlgoInterfaceJNI_init (and 11 other JNI entry points)
- Entry diff vs FIXED2: added=[libcamera_algoup_jni.xiaomi.so], removed=[], content_changed=[META-INF/MANIFEST.MF, META-INF/OVERLAY.RSA, META-INF/OVERLAY.SF]
- All 4809 pre-existing entries byte-identical (file_size + CRC compared)

## Log
- 2026-11-01 verified /home/starlight/.cache/work/libcamera_algoup_jni.xiaomi.so = 146417 B, sha256 e47a5b37d4a2f12c36276e53324b46f711429764b1a7c8748936e72ccc0ce997, ELF64 AArch64 DYN, Android 33
- 2026-11-01 FIXED2.apk: 514270737 B, 4809 entries (2535 Stored / 2274 Deflate), no duplicate names, no archive comment
- 2026-11-01 FIXED2 already aligned (-p 4) and signed by CN=Starlight Overlay (sha256 2713bcfc...a062b)
- 2026-11-01 disk: 2.6G free on / — build intermediates sequentially, delete as we go
- 2026-11-01 rebuilt entries into FIXED3-unsigned.apk with /tmp/opencode/rebuild_apk.py (rewrites each entry with its original method/date/attrs, drops old APK signing block, appends lib as ZIP_STORED) -> "copied 4809 entries, appended ...", 1.3 s
- 2026-11-01 `zipalign -f -p 4` unsigned -> aligned, exit 0, 66 s; unsigned deleted
- 2026-11-01 `apksigner sign --ks keys/overlay.jks ... --out axion_miuicamera-FIXED3.apk` exit 0, 97 s (+ .idsig)
- 2026-11-01 `zipalign -c -p 4` FIXED3 exit 0; `apksigner verify --verbose` -> Verifies, v3 true, v1/v2 false (same scheme profile as FIXED2)
- 2026-11-01 `unzip -t -q` FIXED3 -> "No errors detected in compressed data" (exit 0)
- 2026-11-01 risk noted: lib NEEDED libgui_shim_miuicamera.so; that lib exists in Axion ax_system.img but was NOT injected into the APK and is unverified on the ColorOS target. If it is missing on device, dlopen fails before init.
