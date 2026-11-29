package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import com.oplus.systemui.plugins.r8.C0101ck;
import com.oplus.systemui.plugins.r8.C0478q7;
import com.oplus.systemui.plugins.r8.E7;
import com.oplus.systemui.plugins.r8.I8;

/* JADX INFO: loaded from: classes.dex */
public abstract class f implements I8 {
    public int a;
    public E7 b;
    public C0101ck c;
    public ConstraintWidget$DimensionBehaviour d;
    public final b e = new b(this);
    public int f = 0;
    public boolean g = false;
    public final a h = new a(this);
    public final a i = new a(this);
    public WidgetRun$RunType j = WidgetRun$RunType.b;

    public f(E7 e7) {
        this.b = e7;
    }

    public static void b(a aVar, a aVar2, int i) {
        aVar.l.add(aVar2);
        aVar.f = i;
        aVar2.k.add(aVar);
    }

    public static a h(C0478q7 c0478q7) {
        C0478q7 c0478q8 = c0478q7.d;
        if (c0478q8 == null) {
            return null;
        }
        int iOrdinal = c0478q8.c.ordinal();
        E7 e7 = c0478q8.b;
        if (iOrdinal == 1) {
            return e7.d.h;
        }
        if (iOrdinal == 2) {
            return e7.e.h;
        }
        if (iOrdinal == 3) {
            return e7.d.i;
        }
        if (iOrdinal == 4) {
            return e7.e.i;
        }
        if (iOrdinal != 5) {
            return null;
        }
        return e7.e.k;
    }

    public static a i(C0478q7 c0478q7, int i) {
        C0478q7 c0478q8 = c0478q7.d;
        if (c0478q8 == null) {
            return null;
        }
        E7 e7 = c0478q8.b;
        f fVar = i == 0 ? e7.d : e7.e;
        int iOrdinal = c0478q8.c.ordinal();
        if (iOrdinal == 1 || iOrdinal == 2) {
            return fVar.h;
        }
        if (iOrdinal == 3 || iOrdinal == 4) {
            return fVar.i;
        }
        return null;
    }

    public final void c(a aVar, a aVar2, int i, b bVar) {
        aVar.l.add(aVar2);
        aVar.l.add(this.e);
        aVar.h = i;
        aVar.i = bVar;
        aVar2.k.add(aVar);
        bVar.k.add(aVar);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i, int i2) {
        if (i2 == 0) {
            E7 e7 = this.b;
            int i3 = e7.n;
            int iMax = Math.max(e7.m, i);
            if (i3 > 0) {
                iMax = Math.min(i3, i);
            }
            if (iMax != i) {
                return iMax;
            }
        } else {
            E7 e8 = this.b;
            int i4 = e8.q;
            int iMax2 = Math.max(e8.p, i);
            if (i4 > 0) {
                iMax2 = Math.min(i4, i);
            }
            if (iMax2 != i) {
                return iMax2;
            }
        }
        return i;
    }

    public long j() {
        b bVar = this.e;
        if (bVar.j) {
            return bVar.g;
        }
        return 0L;
    }

    public abstract boolean k();

    public final void l(C0478q7 c0478q7, C0478q7 c0478q8, int i) {
        a aVarH = h(c0478q7);
        a aVarH2 = h(c0478q8);
        if (aVarH.j && aVarH2.j) {
            int iB = c0478q7.b() + aVarH.g;
            int iB2 = aVarH2.g - c0478q8.b();
            int i2 = iB2 - iB;
            b bVar = this.e;
            if (!bVar.j) {
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = this.d;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.d;
                if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2) {
                    int i3 = this.a;
                    if (i3 == 0) {
                        bVar.d(g(i2, i));
                    } else if (i3 == 1) {
                        bVar.d(Math.min(g(bVar.m, i), i2));
                    } else if (i3 == 2) {
                        E7 e7 = this.b;
                        E7 e8 = e7.J;
                        if (e8 != null) {
                            b bVar2 = (i == 0 ? e8.d : e8.e).e;
                            if (bVar2.j) {
                                bVar.d(g((int) ((bVar2.g * (i == 0 ? e7.o : e7.r)) + 0.5f), i));
                            }
                        }
                    } else if (i3 == 3) {
                        E7 e9 = this.b;
                        f fVar = e9.d;
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = fVar.d;
                        e eVar = e9.e;
                        if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour2 || fVar.a != 3 || eVar.d != constraintWidget$DimensionBehaviour2 || eVar.a != 3) {
                            if (i == 0) {
                                fVar = eVar;
                            }
                            b bVar3 = fVar.e;
                            if (bVar3.j) {
                                float f = e9.M;
                                bVar.d(i == 1 ? (int) ((bVar3.g / f) + 0.5f) : (int) ((f * bVar3.g) + 0.5f));
                            }
                        }
                    }
                }
            }
            if (bVar.j) {
                int i4 = bVar.g;
                a aVar = this.i;
                a aVar2 = this.h;
                if (i4 == i2) {
                    aVar2.d(iB);
                    aVar.d(iB2);
                    return;
                }
                E7 e10 = this.b;
                float f2 = i == 0 ? e10.T : e10.U;
                if (aVarH == aVarH2) {
                    iB = aVarH.g;
                    iB2 = aVarH2.g;
                    f2 = 0.5f;
                }
                aVar2.d((int) ((((iB2 - iB) - i4) * f2) + iB + 0.5f));
                aVar.d(aVar2.g + bVar.g);
            }
        }
    }
}
