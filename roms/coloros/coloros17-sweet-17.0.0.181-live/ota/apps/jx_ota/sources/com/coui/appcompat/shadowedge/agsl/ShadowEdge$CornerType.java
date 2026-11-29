package com.coui.appcompat.shadowedge.agsl;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"com/coui/appcompat/shadowedge/agsl/ShadowEdge$CornerType", "", "Lcom/coui/appcompat/shadowedge/agsl/ShadowEdge$CornerType;", "COMMON", "BEZIER", "NEW_G2", "OLD_G2", "coui-support-effect_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ShadowEdge$CornerType {
    public static final ShadowEdge$CornerType BEZIER;
    public static final ShadowEdge$CornerType COMMON;
    public static final ShadowEdge$CornerType NEW_G2;
    public static final ShadowEdge$CornerType OLD_G2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ ShadowEdge$CornerType[] f4737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ a f4738b;

    static {
        ShadowEdge$CornerType shadowEdge$CornerType = new ShadowEdge$CornerType("COMMON", 0);
        COMMON = shadowEdge$CornerType;
        ShadowEdge$CornerType shadowEdge$CornerType2 = new ShadowEdge$CornerType("BEZIER", 1);
        BEZIER = shadowEdge$CornerType2;
        ShadowEdge$CornerType shadowEdge$CornerType3 = new ShadowEdge$CornerType("NEW_G2", 2);
        NEW_G2 = shadowEdge$CornerType3;
        ShadowEdge$CornerType shadowEdge$CornerType4 = new ShadowEdge$CornerType("OLD_G2", 3);
        OLD_G2 = shadowEdge$CornerType4;
        ShadowEdge$CornerType[] shadowEdge$CornerTypeArr = {shadowEdge$CornerType, shadowEdge$CornerType2, shadowEdge$CornerType3, shadowEdge$CornerType4};
        f4737a = shadowEdge$CornerTypeArr;
        f4738b = b.a(shadowEdge$CornerTypeArr);
    }

    public static a getEntries() {
        return f4738b;
    }

    public static ShadowEdge$CornerType valueOf(String str) {
        return (ShadowEdge$CornerType) Enum.valueOf(ShadowEdge$CornerType.class, str);
    }

    public static ShadowEdge$CornerType[] values() {
        return (ShadowEdge$CornerType[]) f4737a.clone();
    }
}
