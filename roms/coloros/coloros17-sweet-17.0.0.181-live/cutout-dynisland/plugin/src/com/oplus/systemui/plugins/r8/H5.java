package com.oplus.systemui.plugins.r8;

import com.oplus.pantanal.log.common.ILog;

/* JADX INFO: loaded from: classes2.dex */
public final class H5 {
    public static final String a(int i) {
        if (i == 1) {
            return "card_config_change";
        }
        if (i == 2) {
            return "card_config_change_to_launcher";
        }
        switch (i) {
            case 4:
            case 8:
            case 16:
            case 64:
                return "card_config_change_to_launcher_system_ui";
            case 128:
                return "card_config_change_to_ums_headset";
            case 256:
            case 512:
                return "card_config_change_to_seedling_secondaryhome";
            case 2048:
                return "card_config_change_to_health";
            case 4096:
                return "card_config_change_to_car_launcher";
            case 8192:
                return "card_config_change_to_calendar";
            case 16384:
                return "card_config_change_to_speech_assistant";
            case 32768:
                return "card_config_change_to_full_search";
            case 65536:
                return "card_config_change_to_ums_ai_flow";
            case 262144:
                return "card_config_change_to_poi";
            case 1073741824:
                return "card_config_change_to_host_app";
            default:
                ILog.DefaultImpls.w$default(Oh.b, "CardConfigProxy", AbstractC0517rj.h(i, "invalid entrance "), false, null, false, 0, false, null, 252, null);
                return "";
        }
    }
}
