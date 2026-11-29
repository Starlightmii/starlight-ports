package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;

/* JADX INFO: loaded from: classes.dex */
public final class n extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final f f1172k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public a f1173l;

    public n(n.f fVar) {
        super(fVar);
        f fVar2 = new f(this);
        this.f1172k = fVar2;
        this.f1173l = null;
        this.f1180h.f1158e = DependencyNode$Type.TOP;
        this.f1181i.f1158e = DependencyNode$Type.BOTTOM;
        fVar2.f1158e = DependencyNode$Type.BASELINE;
        this.f1178f = 1;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.d
    public final void a(d dVar) {
        float f3;
        float f10;
        float f11;
        int i9;
        if (m.f1171a[this.f1182j.ordinal()] == 3) {
            n.f fVar = this.f1176b;
            l(fVar.f11719z, fVar.B, 1);
            return;
        }
        g gVar = this.f1177e;
        if (gVar.c && !gVar.f1163j && this.d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
            n.f fVar2 = this.f1176b;
            int i10 = fVar2.f11705k;
            if (i10 == 2) {
                n.f fVar3 = fVar2.K;
                if (fVar3 != null) {
                    g gVar2 = fVar3.f11697e.f1177e;
                    if (gVar2.f1163j) {
                        gVar.d((int) ((gVar2.f1160g * fVar2.f11712r) + 0.5f));
                    }
                }
            } else if (i10 == 3) {
                g gVar3 = fVar2.d.f1177e;
                if (gVar3.f1163j) {
                    int i11 = fVar2.O;
                    if (i11 != -1) {
                        if (i11 == 0) {
                            f11 = gVar3.f1160g * fVar2.N;
                            i9 = (int) (f11 + 0.5f);
                        } else if (i11 != 1) {
                            i9 = 0;
                        } else {
                            f3 = gVar3.f1160g;
                            f10 = fVar2.N;
                        }
                        gVar.d(i9);
                    } else {
                        f3 = gVar3.f1160g;
                        f10 = fVar2.N;
                    }
                    f11 = f3 / f10;
                    i9 = (int) (f11 + 0.5f);
                    gVar.d(i9);
                }
            }
        }
        f fVar4 = this.f1180h;
        if (fVar4.c) {
            f fVar5 = this.f1181i;
            if (fVar5.c) {
                if (fVar4.f1163j && fVar5.f1163j && gVar.f1163j) {
                    return;
                }
                if (!gVar.f1163j && this.d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                    n.f fVar6 = this.f1176b;
                    if (fVar6.f11704j == 0 && !fVar6.s()) {
                        f fVar7 = (f) fVar4.f1165l.get(0);
                        f fVar8 = (f) fVar5.f1165l.get(0);
                        int i12 = fVar7.f1160g + fVar4.f1159f;
                        int i13 = fVar8.f1160g + fVar5.f1159f;
                        fVar4.d(i12);
                        fVar5.d(i13);
                        gVar.d(i13 - i12);
                        return;
                    }
                }
                if (!gVar.f1163j && this.d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && this.f1175a == 1 && fVar4.f1165l.size() > 0 && fVar5.f1165l.size() > 0) {
                    f fVar9 = (f) fVar4.f1165l.get(0);
                    int i14 = (((f) fVar5.f1165l.get(0)).f1160g + fVar5.f1159f) - (fVar9.f1160g + fVar4.f1159f);
                    int i15 = gVar.f1166m;
                    if (i14 < i15) {
                        gVar.d(i14);
                    } else {
                        gVar.d(i15);
                    }
                }
                if (gVar.f1163j && fVar4.f1165l.size() > 0 && fVar5.f1165l.size() > 0) {
                    f fVar10 = (f) fVar4.f1165l.get(0);
                    f fVar11 = (f) fVar5.f1165l.get(0);
                    int i16 = fVar10.f1160g;
                    int i17 = fVar4.f1159f + i16;
                    int i18 = fVar11.f1160g;
                    int i19 = fVar5.f1159f + i18;
                    float f12 = this.f1176b.V;
                    if (fVar10 == fVar11) {
                        f12 = 0.5f;
                    } else {
                        i16 = i17;
                        i18 = i19;
                    }
                    fVar4.d((int) ((((i18 - i16) - gVar.f1160g) * f12) + i16 + 0.5f));
                    fVar5.d(fVar4.f1160g + gVar.f1160g);
                }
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
            gVar.d(fVar5.j());
        }
        boolean z11 = gVar.f1163j;
        f fVar6 = this.f1181i;
        f fVar7 = this.f1180h;
        if (!z11) {
            n.f fVar8 = this.f1176b;
            this.d = fVar8.J[1];
            if (fVar8.f11717w) {
                this.f1173l = new a(this);
            }
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = this.d;
            if (constraintWidget$DimensionBehaviour != ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                if (constraintWidget$DimensionBehaviour == ConstraintWidget$DimensionBehaviour.MATCH_PARENT && (fVar4 = this.f1176b.K) != null && fVar4.J[1] == ConstraintWidget$DimensionBehaviour.FIXED) {
                    int iJ = (fVar4.j() - this.f1176b.f11719z.c()) - this.f1176b.B.c();
                    n nVar = fVar4.f11697e;
                    p.b(fVar7, nVar.f1180h, this.f1176b.f11719z.c());
                    p.b(fVar6, nVar.f1181i, -this.f1176b.B.c());
                    gVar.d(iJ);
                    return;
                }
                if (constraintWidget$DimensionBehaviour == ConstraintWidget$DimensionBehaviour.FIXED) {
                    gVar.d(this.f1176b.j());
                }
            }
        } else if (this.d == ConstraintWidget$DimensionBehaviour.MATCH_PARENT && (fVar2 = (fVar = this.f1176b).K) != null && fVar2.J[1] == ConstraintWidget$DimensionBehaviour.FIXED) {
            n nVar2 = fVar2.f11697e;
            p.b(fVar7, nVar2.f1180h, fVar.f11719z.c());
            p.b(fVar6, nVar2.f1181i, -this.f1176b.B.c());
            return;
        }
        boolean z12 = gVar.f1163j;
        f fVar9 = this.f1172k;
        if (z12) {
            n.f fVar10 = this.f1176b;
            if (fVar10.f11692a) {
                n.d[] dVarArr = fVar10.G;
                n.d dVar = dVarArr[2];
                n.d dVar2 = dVar.d;
                if (dVar2 != null && dVarArr[3].d != null) {
                    if (fVar10.s()) {
                        fVar7.f1159f = this.f1176b.G[2].c();
                        fVar6.f1159f = -this.f1176b.G[3].c();
                    } else {
                        f fVarH = p.h(this.f1176b.G[2]);
                        if (fVarH != null) {
                            p.b(fVar7, fVarH, this.f1176b.G[2].c());
                        }
                        f fVarH2 = p.h(this.f1176b.G[3]);
                        if (fVarH2 != null) {
                            p.b(fVar6, fVarH2, -this.f1176b.G[3].c());
                        }
                        fVar7.f1157b = true;
                        fVar6.f1157b = true;
                    }
                    n.f fVar11 = this.f1176b;
                    if (fVar11.f11717w) {
                        p.b(fVar9, fVar7, fVar11.R);
                        return;
                    }
                    return;
                }
                if (dVar2 != null) {
                    f fVarH3 = p.h(dVar);
                    if (fVarH3 != null) {
                        p.b(fVar7, fVarH3, this.f1176b.G[2].c());
                        p.b(fVar6, fVar7, gVar.f1160g);
                        n.f fVar12 = this.f1176b;
                        if (fVar12.f11717w) {
                            p.b(fVar9, fVar7, fVar12.R);
                            return;
                        }
                        return;
                    }
                    return;
                }
                n.d dVar3 = dVarArr[3];
                if (dVar3.d != null) {
                    f fVarH4 = p.h(dVar3);
                    if (fVarH4 != null) {
                        p.b(fVar6, fVarH4, -this.f1176b.G[3].c());
                        p.b(fVar7, fVar6, -gVar.f1160g);
                    }
                    n.f fVar13 = this.f1176b;
                    if (fVar13.f11717w) {
                        p.b(fVar9, fVar7, fVar13.R);
                        return;
                    }
                    return;
                }
                n.d dVar4 = dVarArr[4];
                if (dVar4.d != null) {
                    f fVarH5 = p.h(dVar4);
                    if (fVarH5 != null) {
                        p.b(fVar9, fVarH5, 0);
                        p.b(fVar7, fVar9, -this.f1176b.R);
                        p.b(fVar6, fVar7, gVar.f1160g);
                        return;
                    }
                    return;
                }
                if ((fVar10 instanceof n.l) || fVar10.K == null || fVar10.h(ConstraintAnchor$Type.CENTER).d != null) {
                    return;
                }
                n.f fVar14 = this.f1176b;
                p.b(fVar7, fVar14.K.f11697e.f1180h, fVar14.o());
                p.b(fVar6, fVar7, gVar.f1160g);
                n.f fVar15 = this.f1176b;
                if (fVar15.f11717w) {
                    p.b(fVar9, fVar7, fVar15.R);
                    return;
                }
                return;
            }
        }
        if (z12 || this.d != ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
            gVar.b(this);
        } else {
            n.f fVar16 = this.f1176b;
            int i9 = fVar16.f11705k;
            if (i9 == 2) {
                n.f fVar17 = fVar16.K;
                if (fVar17 != null) {
                    g gVar2 = fVar17.f11697e.f1177e;
                    gVar.f1165l.add(gVar2);
                    gVar2.f1164k.add(gVar);
                    gVar.f1157b = true;
                    gVar.f1164k.add(fVar7);
                    gVar.f1164k.add(fVar6);
                }
            } else if (i9 == 3 && !fVar16.s()) {
                n.f fVar18 = this.f1176b;
                if (fVar18.f11704j != 3) {
                    g gVar3 = fVar18.d.f1177e;
                    gVar.f1165l.add(gVar3);
                    gVar3.f1164k.add(gVar);
                    gVar.f1157b = true;
                    gVar.f1164k.add(fVar7);
                    gVar.f1164k.add(fVar6);
                }
            }
        }
        n.f fVar19 = this.f1176b;
        n.d[] dVarArr2 = fVar19.G;
        n.d dVar5 = dVarArr2[2];
        n.d dVar6 = dVar5.d;
        if (dVar6 != null && dVarArr2[3].d != null) {
            if (fVar19.s()) {
                fVar7.f1159f = this.f1176b.G[2].c();
                fVar6.f1159f = -this.f1176b.G[3].c();
            } else {
                f fVarH6 = p.h(this.f1176b.G[2]);
                f fVarH7 = p.h(this.f1176b.G[3]);
                fVarH6.b(this);
                fVarH7.b(this);
                this.f1182j = WidgetRun$RunType.CENTER;
            }
            if (this.f1176b.f11717w) {
                c(fVar9, fVar7, 1, this.f1173l);
            }
        } else if (dVar6 != null) {
            f fVarH8 = p.h(dVar5);
            if (fVarH8 != null) {
                p.b(fVar7, fVarH8, this.f1176b.G[2].c());
                c(fVar6, fVar7, 1, gVar);
                if (this.f1176b.f11717w) {
                    c(fVar9, fVar7, 1, this.f1173l);
                }
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = this.d;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3) {
                    n.f fVar20 = this.f1176b;
                    if (fVar20.N > 0.0f) {
                        k kVar = fVar20.d;
                        if (kVar.d == constraintWidget$DimensionBehaviour3) {
                            kVar.f1177e.f1164k.add(gVar);
                            gVar.f1165l.add(this.f1176b.d.f1177e);
                            gVar.f1156a = this;
                        }
                    }
                }
            }
        } else {
            n.d dVar7 = dVarArr2[3];
            if (dVar7.d != null) {
                f fVarH9 = p.h(dVar7);
                if (fVarH9 != null) {
                    p.b(fVar6, fVarH9, -this.f1176b.G[3].c());
                    c(fVar7, fVar6, -1, gVar);
                    if (this.f1176b.f11717w) {
                        c(fVar9, fVar7, 1, this.f1173l);
                    }
                }
            } else {
                n.d dVar8 = dVarArr2[4];
                if (dVar8.d != null) {
                    f fVarH10 = p.h(dVar8);
                    if (fVarH10 != null) {
                        p.b(fVar9, fVarH10, 0);
                        c(fVar7, fVar9, -1, this.f1173l);
                        c(fVar6, fVar7, 1, gVar);
                    }
                } else if (!(fVar19 instanceof n.l) && (fVar3 = fVar19.K) != null) {
                    p.b(fVar7, fVar3.f11697e.f1180h, fVar19.o());
                    c(fVar6, fVar7, 1, gVar);
                    if (this.f1176b.f11717w) {
                        c(fVar9, fVar7, 1, this.f1173l);
                    }
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = this.d;
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                        n.f fVar21 = this.f1176b;
                        if (fVar21.N > 0.0f) {
                            k kVar2 = fVar21.d;
                            if (kVar2.d == constraintWidget$DimensionBehaviour5) {
                                kVar2.f1177e.f1164k.add(gVar);
                                gVar.f1165l.add(this.f1176b.d.f1177e);
                                gVar.f1156a = this;
                            }
                        }
                    }
                }
            }
        }
        if (gVar.f1165l.size() == 0) {
            gVar.c = true;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.p
    public final void e() {
        f fVar = this.f1180h;
        if (fVar.f1163j) {
            this.f1176b.Q = fVar.f1160g;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.p
    public final void f() {
        this.c = null;
        this.f1180h.c();
        this.f1181i.c();
        this.f1172k.c();
        this.f1177e.c();
        this.f1179g = false;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.p
    public final boolean k() {
        return this.d != ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT || this.f1176b.f11705k == 0;
    }

    public final void m() {
        this.f1179g = false;
        f fVar = this.f1180h;
        fVar.c();
        fVar.f1163j = false;
        f fVar2 = this.f1181i;
        fVar2.c();
        fVar2.f1163j = false;
        f fVar3 = this.f1172k;
        fVar3.c();
        fVar3.f1163j = false;
        this.f1177e.f1163j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.f1176b.Y;
    }
}
