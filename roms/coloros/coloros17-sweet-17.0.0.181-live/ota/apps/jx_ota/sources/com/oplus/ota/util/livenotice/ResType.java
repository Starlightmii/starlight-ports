package com.oplus.ota.util.livenotice;

import com.heytap.backup.sdk.common.plugin.BRPluginConfigParser;
import com.heytap.backup.sdk.common.utils.Constants;

/* JADX INFO: loaded from: classes2.dex */
enum ResType {
    DRAWABLE("drawable"),
    ICON("icon"),
    RAW("raw"),
    ANIM_DRAWABLE("animDrawable"),
    ANIM("anim"),
    JSON(BRPluginConfigParser.JSON_ENCODE),
    COLOR_INT("colorInt"),
    COLOR("color"),
    INTENT(Constants.MessagerConstants.INTENT_KEY),
    PENDING_INTENT("pi"),
    STATE_LIST("stateList"),
    LINEAR_GRADIENT("linear_gradient"),
    RADIAL_GRADIENT("radial_gradient"),
    SWEEP_GRADIENT("sweep_gradient");

    private final String mTypeName;

    ResType(String str) {
        this.mTypeName = str;
    }

    public String getTypeName() {
        return this.mTypeName;
    }
}
