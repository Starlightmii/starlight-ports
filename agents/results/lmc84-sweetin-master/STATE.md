# TASK lmc84-sweetin-master — build max-quality LMC 8.4 config

## State
task: lmc84-sweetin-master
status: done
last_verified: round4 local+device md5 6b7d3f78403f0ef86acaf42a61bcb97a; Starlight_Master.xml 157104 B, 2844 unique entries; ET.parse ok, 0 dups; cold launch pid 22496, topResumed CameraLauncher, no FATAL/ANR
next_step: none — user loads Starlight_Master.xml once from LMC Configs UI (double-tap near shutter) for the new VF settings to take effect

## Delivered (final standalone, renamed)
- /tmp/opencode/lmc_configs/Starlight_Master.xml (only local config copy, md5 771139cc...)
- /sdcard/LMC8.4/Starlight_Master.xml (same md5)
- old name removed from device and /tmp/opencode/lmc_configs/ (pristine base kept as _out/base_original.xml)
- old Starlight_Day/Face/Night copies removed from /tmp/opencode/lmc_configs/; device ones already removed earlier
- backups untouched: /sdcard/LMC8.4/Starlight_backup/ (base, prefs_orig, prefs_2026-11-08_before_master.xml)
- no shared_prefs write this round (config-only per constraint); live camera settings unchanged until user loads it

## Content (31 value edits vs pristine base)
Noise/AWB/tone/gamma/frames/bitrate (same as round 1):
- noise: main 31->74, _2 31->77, _3 31->75, _4 31->74, _5 31->74, front 93->76
- awb: main -1->37, _5 -1->37 (others already 36/34/37/35)
- tone: _3 0->51; gamma: _4 0->2, _5 0->2, front 0->2
- frames_hdr + zsl: main/_4 15->20, _2/_3/front 15->20, _5 kept 15
- bitrate 0->18 (120 Mbps), hevc 0->1
Viewfinder (round 2):
- pref_cam2api_nr_vf_mode_key 0->2 (Off -> High Quality); maps to CaptureRequest.NOISE_REDUCTION_MODE via jadxsrc1/defpackage/gfp.java:70; options pref_cam2api_entries/entryvalues = Off 0, Fast 1, High Quality 2, ZSL 3
- show_button_af 0->1, show_button_expslide 0->1, show_button_hdrnet 0->1, show_button_pat 0->1, show_button_upscale 0->1, show_button_tf 0->1 (master pref_show_buttons_key already 1)
- verified already-optimal: pref_vfres_key=1 (1080p high-res VF; jmt.java 0->480 else 1080), pref_temporalbin_key=1, all pref_img_key*=0 (auto JPEG/YUV format)
- left untouched (present but no code/resource mapping in R17): pref_c2a_livehdr_key, pref_vffps_high/low_key; electron_pf_key absent from APK, not added
- pref_getlivehdr_key left 0 (it actually drives CameraAPI2Keys.CONTROL_LIVE_HDR_MODE as "Samsung metering", unverified on HM2)

## Verification evidence
- ET.parse: root map, 2834 entries / 2834 unique, types string 2798 / boolean 23 / int 8 / long 3 / set 1 / float 1; duplicate keys none; key set identical to pristine base
- device: md5 match 771139cc2a4284d99015dd0d1ae22e91, grep count 2834, file ends </map>
- adb cold launch: Status ok / COLD / TotalTime 1551 ms, pid 25151, focus CameraLauncher, no FATAL/AndroidRuntime/ANR
- APK arrays used: pref_cam2api_entries [Off, Fast, High Quality, ZSL] / values [0,1,2,3]; pref_c2aa_entries [Auto, JPEG, YUV] / [0,-1,1]; design_entries etc.
- web research: XDA OnePlus 8 Pro LMC profile (VF NR OFF caused low-light shenanigans; HDRNet vs HDR+Enhanced frames), celsoazevedo config note (RN device config reverted "viewfinder noise reduction to fast"), confirming 0/1/2/3 semantics

## Log
- 2026-11-08 10:08 built Starlight_Master.xml from final config (+7 VF values), validated, md5 771139cc...
- 2026-11-08 10:08 pushed to /sdcard/LMC8.4/, removed old Lmc8.4_R17_Prashant_Reboot_V1.3.xml, removed old local copies
- 2026-11-08 10:08 force-stop + cold launch ok (pid 25151, 1551 ms), no crash
- earlier: built/applied base tuning (md5 0a8e7e...), removed Starlight Day/Face/Night, backups kept


## Round 4 — auto-naming + Starlight keys (2026-11-08)
Config additions (10, all <string> "0"/"1"):
- pref_starlight_smartname_key=1 (Smart auto naming; default true)
- pref_date_key=0 -> filename date yyyyMMdd_HHmmss_lmc_8.4 (ikv.java:29); keeps the TS regex matched
- pref_xmlfilename_key=1 -> skip config-name substitution (ikv.java:30; title "Remove config name")
- pref_starlight_overlay_key=1, pref_starlight_glass_key=1, pref_starlight_motion_key=1, pref_starlight_glass_intensity=1
- pref_starlight_stab_key=1 (EIS standard; entries Off/EIS/EIS+OIS/Aggressive = 0/1/2/3)
- pref_starlight_media_opener_key=0 (com.coloros.gallery3d; verified installed on device)
- pref_video_stabilization_key=1 (EIS; htu.java default true)
- prefix_key kept "DSC_" — REQUIRED: smartname scanner only matches _Starlight/DSC_/IMG_/VID_/TIMELAPSE_ (StarlightProvider scan() ~line 1418); "Starlight_" prefix would never be renamed.
Smart rename verified: rename() builds Category_TIMESTAMP_Starlight.ext, extension preserved; classify() 108MP>=8000px, B&W monochrome, Macro focal 3.8-5.0, Person face, Selfie <=2600px & focal<3.8, Night ISO>=800 or exp>=0.08s, Wide focal 2.6-3.8 else Photo.
Research: downloaded 4 RN10Pro configs (intro555, SAIF-MAHE, RTTG, Redmi-Note-10-Pro) into /tmp/opencode/lmc_configs/_research/. No safe non-lib consensus change adopted: all differ on model 18 vs 11, hdrnet 0 vs 1, stream_opmode 2 vs 1, lib patches; those need A/B, not bundled. Explicitly left hexagon=1 (already present line 2516).
Verification: ET.parse 2844/2844 unique; device md5 6b7d3f78..., ends </map>; cold launch ok pid 22496, no FATAL/ANR; no shared_prefs write.
