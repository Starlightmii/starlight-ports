# TelephonyBaseUtilsStub

The HOS4 IMS APK references the MIUI-only
`android.telephony.TelephonyBaseUtilsStub` class. It is absent from every
ColorOS framework jar, so the hybrid APK crashes in
`ImsServiceStateReceiver.updateHDIcon` with `NoClassDefFoundError` unless the
class is supplied.

The stub returns `true` only for a caller in
`org.codeaurora.ims.ImsServiceStateReceiver` (skip the MIUI HD-icon path) and
`false` for the other callers (keep the normal non-MIUI IMS paths).

Built with D8 from R8 8.10.24:

```sh
java -cp r8.jar com.android.tools.r8.D8 \
  --min-api 30 --output stubdex stubclasses/android/telephony/TelephonyBaseUtilsStub.class
```

The resulting `classes5.dex` is bundled inside `module/files/ims.apk`.
