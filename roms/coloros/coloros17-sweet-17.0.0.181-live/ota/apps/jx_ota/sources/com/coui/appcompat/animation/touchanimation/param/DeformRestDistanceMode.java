package com.coui.appcompat.animation.touchanimation.param;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lcom/coui/appcompat/animation/touchanimation/param/DeformRestDistanceMode;", "", "INVERSE_EFFECTIVE", "LINEAR_SCALE", "coui-support-animation_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DeformRestDistanceMode {
    public static final DeformRestDistanceMode INVERSE_EFFECTIVE;
    public static final DeformRestDistanceMode LINEAR_SCALE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ DeformRestDistanceMode[] f3302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ a f3303b;

    static {
        DeformRestDistanceMode deformRestDistanceMode = new DeformRestDistanceMode("INVERSE_EFFECTIVE", 0);
        INVERSE_EFFECTIVE = deformRestDistanceMode;
        DeformRestDistanceMode deformRestDistanceMode2 = new DeformRestDistanceMode("LINEAR_SCALE", 1);
        LINEAR_SCALE = deformRestDistanceMode2;
        DeformRestDistanceMode[] deformRestDistanceModeArr = {deformRestDistanceMode, deformRestDistanceMode2};
        f3302a = deformRestDistanceModeArr;
        f3303b = b.a(deformRestDistanceModeArr);
    }

    public static a getEntries() {
        return f3303b;
    }

    public static DeformRestDistanceMode valueOf(String str) {
        return (DeformRestDistanceMode) Enum.valueOf(DeformRestDistanceMode.class, str);
    }

    public static DeformRestDistanceMode[] values() {
        return (DeformRestDistanceMode[]) f3302a.clone();
    }
}
