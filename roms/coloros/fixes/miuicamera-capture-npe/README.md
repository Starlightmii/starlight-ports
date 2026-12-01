# MIUI Camera capture NPE fix

Two separate crashes affected the MIUI/Leica Camera 6.1 photo path on ColorOS 17:

1. `CaptureRequest.getNativeCopy()` does not exist on ColorOS. `Lzf/a;->a`
   caught the reflection failure and returned null.
2. `com.android.camera.b$b.l` dereferenced the null result:
   `ICustomCaptureResult.getTimeStamp()` -> NPE in `onCaptureCompleted`.

## Changes

- `zf/a` now constructs a fallback `ICustomCaptureResult` before reflection and
  keeps it when reflection fails.
- `fa/a$a` catches `Throwable` around `CameraMetadataNative.set` because ColorOS
  lacks the hidden `set(CaptureRequest.Key, Object)` method.
- `b$b.l` uses `if-nez p1` for its null guard. The compat14 guard used `if-eqz`,
  which returned early for every **non-null** result.

## Verification

- compat15 installed on `dd89fda1`, versionCode `1502307081`.
- App launched; video recording still works.
- No fatal and no inverted null-guard log after launch.
- Clean Photo-mode capture still pending.

## Files

- `patches/b$b.smali`
- `patches/zf-a.smali`
- `patches/fa-a$a.smali`

These are full smali snapshots from the current `smali_out` tree, not minimal
diffs.
