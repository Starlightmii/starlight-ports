package com.oplus.systemui.plugins.shared.template.component.view;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class CircularProgressDrawable$DisplayMode {
    public static final CircularProgressDrawable$DisplayMode b;
    public static final CircularProgressDrawable$DisplayMode c;
    public static final CircularProgressDrawable$DisplayMode d;
    public static final /* synthetic */ CircularProgressDrawable$DisplayMode[] e;

    static {
        CircularProgressDrawable$DisplayMode circularProgressDrawable$DisplayMode = new CircularProgressDrawable$DisplayMode("NORMAL", 0);
        b = circularProgressDrawable$DisplayMode;
        CircularProgressDrawable$DisplayMode circularProgressDrawable$DisplayMode2 = new CircularProgressDrawable$DisplayMode("TEXT_ONLY", 1);
        c = circularProgressDrawable$DisplayMode2;
        CircularProgressDrawable$DisplayMode circularProgressDrawable$DisplayMode3 = new CircularProgressDrawable$DisplayMode("IMAGE_ONLY", 2);
        d = circularProgressDrawable$DisplayMode3;
        CircularProgressDrawable$DisplayMode[] circularProgressDrawable$DisplayModeArr = {circularProgressDrawable$DisplayMode, circularProgressDrawable$DisplayMode2, circularProgressDrawable$DisplayMode3};
        e = circularProgressDrawable$DisplayModeArr;
        kotlin.enums.a.a(circularProgressDrawable$DisplayModeArr);
    }

    public static CircularProgressDrawable$DisplayMode valueOf(String str) {
        return (CircularProgressDrawable$DisplayMode) Enum.valueOf(CircularProgressDrawable$DisplayMode.class, str);
    }

    public static CircularProgressDrawable$DisplayMode[] values() {
        return (CircularProgressDrawable$DisplayMode[]) e.clone();
    }
}
