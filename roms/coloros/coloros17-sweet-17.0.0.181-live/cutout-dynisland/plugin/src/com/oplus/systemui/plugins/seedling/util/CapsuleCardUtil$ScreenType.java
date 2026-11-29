package com.oplus.systemui.plugins.seedling.util;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class CapsuleCardUtil$ScreenType {
    public static final CapsuleCardUtil$ScreenType b;
    public static final CapsuleCardUtil$ScreenType c;
    public static final CapsuleCardUtil$ScreenType d;
    public static final /* synthetic */ CapsuleCardUtil$ScreenType[] e;

    static {
        CapsuleCardUtil$ScreenType capsuleCardUtil$ScreenType = new CapsuleCardUtil$ScreenType("SMALL", 0);
        b = capsuleCardUtil$ScreenType;
        CapsuleCardUtil$ScreenType capsuleCardUtil$ScreenType2 = new CapsuleCardUtil$ScreenType("MIDDLE", 1);
        c = capsuleCardUtil$ScreenType2;
        CapsuleCardUtil$ScreenType capsuleCardUtil$ScreenType3 = new CapsuleCardUtil$ScreenType("LARGE", 2);
        d = capsuleCardUtil$ScreenType3;
        CapsuleCardUtil$ScreenType[] capsuleCardUtil$ScreenTypeArr = {capsuleCardUtil$ScreenType, capsuleCardUtil$ScreenType2, capsuleCardUtil$ScreenType3};
        e = capsuleCardUtil$ScreenTypeArr;
        kotlin.enums.a.a(capsuleCardUtil$ScreenTypeArr);
    }

    public static CapsuleCardUtil$ScreenType valueOf(String str) {
        return (CapsuleCardUtil$ScreenType) Enum.valueOf(CapsuleCardUtil$ScreenType.class, str);
    }

    public static CapsuleCardUtil$ScreenType[] values() {
        return (CapsuleCardUtil$ScreenType[]) e.clone();
    }
}
