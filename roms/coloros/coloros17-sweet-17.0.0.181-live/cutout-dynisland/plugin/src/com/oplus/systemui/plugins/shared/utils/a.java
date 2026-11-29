package com.oplus.systemui.plugins.shared.utils;

import android.graphics.Color;
import android.util.Log;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final ThreadLocal a = new ThreadLocal();

    public static int a(float[] fArr) {
        int iA;
        int iRound;
        int iA2 = 0;
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float fAbs = (1.0f - Math.abs((f3 * 2.0f) - 1.0f)) * f2;
        float f4 = f3 - (0.5f * fAbs);
        float fAbs2 = (1.0f - Math.abs(((f / 60.0f) % 2.0f) - 1.0f)) * fAbs;
        switch (((int) f) / 60) {
            case 0:
                iA2 = AbstractC0517rj.a(fAbs, f4, 255.0f);
                iA = AbstractC0517rj.a(fAbs2, f4, 255.0f);
                iRound = Math.round(f4 * 255.0f);
                break;
            case 1:
                iA2 = AbstractC0517rj.a(fAbs2, f4, 255.0f);
                iA = AbstractC0517rj.a(fAbs, f4, 255.0f);
                iRound = Math.round(f4 * 255.0f);
                break;
            case 2:
                iA2 = Math.round(f4 * 255.0f);
                iA = AbstractC0517rj.a(fAbs, f4, 255.0f);
                iRound = AbstractC0517rj.a(fAbs2, f4, 255.0f);
                break;
            case 3:
                iA2 = Math.round(f4 * 255.0f);
                iA = AbstractC0517rj.a(fAbs2, f4, 255.0f);
                iRound = AbstractC0517rj.a(fAbs, f4, 255.0f);
                break;
            case 4:
                iA2 = AbstractC0517rj.a(fAbs2, f4, 255.0f);
                iA = Math.round(f4 * 255.0f);
                iRound = AbstractC0517rj.a(fAbs, f4, 255.0f);
                break;
            case 5:
            case 6:
                iA2 = AbstractC0517rj.a(fAbs, f4, 255.0f);
                iA = Math.round(f4 * 255.0f);
                iRound = AbstractC0517rj.a(fAbs2, f4, 255.0f);
                break;
            default:
                iRound = 0;
                iA = 0;
                break;
        }
        return Color.rgb(g(iA2), g(iA), g(iRound));
    }

    public static int b(double d, double d2, double d3) {
        ThreadLocal threadLocal = a;
        double[] dArr = (double[]) threadLocal.get();
        if (dArr == null) {
            dArr = new double[3];
            threadLocal.set(dArr);
        }
        double d4 = (d + 16.0d) / 116.0d;
        double d5 = (d2 / 500.0d) + d4;
        double d6 = d4 - (d3 / 200.0d);
        double dPow = Math.pow(d5, 3.0d);
        if (dPow <= 0.008856d) {
            dPow = ((d5 * 116.0d) - 16.0d) / 903.3d;
        }
        double dPow2 = d > 7.9996247999999985d ? Math.pow(d4, 3.0d) : d / 903.3d;
        double dPow3 = Math.pow(d6, 3.0d);
        if (dPow3 <= 0.008856d) {
            dPow3 = ((d6 * 116.0d) - 16.0d) / 903.3d;
        }
        double d7 = dPow * 95.047d;
        dArr[0] = d7;
        double d8 = dPow2 * 100.0d;
        dArr[1] = d8;
        double d9 = dPow3 * 108.883d;
        dArr[2] = d9;
        double d10 = (((-0.4986d) * d9) + (((-1.5372d) * d8) + (3.2406d * d7))) / 100.0d;
        double d11 = ((0.0415d * d9) + ((1.8758d * d8) + ((-0.9689d) * d7))) / 100.0d;
        double d12 = ((d9 * 1.057d) + ((d8 * (-0.204d)) + (d7 * 0.0557d))) / 100.0d;
        return Color.rgb(g((int) Math.round((d10 > 0.0031308d ? (Math.pow(d10, 0.4166666666666667d) * 1.055d) - 0.055d : d10 * 12.92d) * 255.0d)), g((int) Math.round((d11 > 0.0031308d ? (Math.pow(d11, 0.4166666666666667d) * 1.055d) - 0.055d : d11 * 12.92d) * 255.0d)), g((int) Math.round((d12 > 0.0031308d ? (Math.pow(d12, 0.4166666666666667d) * 1.055d) - 0.055d : d12 * 12.92d) * 255.0d)));
    }

    public static void c(int i, int i2, int i3, double[] dArr) {
        if (dArr.length != 3) {
            throw new IllegalArgumentException("outXyz must have a length of 3.");
        }
        double d = ((double) i) / 255.0d;
        double dPow = d < 0.04045d ? d / 12.92d : Math.pow((d + 0.055d) / 1.055d, 2.4d);
        double d2 = ((double) i2) / 255.0d;
        double dPow2 = d2 < 0.04045d ? d2 / 12.92d : Math.pow((d2 + 0.055d) / 1.055d, 2.4d);
        double d3 = ((double) i3) / 255.0d;
        double dPow3 = d3 < 0.04045d ? d3 / 12.92d : Math.pow((d3 + 0.055d) / 1.055d, 2.4d);
        dArr[0] = ((0.1805d * dPow3) + (0.3576d * dPow2) + (0.4124d * dPow)) * 100.0d;
        dArr[1] = ((0.0722d * dPow3) + (0.7152d * dPow2) + (0.2126d * dPow)) * 100.0d;
        dArr[2] = ((dPow3 * 0.9505d) + (dPow2 * 0.1192d) + (dPow * 0.0193d)) * 100.0d;
    }

    public static double d(int i, int i2) {
        if (Color.alpha(i2) != 255) {
            Log.wtf("ContrastColorUtil", "background can not be translucent: #" + Integer.toHexString(i2));
        }
        if (Color.alpha(i) < 255) {
            int iAlpha = Color.alpha(i2);
            int iAlpha2 = Color.alpha(i);
            int i3 = 255 - (((255 - iAlpha2) * (255 - iAlpha)) / 255);
            i = Color.argb(i3, f(Color.red(i), iAlpha2, Color.red(i2), iAlpha, i3), f(Color.green(i), iAlpha2, Color.green(i2), iAlpha, i3), f(Color.blue(i), iAlpha2, Color.blue(i2), iAlpha, i3));
        }
        double dE = e(i) + 0.05d;
        double dE2 = e(i2) + 0.05d;
        return Math.max(dE, dE2) / Math.min(dE, dE2);
    }

    public static double e(int i) {
        ThreadLocal threadLocal = a;
        double[] dArr = (double[]) threadLocal.get();
        if (dArr == null) {
            dArr = new double[3];
            threadLocal.set(dArr);
        }
        c(Color.red(i), Color.green(i), Color.blue(i), dArr);
        return dArr[1] / 100.0d;
    }

    public static int f(int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            return 0;
        }
        return (((255 - i2) * (i3 * i4)) + ((i * 255) * i2)) / (i5 * 255);
    }

    public static int g(int i) {
        if (i < 0) {
            return 0;
        }
        if (i > 255) {
            return 255;
        }
        return i;
    }

    public static double h(double d) {
        return d > 0.008856d ? Math.pow(d, 0.3333333333333333d) : ((d * 903.3d) + 16.0d) / 116.0d;
    }
}
