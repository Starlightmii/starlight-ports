# TASK-003 — Remove CN-only apps (device dd89fda1, tree /data/DNA/DNA_V2_FINAL)

## State
task: TASK-003
status: done
last_verified: 2026-11-01 18:36 — 15 dirs removed; find for all names returns nothing; du 9002411 KB (was 10803574)
next_step: none (TASK-003 complete)

## Inventory (all found in my_stock, writable)
| app | path | du KB | package |
|---|---|---|---|
| HeyTapSpeechAssist | my_stock/priv-app/HeyTapSpeechAssist | 221894 | com.heytap.speechassist |
| AIUnit | my_stock/priv-app/AIUnit | 137282 | com.oplus.aiunit |
| OplusGames | my_stock/priv-app/OplusGames | 181583 | com.oplus.games |
| ColorfulEngine (game engine) | my_stock/priv-app/ColorfulEngine | 39751 | com.heytap.colorfulengine |
| Pictorial | my_stock/app/Pictorial | 149143 | com.heytap.pictorial |
| AIMemory | my_stock/app/AIMemory | 110394 | com.oplus.aimemory |
| KeKeMarket | my_stock/priv-app/KeKeMarket | 90003 | com.heytap.market |
| KeKeUserCenterAccount | my_stock/priv-app/KeKeUserCenterAccount | 57191 | com.oplus.account |
| Browser | my_stock/app/Browser | 269059 | com.heytap.browser |
| Instant | my_stock/app/Instant | 199030 | com.nearme.instant.platform |
| AssistantScreen | my_stock/app/AssistantScreen | 96935 | com.coloros.assistantscreen |
| ColorDirectService | my_stock/app/ColorDirectService | 82559 | com.coloros.colordirectservice |
| dmp | my_stock/priv-app/dmp | 93979 | com.oplus.dmp |
| TasWallet | my_stock/app/TasWallet | 40223 | com.heytap.tas |
| CloudService | my_stock/app/CloudService | 32144 | com.heytap.cloud |

No CN-only app found under any RO mount. `InstantService` and `game_settings`
retained (services, not the named app).

## Log
- 18:32 baseline `du -sk` -> 10803574 KB
- 18:33 keep check: MSPService, Matrix (my_stock/app), PhoneManager, UMS (my_stock/priv-app) all present
- 18:33 no `del-app` dirs in my_stock/my_product
- 18:34 grep etc/*: every removed app still has permission/sysconfig/extension config entries
- 18:35 per-app du recorded (sum ~1,862,169 KB)
- 18:36 `rm -rf` 15 APK dirs (14 named + ColorfulEngine) -> REMOVED_OK
- 18:36 verify `find -iname` for every name -> no dirs/APKs left (InstantService/game_settings kept by design)
- 18:36 keep check -> MSPService, Matrix, PhoneManager, UMS, InstantService, game_settings all present
- 18:36 `du -sk` -> 9002411 KB (saved 1,801,163 KB = ~1.72 GiB vs TASK-002 baseline 10803574)
- 18:36 sample etc grep (browser/games/cloud/aimemory) -> permission/sysconfig/extension entries all still present
- 18:36 `find ... -name del-app` in my_stock/my_product -> none
- 18:36 no CN-only app existed under any RO erofs mount; all 15 paths were writable my_stock

## Result
All 14 listed CN-only apps removed from my_stock (app + priv-app), plus
ColorfulEngine (com.heytap.colorfulengine), OplusGames' game engine.
Kept: InstantService, game_settings (services), MSPService, Matrix,
PhoneManager, UMS, and every `etc/` entry untouched.
