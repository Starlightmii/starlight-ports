package com.coui.animatekit.core.calculator;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class d {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[SpringValueCalculator$Regime.values().length];
        try {
            iArr[SpringValueCalculator$Regime.OVERDAMPED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SpringValueCalculator$Regime.UNDERDAMPED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
}
