package u;

import android.graphics.Color;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f13206a = new ThreadLocal();

    public static int a(double d, double d10, double d11) {
        double d12 = (((-0.4986d) * d11) + (((-1.5372d) * d10) + (3.2406d * d))) / 100.0d;
        double d13 = ((0.0415d * d11) + ((1.8758d * d10) + ((-0.9689d) * d))) / 100.0d;
        double d14 = ((1.057d * d11) + (((-0.204d) * d10) + (0.0557d * d))) / 100.0d;
        return Color.rgb(e((int) Math.round((d12 > 0.0031308d ? (Math.pow(d12, 0.4166666666666667d) * 1.055d) - 0.055d : d12 * 12.92d) * 255.0d)), e((int) Math.round((d13 > 0.0031308d ? (Math.pow(d13, 0.4166666666666667d) * 1.055d) - 0.055d : d13 * 12.92d) * 255.0d)), e((int) Math.round((d14 > 0.0031308d ? (Math.pow(d14, 0.4166666666666667d) * 1.055d) - 0.055d : d14 * 12.92d) * 255.0d)));
    }

    public static int b(int i9, int i10, float f3) {
        float f10 = 1.0f - f3;
        return Color.argb((int) ((Color.alpha(i10) * f3) + (Color.alpha(i9) * f10)), (int) ((Color.red(i10) * f3) + (Color.red(i9) * f10)), (int) ((Color.green(i10) * f3) + (Color.green(i9) * f10)), (int) ((Color.blue(i10) * f3) + (Color.blue(i9) * f10)));
    }

    public static int c(int i9, int i10) {
        int iAlpha = Color.alpha(i10);
        int iAlpha2 = Color.alpha(i9);
        int i11 = 255 - (((255 - iAlpha2) * (255 - iAlpha)) / 255);
        return Color.argb(i11, d(Color.red(i9), iAlpha2, Color.red(i10), iAlpha, i11), d(Color.green(i9), iAlpha2, Color.green(i10), iAlpha, i11), d(Color.blue(i9), iAlpha2, Color.blue(i10), iAlpha, i11));
    }

    public static int d(int i9, int i10, int i11, int i12, int i13) {
        if (i13 == 0) {
            return 0;
        }
        return (((255 - i10) * (i11 * i12)) + ((i9 * 255) * i10)) / (i13 * 255);
    }

    public static int e(int i9) {
        if (i9 < 0) {
            return 0;
        }
        return Math.min(i9, 255);
    }

    public static int f(int i9, int i10) {
        if (i10 < 0 || i10 > 255) {
            throw new IllegalArgumentException("alpha must be between 0 and 255.");
        }
        return (i9 & 16777215) | (i10 << 24);
    }
}
