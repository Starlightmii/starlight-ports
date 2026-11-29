package com.oplus.systemui.plugins.shared.template.component.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class GradientModel$GradientType {
    public static final GradientModel$GradientType b;
    public static final GradientModel$GradientType c;
    public static final GradientModel$GradientType d;
    public static final GradientModel$GradientType e;
    public static final /* synthetic */ GradientModel$GradientType[] f;

    static {
        GradientModel$GradientType gradientModel$GradientType = new GradientModel$GradientType("NONE", 0);
        b = gradientModel$GradientType;
        GradientModel$GradientType gradientModel$GradientType2 = new GradientModel$GradientType("LINEAR", 1);
        c = gradientModel$GradientType2;
        GradientModel$GradientType gradientModel$GradientType3 = new GradientModel$GradientType("RADIAL", 2);
        d = gradientModel$GradientType3;
        GradientModel$GradientType gradientModel$GradientType4 = new GradientModel$GradientType("SWEEP", 3);
        e = gradientModel$GradientType4;
        GradientModel$GradientType[] gradientModel$GradientTypeArr = {gradientModel$GradientType, gradientModel$GradientType2, gradientModel$GradientType3, gradientModel$GradientType4};
        f = gradientModel$GradientTypeArr;
        kotlin.enums.a.a(gradientModel$GradientTypeArr);
    }

    public static GradientModel$GradientType valueOf(String str) {
        return (GradientModel$GradientType) Enum.valueOf(GradientModel$GradientType.class, str);
    }

    public static GradientModel$GradientType[] values() {
        return (GradientModel$GradientType[]) f.clone();
    }
}
