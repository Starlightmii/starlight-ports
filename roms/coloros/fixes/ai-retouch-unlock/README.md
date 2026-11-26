# AiRetouchUnlock (TASK-018)

Unlocks the ColorOS Gallery "AI retouch" (AI修图师) entry on the sweetin
ColorOS 17 port.

## What the asset is

`My Collected data/AiRetouchUnlock_1.0.apk`
(4,171,292 B, sha256
`5f4d3ff76814407ef593ce4c40ae346ef566d3baf3567003b7024c804c573eb1`)
is an **LSPosed/Xposed module**, not a core patch and not a Magisk/KSU module.

| Field | Value |
|---|---|
| package | `com.panl.hook.airetouchunlock` |
| version | 1.0 (versionCode 1) |
| min / target / compile SDK | 35 / 37 / 37 |
| label | AI修图师解锁 |
| module entry | `assets/xposed_init` -> `io.github.airetouchunlock.MainHook` |
| scope | `com.coloros.gallery3d` only |
| description | 强制开启相册「AI修图师」，取消机型/系统限制 |

It carries its own DexKit native libs (`lib/*/libdexkit.so`) because it locates
obfuscated gallery methods at runtime. It makes **no** system-file, prop, or
config changes.

### How the hook works

1. In the gallery process it finds a no-arg boolean method whose body uses
   `os.graphic.gallery.photoeditor.ai_retoucher` and forces it to `true`
   (fallback anchor: the log string `[isSupportAiRetouch] unsupported,
   osVersion:`).
2. It hooks the `OtherSystemStorage` config dispatcher; when the requested key
   maps to `feature_is_support_ai_retouch`, it forces the result to `true`.

Both targets were confirmed in the tree gallery APK
(`my_stock/priv-app/OppoGallery2/OppoGallery2.apk`, 375,452,138 B):

- `com/oplus/gallery/framework/abilities/config/storage/OtherSystemStorage.java:3619`
  — gate constructed with the feature string;
- `:3694` — the `[isSupportAiRetouch] unsupported, osVersion:` log;
- `:7181` — `feature_is_support_ai_retouch` -> `U1()` -> `M3.getValue()`.

The gate itself requires **all** of:

- `d4t.b(39)` — `OplusBuild.getOplusOSVERSION() >= 39`;
- `vm4.f()` — `ro.product.first_api_level > 34`;
- `is_product_light != true`;
- a product series in {1, 6, 2, 18};
- a region in {BY, PS, SO, UA, US} (or a series/region special case).

On this device/port: `ro.product.first_api_level=30`,
`persist.sys.oplus.region=CN`, `ro.vendor.oplus.regionmark=CN`,
`ro.oplus.product.series=OnePlus_Ace_Series` — the gate fails on several
independent conditions, so no single prop or config write unlocks it safely.

## Why it is not baked into the image

- The APK is an **Xposed module**. Installed as a normal/priv app it is inert:
  nothing loads `MainHook` without an Xposed/LSPosed runtime.
- The project's current position (goal.md, TASK-020) is that official LSPosed
  supports Android <= 14 (SDK 34); this port is SDK 37. A compatible LSPosed
  must be found/installed at runtime first.
- The alternative image-level fix would be a core patch of a 375 MB gallery
  APK (dex edit + re-sign + stale oat invalidation) or a multi-prop spoof
  (first_api_level + region + product_series) with Play/GMS side effects.
  Neither is small or safe. Size is not the blocker — functionality is.
- `OppoGallery2` is left untouched, so the gallery still opens normally.

Tree size is unchanged (`du -sk /data/DNA/DNA_V2_FINAL` = `10823032` KiB).

## Install after the ROM boots

Prerequisites: KernelSU root and a working LSPosed build for the ROM's SDK.

```bash
# 1. Install the module as a user app (no reboot, no image change)
roms/coloros/fixes/ai-retouch-unlock/install-after-boot.sh

# 2. Activate it
#    Open the LSPosed manager -> Modules -> AiRetouchUnlock -> enable.
#    Set its scope to com.coloros.gallery3d only.
#    Force-stop Gallery (or reboot once, when the owner approves).
```

The installer defaults to serial `dd89fda1` and the source APK path above; both
can be overridden:

```bash
install-after-boot.sh [serial] [apk-path]
```

### Verify

```bash
adb -s dd89fda1 shell pm list packages | grep com.panl.hook.airetouchunlock
adb -s dd89fda1 shell am force-stop com.coloros.gallery3d
adb -s dd89fda1 shell monkey -p com.coloros.gallery3d 1
adb -s dd89fda1 logcat -d | grep -E "AiRetouchUnlock|isSupportAiRetouch"
```

A successful load logs `[AiRetouchUnlock] done, hooks installed: N` (N >= 1).
Then open Gallery -> a photo -> Edit and check for the AI retouch entry.

## Caveat

The module removes the feature gate; it cannot add missing AI models or cloud
entitlements. If the port's `com.oplus.aiunit` stack lacks the resources for
sweet, the UI may appear but the action can still fail. That is a runtime
result, not an image problem.

## Rollback

```bash
adb -s dd89fda1 uninstall com.panl.hook.airetouchunlock
```

No image or system file is modified by this fix.
