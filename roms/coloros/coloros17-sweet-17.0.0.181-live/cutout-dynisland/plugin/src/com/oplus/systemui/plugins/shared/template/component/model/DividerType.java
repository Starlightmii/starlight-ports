package com.oplus.systemui.plugins.shared.template.component.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class DividerType {
    public static final DividerType b;
    public static final DividerType c;
    public static final DividerType d;
    public static final DividerType e;
    public static final DividerType f;
    public static final DividerType g;
    public static final /* synthetic */ DividerType[] h;

    static {
        DividerType dividerType = new DividerType("NORMAL", 0);
        b = dividerType;
        DividerType dividerType2 = new DividerType("DASHED", 1);
        c = dividerType2;
        DividerType dividerType3 = new DividerType("PIC", 2);
        d = dividerType3;
        DividerType dividerType4 = new DividerType("PROGRESS", 3);
        e = dividerType4;
        DividerType dividerType5 = new DividerType("DOTTED", 4);
        f = dividerType5;
        DividerType dividerType6 = new DividerType("DOTTED_SMALL", 5);
        g = dividerType6;
        DividerType[] dividerTypeArr = {dividerType, dividerType2, dividerType3, dividerType4, dividerType5, dividerType6};
        h = dividerTypeArr;
        kotlin.enums.a.a(dividerTypeArr);
    }

    public static DividerType valueOf(String str) {
        return (DividerType) Enum.valueOf(DividerType.class, str);
    }

    public static DividerType[] values() {
        return (DividerType[]) h.clone();
    }
}
