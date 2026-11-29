package r1;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.airbnb.lottie.j;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f8477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f8479c;
    public final Interpolator d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Interpolator f8480e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Interpolator f8481f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f8482g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Float f8483h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f8484i;
    public float j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8485k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f8486l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f8487m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f8488n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public PointF f8489o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public PointF f8490p;

    public a(j jVar, Object obj, Object obj2, Interpolator interpolator, float f2, Float f10) {
        this.f8484i = -3987645.8f;
        this.j = -3987645.8f;
        this.f8485k = 784923401;
        this.f8486l = 784923401;
        this.f8487m = Float.MIN_VALUE;
        this.f8488n = Float.MIN_VALUE;
        this.f8489o = null;
        this.f8490p = null;
        this.f8477a = jVar;
        this.f8478b = obj;
        this.f8479c = obj2;
        this.d = interpolator;
        this.f8480e = null;
        this.f8481f = null;
        this.f8482g = f2;
        this.f8483h = f10;
    }

    public final float a() {
        j jVar = this.f8477a;
        if (jVar == null) {
            return 1.0f;
        }
        if (this.f8488n == Float.MIN_VALUE) {
            if (this.f8483h == null) {
                this.f8488n = 1.0f;
            } else {
                this.f8488n = ((this.f8483h.floatValue() - this.f8482g) / (jVar.f2824m - jVar.f2823l)) + b();
            }
        }
        return this.f8488n;
    }

    public final float b() {
        j jVar = this.f8477a;
        if (jVar == null) {
            return 0.0f;
        }
        if (this.f8487m == Float.MIN_VALUE) {
            float f2 = jVar.f2823l;
            this.f8487m = (this.f8482g - f2) / (jVar.f2824m - f2);
        }
        return this.f8487m;
    }

    public final boolean c() {
        return this.d == null && this.f8480e == null && this.f8481f == null;
    }

    public final String toString() {
        return "Keyframe{startValue=" + this.f8478b + ", endValue=" + this.f8479c + ", startFrame=" + this.f8482g + ", endFrame=" + this.f8483h + ", interpolator=" + this.d + '}';
    }

    public a(j jVar, Object obj, Object obj2, Interpolator interpolator, Interpolator interpolator2, float f2) {
        this.f8484i = -3987645.8f;
        this.j = -3987645.8f;
        this.f8485k = 784923401;
        this.f8486l = 784923401;
        this.f8487m = Float.MIN_VALUE;
        this.f8488n = Float.MIN_VALUE;
        this.f8489o = null;
        this.f8490p = null;
        this.f8477a = jVar;
        this.f8478b = obj;
        this.f8479c = obj2;
        this.d = null;
        this.f8480e = interpolator;
        this.f8481f = interpolator2;
        this.f8482g = f2;
        this.f8483h = null;
    }

    public a(j jVar, Object obj, Object obj2, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, float f2, Float f10) {
        this.f8484i = -3987645.8f;
        this.j = -3987645.8f;
        this.f8485k = 784923401;
        this.f8486l = 784923401;
        this.f8487m = Float.MIN_VALUE;
        this.f8488n = Float.MIN_VALUE;
        this.f8489o = null;
        this.f8490p = null;
        this.f8477a = jVar;
        this.f8478b = obj;
        this.f8479c = obj2;
        this.d = interpolator;
        this.f8480e = interpolator2;
        this.f8481f = interpolator3;
        this.f8482g = f2;
        this.f8483h = f10;
    }

    public a(Object obj) {
        this.f8484i = -3987645.8f;
        this.j = -3987645.8f;
        this.f8485k = 784923401;
        this.f8486l = 784923401;
        this.f8487m = Float.MIN_VALUE;
        this.f8488n = Float.MIN_VALUE;
        this.f8489o = null;
        this.f8490p = null;
        this.f8477a = null;
        this.f8478b = obj;
        this.f8479c = obj;
        this.d = null;
        this.f8480e = null;
        this.f8481f = null;
        this.f8482g = Float.MIN_VALUE;
        this.f8483h = Float.valueOf(Float.MAX_VALUE);
    }

    public a(l1.c cVar, l1.c cVar2) {
        this.f8484i = -3987645.8f;
        this.j = -3987645.8f;
        this.f8485k = 784923401;
        this.f8486l = 784923401;
        this.f8487m = Float.MIN_VALUE;
        this.f8488n = Float.MIN_VALUE;
        this.f8489o = null;
        this.f8490p = null;
        this.f8477a = null;
        this.f8478b = cVar;
        this.f8479c = cVar2;
        this.d = null;
        this.f8480e = null;
        this.f8481f = null;
        this.f8482g = Float.MIN_VALUE;
        this.f8483h = Float.valueOf(Float.MAX_VALUE);
    }
}
