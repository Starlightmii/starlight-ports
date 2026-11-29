package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import com.oplus.systemui.plugins.r8.C0478q7;
import com.oplus.systemui.plugins.r8.E7;
import com.oplus.systemui.plugins.r8.I8;
import com.oplus.systemui.plugins.r8.P2;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class d extends f {
    public static final int[] k = new int[2];

    public d(E7 e7) {
        super(e7);
        this.h.e = DependencyNode$Type.e;
        this.i.e = DependencyNode$Type.f;
        this.f = 0;
    }

    public static void m(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 != -1) {
            if (i5 == 0) {
                iArr[0] = (int) ((i7 * f) + 0.5f);
                iArr[1] = i7;
                return;
            } else {
                if (i5 != 1) {
                    return;
                }
                iArr[0] = i6;
                iArr[1] = (int) ((i6 * f) + 0.5f);
                return;
            }
        }
        int i8 = (int) ((i7 * f) + 0.5f);
        int i9 = (int) ((i6 / f) + 0.5f);
        if (i8 <= i6) {
            iArr[0] = i8;
            iArr[1] = i7;
        } else if (i9 <= i7) {
            iArr[0] = i6;
            iArr[1] = i9;
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x026a  */
    /* JADX WARN: Code duplicated, block: B:118:0x027a  */
    /* JADX WARN: Code duplicated, block: B:11:0x0028  */
    @Override // com.oplus.systemui.plugins.r8.I8
    public final void a(I8 i8) {
        float f;
        int iG;
        int i;
        int iG2;
        float f2;
        float f3;
        float f4;
        int i2;
        if (this.j.ordinal() == 3) {
            E7 e7 = this.b;
            l(e7.x, e7.z, 0);
            return;
        }
        b bVar = this.e;
        boolean z = bVar.j;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.d;
        a aVar = this.h;
        a aVar2 = this.i;
        if (z || this.d != constraintWidget$DimensionBehaviour) {
            f = 0.5f;
        } else {
            E7 e8 = this.b;
            int i3 = e8.j;
            if (i3 == 2) {
                f = 0.5f;
                E7 e9 = e8.J;
                if (e9 != null) {
                    b bVar2 = e9.d.e;
                    if (bVar2.j) {
                        bVar.d((int) ((bVar2.g * e8.o) + 0.5f));
                    }
                }
            } else if (i3 == 3) {
                int i4 = e8.k;
                if (i4 == 0 || i4 == 3) {
                    e eVar = e8.e;
                    a aVar3 = eVar.h;
                    a aVar4 = eVar.i;
                    boolean z2 = e8.x.d != null;
                    boolean z3 = e8.y.d != null;
                    boolean z4 = e8.z.d != null;
                    boolean z5 = e8.A.d != null;
                    f = 0.5f;
                    int i5 = e8.N;
                    if (z2 && z3 && z4 && z5) {
                        float f5 = e8.M;
                        boolean z6 = aVar3.j;
                        int[] iArr = k;
                        if (z6 && aVar4.j) {
                            if (aVar.c && aVar2.c) {
                                m(iArr, ((a) aVar.l.get(0)).g + aVar.f, ((a) aVar2.l.get(0)).g - aVar2.f, aVar3.g + aVar3.f, aVar4.g - aVar4.f, f5, i5);
                                bVar.d(iArr[0]);
                                this.b.e.e.d(iArr[1]);
                                return;
                            }
                            return;
                        }
                        boolean z7 = aVar.j;
                        ArrayList arrayList = aVar3.l;
                        if (z7 && aVar2.j) {
                            if (!aVar3.c || !aVar4.c) {
                                return;
                            }
                            m(iArr, aVar.g + aVar.f, aVar2.g - aVar2.f, ((a) arrayList.get(0)).g + aVar3.f, ((a) aVar4.l.get(0)).g - aVar4.f, f5, i5);
                            bVar.d(iArr[0]);
                            this.b.e.e.d(iArr[1]);
                        }
                        if (!aVar.c || !aVar2.c || !aVar3.c || !aVar4.c) {
                            return;
                        }
                        m(iArr, ((a) aVar.l.get(0)).g + aVar.f, ((a) aVar2.l.get(0)).g - aVar2.f, ((a) arrayList.get(0)).g + aVar3.f, ((a) aVar4.l.get(0)).g - aVar4.f, f5, i5);
                        bVar.d(iArr[0]);
                        this.b.e.e.d(iArr[1]);
                    } else if (z2 && z4) {
                        if (!aVar.c || !aVar2.c) {
                            return;
                        }
                        float f6 = e8.M;
                        int i6 = ((a) aVar.l.get(0)).g + aVar.f;
                        int i7 = ((a) aVar2.l.get(0)).g - aVar2.f;
                        if (i5 == -1 || i5 == 0) {
                            int iG3 = g(i7 - i6, 0);
                            int i9 = (int) ((iG3 * f6) + 0.5f);
                            int iG4 = g(i9, 1);
                            if (i9 != iG4) {
                                iG3 = (int) ((iG4 / f6) + 0.5f);
                            }
                            bVar.d(iG3);
                            this.b.e.e.d(iG4);
                        } else if (i5 == 1) {
                            int iG5 = g(i7 - i6, 0);
                            int i10 = (int) ((iG5 / f6) + 0.5f);
                            int iG6 = g(i10, 1);
                            if (i10 != iG6) {
                                iG5 = (int) ((iG6 * f6) + 0.5f);
                            }
                            bVar.d(iG5);
                            this.b.e.e.d(iG6);
                        }
                    } else if (z3 && z5) {
                        if (!aVar3.c || !aVar4.c) {
                            return;
                        }
                        float f7 = e8.M;
                        int i11 = ((a) aVar3.l.get(0)).g + aVar3.f;
                        int i12 = ((a) aVar4.l.get(0)).g - aVar4.f;
                        if (i5 == -1) {
                            iG = g(i12 - i11, 1);
                            i = (int) ((iG / f7) + 0.5f);
                            iG2 = g(i, 0);
                            if (i != iG2) {
                                iG = (int) ((iG2 * f7) + 0.5f);
                            }
                            bVar.d(iG2);
                            this.b.e.e.d(iG);
                        } else if (i5 == 0) {
                            int iG7 = g(i12 - i11, 1);
                            int i13 = (int) ((iG7 * f7) + 0.5f);
                            int iG8 = g(i13, 0);
                            if (i13 != iG8) {
                                iG7 = (int) ((iG8 / f7) + 0.5f);
                            }
                            bVar.d(iG8);
                            this.b.e.e.d(iG7);
                        } else if (i5 == 1) {
                            iG = g(i12 - i11, 1);
                            i = (int) ((iG / f7) + 0.5f);
                            iG2 = g(i, 0);
                            if (i != iG2) {
                                iG = (int) ((iG2 * f7) + 0.5f);
                            }
                            bVar.d(iG2);
                            this.b.e.e.d(iG);
                        }
                    }
                } else {
                    int i14 = e8.N;
                    if (i14 != -1) {
                        if (i14 == 0) {
                            f4 = e8.e.e.g / e8.M;
                            i2 = (int) (f4 + 0.5f);
                        } else if (i14 != 1) {
                            i2 = 0;
                        } else {
                            f2 = e8.e.e.g;
                            f3 = e8.M;
                        }
                        bVar.d(i2);
                        f = 0.5f;
                    } else {
                        f2 = e8.e.e.g;
                        f3 = e8.M;
                    }
                    f4 = f2 * f3;
                    i2 = (int) (f4 + 0.5f);
                    bVar.d(i2);
                    f = 0.5f;
                }
            } else {
                f = 0.5f;
            }
        }
        if (aVar.c && aVar2.c) {
            if (aVar.j && aVar2.j && bVar.j) {
                return;
            }
            if (!bVar.j && this.d == constraintWidget$DimensionBehaviour) {
                E7 e10 = this.b;
                if (e10.j == 0 && !e10.o()) {
                    a aVar5 = (a) aVar.l.get(0);
                    a aVar6 = (a) aVar2.l.get(0);
                    int i15 = aVar5.g + aVar.f;
                    int i16 = aVar6.g + aVar2.f;
                    aVar.d(i15);
                    aVar2.d(i16);
                    bVar.d(i16 - i15);
                    return;
                }
            }
            if (!bVar.j && this.d == constraintWidget$DimensionBehaviour && this.a == 1 && aVar.l.size() > 0 && aVar2.l.size() > 0) {
                int iMin = Math.min((((a) aVar2.l.get(0)).g + aVar2.f) - (((a) aVar.l.get(0)).g + aVar.f), bVar.m);
                E7 e11 = this.b;
                int i17 = e11.n;
                int iMax = Math.max(e11.m, iMin);
                if (i17 > 0) {
                    iMax = Math.min(i17, iMax);
                }
                bVar.d(iMax);
            }
            if (bVar.j) {
                a aVar7 = (a) aVar.l.get(0);
                a aVar8 = (a) aVar2.l.get(0);
                int i18 = aVar7.g;
                int i19 = aVar.f + i18;
                int i20 = aVar8.g;
                int i21 = aVar2.f + i20;
                float f8 = this.b.T;
                if (aVar7 == aVar8) {
                    f8 = f;
                } else {
                    i18 = i19;
                    i20 = i21;
                }
                aVar.d((int) ((((i20 - i18) - bVar.g) * f8) + i18 + f));
                aVar2.d(aVar.g + bVar.g);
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
            bVar.d(e11.j());
        }
        boolean z2 = bVar.j;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.e;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.d;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.b;
        a aVar = this.i;
        a aVar2 = this.h;
        if (!z2) {
            E7 e12 = this.b;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = e12.I[0];
            this.d = constraintWidget$DimensionBehaviour4;
            if (constraintWidget$DimensionBehaviour4 != constraintWidget$DimensionBehaviour2) {
                if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour && (((e10 = e12.J) != null && e10.I[0] == constraintWidget$DimensionBehaviour3) || e10.I[0] == constraintWidget$DimensionBehaviour)) {
                    int iJ = (e10.j() - this.b.x.b()) - this.b.z.b();
                    d dVar = e10.d;
                    f.b(aVar2, dVar.h, this.b.x.b());
                    f.b(aVar, dVar.i, -this.b.z.b());
                    bVar.d(iJ);
                    return;
                }
                if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour3) {
                    bVar.d(e12.j());
                }
            }
        } else if (this.d == constraintWidget$DimensionBehaviour && (((e8 = (e7 = this.b).J) != null && e8.I[0] == constraintWidget$DimensionBehaviour3) || e8.I[0] == constraintWidget$DimensionBehaviour)) {
            f.b(aVar2, e8.d.h, e7.x.b());
            f.b(aVar, e8.d.i, -this.b.z.b());
            return;
        }
        if (bVar.j) {
            E7 e13 = this.b;
            if (e13.a) {
                C0478q7[] c0478q7Arr = e13.F;
                C0478q7 c0478q7 = c0478q7Arr[0];
                C0478q7 c0478q8 = c0478q7.d;
                if (c0478q8 != null && c0478q7Arr[1].d != null) {
                    if (e13.o()) {
                        aVar2.f = this.b.F[0].b();
                        aVar.f = -this.b.F[1].b();
                        return;
                    }
                    a aVarH = f.h(this.b.F[0]);
                    if (aVarH != null) {
                        f.b(aVar2, aVarH, this.b.F[0].b());
                    }
                    a aVarH2 = f.h(this.b.F[1]);
                    if (aVarH2 != null) {
                        f.b(aVar, aVarH2, -this.b.F[1].b());
                    }
                    aVar2.b = true;
                    aVar.b = true;
                    return;
                }
                if (c0478q8 != null) {
                    a aVarH3 = f.h(c0478q7);
                    if (aVarH3 != null) {
                        f.b(aVar2, aVarH3, this.b.F[0].b());
                        f.b(aVar, aVar2, bVar.g);
                        return;
                    }
                    return;
                }
                C0478q7 c0478q9 = c0478q7Arr[1];
                if (c0478q9.d != null) {
                    a aVarH4 = f.h(c0478q9);
                    if (aVarH4 != null) {
                        f.b(aVar, aVarH4, -this.b.F[1].b());
                        f.b(aVar2, aVar, -bVar.g);
                        return;
                    }
                    return;
                }
                if ((e13 instanceof P2) || e13.J == null || e13.e(ConstraintAnchor$Type.g).d != null) {
                    return;
                }
                E7 e14 = this.b;
                f.b(aVar2, e14.J.d.h, e14.k());
                f.b(aVar, aVar2, bVar.g);
                return;
            }
        }
        if (this.d == constraintWidget$DimensionBehaviour2) {
            E7 e15 = this.b;
            int i = e15.j;
            if (i == 2) {
                E7 e16 = e15.J;
                if (e16 != null) {
                    b bVar2 = e16.e.e;
                    bVar.l.add(bVar2);
                    bVar2.k.add(bVar);
                    bVar.b = true;
                    bVar.k.add(aVar2);
                    bVar.k.add(aVar);
                }
            } else if (i == 3) {
                if (e15.k == 3) {
                    aVar2.a = this;
                    aVar.a = this;
                    e eVar = e15.e;
                    eVar.h.a = this;
                    eVar.i.a = this;
                    bVar.a = this;
                    if (e15.p()) {
                        bVar.l.add(this.b.e.e);
                        this.b.e.e.k.add(bVar);
                        e eVar2 = this.b.e;
                        eVar2.e.a = this;
                        bVar.l.add(eVar2.h);
                        bVar.l.add(this.b.e.i);
                        this.b.e.h.k.add(bVar);
                        this.b.e.i.k.add(bVar);
                    } else if (this.b.o()) {
                        this.b.e.e.l.add(bVar);
                        bVar.k.add(this.b.e.e);
                    } else {
                        this.b.e.e.l.add(bVar);
                    }
                } else {
                    b bVar3 = e15.e.e;
                    bVar.l.add(bVar3);
                    bVar3.k.add(bVar);
                    this.b.e.h.k.add(bVar);
                    this.b.e.i.k.add(bVar);
                    bVar.b = true;
                    bVar.k.add(aVar2);
                    bVar.k.add(aVar);
                    aVar2.l.add(bVar);
                    aVar.l.add(bVar);
                }
            }
        }
        E7 e17 = this.b;
        C0478q7[] c0478q7Arr2 = e17.F;
        C0478q7 c0478q10 = c0478q7Arr2[0];
        C0478q7 c0478q11 = c0478q10.d;
        if (c0478q11 != null && c0478q7Arr2[1].d != null) {
            if (e17.o()) {
                aVar2.f = this.b.F[0].b();
                aVar.f = -this.b.F[1].b();
                return;
            }
            a aVarH5 = f.h(this.b.F[0]);
            a aVarH6 = f.h(this.b.F[1]);
            aVarH5.b(this);
            aVarH6.b(this);
            this.j = WidgetRun$RunType.c;
            return;
        }
        if (c0478q11 != null) {
            a aVarH7 = f.h(c0478q10);
            if (aVarH7 != null) {
                f.b(aVar2, aVarH7, this.b.F[0].b());
                c(aVar, aVar2, 1, bVar);
                return;
            }
            return;
        }
        C0478q7 c0478q12 = c0478q7Arr2[1];
        if (c0478q12.d != null) {
            a aVarH8 = f.h(c0478q12);
            if (aVarH8 != null) {
                f.b(aVar, aVarH8, -this.b.F[1].b());
                c(aVar2, aVar, -1, bVar);
                return;
            }
            return;
        }
        if ((e17 instanceof P2) || (e9 = e17.J) == null) {
            return;
        }
        f.b(aVar2, e9.d.h, e17.k());
        c(aVar, aVar2, 1, bVar);
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final void e() {
        a aVar = this.h;
        if (aVar.j) {
            this.b.O = aVar.g;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final void f() {
        this.c = null;
        this.h.c();
        this.i.c();
        this.e.c();
        this.g = false;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final boolean k() {
        return this.d != ConstraintWidget$DimensionBehaviour.d || this.b.j == 0;
    }

    public final void n() {
        this.g = false;
        a aVar = this.h;
        aVar.c();
        aVar.j = false;
        a aVar2 = this.i;
        aVar2.c();
        aVar2.j = false;
        this.e.j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.b.X;
    }
}
