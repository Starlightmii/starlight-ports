package com.coui.appcompat.seekbar;

import com.oplus.systemui.plugins.r8.C0730z8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class IntentSeekBarSize {
    public static final C0730z8 b;
    public static final IntentSeekBarSize c;
    public static final IntentSeekBarSize d;
    public static final IntentSeekBarSize e;
    public static final /* synthetic */ IntentSeekBarSize[] f;

    static {
        IntentSeekBarSize intentSeekBarSize = new IntentSeekBarSize("DEFAULT", 0);
        c = intentSeekBarSize;
        IntentSeekBarSize intentSeekBarSize2 = new IntentSeekBarSize("SMALL", 1);
        d = intentSeekBarSize2;
        IntentSeekBarSize intentSeekBarSize3 = new IntentSeekBarSize("LARGE", 2);
        e = intentSeekBarSize3;
        IntentSeekBarSize[] intentSeekBarSizeArr = {intentSeekBarSize, intentSeekBarSize2, intentSeekBarSize3};
        f = intentSeekBarSizeArr;
        kotlin.enums.a.a(intentSeekBarSizeArr);
        b = new C0730z8(10);
    }

    public static IntentSeekBarSize valueOf(String str) {
        return (IntentSeekBarSize) Enum.valueOf(IntentSeekBarSize.class, str);
    }

    public static IntentSeekBarSize[] values() {
        return (IntentSeekBarSize[]) f.clone();
    }
}
