package a0;

import android.graphics.Color;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f8a = new ThreadLocal();

    public static int a(double d, double d2, double d9) {
        double d10 = (((-0.4986d) * d9) + (((-1.5372d) * d2) + (3.2406d * d))) / 100.0d;
        double d11 = ((0.0415d * d9) + ((1.8758d * d2) + ((-0.9689d) * d))) / 100.0d;
        double d12 = ((1.057d * d9) + (((-0.204d) * d2) + (0.0557d * d))) / 100.0d;
        return Color.rgb(e((int) Math.round((d10 > 0.0031308d ? (Math.pow(d10, 0.4166666666666667d) * 1.055d) - 0.055d : d10 * 12.92d) * 255.0d)), e((int) Math.round((d11 > 0.0031308d ? (Math.pow(d11, 0.4166666666666667d) * 1.055d) - 0.055d : d11 * 12.92d) * 255.0d)), e((int) Math.round((d12 > 0.0031308d ? (Math.pow(d12, 0.4166666666666667d) * 1.055d) - 0.055d : d12 * 12.92d) * 255.0d)));
    }

    public static int b(int i7, int i10, float f2) {
        float f10 = 1.0f - f2;
        return Color.argb((int) ((Color.alpha(i10) * f2) + (Color.alpha(i7) * f10)), (int) ((Color.red(i10) * f2) + (Color.red(i7) * f10)), (int) ((Color.green(i10) * f2) + (Color.green(i7) * f10)), (int) ((Color.blue(i10) * f2) + (Color.blue(i7) * f10)));
    }

    public static int c(int i7, int i10) {
        int iAlpha = Color.alpha(i10);
        int iAlpha2 = Color.alpha(i7);
        int i11 = 255 - (((255 - iAlpha2) * (255 - iAlpha)) / 255);
        return Color.argb(i11, d(Color.red(i7), iAlpha2, Color.red(i10), iAlpha, i11), d(Color.green(i7), iAlpha2, Color.green(i10), iAlpha, i11), d(Color.blue(i7), iAlpha2, Color.blue(i10), iAlpha, i11));
    }

    public static int d(int i7, int i10, int i11, int i12, int i13) {
        if (i13 == 0) {
            return 0;
        }
        return c.h(255, i10, i11 * i12, (i7 * 255) * i10) / (i13 * 255);
    }

    public static int e(int i7) {
        if (i7 < 0) {
            return 0;
        }
        return Math.min(i7, 255);
    }

    public static int f(int i7, int i10) {
        if (i10 < 0 || i10 > 255) {
            throw new IllegalArgumentException("alpha must be between 0 and 255.");
        }
        return (i7 & 16777215) | (i10 << 24);
    }
}
