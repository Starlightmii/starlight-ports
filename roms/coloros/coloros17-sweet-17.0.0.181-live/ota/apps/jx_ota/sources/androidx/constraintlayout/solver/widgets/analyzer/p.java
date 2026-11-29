package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;

/* JADX INFO: loaded from: classes.dex */
public abstract class p implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n.f f1176b;
    public l c;
    public ConstraintWidget$DimensionBehaviour d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f1177e = new g(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1178f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1179g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f f1180h = new f(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f f1181i = new f(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public WidgetRun$RunType f1182j = WidgetRun$RunType.NONE;

    public p(n.f fVar) {
        this.f1176b = fVar;
    }

    public static void b(f fVar, f fVar2, int i9) {
        fVar.f1165l.add(fVar2);
        fVar.f1159f = i9;
        fVar2.f1164k.add(fVar);
    }

    public static f h(n.d dVar) {
        n.d dVar2 = dVar.d;
        if (dVar2 == null) {
            return null;
        }
        int i9 = o.f1174a[dVar2.c.ordinal()];
        n.f fVar = dVar2.f11686b;
        if (i9 == 1) {
            return fVar.d.f1180h;
        }
        if (i9 == 2) {
            return fVar.d.f1181i;
        }
        if (i9 == 3) {
            return fVar.f11697e.f1180h;
        }
        if (i9 == 4) {
            return fVar.f11697e.f1172k;
        }
        if (i9 != 5) {
            return null;
        }
        return fVar.f11697e.f1181i;
    }

    public static f i(n.d dVar, int i9) {
        n.d dVar2 = dVar.d;
        if (dVar2 == null) {
            return null;
        }
        n.f fVar = dVar2.f11686b;
        p pVar = i9 == 0 ? fVar.d : fVar.f11697e;
        int i10 = o.f1174a[dVar2.c.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 5) {
                        return null;
                    }
                }
            }
            return pVar.f1181i;
        }
        return pVar.f1180h;
    }

    public final void c(f fVar, f fVar2, int i9, g gVar) {
        fVar.f1165l.add(fVar2);
        fVar.f1165l.add(this.f1177e);
        fVar.f1161h = i9;
        fVar.f1162i = gVar;
        fVar2.f1164k.add(fVar);
        gVar.f1164k.add(fVar);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i9, int i10) {
        int iMax;
        if (i10 == 0) {
            n.f fVar = this.f1176b;
            int i11 = fVar.f11708n;
            iMax = Math.max(fVar.f11707m, i9);
            if (i11 > 0) {
                iMax = Math.min(i11, i9);
            }
            if (iMax == i9) {
                return i9;
            }
        } else {
            n.f fVar2 = this.f1176b;
            int i12 = fVar2.f11711q;
            iMax = Math.max(fVar2.f11710p, i9);
            if (i12 > 0) {
                iMax = Math.min(i12, i9);
            }
            if (iMax == i9) {
                return i9;
            }
        }
        return iMax;
    }

    public long j() {
        g gVar = this.f1177e;
        if (gVar.f1163j) {
            return gVar.f1160g;
        }
        return 0L;
    }

    public abstract boolean k();

    public final void l(n.d dVar, n.d dVar2, int i9) {
        f fVarH = h(dVar);
        f fVarH2 = h(dVar2);
        if (fVarH.f1163j && fVarH2.f1163j) {
            int iC = dVar.c() + fVarH.f1160g;
            int iC2 = fVarH2.f1160g - dVar2.c();
            int i10 = iC2 - iC;
            g gVar = this.f1177e;
            if (!gVar.f1163j) {
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = this.d;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2) {
                    int i11 = this.f1175a;
                    if (i11 == 0) {
                        gVar.d(g(i10, i9));
                    } else if (i11 == 1) {
                        gVar.d(Math.min(g(gVar.f1166m, i9), i10));
                    } else if (i11 == 2) {
                        n.f fVar = this.f1176b;
                        n.f fVar2 = fVar.K;
                        if (fVar2 != null) {
                            g gVar2 = (i9 == 0 ? fVar2.d : fVar2.f11697e).f1177e;
                            if (gVar2.f1163j) {
                                gVar.d(g((int) ((gVar2.f1160g * (i9 == 0 ? fVar.f11709o : fVar.f11712r)) + 0.5f), i9));
                            }
                        }
                    } else if (i11 == 3) {
                        n.f fVar3 = this.f1176b;
                        p pVar = fVar3.d;
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = pVar.d;
                        n nVar = fVar3.f11697e;
                        if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour2 || pVar.f1175a != 3 || nVar.d != constraintWidget$DimensionBehaviour2 || nVar.f1175a != 3) {
                            if (i9 == 0) {
                                pVar = nVar;
                            }
                            g gVar3 = pVar.f1177e;
                            if (gVar3.f1163j) {
                                float f3 = fVar3.N;
                                gVar.d(i9 == 1 ? (int) ((gVar3.f1160g / f3) + 0.5f) : (int) ((f3 * gVar3.f1160g) + 0.5f));
                            }
                        }
                    }
                }
            }
            if (gVar.f1163j) {
                int i12 = gVar.f1160g;
                f fVar4 = this.f1181i;
                f fVar5 = this.f1180h;
                if (i12 == i10) {
                    fVar5.d(iC);
                    fVar4.d(iC2);
                    return;
                }
                n.f fVar6 = this.f1176b;
                float f10 = i9 == 0 ? fVar6.U : fVar6.V;
                if (fVarH == fVarH2) {
                    iC = fVarH.f1160g;
                    iC2 = fVarH2.f1160g;
                    f10 = 0.5f;
                }
                fVar5.d((int) ((((iC2 - iC) - i12) * f10) + iC + 0.5f));
                fVar4.d(fVar5.f1160g + gVar.f1160g);
            }
        }
    }
}
