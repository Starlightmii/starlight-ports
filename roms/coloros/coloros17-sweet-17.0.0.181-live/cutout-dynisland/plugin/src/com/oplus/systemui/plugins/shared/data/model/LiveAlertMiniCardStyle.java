package com.oplus.systemui.plugins.shared.data.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class LiveAlertMiniCardStyle {
    public static final LiveAlertMiniCardStyle b;
    public static final /* synthetic */ LiveAlertMiniCardStyle[] c;

    static {
        LiveAlertMiniCardStyle liveAlertMiniCardStyle = new LiveAlertMiniCardStyle("NORMAL_STYLE", 0);
        b = liveAlertMiniCardStyle;
        LiveAlertMiniCardStyle[] liveAlertMiniCardStyleArr = {liveAlertMiniCardStyle};
        c = liveAlertMiniCardStyleArr;
        kotlin.enums.a.a(liveAlertMiniCardStyleArr);
    }

    public static LiveAlertMiniCardStyle valueOf(String str) {
        return (LiveAlertMiniCardStyle) Enum.valueOf(LiveAlertMiniCardStyle.class, str);
    }

    public static LiveAlertMiniCardStyle[] values() {
        return (LiveAlertMiniCardStyle[]) c.clone();
    }
}
