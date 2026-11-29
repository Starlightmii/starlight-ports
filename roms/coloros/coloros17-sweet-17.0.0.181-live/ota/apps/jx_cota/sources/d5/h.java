package d5;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f5448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f5449b;

    static {
        float fA = 1.0f / a(1.0f);
        f5448a = fA;
        f5449b = 1.0f - (a(1.0f) * fA);
    }

    public static float a(float f2) {
        float f10 = f2 * 8.0f;
        return f10 < 1.0f ? f10 - (1.0f - ((float) Math.exp(-f10))) : okio.a.c(1.0f, (float) Math.exp(1.0f - f10), 0.63212055f, 0.36787945f);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f2) {
        float fA = a(f2) * f5448a;
        return fA > 0.0f ? fA + f5449b : fA;
    }
}
