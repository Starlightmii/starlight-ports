package l7;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f7009c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public q8.b f7010e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f7007a = new ArrayList(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7008b = false;
    public float d = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f7011f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f7012g = -1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f7013h = -1.0f;

    public c(List list) {
        b cVar;
        if (list.isEmpty()) {
            cVar = new w6.e(19);
        } else {
            cVar = list.size() == 1 ? new h1.c(list, 1) : new b3.f(list, 2);
        }
        this.f7009c = cVar;
    }

    public final void a(a aVar) {
        this.f7007a.add(aVar);
    }

    public final v7.a b() {
        v7.a aVarMo1d = this.f7009c.mo1d();
        pa.d.e();
        return aVarMo1d;
    }

    public float c() {
        if (this.f7013h == -1.0f) {
            this.f7013h = this.f7009c.a();
        }
        return this.f7013h;
    }

    public final float d() {
        v7.a aVarB = b();
        if (aVarB == null || aVarB.c()) {
            return 0.0f;
        }
        return aVarB.d.getInterpolation(e());
    }

    public final float e() {
        if (this.f7008b) {
            return 0.0f;
        }
        v7.a aVarB = b();
        if (aVarB.c()) {
            return 0.0f;
        }
        return (this.d - aVarB.b()) / (aVarB.a() - aVarB.b());
    }

    public Object f() {
        Interpolator interpolator;
        float fE = e();
        if (this.f7010e == null && this.f7009c.b(fE)) {
            return this.f7011f;
        }
        v7.a aVarB = b();
        Interpolator interpolator2 = aVarB.f9860e;
        Object objG = (interpolator2 == null || (interpolator = aVarB.f9861f) == null) ? g(aVarB, d()) : h(aVarB, fE, interpolator2.getInterpolation(fE), interpolator.getInterpolation(fE));
        this.f7011f = objG;
        return objG;
    }

    public abstract Object g(v7.a aVar, float f2);

    public Object h(v7.a aVar, float f2, float f10, float f11) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public void i() {
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f7007a;
            if (i7 >= arrayList.size()) {
                return;
            }
            ((a) arrayList.get(i7)).b();
            i7++;
        }
    }

    public void j(float f2) {
        b bVar = this.f7009c;
        if (bVar.isEmpty()) {
            return;
        }
        if (this.f7012g == -1.0f) {
            this.f7012g = bVar.c();
        }
        float f10 = this.f7012g;
        if (f2 < f10) {
            if (f10 == -1.0f) {
                this.f7012g = bVar.c();
            }
            f2 = this.f7012g;
        } else if (f2 > c()) {
            f2 = c();
        }
        if (f2 == this.d) {
            return;
        }
        this.d = f2;
        if (bVar.e(f2)) {
            i();
        }
    }

    public final void k(q8.b bVar) {
        q8.b bVar2 = this.f7010e;
        if (bVar2 != null) {
            bVar2.getClass();
        }
        this.f7010e = bVar;
    }
}
