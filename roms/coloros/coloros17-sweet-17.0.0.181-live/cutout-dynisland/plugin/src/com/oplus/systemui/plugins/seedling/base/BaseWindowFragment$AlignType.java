package com.oplus.systemui.plugins.seedling.base;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class BaseWindowFragment$AlignType {
    public static final BaseWindowFragment$AlignType b;
    public static final BaseWindowFragment$AlignType c;
    public static final /* synthetic */ BaseWindowFragment$AlignType[] d;

    static {
        BaseWindowFragment$AlignType baseWindowFragment$AlignType = new BaseWindowFragment$AlignType("TOP", 0);
        b = baseWindowFragment$AlignType;
        BaseWindowFragment$AlignType baseWindowFragment$AlignType2 = new BaseWindowFragment$AlignType("CENTER", 1);
        c = baseWindowFragment$AlignType2;
        BaseWindowFragment$AlignType[] baseWindowFragment$AlignTypeArr = {baseWindowFragment$AlignType, baseWindowFragment$AlignType2, new BaseWindowFragment$AlignType("BOTTOM", 2)};
        d = baseWindowFragment$AlignTypeArr;
        kotlin.enums.a.a(baseWindowFragment$AlignTypeArr);
    }

    public static BaseWindowFragment$AlignType valueOf(String str) {
        return (BaseWindowFragment$AlignType) Enum.valueOf(BaseWindowFragment$AlignType.class, str);
    }

    public static BaseWindowFragment$AlignType[] values() {
        return (BaseWindowFragment$AlignType[]) d.clone();
    }
}
