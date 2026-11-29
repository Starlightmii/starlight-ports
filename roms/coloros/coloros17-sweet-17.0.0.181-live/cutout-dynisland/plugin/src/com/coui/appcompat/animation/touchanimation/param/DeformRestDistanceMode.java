package com.coui.appcompat.animation.touchanimation.param;

import kotlin.enums.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class DeformRestDistanceMode {
    public static final /* synthetic */ DeformRestDistanceMode[] b;

    /* JADX INFO: Fake field, exist only in values array */
    DeformRestDistanceMode EF5;

    static {
        DeformRestDistanceMode[] deformRestDistanceModeArr = {new DeformRestDistanceMode("INVERSE_EFFECTIVE", 0), new DeformRestDistanceMode("LINEAR_SCALE", 1)};
        b = deformRestDistanceModeArr;
        a.a(deformRestDistanceModeArr);
    }

    public static DeformRestDistanceMode valueOf(String str) {
        return (DeformRestDistanceMode) Enum.valueOf(DeformRestDistanceMode.class, str);
    }

    public static DeformRestDistanceMode[] values() {
        return (DeformRestDistanceMode[]) b.clone();
    }
}
