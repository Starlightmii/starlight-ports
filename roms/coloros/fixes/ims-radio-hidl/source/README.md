# Source artifacts — IMS/VoLTE hybrid APK

These files preserve the inputs used to build the hybrid IMS APK and the
patched JNI library. They are archived here so the fix can be rebuilt without
the original working directories.

| File | Origin | md5 | sha256 |
|---|---|---|---|
| `hos4-ims.apk` | HOS4 A17 sweetin reference APK | `db4fb75cc600ebdaa408c3f5a7cab64e` | `56f103215b1aa301e65b6ecde29bb67318cba07f3f3d91d2196372fd14d44172` |
| `hos4-libimsmedia_jni.so` | HOS4 unpatched JNI lib | `4589f1c3501473c495480d98b208cac0` | `ea0f9228f9ad45af11214d68b570d4890d101b0003a1d5df3b8c38f3971875eb` |
| `libimsmedia_jni-patched.so` | HOS4 lib after `patch_lib.py`; installed as `module/files/libimsmedia_jni.so` | `39408902ca9571802101438dda251bb7` | `865b6e732ef4e185f0fbf7ce6dda4985d2da73a609a7348ba93602f5abdd1bf2` |
| `libSurfaceUtil_jni.so` | HOS4 companion JNI lib, reference only | `b4e014bff5f534ffd310f865982ebbed` | `3e897018cb7c1d16f14f557949a38ba297c6b8c3513aa391c54893c25c53aa6c` |
| `coloros-ims.apk` | Installed ColorOS 17 package, original | `6a104aa936179b1b965594e0414ead0d` | `93c199d707cd6dd908b82e3d24d7aa3bdc15f28aa858aae9b9b14c362ca1f48c` |
| `coloros-libimsmedia_jni.so` | Installed ColorOS 17 JNI lib, original | `737fe392191710493a0a237ee23b67b1` | `2775409b2270d8dd0aadd523bbde0edae3bbfa913e1ae75163f253b821c4cf28` |
| `android.hidl.manager-V1.0-java.jar` | ColorOS 17 `/system/framework` | `bd36e1782c9200725f79ac30ad23bbf4` | `6a9323f10d429016a76b3cafe75d5659b57a4ef5ba30d8178f014b001e877e8a` |
| `android.hidl.base-V1.0-java.jar` | ColorOS 17 `/system/framework` | `778b31bf04c61eb37857069f0a6bc775` | `3668f0145420b1f6cb9c85bb51dafff58da4070996231227080a5f93bb68f4a1` |
| `patch_lib.py` | HOS4 JNI patcher; verifies every offset | `7901b7bacf14a6d87ece708c16e37c5f` | `3bcd7f179ede840bb0ca3bf91222d3ccd669a4d32348b34892ca6846002b2c84` |

The final hybrid APK is `module/files/ims.apk`:

- md5 `1297a69a578e522ff0b915b1b7a51152`
- sha256 `772373671019adeea98ade6ad750e743ce918808a6d1bb882d705d1c90b24ceb`
- dex layout: HOS4 `classes.dex`, ColorOS `classes2.dex`, HIDL manager/base
  `classes3.dex`/`classes4.dex`, `TelephonyBaseUtilsStub` `classes5.dex`.

The HOS4 APK and libs are reference material from the HyperOS 4 port. The
ColorOS APK/lib and HIDL jars are device originals kept for offset and hash
verification. Nothing in this directory is flashed directly; the module binds
the final hybrid APK and patched lib after boot.
