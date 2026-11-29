package androidx.constraintlayout.solver.widgets.analyzer;

/* JADX INFO: loaded from: classes.dex */
public final class h extends p {
    @Override // androidx.constraintlayout.solver.widgets.analyzer.d
    public final void a(d dVar) {
        f fVar = this.f1180h;
        if (fVar.c && !fVar.f1163j) {
            fVar.d((int) ((((f) fVar.f1165l.get(0)).f1160g * ((n.k) this.f1176b).f11759g0) + 0.5f));
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.p
    public final void d() {
        n.f fVar = this.f1176b;
        n.k kVar = (n.k) fVar;
        int i9 = kVar.f11760h0;
        int i10 = kVar.f11761i0;
        int i11 = kVar.f11763k0;
        f fVar2 = this.f1180h;
        if (i11 == 1) {
            if (i9 != -1) {
                fVar2.f1165l.add(fVar.K.d.f1180h);
                this.f1176b.K.d.f1180h.f1164k.add(fVar2);
                fVar2.f1159f = i9;
            } else if (i10 != -1) {
                fVar2.f1165l.add(fVar.K.d.f1181i);
                this.f1176b.K.d.f1181i.f1164k.add(fVar2);
                fVar2.f1159f = -i10;
            } else {
                fVar2.f1157b = true;
                fVar2.f1165l.add(fVar.K.d.f1181i);
                this.f1176b.K.d.f1181i.f1164k.add(fVar2);
            }
            m(this.f1176b.d.f1180h);
            m(this.f1176b.d.f1181i);
            return;
        }
        if (i9 != -1) {
            fVar2.f1165l.add(fVar.K.f11697e.f1180h);
            this.f1176b.K.f11697e.f1180h.f1164k.add(fVar2);
            fVar2.f1159f = i9;
        } else if (i10 != -1) {
            fVar2.f1165l.add(fVar.K.f11697e.f1181i);
            this.f1176b.K.f11697e.f1181i.f1164k.add(fVar2);
            fVar2.f1159f = -i10;
        } else {
            fVar2.f1157b = true;
            fVar2.f1165l.add(fVar.K.f11697e.f1181i);
            this.f1176b.K.f11697e.f1181i.f1164k.add(fVar2);
        }
        m(this.f1176b.f11697e.f1180h);
        m(this.f1176b.f11697e.f1181i);
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.p
    public final void e() {
        n.f fVar = this.f1176b;
        int i9 = ((n.k) fVar).f11763k0;
        f fVar2 = this.f1180h;
        if (i9 == 1) {
            fVar.P = fVar2.f1160g;
        } else {
            fVar.Q = fVar2.f1160g;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.p
    public final void f() {
        this.f1180h.c();
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.p
    public final boolean k() {
        return false;
    }

    public final void m(f fVar) {
        f fVar2 = this.f1180h;
        fVar2.f1164k.add(fVar);
        fVar.f1165l.add(fVar2);
    }
}
