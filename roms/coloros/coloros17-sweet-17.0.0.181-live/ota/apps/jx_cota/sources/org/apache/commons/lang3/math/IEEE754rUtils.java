package org.apache.commons.lang3.math;

import java.util.Objects;
import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: classes.dex */
public class IEEE754rUtils {
    public static double max(double... dArr) {
        Objects.requireNonNull(dArr, "array");
        Validate.isTrue(dArr.length != 0, "Array cannot be empty.", new Object[0]);
        double dMax = dArr[0];
        for (int i7 = 1; i7 < dArr.length; i7++) {
            dMax = max(dArr[i7], dMax);
        }
        return dMax;
    }

    public static double min(double... dArr) {
        Objects.requireNonNull(dArr, "array");
        Validate.isTrue(dArr.length != 0, "Array cannot be empty.", new Object[0]);
        double dMin = dArr[0];
        for (int i7 = 1; i7 < dArr.length; i7++) {
            dMin = min(dArr[i7], dMin);
        }
        return dMin;
    }

    public static double max(double d, double d2) {
        if (Double.isNaN(d)) {
            return d2;
        }
        return Double.isNaN(d2) ? d : Math.max(d, d2);
    }

    public static double min(double d, double d2) {
        if (Double.isNaN(d)) {
            return d2;
        }
        return Double.isNaN(d2) ? d : Math.min(d, d2);
    }

    public static double max(double d, double d2, double d9) {
        return max(max(d, d2), d9);
    }

    public static double min(double d, double d2, double d9) {
        return min(min(d, d2), d9);
    }

    public static float max(float... fArr) {
        Objects.requireNonNull(fArr, "array");
        Validate.isTrue(fArr.length != 0, "Array cannot be empty.", new Object[0]);
        float fMax = fArr[0];
        for (int i7 = 1; i7 < fArr.length; i7++) {
            fMax = max(fArr[i7], fMax);
        }
        return fMax;
    }

    public static float min(float... fArr) {
        Objects.requireNonNull(fArr, "array");
        Validate.isTrue(fArr.length != 0, "Array cannot be empty.", new Object[0]);
        float fMin = fArr[0];
        for (int i7 = 1; i7 < fArr.length; i7++) {
            fMin = min(fArr[i7], fMin);
        }
        return fMin;
    }

    public static float max(float f2, float f10) {
        if (Float.isNaN(f2)) {
            return f10;
        }
        return Float.isNaN(f10) ? f2 : Math.max(f2, f10);
    }

    public static float min(float f2, float f10) {
        if (Float.isNaN(f2)) {
            return f10;
        }
        return Float.isNaN(f10) ? f2 : Math.min(f2, f10);
    }

    public static float max(float f2, float f10, float f11) {
        return max(max(f2, f10), f11);
    }

    public static float min(float f2, float f10, float f11) {
        return min(min(f2, f10), f11);
    }
}
