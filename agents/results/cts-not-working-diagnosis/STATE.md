# CTS not working — live V5 diagnosis + live fix attempt

## State
task: cts-not-working-diagnosis
status: blocked (2 of 3 causes fixed live; last cause is build-only)
last_verified: |
  adb -s dd89fda1 shell settings get secure voice_interaction_service
    -> com.google.android.googlequicksearchbox/com.google.android.voiceinteraction.GsaVoiceInteractionService
  dumpsys voiceinteraction -> mComponent=…GsaVoiceInteractionService,
    Session service=…NgaVoiceInteractionSessionService (was "(No active implementation)")
  dumpsys activity services -> GsaVoiceInteractionService bound by system/1000
  settings get secure assist_touch_gesture_enabled -> 1
  setprop ro.oplus.image.system_ext.area exp -> "Failed to set property" (ro.* frozen)
  dumpsys SystemUI -> NavBarHelper.mAssistantAvailable=false (unchanged)
  am start -a com.android.contextualsearch.LAUNCH -n …/ContextualSearchHelperEntrypoint
    -> LensientActivity stays open, screen reads "Circle to Search isn't available"
next_step: |
  Build-side (main OS tree, needs reboot):
  1. system_ext/etc/build.prop: ro.oplus.image.system_ext.area=domestic -> exp
  2. add <feature name="com.google.android.feature.CONTEXTUAL_SEARCH"/> to a
     permissions XML (GSA needs it too — the CTS UI says "not available" without it)
  3. roms/coloros/fixes/cts-role-fix/starlight-cts.sh: add voice_interaction_service
     write + assist_touch_gesture_enabled=1 (proven to work live, must be baked in)
  4. real SystemUI CTS trigger — OplusCircleToSearchManagerExImpl is an empty stub

## Log
- 2026-11-04 first pass: 3 root causes identified (see roms/coloros/logs/2026-11-04-cts-not-working-diagnosis.md)
- 19:01 settings put secure voice_interaction_service …GsaVoiceInteractionService -> VIS active + bound
- 19:02 settings put secure assist_touch_gesture_enabled 1
- 19:02 setprop ro.oplus.image.system_ext.area exp -> Failed to set property (rc=1)
- 19:03 am start ContextualSearchServiceEntrypoint -> GatewayActivity opens, finishes 0.9 s later
- 19:05 setprop log.tag.cafy/ctkm/omnient VERBOSE (diagnostic only)
- 19:06 am start -a com.android.contextualsearch.LAUNCH -n …HelperEntrypoint
        -> LensientActivity opens and stays; screenshot shows "Circle to Search isn't available"
        (/tmp/opencode/helper1.png)
- 19:16 long press y=2385 -> SystemUi--NavBar logs "isCorrectHomeHandle = true",
        no assist, focus stays launcher
- jadx cafx.n / OmnientInvocationHandler.g -> Failure("Not enabled") finishes GatewayActivity
- deliverable updated: roms/coloros/logs/2026-11-04-cts-not-working-diagnosis.md (§ Live fix attempt)
- no reboot, no flash, no tree/live-file edits
