package com.oplus.systemui.plugins.shared.template.component.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class SizeType {
    public static final SizeType b;
    public static final SizeType c;
    public static final SizeType d;
    public static final SizeType e;
    public static final /* synthetic */ SizeType[] f;

    static {
        SizeType sizeType = new SizeType("MINI", 0);
        b = sizeType;
        SizeType sizeType2 = new SizeType("SMALL", 1);
        c = sizeType2;
        SizeType sizeType3 = new SizeType("REGULAR", 2);
        d = sizeType3;
        SizeType sizeType4 = new SizeType("LARGE", 3);
        e = sizeType4;
        SizeType[] sizeTypeArr = {sizeType, sizeType2, sizeType3, sizeType4};
        f = sizeTypeArr;
        kotlin.enums.a.a(sizeTypeArr);
    }

    public static SizeType valueOf(String str) {
        return (SizeType) Enum.valueOf(SizeType.class, str);
    }

    public static SizeType[] values() {
        return (SizeType[]) f.clone();
    }
}
