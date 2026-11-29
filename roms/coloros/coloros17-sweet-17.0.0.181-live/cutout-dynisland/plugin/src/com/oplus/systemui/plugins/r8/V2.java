package com.oplus.systemui.plugins.r8;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class V2 {
    public final S2 c;
    public C0667x1 e;
    public final ArrayList a = new ArrayList(1);
    public boolean b = false;
    public float d = 0.0f;
    public Object f = null;
    public float g = -1.0f;
    public float h = -1.0f;

    public V2(List list) {
        S2 u2;
        if (list.isEmpty()) {
            u2 = new P3(16);
        } else {
            u2 = list.size() == 1 ? new U2(list) : new T2(list);
        }
        this.c = u2;
    }

    public final void a(R2 r2) {
        this.a.add(r2);
    }

    public float b() {
        if (this.h == -1.0f) {
            this.h = this.c.d();
        }
        return this.h;
    }

    public final float c() {
        Xd xdI = this.c.i();
        if (xdI == null || xdI.c()) {
            return 0.0f;
        }
        return xdI.d.getInterpolation(d());
    }

    public final float d() {
        if (this.b) {
            return 0.0f;
        }
        Xd xdI = this.c.i();
        if (xdI.c()) {
            return 0.0f;
        }
        return (this.d - xdI.b()) / (xdI.a() - xdI.b());
    }

    public Object e() {
        Interpolator interpolator;
        float fD = d();
        C0667x1 c0667x1 = this.e;
        S2 s2 = this.c;
        if (c0667x1 == null && s2.g(fD)) {
            return this.f;
        }
        Xd xdI = s2.i();
        Interpolator interpolator2 = xdI.e;
        Object objF = (interpolator2 == null || (interpolator = xdI.f) == null) ? f(xdI, c()) : g(xdI, fD, interpolator2.getInterpolation(fD), interpolator.getInterpolation(fD));
        this.f = objF;
        return objF;
    }

    public abstract Object f(Xd xd, float f);

    public Object g(Xd xd, float f, float f2, float f3) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public void h() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            ((R2) arrayList.get(i)).b();
            i++;
        }
    }

    public void i(float f) {
        S2 s2 = this.c;
        if (s2.isEmpty()) {
            return;
        }
        if (this.g == -1.0f) {
            this.g = s2.h();
        }
        float f2 = this.g;
        if (f < f2) {
            if (f2 == -1.0f) {
                this.g = s2.h();
            }
            f = this.g;
        } else if (f > b()) {
            f = b();
        }
        if (f == this.d) {
            return;
        }
        this.d = f;
        if (s2.j(f)) {
            h();
        }
    }

    public final void j(C0667x1 c0667x1) {
        C0667x1 c0667x2 = this.e;
        if (c0667x2 != null) {
            c0667x2.getClass();
        }
        this.e = c0667x1;
    }
}
