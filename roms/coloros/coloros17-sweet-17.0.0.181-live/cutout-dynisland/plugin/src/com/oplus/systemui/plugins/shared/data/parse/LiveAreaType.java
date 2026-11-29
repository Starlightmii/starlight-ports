package com.oplus.systemui.plugins.shared.data.parse;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class LiveAreaType {
    public static final LiveAreaType b;
    public static final LiveAreaType c;
    public static final LiveAreaType d;
    public static final LiveAreaType e;
    public static final LiveAreaType f;
    public static final LiveAreaType g;
    public static final /* synthetic */ LiveAreaType[] h;

    static {
        LiveAreaType liveAreaType = new LiveAreaType("CAPSULE", 0);
        b = liveAreaType;
        LiveAreaType liveAreaType2 = new LiveAreaType("HEAD", 1);
        c = liveAreaType2;
        LiveAreaType liveAreaType3 = new LiveAreaType("INFO", 2);
        d = liveAreaType3;
        LiveAreaType liveAreaType4 = new LiveAreaType("ASSIST", 3);
        e = liveAreaType4;
        LiveAreaType liveAreaType5 = new LiveAreaType("EXTENSION", 4);
        f = liveAreaType5;
        LiveAreaType liveAreaType6 = new LiveAreaType("MINI_CARD", 5);
        g = liveAreaType6;
        LiveAreaType[] liveAreaTypeArr = {liveAreaType, liveAreaType2, liveAreaType3, liveAreaType4, liveAreaType5, liveAreaType6, new LiveAreaType("AOD_CARD", 6)};
        h = liveAreaTypeArr;
        kotlin.enums.a.a(liveAreaTypeArr);
    }

    public static LiveAreaType valueOf(String str) {
        return (LiveAreaType) Enum.valueOf(LiveAreaType.class, str);
    }

    public static LiveAreaType[] values() {
        return (LiveAreaType[]) h.clone();
    }
}
