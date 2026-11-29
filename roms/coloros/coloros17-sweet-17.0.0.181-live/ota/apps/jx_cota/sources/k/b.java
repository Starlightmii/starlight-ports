package k;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final double f6476a = Math.cos(Math.toRadians(45.0d));

    public static float a(float f2, float f10, boolean z10) {
        if (!z10) {
            return f2;
        }
        return (float) (((1.0d - f6476a) * ((double) f10)) + ((double) f2));
    }

    public static float b(float f2, float f10, boolean z10) {
        if (!z10) {
            return f2 * 1.5f;
        }
        return (float) (((1.0d - f6476a) * ((double) f10)) + ((double) (f2 * 1.5f)));
    }
}
