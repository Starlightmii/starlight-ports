# ds-flash-cam-gate — MiuiCamera device-model gate

## State
task: ds-flash-cam-gate
status: done
last_verified: |
  sha256sum /home/starlight/.cache/work/axion_miuicamera-FIXED.apk
    -> c61a927c1e7d0735a718cfd13db5b683f8a93f0c899678f6e4bc658a11c91eed
  apksigner verify -> Verifies (v3 scheme true)
  zipalign -c -p 4 -> Verification succesful
  apktool d output -> ok; package="com.android.camera"; Sweetin class present
  zip content diff vs original -> only classes.dex + META-INF differ
  smali diff vs original -> only 3 files (2 patched + pre-existing onTimerFinish)
next_step: device test only (sideload + cold start)

## Root cause (verified by reading smali)
- Device.<clinit>: OooO0O0.OooO00o = android.os.Build.DEVICE
- OooO00o.<init> -> OoooO00() (Build.DEVICE + suffix) -> Feature.OooO0O0(name)
- Feature.OooO0O0: Class.forName("com.mi.device." + Capitalize(name));
  exception -> static OooO00o:Z = 1 ("unsupported")
- Feature.OooO00o()Z -> proxy o000OOo0() -> Camera.createActivity sends
  MSG 0xb -> ActivityHandler pswitch_1 -> dialog type 4 -> exit_version_hint
- Port reports ro.product.device=OP6113L1 -> com.mi.device.Op6113l1 missing.

## Log
- 07:51 verified input sha256 21de5c4c...cd04c (matches prompt)
- 07:52 traced 0x7f100010 -> only CameraExitHintDialogFragment.setText
- 07:53 traced mType=4 producer (ActivityHandler 0xb) and only sender
  (Camera.createActivity const/16 v1, 0xb)
- 07:54 patched OooO00o.<init> (const-string "sweetin") + OooO00o()Z (const 0)
- 07:55 built/align/sign v1 of FIXED (found classes2/3 recompressed by apktool)
- 07:56 restored Util.showErrorScreen stock body (prompt said "reverted",
  tree still had return-void)
- 07:58 diff vs original decode: 3 smali files only
- 08:01 zip-level pass: kept original classes2.dex/classes3.dex/4 drawables
  byte-identical; rebuilt, zipalign -p 4, apksigner (overlay.jks)
- 08:02 final decode/diff + signature verification done

## Files
- /home/starlight/.cache/work/axion_miuicamera-FIXED.apk (deliverable)
- /home/starlight/.cache/work/axion_miuicamera_dec (patched working tree)
- REPORT.md (this folder)
