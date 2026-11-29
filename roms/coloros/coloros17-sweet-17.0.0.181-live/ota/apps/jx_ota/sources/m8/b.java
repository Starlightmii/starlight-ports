package m8;

import android.graphics.PointF;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.oplus.anim.a f11544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f11545b;
    public Object c;
    public final Interpolator d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Interpolator f11546e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Interpolator f11547f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f11548g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Float f11549h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f11550i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f11551j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f11552k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11553l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f11554m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f11555n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public PointF f11556o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public PointF f11557p;

    public b(com.oplus.anim.a aVar, Object obj, Object obj2, Interpolator interpolator, float f3, Float f10) {
        this.f11550i = -3987645.8f;
        this.f11551j = -3987645.8f;
        this.f11552k = 784923401;
        this.f11553l = 784923401;
        this.f11554m = Float.MIN_VALUE;
        this.f11555n = Float.MIN_VALUE;
        this.f11556o = null;
        this.f11557p = null;
        this.f11544a = aVar;
        this.f11545b = obj;
        this.c = obj2;
        this.d = interpolator;
        this.f11546e = null;
        this.f11547f = null;
        this.f11548g = f3;
        this.f11549h = f10;
    }

    public final float a() {
        com.oplus.anim.a aVar = this.f11544a;
        if (aVar == null) {
            return 1.0f;
        }
        if (this.f11555n == Float.MIN_VALUE) {
            if (this.f11549h == null) {
                this.f11555n = 1.0f;
            } else {
                this.f11555n = ((this.f11549h.floatValue() - this.f11548g) / (aVar.f7246l - aVar.f7245k)) + b();
            }
        }
        return this.f11555n;
    }

    public final float b() {
        com.oplus.anim.a aVar = this.f11544a;
        if (aVar == null) {
            return 0.0f;
        }
        if (this.f11554m == Float.MIN_VALUE) {
            float f3 = aVar.f7245k;
            this.f11554m = (this.f11548g - f3) / (aVar.f7246l - f3);
        }
        return this.f11554m;
    }

    public final boolean c() {
        return this.d == null && this.f11546e == null && this.f11547f == null;
    }

    public final String toString() {
        return "Keyframe{startValue=" + this.f11545b + ", endValue=" + this.c + ", startFrame=" + this.f11548g + ", endFrame=" + this.f11549h + ", interpolator=" + this.d + '}';
    }

    public b(com.oplus.anim.a aVar, Object obj, Object obj2, Interpolator interpolator, Interpolator interpolator2, float f3) {
        this.f11550i = -3987645.8f;
        this.f11551j = -3987645.8f;
        this.f11552k = 784923401;
        this.f11553l = 784923401;
        this.f11554m = Float.MIN_VALUE;
        this.f11555n = Float.MIN_VALUE;
        this.f11556o = null;
        this.f11557p = null;
        this.f11544a = aVar;
        this.f11545b = obj;
        this.c = obj2;
        this.d = null;
        this.f11546e = interpolator;
        this.f11547f = interpolator2;
        this.f11548g = f3;
        this.f11549h = null;
    }

    public b(com.oplus.anim.a aVar, Object obj, Object obj2, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, float f3, Float f10) {
        this.f11550i = -3987645.8f;
        this.f11551j = -3987645.8f;
        this.f11552k = 784923401;
        this.f11553l = 784923401;
        this.f11554m = Float.MIN_VALUE;
        this.f11555n = Float.MIN_VALUE;
        this.f11556o = null;
        this.f11557p = null;
        this.f11544a = aVar;
        this.f11545b = obj;
        this.c = obj2;
        this.d = interpolator;
        this.f11546e = interpolator2;
        this.f11547f = interpolator3;
        this.f11548g = f3;
        this.f11549h = f10;
    }

    public b(Object obj) {
        this.f11550i = -3987645.8f;
        this.f11551j = -3987645.8f;
        this.f11552k = 784923401;
        this.f11553l = 784923401;
        this.f11554m = Float.MIN_VALUE;
        this.f11555n = Float.MIN_VALUE;
        this.f11556o = null;
        this.f11557p = null;
        this.f11544a = null;
        this.f11545b = obj;
        this.c = obj;
        this.d = null;
        this.f11546e = null;
        this.f11547f = null;
        this.f11548g = Float.MIN_VALUE;
        this.f11549h = Float.valueOf(Float.MAX_VALUE);
    }

    public b(h8.c cVar, h8.c cVar2) {
        this.f11550i = -3987645.8f;
        this.f11551j = -3987645.8f;
        this.f11552k = 784923401;
        this.f11553l = 784923401;
        this.f11554m = Float.MIN_VALUE;
        this.f11555n = Float.MIN_VALUE;
        this.f11556o = null;
        this.f11557p = null;
        this.f11544a = null;
        this.f11545b = cVar;
        this.c = cVar2;
        this.d = null;
        this.f11546e = null;
        this.f11547f = null;
        this.f11548g = Float.MIN_VALUE;
        this.f11549h = Float.valueOf(Float.MAX_VALUE);
    }
}
