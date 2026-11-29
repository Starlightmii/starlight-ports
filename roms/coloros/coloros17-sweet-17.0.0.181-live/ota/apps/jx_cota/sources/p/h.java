package p;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class h extends m {

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public e[] f8089e1;
    public int H0 = -1;
    public int I0 = -1;
    public int J0 = -1;
    public int K0 = -1;
    public int L0 = -1;
    public int M0 = -1;
    public float N0 = 0.5f;
    public float O0 = 0.5f;
    public float P0 = 0.5f;
    public float Q0 = 0.5f;
    public float R0 = 0.5f;
    public float S0 = 0.5f;
    public int T0 = 0;
    public int U0 = 0;
    public int V0 = 2;
    public int W0 = 2;
    public int X0 = 0;
    public int Y0 = -1;
    public int Z0 = 0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public final ArrayList f8086a1 = new ArrayList();
    public e[] b1 = null;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public e[] f8087c1 = null;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public int[] f8088d1 = null;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public int f8090f1 = 0;

    /* JADX WARN: Code duplicated, block: B:396:0x06c5  */
    /* JADX WARN: Code duplicated, block: B:398:0x06ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:399:0x06cc  */
    /* JADX WARN: Code duplicated, block: B:400:0x06d3  */
    /* JADX WARN: Code duplicated, block: B:403:0x06d8  */
    /* JADX WARN: Code duplicated, block: B:405:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:406:0x06df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:407:0x06e1  */
    /* JADX WARN: Code duplicated, block: B:408:0x06e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:410:0x06eb  */
    /* JADX WARN: Code duplicated, block: B:413:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:414:0x06fe  */
    /* JADX WARN: Code duplicated, block: B:77:0x0116  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p.m
    public final void V(int i7, int i10, int i11, int i12) {
        int i13;
        int i14;
        e[] eVarArr;
        int i15;
        int i16;
        int i17;
        int[] iArr;
        int i18;
        g gVar;
        char c5;
        int iMin;
        int iMin2;
        int i19;
        boolean z10;
        int i20;
        int i21;
        int i22;
        int iCeil;
        int iCeil2;
        Object obj;
        e eVar;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27 = this.f8098v0;
        d dVar = d.f8018b;
        d dVar2 = d.f8019c;
        if (i27 > 0) {
            e eVar2 = this.V;
            androidx.constraintlayout.widget.d dVar3 = eVar2 != null ? ((f) eVar2).f8068y0 : null;
            if (dVar3 == null) {
                this.D0 = 0;
                this.E0 = 0;
                this.C0 = false;
                return;
            }
            for (int i28 = 0; i28 < this.f8098v0; i28++) {
                e eVar3 = this.f8097u0[i28];
                if (eVar3 != null && !(eVar3 instanceof i)) {
                    d dVarK = eVar3.k(0);
                    d dVarK2 = eVar3.k(1);
                    if (dVarK != dVar2 || eVar3.f8052r == 1 || dVarK2 != dVar2 || eVar3.f8054s == 1) {
                        if (dVarK == dVar2) {
                            dVarK = dVar;
                        }
                        if (dVarK2 == dVar2) {
                            dVarK2 = dVar;
                        }
                        q.b bVar = this.F0;
                        bVar.f8311a = dVarK;
                        bVar.f8312b = dVarK2;
                        bVar.f8313c = eVar3.r();
                        bVar.d = eVar3.l();
                        dVar3.b(eVar3, bVar);
                        eVar3.P(bVar.f8314e);
                        eVar3.M(bVar.f8315f);
                        eVar3.J(bVar.f8316g);
                    }
                }
            }
        }
        int i29 = this.A0;
        int i30 = this.B0;
        int i31 = this.f8100w0;
        int i32 = this.f8101x0;
        int[] iArr2 = new int[2];
        int i33 = (i10 - i29) - i30;
        int i34 = this.Z0;
        if (i34 == 1) {
            i33 = (i12 - i31) - i32;
        }
        int i35 = i33;
        if (i34 == 0) {
            if (this.H0 == -1) {
                this.H0 = 0;
            }
            if (this.I0 == -1) {
                this.I0 = 0;
            }
        } else {
            if (this.H0 == -1) {
                this.H0 = 0;
            }
            if (this.I0 == -1) {
                this.I0 = 0;
            }
        }
        e[] eVarArr2 = this.f8097u0;
        int i36 = 0;
        int i37 = 0;
        int i38 = 0;
        while (true) {
            i13 = this.f8098v0;
            if (i36 >= i13) {
                break;
            }
            if (this.f8097u0[i36].f8036i0 == 8) {
                i37++;
            }
            i36++;
        }
        if (i37 > 0) {
            e[] eVarArr3 = new e[i13 - i37];
            int i39 = 0;
            int i40 = 0;
            while (i39 < this.f8098v0) {
                e eVar4 = this.f8097u0[i39];
                int i41 = i29;
                e[] eVarArr4 = eVarArr3;
                if (eVar4.f8036i0 != 8) {
                    eVarArr4[i40] = eVar4;
                    i40++;
                }
                i39++;
                i29 = i41;
                eVarArr3 = eVarArr4;
            }
            i14 = i40;
            eVarArr = eVarArr3;
        } else {
            i14 = i13;
            eVarArr = eVarArr2;
        }
        int i42 = i29;
        this.f8089e1 = eVarArr;
        this.f8090f1 = i14;
        int i43 = this.X0;
        ArrayList arrayList = this.f8086a1;
        if (i43 == 0) {
            i15 = i30;
            i16 = i31;
            i17 = i32;
            iArr = iArr2;
            i18 = i42;
            int i44 = this.Z0;
            if (i14 != 0) {
                if (arrayList.size() == 0) {
                    gVar = new g(this, i44, this.J, this.K, this.L, this.M, i35);
                    arrayList.add(gVar);
                } else {
                    g gVar2 = (g) arrayList.get(0);
                    gVar2.f8072c = 0;
                    gVar2.f8071b = null;
                    gVar2.f8079l = 0;
                    gVar2.f8080m = 0;
                    gVar2.f8081n = 0;
                    gVar2.f8082o = 0;
                    gVar2.f8083p = 0;
                    gVar2.f(i44, this.J, this.K, this.L, this.M, this.A0, this.f8100w0, this.B0, this.f8101x0, i35);
                    gVar = gVar2;
                }
                for (int i45 = 0; i45 < i14; i45++) {
                    gVar.a(eVarArr[i45]);
                }
                i38 = 0;
                iArr[0] = gVar.d();
                c5 = 1;
                iArr[1] = gVar.c();
            }
            iMin = iArr[i38] + i18 + i15;
            iMin2 = iArr[c5] + i16 + i17;
            if (i7 == 1073741824) {
                if (i7 == Integer.MIN_VALUE) {
                    iMin = Math.min(iMin, i10);
                } else {
                    i19 = i11;
                    if (i7 != 0) {
                        iMin = i38;
                    }
                }
                if (i19 == 1073741824) {
                    iMin2 = i12;
                } else if (i19 == Integer.MIN_VALUE) {
                    iMin2 = Math.min(iMin2, i12);
                } else if (i19 != 0) {
                    iMin2 = i38;
                }
                this.D0 = iMin;
                this.E0 = iMin2;
                P(iMin);
                M(iMin2);
                if (this.f8098v0 > 0) {
                    z10 = c5;
                } else {
                    z10 = i38;
                }
                this.C0 = z10;
            }
            iMin = i10;
            i19 = i11;
            if (i19 == 1073741824) {
                iMin2 = i12;
            } else if (i19 == Integer.MIN_VALUE) {
                iMin2 = Math.min(iMin2, i12);
            } else if (i19 != 0) {
                iMin2 = i38;
            }
            this.D0 = iMin;
            this.E0 = iMin2;
            P(iMin);
            M(iMin2);
            if (this.f8098v0 > 0) {
                z10 = c5;
            } else {
                z10 = i38;
            }
            this.C0 = z10;
        }
        c cVar = this.K;
        c cVar2 = this.J;
        c cVar3 = this.L;
        c cVar4 = this.M;
        if (i43 == 1) {
            i15 = i30;
            i16 = i31;
            i17 = i32;
            iArr = iArr2;
            i18 = i42;
            int i46 = this.Z0;
            if (i14 != 0) {
                arrayList.clear();
                g gVar3 = new g(this, i46, this.J, this.K, this.L, this.M, i35);
                arrayList.add(gVar3);
                if (i46 == 0) {
                    i20 = 0;
                    int i47 = 0;
                    int i48 = 0;
                    while (i48 < i14) {
                        e eVar5 = eVarArr[i48];
                        int iY = Y(eVar5, i35);
                        if (eVar5.U[0] == dVar2) {
                            i20++;
                        }
                        int i49 = i20;
                        boolean z11 = (i47 == i35 || (this.T0 + i47) + iY > i35) && gVar3.f8071b != null;
                        if (!z11 && i48 > 0 && (i22 = this.Y0) > 0 && i48 % i22 == 0) {
                            z11 = true;
                        }
                        if (z11) {
                            gVar3 = new g(this, i46, this.J, this.K, this.L, this.M, i35);
                            gVar3.f8081n = i48;
                            arrayList.add(gVar3);
                        } else {
                            if (i48 > 0) {
                                i47 = this.T0 + iY + i47;
                            }
                            gVar3.a(eVar5);
                            i48++;
                            i20 = i49;
                        }
                        i47 = iY;
                        gVar3.a(eVar5);
                        i48++;
                        i20 = i49;
                    }
                } else {
                    i20 = 0;
                    int i50 = 0;
                    int i51 = 0;
                    while (i51 < i14) {
                        e eVar6 = eVarArr[i51];
                        int iX = X(eVar6, i35);
                        if (eVar6.U[1] == dVar2) {
                            i20++;
                        }
                        int i52 = i20;
                        boolean z12 = (i50 == i35 || (this.U0 + i50) + iX > i35) && gVar3.f8071b != null;
                        if (!z12 && i51 > 0 && (i21 = this.Y0) > 0 && i51 % i21 == 0) {
                            z12 = true;
                        }
                        if (z12) {
                            gVar3 = new g(this, i46, this.J, this.K, this.L, this.M, i35);
                            gVar3.f8081n = i51;
                            arrayList.add(gVar3);
                        } else {
                            if (i51 > 0) {
                                i50 = this.U0 + iX + i50;
                            }
                            gVar3.a(eVar6);
                            i51++;
                            i20 = i52;
                        }
                        i50 = iX;
                        gVar3.a(eVar6);
                        i51++;
                        i20 = i52;
                    }
                }
                int size = arrayList.size();
                int i53 = this.A0;
                int i54 = this.f8100w0;
                int i55 = this.B0;
                int i56 = this.f8101x0;
                d[] dVarArr = this.U;
                boolean z13 = dVarArr[0] == dVar || dVarArr[1] == dVar;
                if (i20 > 0 && z13) {
                    for (int i57 = 0; i57 < size; i57++) {
                        g gVar4 = (g) arrayList.get(i57);
                        if (i46 == 0) {
                            gVar4.e(i35 - gVar4.d());
                        } else {
                            gVar4.e(i35 - gVar4.c());
                        }
                    }
                }
                int i58 = i53;
                int i59 = i54;
                int i60 = i55;
                int i61 = i56;
                c cVar5 = cVar2;
                c cVar6 = cVar;
                int iMax = 0;
                int i62 = 0;
                c cVar7 = cVar3;
                c cVar8 = cVar4;
                for (int i63 = 0; i63 < size; i63++) {
                    g gVar5 = (g) arrayList.get(i63);
                    if (i46 == 0) {
                        if (i63 < size - 1) {
                            cVar8 = ((g) arrayList.get(i63 + 1)).f8071b.K;
                            i61 = 0;
                        } else {
                            i61 = this.f8101x0;
                            cVar8 = cVar4;
                        }
                        c cVar9 = gVar5.f8071b.M;
                        gVar5.f(i46, cVar5, cVar6, cVar7, cVar8, i58, i59, i60, i61, i35);
                        iMax = Math.max(iMax, gVar5.d());
                        int iC = gVar5.c() + i62;
                        if (i63 > 0) {
                            iC += this.U0;
                        }
                        i62 = iC;
                        cVar6 = cVar9;
                        i59 = 0;
                    } else {
                        if (i63 < size - 1) {
                            cVar7 = ((g) arrayList.get(i63 + 1)).f8071b.J;
                            i60 = 0;
                        } else {
                            i60 = this.B0;
                            cVar7 = cVar3;
                        }
                        c cVar10 = gVar5.f8071b.L;
                        gVar5.f(i46, cVar5, cVar6, cVar7, cVar8, i58, i59, i60, i61, i35);
                        int iD = gVar5.d() + iMax;
                        int iMax2 = Math.max(i62, gVar5.c());
                        if (i63 > 0) {
                            iD += this.T0;
                        }
                        i62 = iMax2;
                        iMax = iD;
                        cVar5 = cVar10;
                        i58 = 0;
                    }
                }
                iArr[0] = iMax;
                iArr[1] = i62;
            }
        } else if (i43 == 2) {
            i15 = i30;
            i16 = i31;
            i17 = i32;
            iArr = iArr2;
            i18 = i42;
            int i64 = this.Z0;
            if (i64 == 0) {
                int i65 = this.Y0;
                if (i65 <= 0) {
                    int i66 = 0;
                    iCeil2 = 0;
                    for (int i67 = 0; i67 < i14; i67++) {
                        if (i67 > 0) {
                            i66 += this.T0;
                        }
                        e eVar7 = eVarArr[i67];
                        if (eVar7 != null) {
                            int iY2 = Y(eVar7, i35) + i66;
                            if (iY2 > i35) {
                                break;
                            }
                            iCeil2++;
                            i66 = iY2;
                        }
                    }
                } else {
                    iCeil2 = i65;
                }
                iCeil = 0;
            } else {
                iCeil = this.Y0;
                if (iCeil <= 0) {
                    int i68 = 0;
                    int i69 = 0;
                    for (int i70 = 0; i70 < i14; i70++) {
                        if (i70 > 0) {
                            i68 += this.U0;
                        }
                        e eVar8 = eVarArr[i70];
                        if (eVar8 != null) {
                            int iX2 = X(eVar8, i35) + i68;
                            if (iX2 > i35) {
                                break;
                            }
                            i69++;
                            i68 = iX2;
                        }
                    }
                    iCeil = i69;
                }
                iCeil2 = 0;
            }
            if (this.f8088d1 == null) {
                this.f8088d1 = new int[2];
            }
            boolean z14 = (iCeil == 0 && i64 == 1) || (iCeil2 == 0 && i64 == 0);
            while (!z14) {
                if (i64 == 0) {
                    iCeil = (int) Math.ceil(i14 / iCeil2);
                } else {
                    iCeil2 = (int) Math.ceil(i14 / iCeil);
                }
                e[] eVarArr5 = this.f8087c1;
                if (eVarArr5 == null || eVarArr5.length < iCeil2) {
                    obj = null;
                    this.f8087c1 = new e[iCeil2];
                } else {
                    obj = null;
                    Arrays.fill(eVarArr5, (Object) null);
                }
                e[] eVarArr6 = this.b1;
                if (eVarArr6 == null || eVarArr6.length < iCeil) {
                    this.b1 = new e[iCeil];
                } else {
                    Arrays.fill(eVarArr6, obj);
                }
                for (int i71 = 0; i71 < iCeil2; i71++) {
                    for (int i72 = 0; i72 < iCeil; i72++) {
                        int i73 = (i72 * iCeil2) + i71;
                        if (i64 == 1) {
                            i73 = (i71 * iCeil) + i72;
                        }
                        if (i73 < eVarArr.length && (eVar = eVarArr[i73]) != null) {
                            int iY3 = Y(eVar, i35);
                            e eVar9 = this.f8087c1[i71];
                            if (eVar9 == null || eVar9.r() < iY3) {
                                this.f8087c1[i71] = eVar;
                            }
                            int iX3 = X(eVar, i35);
                            e eVar10 = this.b1[i72];
                            if (eVar10 == null || eVar10.l() < iX3) {
                                this.b1[i72] = eVar;
                            }
                        }
                    }
                }
                int iY4 = 0;
                for (int i74 = 0; i74 < iCeil2; i74++) {
                    e eVar11 = this.f8087c1[i74];
                    if (eVar11 != null) {
                        if (i74 > 0) {
                            iY4 += this.T0;
                        }
                        iY4 = Y(eVar11, i35) + iY4;
                    }
                }
                int iX4 = 0;
                for (int i75 = 0; i75 < iCeil; i75++) {
                    e eVar12 = this.b1[i75];
                    if (eVar12 != null) {
                        if (i75 > 0) {
                            iX4 += this.U0;
                        }
                        iX4 = X(eVar12, i35) + iX4;
                    }
                }
                iArr[0] = iY4;
                iArr[1] = iX4;
                if (i64 == 0) {
                    if (iY4 <= i35 || iCeil2 <= 1) {
                        z14 = true;
                    } else {
                        iCeil2--;
                    }
                } else if (iX4 <= i35 || iCeil <= 1) {
                    z14 = true;
                } else {
                    iCeil--;
                }
            }
            int[] iArr3 = this.f8088d1;
            iArr3[0] = iCeil2;
            iArr3[1] = iCeil;
        } else if (i43 != 3) {
            i15 = i30;
            i16 = i31;
            i17 = i32;
            iArr = iArr2;
            i18 = i42;
        } else {
            int i76 = this.Z0;
            if (i14 == 0) {
                i15 = i30;
                i16 = i31;
                i17 = i32;
                iArr = iArr2;
                i18 = i42;
            } else {
                arrayList.clear();
                iArr = iArr2;
                i15 = i30;
                i16 = i31;
                i18 = i42;
                i17 = i32;
                g gVar6 = new g(this, i76, this.J, this.K, this.L, this.M, i35);
                arrayList.add(gVar6);
                if (i76 == 0) {
                    int i77 = 0;
                    int i78 = 0;
                    i23 = 0;
                    int i79 = 0;
                    while (i77 < i14) {
                        int i80 = i78 + 1;
                        e eVar13 = eVarArr[i77];
                        int iY5 = Y(eVar13, i35);
                        int i81 = i76;
                        if (eVar13.U[0] == dVar2) {
                            i23++;
                        }
                        int i82 = i23;
                        boolean z15 = (i79 == i35 || (this.T0 + i79) + iY5 > i35) && gVar6.f8071b != null;
                        if (!z15 && i77 > 0 && (i26 = this.Y0) > 0 && i80 > i26) {
                            z15 = true;
                        }
                        if (z15) {
                            i25 = i77;
                            i76 = i81;
                            gVar6 = new g(this, i76, this.J, this.K, this.L, this.M, i35);
                            gVar6.f8081n = i25;
                            arrayList.add(gVar6);
                            i79 = iY5;
                            i78 = i80;
                        } else {
                            i25 = i77;
                            i76 = i81;
                            i79 = i25 > 0 ? this.T0 + iY5 + i79 : iY5;
                            i78 = 0;
                        }
                        gVar6.a(eVar13);
                        i77 = i25 + 1;
                        i23 = i82;
                    }
                } else {
                    int i83 = 0;
                    int i84 = 0;
                    int i85 = 0;
                    while (i85 < i14) {
                        e eVar14 = eVarArr[i85];
                        int iX5 = X(eVar14, i35);
                        if (eVar14.U[1] == dVar2) {
                            i83++;
                        }
                        int i86 = i83;
                        boolean z16 = (i84 == i35 || (this.U0 + i84) + iX5 > i35) && gVar6.f8071b != null;
                        if (!z16 && i85 > 0 && (i24 = this.Y0) > 0 && i24 < 0) {
                            z16 = true;
                        }
                        if (z16) {
                            gVar6 = new g(this, i76, this.J, this.K, this.L, this.M, i35);
                            gVar6.f8081n = i85;
                            arrayList.add(gVar6);
                        } else {
                            if (i85 > 0) {
                                i84 = this.U0 + iX5 + i84;
                            }
                            gVar6.a(eVar14);
                            i85++;
                            i83 = i86;
                        }
                        i84 = iX5;
                        gVar6.a(eVar14);
                        i85++;
                        i83 = i86;
                    }
                    i23 = i83;
                }
                int size2 = arrayList.size();
                int i87 = this.A0;
                int i88 = this.f8100w0;
                int i89 = this.B0;
                int i90 = this.f8101x0;
                d[] dVarArr2 = this.U;
                boolean z17 = dVarArr2[0] == dVar || dVarArr2[1] == dVar;
                if (i23 > 0 && z17) {
                    for (int i91 = 0; i91 < size2; i91++) {
                        g gVar7 = (g) arrayList.get(i91);
                        if (i76 == 0) {
                            gVar7.e(i35 - gVar7.d());
                        } else {
                            gVar7.e(i35 - gVar7.c());
                        }
                    }
                }
                int i92 = i87;
                int i93 = i88;
                int i94 = i89;
                int i95 = i90;
                c cVar11 = cVar2;
                c cVar12 = cVar;
                int iMax3 = 0;
                int i96 = 0;
                c cVar13 = cVar3;
                c cVar14 = cVar4;
                for (int i97 = 0; i97 < size2; i97++) {
                    g gVar8 = (g) arrayList.get(i97);
                    if (i76 == 0) {
                        if (i97 < size2 - 1) {
                            cVar14 = ((g) arrayList.get(i97 + 1)).f8071b.K;
                            i95 = 0;
                        } else {
                            i95 = this.f8101x0;
                            cVar14 = cVar4;
                        }
                        c cVar15 = gVar8.f8071b.M;
                        gVar8.f(i76, cVar11, cVar12, cVar13, cVar14, i92, i93, i94, i95, i35);
                        iMax3 = Math.max(iMax3, gVar8.d());
                        int iC2 = gVar8.c() + i96;
                        if (i97 > 0) {
                            iC2 += this.U0;
                        }
                        i96 = iC2;
                        cVar12 = cVar15;
                        i93 = 0;
                    } else {
                        if (i97 < size2 - 1) {
                            cVar13 = ((g) arrayList.get(i97 + 1)).f8071b.J;
                            i94 = 0;
                        } else {
                            i94 = this.B0;
                            cVar13 = cVar3;
                        }
                        c cVar16 = gVar8.f8071b.L;
                        gVar8.f(i76, cVar11, cVar12, cVar13, cVar14, i92, i93, i94, i95, i35);
                        int iD2 = gVar8.d() + iMax3;
                        int iMax4 = Math.max(i96, gVar8.c());
                        if (i97 > 0) {
                            iD2 += this.T0;
                        }
                        i96 = iMax4;
                        iMax3 = iD2;
                        cVar11 = cVar16;
                        i92 = 0;
                    }
                }
                iArr[0] = iMax3;
                iArr[1] = i96;
            }
        }
        c5 = 1;
        iMin = iArr[i38] + i18 + i15;
        iMin2 = iArr[c5] + i16 + i17;
        if (i7 == 1073741824) {
            if (i7 == Integer.MIN_VALUE) {
                iMin = Math.min(iMin, i10);
            } else {
                i19 = i11;
                if (i7 != 0) {
                    iMin = i38;
                }
            }
            if (i19 == 1073741824) {
                iMin2 = i12;
            } else if (i19 == Integer.MIN_VALUE) {
                iMin2 = Math.min(iMin2, i12);
            } else if (i19 != 0) {
                iMin2 = i38;
            }
            this.D0 = iMin;
            this.E0 = iMin2;
            P(iMin);
            M(iMin2);
            if (this.f8098v0 > 0) {
                z10 = c5;
            } else {
                z10 = i38;
            }
            this.C0 = z10;
        }
        iMin = i10;
        i19 = i11;
        if (i19 == 1073741824) {
            iMin2 = i12;
        } else if (i19 == Integer.MIN_VALUE) {
            iMin2 = Math.min(iMin2, i12);
        } else if (i19 != 0) {
            iMin2 = i38;
        }
        this.D0 = iMin;
        this.E0 = iMin2;
        P(iMin);
        M(iMin2);
        if (this.f8098v0 > 0) {
            z10 = c5;
        } else {
            z10 = i38;
        }
        this.C0 = z10;
    }

    public final int X(e eVar, int i7) {
        e eVar2;
        if (eVar == null) {
            return 0;
        }
        if (eVar.U[1] == d.f8019c) {
            int i10 = eVar.f8054s;
            if (i10 == 0) {
                return 0;
            }
            if (i10 == 2) {
                int i11 = (int) (eVar.f8063z * i7);
                if (i11 != eVar.l()) {
                    eVar.f8031g = true;
                    W(eVar, eVar.U[0], eVar.r(), d.f8017a, i11);
                }
                return i11;
            }
            eVar2 = eVar;
            if (i10 == 1) {
                return eVar2.l();
            }
            if (i10 == 3) {
                return (int) ((eVar2.r() * eVar2.Y) + 0.5f);
            }
        } else {
            eVar2 = eVar;
        }
        return eVar2.l();
    }

    public final int Y(e eVar, int i7) {
        e eVar2;
        if (eVar == null) {
            return 0;
        }
        if (eVar.U[0] == d.f8019c) {
            int i10 = eVar.f8052r;
            if (i10 == 0) {
                return 0;
            }
            if (i10 == 2) {
                int i11 = (int) (eVar.f8060w * i7);
                if (i11 != eVar.r()) {
                    eVar.f8031g = true;
                    W(eVar, d.f8017a, i11, eVar.U[1], eVar.l());
                }
                return i11;
            }
            eVar2 = eVar;
            if (i10 == 1) {
                return eVar2.r();
            }
            if (i10 == 3) {
                return (int) ((eVar2.l() * eVar2.Y) + 0.5f);
            }
        } else {
            eVar2 = eVar;
        }
        return eVar2.r();
    }

    @Override // p.e
    public final void b(n.c cVar, boolean z10) {
        e eVar;
        float f2;
        int i7;
        super.b(cVar, z10);
        e eVar2 = this.V;
        boolean z11 = eVar2 != null && ((f) eVar2).f8069z0;
        int i10 = this.X0;
        ArrayList arrayList = this.f8086a1;
        if (i10 != 0) {
            if (i10 == 1) {
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    ((g) arrayList.get(i11)).b(i11, z11, i11 == size + (-1));
                    i11++;
                }
            } else if (i10 != 2) {
                if (i10 == 3) {
                    int size2 = arrayList.size();
                    int i12 = 0;
                    while (i12 < size2) {
                        ((g) arrayList.get(i12)).b(i12, z11, i12 == size2 + (-1));
                        i12++;
                    }
                }
            } else if (this.f8088d1 != null && this.f8087c1 != null && this.b1 != null) {
                for (int i13 = 0; i13 < this.f8090f1; i13++) {
                    this.f8089e1[i13].E();
                }
                int[] iArr = this.f8088d1;
                int i14 = iArr[0];
                int i15 = iArr[1];
                float f10 = this.N0;
                e eVar3 = null;
                int i16 = 0;
                while (i16 < i14) {
                    if (z11) {
                        i7 = (i14 - i16) - 1;
                        f2 = 1.0f - this.N0;
                    } else {
                        f2 = f10;
                        i7 = i16;
                    }
                    e eVar4 = this.f8087c1[i7];
                    if (eVar4 != null && eVar4.f8036i0 != 8) {
                        c cVar2 = eVar4.J;
                        if (i16 == 0) {
                            eVar4.f(cVar2, this.J, this.A0);
                            eVar4.f8041l0 = this.H0;
                            eVar4.f8030f0 = f2;
                        }
                        if (i16 == i14 - 1) {
                            eVar4.f(eVar4.L, this.L, this.B0);
                        }
                        if (i16 > 0 && eVar3 != null) {
                            int i17 = this.T0;
                            c cVar3 = eVar3.L;
                            eVar4.f(cVar2, cVar3, i17);
                            eVar3.f(cVar3, cVar2, 0);
                        }
                        eVar3 = eVar4;
                    }
                    i16++;
                    f10 = f2;
                }
                for (int i18 = 0; i18 < i15; i18++) {
                    e eVar5 = this.b1[i18];
                    if (eVar5 != null && eVar5.f8036i0 != 8) {
                        c cVar4 = eVar5.K;
                        if (i18 == 0) {
                            eVar5.f(cVar4, this.K, this.f8100w0);
                            eVar5.f8043m0 = this.I0;
                            eVar5.f8032g0 = this.O0;
                        }
                        if (i18 == i15 - 1) {
                            eVar5.f(eVar5.M, this.M, this.f8101x0);
                        }
                        if (i18 > 0 && eVar3 != null) {
                            int i19 = this.U0;
                            c cVar5 = eVar3.M;
                            eVar5.f(cVar4, cVar5, i19);
                            eVar3.f(cVar5, cVar4, 0);
                        }
                        eVar3 = eVar5;
                    }
                }
                for (int i20 = 0; i20 < i14; i20++) {
                    for (int i21 = 0; i21 < i15; i21++) {
                        int i22 = (i21 * i14) + i20;
                        if (this.Z0 == 1) {
                            i22 = (i20 * i15) + i21;
                        }
                        e[] eVarArr = this.f8089e1;
                        if (i22 < eVarArr.length && (eVar = eVarArr[i22]) != null && eVar.f8036i0 != 8) {
                            e eVar6 = this.f8087c1[i20];
                            e eVar7 = this.b1[i21];
                            if (eVar != eVar6) {
                                eVar.f(eVar.J, eVar6.J, 0);
                                eVar.f(eVar.L, eVar6.L, 0);
                            }
                            if (eVar != eVar7) {
                                eVar.f(eVar.K, eVar7.K, 0);
                                eVar.f(eVar.M, eVar7.M, 0);
                            }
                        }
                    }
                }
            }
        } else if (arrayList.size() > 0) {
            ((g) arrayList.get(0)).b(0, z11, true);
        }
        this.C0 = false;
    }

    @Override // p.j, p.e
    public final void g(e eVar, HashMap map) {
        super.g(eVar, map);
        h hVar = (h) eVar;
        this.H0 = hVar.H0;
        this.I0 = hVar.I0;
        this.J0 = hVar.J0;
        this.K0 = hVar.K0;
        this.L0 = hVar.L0;
        this.M0 = hVar.M0;
        this.N0 = hVar.N0;
        this.O0 = hVar.O0;
        this.P0 = hVar.P0;
        this.Q0 = hVar.Q0;
        this.R0 = hVar.R0;
        this.S0 = hVar.S0;
        this.T0 = hVar.T0;
        this.U0 = hVar.U0;
        this.V0 = hVar.V0;
        this.W0 = hVar.W0;
        this.X0 = hVar.X0;
        this.Y0 = hVar.Y0;
        this.Z0 = hVar.Z0;
    }
}
