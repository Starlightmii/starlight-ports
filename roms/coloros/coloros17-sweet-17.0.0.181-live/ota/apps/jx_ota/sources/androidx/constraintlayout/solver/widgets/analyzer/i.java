package androidx.constraintlayout.solver.widgets.analyzer;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class i extends p {
    @Override // androidx.constraintlayout.solver.widgets.analyzer.d
    public final void a(d dVar) {
        n.a aVar = (n.a) this.f1176b;
        int i9 = aVar.f11666i0;
        f fVar = this.f1180h;
        Iterator it = fVar.f1165l.iterator();
        int i10 = 0;
        int i11 = -1;
        while (it.hasNext()) {
            int i12 = ((f) it.next()).f1160g;
            if (i11 == -1 || i12 < i11) {
                i11 = i12;
            }
            if (i10 < i12) {
                i10 = i12;
            }
        }
        if (i9 == 0 || i9 == 2) {
            fVar.d(i11 + aVar.f11668k0);
        } else {
            fVar.d(i10 + aVar.f11668k0);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.p
    public final void d() {
        n.f fVar = this.f1176b;
        if (fVar instanceof n.a) {
            f fVar2 = this.f1180h;
            fVar2.f1157b = true;
            n.a aVar = (n.a) fVar;
            int i9 = aVar.f11666i0;
            boolean z10 = aVar.f11667j0;
            int i10 = 0;
            if (i9 == 0) {
                fVar2.f1158e = DependencyNode$Type.LEFT;
                while (i10 < aVar.f11765h0) {
                    n.f fVar3 = aVar.f11764g0[i10];
                    if (z10 || fVar3.X != 8) {
                        f fVar4 = fVar3.d.f1180h;
                        fVar4.f1164k.add(fVar2);
                        fVar2.f1165l.add(fVar4);
                    }
                    i10++;
                }
                m(this.f1176b.d.f1180h);
                m(this.f1176b.d.f1181i);
                return;
            }
            if (i9 == 1) {
                fVar2.f1158e = DependencyNode$Type.RIGHT;
                while (i10 < aVar.f11765h0) {
                    n.f fVar5 = aVar.f11764g0[i10];
                    if (z10 || fVar5.X != 8) {
                        f fVar6 = fVar5.d.f1181i;
                        fVar6.f1164k.add(fVar2);
                        fVar2.f1165l.add(fVar6);
                    }
                    i10++;
                }
                m(this.f1176b.d.f1180h);
                m(this.f1176b.d.f1181i);
                return;
            }
            if (i9 == 2) {
                fVar2.f1158e = DependencyNode$Type.TOP;
                while (i10 < aVar.f11765h0) {
                    n.f fVar7 = aVar.f11764g0[i10];
                    if (z10 || fVar7.X != 8) {
                        f fVar8 = fVar7.f11697e.f1180h;
                        fVar8.f1164k.add(fVar2);
                        fVar2.f1165l.add(fVar8);
                    }
                    i10++;
                }
                m(this.f1176b.f11697e.f1180h);
                m(this.f1176b.f11697e.f1181i);
                return;
            }
            if (i9 != 3) {
                return;
            }
            fVar2.f1158e = DependencyNode$Type.BOTTOM;
            while (i10 < aVar.f11765h0) {
                n.f fVar9 = aVar.f11764g0[i10];
                if (z10 || fVar9.X != 8) {
                    f fVar10 = fVar9.f11697e.f1181i;
                    fVar10.f1164k.add(fVar2);
                    fVar2.f1165l.add(fVar10);
                }
                i10++;
            }
            m(this.f1176b.f11697e.f1180h);
            m(this.f1176b.f11697e.f1181i);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.p
    public final void e() {
        n.f fVar = this.f1176b;
        if (fVar instanceof n.a) {
            int i9 = ((n.a) fVar).f11666i0;
            f fVar2 = this.f1180h;
            if (i9 == 0 || i9 == 1) {
                fVar.P = fVar2.f1160g;
            } else {
                fVar.Q = fVar2.f1160g;
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.p
    public final void f() {
        this.c = null;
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
