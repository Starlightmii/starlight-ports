# Custom cust.img — FINAL contents (2026-11-05)

Status: FINAL (decision made, build pending). V8 super stays untouched; cust is a new build.

## Contents (16 apps, 827.6 MB)
| # | App | Package | Size | Source |
|---|---|---|---|---|
| 1 | Colorx | com.coloros.colorx | 23.3 MB | base cust |
| 2 | ARCore | com.google.ar.core | 1.1 MB | base cust |
| 3 | AOD | com.oplus.aod | 41.5 MB | base cust |
| 4 | DigitalWellBeing | com.google.android.apps.wellbeing | 23.2 MB | base cust |
| 5 | FileEncryption | com.oplus.fileencryption | 16.6 MB | base cust |
| 6 | OplusOperationManual | com.oplus.operationmanual | 27.4 MB | base cust |
| 7 | Documents | com.android.documentsui | 125.7 MB | Nekogram |
| 8 | Translate | com.coloros.translate | 108.1 MB | Nekogram |
| 9 | Weather | com.oplus.weather | 78.6 MB | Nekogram |
| 10 | IR Remote | com.oplus.irremote | 36.1 MB | Nekogram |
| 11 | Screen sharing | com.oplus.screensharing | 35.9 MB | Nekogram |
| 12 | Motion wallpaper selector | com.oplus.motionwallpaper | 34.1 MB | Nekogram |
| 13 | Screencast | com.oplus.screencast | 17.5 MB | Nekogram |
| 14 | PersonalityClocks | com.oplus.personalityclocks | 16.9 MB | Nekogram |
| 15 | Widgets | com.oplus.widgets | 11.6 MB | Nekogram |
| 16 | Notes | com.oneplus.note | 230.0 MB | Nekogram |

## Budget
- cust partition = 1024 MB
- used = 827.6 MB
- free = 196.4 MB (kept as headroom)
- zstd-compressed in ZIP ≈ 330 MB

## Excluded (later via KSU / not in cust)
- GCamera, Gboard — already in V8 super
- Notes/Phone Manager/AI stack (Breeno, OBrain, AI Service Engine) / Game Assistant / Gaming / SearchService / Live Lyrics / ColorDuo / AiRetouchUnlock / MiuiCamera / Battery / Oplus-Assistant / Google search box — post-install KSU modules

## Base (from other dev's cust, reused)
- 6 of the 8 base apps (AOD, ARCore, Colorx, DigitalWellBeing, FileEncryption, OplusOperationManual)
- Region configs: business.prop, cust_apps_config (from the donor/other-dev cust)
- Dropped: GCamera.apk.bak (leftover), ariseconfiginfo (Magisk module), partner placeholder files

## Build intent
- mke2fs/e2fsdroid at ~1 GiB with repaired cust_file_contexts (-a /cust)
- ext4, no AVB (cust not AVB-verified per verifiedbootstate=orange)
- zstd-compressed in the final recovery ZIP
