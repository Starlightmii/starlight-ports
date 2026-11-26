# STATE — V10 account centre + OSee English

## State
task: 2026-11-24-v10-account-osee-fix
status: in_progress
last_verified: brand props 7×Redmi; zygote running; OSee live 17.4.2 (170402), app locale set to en-US, activity config [en_US], APK is domestic build (assets/html/domestic only, CN scan_engine_db routers)
next_step: resetprop all 7 ro.product.*.brand=ONEPLUS then `setprop ctl.restart zygote`, wait, verify

## Task A plan
1. resetprop ro.product.{brand,system.brand,vendor.brand,odm.brand,product.brand,bootimage.brand,system_ext.brand} ONEPLUS
2. setprop ctl.restart zygote  (targeted runtime restart, no reboot)
3. wait boot_completed, verify getprop + am start AcUserCenterActivity + screenshot + logcat -b crash
4. if works -> keep for session; if not -> revert to Redmi + restart again

## Task B notes
- com.coloros.ocrscanner, live 170402 (17.4.2) from Downloads OSee_17.4.2.apk (55MB, CN/domestic)
- cmd locale set-app-locales com.coloros.ocrscanner --locales en-US -> [en-US]
- default res values/ = English; values-zh-rCN exists
- no global OSee in DNA donor (com.coloros.ocrscanner not in DNA), X9U donor is CN
- OCR language manager: com.oplus.scanner.unit.translate.engine.language.LanguageManager (classes3.dex)

## Log
- 17:57 set app locale en-US, launched OSee, screenshot /tmp/opencode/osee-after.png (no text on camera screen)
- 18:00 apktool decode -> /tmp/opencode/osee-dec (values-en, values-zh-rCN, default English)
- 18:02 prefs inspected (no language key), scan_engine_db pulled (CN routers)
- 18:06 dex extracted -> /tmp/opencode/osee-dex
