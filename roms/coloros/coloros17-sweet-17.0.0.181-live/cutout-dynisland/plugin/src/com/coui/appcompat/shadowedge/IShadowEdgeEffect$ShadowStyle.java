package com.coui.appcompat.shadowedge;

import kotlin.enums.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class IShadowEdgeEffect$ShadowStyle {
    public static final IShadowEdgeEffect$ShadowStyle b;
    public static final IShadowEdgeEffect$ShadowStyle c;
    public static final /* synthetic */ IShadowEdgeEffect$ShadowStyle[] d;

    static {
        IShadowEdgeEffect$ShadowStyle iShadowEdgeEffect$ShadowStyle = new IShadowEdgeEffect$ShadowStyle("SHADOW_STYLE_0", 0);
        b = iShadowEdgeEffect$ShadowStyle;
        IShadowEdgeEffect$ShadowStyle iShadowEdgeEffect$ShadowStyle2 = new IShadowEdgeEffect$ShadowStyle("SHADOW_STYLE_1", 1);
        c = iShadowEdgeEffect$ShadowStyle2;
        IShadowEdgeEffect$ShadowStyle[] iShadowEdgeEffect$ShadowStyleArr = {iShadowEdgeEffect$ShadowStyle, iShadowEdgeEffect$ShadowStyle2, new IShadowEdgeEffect$ShadowStyle("SHADOW_STYLE_2", 2)};
        d = iShadowEdgeEffect$ShadowStyleArr;
        a.a(iShadowEdgeEffect$ShadowStyleArr);
    }

    public static IShadowEdgeEffect$ShadowStyle valueOf(String str) {
        return (IShadowEdgeEffect$ShadowStyle) Enum.valueOf(IShadowEdgeEffect$ShadowStyle.class, str);
    }

    public static IShadowEdgeEffect$ShadowStyle[] values() {
        return (IShadowEdgeEffect$ShadowStyle[]) d.clone();
    }
}
