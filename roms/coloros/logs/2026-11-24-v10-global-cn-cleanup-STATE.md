# STATE — V10 global CN cleanup + AI restore

## State
task: 2026-11-24-v10-global-cn-cleanup
status: done
last_verified: 2026-11-24 17:55 — `pm list packages -d` 9→42 (exactly 33 new, diff verified); `logcat -d -b crash` 0 entries; Settings pid 4138 / Play 13808 / Gemini 9583 alive; AI pkgs none disabled; brand props all Redmi after revert
next_step: owner decision — bake brand props (OPPO/ONEPLUS) for account centre, or leave blocked; re-enable com.oplus.themestore if themes are wanted before a global store is baked

## Result
- CN disabled 33 (list in report), total disabled 42
- AI stack 19 present+enabled, 0 installed (live == DNA versionCodes), 1 absent (Mind Pilot)
- account centre: runtime resetprop ro.product.brand=ONEPLUS did NOT pass (Build.BRAND cached in zygote) -> reverted to Redmi, account force-stopped
- named CN targets (Sogou, aiunit.plugin.*, promoniter, regservice, Cota, Omacp, MDS) not installed

## Log
- 17:50 snapshot 478/9 -> /tmp/opencode/v10-global-cn/
- 18:00 DNA AI APKs extracted -> /tmp/opencode/ai-donor, 7/7 versionCodes == live
- 18:10 disabled 32 CN pkgs (first loop ate stdin after 1 pkg; re-ran with for loop)
- 18:20 disabled com.coloros.karaoke (33rd)
- 18:30 settings/play/gemini launch tests OK, 0 crashes
- 17:46 account test: resetprop ONEPLUS -> BrandEnvActivity still shown -> reverted Redmi
- 18:35 report written: roms/coloros/logs/2026-11-24-v10-global-cn-cleanup.md
