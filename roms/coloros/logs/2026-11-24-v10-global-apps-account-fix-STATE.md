# STATE — V10 global apps + account-centre fix

## State
task: 2026-11-24-v10-global-apps-account-fix
status: done
last_verified: 2026-11-24 17:35 — `pm list packages | wc -l` -> 478; `dumpsys package` before/after pairs for all 12 installs; `am start ...AcUserCenterActivity` -> topResumedActivity = com.oplus.account/com.heytap.msp.sdk.brand.BrandEnvActivity; `logcat -b crash` -> no new crashes; monkey launch of translate/ocrscanner/shortcuts/market -> all alive
next_step: owner decision on account centre (Option A brand prop vs Option C leave blocked); bake the 12 installed versions + drop CN calculator/filemanager/phonemanager in the next image build

## Result
- installed/upgraded 12 (9 upgrades, 3 new): encryption 170050002, pay 80651, dmp 17020001, gleanerservice 17008000, pantanal.ums 17024000, assistantscreen 170150040, weather.service 17008000, metis 17032453, heytap.market 261104, shortcuts 17007002, ocrscanner 170402, translate 170306
- skipped 4 (live equal): gallery3d 17024084, games 510000004, aimemory 17003302, net.oneplus.weather 17009010 (+ OSee 17.3.2 duplicate discarded)
- blocked 3: com.oplus.phonemanager 1700009003 (CONFLICTING_PROVIDER com.oplus.phonemanager.search.indexing), com.oneplus.calculator 17003002 (CONFLICTING_PROVIDER com.android.calculator2.calculator), com.oneplus.filemanager 417010002 (DUPLICATE_PERMISSION com.oplus.filemanager.permission.DFM_PROVIDER)
- account centre: BLOCKED by in-app whitelist md5(Build.BRAND.toUpperCase()) in {OPPO, REALME, ONEPLUS, +1}; Build.BRAND=Redmi. checkBrandEnv true -> AcUserCenterActivity.finish() + BrandEnvActivity dialog.
- donor DNA_V2_FINAL: no account APK, no newer versions for any requested package

## Log
- 17:1x 20 APKs parsed with axml_pkg.py -> 19 unique packages
- 17:1x-17:2x adb install -r x12 -> Success; pm path + dumpsys versionCode verified
- 17:21 jadx com.oplus.account -> /tmp/opencode/acct-jadx
- 17:28 brand hash md5 computed -> OPPO/REALME/ONEPLUS match, 4th unknown
- 17:31 am start AcUserCenterActivity -> BrandEnvActivity on top (runtime proof)
- 17:33 monkey x4 -> processes alive; crash buffer empty
- 17:34 device returned to launcher, account + market force-stopped
- 17:36 report written: roms/coloros/logs/2026-11-24-v10-global-apps-account-fix.md
