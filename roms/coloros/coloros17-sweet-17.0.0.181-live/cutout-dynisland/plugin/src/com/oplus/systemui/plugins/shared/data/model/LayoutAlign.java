package com.oplus.systemui.plugins.shared.data.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class LayoutAlign {
    public static final LayoutAlign b;
    public static final LayoutAlign c;
    public static final LayoutAlign d;
    public static final LayoutAlign e;
    public static final /* synthetic */ LayoutAlign[] f;

    static {
        LayoutAlign layoutAlign = new LayoutAlign("DEFAULT", 0);
        b = layoutAlign;
        LayoutAlign layoutAlign2 = new LayoutAlign("CENTER", 1);
        c = layoutAlign2;
        LayoutAlign layoutAlign3 = new LayoutAlign("TOP", 2);
        d = layoutAlign3;
        LayoutAlign layoutAlign4 = new LayoutAlign("BOTTOM", 3);
        e = layoutAlign4;
        LayoutAlign[] layoutAlignArr = {layoutAlign, layoutAlign2, layoutAlign3, layoutAlign4};
        f = layoutAlignArr;
        kotlin.enums.a.a(layoutAlignArr);
    }

    public static LayoutAlign valueOf(String str) {
        return (LayoutAlign) Enum.valueOf(LayoutAlign.class, str);
    }

    public static LayoutAlign[] values() {
        return (LayoutAlign[]) f.clone();
    }
}
