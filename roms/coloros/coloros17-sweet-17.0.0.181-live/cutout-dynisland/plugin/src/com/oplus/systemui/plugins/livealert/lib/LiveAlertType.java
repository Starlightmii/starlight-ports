package com.oplus.systemui.plugins.livealert.lib;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class LiveAlertType {
    public static final LiveAlertType b;
    public static final LiveAlertType c;
    public static final /* synthetic */ LiveAlertType[] d;

    static {
        LiveAlertType liveAlertType = new LiveAlertType("IMMEDIATE", 0);
        b = liveAlertType;
        LiveAlertType liveAlertType2 = new LiveAlertType("LIVE", 1);
        c = liveAlertType2;
        LiveAlertType[] liveAlertTypeArr = {liveAlertType, liveAlertType2};
        d = liveAlertTypeArr;
        kotlin.enums.a.a(liveAlertTypeArr);
    }

    public static LiveAlertType valueOf(String str) {
        return (LiveAlertType) Enum.valueOf(LiveAlertType.class, str);
    }

    public static LiveAlertType[] values() {
        return (LiveAlertType[]) d.clone();
    }
}
