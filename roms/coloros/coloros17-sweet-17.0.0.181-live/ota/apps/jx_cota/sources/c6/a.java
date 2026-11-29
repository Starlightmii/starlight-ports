package c6;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinearInterpolator f2692a = new LinearInterpolator();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final v0.a f2693b = new v0.a(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final v0.a f2694c = new v0.a(0);
    public static final v0.a d = new v0.a(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final DecelerateInterpolator f2695e = new DecelerateInterpolator();

    public static float a(float f2, float f10, float f11) {
        return okio.a.c(f10, f2, f11, f2);
    }

    public static float b(float f2, float f10, float f11, float f12, float f13) {
        if (f13 < f11) {
            return f2;
        }
        return f13 > f12 ? f10 : a(f2, f10, (f13 - f11) / (f12 - f11));
    }

    public static int c(int i7, int i10, float f2) {
        return Math.round(f2 * (i10 - i7)) + i7;
    }
}
