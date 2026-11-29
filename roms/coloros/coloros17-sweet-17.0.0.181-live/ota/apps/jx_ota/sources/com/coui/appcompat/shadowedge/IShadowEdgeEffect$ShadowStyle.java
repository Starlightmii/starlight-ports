package com.coui.appcompat.shadowedge;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"com/coui/appcompat/shadowedge/IShadowEdgeEffect$ShadowStyle", "", "Lcom/coui/appcompat/shadowedge/IShadowEdgeEffect$ShadowStyle;", "SHADOW_STYLE_0", "SHADOW_STYLE_1", "SHADOW_STYLE_2", "coui-support-effect_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class IShadowEdgeEffect$ShadowStyle {
    public static final IShadowEdgeEffect$ShadowStyle SHADOW_STYLE_0;
    public static final IShadowEdgeEffect$ShadowStyle SHADOW_STYLE_1;
    public static final IShadowEdgeEffect$ShadowStyle SHADOW_STYLE_2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ IShadowEdgeEffect$ShadowStyle[] f4735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ a f4736b;

    static {
        IShadowEdgeEffect$ShadowStyle iShadowEdgeEffect$ShadowStyle = new IShadowEdgeEffect$ShadowStyle("SHADOW_STYLE_0", 0);
        SHADOW_STYLE_0 = iShadowEdgeEffect$ShadowStyle;
        IShadowEdgeEffect$ShadowStyle iShadowEdgeEffect$ShadowStyle2 = new IShadowEdgeEffect$ShadowStyle("SHADOW_STYLE_1", 1);
        SHADOW_STYLE_1 = iShadowEdgeEffect$ShadowStyle2;
        IShadowEdgeEffect$ShadowStyle iShadowEdgeEffect$ShadowStyle3 = new IShadowEdgeEffect$ShadowStyle("SHADOW_STYLE_2", 2);
        SHADOW_STYLE_2 = iShadowEdgeEffect$ShadowStyle3;
        IShadowEdgeEffect$ShadowStyle[] iShadowEdgeEffect$ShadowStyleArr = {iShadowEdgeEffect$ShadowStyle, iShadowEdgeEffect$ShadowStyle2, iShadowEdgeEffect$ShadowStyle3};
        f4735a = iShadowEdgeEffect$ShadowStyleArr;
        f4736b = b.a(iShadowEdgeEffect$ShadowStyleArr);
    }

    public static a getEntries() {
        return f4736b;
    }

    public static IShadowEdgeEffect$ShadowStyle valueOf(String str) {
        return (IShadowEdgeEffect$ShadowStyle) Enum.valueOf(IShadowEdgeEffect$ShadowStyle.class, str);
    }

    public static IShadowEdgeEffect$ShadowStyle[] values() {
        return (IShadowEdgeEffect$ShadowStyle[]) f4735a.clone();
    }
}
