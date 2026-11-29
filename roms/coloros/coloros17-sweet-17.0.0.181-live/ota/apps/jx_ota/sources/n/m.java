package n;

import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean[] f11766a = new boolean[3];

    /* JADX WARN: Code duplicated, block: B:176:0x0279  */
    /* JADX WARN: Code duplicated, block: B:193:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:195:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:197:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:199:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:291:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:402:0x06d3  */
    /* JADX WARN: Code duplicated, block: B:403:0x06d6  */
    /* JADX WARN: Code duplicated, block: B:406:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:407:0x06df  */
    /* JADX WARN: Code duplicated, block: B:409:0x06e3  */
    /* JADX WARN: Code duplicated, block: B:411:0x06eb  */
    /* JADX WARN: Code duplicated, block: B:414:0x06f3  */
    /* JADX WARN: Code duplicated, block: B:416:0x06f7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:425:0x0714 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:74:0x0115  */
    public static void a(g gVar, m.e eVar, int i9) {
        int i10;
        b[] bVarArr;
        int i11;
        int i12;
        int i13;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        d[] dVarArr;
        float f3;
        f fVar;
        d[] dVarArr2;
        int i14;
        d dVar;
        d dVar2;
        m.i iVar;
        d dVar3;
        m.i iVar2;
        int i15;
        m.i iVar3;
        d dVar4;
        m.i iVar4;
        d dVar5;
        m.i iVar5;
        m.i iVar6;
        int size;
        boolean z14;
        d dVar6;
        f fVar2;
        int i16;
        boolean z15;
        f fVar3;
        g gVar2 = gVar;
        if (i9 == 0) {
            i10 = gVar2.f11727o0;
            bVarArr = gVar2.r0;
            i11 = 0;
        } else {
            i10 = gVar2.f11728p0;
            bVarArr = gVar2.f11729q0;
            i11 = 2;
        }
        int i17 = 0;
        while (i17 < i10) {
            b bVar = bVarArr[i17];
            boolean z16 = bVar.f11683q;
            f fVar4 = bVar.f11669a;
            int i18 = 1;
            int i19 = 8;
            if (z16) {
                i12 = i17;
                i13 = i10;
                z10 = true;
            } else {
                int i20 = bVar.f11678l;
                int i21 = i20 * 2;
                f fVar5 = fVar4;
                f fVar6 = fVar5;
                boolean z17 = false;
                while (!z17) {
                    bVar.f11675i += i18;
                    fVar5.d0[i20] = null;
                    fVar5.f11696c0[i20] = null;
                    int i22 = fVar5.X;
                    d[] dVarArr3 = fVar5.G;
                    if (i22 != i19) {
                        fVar5.i(i20);
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                        dVarArr3[i21].c();
                        int i23 = i21 + 1;
                        dVarArr3[i23].c();
                        dVarArr3[i21].c();
                        dVarArr3[i23].c();
                        if (bVar.f11670b == null) {
                            bVar.f11670b = fVar5;
                        }
                        bVar.d = fVar5;
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = fVar5.J[i20];
                        if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour) {
                            int i24 = fVar5.f11706l[i20];
                            z15 = z17;
                            if (i24 == 0 || i24 == 3 || i24 == 2) {
                                bVar.f11676j++;
                                float f10 = fVar5.f11695b0[i20];
                                if (f10 > 0.0f) {
                                    bVar.f11677k += f10;
                                }
                                if (fVar5.X != 8 && constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour && (i24 == 0 || i24 == 3)) {
                                    if (f10 < 0.0f) {
                                        bVar.f11680n = true;
                                    } else {
                                        bVar.f11681o = true;
                                    }
                                    if (bVar.f11674h == null) {
                                        bVar.f11674h = new ArrayList();
                                    }
                                    bVar.f11674h.add(fVar5);
                                }
                                if (bVar.f11672f == null) {
                                    bVar.f11672f = fVar5;
                                }
                                f fVar7 = bVar.f11673g;
                                if (fVar7 != null) {
                                    fVar7.f11696c0[i20] = fVar5;
                                }
                                bVar.f11673g = fVar5;
                            } else {
                                i17 = i17;
                            }
                            if (i20 == 0) {
                                if (fVar5.f11704j == 0 && fVar5.f11707m == 0) {
                                    int i25 = fVar5.f11708n;
                                }
                            } else if (fVar5.f11705k == 0 && fVar5.f11710p == 0) {
                                int i26 = fVar5.f11711q;
                            }
                        } else {
                            z15 = z17;
                            i17 = i17;
                            i10 = i10;
                        }
                    } else {
                        z15 = z17;
                        i17 = i17;
                        i10 = i10;
                    }
                    f fVar8 = fVar6;
                    if (fVar8 != fVar5) {
                        fVar8.d0[i20] = fVar5;
                    }
                    d dVar7 = dVarArr3[i21 + 1].d;
                    if (dVar7 != null) {
                        fVar3 = dVar7.f11686b;
                        d dVar8 = fVar3.G[i21].d;
                        if (dVar8 == null || dVar8.f11686b != fVar5) {
                            fVar3 = null;
                        }
                    } else {
                        fVar3 = null;
                    }
                    if (fVar3 != null) {
                        z17 = z15;
                    } else {
                        fVar3 = fVar5;
                        z17 = true;
                    }
                    fVar6 = fVar5;
                    i17 = i17;
                    i10 = i10;
                    i19 = 8;
                    fVar5 = fVar3;
                    i18 = 1;
                }
                i12 = i17;
                i13 = i10;
                f fVar9 = bVar.f11670b;
                if (fVar9 != null) {
                    fVar9.G[i21].c();
                }
                f fVar10 = bVar.d;
                if (fVar10 != null) {
                    fVar10.G[i21 + 1].c();
                }
                bVar.c = fVar5;
                if (i20 == 0 && bVar.f11679m) {
                    bVar.f11671e = fVar5;
                } else {
                    bVar.f11671e = fVar4;
                }
                bVar.f11682p = bVar.f11681o && bVar.f11680n;
                z10 = true;
            }
            bVar.f11683q = z10;
            f fVar11 = bVar.c;
            f fVar12 = bVar.f11670b;
            f fVar13 = bVar.d;
            f fVar14 = bVar.f11671e;
            float f11 = bVar.f11677k;
            boolean z18 = gVar2.J[i9] == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
            if (i9 == 0) {
                int i27 = fVar14.Z;
                boolean z19 = i27 == 0;
                boolean z20 = i27 == 1;
                z11 = i27 == 2;
                z12 = z20;
                z13 = z19;
            } else {
                int i28 = fVar14.f11693a0;
                boolean z21 = i28 == 0;
                boolean z22 = i28 == 1;
                z11 = i28 == 2;
                z12 = z22;
                z13 = z21;
            }
            boolean z23 = false;
            while (true) {
                dVarArr = gVar2.G;
                f3 = f11;
                if (z23) {
                    break;
                }
                d dVar9 = fVar4.G[i11];
                int i29 = z11 ? 1 : 4;
                int iC = dVar9.c();
                boolean z24 = z23;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = fVar4.J[i9];
                b[] bVarArr2 = bVarArr;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                boolean z25 = constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour4 && fVar4.f11706l[i9] == 0;
                d dVar10 = dVar9.d;
                if (dVar10 != null && fVar4 != fVar4) {
                    iC = dVar10.c() + iC;
                }
                int i30 = iC;
                if (z11 && fVar4 != fVar4 && fVar4 != fVar12) {
                    i29 = 5;
                }
                d dVar11 = dVar9.d;
                if (dVar11 != null) {
                    if (fVar4 == fVar12) {
                        eVar.f(dVar9.f11689g, dVar11.f11689g, i30, 6);
                    } else {
                        eVar.f(dVar9.f11689g, dVar11.f11689g, i30, 8);
                    }
                    eVar.e(dVar9.f11689g, dVar9.d.f11689g, i30, (!z25 || z11) ? i29 : 5);
                } else {
                    bVar = bVar;
                    fVar12 = fVar12;
                }
                d[] dVarArr4 = fVar4.G;
                if (z18) {
                    if (fVar4.X == 8 || fVar4.J[i9] != constraintWidget$DimensionBehaviour4) {
                        i16 = 0;
                    } else {
                        i16 = 0;
                        eVar.f(dVarArr4[i11 + 1].f11689g, dVarArr4[i11].f11689g, 0, 5);
                    }
                    eVar.f(dVarArr4[i11].f11689g, dVarArr[i11].f11689g, i16, 8);
                }
                d dVar12 = dVarArr4[i11 + 1].d;
                if (dVar12 != null) {
                    fVar2 = dVar12.f11686b;
                    d dVar13 = fVar2.G[i11].d;
                    if (dVar13 == null || dVar13.f11686b != fVar4) {
                        fVar2 = null;
                    }
                } else {
                    fVar2 = null;
                }
                if (fVar2 != null) {
                    fVar4 = fVar2;
                    z23 = z24;
                } else {
                    z23 = true;
                }
                f11 = f3;
                fVar4 = fVar4;
                bVarArr = bVarArr2;
                fVar14 = fVar14;
                fVar12 = fVar12;
                bVar = bVar;
            }
            b bVar2 = bVar;
            f fVar15 = fVar14;
            f fVar16 = fVar4;
            f fVar17 = fVar12;
            b[] bVarArr3 = bVarArr;
            if (fVar13 != null) {
                int i31 = i11 + 1;
                if (fVar11.G[i31].d != null) {
                    d dVar14 = fVar13.G[i31];
                    if (fVar13.J[i9] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && fVar13.f11706l[i9] == 0 && !z11) {
                        d dVar15 = dVar14.d;
                        if (dVar15.f11686b == gVar2) {
                            eVar.e(dVar14.f11689g, dVar15.f11689g, -dVar14.c(), 5);
                        } else if (z11) {
                            dVar6 = dVar14.d;
                            if (dVar6.f11686b == gVar2) {
                                eVar.e(dVar14.f11689g, dVar6.f11689g, -dVar14.c(), 4);
                            }
                        }
                    } else if (z11) {
                        dVar6 = dVar14.d;
                        if (dVar6.f11686b == gVar2) {
                            eVar.e(dVar14.f11689g, dVar6.f11689g, -dVar14.c(), 4);
                        }
                    }
                    eVar.g(dVar14.f11689g, fVar11.G[i31].d.f11689g, -dVar14.c(), 6);
                }
            }
            if (z18) {
                int i32 = i11 + 1;
                m.i iVar7 = dVarArr[i32].f11689g;
                d dVar16 = fVar11.G[i32];
                eVar.f(iVar7, dVar16.f11689g, dVar16.c(), 8);
            }
            ArrayList arrayList = bVar2.f11674h;
            if (arrayList != null && (size = arrayList.size()) > 1) {
                float f12 = (!bVar2.f11680n || bVar2.f11682p) ? f3 : bVar2.f11676j;
                f fVar18 = null;
                int i33 = 0;
                float f13 = 0.0f;
                while (i33 < size) {
                    f fVar19 = (f) arrayList.get(i33);
                    float f14 = fVar19.f11695b0[i9];
                    d[] dVarArr5 = fVar19.G;
                    if (f14 < 0.0f) {
                        if (bVar2.f11682p) {
                            m.i iVar8 = dVarArr5[i11 + 1].f11689g;
                            m.i iVar9 = dVarArr5[i11].f11689g;
                            z14 = false;
                            eVar.e(iVar8, iVar9, 0, 4);
                        } else {
                            f14 = 1.0f;
                        }
                        arrayList = arrayList;
                        size = size;
                        i33++;
                        size = size;
                        arrayList = arrayList;
                    }
                    if (f14 == 0.0f) {
                        m.i iVar10 = dVarArr5[i11 + 1].f11689g;
                        m.i iVar11 = dVarArr5[i11].f11689g;
                        z14 = false;
                        eVar.e(iVar10, iVar11, 0, 8);
                        arrayList = arrayList;
                        size = size;
                    } else {
                        if (fVar18 != null) {
                            d[] dVarArr6 = fVar18.G;
                            m.i iVar12 = dVarArr6[i11].f11689g;
                            int i34 = i11 + 1;
                            m.i iVar13 = dVarArr6[i34].f11689g;
                            m.i iVar14 = dVarArr5[i11].f11689g;
                            m.i iVar15 = dVarArr5[i34].f11689g;
                            m.c cVarK = eVar.k();
                            cVarK.f11477b = 0.0f;
                            if (f12 == 0.0f || f13 == f14) {
                                cVarK.d.f(iVar12, 1.0f);
                                cVarK.d.f(iVar13, -1.0f);
                                cVarK.d.f(iVar15, 1.0f);
                                cVarK.d.f(iVar14, -1.0f);
                            } else if (f13 == 0.0f) {
                                cVarK.d.f(iVar12, 1.0f);
                                cVarK.d.f(iVar13, -1.0f);
                            } else if (f14 == 0.0f) {
                                cVarK.d.f(iVar14, 1.0f);
                                cVarK.d.f(iVar15, -1.0f);
                            } else {
                                float f15 = (f13 / f12) / (f14 / f12);
                                cVarK.d.f(iVar12, 1.0f);
                                cVarK.d.f(iVar13, -1.0f);
                                cVarK.d.f(iVar15, f15);
                                cVarK.d.f(iVar14, -f15);
                            }
                            eVar.c(cVarK);
                        } else {
                            f14 = f14;
                        }
                        f13 = f14;
                        fVar18 = fVar19;
                    }
                    i33++;
                    size = size;
                    arrayList = arrayList;
                }
            }
            if (fVar17 != null) {
                fVar = fVar17;
                if (fVar == fVar13 || z11) {
                    d dVar17 = fVar16.G[i11];
                    int i35 = i11 + 1;
                    d dVar18 = fVar11.G[i35];
                    d dVar19 = dVar17.d;
                    m.i iVar16 = dVar19 != null ? dVar19.f11689g : null;
                    d dVar20 = dVar18.d;
                    m.i iVar17 = dVar20 != null ? dVar20.f11689g : null;
                    d dVar21 = fVar.G[i11];
                    d dVar22 = fVar13.G[i35];
                    if (iVar16 == null || iVar17 == null) {
                        i12 = i12;
                    } else {
                        i12 = i12;
                        eVar.b(dVar21.f11689g, iVar16, dVar21.c(), i9 == 0 ? fVar15.U : fVar15.V, iVar17, dVar22.f11689g, dVar22.c(), 7);
                    }
                }
                if ((z13 || z12) && fVar != null && fVar != fVar13) {
                    dVarArr2 = fVar.G;
                    d dVar23 = dVarArr2[i11];
                    i14 = i11 + 1;
                    dVar = fVar13.G[i14];
                    dVar2 = dVar23.d;
                    if (dVar2 != null) {
                        iVar = dVar2.f11689g;
                    } else {
                        iVar = null;
                    }
                    dVar3 = dVar.d;
                    if (dVar3 != null) {
                        iVar2 = dVar3.f11689g;
                    } else {
                        iVar2 = null;
                    }
                    if (fVar11 != fVar13) {
                        d dVar24 = fVar11.G[i14].d;
                        iVar2 = dVar24 != null ? dVar24.f11689g : null;
                    }
                    if (fVar == fVar13) {
                        dVar = dVarArr2[i14];
                    }
                    if (iVar == null && iVar2 != null) {
                        eVar.b(dVar23.f11689g, iVar, dVar23.c(), 0.5f, iVar2, dVar.f11689g, fVar13.G[i14].c(), 5);
                    }
                }
                i17 = i12 + 1;
                gVar2 = gVar;
                i10 = i13;
                bVarArr = bVarArr3;
            } else {
                fVar = fVar17;
            }
            if (!z13 || fVar == null) {
                int i36 = 8;
                if (z12 && fVar != null) {
                    int i37 = bVar2.f11676j;
                    boolean z26 = i37 > 0 && bVar2.f11675i == i37;
                    f fVar20 = fVar;
                    f fVar21 = fVar20;
                    while (fVar20 != null) {
                        f fVar22 = fVar20.d0[i9];
                        while (fVar22 != null && fVar22.X == i36) {
                            fVar22 = fVar22.d0[i9];
                        }
                        if (fVar20 == fVar || fVar20 == fVar13 || fVar22 == null) {
                            fVar21 = fVar21;
                            i15 = i36;
                        } else {
                            f fVar23 = fVar22 == fVar13 ? null : fVar22;
                            d[] dVarArr7 = fVar20.G;
                            d dVar25 = dVarArr7[i11];
                            m.i iVar18 = dVar25.f11689g;
                            int i38 = i11 + 1;
                            m.i iVar19 = fVar21.G[i38].f11689g;
                            int iC2 = dVar25.c();
                            int iC3 = dVarArr7[i38].c();
                            if (fVar23 != null) {
                                dVar4 = fVar23.G[i11];
                                iVar4 = dVar4.f11689g;
                                d dVar26 = dVar4.d;
                                iVar3 = dVar26 != null ? dVar26.f11689g : null;
                            } else {
                                d dVar27 = fVar13.G[i11];
                                m.i iVar20 = dVar27 != null ? dVar27.f11689g : null;
                                iVar3 = dVarArr7[i38].f11689g;
                                dVar4 = dVar27;
                                iVar4 = iVar20;
                            }
                            int iC4 = dVar4 != null ? dVar4.c() + iC3 : iC3;
                            int iC5 = fVar21.G[i38].c() + iC2;
                            int i39 = z26 ? 8 : 4;
                            if (iVar18 == null || iVar19 == null || iVar4 == null || iVar3 == null) {
                                i15 = 8;
                            } else {
                                i15 = 8;
                                eVar.b(iVar18, iVar19, iC5, 0.5f, iVar4, iVar3, iC4, i39);
                            }
                            fVar22 = fVar23;
                        }
                        if (fVar20.X != i15) {
                            fVar21 = fVar20;
                        }
                        fVar20 = fVar22;
                        i36 = i15;
                        fVar21 = fVar21;
                    }
                    d dVar28 = fVar.G[i11];
                    d dVar29 = fVar16.G[i11].d;
                    int i40 = i11 + 1;
                    d dVar30 = fVar13.G[i40];
                    d dVar31 = fVar11.G[i40].d;
                    if (dVar29 != null) {
                        if (fVar != fVar13) {
                            eVar.e(dVar28.f11689g, dVar29.f11689g, dVar28.c(), 5);
                        } else if (dVar31 != null) {
                            eVar.b(dVar28.f11689g, dVar29.f11689g, dVar28.c(), 0.5f, dVar30.f11689g, dVar31.f11689g, dVar30.c(), 5);
                        }
                    }
                    if (dVar31 != null && fVar != fVar13) {
                        eVar.e(dVar30.f11689g, dVar31.f11689g, -dVar30.c(), 5);
                    }
                }
            } else {
                int i41 = bVar2.f11676j;
                boolean z27 = i41 > 0 && bVar2.f11675i == i41;
                f fVar24 = fVar;
                f fVar25 = fVar24;
                while (fVar25 != null) {
                    f fVar26 = fVar25.d0[i9];
                    while (fVar26 != null && fVar26.X == 8) {
                        fVar26 = fVar26.d0[i9];
                    }
                    if (fVar26 != null || fVar25 == fVar13) {
                        d[] dVarArr8 = fVar25.G;
                        d dVar32 = dVarArr8[i11];
                        m.i iVar21 = dVar32.f11689g;
                        d dVar33 = dVar32.d;
                        m.i iVar22 = dVar33 != null ? dVar33.f11689g : null;
                        if (fVar24 != fVar25) {
                            iVar22 = fVar24.G[i11 + 1].f11689g;
                        } else if (fVar25 == fVar && fVar24 == fVar25) {
                            d dVar34 = fVar16.G[i11].d;
                            iVar22 = dVar34 != null ? dVar34.f11689g : null;
                        }
                        int iC6 = dVar32.c();
                        int i42 = i11 + 1;
                        int iC7 = dVarArr8[i42].c();
                        if (fVar26 != null) {
                            dVar5 = fVar26.G[i11];
                            iVar5 = dVar5.f11689g;
                            iVar6 = dVarArr8[i42].f11689g;
                        } else {
                            dVar5 = fVar11.G[i42].d;
                            iVar5 = dVar5 != null ? dVar5.f11689g : null;
                            iVar6 = dVarArr8[i42].f11689g;
                        }
                        m.i iVar23 = iVar6;
                        if (dVar5 != null) {
                            iC7 = dVar5.c() + iC7;
                        }
                        if (fVar24 != null) {
                            iC6 += fVar24.G[i42].c();
                        }
                        if (iVar21 != null && iVar22 != null && iVar5 != null && iVar23 != null) {
                            int iC8 = fVar25 == fVar ? fVar.G[i11].c() : iC6;
                            if (fVar25 == fVar13) {
                                iC7 = fVar13.G[i42].c();
                            }
                            eVar.b(iVar21, iVar22, iC8, 0.5f, iVar5, iVar23, iC7, z27 ? 8 : 5);
                        }
                    }
                    if (fVar25.X != 8) {
                        fVar24 = fVar25;
                    }
                    fVar25 = fVar26;
                    fVar24 = fVar24;
                    fVar16 = fVar16;
                }
            }
            if (z13) {
                dVarArr2 = fVar.G;
                d dVar210 = dVarArr2[i11];
                i14 = i11 + 1;
                dVar = fVar13.G[i14];
                dVar2 = dVar210.d;
                if (dVar2 != null) {
                    iVar = dVar2.f11689g;
                } else {
                    iVar = null;
                }
                dVar3 = dVar.d;
                if (dVar3 != null) {
                    iVar2 = dVar3.f11689g;
                } else {
                    iVar2 = null;
                }
                if (fVar11 != fVar13) {
                    d dVar211 = fVar11.G[i14].d;
                    iVar2 = dVar211 != null ? dVar211.f11689g : null;
                }
                if (fVar == fVar13) {
                    dVar = dVarArr2[i14];
                }
                if (iVar == null) {
                }
            } else {
                dVarArr2 = fVar.G;
                d dVar212 = dVarArr2[i11];
                i14 = i11 + 1;
                dVar = fVar13.G[i14];
                dVar2 = dVar212.d;
                if (dVar2 != null) {
                    iVar = dVar2.f11689g;
                } else {
                    iVar = null;
                }
                dVar3 = dVar.d;
                if (dVar3 != null) {
                    iVar2 = dVar3.f11689g;
                } else {
                    iVar2 = null;
                }
                if (fVar11 != fVar13) {
                    d dVar213 = fVar11.G[i14].d;
                    iVar2 = dVar213 != null ? dVar213.f11689g : null;
                }
                if (fVar == fVar13) {
                    dVar = dVarArr2[i14];
                }
                if (iVar == null) {
                }
            }
            i17 = i12 + 1;
            gVar2 = gVar;
            i10 = i13;
            bVarArr = bVarArr3;
        }
    }
}
