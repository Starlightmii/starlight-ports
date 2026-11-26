# FEATURE_DECISIONS.md — owner decisions for TASK-026 (transcribed from the owner's task instruction, 2026-11-01)

Gate file for `scripts/xml_feature_toggle.py --apply`. Every row below is an
explicit owner decision from the TASK-026 brief; no row is left undecided.

| id | feature | reason | DECISION |
|---|---|---|---|
| optical-fp | oppo.hardware.fingerprint.optical.support | sweet has a side-mounted capacitive sensor, not optical | CONVERT |
| curved-display | oppo.common.support.curved.display | sweet is a flat AMOLED | CONVERT |
| lm-vibrator | oplus.software.vibrator_qcom_lmvibrator | donor LM vibrator stack | CONVERT |
| lm-vibrator-2 | oplus.software.vibrator_lmvibrator | donor LM vibrator stack | CONVERT |
| xlinear-vibrator | oplus.hardware.vibrator_xlinear_type | donor X-axis linear motor type | CONVERT |
| 5g | oplus.software.radio.support_5g | sweet is 4G-only (SM7150) | CONVERT |
| adfr | oplus.software.display.adfr | donor adaptive refresh, sweet panel has no ADFR/LTPO | CONVERT |
| adfr-v32-lp | oplus.software.display.adfr_v32_lp | donor adaptive refresh | CONVERT |
| refreshrate-default-smart | oplus.software.display.refreshrate_default_smart | smart/adaptive default refresh depends on ADFR | CONVERT |
| multi-device-decrease-refresh-rate | oplus.software.display.multi_device_decrease_refresh_rate | donor VRR cooperation | CONVERT |
| resolution-switch | oplus.software.display.resolution_switch_support | sweet has one FHD+ resolution, no switch | CONVERT |
| app-resolution-switch | oplus.software.app_resolution_switch | same as above, per-app variant | CONVERT |
| dolby-vision | oplus.software.display.dolby_vision_support | donor Dolby Vision panel | CONVERT |
| alert-slider | oplus.software.audio.alert_slider | sweet has no alert slider (not present in tree) | CONVERT |
| sharpness | oplus.software.display.sharpness_switch | donor sharpness control (not present in tree) | CONVERT |
| under-screen-light-sensor | under-screen ambient light sensor feature | sweet uses a normal ALS (not present in tree) | CONVERT |
| keep-rest | all other feature entries in the touched XMLs | they apply to sweet (audio, wifi, camera, face, light sensor, aod, ...) | KEEP |
