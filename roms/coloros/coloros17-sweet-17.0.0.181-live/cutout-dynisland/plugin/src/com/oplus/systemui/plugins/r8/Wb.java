package com.oplus.systemui.plugins.r8;

/* JADX INFO: loaded from: classes2.dex */
public final class Wb extends androidx.constraintlayout.solver.widgets.analyzer.f {
    @Override // com.oplus.systemui.plugins.r8.I8
    public final void a(I8 i8) {
        androidx.constraintlayout.solver.widgets.analyzer.a aVar = this.h;
        if (aVar.c && !aVar.j) {
            aVar.d((int) ((((androidx.constraintlayout.solver.widgets.analyzer.a) aVar.l.get(0)).g * ((Vb) this.b).d0) + 0.5f));
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final void d() {
        E7 e7 = this.b;
        Vb vb = (Vb) e7;
        int i = vb.e0;
        int i2 = vb.f0;
        int i3 = vb.h0;
        androidx.constraintlayout.solver.widgets.analyzer.a aVar = this.h;
        if (i3 == 1) {
            if (i != -1) {
                aVar.l.add(e7.J.d.h);
                this.b.J.d.h.k.add(aVar);
                aVar.f = i;
            } else if (i2 != -1) {
                aVar.l.add(e7.J.d.i);
                this.b.J.d.i.k.add(aVar);
                aVar.f = -i2;
            } else {
                aVar.b = true;
                aVar.l.add(e7.J.d.i);
                this.b.J.d.i.k.add(aVar);
            }
            m(this.b.d.h);
            m(this.b.d.i);
            return;
        }
        if (i != -1) {
            aVar.l.add(e7.J.e.h);
            this.b.J.e.h.k.add(aVar);
            aVar.f = i;
        } else if (i2 != -1) {
            aVar.l.add(e7.J.e.i);
            this.b.J.e.i.k.add(aVar);
            aVar.f = -i2;
        } else {
            aVar.b = true;
            aVar.l.add(e7.J.e.i);
            this.b.J.e.i.k.add(aVar);
        }
        m(this.b.e.h);
        m(this.b.e.i);
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final void e() {
        E7 e7 = this.b;
        int i = ((Vb) e7).h0;
        androidx.constraintlayout.solver.widgets.analyzer.a aVar = this.h;
        if (i == 1) {
            e7.O = aVar.g;
        } else {
            e7.P = aVar.g;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final void f() {
        this.h.c();
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final boolean k() {
        return false;
    }

    public final void m(androidx.constraintlayout.solver.widgets.analyzer.a aVar) {
        androidx.constraintlayout.solver.widgets.analyzer.a aVar2 = this.h;
        aVar2.k.add(aVar);
        aVar.l.add(aVar2);
    }
}
