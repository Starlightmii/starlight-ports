package d8;

import android.graphics.Color;

/* JADX INFO: loaded from: classes.dex */
public final class h implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f8503b;
    public final i c;
    public final i d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f8504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f8505f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8506g = true;

    public h(a aVar, i8.c cVar, sc.b bVar) {
        this.f8502a = aVar;
        e eVarC = ((g8.a) bVar.f13062a).c();
        this.f8503b = (f) eVarC;
        eVarC.a(this);
        cVar.d(eVarC);
        e eVarC2 = ((g8.b) bVar.f13063b).c();
        this.c = (i) eVarC2;
        eVarC2.a(this);
        cVar.d(eVarC2);
        e eVarC3 = ((g8.b) bVar.c).c();
        this.d = (i) eVarC3;
        eVarC3.a(this);
        cVar.d(eVarC3);
        e eVarC4 = ((g8.b) bVar.d).c();
        this.f8504e = (i) eVarC4;
        eVarC4.a(this);
        cVar.d(eVarC4);
        e eVarC5 = ((g8.b) bVar.f13064e).c();
        this.f8505f = (i) eVarC5;
        eVarC5.a(this);
        cVar.d(eVarC5);
    }

    public final void a(b8.a aVar) {
        if (this.f8506g) {
            this.f8506g = false;
            double dFloatValue = ((double) ((Float) this.d.f()).floatValue()) * 0.017453292519943295d;
            float fFloatValue = ((Float) this.f8504e.f()).floatValue();
            float fSin = ((float) Math.sin(dFloatValue)) * fFloatValue;
            float fCos = ((float) Math.cos(dFloatValue + 3.141592653589793d)) * fFloatValue;
            int iIntValue = ((Integer) this.f8503b.f()).intValue();
            aVar.setShadowLayer(((Float) this.f8505f.f()).floatValue(), fSin, fCos, Color.argb(Math.round(((Float) this.c.f()).floatValue()), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [d8.a, java.lang.Object] */
    @Override // d8.a
    public final void b() {
        this.f8506g = true;
        this.f8502a.b();
    }

    public final void c(com.oplus.drs.core.rt.c cVar) {
        this.c.k(new g(cVar));
    }
}
