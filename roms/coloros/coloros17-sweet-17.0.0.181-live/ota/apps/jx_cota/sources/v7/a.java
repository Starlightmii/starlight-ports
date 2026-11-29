package v7;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import p7.c;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.oplus.anim.a f9857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f9858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f9859c;
    public final Interpolator d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Interpolator f9860e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Interpolator f9861f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f9862g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Float f9863h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f9864i;
    public float j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9865k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9866l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f9867m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f9868n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public PointF f9869o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public PointF f9870p;

    public a(com.oplus.anim.a aVar, Object obj, Object obj2, Interpolator interpolator, float f2, Float f10) {
        this.f9864i = -3987645.8f;
        this.j = -3987645.8f;
        this.f9865k = 784923401;
        this.f9866l = 784923401;
        this.f9867m = Float.MIN_VALUE;
        this.f9868n = Float.MIN_VALUE;
        this.f9869o = null;
        this.f9870p = null;
        this.f9857a = aVar;
        this.f9858b = obj;
        this.f9859c = obj2;
        this.d = interpolator;
        this.f9860e = null;
        this.f9861f = null;
        this.f9862g = f2;
        this.f9863h = f10;
    }

    public final float a() {
        com.oplus.anim.a aVar = this.f9857a;
        if (aVar == null) {
            return 1.0f;
        }
        if (this.f9868n == Float.MIN_VALUE) {
            if (this.f9863h == null) {
                this.f9868n = 1.0f;
            } else {
                this.f9868n = ((this.f9863h.floatValue() - this.f9862g) / (aVar.f5141l - aVar.f5140k)) + b();
            }
        }
        return this.f9868n;
    }

    public final float b() {
        com.oplus.anim.a aVar = this.f9857a;
        if (aVar == null) {
            return 0.0f;
        }
        if (this.f9867m == Float.MIN_VALUE) {
            float f2 = aVar.f5140k;
            this.f9867m = (this.f9862g - f2) / (aVar.f5141l - f2);
        }
        return this.f9867m;
    }

    public final boolean c() {
        return this.d == null && this.f9860e == null && this.f9861f == null;
    }

    public final String toString() {
        return "Keyframe{startValue=" + this.f9858b + ", endValue=" + this.f9859c + ", startFrame=" + this.f9862g + ", endFrame=" + this.f9863h + ", interpolator=" + this.d + '}';
    }

    public a(com.oplus.anim.a aVar, Object obj, Object obj2, Interpolator interpolator, Interpolator interpolator2, float f2) {
        this.f9864i = -3987645.8f;
        this.j = -3987645.8f;
        this.f9865k = 784923401;
        this.f9866l = 784923401;
        this.f9867m = Float.MIN_VALUE;
        this.f9868n = Float.MIN_VALUE;
        this.f9869o = null;
        this.f9870p = null;
        this.f9857a = aVar;
        this.f9858b = obj;
        this.f9859c = obj2;
        this.d = null;
        this.f9860e = interpolator;
        this.f9861f = interpolator2;
        this.f9862g = f2;
        this.f9863h = null;
    }

    public a(com.oplus.anim.a aVar, Object obj, Object obj2, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, float f2, Float f10) {
        this.f9864i = -3987645.8f;
        this.j = -3987645.8f;
        this.f9865k = 784923401;
        this.f9866l = 784923401;
        this.f9867m = Float.MIN_VALUE;
        this.f9868n = Float.MIN_VALUE;
        this.f9869o = null;
        this.f9870p = null;
        this.f9857a = aVar;
        this.f9858b = obj;
        this.f9859c = obj2;
        this.d = interpolator;
        this.f9860e = interpolator2;
        this.f9861f = interpolator3;
        this.f9862g = f2;
        this.f9863h = f10;
    }

    public a(Object obj) {
        this.f9864i = -3987645.8f;
        this.j = -3987645.8f;
        this.f9865k = 784923401;
        this.f9866l = 784923401;
        this.f9867m = Float.MIN_VALUE;
        this.f9868n = Float.MIN_VALUE;
        this.f9869o = null;
        this.f9870p = null;
        this.f9857a = null;
        this.f9858b = obj;
        this.f9859c = obj;
        this.d = null;
        this.f9860e = null;
        this.f9861f = null;
        this.f9862g = Float.MIN_VALUE;
        this.f9863h = Float.valueOf(Float.MAX_VALUE);
    }

    public a(c cVar, c cVar2) {
        this.f9864i = -3987645.8f;
        this.j = -3987645.8f;
        this.f9865k = 784923401;
        this.f9866l = 784923401;
        this.f9867m = Float.MIN_VALUE;
        this.f9868n = Float.MIN_VALUE;
        this.f9869o = null;
        this.f9870p = null;
        this.f9857a = null;
        this.f9858b = cVar;
        this.f9859c = cVar2;
        this.d = null;
        this.f9860e = null;
        this.f9861f = null;
        this.f9862g = Float.MIN_VALUE;
        this.f9863h = Float.valueOf(Float.MAX_VALUE);
    }
}
