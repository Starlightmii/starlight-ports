package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class k extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f1168k = new int[2];

    public k(n.f fVar) {
        super(fVar);
        this.f1180h.f1158e = DependencyNode$Type.LEFT;
        this.f1181i.f1158e = DependencyNode$Type.RIGHT;
        this.f1178f = 0;
    }

    public static void m(int[] iArr, int i9, int i10, int i11, int i12, float f3, int i13) {
        int i14 = i10 - i9;
        int i15 = i12 - i11;
        if (i13 != -1) {
            if (i13 == 0) {
                iArr[0] = (int) ((i15 * f3) + 0.5f);
                iArr[1] = i15;
                return;
            } else {
                if (i13 != 1) {
                    return;
                }
                iArr[0] = i14;
                iArr[1] = (int) ((i14 * f3) + 0.5f);
                return;
            }
        }
        int i16 = (int) ((i15 * f3) + 0.5f);
        int i17 = (int) ((i14 / f3) + 0.5f);
        if (i16 <= i14) {
            iArr[0] = i16;
            iArr[1] = i15;
        } else if (i17 <= i15) {
            iArr[0] = i14;
            iArr[1] = i17;
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x026c  */
    /* JADX WARN: Code duplicated, block: B:120:0x027b  */
    @Override // androidx.constraintlayout.solver.widgets.analyzer.d
    public final void a(d dVar) {
        int iG;
        int i9;
        int iG2;
        float f3;
        float f10;
        float f11;
        int i10;
        if (j.f1167a[this.f1182j.ordinal()] == 3) {
            n.f fVar = this.f1176b;
            l(fVar.f11718y, fVar.A, 0);
            return;
        }
        g gVar = this.f1177e;
        boolean z10 = gVar.f1163j;
        f fVar2 = this.f1180h;
        f fVar3 = this.f1181i;
        if (!z10 && this.d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
            n.f fVar4 = this.f1176b;
            int i11 = fVar4.f11704j;
            if (i11 == 2) {
                n.f fVar5 = fVar4.K;
                if (fVar5 != null) {
                    g gVar2 = fVar5.d.f1177e;
                    if (gVar2.f1163j) {
                        gVar.d((int) ((gVar2.f1160g * fVar4.f11709o) + 0.5f));
                    }
                }
            } else if (i11 == 3) {
                int i12 = fVar4.f11705k;
                if (i12 == 0 || i12 == 3) {
                    n nVar = fVar4.f11697e;
                    f fVar6 = nVar.f1180h;
                    f fVar7 = nVar.f1181i;
                    boolean z11 = fVar4.f11718y.d != null;
                    boolean z12 = fVar4.f11719z.d != null;
                    boolean z13 = fVar4.A.d != null;
                    boolean z14 = fVar4.B.d != null;
                    int i13 = fVar4.O;
                    if (z11 && z12 && z13 && z14) {
                        float f12 = fVar4.N;
                        boolean z15 = fVar6.f1163j;
                        int[] iArr = f1168k;
                        if (z15 && fVar7.f1163j) {
                            if (fVar2.c && fVar3.c) {
                                m(iArr, ((f) fVar2.f1165l.get(0)).f1160g + fVar2.f1159f, ((f) fVar3.f1165l.get(0)).f1160g - fVar3.f1159f, fVar6.f1160g + fVar6.f1159f, fVar7.f1160g - fVar7.f1159f, f12, i13);
                                gVar.d(iArr[0]);
                                this.f1176b.f11697e.f1177e.d(iArr[1]);
                                return;
                            }
                            return;
                        }
                        boolean z16 = fVar2.f1163j;
                        ArrayList arrayList = fVar6.f1165l;
                        if (z16 && fVar3.f1163j) {
                            if (!fVar6.c || !fVar7.c) {
                                return;
                            }
                            m(iArr, fVar2.f1160g + fVar2.f1159f, fVar3.f1160g - fVar3.f1159f, ((f) arrayList.get(0)).f1160g + fVar6.f1159f, ((f) fVar7.f1165l.get(0)).f1160g - fVar7.f1159f, f12, i13);
                            gVar.d(iArr[0]);
                            this.f1176b.f11697e.f1177e.d(iArr[1]);
                        }
                        if (!fVar2.c || !fVar3.c || !fVar6.c || !fVar7.c) {
                            return;
                        }
                        m(iArr, ((f) fVar2.f1165l.get(0)).f1160g + fVar2.f1159f, ((f) fVar3.f1165l.get(0)).f1160g - fVar3.f1159f, ((f) arrayList.get(0)).f1160g + fVar6.f1159f, ((f) fVar7.f1165l.get(0)).f1160g - fVar7.f1159f, f12, i13);
                        gVar.d(iArr[0]);
                        this.f1176b.f11697e.f1177e.d(iArr[1]);
                    } else if (z11 && z13) {
                        if (!fVar2.c || !fVar3.c) {
                            return;
                        }
                        float f13 = fVar4.N;
                        int i14 = ((f) fVar2.f1165l.get(0)).f1160g + fVar2.f1159f;
                        int i15 = ((f) fVar3.f1165l.get(0)).f1160g - fVar3.f1159f;
                        if (i13 == -1 || i13 == 0) {
                            int iG3 = g(i15 - i14, 0);
                            int i16 = (int) ((iG3 * f13) + 0.5f);
                            int iG4 = g(i16, 1);
                            if (i16 != iG4) {
                                iG3 = (int) ((iG4 / f13) + 0.5f);
                            }
                            gVar.d(iG3);
                            this.f1176b.f11697e.f1177e.d(iG4);
                        } else if (i13 == 1) {
                            int iG5 = g(i15 - i14, 0);
                            int i17 = (int) ((iG5 / f13) + 0.5f);
                            int iG6 = g(i17, 1);
                            if (i17 != iG6) {
                                iG5 = (int) ((iG6 * f13) + 0.5f);
                            }
                            gVar.d(iG5);
                            this.f1176b.f11697e.f1177e.d(iG6);
                        }
                    } else if (z12 && z14) {
                        if (!fVar6.c || !fVar7.c) {
                            return;
                        }
                        float f14 = fVar4.N;
                        int i18 = ((f) fVar6.f1165l.get(0)).f1160g + fVar6.f1159f;
                        int i19 = ((f) fVar7.f1165l.get(0)).f1160g - fVar7.f1159f;
                        if (i13 == -1) {
                            iG = g(i19 - i18, 1);
                            i9 = (int) ((iG / f14) + 0.5f);
                            iG2 = g(i9, 0);
                            if (i9 != iG2) {
                                iG = (int) ((iG2 * f14) + 0.5f);
                            }
                            gVar.d(iG2);
                            this.f1176b.f11697e.f1177e.d(iG);
                        } else if (i13 == 0) {
                            int iG7 = g(i19 - i18, 1);
                            int i20 = (int) ((iG7 * f14) + 0.5f);
                            int iG8 = g(i20, 0);
                            if (i20 != iG8) {
                                iG7 = (int) ((iG8 / f14) + 0.5f);
                            }
                            gVar.d(iG8);
                            this.f1176b.f11697e.f1177e.d(iG7);
                        } else if (i13 == 1) {
                            iG = g(i19 - i18, 1);
                            i9 = (int) ((iG / f14) + 0.5f);
                            iG2 = g(i9, 0);
                            if (i9 != iG2) {
                                iG = (int) ((iG2 * f14) + 0.5f);
                            }
                            gVar.d(iG2);
                            this.f1176b.f11697e.f1177e.d(iG);
                        }
                    }
                } else {
                    int i21 = fVar4.O;
                    if (i21 != -1) {
                        if (i21 == 0) {
                            f11 = fVar4.f11697e.f1177e.f1160g / fVar4.N;
                            i10 = (int) (f11 + 0.5f);
                        } else if (i21 != 1) {
                            i10 = 0;
                        } else {
                            f3 = fVar4.f11697e.f1177e.f1160g;
                            f10 = fVar4.N;
                        }
                        gVar.d(i10);
                    } else {
                        f3 = fVar4.f11697e.f1177e.f1160g;
                        f10 = fVar4.N;
                    }
                    f11 = f3 * f10;
                    i10 = (int) (f11 + 0.5f);
                    gVar.d(i10);
                }
            }
        }
        if (fVar2.c && fVar3.c) {
            if (fVar2.f1163j && fVar3.f1163j && gVar.f1163j) {
                return;
            }
            if (!gVar.f1163j && this.d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                n.f fVar8 = this.f1176b;
                if (fVar8.f11704j == 0 && !fVar8.r()) {
                    f fVar9 = (f) fVar2.f1165l.get(0);
                    f fVar10 = (f) fVar3.f1165l.get(0);
                    int i22 = fVar9.f1160g + fVar2.f1159f;
                    int i23 = fVar10.f1160g + fVar3.f1159f;
                    fVar2.d(i22);
                    fVar3.d(i23);
                    gVar.d(i23 - i22);
                    return;
                }
            }
            if (!gVar.f1163j && this.d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && this.f1175a == 1 && fVar2.f1165l.size() > 0 && fVar3.f1165l.size() > 0) {
                int iMin = Math.min((((f) fVar3.f1165l.get(0)).f1160g + fVar3.f1159f) - (((f) fVar2.f1165l.get(0)).f1160g + fVar2.f1159f), gVar.f1166m);
                n.f fVar11 = this.f1176b;
                int i24 = fVar11.f11708n;
                int iMax = Math.max(fVar11.f11707m, iMin);
                if (i24 > 0) {
                    iMax = Math.min(i24, iMax);
                }
                gVar.d(iMax);
            }
            if (gVar.f1163j) {
                f fVar12 = (f) fVar2.f1165l.get(0);
                f fVar13 = (f) fVar3.f1165l.get(0);
                int i25 = fVar12.f1160g;
                int i26 = fVar2.f1159f + i25;
                int i27 = fVar13.f1160g;
                int i28 = fVar3.f1159f + i27;
                float f15 = this.f1176b.U;
                if (fVar12 == fVar13) {
                    f15 = 0.5f;
                } else {
                    i25 = i26;
                    i27 = i28;
                }
                fVar2.d((int) ((((i27 - i25) - gVar.f1160g) * f15) + i25 + 0.5f));
                fVar3.d(fVar2.f1160g + gVar.f1160g);
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.p
    public final void d() {
        n.f fVar;
        n.f fVar2;
        n.f fVar3;
        n.f fVar4;
        n.f fVar5 = this.f1176b;
        boolean z10 = fVar5.f11692a;
        g gVar = this.f1177e;
        if (z10) {
            gVar.d(fVar5.m());
        }
        boolean z11 = gVar.f1163j;
        f fVar6 = this.f1181i;
        f fVar7 = this.f1180h;
        if (z11) {
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = this.d;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
            if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2 && (((fVar2 = (fVar = this.f1176b).K) != null && fVar2.J[0] == ConstraintWidget$DimensionBehaviour.FIXED) || fVar2.J[0] == constraintWidget$DimensionBehaviour2)) {
                p.b(fVar7, fVar2.d.f1180h, fVar.f11718y.c());
                p.b(fVar6, fVar2.d.f1181i, -this.f1176b.A.c());
                return;
            }
        } else {
            n.f fVar8 = this.f1176b;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = fVar8.J[0];
            this.d = constraintWidget$DimensionBehaviour3;
            if (constraintWidget$DimensionBehaviour3 != ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
                if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour4 && (((fVar4 = fVar8.K) != null && fVar4.J[0] == ConstraintWidget$DimensionBehaviour.FIXED) || fVar4.J[0] == constraintWidget$DimensionBehaviour4)) {
                    int iM = (fVar4.m() - this.f1176b.f11718y.c()) - this.f1176b.A.c();
                    k kVar = fVar4.d;
                    p.b(fVar7, kVar.f1180h, this.f1176b.f11718y.c());
                    p.b(fVar6, kVar.f1181i, -this.f1176b.A.c());
                    gVar.d(iM);
                    return;
                }
                if (constraintWidget$DimensionBehaviour3 == ConstraintWidget$DimensionBehaviour.FIXED) {
                    gVar.d(fVar8.m());
                }
            }
        }
        if (gVar.f1163j) {
            n.f fVar9 = this.f1176b;
            if (fVar9.f11692a) {
                n.d[] dVarArr = fVar9.G;
                n.d dVar = dVarArr[0];
                n.d dVar2 = dVar.d;
                if (dVar2 != null && dVarArr[1].d != null) {
                    if (fVar9.r()) {
                        fVar7.f1159f = this.f1176b.G[0].c();
                        fVar6.f1159f = -this.f1176b.G[1].c();
                        return;
                    }
                    f fVarH = p.h(this.f1176b.G[0]);
                    if (fVarH != null) {
                        p.b(fVar7, fVarH, this.f1176b.G[0].c());
                    }
                    f fVarH2 = p.h(this.f1176b.G[1]);
                    if (fVarH2 != null) {
                        p.b(fVar6, fVarH2, -this.f1176b.G[1].c());
                    }
                    fVar7.f1157b = true;
                    fVar6.f1157b = true;
                    return;
                }
                if (dVar2 != null) {
                    f fVarH3 = p.h(dVar);
                    if (fVarH3 != null) {
                        p.b(fVar7, fVarH3, this.f1176b.G[0].c());
                        p.b(fVar6, fVar7, gVar.f1160g);
                        return;
                    }
                    return;
                }
                n.d dVar3 = dVarArr[1];
                if (dVar3.d != null) {
                    f fVarH4 = p.h(dVar3);
                    if (fVarH4 != null) {
                        p.b(fVar6, fVarH4, -this.f1176b.G[1].c());
                        p.b(fVar7, fVar6, -gVar.f1160g);
                        return;
                    }
                    return;
                }
                if ((fVar9 instanceof n.l) || fVar9.K == null || fVar9.h(ConstraintAnchor$Type.CENTER).d != null) {
                    return;
                }
                n.f fVar10 = this.f1176b;
                p.b(fVar7, fVar10.K.d.f1180h, fVar10.n());
                p.b(fVar6, fVar7, gVar.f1160g);
                return;
            }
        }
        if (this.d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
            n.f fVar11 = this.f1176b;
            int i9 = fVar11.f11704j;
            if (i9 == 2) {
                n.f fVar12 = fVar11.K;
                if (fVar12 != null) {
                    g gVar2 = fVar12.f11697e.f1177e;
                    gVar.f1165l.add(gVar2);
                    gVar2.f1164k.add(gVar);
                    gVar.f1157b = true;
                    gVar.f1164k.add(fVar7);
                    gVar.f1164k.add(fVar6);
                }
            } else if (i9 == 3) {
                if (fVar11.f11705k == 3) {
                    fVar7.f1156a = this;
                    fVar6.f1156a = this;
                    n nVar = fVar11.f11697e;
                    nVar.f1180h.f1156a = this;
                    nVar.f1181i.f1156a = this;
                    gVar.f1156a = this;
                    if (fVar11.s()) {
                        gVar.f1165l.add(this.f1176b.f11697e.f1177e);
                        this.f1176b.f11697e.f1177e.f1164k.add(gVar);
                        n nVar2 = this.f1176b.f11697e;
                        nVar2.f1177e.f1156a = this;
                        gVar.f1165l.add(nVar2.f1180h);
                        gVar.f1165l.add(this.f1176b.f11697e.f1181i);
                        this.f1176b.f11697e.f1180h.f1164k.add(gVar);
                        this.f1176b.f11697e.f1181i.f1164k.add(gVar);
                    } else if (this.f1176b.r()) {
                        this.f1176b.f11697e.f1177e.f1165l.add(gVar);
                        gVar.f1164k.add(this.f1176b.f11697e.f1177e);
                    } else {
                        this.f1176b.f11697e.f1177e.f1165l.add(gVar);
                    }
                } else {
                    g gVar3 = fVar11.f11697e.f1177e;
                    gVar.f1165l.add(gVar3);
                    gVar3.f1164k.add(gVar);
                    this.f1176b.f11697e.f1180h.f1164k.add(gVar);
                    this.f1176b.f11697e.f1181i.f1164k.add(gVar);
                    gVar.f1157b = true;
                    gVar.f1164k.add(fVar7);
                    gVar.f1164k.add(fVar6);
                    fVar7.f1165l.add(gVar);
                    fVar6.f1165l.add(gVar);
                }
            }
        }
        n.f fVar13 = this.f1176b;
        n.d[] dVarArr2 = fVar13.G;
        n.d dVar4 = dVarArr2[0];
        n.d dVar5 = dVar4.d;
        if (dVar5 != null && dVarArr2[1].d != null) {
            if (fVar13.r()) {
                fVar7.f1159f = this.f1176b.G[0].c();
                fVar6.f1159f = -this.f1176b.G[1].c();
                return;
            }
            f fVarH5 = p.h(this.f1176b.G[0]);
            f fVarH6 = p.h(this.f1176b.G[1]);
            fVarH5.b(this);
            fVarH6.b(this);
            this.f1182j = WidgetRun$RunType.CENTER;
            return;
        }
        if (dVar5 != null) {
            f fVarH7 = p.h(dVar4);
            if (fVarH7 != null) {
                p.b(fVar7, fVarH7, this.f1176b.G[0].c());
                c(fVar6, fVar7, 1, gVar);
                return;
            }
            return;
        }
        n.d dVar6 = dVarArr2[1];
        if (dVar6.d != null) {
            f fVarH8 = p.h(dVar6);
            if (fVarH8 != null) {
                p.b(fVar6, fVarH8, -this.f1176b.G[1].c());
                c(fVar7, fVar6, -1, gVar);
                return;
            }
            return;
        }
        if ((fVar13 instanceof n.l) || (fVar3 = fVar13.K) == null) {
            return;
        }
        p.b(fVar7, fVar3.d.f1180h, fVar13.n());
        c(fVar6, fVar7, 1, gVar);
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.p
    public final void e() {
        f fVar = this.f1180h;
        if (fVar.f1163j) {
            this.f1176b.P = fVar.f1160g;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.p
    public final void f() {
        this.c = null;
        this.f1180h.c();
        this.f1181i.c();
        this.f1177e.c();
        this.f1179g = false;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.p
    public final boolean k() {
        return this.d != ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT || this.f1176b.f11704j == 0;
    }

    public final void n() {
        this.f1179g = false;
        f fVar = this.f1180h;
        fVar.c();
        fVar.f1163j = false;
        f fVar2 = this.f1181i;
        fVar2.c();
        fVar2.f1163j = false;
        this.f1177e.f1163j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.f1176b.Y;
    }
}
