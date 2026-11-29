package n;

import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11731a;
    public d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d f11733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f11734f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d f11735g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11736h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11737i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11738j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f11739k;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f11745q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ i f11746r;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f11732b = null;
    public int c = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11740l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f11741m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f11742n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f11743o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f11744p = 0;

    public h(i iVar, int i9, d dVar, d dVar2, d dVar3, d dVar4, int i10) {
        this.f11746r = iVar;
        this.f11736h = 0;
        this.f11737i = 0;
        this.f11738j = 0;
        this.f11739k = 0;
        this.f11745q = 0;
        this.f11731a = i9;
        this.d = dVar;
        this.f11733e = dVar2;
        this.f11734f = dVar3;
        this.f11735g = dVar4;
        this.f11736h = iVar.m0;
        this.f11737i = iVar.f11747i0;
        this.f11738j = iVar.f11751n0;
        this.f11739k = iVar.f11748j0;
        this.f11745q = i10;
    }

    public final void a(f fVar) {
        int i9 = this.f11731a;
        i iVar = this.f11746r;
        if (i9 == 0) {
            int iF = iVar.F(fVar, this.f11745q);
            if (fVar.J[0] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                this.f11744p++;
                iF = 0;
            }
            this.f11740l = iF + (fVar.X != 8 ? iVar.F0 : 0) + this.f11740l;
            int iE = iVar.E(fVar, this.f11745q);
            if (this.f11732b == null || this.c < iE) {
                this.f11732b = fVar;
                this.c = iE;
                this.f11741m = iE;
            }
        } else {
            int iF2 = iVar.F(fVar, this.f11745q);
            int iE2 = iVar.E(fVar, this.f11745q);
            if (fVar.J[1] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                this.f11744p++;
                iE2 = 0;
            }
            this.f11741m = iE2 + (fVar.X != 8 ? iVar.G0 : 0) + this.f11741m;
            if (this.f11732b == null || this.c < iF2) {
                this.f11732b = fVar;
                this.c = iF2;
                this.f11740l = iF2;
            }
        }
        this.f11743o++;
    }

    public final void b(int i9, boolean z10, boolean z11) {
        i iVar;
        int i10;
        f fVar;
        char c;
        int i11;
        int i12;
        int i13;
        int i14 = this.f11743o;
        int i15 = 0;
        while (true) {
            iVar = this.f11746r;
            if (i15 >= i14 || (i13 = this.f11742n + i15) >= iVar.R0) {
                break;
            }
            f fVar2 = iVar.Q0[i13];
            if (fVar2 != null) {
                fVar2.u();
            }
            i15++;
        }
        if (i14 == 0 || this.f11732b == null) {
            return;
        }
        boolean z12 = z11 && i9 == 0;
        int i16 = -1;
        int i17 = -1;
        for (int i18 = 0; i18 < i14; i18++) {
            int i19 = this.f11742n + (z10 ? (i14 - 1) - i18 : i18);
            if (i19 >= iVar.R0) {
                break;
            }
            if (iVar.Q0[i19].X == 0) {
                if (i16 == -1) {
                    i16 = i18;
                }
                i17 = i18;
            }
        }
        if (this.f11731a != 0) {
            f fVar3 = this.f11732b;
            fVar3.Z = iVar.t0;
            int i20 = this.f11736h;
            if (i9 > 0) {
                i20 += iVar.F0;
            }
            d dVar = fVar3.f11718y;
            d dVar2 = fVar3.A;
            if (z10) {
                dVar2.a(this.f11734f, i20);
                if (z11) {
                    dVar.a(this.d, this.f11738j);
                }
                if (i9 > 0) {
                    this.f11734f.f11686b.f11718y.a(dVar2, 0);
                }
            } else {
                dVar.a(this.d, i20);
                if (z11) {
                    dVar2.a(this.f11734f, this.f11738j);
                }
                if (i9 > 0) {
                    this.d.f11686b.A.a(dVar, 0);
                }
            }
            int i21 = 0;
            f fVar4 = null;
            while (i21 < i14) {
                int i22 = this.f11742n + i21;
                if (i22 >= iVar.R0) {
                    return;
                }
                f fVar5 = iVar.Q0[i22];
                if (i21 == 0) {
                    fVar5.e(fVar5.f11719z, this.f11733e, this.f11737i);
                    int i23 = iVar.f11755u0;
                    float f3 = iVar.A0;
                    if (this.f11742n == 0) {
                        int i24 = iVar.w0;
                        i10 = -1;
                        if (i24 != -1) {
                            f3 = iVar.C0;
                        }
                        i23 = i24;
                        fVar5.f11693a0 = i23;
                        fVar5.V = f3;
                    } else {
                        i10 = -1;
                    }
                    if (z11 && (i24 = iVar.y0) != i10) {
                        f3 = iVar.E0;
                        i23 = i24;
                    }
                    fVar5.f11693a0 = i23;
                    fVar5.V = f3;
                }
                if (i21 == i14 - 1) {
                    fVar5.e(fVar5.B, this.f11735g, this.f11739k);
                }
                if (fVar4 != null) {
                    d dVar3 = fVar5.f11719z;
                    int i25 = iVar.G0;
                    d dVar4 = fVar4.B;
                    dVar3.a(dVar4, i25);
                    d dVar5 = fVar5.f11719z;
                    if (i21 == i16) {
                        int i26 = this.f11737i;
                        if (dVar5.f()) {
                            dVar5.f11688f = i26;
                        }
                    }
                    dVar4.a(dVar5, 0);
                    if (i21 == i17 + 1) {
                        int i27 = this.f11739k;
                        if (dVar4.f()) {
                            dVar4.f11688f = i27;
                        }
                    }
                }
                if (fVar5 != fVar3) {
                    if (z10) {
                        int i28 = iVar.H0;
                        if (i28 == 0) {
                            fVar5.A.a(dVar2, 0);
                        } else if (i28 == 1) {
                            fVar5.f11718y.a(dVar, 0);
                        } else if (i28 == 2) {
                            fVar5.f11718y.a(dVar, 0);
                            fVar5.A.a(dVar2, 0);
                        }
                    } else {
                        int i29 = iVar.H0;
                        if (i29 == 0) {
                            fVar5.f11718y.a(dVar, 0);
                        } else if (i29 == 1) {
                            fVar5.A.a(dVar2, 0);
                        } else if (i29 == 2) {
                            if (z12) {
                                fVar5.f11718y.a(this.d, this.f11736h);
                                fVar5.A.a(this.f11734f, this.f11738j);
                            } else {
                                fVar5.f11718y.a(dVar, 0);
                                fVar5.A.a(dVar2, 0);
                            }
                        }
                    }
                }
                i21++;
                fVar4 = fVar5;
            }
            return;
        }
        f fVar6 = this.f11732b;
        fVar6.f11693a0 = iVar.f11755u0;
        int i30 = this.f11737i;
        if (i9 > 0) {
            i30 += iVar.G0;
        }
        d dVar6 = this.f11733e;
        d dVar7 = fVar6.f11719z;
        dVar7.a(dVar6, i30);
        d dVar8 = fVar6.B;
        if (z11) {
            dVar8.a(this.f11735g, this.f11739k);
        }
        if (i9 > 0) {
            this.f11733e.f11686b.B.a(dVar7, 0);
        }
        if (iVar.I0 != 3 || fVar6.f11717w) {
            fVar = fVar6;
            break;
        }
        int i31 = 0;
        while (true) {
            if (i31 < i14) {
                int i32 = this.f11742n + (z10 ? (i14 - 1) - i31 : i31);
                if (i32 < iVar.R0) {
                    fVar = iVar.Q0[i32];
                    if (fVar.f11717w) {
                        break;
                    } else {
                        i31++;
                    }
                }
            }
            fVar = fVar6;
            break;
        }
        int i33 = 0;
        f fVar7 = null;
        while (i33 < i14) {
            int i34 = z10 ? (i14 - 1) - i33 : i33;
            int i35 = this.f11742n + i34;
            if (i35 >= iVar.R0) {
                return;
            }
            f fVar8 = iVar.Q0[i35];
            if (i33 == 0) {
                fVar8.e(fVar8.f11718y, this.d, this.f11736h);
            }
            if (i34 == 0) {
                int i36 = iVar.t0;
                float f10 = iVar.f11757z0;
                if (this.f11742n == 0) {
                    int i37 = iVar.v0;
                    i11 = -1;
                    if (i37 != -1) {
                        f10 = iVar.B0;
                    }
                    i12 = i37;
                    fVar8.Z = i12;
                    fVar8.U = f10;
                } else {
                    i11 = -1;
                }
                if (!z11 || (i37 = iVar.f11756x0) == i11) {
                    i12 = i36;
                } else {
                    f10 = iVar.D0;
                    i12 = i37;
                }
                fVar8.Z = i12;
                fVar8.U = f10;
            }
            if (i33 == i14 - 1) {
                fVar8.e(fVar8.A, this.f11734f, this.f11738j);
            }
            if (fVar7 != null) {
                d dVar9 = fVar8.f11718y;
                int i38 = iVar.F0;
                d dVar10 = fVar7.A;
                dVar9.a(dVar10, i38);
                d dVar11 = fVar8.f11718y;
                if (i33 == i16) {
                    int i39 = this.f11736h;
                    if (dVar11.f()) {
                        dVar11.f11688f = i39;
                    }
                }
                dVar10.a(dVar11, 0);
                if (i33 == i17 + 1) {
                    int i40 = this.f11738j;
                    if (dVar10.f()) {
                        dVar10.f11688f = i40;
                    }
                }
            }
            if (fVar8 != fVar6) {
                int i41 = iVar.I0;
                c = 3;
                if (i41 == 3 && fVar.f11717w && fVar8 != fVar && fVar8.f11717w) {
                    fVar8.C.a(fVar.C, 0);
                } else if (i41 == 0) {
                    fVar8.f11719z.a(dVar7, 0);
                } else if (i41 == 1) {
                    fVar8.B.a(dVar8, 0);
                } else if (z12) {
                    fVar8.f11719z.a(this.f11733e, this.f11737i);
                    fVar8.B.a(this.f11735g, this.f11739k);
                } else {
                    fVar8.f11719z.a(dVar7, 0);
                    fVar8.B.a(dVar8, 0);
                }
            } else {
                c = 3;
            }
            i33++;
            fVar7 = fVar8;
        }
    }

    public final int c() {
        return this.f11731a == 1 ? this.f11741m - this.f11746r.G0 : this.f11741m;
    }

    public final int d() {
        return this.f11731a == 0 ? this.f11740l - this.f11746r.F0 : this.f11740l;
    }

    public final void e(int i9) {
        int i10 = this.f11744p;
        if (i10 == 0) {
            return;
        }
        int i11 = this.f11743o;
        int i12 = i9 / i10;
        for (int i13 = 0; i13 < i11; i13++) {
            int i14 = this.f11742n;
            int i15 = i14 + i13;
            i iVar = this.f11746r;
            if (i15 >= iVar.R0) {
                break;
            }
            f fVar = iVar.Q0[i14 + i13];
            if (this.f11731a == 0) {
                if (fVar != null) {
                    ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = fVar.J;
                    if (constraintWidget$DimensionBehaviourArr[0] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && fVar.f11704j == 0) {
                        iVar.G(fVar, ConstraintWidget$DimensionBehaviour.FIXED, i12, constraintWidget$DimensionBehaviourArr[1], fVar.j());
                    }
                }
            } else if (fVar != null) {
                ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr2 = fVar.J;
                if (constraintWidget$DimensionBehaviourArr2[1] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && fVar.f11705k == 0) {
                    iVar.G(fVar, constraintWidget$DimensionBehaviourArr2[0], fVar.m(), ConstraintWidget$DimensionBehaviour.FIXED, i12);
                }
            }
        }
        this.f11740l = 0;
        this.f11741m = 0;
        this.f11732b = null;
        this.c = 0;
        int i16 = this.f11743o;
        for (int i17 = 0; i17 < i16; i17++) {
            int i18 = this.f11742n + i17;
            i iVar2 = this.f11746r;
            if (i18 >= iVar2.R0) {
                return;
            }
            f fVar2 = iVar2.Q0[i18];
            if (this.f11731a == 0) {
                int iM = fVar2.m();
                int i19 = iVar2.F0;
                if (fVar2.X == 8) {
                    i19 = 0;
                }
                this.f11740l = iM + i19 + this.f11740l;
                int iE = iVar2.E(fVar2, this.f11745q);
                if (this.f11732b == null || this.c < iE) {
                    this.f11732b = fVar2;
                    this.c = iE;
                    this.f11741m = iE;
                }
            } else {
                int iF = iVar2.F(fVar2, this.f11745q);
                int iE2 = iVar2.E(fVar2, this.f11745q);
                int i20 = iVar2.G0;
                if (fVar2.X == 8) {
                    i20 = 0;
                }
                this.f11741m = iE2 + i20 + this.f11741m;
                if (this.f11732b == null || this.c < iF) {
                    this.f11732b = fVar2;
                    this.c = iF;
                    this.f11740l = iF;
                }
            }
        }
    }

    public final void f(int i9, d dVar, d dVar2, d dVar3, d dVar4, int i10, int i11, int i12, int i13, int i14) {
        this.f11731a = i9;
        this.d = dVar;
        this.f11733e = dVar2;
        this.f11734f = dVar3;
        this.f11735g = dVar4;
        this.f11736h = i10;
        this.f11737i = i11;
        this.f11738j = i12;
        this.f11739k = i13;
        this.f11745q = i14;
    }
}
