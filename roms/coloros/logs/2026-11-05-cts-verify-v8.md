# 2026-11-05 — V8 CTS verification & remaining-gate diagnosis

## State
task: cts-verify-v8
status: done
device: dd89fda1 (sweetin, V8 DSU, uid=0 root, no su)
build: CP2A.260605.016 Starlight build (Android 17 / SDK 37)
mode: read-only (no fixes applied; diagnostic GSA restart + root service trigger only)
last_verified:
- `cmd overlay lookup android android:string/config_defaultContextualSearchPackageName` -> com.google.android.googlequicksearchbox
- `settings get secure contextual_search_package` -> com.google.android.googlequicksearchbox (39 chars, user 0)
- `service list | grep contextual_search` -> `96 contextual_search: [android.app.contextualsearch.IContextualSearchManager]`
- `getprop ro.build.version.sdk` -> 37; `ro.oplus.image.system_ext.area` -> exp
- fresh GSA process (pid 25374, 11:20:05) after the setting was in place -> no `cacj` "no invocation type" line
- root `app_process` trigger `startContextualSearch(1, null)` -> `START_OK entrypoint=1`; GSA `LensientActivity` task 19 visible/resumed with `has extras`
- SystemUI requested/granted permissions -> no `ACCESS_CONTEXTUAL_SEARCH`; privapp XML grants it to `com.android.systemui`
- SystemUI trigger classes -> empty stub; launcher proxy -> no `invokeContextualSearch`
next_step: hand off v9 build fix (real SystemUI trigger + manifest permission); not applied here

## Verdict
V8 platform plumbing (config string, secure setting, service 96, exp area, feature XML)
is correct. The gesture still cannot start Circle-to-Search because the SystemUI
circle-to-search implementation is an **empty stub** and SystemUI does not **request**
`ACCESS_CONTEXTUAL_SEARCH` (the existing privapp grant is therefore inert). The
alternate keyboard/meta path is also dead: the launcher's bundled `ILauncherProxy`
does not declare `invokeContextualSearch`.

GSA is **not** the remaining blocker. With the setting present, `cacj`'s
"no invocation type" does not reproduce. On SDK 37 the only offered invocation type
is `CONTEXTUAL_SEARCH_SERVICE`, gated solely by
`contextual_search_package == GSA package`. No phenotype/DeviceConfig eligibility
flag needs to be set.

## Evidence

### 1. Platform config / service (read-only)
```
cmd overlay lookup android android:string/config_defaultContextualSearchPackageName
  -> com.google.android.googlequicksearchbox
settings get secure contextual_search_package
  -> com.google.android.googlequicksearchbox
service list | grep contextual_search
  -> 96  contextual_search: [android.app.contextualsearch.IContextualSearchManager]
getprop ro.build.version.sdk      -> 37
getprop ro.oplus.image.system_ext.area -> exp
```
`dumpsys contextual_search` is empty; `cmd contextual_search` only exposes
`set temporary-package` / `set token-duration`.

### 2. GSA availability gate (`cacj` / `cadi` / `cadh`)
Decompiled from `/my_product/priv-app/Velvet/Velvet.apk` (16.36.43.sa.arm64,
versionCode 301597491, targetSdk 36; `defpackage.cacj`, classes2.dex):

`cacj.b()`:
```java
if (!ghw.f() && !cadiVar.e && cadh.b(cadiVar.b)) add(cadg.CS_HELPER);
if (cadiVar.a()) add(cadg.CONTEXTUAL_SEARCH_SERVICE);
if (list.isEmpty()) log("Omnient is not available - no invocation type");
```
`ghw.f()` = SDK_INT >= 35 -> true on SDK 37, so the `CS_HELPER` branch is dead.

`cadi.a()`:
```java
if (!ghw.f()) return false;
return Objects.equals(context.getPackageName(),
    Settings.Secure.getString(cr, "contextual_search_package"));
```
(`fngz.f` is `Objects.equals`, verified.)

Feature checks:
- `cadh.a()` = `hasSystemFeature("android.software.contextualsearch")`
  || `hasSystemFeature("com.google.android.feature.CONTEXTUAL_SEARCH")` -> true
- `cadh.b()` = `hasSystemFeature("android.software.contextualsearch")` -> false
  (feature absent)

`cacj.a()` ordering: system-feature check (`cadi.b()`) -> `cade.a()`
(canInvokeOmnient) -> `b()` (invocation type) -> long-press checks -> work profile
-> `cadl` (default search provider). Because the observed V8 log was
"no invocation type", `cade.a()` must have passed at that time; no GSA
device/eligibility flag is missing.

Fresh-process test after the setting was in place:
```
am force-stop com.google.android.googlequicksearchbox
am start -W -a android.app.contextualsearch.action.LAUNCH_CONTEXTUAL_SEARCH \
  -n com.google.android.googlequicksearchbox/...ContextualSearchServiceEntrypoint
-> GatewayActivity, WARM
logcat (pid 25374, 11:20) -> no " cacj " line, no "Omnient is not available"
```
The known-state single occurrence predates the current setting; logcat has since
rotated, so the line itself is no longer retrievable.

### 3. SystemUI trigger is stubbed
- `OplusCircleToSearchManagerEx` (classes2) is itself a no-op base:
  `interceptStartAssistInternal(Bundle)->false`, `registerObservers(Runnable)` no-op,
  `updateInsetsTouchability(...)->false`.
- `OplusCircleToSearchManagerExImpl` (classes4) is an **empty final subclass** with
  no methods.
- Dagger `case 1683` unconditionally returns `new OplusCircleToSearchManagerExImpl()`
  (no feature flag selects a real implementation).
- `AssistManagerImpl.beforeStartAssistInternal` line 87:
  ```java
  if (zIsLockDeviceMode || this.circleToSearchManager.interceptStartAssistInternal(bundle)) return;
  ```
  The stub returns false, so the code falls through to legacy assistant invocation.
- SystemUI dex contains **zero** occurrences of `startContextualSearch`,
  `ContextualSearchManager`, `getContextualSearchIntent`, or
  `startContextualSearchForApp`.

### 4. Permission state
- `dumpsys package com.android.systemui` requested permissions: no
  `ACCESS_CONTEXTUAL_SEARCH` (granted permissions also absent).
- `/system_ext/etc/permissions/privapp-permissions-oplus-common.xml` grants
  `android.permission.ACCESS_CONTEXTUAL_SEARCH` to `com.android.systemui`
  (line 315, inside the block starting line 244), but a privapp allowlist entry
  only grants permissions the app actually requests -> currently inert.
- The permission is `signature|privileged`; a real SystemUI call needs the
  manifest `<uses-permission>` added.

### 5. Keyboard/meta path also dead
`SysUIKeyGestureEventInitializer$registerKeyGestureEventHandlers$1` handles key
gesture types 90/85 by calling:
```java
this.this$0.launcherProxyService.getProxy()
    .invokeContextualSearch(11, (ContextualSearchConfig) null);
```
SystemUI's `ILauncherProxy` declares `invokeContextualSearch` (transaction 41), but
the launcher's bundled `ILauncherProxy` (classes2/classes4) does **not**, and the
launcher dex has 0 occurrences of `invokeContextualSearch`. The launcher has only
visual circle-to-search classes (`OplusHideNavHandleController`, etc.); no CTS call.

### 6. Correct service path works when called by a permission holder
Root `app_process` trigger (temp dex, removed afterwards):
```
CLASSPATH=/data/local/tmp/ctstrigger.dex app_process /system/bin com.example.CtsTrigger 1
-> binder=android.os.BinderProxy@51fa31
-> mgr=android.app.contextualsearch.IContextualSearchManager$Stub$Proxy@8a516
-> START_OK entrypoint=1
```
Result: `ContextualSearchManagerService.startContextualSearch(1, null)` uses
`ContextualSearchConfig.DEFAULT_CONFIG` (CSMS line 448), builds the intent with the
service-side screenshot/token, and launches GSA `LensientActivity`
(Task #19, visible/resumed, `Intent { ... (has extras) mCallingUid=10209 }`).
No Lensient/omnient error lines.

Direct `am start` of the app's own `ContextualSearchServiceEntrypoint` is **not**
equivalent: it resolves to `GatewayActivity` without the service screenshot/token
and closes. V7 already established that the "Circle to Search isn't available"
string maps to `*_error_title_screenshot_missing`.

## Root cause
The system never calls `ContextualSearchManager.startContextualSearch` from the
gesture:
1. Primary: `OplusCircleToSearchManagerExImpl.interceptStartAssistInternal` is an
   empty stub (and the base class is also no-op); Dagger injects it unconditionally,
   so `AssistManagerImpl` falls through to the legacy assistant.
2. Secondary: the keyboard/meta path calls `ILauncherProxy.invokeContextualSearch`,
   which the launcher's interface/implementation does not provide (version mismatch).
3. A real trigger would also need SystemUI to request `ACCESS_CONTEXTUAL_SEARCH`
   (the privapp grant exists but is inert).

The GSA `cacj` "no invocation type" was a pre-setting artifact. The necessary
`contextual_search_package` value is present now, and on SDK 37 the service path is
the only invocation type GSA offers. No GSA phenotype/DeviceConfig flag is required.

## Recommended fix (v9, build-side)
1. **SystemUI manifest**: add
   `<uses-permission android:name="android.permission.ACCESS_CONTEXTUAL_SEARCH"/>`.
   The existing `privapp-permissions-oplus-common.xml` grant for
   `com.android.systemui` then becomes effective.
2. **Real trigger**: replace the empty `OplusCircleToSearchManagerExImpl` with an
   implementation whose `interceptStartAssistInternal(Bundle)` returns `true` and
   calls:
   ```java
   getSystemService(ContextualSearchManager.class)
       .startContextualSearch(ContextualSearchManager.ENTRYPOINT_LONG_PRESS_NAV_HANDLE, // 1
                              ContextualSearchConfig.DEFAULT_CONFIG);
   ```
   (wrap in try/catch and log; keep `registerObservers` / `updateInsetsTouchability`
   behavior conservative). The base `OplusCircleToSearchManagerEx` may also need the
   real OPLUS implementation restored; the current base is a no-op, not just the impl.
3. **Keyboard/meta path (secondary)**: update the launcher's bundled
   `ILauncherProxy` to the SystemUI version and implement
   `invokeContextualSearch(11, config)` by calling `startContextualSearch(11, config)`,
   adding the launcher to the privapp grant + manifest; or remove the key-gesture
   branch if the launcher path is not wanted.
4. **Setting persistence**: keep `settings put secure contextual_search_package
   com.google.android.googlequicksearchbox` (already present on this DSU). For a clean
   flash, seed it in the ROM's settings defaults/boot script so GSA's first check
   sees it; otherwise the first `cacj` check can log "no invocation type".
5. **Verification after flashing**: long-press the nav handle -> CTS overlay
   (`LensientActivity`) with screenshot; no `cacj` "no invocation type"; SystemUI uid
   is the caller of `startContextualSearch`.

## Actions taken / caveats
- Read-only checks; no settings or files were modified by this task.
- Diagnostic actions (ephemeral, no persistent change): `am force-stop` of GSA at
  11:20, a direct `am start` of the GSA entrypoint, and a root `app_process` service
  trigger at 11:25. The temp dex was removed from `/data/local/tmp`.
- No reboot, no flash, no `gsi_tool`, no `/data` writes.
- Logcat rotated during the session, so the original single `cacj` line could not be
  re-read; the conclusion is based on the decompiled gate + fresh-process test.

## Log
- 11:04 baseline reads: overlay/setting/service/sdk/area all correct.
- 11:05-11:12 pulled/decompiled SystemUI, launcher, Velvet; found empty stub,
  unconditional Dagger case 1683, GSA `cacj`/`cadi`/`cadh` gates.
- 11:20 force-stopped GSA, relaunched entrypoint; fresh pid 25374; no `cacj` line.
- 11:22 confirmed SystemUI requested perms omit CTS; privapp grant present.
- 11:24 confirmed launcher `ILauncherProxy` lacks `invokeContextualSearch`.
- 11:25 root trigger -> `START_OK entrypoint=1`; LensientActivity task 19 visible.
- 11:26 removed temp dex; wrote this report.
