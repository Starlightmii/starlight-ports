package com.oplus.systemui.plugins.shared.template.component.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class FontWeight {
    public static final FontWeight b;
    public static final FontWeight c;
    public static final FontWeight d;
    public static final /* synthetic */ FontWeight[] e;

    static {
        FontWeight fontWeight = new FontWeight("REGULAR", 0);
        b = fontWeight;
        FontWeight fontWeight2 = new FontWeight("MEDIUM", 1);
        c = fontWeight2;
        FontWeight fontWeight3 = new FontWeight("SEMIBOLD", 2);
        d = fontWeight3;
        FontWeight[] fontWeightArr = {fontWeight, fontWeight2, fontWeight3};
        e = fontWeightArr;
        kotlin.enums.a.a(fontWeightArr);
    }

    public static FontWeight valueOf(String str) {
        return (FontWeight) Enum.valueOf(FontWeight.class, str);
    }

    public static FontWeight[] values() {
        return (FontWeight[]) e.clone();
    }
}
