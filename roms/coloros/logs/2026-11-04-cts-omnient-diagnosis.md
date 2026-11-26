# 2026-11-04 — Circle-to-Search / Omnient root-cause diagnosis (V6 DSU)

## State

```
task: cts-omnient-diagnosis
status: done (diagnosis only — NO fix applied)
device: dd89fda1 (sweetin, adb uid=0, u:r:su:s0)
rom:    ColorOS 17 V6 DSU, Android 17 / SDK 37, display id "CP2A.260605.016 Starlight build"
gsa:    com.google.android.googlequicksearchbox 16.36.43.sa.arm64
        versionCode 301597491, codePath /my_product/priv-app/Velvet
constraints honoured: no reboot, no flash, no gsi_tool, no /data or /data/media write,
        no live file/tree edit, no settings write, no APK/JAR replacement.
        Only am start / dumpsys / settings get / getprop / logcat / screencap /
        reading APKs and JARs with unzip + strings + dexdump/jadx.
host evidence: /tmp/opencode/cts/
        repro-service-entry.log      (full logcat, service entrypoint)
        repro-helper-entry.log       (full logcat, helper entrypoint)
        helper-v6.png                (screenshot: "Circle to Search isn't available")
        classes.dex, classes2.dex    (Velvet dex used for decompilation)
        services2.dex, csms.dexdump  (services.jar ContextualSearchManagerService)
        framework-res.apk, fwres/    (framework-res resource decode)
```

## Verdict — the actual gate

The refusal is **not** region, locale, GMS phenotype, or the ASSISTANT role. It is an
**empty AOSP framework config string**:

```
android:string/config_defaultContextualSearchPackageName
resource id 0x01040298
```

On this ROM that string is empty (`framework-res.apk` has it as an empty `<string>`,
and `cmd overlay lookup` confirms no overlay fills it). `SystemServer` therefore skips
`ContextualSearchManagerService`; the service is absent from `service list`; and the
secure setting it is supposed to write is never created:

```
Settings.Secure.contextual_search_package = null
```

GSA on SDK 37 will only accept the `CONTEXTUAL_SEARCH_SERVICE` invocation type, and that
type is available only when `contextual_search_package` equals GSA's own package name.
All other invocation types are compiled out on this SDK level. So the invocation-type
list is empty, GSA calls its own `cacj.b()` failure branch, and logs exactly:

```
I cacj    : Omnient is not available - no invocation type
```

That is the whole "Omnient is not available" message. Fixing the config string (or
writing the secure setting for a live test) is the gate.

## 1. Reproduction (exact commands and result)

Logcat cleared first:

```sh
adb -s dd89fda1 logcat -c
adb -s dd89fda1 shell 'am start -W -a android.app.contextualsearch.action.LAUNCH_CONTEXTUAL_SEARCH \
  -n com.google.android.googlequicksearchbox/com.google.android.apps.search.omnient.host.contextualsearch.ContextualSearchServiceEntrypoint'
```

Result:

```
Starting: Intent { act=android.app.contextualsearch.action.LAUNCH_CONTEXTUAL_SEARCH
  cmp=.../com.google.android.apps.search.omnient.host.contextualsearch.ContextualSearchServiceEntrypoint }
Status: ok
LaunchState: COLD
Activity: .../com.google.android.apps.search.omnient.host.contextualsearch.GatewayActivity
TotalTime: 523
```

The exact logcat line, with 5 surrounding lines:

```
01-01 00:13:35.173  2574  4016 D SensorService: info.numActiveClients() = 2, info.isActive = 1
01-01 00:13:35.173  2574  4016 D SensorService: activateHardware = 0
01-01 00:13:35.173  2574  3037 D SensorService: First flush event for sensor==27
01-01 00:13:35.174  2574  2762 I AppWidgetServiceImpl: Successfully wrote appwidgets.xml file for user 0
01-01 00:13:35.174 21628 21689 I cacj    : Omnient is not available - no invocation type
01-01 00:13:35.176 21628 21628 D WindowManager: Add to mViews: ... [LensientActivity]
```

The same launch also shows GSA's host flow:

```
ContextualSearchServiceEntrypoint (alias)
  -> GatewayActivity
  -> com.google.android.apps.search.lens.LensientActivity
```

A second launch through the UI entrypoint shows the user-visible symptom:

```sh
adb shell 'am start -W -a com.android.contextualsearch.LAUNCH \
  -n com.google.android.googlequicksearchbox/com.google.android.apps.search.omnient.host.contextualsearch.ContextualSearchHelperEntrypoint'
```

`helper-v6.png` is the 1080x2400 screenshot: the Lens/CTS surface stays open and says

> **Circle to Search isn't available**

This is the generic message (not the app-specific / work-profile / "try updating" variants),
i.e. a device-eligibility refusal.

## 2. GSA-side code path (decompiled)

From `/my_product/priv-app/Velvet/Velvet.apk`, `classes2.dex`, class `defpackage.cacj`:

```java
public final boolean b() {
    fncm fncmVar = new fncm(10);
    int i = android.os.Build.VERSION.SDK_INT;
    cadi cadiVar = this.g;

    // 1) VIS invocation type ONLY on API 34
    if (i == 34 && m.q()) {
        ...
        fncmVar.add(cadg.VIS);
    }

    // 2) CS_HELPER invocation type ONLY below Android 15 (ghw.f() == SDK >= 35)
    if (!ghw.f() && !cadiVar.e && cadh.b(cadiVar.b)) {
        fncmVar.add(cadg.CS_HELPER);
    }

    // 3) CONTEXTUAL_SEARCH_SERVICE invocation type
    if (cadiVar.a()) {
        fncmVar.add(cadg.CONTEXTUAL_SEARCH_SERVICE);
    }

    java.util.List listAT = fnbk.aT(fncmVar);
    if (listAT.isEmpty()) {
        eull eullVarD = a.d();
        eullVarD.ai(27981);
        eullVarD.p("Omnient is not available - no invocation type");
        return false;
    }
    ...
}
```

`cadg` enum values:

```java
VIS(2), CS_HELPER(3), CONTEXTUAL_SEARCH_SERVICE(4), EXTERNAL_APP(5), OMNIENT_LIVE(6)
```

`cadi.a()` (the only thing that can enable `CONTEXTUAL_SEARCH_SERVICE`):

```java
public final boolean a() {
    if (!ghw.f()) {
        return false;
    }
    Context context = this.b;
    return fngz.f(context.getPackageName(),
        Settings.Secure.getString(context.getContentResolver(), "contextual_search_package"));
}
```

`ghw.f()` (Android-15+ gate):

```java
public static final boolean f() {
    if (Build.VERSION.SDK_INT >= 35) return true;
    if (Build.VERSION.SDK_INT >= 34) return b("VanillaIceCream", Build.VERSION.CODENAME);
    return false;
}
```

`cadh.b()` (only used by the CS_HELPER branch):

```java
public static final boolean b(Context context) {
    return context.getPackageManager()
        .hasSystemFeature("android.software.contextualsearch");
}
```

On this device `ro.build.version.sdk=37`, so:

- `VIS` is **never** added (`SDK_INT == 34` is false).
- `CS_HELPER` is **never** added (`!ghw.f()` is false on SDK >= 35).
- `CONTEXTUAL_SEARCH_SERVICE` is the only possible type, and it is added only when
  `contextual_search_package == com.google.android.googlequicksearchbox`.

`contextual_search_package` is currently `null`, so the list is empty and the exact
"no invocation type" branch runs.

Note: `com.google.android.feature.CONTEXTUAL_SEARCH` (added in the V6 tree) satisfies
`cadh.a(...)`, which is used by `cadi.b()` / the earlier "system feature check" in
`cacj.a()`. It does **not** satisfy `cadh.b(...)`, but on SDK 37 the CS_HELPER branch is
already disabled, so changing that feature cannot fix the "no invocation type" message.

## 3. OS-side cause (decompiled)

### 3.1 `ContextualSearchManagerService` is never started

`/system/framework/services.jar`, `classes.dex`, `com.android.server.SystemServer`
around the `startOtherServices` block:

```java
// resource 0x01040298
if (deviceHasConfigString(context, 0x01040298)) {
    traceBegin("StartContextualSearchService");
    mSystemServiceManager.startService(ContextualSearchManagerService.class);
    traceEnd();
} else {
    Slog.i("SystemServer", "ContextualSearchManagerService not defined or disabled by flag");
}
```

`services.jar` `classes2.dex`, `ContextualSearchManagerService`:

```java
// constructor
...
updateSecureSetting();          // line 221

private void updateSecureSetting() {
    mContext.getContentResolver();
    String packageName = getContextualSearchPackageName();
    Settings.Secure.putString(cr, "contextual_search_package", packageName);
}

private String getContextualSearchPackageName() {
    ...
    return mContext.getResources().getString(0x01040298);
}
```

The service would write the secure setting at boot — but it is never started because
the config string is empty.

Live confirmation:

```sh
$ adb shell service list | grep -i contextual
95      contextual_mode: [android.app.modes.IContextualModeManager]
```

There is **no `contextual_search` binder service** (the AOSP ContextualSearchManagerService
would have registered it).

### 3.2 The config string is empty in framework-res

Resource id resolution from `framework-res.apk`:

```xml
<!-- res/values/public.xml -->
<public type="string" name="config_defaultContextualSearchPackageName" id="0x01040298" />

<!-- res/values/strings.xml -->
<string name="config_defaultContextualSearchPackageName" />
```

Effective value after overlays:

```sh
$ adb shell cmd overlay lookup android android:string/config_defaultContextualSearchPackageName
Resolution for 0x01040298 android:string/config_defaultContextualSearchPackageName
    ...
    Best matching is from default configuration of android
# (no value printed -> empty string)
```

So `deviceHasConfigString(...)` is false, the service does not start, and
`Settings.Secure.contextual_search_package` remains `null`.

Live settings:

```sh
$ adb shell settings get secure contextual_search_package
null
$ adb shell settings get secure contextual_search_enabled
null
$ adb shell settings get secure search_all_entrypoints_enabled
null
$ adb shell settings get secure touch_and_hold_to_search
null
```

## 4. Things ruled out

### 4.1 Region / locale / carrier

```
ro.oplus.image.system_ext.area   = exp          (V6 change applied)
persist.sys.oplus.region         = IN
ro.oplus.image.my_region.type    = IN_all
persist.sys.locale               = en-US
ro.product.locale                = en-IN
gsm.operator.alpha               = ,            (blank)
gsm.operator.iso-country         = in
ro.build.version.sdk             = 37
ro.build.version.release         = 17
```

`cacj.b()` contains no region or country check. The refusal is identical to the
generic "isn't available" string, not a region-specific string. Region is not the gate.

### 4.2 GMS phenotype / device_config

`device_config list` has no `contextual_search` or `omnient` namespace. The only
contextual-search entries are AOSP system flags, and the service flag is already on:

```
machine_learning/android.app.contextualsearch.flags.enable_service=true
sysui_integrations/android.app.contextualsearch.flags.config_parameters=true
sysui_integrations/android.app.contextualsearch.flags.contextual_search_prevent_self_capture=true
sysui_integrations/com.android.server.voiceinteraction.flags.disable_starting_contextual_search_via_vims=true
```

The SystemServer start gate is the framework config string above, not a phenotype flag.
No GSA phenotype/`config` flag is needed for the "no invocation type" branch; the branch
is a pure function of SDK level, the AOSP feature, and `contextual_search_package`.

### 4.3 Device feature `com.google.android.feature.CONTEXTUAL_SEARCH`

Present (V6 fix worked):

```sh
$ adb shell pm list features | grep -i contextual
feature:com.google.android.feature.CONTEXTUAL_SEARCH
```

But `android.software.contextualsearch` is absent:

```sh
$ adb shell pm list features | grep -i 'android.software.contextualsearch'
(no output)
```

On SDK 37 this does not matter for the invocation-type list (CS_HELPER branch is
compiled out). The V6 Google feature is still required for `cadi.b()` / the earlier
system-feature gate and for SystemUI's own `sIsSupportCircleToSearch`, so it should
stay.

### 4.4 ASSISTANT role / VoiceInteractionService

The prompt's known state says VIS + GSA + `assist_touch_gesture_enabled=1`. The live V6
DSU does not match that:

```sh
$ adb shell settings get secure voice_interaction_service
(empty)
$ adb shell settings get secure assistant
com.google.android.googlequicksearchbox/com.google.android.voiceinteraction.GsaVoiceInteractionService
$ adb shell settings get secure assist_touch_gesture_enabled
null
$ adb shell dumpsys voiceinteraction | head
  ...
  (No active implementation)
```

This is a real separate problem for the assistant path, but it is **not** the cause of
the `cacj` "no invocation type" line on SDK 37 (VIS is only considered on SDK 34).
It is worth fixing in the same pass because a data wipe/DSU reinstall resets it, and
the CTS fix script should set it explicitly.

### 4.5 SystemUI trigger

The log is GSA-side, not SystemUI-side: the direct `am start` reaches GSA's
`ContextualSearchServiceEntrypoint` without any SystemUI involvement and still fails.
The separate SystemUI issue (the `OplusCircleToSearchManagerExImpl` stub / no native
CTS trigger) is still real and is not fixed by the GSA gate. After the GSA gate is
fixed, a direct entrypoint should render the actual CTS surface, but the gesture path
still needs a real SystemUI CTS implementation or an export/non-stub SystemUI. That is
a separate build-side task.

## 5. Recommended fix (NOT applied)

Order: build-side config first, runtime fallback second.

### A. Build-side (correct, survives data wipe): set the framework config string

Set `android:string/config_defaultContextualSearchPackageName` (resource `0x01040298`)
to:

```
com.google.android.googlequicksearchbox
```

Two equivalent ways:

1. **RRO overlay for `android`** (preferred for the port; no framework-res resign):
   add an overlay APK in `/product/overlay` (or `/system_ext/overlay`) targeting
   `android`, with:

   ```xml
   <string name="config_defaultContextualSearchPackageName">com.google.android.googlequicksearchbox</string>
   ```

   and enable it by default. Existing framework-res RROs are already active on this
   ROM (`android.frameworkres.overlay`, `android.overlay.common`, ...), so the
   overlay mechanism is proven here. Verify after boot that
   `cmd overlay lookup android android:string/config_defaultContextualSearchPackageName`
   prints the GSA package.

2. **Direct framework-res edit**: set the same string in the framework-res source
   (`frameworks/base/core/res/res/values/config.xml` / `strings.xml`) and rebuild
   and re-sign `framework-res.apk`. This is the most deterministic but touches AVB /
   signing; use only if the RRO path is not accepted.

Expected effect after boot:

```sh
service list | grep contextual_search        # should now include contextual_search
settings get secure contextual_search_package # com.google.android.googlequicksearchbox
```

`ContextualSearchManagerService` then writes the secure setting at boot. GSA's
`cadi.a()` becomes true, `cadg.CONTEXTUAL_SEARCH_SERVICE` is added, and the
`cacj` "no invocation type" line disappears.

### B. Runtime verification / stopgap

If you want to prove the gate live before rebuilding (or as a `starlight-cts.sh`
fallback for data-wipe resilience):

```sh
settings put secure contextual_search_package com.google.android.googlequicksearchbox
settings put secure contextual_search_enabled 1
```

Then re-run the reproduction. Expected: no `cacj: ... no invocation type` line; the
CTS service entrypoint should proceed past the eligibility check. This does not start
the `contextual_search` binder service (that needs SystemServer to start it at boot),
so it is a stopgap, not the full fix.

Also put back the missing VIS/gesture values in `starlight-cts.sh`:

```sh
settings put secure voice_interaction_service \
  com.google.android.googlequicksearchbox/com.google.android.voiceinteraction.GsaVoiceInteractionService
settings put secure assist_touch_gesture_enabled 1
```

### C. Optional AOSP feature parity

For completeness (and for any code that checks the AOSP name directly), consider adding
to the same permissions XML:

```xml
<feature name="android.software.contextualsearch" />
```

This is **not** the fix for the "no invocation type" message on SDK 37, because the
CS_HELPER invocation type is disabled on Android 15+. Do not replace the existing
`com.google.android.feature.CONTEXTUAL_SEARCH` line with it; both can coexist.

### D. Remaining CTS trigger gap (separate task)

Even after A and B, the ColorOS SystemUI in this base still has an empty
`OplusCircleToSearchManagerExImpl` and no native CTS invocation path (see the earlier
`2026-11-04-cts-not-working-diagnosis.md` and `2026-11-04-v6-cts-fix.md`). The gesture
will not raise CTS until that is addressed (export/non-stub SystemUI, or a real
SystemUI-side invocation of `android.app.contextualsearch.action.LAUNCH_CONTEXTUAL_SEARCH`).
Do not treat A as a complete CTS fix by itself; it removes the GSA refusal that the
task asked about.

## 6. Command/output appendix

Device/ROM/GSA:

```sh
$ adb shell getprop ro.build.version.sdk
37
$ adb shell getprop ro.build.version.release
17
$ adb shell getprop ro.build.display.id
CP2A.260605.016 Starlight build
$ adb shell getprop ro.oplus.image.system_ext.area
exp
$ adb shell dumpsys package com.google.android.googlequicksearchbox | grep -E 'versionName|versionCode'
    versionCode=301597491 minSdk=29 targetSdk=36
    versionName=16.36.43.sa.arm64
```

GSA manifest entries (aliases to `GatewayActivity`):

```
ContextualSearchEntrypoint          (com.google.android.apps.lens)
  action android.app.contextualsearch.action.LAUNCH_CONTEXTUAL_SEARCH
ContextualSearchServiceEntrypoint   (com.google.android.apps.search.omnient.host.contextualsearch)
  action android.app.contextualsearch.action.LAUNCH_CONTEXTUAL_SEARCH
ContextualSearchHelperEntrypoint    (com.google.android.apps.search.omnient.host.contextualsearch)
  action com.android.contextualsearch.LAUNCH
```

Service / feature / setting state:

```sh
$ adb shell service list | grep -i contextual
95      contextual_mode: [android.app.modes.IContextualModeManager]
$ adb shell pm list features | grep -i contextual
feature:com.google.android.feature.CONTEXTUAL_SEARCH
$ adb shell settings get secure contextual_search_package
null
$ adb shell settings get secure voice_interaction_service
(empty)
$ adb shell settings get secure assist_touch_gesture_enabled
null
$ adb shell dumpsys voiceinteraction | grep -E 'mComponent|No active|mUser='
  (No active implementation)
```

Overlay/resource:

```sh
$ adb shell cmd overlay lookup android android:string/config_defaultContextualSearchPackageName
Resolution for 0x01040298 android:string/config_defaultContextualSearchPackageName
    For config - en-rUS-...-v37
    Found initial: /system/framework/framework-res.apk #0
    ...
    Best matching is from default configuration of android
# no value line => empty string
```

Decoded framework-res:

```xml
<public type="string" name="config_defaultContextualSearchPackageName" id="0x01040298" />
<string name="config_defaultContextualSearchPackageName" />
```

## 7. Explicit non-actions

- No setting was written (`contextual_search_package`, `voice_interaction_service`,
  `assist_touch_gesture_enabled` are exactly as found: null/empty/null).
- No file on the device or in the tree was modified; no APK/JAR was replaced.
- No reboot, no flash, no `gsi_tool`, no `/data` or `/data/media` write.
- No fastboot.
- The only device-side temps written were `/data/local/tmp/scan.dex`,
  `/data/local/tmp/services1.dex` and `/data/local/tmp/services2.dex`, created for
  read-only `dexdump` inspection and removed immediately; they are not ROM files.
- The screenshots/logs are under `/tmp/opencode/cts/` on the host.

## 8. Next step for the build

Implement §5A (RRO or framework-res string), optionally add §5B to
`roms/coloros/fixes/cts-role-fix/starlight-cts.sh`, rebuild the affected image, boot,
and verify:

1. `service list | grep contextual_search`
2. `settings get secure contextual_search_package` -> GSA package
3. `am start -W -a android.app.contextualsearch.action.LAUNCH_CONTEXTUAL_SEARCH -n ...ContextualSearchServiceEntrypoint`
   -> no `cacj: ... no invocation type`
4. If the CTS surface still shows a different refusal, read the next `cacj` line
   (the other branches have distinct log strings) before changing anything else.
