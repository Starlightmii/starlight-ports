package p;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8070a;
    public c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f8073e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f8074f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f8075g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8076h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8077i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8078k;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f8084q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ h f8085r;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f8071b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8072c = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f8079l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f8080m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f8081n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f8082o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f8083p = 0;

    public g(h hVar, int i7, c cVar, c cVar2, c cVar3, c cVar4, int i10) {
        this.f8085r = hVar;
        this.f8070a = i7;
        this.d = cVar;
        this.f8073e = cVar2;
        this.f8074f = cVar3;
        this.f8075g = cVar4;
        this.f8076h = hVar.A0;
        this.f8077i = hVar.f8100w0;
        this.j = hVar.B0;
        this.f8078k = hVar.f8101x0;
        this.f8084q = i10;
    }

    public final void a(e eVar) {
        int i7 = this.f8070a;
        d dVar = d.f8019c;
        h hVar = this.f8085r;
        if (i7 == 0) {
            int iY = hVar.Y(eVar, this.f8084q);
            if (eVar.U[0] == dVar) {
                this.f8083p++;
                iY = 0;
            }
            this.f8079l = iY + (eVar.f8036i0 != 8 ? hVar.T0 : 0) + this.f8079l;
            int iX = hVar.X(eVar, this.f8084q);
            if (this.f8071b == null || this.f8072c < iX) {
                this.f8071b = eVar;
                this.f8072c = iX;
                this.f8080m = iX;
            }
        } else {
            int iY2 = hVar.Y(eVar, this.f8084q);
            int iX2 = hVar.X(eVar, this.f8084q);
            if (eVar.U[1] == dVar) {
                this.f8083p++;
                iX2 = 0;
            }
            this.f8080m = iX2 + (eVar.f8036i0 != 8 ? hVar.U0 : 0) + this.f8080m;
            if (this.f8071b == null || this.f8072c < iY2) {
                this.f8071b = eVar;
                this.f8072c = iY2;
                this.f8079l = iY2;
            }
        }
        this.f8082o++;
    }

    public final void b(int i7, boolean z10, boolean z11) {
        h hVar;
        int i10;
        e eVar;
        boolean z12;
        char c5;
        float f2;
        float f10;
        int i11;
        float f11;
        float f12;
        int i12;
        int i13 = this.f8082o;
        int i14 = 0;
        while (true) {
            hVar = this.f8085r;
            if (i14 >= i13 || (i12 = this.f8081n + i14) >= hVar.f8090f1) {
                break;
            }
            e eVar2 = hVar.f8089e1[i12];
            if (eVar2 != null) {
                eVar2.E();
            }
            i14++;
        }
        if (i13 == 0 || this.f8071b == null) {
            return;
        }
        boolean z13 = z11 && i7 == 0;
        int i15 = -1;
        int i16 = -1;
        for (int i17 = 0; i17 < i13; i17++) {
            int i18 = this.f8081n + (z10 ? (i13 - 1) - i17 : i17);
            if (i18 >= hVar.f8090f1) {
                break;
            }
            e eVar3 = hVar.f8089e1[i18];
            if (eVar3 != null && eVar3.f8036i0 == 0) {
                if (i15 == -1) {
                    i15 = i17;
                }
                i16 = i17;
            }
        }
        if (this.f8070a != 0) {
            boolean z14 = z13;
            e eVar4 = this.f8071b;
            eVar4.f8041l0 = hVar.H0;
            int i19 = this.f8076h;
            if (i7 > 0) {
                i19 += hVar.T0;
            }
            c cVar = eVar4.J;
            c cVar2 = eVar4.L;
            if (z10) {
                cVar2.a(this.f8074f, i19);
                if (z11) {
                    cVar.a(this.d, this.j);
                }
                if (i7 > 0) {
                    this.f8074f.d.J.a(cVar2, 0);
                }
            } else {
                cVar.a(this.d, i19);
                if (z11) {
                    cVar2.a(this.f8074f, this.j);
                }
                if (i7 > 0) {
                    this.d.d.L.a(cVar, 0);
                }
            }
            e eVar5 = null;
            for (int i20 = 0; i20 < i13; i20++) {
                int i21 = this.f8081n + i20;
                if (i21 >= hVar.f8090f1) {
                    return;
                }
                e eVar6 = hVar.f8089e1[i21];
                if (eVar6 != null) {
                    c cVar3 = eVar6.K;
                    if (i20 == 0) {
                        eVar6.f(cVar3, this.f8073e, this.f8077i);
                        int i22 = hVar.I0;
                        float f13 = hVar.O0;
                        if (this.f8081n == 0) {
                            int i23 = hVar.K0;
                            i10 = -1;
                            if (i23 != -1) {
                                f13 = hVar.Q0;
                            }
                            i22 = i23;
                            eVar6.f8043m0 = i22;
                            eVar6.f8032g0 = f13;
                        } else {
                            i10 = -1;
                        }
                        if (z11 && (i23 = hVar.M0) != i10) {
                            f13 = hVar.S0;
                            i22 = i23;
                        }
                        eVar6.f8043m0 = i22;
                        eVar6.f8032g0 = f13;
                    }
                    if (i20 == i13 - 1) {
                        eVar6.f(eVar6.M, this.f8075g, this.f8078k);
                    }
                    if (eVar5 != null) {
                        int i24 = hVar.U0;
                        c cVar4 = eVar5.M;
                        cVar3.a(cVar4, i24);
                        if (i20 == i15) {
                            int i25 = this.f8077i;
                            if (cVar3.h()) {
                                cVar3.f8015h = i25;
                            }
                        }
                        cVar4.a(cVar3, 0);
                        if (i20 == i16 + 1) {
                            int i26 = this.f8078k;
                            if (cVar4.h()) {
                                cVar4.f8015h = i26;
                            }
                        }
                    }
                    if (eVar6 != eVar4) {
                        c cVar5 = eVar6.L;
                        c cVar6 = eVar6.J;
                        if (z10) {
                            int i27 = hVar.V0;
                            if (i27 == 0) {
                                cVar5.a(cVar2, 0);
                            } else if (i27 == 1) {
                                cVar6.a(cVar, 0);
                            } else if (i27 == 2) {
                                cVar6.a(cVar, 0);
                                cVar5.a(cVar2, 0);
                            }
                        } else {
                            int i28 = hVar.V0;
                            if (i28 == 0) {
                                cVar6.a(cVar, 0);
                            } else if (i28 == 1) {
                                cVar5.a(cVar2, 0);
                            } else if (i28 == 2) {
                                if (z14) {
                                    cVar6.a(this.d, this.f8076h);
                                    cVar5.a(this.f8074f, this.j);
                                } else {
                                    cVar6.a(cVar, 0);
                                    cVar5.a(cVar2, 0);
                                }
                            }
                        }
                    }
                    eVar5 = eVar6;
                }
            }
            return;
        }
        e eVar7 = this.f8071b;
        eVar7.f8043m0 = hVar.I0;
        int i29 = this.f8077i;
        if (i7 > 0) {
            i29 += hVar.U0;
        }
        c cVar7 = this.f8073e;
        c cVar8 = eVar7.K;
        cVar8.a(cVar7, i29);
        c cVar9 = eVar7.M;
        if (z11) {
            cVar9.a(this.f8075g, this.f8078k);
        }
        if (i7 > 0) {
            this.f8073e.d.M.a(cVar8, 0);
        }
        if (hVar.W0 != 3 || eVar7.E) {
            eVar = eVar7;
            break;
        }
        int i30 = 0;
        while (true) {
            if (i30 < i13) {
                int i31 = this.f8081n + (z10 ? (i13 - 1) - i30 : i30);
                if (i31 < hVar.f8090f1) {
                    eVar = hVar.f8089e1[i31];
                    if (eVar.E) {
                        break;
                    } else {
                        i30++;
                    }
                }
            }
            eVar = eVar7;
            break;
        }
        int i32 = 0;
        e eVar8 = null;
        while (i32 < i13) {
            int i33 = z10 ? (i13 - 1) - i32 : i32;
            int i34 = this.f8081n + i33;
            if (i34 >= hVar.f8090f1) {
                return;
            }
            e eVar9 = hVar.f8089e1[i34];
            if (eVar9 == null) {
                z12 = z13;
                c5 = 3;
            } else {
                c cVar10 = eVar9.J;
                if (i32 == 0) {
                    eVar9.f(cVar10, this.d, this.f8076h);
                }
                if (i33 == 0) {
                    int i35 = hVar.H0;
                    if (z10) {
                        f2 = 1.0f;
                        f10 = 1.0f - hVar.N0;
                    } else {
                        f2 = 1.0f;
                        f10 = hVar.N0;
                    }
                    if (this.f8081n == 0) {
                        i11 = hVar.J0;
                        z12 = z13;
                        if (i11 != -1) {
                            if (z10) {
                                f12 = hVar.P0;
                                f10 = f2 - f12;
                            } else {
                                f11 = hVar.P0;
                                f10 = f11;
                            }
                        }
                        eVar9.f8041l0 = i11;
                        eVar9.f8030f0 = f10;
                    } else {
                        z12 = z13;
                    }
                    if (!z11 || (i11 = hVar.L0) == -1) {
                        i11 = i35;
                    } else if (z10) {
                        f12 = hVar.R0;
                        f10 = f2 - f12;
                    } else {
                        f11 = hVar.R0;
                        f10 = f11;
                    }
                    eVar9.f8041l0 = i11;
                    eVar9.f8030f0 = f10;
                } else {
                    z12 = z13;
                }
                if (i32 == i13 - 1) {
                    eVar9.f(eVar9.L, this.f8074f, this.j);
                }
                if (eVar8 != null) {
                    int i36 = hVar.T0;
                    c cVar11 = eVar8.L;
                    cVar10.a(cVar11, i36);
                    if (i32 == i15) {
                        int i37 = this.f8076h;
                        if (cVar10.h()) {
                            cVar10.f8015h = i37;
                        }
                    }
                    cVar11.a(cVar10, 0);
                    if (i32 == i16 + 1) {
                        int i38 = this.j;
                        if (cVar11.h()) {
                            cVar11.f8015h = i38;
                        }
                    }
                }
                if (eVar9 != eVar7) {
                    int i39 = hVar.W0;
                    c5 = 3;
                    if (i39 == 3 && eVar.E && eVar9 != eVar && eVar9.E) {
                        eVar9.N.a(eVar.N, 0);
                    } else {
                        c cVar12 = eVar9.K;
                        if (i39 != 0) {
                            c cVar13 = eVar9.M;
                            if (i39 == 1) {
                                cVar13.a(cVar9, 0);
                            } else if (z12) {
                                cVar12.a(this.f8073e, this.f8077i);
                                cVar13.a(this.f8075g, this.f8078k);
                            } else {
                                cVar12.a(cVar8, 0);
                                cVar13.a(cVar9, 0);
                            }
                        } else {
                            cVar12.a(cVar8, 0);
                        }
                    }
                } else {
                    c5 = 3;
                }
                eVar8 = eVar9;
            }
            i32++;
            z13 = z12;
        }
    }

    public final int c() {
        return this.f8070a == 1 ? this.f8080m - this.f8085r.U0 : this.f8080m;
    }

    public final int d() {
        return this.f8070a == 0 ? this.f8079l - this.f8085r.T0 : this.f8079l;
    }

    public final void e(int i7) {
        int i10 = this.f8083p;
        if (i10 == 0) {
            return;
        }
        int i11 = this.f8082o;
        int i12 = i7 / i10;
        for (int i13 = 0; i13 < i11; i13++) {
            int i14 = this.f8081n;
            int i15 = i14 + i13;
            h hVar = this.f8085r;
            if (i15 >= hVar.f8090f1) {
                break;
            }
            e eVar = hVar.f8089e1[i14 + i13];
            int i16 = this.f8070a;
            d dVar = d.f8017a;
            d dVar2 = d.f8019c;
            if (i16 == 0) {
                if (eVar != null) {
                    d[] dVarArr = eVar.U;
                    if (dVarArr[0] == dVar2 && eVar.f8052r == 0) {
                        hVar.W(eVar, dVar, i12, dVarArr[1], eVar.l());
                    }
                }
            } else if (eVar != null) {
                d[] dVarArr2 = eVar.U;
                if (dVarArr2[1] == dVar2 && eVar.f8054s == 0) {
                    int i17 = i12;
                    hVar.W(eVar, dVarArr2[0], eVar.r(), dVar, i17);
                    i12 = i17;
                }
            }
        }
        this.f8079l = 0;
        this.f8080m = 0;
        this.f8071b = null;
        this.f8072c = 0;
        int i18 = this.f8082o;
        for (int i19 = 0; i19 < i18; i19++) {
            int i20 = this.f8081n + i19;
            h hVar2 = this.f8085r;
            if (i20 >= hVar2.f8090f1) {
                return;
            }
            e eVar2 = hVar2.f8089e1[i20];
            if (this.f8070a == 0) {
                int iR = eVar2.r();
                int i21 = hVar2.T0;
                if (eVar2.f8036i0 == 8) {
                    i21 = 0;
                }
                this.f8079l = iR + i21 + this.f8079l;
                int iX = hVar2.X(eVar2, this.f8084q);
                if (this.f8071b == null || this.f8072c < iX) {
                    this.f8071b = eVar2;
                    this.f8072c = iX;
                    this.f8080m = iX;
                }
            } else {
                int iY = hVar2.Y(eVar2, this.f8084q);
                int iX2 = hVar2.X(eVar2, this.f8084q);
                int i22 = hVar2.U0;
                if (eVar2.f8036i0 == 8) {
                    i22 = 0;
                }
                this.f8080m = iX2 + i22 + this.f8080m;
                if (this.f8071b == null || this.f8072c < iY) {
                    this.f8071b = eVar2;
                    this.f8072c = iY;
                    this.f8079l = iY;
                }
            }
        }
    }

    public final void f(int i7, c cVar, c cVar2, c cVar3, c cVar4, int i10, int i11, int i12, int i13, int i14) {
        this.f8070a = i7;
        this.d = cVar;
        this.f8073e = cVar2;
        this.f8074f = cVar3;
        this.f8075g = cVar4;
        this.f8076h = i10;
        this.f8077i = i11;
        this.j = i12;
        this.f8078k = i13;
        this.f8084q = i14;
    }
}
