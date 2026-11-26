#!/system/bin/sh
setprop persist.sys.oplus.nandswap.condition true
setprop persist.sys.oplus.nandswap.cfg "2,4,6"
setprop persist.sys.oplus.nandswap.storage.min 1
if [ ! -f /data/misc/oplus_hal/.cos_sweet_zram_4g_v1 ]; then
    setprop persist.sys.oplus.nandswap true
    setprop persist.sys.oplus.nandswap.lvl 1
    setprop persist.sys.oplus.nandswap.swapsize 4
    setprop persist.sys.oplus.nandswap.swapsize.curr 4
    touch /data/misc/oplus_hal/.cos_sweet_zram_4g_v1
fi
ns_en=$(getprop persist.sys.oplus.nandswap)
ns_lvl=$(getprop persist.sys.oplus.nandswap.lvl)
case "$ns_lvl" in
    0|1|2) ;;
    *) ns_lvl=1; setprop persist.sys.oplus.nandswap.lvl 1 ;;
esac
if [ "$ns_en" = "false" ]; then
    setprop sys.cos.zram_target 0
elif [ "$ns_lvl" = "0" ]; then
    setprop sys.cos.zram_target 2
elif [ "$ns_lvl" = "2" ]; then
    setprop sys.cos.zram_target 6
else
    setprop persist.sys.oplus.nandswap true
    setprop sys.cos.zram_target 4
fi
setprop debug.sf.oplus_display_trace.enable 0
setprop persist.sys.force_sw_gles 0
setprop persist.sys.oplus.systemui.dynamic_blur false
setprop persist.sys.oplus.blur.max_active_windows 1
setprop persist.sys.oplus.blur.dirty_skip true
setprop debug.oplus.systrace_enhance false
setprop persist.sys.input_java_level 0
setprop persist.sys.input_native_level 0
setprop debug.screencapdump.enable false
setprop debug.sys.wmblackdetect.enable false
setprop sys.oplus.smart.trace ""
setprop sys.oplus.storage.tracing.switch 0
setprop sys.oplus.storage.tracing.enable 0
ota_ver=$(getprop ro.build.version.ota)
[ -n "$ota_ver" ] || ota_ver=default
prov_stamp=/data/misc/oplus_hal/.cos_sweet_provision_v4
if [ "$(cat "$prov_stamp" 2>/dev/null)" != "$ota_ver" ]; then
    pm grant com.qualcomm.qti.cne android.permission.READ_PHONE_STATE >/dev/null 2>&1 || true
    for perm in CAMERA READ_PHONE_STATE READ_EXTERNAL_STORAGE POST_NOTIFICATIONS; do
        pm grant org.codeaurora.ims android.permission.$perm >/dev/null 2>&1 || true
    done
    for perm in CAMERA RECORD_AUDIO READ_MEDIA_IMAGES READ_MEDIA_VIDEO ACCESS_FINE_LOCATION ACCESS_COARSE_LOCATION POST_NOTIFICATIONS; do
        pm grant com.oplus.camera android.permission.$perm >/dev/null 2>&1 || true
    done
    for pkg in com.android.contacts com.android.incallui com.android.mms com.oplus.blacklistapp com.ted.number com.oplus.callrecorder com.oplus.phonenoareainquire; do
        pm enable $pkg >/dev/null 2>&1 || true
        cmd package set-stopped-state --user 0 $pkg false >/dev/null 2>&1 || true
    done
    pm enable com.android.contacts/com.android.contacts.DialtactsActivityAlias >/dev/null 2>&1 || true
    pm enable com.android.contacts/com.android.contacts.PeopleActivityAlias >/dev/null 2>&1 || true
    if [ ! -f /data/misc/oplus_hal/.cos_sweet_stock_comms_v1 ]; then
        cmd role add-role-holder --user 0 android.app.role.DIALER com.android.contacts 0 >/dev/null 2>&1 || true
        cmd role add-role-holder --user 0 android.app.role.SMS com.android.mms 0 >/dev/null 2>&1 || true
        touch /data/misc/oplus_hal/.cos_sweet_stock_comms_v1
    fi
    if [ "$(getprop ro.boot.product.vendor.sku)" = "sweet" ] && pm list features 2>/dev/null | grep -q 'feature:android.hardware.nfc$'; then
        pm enable com.android.nfc >/dev/null 2>&1 || true
        cmd package set-stopped-state --user 0 com.android.nfc false >/dev/null 2>&1 || true
    fi
    for pkg in com.oplus.cota com.oplus.romupdate com.oplus.sauhelper com.oplus.olc com.oplus.onetrace com.oplus.lfeh com.oplus.statistics.rom com.oplus.qualityprotect com.android.traceur com.google.android.modulemetadata com.oplus.powermonitor com.oplus.framework.network.drs com.coloros.activation com.oplus.obrain com.oplus.blur com.heytap.htms com.qualcomm.qti.workloadclassifier com.oplus.sau; do
        pm disable-user --user 0 $pkg >/dev/null 2>&1 || true
    done
    pm enable com.oplus.ota >/dev/null 2>&1 || true
    pm disable com.oplus.athena/com.oplus.athena.client.action.em.EmService >/dev/null 2>&1 || true
    settings put global network_recommendations_enabled -1 >/dev/null 2>&1 || true
    cmd deviceidle whitelist +com.oneplus.volumeringer >/dev/null 2>&1 || true
    appops set com.oneplus.volumeringer SYSTEM_ALERT_WINDOW allow >/dev/null 2>&1 || true
    appops set com.oneplus.volumeringer RUN_IN_BACKGROUND allow >/dev/null 2>&1 || true
    appops set com.oneplus.volumeringer RUN_ANY_IN_BACKGROUND allow >/dev/null 2>&1 || true
    cmd notification allow_dnd com.oneplus.volumeringer >/dev/null 2>&1 || true
    cmd device_config put activity_manager_native_boot bcast_max_running_process_queues 2 default >/dev/null 2>&1 || settings put config activity_manager_native_boot/bcast_max_running_process_queues 2 default >/dev/null 2>&1 || true
    for s in window_animation_scale transition_animation_scale animator_duration_scale; do
        v=$(settings get global $s)
        if [ "$v" = "null" ] || [ -z "$v" ]; then settings put global $s 1.0; fi
    done
    if [ ! -f /data/misc/oplus_hal/.cos_sweet_blur_v2 ]; then
        settings put system animationBlurrySwitch 0
        settings put system system_material_blur_enable 0
        touch /data/misc/oplus_hal/.cos_sweet_blur_v2
    fi
    dm_bg=$(settings get system DarkMode_BackgroundMaxL_System)
    if [ "$dm_bg" = "null" ] || [ -z "$dm_bg" ]; then settings put system DarkMode_BackgroundMaxL_System 0.0; fi
    if [ ! -f /data/misc/oplus_hal/.cos_sweet_qs_ringer_v2 ]; then
        settings delete secure oplus_sysui_qs_tiles >/dev/null 2>&1 || true
        settings delete secure qs_auto_tiles >/dev/null 2>&1 || true
        touch /data/misc/oplus_hal/.cos_sweet_qs_ringer_v2
    fi
    sl=$(settings get secure smart_lock_enable)
    if [ "$sl" = "null" ] || [ -z "$sl" ]; then settings put secure smart_lock_enable 0; fi
    fp_sw=$(settings get secure oplus_customize_fingerprint_unlock_switch)
    if [ "$fp_sw" = "null" ] || [ -z "$fp_sw" ] || [ "$fp_sw" = "-1" ]; then settings put secure oplus_customize_fingerprint_unlock_switch 1; fi
    fp_way=$(settings get secure way_to_unlock_when_screen_off)
    if [ "$fp_way" = "null" ] || [ -z "$fp_way" ]; then settings put secure way_to_unlock_when_screen_off 0; fi
    if [ ! -f /data/misc/oplus_hal/.cos_sweet_power_v2 ]; then
        settings put secure gesture_mistouch_prevention_enable 0 >/dev/null 2>&1 || true
        settings put system key_is_open_prevent_mode false >/dev/null 2>&1 || true
        settings put global wifi_scan_always_enabled 0 >/dev/null 2>&1 || true
        settings put global ble_scan_always_enabled 0 >/dev/null 2>&1 || true
        settings put global ble_scan_balanced_interval_ms 4096 >/dev/null 2>&1 || true
        settings put global ble_scan_balanced_window_ms 102 >/dev/null 2>&1 || true
        settings put global ble_scan_low_power_interval_ms 5120 >/dev/null 2>&1 || true
        settings put global ble_scan_low_power_window_ms 64 >/dev/null 2>&1 || true
        touch /data/misc/oplus_hal/.cos_sweet_power_v2
    fi
    settings put system key_is_open_prevent_mode false >/dev/null 2>&1 || true
    settings put global ble_scan_balanced_interval_ms 4096 >/dev/null 2>&1 || true
    settings put global ble_scan_balanced_window_ms 102 >/dev/null 2>&1 || true
    settings put global ble_scan_low_power_interval_ms 5120 >/dev/null 2>&1 || true
    settings put global ble_scan_low_power_window_ms 64 >/dev/null 2>&1 || true
    settings put global tether_dun_required 0 >/dev/null 2>&1 || true
    echo "$ota_ver" > "$prov_stamp"
fi
if [ ! -f /data/misc/oplus_hal/.cos_sweet_setupwiz_disabled_v1 ]; then
    if [ "$(settings get secure user_setup_complete)" = "1" ] && [ "$(settings get global device_provisioned)" = "1" ]; then
        pm disable-user --user 0 com.google.android.setupwizard >/dev/null 2>&1 || true
        touch /data/misc/oplus_hal/.cos_sweet_setupwiz_disabled_v1
    fi
fi
if [ ! -f /data/misc/oplus_hal/.cos_sweet_density_v1 ]; then
    cur_dd=$(settings get secure display_density_forced)
    cur_idx=$(settings get system display_density_index_manual)
    if [ "$cur_dd" = "480" ]; then
        cmd window density reset >/dev/null 2>&1 || settings delete secure display_density_forced >/dev/null 2>&1 || true
        settings put system display_density_index_manual 1 >/dev/null 2>&1 || true
    elif [ "$cur_idx" = "2" ] && { [ "$cur_dd" = "null" ] || [ -z "$cur_dd" ]; }; then
        settings put system display_density_index_manual 1 >/dev/null 2>&1 || true
    fi
    settings delete secure oplus_customize_screen_resolution_adjust >/dev/null 2>&1 || true
    settings delete secure oplus_customize_screen_resolution_backup >/dev/null 2>&1 || true
    touch /data/misc/oplus_hal/.cos_sweet_density_v1
fi
sleep 6
setprop sys.cos.post_boot_tune 1
setprop debug.sf.oplus_display_trace.enable 0
setprop debug.oplus.systrace_enhance false
setprop debug.screencapdump.enable false
setprop debug.sys.wmblackdetect.enable false
cmd protolog_configuration logcat disable WM_DEBUG_TASKS >/dev/null 2>&1 || true
cur_rr=$(settings get secure oplus_customize_screen_refresh_rate)
case "$cur_rr" in
    0|1|2|3|4|8) ;;
    *)
        settings put secure oplus_customize_screen_refresh_rate 3 default
        cur_rr=3
        ;;
esac
settings put secure oplus_customize_screen_refresh_rate_mark 1 >/dev/null 2>&1 || true
if [ "$cur_rr" = "2" ]; then
    settings put system peak_refresh_rate 60.0
else
    settings put system peak_refresh_rate 120.0
fi
for p_su in $(pidof com.android.systemui 2>/dev/null); do
    renice -n -8 -p $p_su >/dev/null 2>&1 || true
done
for irq in $(grep -iE 'goodix_ts|fts_ts|dsi_ctrl' /proc/interrupts 2>/dev/null | cut -d: -f1); do
    echo 6-7 > /proc/irq/${irq}/smp_affinity_list 2>/dev/null || true
done
am startservice -n com.oneplus.volumeringer/.VolumeRingerService >/dev/null 2>&1 || true
cmd device_config put activity_manager no_kill_cached_processes_post_boot_completed_duration_millis 60000 default >/dev/null 2>&1 || settings put config activity_manager/no_kill_cached_processes_post_boot_completed_duration_millis 60000 default >/dev/null 2>&1 || true
sleep 45
cmd device_config put activity_manager no_kill_cached_processes_post_boot_completed_duration_millis 60000 default >/dev/null 2>&1 || settings put config activity_manager/no_kill_cached_processes_post_boot_completed_duration_millis 60000 default >/dev/null 2>&1 || true
if [ ! -f /data/misc/oplus_hal/.cos_sweet_bg_dexopt_v3 ]; then
    sleep 240
    cmd package bg-dexopt-job >/dev/null 2>&1 && touch /data/misc/oplus_hal/.cos_sweet_bg_dexopt_v3 || true
fi
