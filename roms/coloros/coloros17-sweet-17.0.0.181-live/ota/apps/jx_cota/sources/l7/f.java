package l7;

import android.graphics.Color;

/* JADX INFO: loaded from: classes.dex */
public final class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f7016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f7017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f7018c;
    public final g d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f7019e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f7020f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7021g = true;

    public f(a aVar, q7.b bVar, f0.c cVar) {
        this.f7016a = aVar;
        c cVarA = ((o7.a) cVar.f5638b).a();
        this.f7017b = (d) cVarA;
        cVarA.a(this);
        bVar.d(cVarA);
        c cVarA2 = ((o7.b) cVar.f5639c).a();
        this.f7018c = (g) cVarA2;
        cVarA2.a(this);
        bVar.d(cVarA2);
        c cVarA3 = ((o7.b) cVar.d).a();
        this.d = (g) cVarA3;
        cVarA3.a(this);
        bVar.d(cVarA3);
        c cVarA4 = ((o7.b) cVar.f5640e).a();
        this.f7019e = (g) cVarA4;
        cVarA4.a(this);
        bVar.d(cVarA4);
        c cVarA5 = ((o7.b) cVar.f5641f).a();
        this.f7020f = (g) cVarA5;
        cVarA5.a(this);
        bVar.d(cVarA5);
    }

    public final void a(f1.a aVar) {
        if (this.f7021g) {
            this.f7021g = false;
            double dFloatValue = ((double) ((Float) this.d.f()).floatValue()) * 0.017453292519943295d;
            float fFloatValue = ((Float) this.f7019e.f()).floatValue();
            float fSin = ((float) Math.sin(dFloatValue)) * fFloatValue;
            float fCos = ((float) Math.cos(dFloatValue + 3.141592653589793d)) * fFloatValue;
            int iIntValue = ((Integer) this.f7017b.f()).intValue();
            aVar.setShadowLayer(((Float) this.f7020f.f()).floatValue(), fSin, fCos, Color.argb(Math.round(((Float) this.f7018c.f()).floatValue()), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, l7.a] */
    @Override // l7.a
    public final void b() {
        this.f7021g = true;
        this.f7016a.b();
    }

    public final void c(q8.b bVar) {
        this.f7018c.k(new e(bVar));
    }
}
