# MiuiCamera (AxionOS) device-model gate — root cause and fix

Input APK : `/home/starlight/.cache/work/axion_miuicamera.apk`
            sha256 21de5c4c6e57883a2c3f76c6743c6a9cf8841b3f0f79e1abf2576dee959cd04c
Output APK: `/home/starlight/.cache/work/axion_miuicamera-FIXED.apk`
            sha256 c61a927c1e7d0735a718cfd13db5b683f8a93f0c899678f6e4bc658a11c91eed
            size   108,137,360 B (original 108,368,332 B)

## Exact trigger chain (all verified in the decoded tree)

1. `smali/OooO0O0/OooO0Oo/OooO00o/OooO0O0.smali` (`Device.<clinit>`, line 1)
   `OooO0O0.OooO00o = android.os.Build.DEVICE`  ← the runtime device name.
2. `smali/OooO0O0/OooO0Oo/OooO00o/OooO00o.smali` `.<init>`
   calls `OoooO00()` (= Build.DEVICE + region/"p"/"_pro" suffix) and then
   `LOooO0OO/OooO0O0;->OooO0O0(String)`.
3. `smali/OooO0OO/OooO0O0.smali` `OooO0O0(String)`:
   `Class.forName("com.mi.device." + Capitalize(name))`.
   - success -> `sput-boolean 0, LOooO0OO/OooO0O0;->OooO00o:Z`  (supported)
   - `ClassNotFoundException|IllegalAccessException|InstantiationException`
     -> `sput-boolean 1, ...->OooO00o:Z`                         (UNSUPPORTED)
4. `LOooO0OO/OooO0O0;->OooO00o()Z` returns that flag; the proxy
   `OooO00o.o000OOo0()Z` returns it unchanged.
5. `smali/com/android/camera/Camera.smali` `createActivity(Bundle)` (~line 5486):
   `if o000OOo0() != 0` -> `mHandler.sendEmptyMessage(0xb)`
   (0xb = `ActivityBase.MSG_APK_VERSION_EXCEPTION`).
6. `smali/com/android/camera/ActivityBase$ActivityHandler.smali` `handleMessage`
   packed-switch case 0xb (`:pswitch_1`):
   builds `CameraExitHintDialogFragment`, `setErrorType(4)`, adds it, logs
   "on APK version error, finish activity after 3 seconds".
7. `CameraExitHintDialogFragment.setText(int)`: `mType == 4` -> plurals
   `exit_version_hint` (0x7f100010) = "The Camera version you're using isn't
   compatible with your device model ... Uninstall Camera updates and try again."

Why it fires on this port: the ColorOS 17 base still reports
`ro.product.device=OP6113L1` (OnePlus donor, see
`roms/coloros/logs/2026-10-29-coloros17-sweet-v1-port-analysis.md:234`), so
`Build.DEVICE=OP6113L1` -> `Class.forName("com.mi.device.Op6113l1")` ->
ClassNotFoundException -> gate trips. `com.mi.device.Sweetin`/`Sweet`/
`Sweet_pro`/`Sweetin_pro` all exist inside the APK.

Second consequence of the same flag: `Camera.setupCamera`, `onResume`'s
`checkPermissionAndCTA` and `CameraAppImpl.generateWatermarkCache` also
early-return on it, so bypassing only the dialog would leave a dead camera.

## Patch (2 methods, both in classes.dex)

### 1. `smali/OooO0O0/OooO0Oo/OooO00o/OooO00o.smali` — `<init>()V`
BEFORE
```
    .line 3
    invoke-virtual {p0}, LOooO0O0/.../OooO00o;->OoooO00()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LOooO0OO/OooO0O0;->OooO0O0(Ljava/lang/String;)Lcom/mi/device/Common;
```
AFTER
```
    .line 3
    const-string/jumbo v0, "sweetin"

    invoke-static {v0}, LOooO0OO/OooO0O0;->OooO0O0(Ljava/lang/String;)Lcom/mi/device/Common;
```
Effect: the proxy always loads `com.mi.device.Sweetin` (the correct sweetin
capability table), so the "unsupported" flag is never set. This also matches
goal.md §3.1 (`ro.product.device=sweetin`), so it is a no-op once the v2
identity lands.

### 2. `smali/OooO0OO/OooO0O0.smali` — `OooO00o()Z`
BEFORE
```
    .line 1
    sget-boolean v0, LOooO0OO/OooO0O0;->OooO00o:Z

    return v0
```
AFTER
```
    .line 1
    const/4 v0, 0x0

    return v0
```
Effect: belt-and-braces — the "device unsupported" boolean can never be true,
so no code path (dialog, setupCamera, watermark cache) can be gated on it even
if a future device name fails to resolve.

### Pre-existing patch left in place
`CameraExitHintDialogFragment.onTimerFinish()` is still `return-void` (from the
earlier session, per the task brief). Note: the task brief said
`Util.showErrorScreen` had been "reverted", but the working tree still had it
neutered (`return-void` at method entry). It has been restored to stock here,
so the final APK only carries the 3 diffs listed below.

## Proof of minimal change

Decoded the original APK and the output APK with the same apktool and diffed:

```
diff -rq orig/smali          out/smali          -> 3 files differ
     CameraExitHintDialogFragment.smali (pre-existing onTimerFinish patch)
     OooO0O0/OooO0Oo/OooO00o/OooO00o.smali (patch 1)
     OooO0OO/OooO0O0.smali                 (patch 2)
diff -rq orig/smali_classes2 out/smali_classes2 -> empty
diff -rq orig/smali_classes3 out/smali_classes3 -> empty
diff -rq orig/res            out/res            -> empty
```

Zip-level comparison against the original APK: identical entry set (4776),
every entry byte-identical except `classes.dex` (the 3 method edits) and
`META-INF/MANIFEST.MF` + the signature files (`CERT.*` -> `OVERLAY.*`).

## Verification performed

```
java -jar bt/apksigner.jar verify --verbose axion_miuicamera-FIXED.apk
  -> Verifies ... v3 scheme: true  (same scheme as the previously installed build)
zipalign -c -p 4 axion_miuicamera-FIXED.apk            -> Verification succesful
apktool d axion_miuicamera-FIXED.apk                    -> decodes cleanly
  package="com.android.camera"
  smali_classes2/com/mi/device/Sweetin.smali present
  res/values/plurals.xml exit_version_hint present
```

## What to test on device

1. Install `axion_miuicamera-FIXED.apk` (recovery/sideload; the cert is
   `CN=Starlight Overlay`, so it must replace the app in the same slot).
2. Cold start the camera (force-stop first — Build.* is cached per process).
3. Expect: no "isn't compatible with your device model" dialog, preview comes
   up, photo + video capture work, zoom/aux lens switch works.
4. If the preview is black but no dialog appears, that is a HAL/permission
   issue (privapp-permissions + `vendor.camera.aux.packagelist`), not this gate.
