package com.oplus.systemui.plugins.shared.api;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class LiveAlertStyle {
    public static final LiveAlertStyle b;
    public static final LiveAlertStyle c;
    public static final LiveAlertStyle d;
    public static final LiveAlertStyle e;
    public static final LiveAlertStyle f;
    public static final LiveAlertStyle g;
    public static final LiveAlertStyle h;
    public static final /* synthetic */ LiveAlertStyle[] i;

    static {
        LiveAlertStyle liveAlertStyle = new LiveAlertStyle("NONE", 0);
        b = liveAlertStyle;
        LiveAlertStyle liveAlertStyle2 = new LiveAlertStyle("NORMAL_CAPSULE", 1);
        c = liveAlertStyle2;
        LiveAlertStyle liveAlertStyle3 = new LiveAlertStyle("IRREGULAR_CAPSULE", 2);
        LiveAlertStyle liveAlertStyle4 = new LiveAlertStyle("NORMAL_CARD", 3);
        d = liveAlertStyle4;
        LiveAlertStyle liveAlertStyle5 = new LiveAlertStyle("NOTIFICATION_CARD", 4);
        e = liveAlertStyle5;
        LiveAlertStyle liveAlertStyle6 = new LiveAlertStyle("AOD_CARD", 5);
        f = liveAlertStyle6;
        LiveAlertStyle liveAlertStyle7 = new LiveAlertStyle("NOTIFICATION_MINI_CARD", 6);
        g = liveAlertStyle7;
        LiveAlertStyle liveAlertStyle8 = new LiveAlertStyle("IMMERSIVE_CARD", 7);
        h = liveAlertStyle8;
        LiveAlertStyle[] liveAlertStyleArr = {liveAlertStyle, liveAlertStyle2, liveAlertStyle3, liveAlertStyle4, liveAlertStyle5, liveAlertStyle6, liveAlertStyle7, liveAlertStyle8};
        i = liveAlertStyleArr;
        kotlin.enums.a.a(liveAlertStyleArr);
    }

    public static LiveAlertStyle valueOf(String str) {
        return (LiveAlertStyle) Enum.valueOf(LiveAlertStyle.class, str);
    }

    public static LiveAlertStyle[] values() {
        return (LiveAlertStyle[]) i.clone();
    }
}
