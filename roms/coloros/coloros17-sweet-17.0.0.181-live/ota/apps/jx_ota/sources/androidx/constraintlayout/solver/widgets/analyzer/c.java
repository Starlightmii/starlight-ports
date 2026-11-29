package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class c extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f1148k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1149l;

    public c(n.f fVar, int i9) {
        n.f fVar2;
        super(fVar);
        this.f1148k = new ArrayList();
        this.f1178f = i9;
        n.f fVar3 = this.f1176b;
        n.f fVarL = fVar3.l(i9);
        while (true) {
            n.f fVar4 = fVarL;
            fVar2 = fVar3;
            fVar3 = fVar4;
            if (fVar3 == null) {
                break;
            } else {
                fVarL = fVar3.l(this.f1178f);
            }
        }
        this.f1176b = fVar2;
        int i10 = this.f1178f;
        p pVar = i10 == 0 ? fVar2.d : i10 == 1 ? fVar2.f11697e : null;
        ArrayList<p> arrayList = this.f1148k;
        arrayList.add(pVar);
        n.f fVarK = fVar2.k(this.f1178f);
        while (fVarK != null) {
            int i11 = this.f1178f;
            arrayList.add(i11 == 0 ? fVarK.d : i11 == 1 ? fVarK.f11697e : null);
            fVarK = fVarK.k(this.f1178f);
        }
        for (p pVar2 : arrayList) {
            int i12 = this.f1178f;
            if (i12 == 0) {
                pVar2.f1176b.f11694b = this;
            } else if (i12 == 1) {
                pVar2.f1176b.c = this;
            }
        }
        if (this.f1178f == 0 && ((n.g) this.f1176b.K).f11724k0 && arrayList.size() > 1) {
            this.f1176b = ((p) arrayList.get(arrayList.size() - 1)).f1176b;
        }
        this.f1149l = this.f1178f == 0 ? this.f1176b.Z : this.f1176b.f11693a0;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x01c4 A[PHI: r2 r25
      0x01c4: PHI (r2v43 int) = (r2v39 int), (r2v48 int) binds: [B:120:0x01c2, B:111:0x01a2] A[DONT_GENERATE, DONT_INLINE]
      0x01c4: PHI (r25v1 float) = (r25v0 float), (r25v3 float) binds: [B:120:0x01c2, B:111:0x01a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:304:0x00e8 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:66:0x00da  */
    /* JADX WARN: Code duplicated, block: B:67:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:93:0x0156  */
    @Override // androidx.constraintlayout.solver.widgets.analyzer.d
    public final void a(d dVar) {
        int i9;
        int i10;
        ArrayList arrayList;
        int i11;
        int i12;
        int i13;
        int i14;
        float f3;
        int i15;
        boolean z10;
        ArrayList arrayList2;
        int i16;
        int i17;
        int i18;
        int i19;
        float f10;
        int iMax;
        int i20;
        int i21;
        float f11;
        f fVar = this.f1180h;
        if (fVar.f1163j) {
            f fVar2 = this.f1181i;
            if (fVar2.f1163j) {
                n.f fVar3 = this.f1176b.K;
                boolean z11 = (fVar3 == null || !(fVar3 instanceof n.g)) ? false : ((n.g) fVar3).f11724k0;
                int i22 = fVar2.f1160g - fVar.f1160g;
                ArrayList arrayList3 = this.f1148k;
                int size = arrayList3.size();
                int i23 = 0;
                while (true) {
                    i9 = -1;
                    i10 = 8;
                    if (i23 >= size) {
                        i23 = -1;
                        break;
                    } else if (((p) arrayList3.get(i23)).f1176b.X != 8) {
                        break;
                    } else {
                        i23++;
                    }
                }
                int i24 = size - 1;
                for (int i25 = i24; i25 >= 0; i25--) {
                    if (((p) arrayList3.get(i25)).f1176b.X != 8) {
                        i9 = i25;
                        break;
                    }
                }
                int i26 = 0;
                while (true) {
                    if (i26 >= 2) {
                        arrayList = arrayList3;
                        i11 = i23;
                        i12 = 0;
                        i13 = 0;
                        i14 = 0;
                        f3 = 0.0f;
                        break;
                    }
                    int i27 = 0;
                    i14 = 0;
                    int i28 = 0;
                    int i29 = 0;
                    f3 = 0.0f;
                    while (i27 < size) {
                        p pVar = (p) arrayList3.get(i27);
                        n.f fVar4 = pVar.f1176b;
                        ArrayList arrayList4 = arrayList3;
                        if (fVar4.X == i10) {
                            i20 = i23;
                        } else {
                            i29++;
                            if (i27 > 0 && i27 >= i23) {
                                i14 += pVar.f1180h.f1159f;
                            }
                            g gVar = pVar.f1177e;
                            int i30 = gVar.f1160g;
                            i20 = i23;
                            boolean z12 = pVar.d != ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                            if (z12) {
                                int i31 = this.f1178f;
                                if (i31 == 0 && !fVar4.d.f1177e.f1163j) {
                                    return;
                                }
                                if (i31 == 1 && !fVar4.f11697e.f1177e.f1163j) {
                                    return;
                                }
                            } else {
                                if (pVar.f1175a == 1 && i26 == 0) {
                                    i21 = gVar.f1166m;
                                    i28++;
                                } else {
                                    if (gVar.f1163j) {
                                        i21 = i30;
                                    }
                                    if (z12) {
                                        i14 += i21;
                                    } else {
                                        i28++;
                                        f11 = fVar4.f11695b0[this.f1178f];
                                        if (f11 >= 0.0f) {
                                            f3 += f11;
                                        }
                                    }
                                    if (i27 >= i24 && i27 < i9) {
                                        i14 += -pVar.f1181i.f1159f;
                                    }
                                }
                                z12 = true;
                                if (z12) {
                                    i28++;
                                    f11 = fVar4.f11695b0[this.f1178f];
                                    if (f11 >= 0.0f) {
                                        f3 += f11;
                                    }
                                } else {
                                    i14 += i21;
                                }
                                if (i27 >= i24) {
                                }
                            }
                            i21 = i30;
                            if (z12) {
                                i28++;
                                f11 = fVar4.f11695b0[this.f1178f];
                                if (f11 >= 0.0f) {
                                    f3 += f11;
                                }
                            } else {
                                i14 += i21;
                            }
                            if (i27 >= i24) {
                            }
                        }
                        i27++;
                        arrayList3 = arrayList4;
                        i23 = i20;
                        i10 = 8;
                    }
                    arrayList = arrayList3;
                    i11 = i23;
                    if (i14 < i22 || i28 == 0) {
                        i12 = i28;
                        i13 = i29;
                        break;
                    } else {
                        i26++;
                        arrayList3 = arrayList;
                        i23 = i11;
                        i10 = 8;
                    }
                }
                int i32 = fVar.f1160g;
                if (z11) {
                    i32 = fVar2.f1160g;
                }
                if (i14 > i22) {
                    i32 = z11 ? i32 + ((int) (((i14 - i22) / 2.0f) + 0.5f)) : i32 - ((int) (((i14 - i22) / 2.0f) + 0.5f));
                }
                if (i12 > 0) {
                    float f12 = i22 - i14;
                    int i33 = (int) ((f12 / i12) + 0.5f);
                    int i34 = 0;
                    int i35 = 0;
                    while (i34 < size) {
                        ArrayList arrayList5 = arrayList;
                        p pVar2 = (p) arrayList5.get(i34);
                        int i36 = i33;
                        n.f fVar5 = pVar2.f1176b;
                        int i37 = i14;
                        int i38 = i32;
                        if (fVar5.X != 8 && pVar2.d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                            g gVar2 = pVar2.f1177e;
                            if (gVar2.f1163j) {
                                z11 = z11;
                                f10 = f12;
                            } else {
                                int i39 = f3 > 0.0f ? (int) (((fVar5.f11695b0[this.f1178f] * f12) / f3) + 0.5f) : i36;
                                if (this.f1178f == 0) {
                                    int i40 = fVar5.f11708n;
                                    f10 = f12;
                                    iMax = Math.max(fVar5.f11707m, pVar2.f1175a == 1 ? Math.min(i39, gVar2.f1166m) : i39);
                                    if (i40 > 0) {
                                        iMax = Math.min(i40, iMax);
                                    }
                                    if (iMax != i39) {
                                        i35++;
                                        i39 = iMax;
                                    }
                                } else {
                                    f10 = f12;
                                    int i41 = fVar5.f11711q;
                                    iMax = Math.max(fVar5.f11710p, pVar2.f1175a == 1 ? Math.min(i39, gVar2.f1166m) : i39);
                                    if (i41 > 0) {
                                        iMax = Math.min(i41, iMax);
                                    }
                                    if (iMax != i39) {
                                        i35++;
                                        i39 = iMax;
                                    }
                                }
                                gVar2.d(i39);
                            }
                        } else {
                            z11 = z11;
                            f10 = f12;
                        }
                        i34++;
                        i33 = i36;
                        i14 = i37;
                        i32 = i38;
                        z11 = z11;
                        f12 = f10;
                        arrayList = arrayList5;
                    }
                    i15 = i32;
                    z10 = z11;
                    arrayList2 = arrayList;
                    int i42 = i14;
                    if (i35 > 0) {
                        i12 -= i35;
                        int i43 = 0;
                        i14 = 0;
                        while (i43 < size) {
                            p pVar3 = (p) arrayList2.get(i43);
                            if (pVar3.f1176b.X == 8) {
                                i19 = i11;
                            } else {
                                i19 = i11;
                                if (i43 > 0 && i43 >= i19) {
                                    i14 += pVar3.f1180h.f1159f;
                                }
                                i14 += pVar3.f1177e.f1160g;
                                if (i43 < i24 && i43 < i9) {
                                    i14 += -pVar3.f1181i.f1159f;
                                }
                            }
                            i43++;
                            i11 = i19;
                        }
                        i16 = i11;
                    } else {
                        i16 = i11;
                        i14 = i42;
                    }
                    i18 = 2;
                    if (this.f1149l == 2 && i35 == 0) {
                        i17 = 0;
                        this.f1149l = 0;
                    } else {
                        i17 = 0;
                    }
                } else {
                    i15 = i32;
                    z10 = z11;
                    arrayList2 = arrayList;
                    i16 = i11;
                    i17 = 0;
                    i18 = 2;
                }
                if (i14 > i22) {
                    this.f1149l = i18;
                }
                if (i13 > 0 && i12 == 0 && i16 == i9) {
                    this.f1149l = i18;
                }
                int i44 = this.f1149l;
                if (i44 == 1) {
                    int i45 = i13 > 1 ? (i22 - i14) / (i13 - 1) : i13 == 1 ? (i22 - i14) / 2 : i17;
                    if (i12 > 0) {
                        i45 = i17;
                    }
                    int i46 = i15;
                    for (int i47 = i17; i47 < size; i47++) {
                        p pVar4 = (p) arrayList2.get(z10 ? size - (i47 + 1) : i47);
                        int i48 = pVar4.f1176b.X;
                        f fVar6 = pVar4.f1181i;
                        f fVar7 = pVar4.f1180h;
                        if (i48 == 8) {
                            fVar7.d(i46);
                            fVar6.d(i46);
                        } else {
                            if (i47 > 0) {
                                i46 = z10 ? i46 - i45 : i46 + i45;
                            }
                            if (i47 > 0 && i47 >= i16) {
                                i46 = z10 ? i46 - fVar7.f1159f : i46 + fVar7.f1159f;
                            }
                            if (z10) {
                                fVar6.d(i46);
                            } else {
                                fVar7.d(i46);
                            }
                            g gVar3 = pVar4.f1177e;
                            int i49 = gVar3.f1160g;
                            if (pVar4.d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && pVar4.f1175a == 1) {
                                i49 = gVar3.f1166m;
                            }
                            i46 = z10 ? i46 - i49 : i46 + i49;
                            if (z10) {
                                fVar7.d(i46);
                            } else {
                                fVar6.d(i46);
                            }
                            pVar4.f1179g = true;
                            if (i47 < i24 && i47 < i9) {
                                i46 = z10 ? i46 - (-fVar6.f1159f) : i46 + (-fVar6.f1159f);
                            }
                        }
                    }
                    return;
                }
                if (i44 == 0) {
                    int i50 = (i22 - i14) / (i13 + 1);
                    if (i12 > 0) {
                        i50 = i17;
                    }
                    int i51 = i15;
                    for (int i52 = i17; i52 < size; i52++) {
                        p pVar5 = (p) arrayList2.get(z10 ? size - (i52 + 1) : i52);
                        int i53 = pVar5.f1176b.X;
                        f fVar8 = pVar5.f1181i;
                        f fVar9 = pVar5.f1180h;
                        if (i53 == 8) {
                            fVar9.d(i51);
                            fVar8.d(i51);
                        } else {
                            int i54 = z10 ? i51 - i50 : i51 + i50;
                            if (i52 > 0 && i52 >= i16) {
                                i54 = z10 ? i54 - fVar9.f1159f : i54 + fVar9.f1159f;
                            }
                            if (z10) {
                                fVar8.d(i54);
                            } else {
                                fVar9.d(i54);
                            }
                            g gVar4 = pVar5.f1177e;
                            int iMin = gVar4.f1160g;
                            if (pVar5.d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && pVar5.f1175a == 1) {
                                iMin = Math.min(iMin, gVar4.f1166m);
                            }
                            i51 = z10 ? i54 - iMin : i54 + iMin;
                            if (z10) {
                                fVar9.d(i51);
                            } else {
                                fVar8.d(i51);
                            }
                            if (i52 < i24 && i52 < i9) {
                                i51 = z10 ? i51 - (-fVar8.f1159f) : i51 + (-fVar8.f1159f);
                            }
                        }
                    }
                    return;
                }
                if (i44 == 2) {
                    int i55 = this.f1178f;
                    n.f fVar10 = this.f1176b;
                    float f13 = i55 == 0 ? fVar10.U : fVar10.V;
                    if (z10) {
                        f13 = 1.0f - f13;
                    }
                    int i56 = (int) (((i22 - i14) * f13) + 0.5f);
                    if (i56 < 0 || i12 > 0) {
                        i56 = i17;
                    }
                    int i57 = z10 ? i15 - i56 : i15 + i56;
                    for (int i58 = i17; i58 < size; i58++) {
                        p pVar6 = (p) arrayList2.get(z10 ? size - (i58 + 1) : i58);
                        int i59 = pVar6.f1176b.X;
                        f fVar11 = pVar6.f1181i;
                        f fVar12 = pVar6.f1180h;
                        if (i59 == 8) {
                            fVar12.d(i57);
                            fVar11.d(i57);
                        } else {
                            if (i58 > 0 && i58 >= i16) {
                                i57 = z10 ? i57 - fVar12.f1159f : i57 + fVar12.f1159f;
                            }
                            if (z10) {
                                fVar11.d(i57);
                            } else {
                                fVar12.d(i57);
                            }
                            g gVar5 = pVar6.f1177e;
                            int i60 = gVar5.f1160g;
                            if (pVar6.d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && pVar6.f1175a == 1) {
                                i60 = gVar5.f1166m;
                            }
                            i57 = z10 ? i57 - i60 : i57 + i60;
                            if (z10) {
                                fVar12.d(i57);
                            } else {
                                fVar11.d(i57);
                            }
                            if (i58 < i24 && i58 < i9) {
                                i57 = z10 ? i57 - (-fVar11.f1159f) : i57 + (-fVar11.f1159f);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.p
    public final void d() {
        ArrayList arrayList = this.f1148k;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((p) it.next()).d();
        }
        int size = arrayList.size();
        if (size < 1) {
            return;
        }
        n.f fVar = ((p) arrayList.get(0)).f1176b;
        n.f fVar2 = ((p) arrayList.get(size - 1)).f1176b;
        int i9 = this.f1178f;
        f fVar3 = this.f1181i;
        f fVar4 = this.f1180h;
        if (i9 == 0) {
            n.d dVar = fVar.f11718y;
            n.d dVar2 = fVar2.A;
            f fVarI = p.i(dVar, 0);
            int iC = dVar.c();
            n.f fVarM = m();
            if (fVarM != null) {
                iC = fVarM.f11718y.c();
            }
            if (fVarI != null) {
                p.b(fVar4, fVarI, iC);
            }
            f fVarI2 = p.i(dVar2, 0);
            int iC2 = dVar2.c();
            n.f fVarN = n();
            if (fVarN != null) {
                iC2 = fVarN.A.c();
            }
            if (fVarI2 != null) {
                p.b(fVar3, fVarI2, -iC2);
            }
        } else {
            n.d dVar3 = fVar.f11719z;
            n.d dVar4 = fVar2.B;
            f fVarI3 = p.i(dVar3, 1);
            int iC3 = dVar3.c();
            n.f fVarM2 = m();
            if (fVarM2 != null) {
                iC3 = fVarM2.f11719z.c();
            }
            if (fVarI3 != null) {
                p.b(fVar4, fVarI3, iC3);
            }
            f fVarI4 = p.i(dVar4, 1);
            int iC4 = dVar4.c();
            n.f fVarN2 = n();
            if (fVarN2 != null) {
                iC4 = fVarN2.B.c();
            }
            if (fVarI4 != null) {
                p.b(fVar3, fVarI4, -iC4);
            }
        }
        fVar4.f1156a = this;
        fVar3.f1156a = this;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.p
    public final void e() {
        int i9 = 0;
        while (true) {
            ArrayList arrayList = this.f1148k;
            if (i9 >= arrayList.size()) {
                return;
            }
            ((p) arrayList.get(i9)).e();
            i9++;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.p
    public final void f() {
        this.c = null;
        Iterator it = this.f1148k.iterator();
        while (it.hasNext()) {
            ((p) it.next()).f();
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.p
    public final long j() {
        ArrayList arrayList = this.f1148k;
        int size = arrayList.size();
        long j2 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            p pVar = (p) arrayList.get(i9);
            j2 = ((long) pVar.f1181i.f1159f) + pVar.j() + j2 + ((long) pVar.f1180h.f1159f);
        }
        return j2;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.p
    public final boolean k() {
        ArrayList arrayList = this.f1148k;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            if (!((p) arrayList.get(i9)).k()) {
                return false;
            }
        }
        return true;
    }

    public final n.f m() {
        int i9 = 0;
        while (true) {
            ArrayList arrayList = this.f1148k;
            if (i9 >= arrayList.size()) {
                return null;
            }
            n.f fVar = ((p) arrayList.get(i9)).f1176b;
            if (fVar.X != 8) {
                return fVar;
            }
            i9++;
        }
    }

    public final n.f n() {
        ArrayList arrayList = this.f1148k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            n.f fVar = ((p) arrayList.get(size)).f1176b;
            if (fVar.X != 8) {
                return fVar;
            }
        }
        return null;
    }

    public final String toString() {
        String strConcat = "ChainRun ".concat(this.f1178f == 0 ? "horizontal : " : "vertical : ");
        for (p pVar : this.f1148k) {
            strConcat = androidx.view.e.l(androidx.view.e.l(strConcat, "<") + pVar, "> ");
        }
        return strConcat;
    }
}
