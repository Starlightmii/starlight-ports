package d8;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public final b c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.oplus.drs.core.rt.c f8496e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f8494a = new ArrayList(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8495b = false;
    public float d = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f8497f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f8498g = -1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f8499h = -1.0f;

    public e(List list) {
        b dVar;
        if (list.isEmpty()) {
            dVar = new te.a(14);
        } else {
            dVar = list.size() == 1 ? new d(list) : new c(list);
        }
        this.c = dVar;
    }

    public final void a(a aVar) {
        this.f8494a.add(aVar);
    }

    public final m8.b b() {
        m8.b bVarG = this.c.g();
        re.c.x();
        return bVarG;
    }

    public float c() {
        if (this.f8499h == -1.0f) {
            this.f8499h = this.c.d();
        }
        return this.f8499h;
    }

    public final float d() {
        m8.b bVarB = b();
        if (bVarB == null || bVarB.c()) {
            return 0.0f;
        }
        return bVarB.d.getInterpolation(e());
    }

    public final float e() {
        if (this.f8495b) {
            return 0.0f;
        }
        m8.b bVarB = b();
        if (bVarB.c()) {
            return 0.0f;
        }
        return (this.d - bVarB.b()) / (bVarB.a() - bVarB.b());
    }

    public Object f() {
        Interpolator interpolator;
        float fE = e();
        if (this.f8496e == null && this.c.e(fE)) {
            return this.f8497f;
        }
        m8.b bVarB = b();
        Interpolator interpolator2 = bVarB.f11546e;
        Object objG = (interpolator2 == null || (interpolator = bVarB.f11547f) == null) ? g(bVarB, d()) : h(bVarB, fE, interpolator2.getInterpolation(fE), interpolator.getInterpolation(fE));
        this.f8497f = objG;
        return objG;
    }

    public abstract Object g(m8.b bVar, float f3);

    public Object h(m8.b bVar, float f3, float f10, float f11) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public void i() {
        int i9 = 0;
        while (true) {
            ArrayList arrayList = this.f8494a;
            if (i9 >= arrayList.size()) {
                return;
            }
            ((a) arrayList.get(i9)).b();
            i9++;
        }
    }

    public void j(float f3) {
        b bVar = this.c;
        if (bVar.isEmpty()) {
            return;
        }
        if (this.f8498g == -1.0f) {
            this.f8498g = bVar.f();
        }
        float f10 = this.f8498g;
        if (f3 < f10) {
            if (f10 == -1.0f) {
                this.f8498g = bVar.f();
            }
            f3 = this.f8498g;
        } else if (f3 > c()) {
            f3 = c();
        }
        if (f3 == this.d) {
            return;
        }
        this.d = f3;
        if (bVar.i(f3)) {
            i();
        }
    }

    public final void k(com.oplus.drs.core.rt.c cVar) {
        com.oplus.drs.core.rt.c cVar2 = this.f8496e;
        if (cVar2 != null) {
            cVar2.getClass();
        }
        this.f8496e = cVar;
    }
}
