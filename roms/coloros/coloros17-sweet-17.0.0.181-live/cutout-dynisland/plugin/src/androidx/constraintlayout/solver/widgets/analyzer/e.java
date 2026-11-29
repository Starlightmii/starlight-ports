package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import com.oplus.systemui.plugins.r8.C0139e3;
import com.oplus.systemui.plugins.r8.C0478q7;
import com.oplus.systemui.plugins.r8.E7;
import com.oplus.systemui.plugins.r8.I8;
import com.oplus.systemui.plugins.r8.P2;

/* JADX INFO: loaded from: classes.dex */
public final class e extends f {
    public final a k;
    public C0139e3 l;

    public e(E7 e7) {
        super(e7);
        a aVar = new a(this);
        this.k = aVar;
        this.l = null;
        this.h.e = DependencyNode$Type.g;
        this.i.e = DependencyNode$Type.h;
        aVar.e = DependencyNode$Type.i;
        this.f = 1;
    }

    @Override // com.oplus.systemui.plugins.r8.I8
    public final void a(I8 i8) {
        float f;
        float f2;
        float f3;
        int i;
        if (this.j.ordinal() == 3) {
            E7 e7 = this.b;
            l(e7.y, e7.A, 1);
            return;
        }
        b bVar = this.e;
        boolean z = bVar.c;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.d;
        if (z && !bVar.j && this.d == constraintWidget$DimensionBehaviour) {
            E7 e8 = this.b;
            int i2 = e8.k;
            if (i2 == 2) {
                E7 e9 = e8.J;
                if (e9 != null) {
                    b bVar2 = e9.e.e;
                    if (bVar2.j) {
                        bVar.d((int) ((bVar2.g * e8.r) + 0.5f));
                    }
                }
            } else if (i2 == 3) {
                b bVar3 = e8.d.e;
                if (bVar3.j) {
                    int i3 = e8.N;
                    if (i3 != -1) {
                        if (i3 == 0) {
                            f3 = bVar3.g * e8.M;
                            i = (int) (f3 + 0.5f);
                        } else if (i3 != 1) {
                            i = 0;
                        } else {
                            f = bVar3.g;
                            f2 = e8.M;
                        }
                        bVar.d(i);
                    } else {
                        f = bVar3.g;
                        f2 = e8.M;
                    }
                    f3 = f / f2;
                    i = (int) (f3 + 0.5f);
                    bVar.d(i);
                }
            }
        }
        a aVar = this.h;
        if (aVar.c) {
            a aVar2 = this.i;
            if (aVar2.c) {
                if (aVar.j && aVar2.j && bVar.j) {
                    return;
                }
                if (!bVar.j && this.d == constraintWidget$DimensionBehaviour) {
                    E7 e10 = this.b;
                    if (e10.j == 0 && !e10.p()) {
                        a aVar3 = (a) aVar.l.get(0);
                        a aVar4 = (a) aVar2.l.get(0);
                        int i4 = aVar3.g + aVar.f;
                        int i5 = aVar4.g + aVar2.f;
                        aVar.d(i4);
                        aVar2.d(i5);
                        bVar.d(i5 - i4);
                        return;
                    }
                }
                if (!bVar.j && this.d == constraintWidget$DimensionBehaviour && this.a == 1 && aVar.l.size() > 0 && aVar2.l.size() > 0) {
                    a aVar5 = (a) aVar.l.get(0);
                    int i6 = (((a) aVar2.l.get(0)).g + aVar2.f) - (aVar5.g + aVar.f);
                    int i7 = bVar.m;
                    if (i6 < i7) {
                        bVar.d(i6);
                    } else {
                        bVar.d(i7);
                    }
                }
                if (bVar.j && aVar.l.size() > 0 && aVar2.l.size() > 0) {
                    a aVar6 = (a) aVar.l.get(0);
                    a aVar7 = (a) aVar2.l.get(0);
                    int i9 = aVar6.g;
                    int i10 = aVar.f + i9;
                    int i11 = aVar7.g;
                    int i12 = aVar2.f + i11;
                    float f4 = this.b.U;
                    if (aVar6 == aVar7) {
                        f4 = 0.5f;
                    } else {
                        i9 = i10;
                        i11 = i12;
                    }
                    aVar.d((int) ((((i11 - i9) - bVar.g) * f4) + i9 + 0.5f));
                    aVar2.d(aVar.g + bVar.g);
                }
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final void d() {
        E7 e7;
        E7 e8;
        E7 e9;
        E7 e10;
        E7 e11 = this.b;
        boolean z = e11.a;
        b bVar = this.e;
        if (z) {
            bVar.d(e11.g());
        }
        boolean z2 = bVar.j;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.e;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.b;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.d;
        a aVar = this.i;
        a aVar2 = this.h;
        if (!z2) {
            E7 e12 = this.b;
            this.d = e12.I[1];
            if (e12.w) {
                this.l = new C0139e3(this);
            }
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = this.d;
            if (constraintWidget$DimensionBehaviour4 != constraintWidget$DimensionBehaviour3) {
                if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour && (e10 = this.b.J) != null && e10.I[1] == constraintWidget$DimensionBehaviour2) {
                    int iG = (e10.g() - this.b.y.b()) - this.b.A.b();
                    e eVar = e10.e;
                    f.b(aVar2, eVar.h, this.b.y.b());
                    f.b(aVar, eVar.i, -this.b.A.b());
                    bVar.d(iG);
                    return;
                }
                if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour2) {
                    bVar.d(this.b.g());
                }
            }
        } else if (this.d == constraintWidget$DimensionBehaviour && (e8 = (e7 = this.b).J) != null && e8.I[1] == constraintWidget$DimensionBehaviour2) {
            e eVar2 = e8.e;
            f.b(aVar2, eVar2.h, e7.y.b());
            f.b(aVar, eVar2.i, -this.b.A.b());
            return;
        }
        boolean z3 = bVar.j;
        a aVar3 = this.k;
        if (z3) {
            E7 e13 = this.b;
            if (e13.a) {
                C0478q7[] c0478q7Arr = e13.F;
                C0478q7 c0478q7 = c0478q7Arr[2];
                C0478q7 c0478q8 = c0478q7.d;
                if (c0478q8 != null && c0478q7Arr[3].d != null) {
                    if (e13.p()) {
                        aVar2.f = this.b.F[2].b();
                        aVar.f = -this.b.F[3].b();
                    } else {
                        a aVarH = f.h(this.b.F[2]);
                        if (aVarH != null) {
                            f.b(aVar2, aVarH, this.b.F[2].b());
                        }
                        a aVarH2 = f.h(this.b.F[3]);
                        if (aVarH2 != null) {
                            f.b(aVar, aVarH2, -this.b.F[3].b());
                        }
                        aVar2.b = true;
                        aVar.b = true;
                    }
                    E7 e14 = this.b;
                    if (e14.w) {
                        f.b(aVar3, aVar2, e14.Q);
                        return;
                    }
                    return;
                }
                if (c0478q8 != null) {
                    a aVarH3 = f.h(c0478q7);
                    if (aVarH3 != null) {
                        f.b(aVar2, aVarH3, this.b.F[2].b());
                        f.b(aVar, aVar2, bVar.g);
                        E7 e15 = this.b;
                        if (e15.w) {
                            f.b(aVar3, aVar2, e15.Q);
                            return;
                        }
                        return;
                    }
                    return;
                }
                C0478q7 c0478q9 = c0478q7Arr[3];
                if (c0478q9.d != null) {
                    a aVarH4 = f.h(c0478q9);
                    if (aVarH4 != null) {
                        f.b(aVar, aVarH4, -this.b.F[3].b());
                        f.b(aVar2, aVar, -bVar.g);
                    }
                    E7 e16 = this.b;
                    if (e16.w) {
                        f.b(aVar3, aVar2, e16.Q);
                        return;
                    }
                    return;
                }
                C0478q7 c0478q10 = c0478q7Arr[4];
                if (c0478q10.d != null) {
                    a aVarH5 = f.h(c0478q10);
                    if (aVarH5 != null) {
                        f.b(aVar3, aVarH5, 0);
                        f.b(aVar2, aVar3, -this.b.Q);
                        f.b(aVar, aVar2, bVar.g);
                        return;
                    }
                    return;
                }
                if ((e13 instanceof P2) || e13.J == null || e13.e(ConstraintAnchor$Type.g).d != null) {
                    return;
                }
                E7 e17 = this.b;
                f.b(aVar2, e17.J.e.h, e17.l());
                f.b(aVar, aVar2, bVar.g);
                E7 e18 = this.b;
                if (e18.w) {
                    f.b(aVar3, aVar2, e18.Q);
                    return;
                }
                return;
            }
        }
        if (z3 || this.d != constraintWidget$DimensionBehaviour3) {
            bVar.b(this);
        } else {
            E7 e19 = this.b;
            int i = e19.k;
            if (i == 2) {
                E7 e20 = e19.J;
                if (e20 != null) {
                    b bVar2 = e20.e.e;
                    bVar.l.add(bVar2);
                    bVar2.k.add(bVar);
                    bVar.b = true;
                    bVar.k.add(aVar2);
                    bVar.k.add(aVar);
                }
            } else if (i == 3 && !e19.p()) {
                E7 e21 = this.b;
                if (e21.j != 3) {
                    b bVar3 = e21.d.e;
                    bVar.l.add(bVar3);
                    bVar3.k.add(bVar);
                    bVar.b = true;
                    bVar.k.add(aVar2);
                    bVar.k.add(aVar);
                }
            }
        }
        E7 e22 = this.b;
        C0478q7[] c0478q7Arr2 = e22.F;
        C0478q7 c0478q11 = c0478q7Arr2[2];
        C0478q7 c0478q12 = c0478q11.d;
        if (c0478q12 != null && c0478q7Arr2[3].d != null) {
            if (e22.p()) {
                aVar2.f = this.b.F[2].b();
                aVar.f = -this.b.F[3].b();
            } else {
                a aVarH6 = f.h(this.b.F[2]);
                a aVarH7 = f.h(this.b.F[3]);
                aVarH6.b(this);
                aVarH7.b(this);
                this.j = WidgetRun$RunType.c;
            }
            if (this.b.w) {
                c(aVar3, aVar2, 1, this.l);
            }
        } else if (c0478q12 != null) {
            a aVarH8 = f.h(c0478q11);
            if (aVarH8 != null) {
                f.b(aVar2, aVarH8, this.b.F[2].b());
                c(aVar, aVar2, 1, bVar);
                if (this.b.w) {
                    c(aVar3, aVar2, 1, this.l);
                }
                if (this.d == constraintWidget$DimensionBehaviour3) {
                    E7 e23 = this.b;
                    if (e23.M > 0.0f) {
                        d dVar = e23.d;
                        if (dVar.d == constraintWidget$DimensionBehaviour3) {
                            dVar.e.k.add(bVar);
                            bVar.l.add(this.b.d.e);
                            bVar.a = this;
                        }
                    }
                }
            }
        } else {
            C0478q7 c0478q13 = c0478q7Arr2[3];
            if (c0478q13.d != null) {
                a aVarH9 = f.h(c0478q13);
                if (aVarH9 != null) {
                    f.b(aVar, aVarH9, -this.b.F[3].b());
                    c(aVar2, aVar, -1, bVar);
                    if (this.b.w) {
                        c(aVar3, aVar2, 1, this.l);
                    }
                }
            } else {
                C0478q7 c0478q14 = c0478q7Arr2[4];
                if (c0478q14.d != null) {
                    a aVarH10 = f.h(c0478q14);
                    if (aVarH10 != null) {
                        f.b(aVar3, aVarH10, 0);
                        c(aVar2, aVar3, -1, this.l);
                        c(aVar, aVar2, 1, bVar);
                    }
                } else if (!(e22 instanceof P2) && (e9 = e22.J) != null) {
                    f.b(aVar2, e9.e.h, e22.l());
                    c(aVar, aVar2, 1, bVar);
                    if (this.b.w) {
                        c(aVar3, aVar2, 1, this.l);
                    }
                    if (this.d == constraintWidget$DimensionBehaviour3) {
                        E7 e24 = this.b;
                        if (e24.M > 0.0f) {
                            d dVar2 = e24.d;
                            if (dVar2.d == constraintWidget$DimensionBehaviour3) {
                                dVar2.e.k.add(bVar);
                                bVar.l.add(this.b.d.e);
                                bVar.a = this;
                            }
                        }
                    }
                }
            }
        }
        if (bVar.l.size() == 0) {
            bVar.c = true;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final void e() {
        a aVar = this.h;
        if (aVar.j) {
            this.b.P = aVar.g;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final void f() {
        this.c = null;
        this.h.c();
        this.i.c();
        this.k.c();
        this.e.c();
        this.g = false;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final boolean k() {
        return this.d != ConstraintWidget$DimensionBehaviour.d || this.b.k == 0;
    }

    public final void m() {
        this.g = false;
        a aVar = this.h;
        aVar.c();
        aVar.j = false;
        a aVar2 = this.i;
        aVar2.c();
        aVar2.j = false;
        a aVar3 = this.k;
        aVar3.c();
        aVar3.j = false;
        this.e.j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.b.X;
    }
}
