package com.oplus.systemui.plugins.shared.template.component.view;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class CircularProgressDrawable$ScaleType {
    public static final CircularProgressDrawable$ScaleType b;
    public static final /* synthetic */ CircularProgressDrawable$ScaleType[] c;

    static {
        CircularProgressDrawable$ScaleType circularProgressDrawable$ScaleType = new CircularProgressDrawable$ScaleType("FIT_CENTER", 0);
        b = circularProgressDrawable$ScaleType;
        CircularProgressDrawable$ScaleType[] circularProgressDrawable$ScaleTypeArr = {circularProgressDrawable$ScaleType, new CircularProgressDrawable$ScaleType("CENTER_CROP", 1), new CircularProgressDrawable$ScaleType("CENTER_INSIDE", 2)};
        c = circularProgressDrawable$ScaleTypeArr;
        kotlin.enums.a.a(circularProgressDrawable$ScaleTypeArr);
    }

    public static CircularProgressDrawable$ScaleType valueOf(String str) {
        return (CircularProgressDrawable$ScaleType) Enum.valueOf(CircularProgressDrawable$ScaleType.class, str);
    }

    public static CircularProgressDrawable$ScaleType[] values() {
        return (CircularProgressDrawable$ScaleType[]) c.clone();
    }
}
