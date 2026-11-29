package h1;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f6125c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public q8.b f6126e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f6123a = new ArrayList(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6124b = false;
    public float d = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f6127f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f6128g = -1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f6129h = -1.0f;

    public d(List list) {
        b cVar;
        if (list.isEmpty()) {
            cVar = new w6.e(17);
        } else {
            cVar = list.size() == 1 ? new c(list, 0) : new b3.f(list, 1);
        }
        this.f6125c = cVar;
    }

    public final void a(a aVar) {
        this.f6123a.add(aVar);
    }

    public float b() {
        if (this.f6129h == -1.0f) {
            this.f6129h = this.f6125c.a();
        }
        return this.f6129h;
    }

    public final float c() {
        r1.a aVarD = this.f6125c.d();
        if (aVarD == null || aVarD.c()) {
            return 0.0f;
        }
        return aVarD.d.getInterpolation(d());
    }

    public final float d() {
        if (this.f6124b) {
            return 0.0f;
        }
        r1.a aVarD = this.f6125c.d();
        if (aVarD.c()) {
            return 0.0f;
        }
        return (this.d - aVarD.b()) / (aVarD.a() - aVarD.b());
    }

    public Object e() {
        Interpolator interpolator;
        float fD = d();
        q8.b bVar = this.f6126e;
        b bVar2 = this.f6125c;
        if (bVar == null && bVar2.b(fD)) {
            return this.f6127f;
        }
        r1.a aVarD = bVar2.d();
        Interpolator interpolator2 = aVarD.f8480e;
        Object objF = (interpolator2 == null || (interpolator = aVarD.f8481f) == null) ? f(aVarD, c()) : g(aVarD, fD, interpolator2.getInterpolation(fD), interpolator.getInterpolation(fD));
        this.f6127f = objF;
        return objF;
    }

    public abstract Object f(r1.a aVar, float f2);

    public Object g(r1.a aVar, float f2, float f10, float f11) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public void h() {
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f6123a;
            if (i7 >= arrayList.size()) {
                return;
            }
            ((a) arrayList.get(i7)).b();
            i7++;
        }
    }

    public void i(float f2) {
        b bVar = this.f6125c;
        if (bVar.isEmpty()) {
            return;
        }
        if (this.f6128g == -1.0f) {
            this.f6128g = bVar.c();
        }
        float f10 = this.f6128g;
        if (f2 < f10) {
            if (f10 == -1.0f) {
                this.f6128g = bVar.c();
            }
            f2 = this.f6128g;
        } else if (f2 > b()) {
            f2 = b();
        }
        if (f2 == this.d) {
            return;
        }
        this.d = f2;
        if (bVar.e(f2)) {
            h();
        }
    }

    public final void j(q8.b bVar) {
        q8.b bVar2 = this.f6126e;
        if (bVar2 != null) {
            bVar2.getClass();
        }
        this.f6126e = bVar;
    }
}
