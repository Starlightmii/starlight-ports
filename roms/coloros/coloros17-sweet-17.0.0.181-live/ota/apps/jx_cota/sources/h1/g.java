package h1;

import android.graphics.Color;

/* JADX INFO: loaded from: classes.dex */
public final class g implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f6133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f6134c;
    public final h d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f6135e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f6136f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6137g = true;

    public g(a aVar, m1.b bVar, f0.c cVar) {
        this.f6132a = aVar;
        d dVarA = ((k1.a) cVar.f5638b).a();
        this.f6133b = (e) dVarA;
        dVarA.a(this);
        bVar.d(dVarA);
        d dVarA2 = ((k1.b) cVar.f5639c).a();
        this.f6134c = (h) dVarA2;
        dVarA2.a(this);
        bVar.d(dVarA2);
        d dVarA3 = ((k1.b) cVar.d).a();
        this.d = (h) dVarA3;
        dVarA3.a(this);
        bVar.d(dVarA3);
        d dVarA4 = ((k1.b) cVar.f5640e).a();
        this.f6135e = (h) dVarA4;
        dVarA4.a(this);
        bVar.d(dVarA4);
        d dVarA5 = ((k1.b) cVar.f5641f).a();
        this.f6136f = (h) dVarA5;
        dVarA5.a(this);
        bVar.d(dVarA5);
    }

    public final void a(f1.a aVar) {
        if (this.f6137g) {
            this.f6137g = false;
            double dFloatValue = ((double) ((Float) this.d.e()).floatValue()) * 0.017453292519943295d;
            float fFloatValue = ((Float) this.f6135e.e()).floatValue();
            float fSin = ((float) Math.sin(dFloatValue)) * fFloatValue;
            float fCos = ((float) Math.cos(dFloatValue + 3.141592653589793d)) * fFloatValue;
            int iIntValue = ((Integer) this.f6133b.e()).intValue();
            aVar.setShadowLayer(((Float) this.f6136f.e()).floatValue(), fSin, fCos, Color.argb(Math.round(((Float) this.f6134c.e()).floatValue()), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [h1.a, java.lang.Object] */
    @Override // h1.a
    public final void b() {
        this.f6137g = true;
        this.f6132a.b();
    }

    public final void c(q8.b bVar) {
        this.f6134c.j(new f(bVar));
    }
}
