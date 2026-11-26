# 2026-11-03 — Circle to Search live test (v3 DSU)

## State
task: circle-to-search-live-test
status: done
device: dd89fda1 (sweetin, uid=0), build CP2A.260605.016 / Android 17 / "Starlight test"
last_verified:
- `pm path com.google.android.googlequicksearchbox` -> /my_product/priv-app/Velvet/Velvet.apk
- `cmd role add-role-holder android.app.role.ASSISTANT com.google.android.googlequicksearchbox` -> rc=0
- `cmd role get-role-holders android.app.role.ASSISTANT` -> com.google.android.googlequicksearchbox
- `settings get secure assistant` -> com.google.android.googlequicksearchbox/com.google.android.voiceinteraction.GsaVoiceInteractionService
- `input keyevent 231` -> GSA assistant activity launched (FragmentHostDefaultActivity + first-run permission prompt)
- `am start -n .../ContextualSearchServiceEntrypoint` -> starts, then GatewayActivity exits; logcat: "Unable to start service Intent { act=heytap.intent.action.assistantscreen.window.server ... pkg=com.coloros.assistantscreen } ... not found"
- `pm path com.coloros.assistantscreen` -> empty (package absent; removed by TASK-003 debloat)
next_step: if CTS is wanted, restore `com.coloros.assistantscreen` (APK) plus its config, then re-test long-press; otherwise mark CTS unsupported on v3.

## Facts
- Velvet/Google app: com.google.android.googlequicksearchbox, versionName 16.36.43.sa.arm64, APK 353,834,924 B at /my_product/priv-app/Velvet/Velvet.apk.
- SystemUI (com.oplus) contains OPPO's own CTS code: `com.android.systemui.navigationbar.otherbusiness.circlesearch.OplusCircleToSearchManagerEx`,
  `com.oplus.systemui.navigationbar.gesture.otherbusiness.circlesearch.OplusCircleToSearchManagerExImpl`,
  strings `circle_to_search_corner_assist_enable`, `oplus.software.circle_to_search_guide`.
- Nav: `settings get secure navigation_mode` = 2 (gesture); NavigationBar window height 121 px (y 2279..2400).
- No nav-bar long-press (y=2330/2360/2370, 1 s) ever produced assist/CTS activity or log; long-press at 2370 once surfaced `com.starlight.torch/.LevelActivity` (unrelated).
- `settings get secure assist_screenshot_enabled` = 0, `assist_structure_enabled` = 0.
- `settings get secure assistant` was null before the role grant; role grant populated it.

## Verdict
Assistant role is bound and works (KEYCODE_ASSIST -> GSA). Circle to Search does not work on this build:
the Google CTS gateway is blocked on the removed `com.coloros.assistantscreen` host, screen-share flags are off,
and the OPPO nav-bar CTS/assist long-press is not firing.
