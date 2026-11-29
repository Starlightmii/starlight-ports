package com.oplus.common;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ScreenUtil$ScreenType {
    public static final ScreenUtil$ScreenType LARGE;
    public static final ScreenUtil$ScreenType MEDIUM;
    public static final ScreenUtil$ScreenType SMALL;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ ScreenUtil$ScreenType[] f7370a;

    static {
        ScreenUtil$ScreenType screenUtil$ScreenType = new ScreenUtil$ScreenType("SMALL", 0);
        SMALL = screenUtil$ScreenType;
        ScreenUtil$ScreenType screenUtil$ScreenType2 = new ScreenUtil$ScreenType("MEDIUM", 1);
        MEDIUM = screenUtil$ScreenType2;
        ScreenUtil$ScreenType screenUtil$ScreenType3 = new ScreenUtil$ScreenType("LARGE", 2);
        LARGE = screenUtil$ScreenType3;
        f7370a = new ScreenUtil$ScreenType[]{screenUtil$ScreenType, screenUtil$ScreenType2, screenUtil$ScreenType3};
    }

    public static ScreenUtil$ScreenType valueOf(String str) {
        return (ScreenUtil$ScreenType) Enum.valueOf(ScreenUtil$ScreenType.class, str);
    }

    public static ScreenUtil$ScreenType[] values() {
        return (ScreenUtil$ScreenType[]) f7370a.clone();
    }
}
