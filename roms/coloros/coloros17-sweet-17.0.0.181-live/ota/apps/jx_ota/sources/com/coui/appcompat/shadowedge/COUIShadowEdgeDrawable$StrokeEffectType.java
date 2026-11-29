package com.coui.appcompat.shadowedge;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"com/coui/appcompat/shadowedge/COUIShadowEdgeDrawable$StrokeEffectType", "", "Lcom/coui/appcompat/shadowedge/COUIShadowEdgeDrawable$StrokeEffectType;", "TYPE_POPUP", "TYPE_BUTTON", "coui-support-effect_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class COUIShadowEdgeDrawable$StrokeEffectType {
    public static final COUIShadowEdgeDrawable$StrokeEffectType TYPE_BUTTON;
    public static final COUIShadowEdgeDrawable$StrokeEffectType TYPE_POPUP;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ COUIShadowEdgeDrawable$StrokeEffectType[] f4731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ a f4732b;

    static {
        COUIShadowEdgeDrawable$StrokeEffectType cOUIShadowEdgeDrawable$StrokeEffectType = new COUIShadowEdgeDrawable$StrokeEffectType("TYPE_POPUP", 0);
        TYPE_POPUP = cOUIShadowEdgeDrawable$StrokeEffectType;
        COUIShadowEdgeDrawable$StrokeEffectType cOUIShadowEdgeDrawable$StrokeEffectType2 = new COUIShadowEdgeDrawable$StrokeEffectType("TYPE_BUTTON", 1);
        TYPE_BUTTON = cOUIShadowEdgeDrawable$StrokeEffectType2;
        COUIShadowEdgeDrawable$StrokeEffectType[] cOUIShadowEdgeDrawable$StrokeEffectTypeArr = {cOUIShadowEdgeDrawable$StrokeEffectType, cOUIShadowEdgeDrawable$StrokeEffectType2};
        f4731a = cOUIShadowEdgeDrawable$StrokeEffectTypeArr;
        f4732b = b.a(cOUIShadowEdgeDrawable$StrokeEffectTypeArr);
    }

    public static a getEntries() {
        return f4732b;
    }

    public static COUIShadowEdgeDrawable$StrokeEffectType valueOf(String str) {
        return (COUIShadowEdgeDrawable$StrokeEffectType) Enum.valueOf(COUIShadowEdgeDrawable$StrokeEffectType.class, str);
    }

    public static COUIShadowEdgeDrawable$StrokeEffectType[] values() {
        return (COUIShadowEdgeDrawable$StrokeEffectType[]) f4731a.clone();
    }
}
