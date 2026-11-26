# 2026-11-05 — CTS completion fix (V7 DSU, live, no reboot)

## State
task: cts-completion-fix
status: in_progress
device: dd89fda1 (sweetin, V7 DSU booted, adb root uid=0)
last_verified: 2026-11-05 — `service list` has `contextual_search`,
  `contextual_search_package=com.google.android.googlequicksearchbox`,
  `ro.oplus.image.system_ext.area=exp`, feature present, role=GSA
  BUT `voice_interaction_service=` empty and `assist_touch_gesture_enabled=null`
next_step: reproduce entrypoint with fresh GSA process and capture cacj line

## Log

- 10:03 verified device dd89fda1, boot_completed=1, uid=0(root)
- 10:04 `content query .../app_feature` -> 359 rows; `com.android.launcher.CN_VERSION` present (params NULL),
  `com.android.launcher.REGION_NAME=CN`, `com.oplus.romupdate.is_exp=false`,
  `com.android.systemui.google_assistant_supported=false`; no navbar_hidden row
- 10:04 `isDefaultCNVersion()` = AppFeatureProviderUtils.isFeatureSupport(cr,"com.android.launcher.CN_VERSION")
  -> row present + params NULL -> getStringForFeature returns "" -> isFeatureSupport returns true
  => launcher isExp=false on this DSU (CN app-feature table), despite ro.oplus.image.system_ext.area=exp
- 10:05 `pm list features | grep -i contextual` -> only `com.google.android.feature.CONTEXTUAL_SEARCH`
  (no `android.software.contextualsearch`)
- 10:05 decompiled `ContextualSearchManagerService`: `isContextualSearchAvailable()` = hasSystemFeature(com.google...CONTEXTUAL_SEARCH)
  && getResolvedLaunchIntent()!=null; `startContextualSearch(entrypoint,config)` only enforces ACCESS_CONTEXTUAL_SEARCH
  (or temporary package) and launches with screenshot+token; no settings/region gate
- 10:06 `cmd contextual_search` shell only supports set temporary-package/token-duration (no start)
- 10:06 GSA resource dump: "Circle to Search isn't available" = string/lens_lensient_error_title_screenshot_missing
  and string/omnient_error_title_screenshot_missing -> the message means the SCREENSHOT EXTRA IS MISSING,
  not a device-eligibility refusal
- 10:07 conclusion: direct `am start` of ContextualSearchServiceEntrypoint bypasses the service, so no screenshot;
  need a real binder call to startContextualSearch to test properly
