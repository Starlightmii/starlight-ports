package com.oplus.systemui.plugins.shared.data.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class LiveAlertCardStyle {
    public static final LiveAlertCardStyle b;
    public static final LiveAlertCardStyle c;
    public static final LiveAlertCardStyle d;
    public static final LiveAlertCardStyle e;
    public static final LiveAlertCardStyle f;
    public static final LiveAlertCardStyle g;
    public static final LiveAlertCardStyle h;
    public static final LiveAlertCardStyle i;
    public static final LiveAlertCardStyle j;
    public static final /* synthetic */ LiveAlertCardStyle[] k;

    static {
        LiveAlertCardStyle liveAlertCardStyle = new LiveAlertCardStyle("NONE", 0);
        b = liveAlertCardStyle;
        LiveAlertCardStyle liveAlertCardStyle2 = new LiveAlertCardStyle("CALL_STYLE", 1);
        c = liveAlertCardStyle2;
        LiveAlertCardStyle liveAlertCardStyle3 = new LiveAlertCardStyle("STANDARD_STYLE", 2);
        d = liveAlertCardStyle3;
        LiveAlertCardStyle liveAlertCardStyle4 = new LiveAlertCardStyle("BIGTEXT_STYLE", 3);
        e = liveAlertCardStyle4;
        LiveAlertCardStyle liveAlertCardStyle5 = new LiveAlertCardStyle("CUSTOM_STYLE", 4);
        f = liveAlertCardStyle5;
        LiveAlertCardStyle liveAlertCardStyle6 = new LiveAlertCardStyle("PROGRESS_STYLE", 5);
        LiveAlertCardStyle liveAlertCardStyle7 = new LiveAlertCardStyle("PROGRESS_BUTTON_STYLE", 6);
        g = liveAlertCardStyle7;
        LiveAlertCardStyle liveAlertCardStyle8 = new LiveAlertCardStyle("MULTI_PAGE_STYLE", 7);
        h = liveAlertCardStyle8;
        LiveAlertCardStyle liveAlertCardStyle9 = new LiveAlertCardStyle("MEDIA_PLAYER_STYLE", 8);
        i = liveAlertCardStyle9;
        LiveAlertCardStyle liveAlertCardStyle10 = new LiveAlertCardStyle("MULTI_MEDIA_PLAYER_STYLE", 9);
        LiveAlertCardStyle liveAlertCardStyle11 = new LiveAlertCardStyle("METRIC_STYLE", 10);
        j = liveAlertCardStyle11;
        LiveAlertCardStyle[] liveAlertCardStyleArr = {liveAlertCardStyle, liveAlertCardStyle2, liveAlertCardStyle3, liveAlertCardStyle4, liveAlertCardStyle5, liveAlertCardStyle6, liveAlertCardStyle7, liveAlertCardStyle8, liveAlertCardStyle9, liveAlertCardStyle10, liveAlertCardStyle11};
        k = liveAlertCardStyleArr;
        kotlin.enums.a.a(liveAlertCardStyleArr);
    }

    public static LiveAlertCardStyle valueOf(String str) {
        return (LiveAlertCardStyle) Enum.valueOf(LiveAlertCardStyle.class, str);
    }

    public static LiveAlertCardStyle[] values() {
        return (LiveAlertCardStyle[]) k.clone();
    }
}
