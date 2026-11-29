package n5;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinearInterpolator f11830a = new LinearInterpolator();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g0.a f11831b = new g0.a();
    public static final g0.a c = new g0.a(g0.a.c);
    public static final g0.a d = new g0.a(g0.a.f9016e);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final DecelerateInterpolator f11832e = new DecelerateInterpolator();

    public static float a(float f3, float f10, float f11) {
        return androidx.view.e.a(f10, f3, f11, f3);
    }

    public static float b(float f3, float f10, float f11, float f12, float f13) {
        if (f13 < f11) {
            return f3;
        }
        return f13 > f12 ? f10 : a(f3, f10, (f13 - f11) / (f12 - f11));
    }

    public static int c(int i9, int i10, float f3) {
        return Math.round(f3 * (i10 - i9)) + i9;
    }
}
