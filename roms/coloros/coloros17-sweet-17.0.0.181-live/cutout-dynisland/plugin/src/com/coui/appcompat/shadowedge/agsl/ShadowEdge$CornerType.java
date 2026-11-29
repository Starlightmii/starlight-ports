package com.coui.appcompat.shadowedge.agsl;

import com.oplus.systemui.plugins.r8.T9;
import kotlin.enums.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ShadowEdge$CornerType {
    public static final ShadowEdge$CornerType b;
    public static final /* synthetic */ ShadowEdge$CornerType[] c;
    public static final /* synthetic */ T9 d;

    /* JADX INFO: Fake field, exist only in values array */
    ShadowEdge$CornerType EF0;

    static {
        ShadowEdge$CornerType shadowEdge$CornerType = new ShadowEdge$CornerType("COMMON", 0);
        ShadowEdge$CornerType shadowEdge$CornerType2 = new ShadowEdge$CornerType("BEZIER", 1);
        ShadowEdge$CornerType shadowEdge$CornerType3 = new ShadowEdge$CornerType("NEW_G2", 2);
        b = shadowEdge$CornerType3;
        ShadowEdge$CornerType[] shadowEdge$CornerTypeArr = {shadowEdge$CornerType, shadowEdge$CornerType2, shadowEdge$CornerType3, new ShadowEdge$CornerType("OLD_G2", 3)};
        c = shadowEdge$CornerTypeArr;
        d = a.a(shadowEdge$CornerTypeArr);
    }

    public static ShadowEdge$CornerType valueOf(String str) {
        return (ShadowEdge$CornerType) Enum.valueOf(ShadowEdge$CornerType.class, str);
    }

    public static ShadowEdge$CornerType[] values() {
        return (ShadowEdge$CornerType[]) c.clone();
    }
}
