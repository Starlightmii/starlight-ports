package androidx.constraintlayout.solver.widgets.analyzer;

import com.oplus.systemui.plugins.r8.E7;
import com.oplus.systemui.plugins.r8.I8;
import com.oplus.systemui.plugins.r8.P2;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends f {
    @Override // com.oplus.systemui.plugins.r8.I8
    public final void a(I8 i8) {
        P2 p2 = (P2) this.b;
        int i = p2.f0;
        a aVar = this.h;
        ArrayList arrayList = aVar.l;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        int i4 = -1;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            int i5 = ((a) obj).g;
            if (i4 == -1 || i5 < i4) {
                i4 = i5;
            }
            if (i2 < i5) {
                i2 = i5;
            }
        }
        if (i == 0 || i == 2) {
            aVar.d(i4 + p2.h0);
        } else {
            aVar.d(i2 + p2.h0);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final void d() {
        E7 e7 = this.b;
        if (e7 instanceof P2) {
            a aVar = this.h;
            aVar.b = true;
            P2 p2 = (P2) e7;
            int i = p2.f0;
            boolean z = p2.g0;
            int i2 = 0;
            if (i == 0) {
                aVar.e = DependencyNode$Type.e;
                while (i2 < p2.e0) {
                    E7 e8 = p2.d0[i2];
                    if (z || e8.W != 8) {
                        a aVar2 = e8.d.h;
                        aVar2.k.add(aVar);
                        aVar.l.add(aVar2);
                    }
                    i2++;
                }
                m(this.b.d.h);
                m(this.b.d.i);
                return;
            }
            if (i == 1) {
                aVar.e = DependencyNode$Type.f;
                while (i2 < p2.e0) {
                    E7 e9 = p2.d0[i2];
                    if (z || e9.W != 8) {
                        a aVar3 = e9.d.i;
                        aVar3.k.add(aVar);
                        aVar.l.add(aVar3);
                    }
                    i2++;
                }
                m(this.b.d.h);
                m(this.b.d.i);
                return;
            }
            if (i == 2) {
                aVar.e = DependencyNode$Type.g;
                while (i2 < p2.e0) {
                    E7 e10 = p2.d0[i2];
                    if (z || e10.W != 8) {
                        a aVar4 = e10.e.h;
                        aVar4.k.add(aVar);
                        aVar.l.add(aVar4);
                    }
                    i2++;
                }
                m(this.b.e.h);
                m(this.b.e.i);
                return;
            }
            if (i != 3) {
                return;
            }
            aVar.e = DependencyNode$Type.h;
            while (i2 < p2.e0) {
                E7 e11 = p2.d0[i2];
                if (z || e11.W != 8) {
                    a aVar5 = e11.e.i;
                    aVar5.k.add(aVar);
                    aVar.l.add(aVar5);
                }
                i2++;
            }
            m(this.b.e.h);
            m(this.b.e.i);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final void e() {
        E7 e7 = this.b;
        if (e7 instanceof P2) {
            int i = ((P2) e7).f0;
            a aVar = this.h;
            if (i == 0 || i == 1) {
                e7.O = aVar.g;
            } else {
                e7.P = aVar.g;
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final void f() {
        this.c = null;
        this.h.c();
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final boolean k() {
        return false;
    }

    public final void m(a aVar) {
        a aVar2 = this.h;
        aVar2.k.add(aVar);
        aVar.l.add(aVar2);
    }
}
