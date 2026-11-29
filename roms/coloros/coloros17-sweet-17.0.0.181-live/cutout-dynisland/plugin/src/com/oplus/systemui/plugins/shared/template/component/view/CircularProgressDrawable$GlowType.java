package com.oplus.systemui.plugins.shared.template.component.view;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class CircularProgressDrawable$GlowType {
    public static final CircularProgressDrawable$GlowType b;
    public static final CircularProgressDrawable$GlowType c;
    public static final CircularProgressDrawable$GlowType d;
    public static final CircularProgressDrawable$GlowType e;
    public static final CircularProgressDrawable$GlowType f;
    public static final CircularProgressDrawable$GlowType g;
    public static final /* synthetic */ CircularProgressDrawable$GlowType[] h;

    static {
        CircularProgressDrawable$GlowType circularProgressDrawable$GlowType = new CircularProgressDrawable$GlowType("NONE", 0);
        b = circularProgressDrawable$GlowType;
        CircularProgressDrawable$GlowType circularProgressDrawable$GlowType2 = new CircularProgressDrawable$GlowType("LINEAR", 1);
        c = circularProgressDrawable$GlowType2;
        CircularProgressDrawable$GlowType circularProgressDrawable$GlowType3 = new CircularProgressDrawable$GlowType("RADIAL", 2);
        d = circularProgressDrawable$GlowType3;
        CircularProgressDrawable$GlowType circularProgressDrawable$GlowType4 = new CircularProgressDrawable$GlowType("SWEEP", 3);
        e = circularProgressDrawable$GlowType4;
        CircularProgressDrawable$GlowType circularProgressDrawable$GlowType5 = new CircularProgressDrawable$GlowType("SOLID", 4);
        f = circularProgressDrawable$GlowType5;
        CircularProgressDrawable$GlowType circularProgressDrawable$GlowType6 = new CircularProgressDrawable$GlowType("RAINBOW", 5);
        g = circularProgressDrawable$GlowType6;
        CircularProgressDrawable$GlowType[] circularProgressDrawable$GlowTypeArr = {circularProgressDrawable$GlowType, circularProgressDrawable$GlowType2, circularProgressDrawable$GlowType3, circularProgressDrawable$GlowType4, circularProgressDrawable$GlowType5, circularProgressDrawable$GlowType6};
        h = circularProgressDrawable$GlowTypeArr;
        kotlin.enums.a.a(circularProgressDrawable$GlowTypeArr);
    }

    public static CircularProgressDrawable$GlowType valueOf(String str) {
        return (CircularProgressDrawable$GlowType) Enum.valueOf(CircularProgressDrawable$GlowType.class, str);
    }

    public static CircularProgressDrawable$GlowType[] values() {
        return (CircularProgressDrawable$GlowType[]) h.clone();
    }
}
