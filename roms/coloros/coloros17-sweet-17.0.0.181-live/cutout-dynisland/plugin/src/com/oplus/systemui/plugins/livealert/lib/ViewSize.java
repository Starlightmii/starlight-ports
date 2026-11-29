package com.oplus.systemui.plugins.livealert.lib;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ViewSize {
    public static final ViewSize b;
    public static final ViewSize c;
    public static final ViewSize d;
    public static final ViewSize e;
    public static final ViewSize f;
    public static final /* synthetic */ ViewSize[] g;

    static {
        ViewSize viewSize = new ViewSize("VIEW_SIZE_NONE", 0);
        b = viewSize;
        ViewSize viewSize2 = new ViewSize("VIEW_SIZE_SM", 1);
        c = viewSize2;
        ViewSize viewSize3 = new ViewSize("VIEW_SIZE_MD", 2);
        d = viewSize3;
        ViewSize viewSize4 = new ViewSize("VIEW_SIZE_LG", 3);
        e = viewSize4;
        ViewSize viewSize5 = new ViewSize("VIEW_SIZE_IMMERSIVE", 4);
        f = viewSize5;
        ViewSize[] viewSizeArr = {viewSize, viewSize2, viewSize3, viewSize4, viewSize5};
        g = viewSizeArr;
        kotlin.enums.a.a(viewSizeArr);
    }

    public static ViewSize valueOf(String str) {
        return (ViewSize) Enum.valueOf(ViewSize.class, str);
    }

    public static ViewSize[] values() {
        return (ViewSize[]) g.clone();
    }
}
