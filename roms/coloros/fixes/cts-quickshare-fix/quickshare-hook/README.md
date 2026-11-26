# Starlight Quick Share Hook (LSPosed)

Status: **verified working** on the ColorOS 17 DSU (`dd89fda1`, 2026-11-08).
Quick Share opens, no crash, and the entry appears in the gallery/system share
sheet.

```
LSPosed 2.2.1 (API 102)
module package : com.starlight.quicksharehook
artifact       : artifacts/Starlight-QuickShare-Hook-v1.3.apk
sha256         : 7b4b433f1aaffd5d5ec1d5cb66a4fa49d5178bdd22c0a142bf68db3f2fa331f4
scope          : com.google.android.gms
```

## Why the GMS gate is solved with a hook

GMS 26.11.36 evaluates `com.google.android.gms.nearby.sharing.ModuleInitializer.a(Context)`
at `NearbySharingChimeraService.onCreate()`. On this device it returns false
because `hasSystemFeature("com.google.android.feature.services_updater") &&
hasSystemFeature("cn.google.services")` is true and the phenotype flag
`sharing_supports_latchsky` defaults to false. The service then logs
`Nearby sharing service is disabled. Do not instantiate Nearby Share` and
`Nearby.SHARING_API` fails with `ConnectionResult{CANCELED}`; the UI crashes.

Writes to `phenotype.db` (`flag_overrides`, experiment links) do **not** change
the value: the flag is resolved by the chimera flag registry, not the app DB.
The hook replaces the method result instead.

## The two bugs that made the first hook fail

1. `NoClassDefFoundError: Lcom/starlight/quicksharehook/Hook$1;`
   The anonymous `XC_MethodReplacement` inner class was not included in
   `classes.dex`. Run `d8` over **every** compiled `.class`, not only
   `Hook.class`.
2. `NoSuchMethodError: No static method findAndHookMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;`
   The hand-written API stub declared `Object` as the return type. The real
   Xposed API returns `XC_MethodHook.Unhook`, and the return type is part of
   the JVM descriptor. The stub in `stubs/` now matches.

Both failures are visible only in the LSPosed log (`Modules Logs`), not in
`adb logcat`.

## Install

```sh
adb install -r artifacts/Starlight-QuickShare-Hook-v1.3.apk
# LSPosed Manager > Modules > Starlight Quick Share Hook
#   Enable module  = ON
#   Scope          = Google Play services (com.google.android.gms)
adb shell am force-stop com.google.android.gms
adb shell am start -n com.google.android.gms/.nearby.sharing.unified.UnifiedActivity
```

GMS re-enables its own sharing components once the hook returns true
(`SetupWizardActivity`, `ReceiveActivity`, `ReceiveSurfaceService`,
`NotificationActionActivity`, `GcmBroadcastReceiver`). If the activity is
disabled on first boot, `pm enable` it once:

```sh
adb shell pm enable com.google.android.gms/.nearby.sharing.main.MainActivity
adb shell pm enable com.google.android.gms/.nearby.sharing.unified.UnifiedActivity
adb shell pm enable com.google.android.gms/.nearby.sharing.SharingSliceProvider
```

## Verify

```sh
# hook applied (LSPosed log, Modules Logs search "StarlightQSHook")
StarlightQSHook: hook installed
StarlightQSHook: forced ModuleInitializer.a() = true

# no crash on launch
adb logcat -d -b all | grep -E "FATAL|Nearby.SHARING_API"   # empty

# share-sheet target resolves
adb shell cmd package query-activities --brief -a android.intent.action.SEND -t image/jpeg \
  | grep nearby.sharing.main.MainActivity

# UI
# Quick Share -> "You'll appear as <device>", "Ready to receive", Send/Receive tabs
```

Verified screenshots from the session: Quick Share UI, and the system share
sheet showing the Quick Share icon next to Nekogram/Photos/Breeno.

## Notes / limits

- `XposedBridge.log` output goes to the LSPosed log only. Grep `adb logcat`
  for `LSPosedFramework` if the module writes with a `TAG` that LSPosed mirrors.
- The GMS `persistent` process still logs
  `Stopping scanning/advertising because Nearby Sharing is disabled` from its
  own runtime-state path. The UI and the share target work regardless; that
  line is cosmetic on this build.
- The module is marked `legacy` in LSPosed Manager because it uses the classic
  `IXposedHookLoadPackage` API. That is expected.
- Do not ship a Quick Share entry without this module: GMS hides/disables the
  components and the entry either disappears or crashes.

## Rebuild

```sh
BUILD_TOOLS=/path/to/android-15 \
ANDROID_JAR=/path/to/android.jar \
KS=/path/to/debug.keystore \
./build.sh
```

`build.sh` compiles the stubs, compiles `Hook.java`, dexes every class
(including `Hook$1`), packages the binary manifest + stored `resources.arsc`,
zipaligns and signs. It prints the SHA-256 of the result.
