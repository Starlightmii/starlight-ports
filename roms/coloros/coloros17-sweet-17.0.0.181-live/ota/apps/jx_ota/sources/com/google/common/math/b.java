package com.google.common.math;

import com.google.common.base.y;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f6642a = 0;

    static {
        Math.log(2.0d);
    }

    public static boolean a(double d) {
        if (v6.a.B(d)) {
            if (d == 0.0d) {
                return true;
            }
            y.f("not a normal value", v6.a.B(d));
            int exponent = Math.getExponent(d);
            long jDoubleToRawLongBits = Double.doubleToRawLongBits(d) & 4503599627370495L;
            if (52 - Long.numberOfTrailingZeros(exponent == -1023 ? jDoubleToRawLongBits << 1 : jDoubleToRawLongBits | 4503599627370496L) <= Math.getExponent(d)) {
                return true;
            }
        }
        return false;
    }
}
