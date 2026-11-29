package p;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean[] f8099a = new boolean[3];

    /* JADX WARN: Code duplicated, block: B:190:0x0295  */
    /* JADX WARN: Code duplicated, block: B:207:0x02df  */
    /* JADX WARN: Code duplicated, block: B:209:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:211:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:213:0x0309  */
    /* JADX WARN: Code duplicated, block: B:235:0x0373  */
    /* JADX WARN: Code duplicated, block: B:237:0x038d  */
    /* JADX WARN: Code duplicated, block: B:239:0x0391  */
    /* JADX WARN: Code duplicated, block: B:243:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:254:0x0427  */
    /* JADX WARN: Code duplicated, block: B:410:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:413:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:414:0x06af  */
    /* JADX WARN: Code duplicated, block: B:417:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:418:0x06b8  */
    /* JADX WARN: Code duplicated, block: B:420:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:422:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:425:0x06cc  */
    /* JADX WARN: Code duplicated, block: B:427:0x06d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:437:0x06ec A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:74:0x0111  */
    public static void a(f fVar, n.c cVar, ArrayList arrayList, int i7) {
        int i10;
        b[] bVarArr;
        int i11;
        int i12;
        float f2;
        boolean z10;
        boolean z11;
        boolean z12;
        c[] cVarArr;
        int i13;
        b[] bVarArr2;
        e eVar;
        n.c cVar2;
        n.g gVar;
        c cVar3;
        n.g gVar2;
        int i14;
        c cVar4;
        n.g gVar3;
        e eVar2;
        int i15;
        c[] cVarArr2;
        int i16;
        c cVar5;
        c cVar6;
        n.g gVar4;
        c cVar7;
        n.g gVar5;
        int size;
        ArrayList arrayList2;
        float f10;
        n.g gVar6;
        n.g gVar7;
        n.g gVar8;
        n.g gVar9;
        n.b bVarL;
        float f11;
        boolean z13;
        c cVar8;
        e eVar3;
        int i17;
        int i18;
        int i19;
        e eVar4;
        float f12;
        f fVar2 = fVar;
        if (i7 == 0) {
            i10 = fVar2.D0;
            bVarArr = fVar2.G0;
            i11 = 0;
        } else {
            i10 = fVar2.E0;
            bVarArr = fVar2.F0;
            i11 = 2;
        }
        int i20 = i10;
        b[] bVarArr3 = bVarArr;
        int i21 = 0;
        while (i21 < i20) {
            b bVar = bVarArr3[i21];
            boolean z14 = bVar.f8008q;
            d dVar = d.f8019c;
            e eVar5 = bVar.f7994a;
            int i22 = 8;
            if (z14) {
                i12 = i21;
                f2 = 0.0f;
            } else {
                int i23 = bVar.f8003l;
                int i24 = i23 * 2;
                e eVar6 = eVar5;
                e eVar7 = eVar6;
                boolean z15 = false;
                f2 = 0.0f;
                while (!z15) {
                    bVar.f8001i++;
                    eVar6.f8049p0[i23] = null;
                    eVar6.f8047o0[i23] = null;
                    int i25 = eVar6.f8036i0;
                    c[] cVarArr3 = eVar6.R;
                    if (i25 != i22) {
                        eVar6.k(i23);
                        cVarArr3[i24].e();
                        int i26 = i24 + 1;
                        cVarArr3[i26].e();
                        cVarArr3[i24].e();
                        cVarArr3[i26].e();
                        if (bVar.f7995b == null) {
                            bVar.f7995b = eVar6;
                        }
                        bVar.d = eVar6;
                        d dVar2 = eVar6.U[i23];
                        if (dVar2 == dVar) {
                            int i27 = eVar6.f8056t[i23];
                            i18 = i21;
                            if (i27 == 0 || i27 == 3 || i27 == 2) {
                                bVar.j++;
                                float f13 = eVar6.f8045n0[i23];
                                if (f13 > 0.0f) {
                                    f12 = f13;
                                    bVar.f8002k += f12;
                                } else {
                                    f12 = f13;
                                }
                                i19 = i23;
                                if (eVar6.f8036i0 != 8 && dVar2 == dVar && (i27 == 0 || i27 == 3)) {
                                    if (f12 < 0.0f) {
                                        bVar.f8005n = true;
                                    } else {
                                        bVar.f8006o = true;
                                    }
                                    if (bVar.f8000h == null) {
                                        bVar.f8000h = new ArrayList();
                                    }
                                    bVar.f8000h.add(eVar6);
                                }
                                if (bVar.f7998f == null) {
                                    bVar.f7998f = eVar6;
                                }
                                e eVar8 = bVar.f7999g;
                                if (eVar8 != null) {
                                    eVar8.f8047o0[i19] = eVar6;
                                }
                                bVar.f7999g = eVar6;
                            } else {
                                i19 = i23;
                            }
                            if (i19 == 0) {
                                if (eVar6.f8052r == 0 && eVar6.f8058u == 0) {
                                    int i28 = eVar6.f8059v;
                                }
                            } else if (eVar6.f8054s == 0 && eVar6.f8061x == 0) {
                                int i29 = eVar6.f8062y;
                            }
                        } else {
                            i18 = i21;
                            i19 = i23;
                        }
                    } else {
                        i18 = i21;
                        i19 = i23;
                    }
                    if (eVar7 != eVar6) {
                        eVar7.f8049p0[i19] = eVar6;
                    }
                    c cVar9 = cVarArr3[i24 + 1].f8013f;
                    if (cVar9 != null) {
                        eVar4 = cVar9.d;
                        c cVar10 = eVar4.R[i24].f8013f;
                        if (cVar10 == null || cVar10.d != eVar6) {
                            eVar4 = null;
                        }
                    } else {
                        eVar4 = null;
                    }
                    if (eVar4 == null) {
                        eVar4 = eVar6;
                        z15 = true;
                    }
                    eVar7 = eVar6;
                    i23 = i19;
                    i22 = 8;
                    eVar6 = eVar4;
                    i21 = i18;
                }
                i12 = i21;
                int i30 = i23;
                e eVar9 = bVar.f7995b;
                if (eVar9 != null) {
                    eVar9.R[i24].e();
                }
                e eVar10 = bVar.d;
                if (eVar10 != null) {
                    eVar10.R[i24 + 1].e();
                }
                bVar.f7996c = eVar6;
                if (i30 == 0 && bVar.f8004m) {
                    bVar.f7997e = eVar6;
                } else {
                    bVar.f7997e = eVar5;
                }
                bVar.f8007p = bVar.f8006o && bVar.f8005n;
            }
            bVar.f8008q = true;
            if (arrayList == 0 || arrayList.contains(eVar5)) {
                e eVar11 = bVar.f7996c;
                e eVar12 = bVar.f7995b;
                e eVar13 = bVar.d;
                e eVar14 = bVar.f7997e;
                float f14 = bVar.f8002k;
                boolean z16 = fVar2.U[i7] == d.f8018b;
                if (i7 == 0) {
                    int i31 = eVar14.f8041l0;
                    boolean z17 = i31 == 0;
                    z10 = i31 == 1;
                    z11 = i31 == 2;
                    z12 = z17;
                } else {
                    int i32 = eVar14.f8043m0;
                    boolean z18 = i32 == 0;
                    z10 = i32 == 1;
                    z11 = i32 == 2;
                    z12 = z18;
                }
                boolean z19 = false;
                while (true) {
                    cVarArr = fVar2.R;
                    if (z19) {
                        break;
                    }
                    c cVar11 = eVar5.R[i11];
                    int i33 = z11 ? 1 : 4;
                    int iE = cVar11.e();
                    boolean z20 = z11;
                    boolean z21 = eVar5.U[i7] == dVar && eVar5.f8056t[i7] == 0;
                    c cVar12 = cVar11.f8013f;
                    if (cVar12 != null && eVar5 != eVar5) {
                        iE = cVar12.e() + iE;
                    }
                    int i34 = iE;
                    if (z20 && eVar5 != eVar5 && eVar5 != eVar12) {
                        i33 = 8;
                    }
                    c cVar13 = cVar11.f8013f;
                    if (cVar13 != null) {
                        if (eVar5 == eVar12) {
                            cVar.f(cVar11.f8016i, cVar13.f8016i, i34, 6);
                        } else {
                            cVar.f(cVar11.f8016i, cVar13.f8016i, i34, 8);
                        }
                        if (z21 && !z20) {
                            i33 = 5;
                        }
                        cVar.e(cVar11.f8016i, cVar11.f8013f.f8016i, i34, (eVar5 == eVar12 && z20 && eVar5.T[i7]) ? 5 : i33);
                    } else {
                        i20 = i20;
                        bVarArr3 = bVarArr3;
                    }
                    c[] cVarArr4 = eVar5.R;
                    if (z16) {
                        if (eVar5.f8036i0 == 8 || eVar5.U[i7] != dVar) {
                            i17 = 0;
                        } else {
                            i17 = 0;
                            cVar.f(cVarArr4[i11 + 1].f8016i, cVarArr4[i11].f8016i, 0, 5);
                        }
                        cVar.f(cVarArr4[i11].f8016i, cVarArr[i11].f8016i, i17, 8);
                    }
                    c cVar14 = cVarArr4[i11 + 1].f8013f;
                    if (cVar14 != null) {
                        eVar3 = cVar14.d;
                        c cVar15 = eVar3.R[i11].f8013f;
                        if (cVar15 == null || cVar15.d != eVar5) {
                            eVar3 = null;
                        }
                    } else {
                        eVar3 = null;
                    }
                    if (eVar3 != null) {
                        eVar5 = eVar3;
                    } else {
                        z19 = true;
                    }
                    i20 = i20;
                    z11 = z20;
                    bVarArr3 = bVarArr3;
                }
                boolean z22 = z11;
                i13 = i20;
                bVarArr2 = bVarArr3;
                if (eVar13 != null) {
                    int i35 = i11 + 1;
                    if (eVar11.R[i35].f8013f != null) {
                        c cVar16 = eVar13.R[i35];
                        if (eVar13.U[i7] == dVar && eVar13.f8056t[i7] == 0 && !z22) {
                            c cVar17 = cVar16.f8013f;
                            if (cVar17.d == fVar2) {
                                cVar.e(cVar16.f8016i, cVar17.f8016i, -cVar16.e(), 5);
                            } else if (z22) {
                                cVar8 = cVar16.f8013f;
                                if (cVar8.d == fVar2) {
                                    cVar.e(cVar16.f8016i, cVar8.f8016i, -cVar16.e(), 4);
                                }
                            }
                        } else if (z22) {
                            cVar8 = cVar16.f8013f;
                            if (cVar8.d == fVar2) {
                                cVar.e(cVar16.f8016i, cVar8.f8016i, -cVar16.e(), 4);
                            }
                        }
                        cVar.g(cVar16.f8016i, eVar11.R[i35].f8013f.f8016i, -cVar16.e(), 6);
                    }
                }
                if (z16 != 0) {
                    int i36 = i11 + 1;
                    n.g gVar10 = cVarArr[i36].f8016i;
                    c cVar18 = eVar11.R[i36];
                    cVar.f(gVar10, cVar18.f8016i, cVar18.e(), 8);
                }
                ArrayList arrayList3 = bVar.f8000h;
                if (arrayList3 != null && (size = arrayList3.size()) > 1) {
                    if (bVar.f8005n && !bVar.f8007p) {
                        f14 = bVar.j;
                    }
                    e eVar15 = null;
                    float f15 = f2;
                    int i37 = 0;
                    while (i37 < size) {
                        e eVar16 = (e) arrayList3.get(i37);
                        float f16 = eVar16.f8045n0[i7];
                        c[] cVarArr5 = eVar16.R;
                        if (f16 >= f2) {
                            arrayList2 = arrayList3;
                            if (f16 == f2) {
                                z13 = false;
                                cVar.e(cVarArr5[i11 + 1].f8016i, cVarArr5[i11].f8016i, 0, 8);
                                size = size;
                                i37 = i37;
                                f10 = f2;
                            } else {
                                if (eVar15 != null) {
                                    c[] cVarArr6 = eVar15.R;
                                    gVar6 = cVarArr6[i11].f8016i;
                                    int i38 = i11 + 1;
                                    gVar7 = cVarArr6[i38].f8016i;
                                    gVar8 = cVarArr5[i11].f8016i;
                                    gVar9 = cVarArr5[i38].f8016i;
                                    bVarL = cVar.l();
                                    float f17 = f15;
                                    f11 = f2;
                                    bVarL.f7174b = f11;
                                    f10 = f11;
                                    if (f14 != f11 || f17 == f16) {
                                        bVarL.d.g(gVar6, 1.0f);
                                        bVarL.d.g(gVar7, -1.0f);
                                        bVarL.d.g(gVar9, 1.0f);
                                        bVarL.d.g(gVar8, -1.0f);
                                    } else if (f17 == f10) {
                                        bVarL.d.g(gVar6, 1.0f);
                                        bVarL.d.g(gVar7, -1.0f);
                                    } else if (f16 == f2) {
                                        bVarL.d.g(gVar8, 1.0f);
                                        bVarL.d.g(gVar9, -1.0f);
                                    } else {
                                        float f18 = (f17 / f14) / (f16 / f14);
                                        bVarL.d.g(gVar6, 1.0f);
                                        bVarL.d.g(gVar7, -1.0f);
                                        bVarL.d.g(gVar9, f18);
                                        bVarL.d.g(gVar8, -f18);
                                    }
                                    cVar.c(bVarL);
                                } else {
                                    i37 = i37;
                                    f10 = f2;
                                    f16 = f16;
                                }
                                f15 = f16;
                                eVar15 = eVar16;
                            }
                        } else {
                            if (bVar.f8007p) {
                                arrayList2 = arrayList3;
                                z13 = false;
                                cVar.e(cVarArr5[i11 + 1].f8016i, cVarArr5[i11].f8016i, 0, 4);
                            } else {
                                f16 = 1.0f;
                                arrayList2 = arrayList3;
                                if (f16 == f2) {
                                    z13 = false;
                                    cVar.e(cVarArr5[i11 + 1].f8016i, cVarArr5[i11].f8016i, 0, 8);
                                } else {
                                    if (eVar15 != null) {
                                        c[] cVarArr7 = eVar15.R;
                                        gVar6 = cVarArr7[i11].f8016i;
                                        int i39 = i11 + 1;
                                        gVar7 = cVarArr7[i39].f8016i;
                                        gVar8 = cVarArr5[i11].f8016i;
                                        gVar9 = cVarArr5[i39].f8016i;
                                        bVarL = cVar.l();
                                        float f19 = f15;
                                        f11 = f2;
                                        bVarL.f7174b = f11;
                                        f10 = f11;
                                        if (f14 != f11) {
                                            bVarL.d.g(gVar6, 1.0f);
                                            bVarL.d.g(gVar7, -1.0f);
                                            bVarL.d.g(gVar9, 1.0f);
                                            bVarL.d.g(gVar8, -1.0f);
                                        } else {
                                            bVarL.d.g(gVar6, 1.0f);
                                            bVarL.d.g(gVar7, -1.0f);
                                            bVarL.d.g(gVar9, 1.0f);
                                            bVarL.d.g(gVar8, -1.0f);
                                        }
                                        cVar.c(bVarL);
                                    } else {
                                        i37 = i37;
                                        f10 = f2;
                                        f16 = f16;
                                    }
                                    f15 = f16;
                                    eVar15 = eVar16;
                                }
                            }
                            size = size;
                            i37 = i37;
                            f10 = f2;
                        }
                        i37++;
                        arrayList3 = arrayList2;
                        size = size;
                        f2 = f10;
                    }
                }
                if (eVar12 == null || !(eVar12 == eVar13 || z22)) {
                    eVar = eVar13;
                    if (!z12 || eVar12 == null) {
                        if (z10 && eVar12 != null) {
                            int i40 = bVar.j;
                            boolean z23 = i40 > 0 && bVar.f8001i == i40;
                            e eVar17 = eVar12;
                            e eVar18 = eVar17;
                            while (eVar17 != null) {
                                e eVar19 = eVar17.f8049p0[i7];
                                while (eVar19 != null && eVar19.f8036i0 == 8) {
                                    eVar19 = eVar19.f8049p0[i7];
                                }
                                if (eVar17 != eVar12 && eVar17 != eVar && eVar19 != null) {
                                    if (eVar19 == eVar) {
                                        eVar19 = null;
                                    }
                                    c[] cVarArr8 = eVar17.R;
                                    c cVar19 = cVarArr8[i11];
                                    n.g gVar11 = cVar19.f8016i;
                                    int i41 = i11 + 1;
                                    n.g gVar12 = eVar18.R[i41].f8016i;
                                    int iE2 = cVar19.e();
                                    int iE3 = cVarArr8[i41].e();
                                    if (eVar19 != null) {
                                        cVar3 = eVar19.R[i11];
                                        gVar2 = cVar3.f8016i;
                                        c cVar20 = cVar3.f8013f;
                                        gVar = cVar20 != null ? cVar20.f8016i : null;
                                    } else {
                                        c cVar21 = eVar.R[i11];
                                        n.g gVar13 = cVar21 != null ? cVar21.f8016i : null;
                                        gVar = cVarArr8[i41].f8016i;
                                        cVar3 = cVar21;
                                        gVar2 = gVar13;
                                    }
                                    if (cVar3 != null) {
                                        iE3 += cVar3.e();
                                    }
                                    int iE4 = eVar18.R[i41].e() + iE2;
                                    n.g gVar14 = gVar2;
                                    int i42 = iE3;
                                    n.g gVar15 = gVar;
                                    int i43 = z23 ? 8 : 4;
                                    if (gVar11 != null && gVar12 != null && gVar14 != null && gVar15 != null) {
                                        cVar.b(gVar11, gVar12, iE4, 0.5f, gVar14, gVar15, i42, i43);
                                    }
                                    eVar19 = eVar19;
                                }
                                if (eVar17.f8036i0 != 8) {
                                    eVar18 = eVar17;
                                }
                                eVar17 = eVar19;
                            }
                            c cVar22 = eVar12.R[i11];
                            c cVar23 = eVar5.R[i11].f8013f;
                            int i44 = i11 + 1;
                            c cVar24 = eVar.R[i44];
                            c cVar25 = eVar11.R[i44].f8013f;
                            if (cVar23 == null) {
                                cVar2 = cVar;
                            } else {
                                if (eVar12 != eVar) {
                                    cVar.e(cVar22.f8016i, cVar23.f8016i, cVar22.e(), 5);
                                } else if (cVar25 != null) {
                                    cVar2 = cVar;
                                    cVar2.b(cVar22.f8016i, cVar23.f8016i, cVar22.e(), 0.5f, cVar24.f8016i, cVar25.f8016i, cVar24.e(), 5);
                                }
                                cVar2 = cVar;
                            }
                            if (cVar25 != null && eVar12 != eVar) {
                                cVar2.e(cVar24.f8016i, cVar25.f8016i, -cVar24.e(), 5);
                            }
                        }
                        if ((z12 || z10) && eVar12 != null && eVar12 != eVar) {
                            cVarArr2 = eVar12.R;
                            c cVar26 = cVarArr2[i11];
                            if (eVar == null) {
                                eVar = eVar12;
                            }
                            i16 = i11 + 1;
                            c[] cVarArr9 = eVar.R;
                            cVar5 = cVarArr9[i16];
                            cVar6 = cVar26.f8013f;
                            if (cVar6 != null) {
                                gVar4 = cVar6.f8016i;
                            } else {
                                gVar4 = null;
                            }
                            cVar7 = cVar5.f8013f;
                            if (cVar7 != null) {
                                gVar5 = cVar7.f8016i;
                            } else {
                                gVar5 = null;
                            }
                            if (eVar11 != eVar) {
                                c cVar27 = eVar11.R[i16].f8013f;
                                gVar5 = cVar27 != null ? cVar27.f8016i : null;
                            }
                            if (eVar12 == eVar) {
                                cVar5 = cVarArr2[i16];
                            }
                            if (gVar4 == null && gVar5 != null) {
                                cVar2.b(cVar26.f8016i, gVar4, cVar26.e(), 0.5f, gVar5, cVar5.f8016i, cVarArr9[i16].e(), 5);
                            }
                        }
                    } else {
                        int i45 = bVar.j;
                        boolean z24 = i45 > 0 && bVar.f8001i == i45;
                        e eVar20 = eVar12;
                        e eVar21 = eVar20;
                        while (eVar20 != null) {
                            e eVar22 = eVar20.f8049p0[i7];
                            while (true) {
                                if (eVar22 == null) {
                                    i14 = 8;
                                    break;
                                }
                                i14 = 8;
                                if (eVar22.f8036i0 != 8) {
                                    break;
                                } else {
                                    eVar22 = eVar22.f8049p0[i7];
                                }
                            }
                            if (eVar22 != null || eVar20 == eVar) {
                                c[] cVarArr10 = eVar20.R;
                                c cVar28 = cVarArr10[i11];
                                n.g gVar16 = cVar28.f8016i;
                                c cVar29 = cVar28.f8013f;
                                n.g gVar17 = cVar29 != null ? cVar29.f8016i : null;
                                if (eVar21 != eVar20) {
                                    gVar17 = eVar21.R[i11 + 1].f8016i;
                                } else if (eVar20 == eVar12) {
                                    c cVar30 = eVar5.R[i11].f8013f;
                                    gVar17 = cVar30 != null ? cVar30.f8016i : null;
                                }
                                int iE5 = cVar28.e();
                                int i46 = i11 + 1;
                                int iE6 = cVarArr10[i46].e();
                                if (eVar22 != null) {
                                    cVar4 = eVar22.R[i11];
                                    gVar3 = cVar4.f8016i;
                                } else {
                                    cVar4 = eVar11.R[i46].f8013f;
                                    gVar3 = cVar4 != null ? cVar4.f8016i : null;
                                }
                                n.g gVar18 = cVarArr10[i46].f8016i;
                                if (cVar4 != null) {
                                    iE6 += cVar4.e();
                                }
                                int iE7 = eVar21.R[i46].e() + iE5;
                                if (gVar16 == null || gVar17 == null || gVar3 == null || gVar18 == null) {
                                    eVar2 = eVar5;
                                    i15 = 8;
                                } else {
                                    if (eVar20 == eVar12) {
                                        iE7 = eVar12.R[i11].e();
                                    }
                                    if (eVar20 == eVar) {
                                        iE6 = eVar.R[i46].e();
                                    }
                                    eVar2 = eVar5;
                                    i15 = 8;
                                    cVar.b(gVar16, gVar17, iE7, 0.5f, gVar3, gVar18, iE6, z24 ? 8 : 5);
                                }
                            } else {
                                eVar2 = eVar5;
                                i15 = i14;
                            }
                            if (eVar20.f8036i0 != i15) {
                                eVar21 = eVar20;
                            }
                            eVar20 = eVar22;
                            eVar21 = eVar21;
                            eVar5 = eVar2;
                        }
                    }
                } else {
                    c cVar31 = eVar5.R[i11];
                    int i47 = i11 + 1;
                    c cVar32 = eVar11.R[i47];
                    c cVar33 = cVar31.f8013f;
                    n.g gVar19 = cVar33 != null ? cVar33.f8016i : null;
                    c cVar34 = cVar32.f8013f;
                    n.g gVar20 = cVar34 != null ? cVar34.f8016i : null;
                    c cVar35 = eVar12.R[i11];
                    if (eVar13 != null) {
                        cVar32 = eVar13.R[i47];
                    }
                    if (gVar19 == null || gVar20 == null) {
                        eVar = eVar13;
                    } else {
                        float f20 = i7 == 0 ? eVar14.f8030f0 : eVar14.f8032g0;
                        int iE8 = cVar35.e();
                        int iE9 = cVar32.e();
                        n.g gVar21 = cVar35.f8016i;
                        n.g gVar22 = cVar32.f8016i;
                        n.g gVar23 = gVar19;
                        eVar = eVar13;
                        cVar.b(gVar21, gVar23, iE8, f20, gVar20, gVar22, iE9, 7);
                    }
                }
                cVar2 = cVar;
                if (z12) {
                    cVarArr2 = eVar12.R;
                    c cVar210 = cVarArr2[i11];
                    if (eVar == null) {
                        eVar = eVar12;
                    }
                    i16 = i11 + 1;
                    c[] cVarArr11 = eVar.R;
                    cVar5 = cVarArr11[i16];
                    cVar6 = cVar210.f8013f;
                    if (cVar6 != null) {
                        gVar4 = cVar6.f8016i;
                    } else {
                        gVar4 = null;
                    }
                    cVar7 = cVar5.f8013f;
                    if (cVar7 != null) {
                        gVar5 = cVar7.f8016i;
                    } else {
                        gVar5 = null;
                    }
                    if (eVar11 != eVar) {
                        c cVar211 = eVar11.R[i16].f8013f;
                        gVar5 = cVar211 != null ? cVar211.f8016i : null;
                    }
                    if (eVar12 == eVar) {
                        cVar5 = cVarArr2[i16];
                    }
                    if (gVar4 == null) {
                    }
                } else {
                    cVarArr2 = eVar12.R;
                    c cVar212 = cVarArr2[i11];
                    if (eVar == null) {
                        eVar = eVar12;
                    }
                    i16 = i11 + 1;
                    c[] cVarArr12 = eVar.R;
                    cVar5 = cVarArr12[i16];
                    cVar6 = cVar212.f8013f;
                    if (cVar6 != null) {
                        gVar4 = cVar6.f8016i;
                    } else {
                        gVar4 = null;
                    }
                    cVar7 = cVar5.f8013f;
                    if (cVar7 != null) {
                        gVar5 = cVar7.f8016i;
                    } else {
                        gVar5 = null;
                    }
                    if (eVar11 != eVar) {
                        c cVar213 = eVar11.R[i16].f8013f;
                        gVar5 = cVar213 != null ? cVar213.f8016i : null;
                    }
                    if (eVar12 == eVar) {
                        cVar5 = cVarArr2[i16];
                    }
                    if (gVar4 == null) {
                    }
                }
            } else {
                i13 = i20;
                bVarArr2 = bVarArr3;
            }
            i21 = i12 + 1;
            fVar2 = fVar;
            i20 = i13;
            bVarArr3 = bVarArr2;
        }
    }

    public static void b(f fVar, n.c cVar, e eVar) {
        eVar.f8046o = -1;
        eVar.f8048p = -1;
        d dVar = fVar.U[0];
        d dVar2 = d.f8018b;
        d dVar3 = d.d;
        if (dVar != dVar2 && eVar.U[0] == dVar3) {
            c cVar2 = eVar.J;
            int i7 = cVar2.f8014g;
            int iR = fVar.r();
            c cVar3 = eVar.L;
            int i10 = iR - cVar3.f8014g;
            cVar2.f8016i = cVar.k(cVar2);
            cVar3.f8016i = cVar.k(cVar3);
            cVar.d(cVar2.f8016i, i7);
            cVar.d(cVar3.f8016i, i10);
            eVar.f8046o = 2;
            eVar.f8022a0 = i7;
            int i11 = i10 - i7;
            eVar.W = i11;
            int i12 = eVar.d0;
            if (i11 < i12) {
                eVar.W = i12;
            }
        }
        if (fVar.U[1] == dVar2 || eVar.U[1] != dVar3) {
            return;
        }
        c cVar4 = eVar.K;
        int i13 = cVar4.f8014g;
        int iL = fVar.l();
        c cVar5 = eVar.M;
        int i14 = iL - cVar5.f8014g;
        cVar4.f8016i = cVar.k(cVar4);
        cVar5.f8016i = cVar.k(cVar5);
        cVar.d(cVar4.f8016i, i13);
        cVar.d(cVar5.f8016i, i14);
        if (eVar.f8026c0 > 0 || eVar.f8036i0 == 8) {
            c cVar6 = eVar.N;
            cVar6.f8016i = cVar.k(cVar6);
            cVar.d(cVar6.f8016i, eVar.f8026c0 + i13);
        }
        eVar.f8048p = 2;
        eVar.f8024b0 = i13;
        int i15 = i14 - i13;
        eVar.X = i15;
        int i16 = eVar.f8028e0;
        if (i15 < i16) {
            eVar.X = i16;
        }
    }

    public static final boolean c(int i7, int i10) {
        return (i7 & i10) == i10;
    }
}
