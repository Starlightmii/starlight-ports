package com.coui.appcompat.shadowedge;

import kotlin.enums.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class IShadowEdgeEffect$EdgeStyle {
    public static final IShadowEdgeEffect$EdgeStyle b;
    public static final IShadowEdgeEffect$EdgeStyle c;
    public static final /* synthetic */ IShadowEdgeEffect$EdgeStyle[] d;

    static {
        IShadowEdgeEffect$EdgeStyle iShadowEdgeEffect$EdgeStyle = new IShadowEdgeEffect$EdgeStyle("EDGE_STYLE_0", 0);
        b = iShadowEdgeEffect$EdgeStyle;
        IShadowEdgeEffect$EdgeStyle iShadowEdgeEffect$EdgeStyle2 = new IShadowEdgeEffect$EdgeStyle("EDGE_STYLE_1", 1);
        c = iShadowEdgeEffect$EdgeStyle2;
        IShadowEdgeEffect$EdgeStyle[] iShadowEdgeEffect$EdgeStyleArr = {iShadowEdgeEffect$EdgeStyle, iShadowEdgeEffect$EdgeStyle2, new IShadowEdgeEffect$EdgeStyle("EDGE_STYLE_2", 2)};
        d = iShadowEdgeEffect$EdgeStyleArr;
        a.a(iShadowEdgeEffect$EdgeStyleArr);
    }

    public static IShadowEdgeEffect$EdgeStyle valueOf(String str) {
        return (IShadowEdgeEffect$EdgeStyle) Enum.valueOf(IShadowEdgeEffect$EdgeStyle.class, str);
    }

    public static IShadowEdgeEffect$EdgeStyle[] values() {
        return (IShadowEdgeEffect$EdgeStyle[]) d.clone();
    }
}
