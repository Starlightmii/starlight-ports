package com.oplus.systemui.plugins.shared.data.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class LiveAlertCapsuleStyle {
    public static final LiveAlertCapsuleStyle b;
    public static final LiveAlertCapsuleStyle c;
    public static final /* synthetic */ LiveAlertCapsuleStyle[] d;

    static {
        LiveAlertCapsuleStyle liveAlertCapsuleStyle = new LiveAlertCapsuleStyle("NONE", 0);
        b = liveAlertCapsuleStyle;
        LiveAlertCapsuleStyle liveAlertCapsuleStyle2 = new LiveAlertCapsuleStyle("NORMAL_STYLE", 1);
        c = liveAlertCapsuleStyle2;
        LiveAlertCapsuleStyle[] liveAlertCapsuleStyleArr = {liveAlertCapsuleStyle, liveAlertCapsuleStyle2, new LiveAlertCapsuleStyle("ICONS_STYLE", 2), new LiveAlertCapsuleStyle("MEDIA_PLAYER_STYLE", 3)};
        d = liveAlertCapsuleStyleArr;
        kotlin.enums.a.a(liveAlertCapsuleStyleArr);
    }

    public static LiveAlertCapsuleStyle valueOf(String str) {
        return (LiveAlertCapsuleStyle) Enum.valueOf(LiveAlertCapsuleStyle.class, str);
    }

    public static LiveAlertCapsuleStyle[] values() {
        return (LiveAlertCapsuleStyle[]) d.clone();
    }
}
