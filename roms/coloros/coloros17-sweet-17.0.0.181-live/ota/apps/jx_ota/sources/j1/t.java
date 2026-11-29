package j1;

import android.content.Context;
import android.util.TypedValue;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;

/* JADX INFO: loaded from: classes.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f10343a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Float f10344b;
    public static Float c;
    public static Float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Float f10345e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static PathInterpolator f10346f;

    public static final float a(float f3, float f10, float f11) {
        if (f11 <= 0.0f) {
            return 0.0f;
        }
        return Math.signum(f3) * (1.0f - (1.0f / (((Math.abs(f3) * f10) / f11) + 1.0f))) * f11;
    }

    public static final Interpolator b(g3.a bezier) {
        kotlin.jvm.internal.j.g(bezier, "bezier");
        float f3 = bezier.f9078a;
        float f10 = bezier.f9079b;
        float f11 = bezier.c;
        synchronized (f10343a) {
            if (f10346f != null && kotlin.jvm.internal.j.a(f10344b, f3) && kotlin.jvm.internal.j.a(c, 0.0f) && kotlin.jvm.internal.j.a(d, f10) && kotlin.jvm.internal.j.a(f10345e, f11)) {
                PathInterpolator pathInterpolator = f10346f;
                kotlin.jvm.internal.j.e(pathInterpolator, "null cannot be cast to non-null type android.view.animation.Interpolator");
                return pathInterpolator;
            }
            PathInterpolator pathInterpolatorB = b0.a.b(f3, 0.0f, f10, f11);
            kotlin.jvm.internal.j.f(pathInterpolatorB, "create(...)");
            f10344b = Float.valueOf(f3);
            c = Float.valueOf(0.0f);
            d = Float.valueOf(f10);
            f10345e = Float.valueOf(f11);
            f10346f = pathInterpolatorB;
            return pathInterpolatorB;
        }
    }

    public static final float c(float f3, float f10, float f11) {
        float fSignum;
        if (f11 <= 0.0f) {
            return f3;
        }
        float fAbs = Math.abs(f3);
        if (fAbs >= f11) {
            fSignum = Math.signum(f3);
        } else {
            float f12 = f11 - fAbs;
            if (f10 <= 0.0f || f12 <= 0.0f) {
                return f3;
            }
            f11 = (f11 * fAbs) / (f10 * f12);
            fSignum = Math.signum(f3);
        }
        return fSignum * f11;
    }

    public static float d(Context context) {
        kotlin.jvm.internal.j.g(context, "context");
        return 0.0f / context.getResources().getDisplayMetrics().density;
    }

    public static float e(Context context, k1.e eVar) {
        float f3 = v.f10350a;
        float f10 = eVar.f10616a;
        kotlin.jvm.internal.j.g(context, "context");
        return Math.max(TypedValue.applyDimension(1, f10, context.getResources().getDisplayMetrics()), 1.0f);
    }
}
