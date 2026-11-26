# 2026-09-09 — HyperOS 4 IMS/VoLTE JNI fix v1.2

- **Agent:** original Starlight work, archived by opencode
- **ROM:** HyperOS 4 sweetin (Android 15) port
- **Component:** IMS / VoLTE / incoming calls / SMS
- **Artifact:** `Sweetin-IMS-VoLTE-Fix-v1.2.zip` and
  `Sweetin-IMS-VoLTE-Fix-recovery-v1.2.zip`
- **Status:** archived-verified; this is not the ColorOS 17 fix.

## Root cause

The HyperOS 4 port shipped a current `ims.apk` whose Java classes live under
`com.qualcomm.ims.vt.ImsMedia`, but an older `libimsmedia_jni.so` that still
looked up `ImsVtRequestJni` and `ImsVtCallBackJni`. `JNI_OnLoad` failed, the
`org.codeaurora.ims` process crash-looped about every 2 seconds, and IMS never
registered.

## Fix

Nine exact-length `.rodata` string edits in `libimsmedia_jni.so`, replacing the
legacy JNI names with `ImsMedia`/`ImsMedia$STREAM` and updating the matching
signature and log strings. No offsets shift. `patch_lib.py` asserts the expected
bytes at every offset and verifies the output length.

The KSU/Magisk module overlays the patched lib and includes a post-fs-data bind
fallback for "Umount modules" setups. The recovery ZIP writes the patched lib
directly to `/system_ext/lib64/libimsmedia_jni.so`, backs up the original as
`.orig`, and verifies the md5.

## Verification (original report)

- IMS process uptime exceeded 3 hours (previously died about every 2 seconds).
- IMS PDN connected with MMTEL capability.
- VoLTE HD icon appeared.
- Incoming calls and SMS were restored on Vi India.
- All 26 `RegisterNatives` signatures in the patched lib were cross-checked
  against the 29 native declarations in the shipped APK; zero mismatches.
- Recovery installer backs up the original and aborts cleanly on a read-only
  filesystem.

## Artifacts

- `Sweetin-IMS-VoLTE-Fix-v1.2.zip`
  sha256 `b4f4e2b8cd23cab1a92385ea353d023bcf4e622b8774372277d2c56a09532b1c`
- `Sweetin-IMS-VoLTE-Fix-recovery-v1.2.zip`
  sha256 `5318fb1cb3ff29eacf1c8abbd31c4ac06d41c485e18677439e8206d3808a9777`
- `source/libimsmedia_jni-patched.so`
  sha256 `865b6e732ef4e185f0fbf7ce6dda4985d2da73a609a7348ba93602f5abdd1bf2`

## Archive note

Copied from `/home/starlight/imsfix` on 2026-10-28. Raw diagnostic logs
(`bootlog.txt`, `crashbuf.txt`, `live.log`, etc.) remain outside the repository;
they may contain subscriber identifiers and were not copied. The ColorOS 17
port reuses the same patched lib inside the hybrid APK module at
`roms/coloros/fixes/ims-radio-hidl/`.
