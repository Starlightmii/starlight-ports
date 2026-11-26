# TASK-026 — Feature XML toggles (owner-gated)

## State
task: TASK-026
status: done
last_verified: 2026-11-01 23:15 — on-device grep: all 13 target feature names
`active=0`, `disabled>=1` across the whole tree; 5 edited XMLs re-pulled and
`xmllint --noout` OK; pulled hashes == staged hashes; `du -sk` 10337335 KB (unchanged).
next_step: none. `.bak` count on the tree = 0. Do not forget the cutout/DSU boot test
is TASK-024, not this task.

## Tool behaviour (sweet-rom-porting/scripts/xml_feature_toggle.py)
- `--dir <root> --plan <regex-file> [--apply] [--restore] [--decisions F.md]`
- Walks `--dir` for `*.xml`; matches `<feature|oplus-feature|oppo-feature name="...">`
  with `re.search` per plan line (anchors work, so use `^...$`).
- "Disable" = wrap the tag in `<!-- port-disabled ... -->` (not `false` attributes).
- `--apply` needs `--decisions` whose markdown table (last header cell `DECISION`)
  has every row starting KEEP/REMOVE/REPLACE/CONVERT/ADD/SKIP. Wrote
  `FEATURE_DECISIONS.md` here from the owner's TASK-026 brief.
- Writes `<file>.bak` next to each edited file; rewrites with LF newlines
  (normalises CRLF — restored CRLF by hand for `oplus.product.display_features.xml`).
- No python3 on the phone -> tool ran on the host over a staged copy of the 5 files,
  results pushed back with chown 0:0, chmod 0644, chcon u:object_r:system_file:s0.

## The 6 named XMLs — what actually exists
| prompt name | found |
|---|---|
| com.oplus.android.features.xml | **not present**; real name is `com.oplus.android-features.xml` (my_product + my_stock). No forbidden features -> untouched |
| com.oppo.features_allnet_android.xml | `my_product/etc/permissions/` ✔ edited |
| oplus.feature.android.xml | `my_product/etc/permissions/` ✔ edited (+ `my_engineering/` copy has different content, no forbidden features) |
| oplus.features.network.xml | **not present** anywhere; nearest is `oplus.features.connectivity.xml` (Wi-Fi/BT/NFC only, no 5G/VRR entries) -> untouched |
| oplus.product.display_features.xml | `my_product/etc/permissions/` ✔ edited |
| oplus.product.feature_multimedia.xml | **not present**; nearest `oplus.product.feature_multimedia_unique.xml` ✔ edited (+ `_common`, `system_ext/oplus.system.features_multimedia.xml` have no forbidden features) |

product/ and system_ext/ were searched: no copy of any of the 6 carries a
forbidden feature.

## Disabled (14 tags, 13 unique names)
| feature | file | before | after |
|---|---|---|---|
| oppo.hardware.fingerprint.optical.support | my_product/etc/permissions/com.oppo.features_allnet_android.xml | active | commented |
| oppo.common.support.curved.display | same | active | commented |
| oplus.software.vibrator_qcom_lmvibrator | same + oplus.feature.android.xml | active x2 | commented x2 |
| oplus.software.vibrator_lmvibrator | my_product/etc/permissions/oplus.feature.android.xml | active | commented |
| oplus.hardware.vibrator_xlinear_type | same | active | commented |
| oplus.software.display.resolution_switch_support | my_product/etc/permissions/oplus.product.display_features.xml | active | commented |
| oplus.software.app_resolution_switch | same | active | commented |
| oplus.software.display.dolby_vision_support | same | active | commented |
| oplus.software.display.adfr | my_product/etc/permissions/oplus.product.feature_multimedia_unique.xml | active | commented |
| oplus.software.display.adfr_v32_lp | my_product/etc/extension/com.oplus.oplus-feature.xml | active | commented |
| oplus.software.display.refreshrate_default_smart | multimedia_unique | active | commented |
| oplus.software.display.multi_device_decrease_refresh_rate | multimedia_unique | active | commented |
| oplus.software.radio.support_5g | my_product/etc/extension/com.oplus.oplus-feature.xml | active | commented |

Not present anywhere in the tree: alert slider (`oplus.software.audio.alert_slider`,
`oplus.software.vibration_threestage_key`), sharpness
(`oplus.software.display.sharpness_switch`), under-screen light sensor
(no `under_screen`/`uls`/`underscreen` feature name).

## Kept on purpose (not disabled)
- `oplus.software.display.dynamic_fps_switch` (framerate switch, sweet 120 Hz panel),
  `oplus.software.display.origin_roundcorner_support` (not in the owner's list),
  `oplus.software.display.hdr_vision_support`, `oplus.software.display.dual_lightsensor_support`,
  `oplus.software.vibrator_luxunvibrator`, `oplus.hardware.vibrator_oplus_v1`,
  `oplus.software.wlan.5g_160M_*` (Wi-Fi 5 GHz, NOT cellular 5G),
  all `oplus.software.radio.*` 5G *optimisation* flags (only `support_5g` was the capability flag).
- Note for the owner: `sweet-rom-porting/assets/feature_disable_plan.txt` was stale
  (dots instead of underscores -> matched nothing); a header note was added there and
  the verified plan is `agents/results/TASK-026/feature_disable_plan_task026.txt`.

## Verification (actual output)
- `xml_feature_toggle.py` dry run -> `total: 14`; `--apply` -> `total: 14`
- per-name grep on device -> every target `active=0 disabled>=1`
- keep-feature grep -> `aod_support active=1`, `hdr_vision_support active=1`,
  `android.hardware.fingerprint active=4`, `sensor.light active=2`, `wlan.wifi6 active=2`
- `xmllint --noout` on all 5 pulled-back files -> OK
- `diff before/after` -> 6/6/6/6/4 changed lines = exactly the 14 edits
- `du -sk /data/DNA/DNA_V2_FINAL` -> 10337335 (baseline 10337335)
- `find ... -name "*.bak" | wc -l` -> 0

## Log
- 23:00 adb stale server -> `adb kill-server && adb start-server` -> dd89fda1 online
- 23:02 6 named XMLs located (2 names do not exist, 1 is hyphenated)
- 23:03 grep tree for forbidden names -> 5G + adfr_v32_lp are in my_product/etc/extension/com.oplus.oplus-feature.xml
- 23:06 staged 5 files to /tmp/opencode/task026/stage, plan + decisions written
- 23:08 dry run -> 14 hits, 0 false positives
- 23:09 `--apply --decisions` -> 14, CRLF of display_features restored by hand
- 23:10 tar backup -> /data/DNA/v2_work/task026-backup/feature-xml-before-task026.tar
- 23:12 pushed 5 files, chown 0:0 / chmod 0644 / chcon system_file:s0
- 23:15 verified (see above); no reboot, no flash, no .bak left behind
