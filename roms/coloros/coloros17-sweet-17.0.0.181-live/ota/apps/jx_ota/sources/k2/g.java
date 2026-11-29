package k2;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f10653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f10654b;

    static {
        float fA = 1.0f / a(1.0f);
        f10653a = fA;
        f10654b = 1.0f - (a(1.0f) * fA);
    }

    public static float a(float f3) {
        float f10 = f3 * 8.0f;
        return f10 < 1.0f ? f10 - (1.0f - ((float) Math.exp(-f10))) : androidx.view.e.a(1.0f, (float) Math.exp(1.0f - f10), 0.63212055f, 0.36787945f);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f3) {
        float fA = a(f3) * f10653a;
        return fA > 0.0f ? fA + f10654b : fA;
    }
}
