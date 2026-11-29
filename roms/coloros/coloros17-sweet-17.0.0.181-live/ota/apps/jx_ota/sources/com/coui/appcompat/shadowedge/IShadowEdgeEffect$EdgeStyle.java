package com.coui.appcompat.shadowedge;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"com/coui/appcompat/shadowedge/IShadowEdgeEffect$EdgeStyle", "", "Lcom/coui/appcompat/shadowedge/IShadowEdgeEffect$EdgeStyle;", "EDGE_STYLE_0", "EDGE_STYLE_1", "EDGE_STYLE_2", "coui-support-effect_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class IShadowEdgeEffect$EdgeStyle {
    public static final IShadowEdgeEffect$EdgeStyle EDGE_STYLE_0;
    public static final IShadowEdgeEffect$EdgeStyle EDGE_STYLE_1;
    public static final IShadowEdgeEffect$EdgeStyle EDGE_STYLE_2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ IShadowEdgeEffect$EdgeStyle[] f4733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ a f4734b;

    static {
        IShadowEdgeEffect$EdgeStyle iShadowEdgeEffect$EdgeStyle = new IShadowEdgeEffect$EdgeStyle("EDGE_STYLE_0", 0);
        EDGE_STYLE_0 = iShadowEdgeEffect$EdgeStyle;
        IShadowEdgeEffect$EdgeStyle iShadowEdgeEffect$EdgeStyle2 = new IShadowEdgeEffect$EdgeStyle("EDGE_STYLE_1", 1);
        EDGE_STYLE_1 = iShadowEdgeEffect$EdgeStyle2;
        IShadowEdgeEffect$EdgeStyle iShadowEdgeEffect$EdgeStyle3 = new IShadowEdgeEffect$EdgeStyle("EDGE_STYLE_2", 2);
        EDGE_STYLE_2 = iShadowEdgeEffect$EdgeStyle3;
        IShadowEdgeEffect$EdgeStyle[] iShadowEdgeEffect$EdgeStyleArr = {iShadowEdgeEffect$EdgeStyle, iShadowEdgeEffect$EdgeStyle2, iShadowEdgeEffect$EdgeStyle3};
        f4733a = iShadowEdgeEffect$EdgeStyleArr;
        f4734b = b.a(iShadowEdgeEffect$EdgeStyleArr);
    }

    public static a getEntries() {
        return f4734b;
    }

    public static IShadowEdgeEffect$EdgeStyle valueOf(String str) {
        return (IShadowEdgeEffect$EdgeStyle) Enum.valueOf(IShadowEdgeEffect$EdgeStyle.class, str);
    }

    public static IShadowEdgeEffect$EdgeStyle[] values() {
        return (IShadowEdgeEffect$EdgeStyle[]) f4733a.clone();
    }
}
