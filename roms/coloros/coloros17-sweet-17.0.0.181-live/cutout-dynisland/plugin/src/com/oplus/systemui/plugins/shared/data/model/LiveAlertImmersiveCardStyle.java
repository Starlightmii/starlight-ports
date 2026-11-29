package com.oplus.systemui.plugins.shared.data.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class LiveAlertImmersiveCardStyle {
    public static final LiveAlertImmersiveCardStyle b;
    public static final LiveAlertImmersiveCardStyle c;
    public static final /* synthetic */ LiveAlertImmersiveCardStyle[] d;

    static {
        LiveAlertImmersiveCardStyle liveAlertImmersiveCardStyle = new LiveAlertImmersiveCardStyle("NORMAL_STYLE", 0);
        b = liveAlertImmersiveCardStyle;
        LiveAlertImmersiveCardStyle liveAlertImmersiveCardStyle2 = new LiveAlertImmersiveCardStyle("MEDIA_PLAYER_STYLE", 1);
        c = liveAlertImmersiveCardStyle2;
        LiveAlertImmersiveCardStyle[] liveAlertImmersiveCardStyleArr = {liveAlertImmersiveCardStyle, liveAlertImmersiveCardStyle2};
        d = liveAlertImmersiveCardStyleArr;
        kotlin.enums.a.a(liveAlertImmersiveCardStyleArr);
    }

    public static LiveAlertImmersiveCardStyle valueOf(String str) {
        return (LiveAlertImmersiveCardStyle) Enum.valueOf(LiveAlertImmersiveCardStyle.class, str);
    }

    public static LiveAlertImmersiveCardStyle[] values() {
        return (LiveAlertImmersiveCardStyle[]) d.clone();
    }
}
