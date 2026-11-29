package com.oplus.systemui.plugins.r8;

import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class V5 extends androidx.constraintlayout.solver.widgets.analyzer.f {
    public final ArrayList k;
    public int l;

    public V5(E7 e7, int i) {
        E7 e8;
        super(e7);
        this.k = new ArrayList();
        this.f = i;
        E7 e9 = this.b;
        E7 e7I = e9.i(i);
        while (true) {
            E7 e10 = e7I;
            e8 = e9;
            e9 = e10;
            if (e9 == null) {
                break;
            } else {
                e7I = e9.i(this.f);
            }
        }
        this.b = e8;
        int i2 = this.f;
        I8 i8 = i2 == 0 ? e8.d : i2 == 1 ? e8.e : null;
        ArrayList arrayList = this.k;
        arrayList.add(i8);
        E7 e7H = e8.h(this.f);
        while (e7H != null) {
            int i3 = this.f;
            arrayList.add(i3 == 0 ? e7H.d : i3 == 1 ? e7H.e : null);
            e7H = e7H.h(this.f);
        }
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            androidx.constraintlayout.solver.widgets.analyzer.f fVar = (androidx.constraintlayout.solver.widgets.analyzer.f) obj;
            int i5 = this.f;
            if (i5 == 0) {
                fVar.b.b = this;
            } else if (i5 == 1) {
                fVar.b.c = this;
            }
        }
        if (this.f == 0 && ((F7) this.b.J).h0 && arrayList.size() > 1) {
            this.b = ((androidx.constraintlayout.solver.widgets.analyzer.f) arrayList.get(arrayList.size() - 1)).b;
        }
        this.l = this.f == 0 ? this.b.Y : this.b.Z;
    }

    /* JADX WARN: Code duplicated, block: B:122:0x01c9 A[PHI: r1 r27
      0x01c9: PHI (r1v57 int) = (r1v55 int), (r1v60 int) binds: [B:121:0x01c7, B:112:0x01a7] A[DONT_GENERATE, DONT_INLINE]
      0x01c9: PHI (r27v1 int) = (r27v0 int), (r27v3 int) binds: [B:121:0x01c7, B:112:0x01a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:302:0x00f2 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ea A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:94:0x015d  */
    @Override // com.oplus.systemui.plugins.r8.I8
    public final void a(I8 i8) {
        int i;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        boolean z;
        float f;
        int i2;
        int i3;
        int i4;
        int i5;
        float f2;
        int i6;
        int i7;
        int i9;
        int i10;
        int i11;
        int iMax;
        int i12;
        int i13;
        float f3;
        androidx.constraintlayout.solver.widgets.analyzer.a aVar = this.h;
        if (aVar.j) {
            androidx.constraintlayout.solver.widgets.analyzer.a aVar2 = this.i;
            if (aVar2.j) {
                E7 e7 = this.b.J;
                boolean z2 = (e7 == null || !(e7 instanceof F7)) ? false : ((F7) e7).h0;
                int i14 = aVar2.g - aVar.g;
                ArrayList arrayList = this.k;
                int size = arrayList.size();
                int i15 = 0;
                while (true) {
                    i = -1;
                    if (i15 >= size) {
                        i15 = -1;
                        break;
                    } else if (((androidx.constraintlayout.solver.widgets.analyzer.f) arrayList.get(i15)).b.W != 8) {
                        break;
                    } else {
                        i15++;
                    }
                }
                int i16 = size - 1;
                for (int i17 = i16; i17 >= 0; i17--) {
                    if (((androidx.constraintlayout.solver.widgets.analyzer.f) arrayList.get(i17)).b.W != 8) {
                        i = i17;
                        break;
                    }
                }
                int i18 = 0;
                while (true) {
                    constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.d;
                    if (i18 >= 2) {
                        z = z2;
                        f = 0.0f;
                        i2 = 0;
                        i3 = 0;
                        i4 = 0;
                        break;
                    }
                    f = 0.0f;
                    int i19 = 0;
                    i4 = 0;
                    int i20 = 0;
                    int i21 = 0;
                    while (i19 < size) {
                        androidx.constraintlayout.solver.widgets.analyzer.f fVar = (androidx.constraintlayout.solver.widgets.analyzer.f) arrayList.get(i19);
                        E7 e8 = fVar.b;
                        boolean z3 = z2;
                        int i22 = i18;
                        if (e8.W != 8) {
                            i21++;
                            if (i19 > 0 && i19 >= i15) {
                                i4 += fVar.h.f;
                            }
                            androidx.constraintlayout.solver.widgets.analyzer.b bVar = fVar.e;
                            int i23 = bVar.g;
                            boolean z4 = fVar.d != constraintWidget$DimensionBehaviour;
                            if (z4) {
                                int i24 = this.f;
                                if (i24 == 0 && !e8.d.e.j) {
                                    return;
                                }
                                if (i24 == 1 && !e8.e.e.j) {
                                    return;
                                } else {
                                    i12 = i4;
                                }
                            } else {
                                i12 = i4;
                                if (fVar.a == 1 && i22 == 0) {
                                    i13 = bVar.m;
                                    i20++;
                                } else {
                                    if (bVar.j) {
                                        i13 = i23;
                                    }
                                    if (z4) {
                                        i4 = i12 + i13;
                                    } else {
                                        i20++;
                                        f3 = e8.a0[this.f];
                                        if (f3 >= 0.0f) {
                                            f += f3;
                                        }
                                        i4 = i12;
                                    }
                                    if (i19 >= i16 && i19 < i) {
                                        i4 += -fVar.i.f;
                                    }
                                }
                                z4 = true;
                                if (z4) {
                                    i20++;
                                    f3 = e8.a0[this.f];
                                    if (f3 >= 0.0f) {
                                        f += f3;
                                    }
                                    i4 = i12;
                                } else {
                                    i4 = i12 + i13;
                                }
                                if (i19 >= i16) {
                                }
                            }
                            i13 = i23;
                            if (z4) {
                                i20++;
                                f3 = e8.a0[this.f];
                                if (f3 >= 0.0f) {
                                    f += f3;
                                }
                                i4 = i12;
                            } else {
                                i4 = i12 + i13;
                            }
                            if (i19 >= i16) {
                            }
                        }
                        i19++;
                        z2 = z3;
                        i18 = i22;
                    }
                    z = z2;
                    int i25 = i18;
                    if (i4 < i14 || i20 == 0) {
                        i2 = i20;
                        i3 = i21;
                        break;
                    } else {
                        i18 = i25 + 1;
                        z2 = z;
                    }
                }
                int i26 = aVar.g;
                if (z) {
                    i26 = aVar2.g;
                }
                float f4 = 0.5f;
                if (i4 > i14) {
                    i26 = z ? i26 + ((int) (((i4 - i14) / 2.0f) + 0.5f)) : i26 - ((int) (((i4 - i14) / 2.0f) + 0.5f));
                }
                if (i2 > 0) {
                    float f5 = i14 - i4;
                    int i27 = (int) ((f5 / i2) + 0.5f);
                    int i28 = 0;
                    int i29 = 0;
                    while (i28 < size) {
                        float f6 = f4;
                        androidx.constraintlayout.solver.widgets.analyzer.f fVar2 = (androidx.constraintlayout.solver.widgets.analyzer.f) arrayList.get(i28);
                        int i30 = i26;
                        E7 e9 = fVar2.b;
                        int i31 = i2;
                        float f7 = f5;
                        if (e9.W != 8 && fVar2.d == constraintWidget$DimensionBehaviour) {
                            androidx.constraintlayout.solver.widgets.analyzer.b bVar2 = fVar2.e;
                            if (bVar2.j) {
                                i10 = i27;
                                i11 = i28;
                            } else {
                                if (f > 0.0f) {
                                    i9 = (int) (((e9.a0[this.f] * f7) / f) + f6);
                                    i10 = i27;
                                } else {
                                    i9 = i27;
                                    i10 = i9;
                                }
                                if (this.f == 0) {
                                    int i32 = e9.n;
                                    i11 = i28;
                                    iMax = Math.max(e9.m, fVar2.a == 1 ? Math.min(i9, bVar2.m) : i9);
                                    if (i32 > 0) {
                                        iMax = Math.min(i32, iMax);
                                    }
                                    if (iMax != i9) {
                                        i29++;
                                        i9 = iMax;
                                    }
                                } else {
                                    i11 = i28;
                                    int i33 = e9.q;
                                    iMax = Math.max(e9.p, fVar2.a == 1 ? Math.min(i9, bVar2.m) : i9);
                                    if (i33 > 0) {
                                        iMax = Math.min(i33, iMax);
                                    }
                                    if (iMax != i9) {
                                        i29++;
                                        i9 = iMax;
                                    }
                                }
                                bVar2.d(i9);
                            }
                        } else {
                            i10 = i27;
                            i11 = i28;
                        }
                        i28 = i11 + 1;
                        i26 = i30;
                        f4 = f6;
                        i2 = i31;
                        f5 = f7;
                        i27 = i10;
                    }
                    i5 = i26;
                    f2 = f4;
                    int i34 = i2;
                    if (i29 > 0) {
                        i2 = i34 - i29;
                        i4 = 0;
                        for (int i35 = 0; i35 < size; i35++) {
                            androidx.constraintlayout.solver.widgets.analyzer.f fVar3 = (androidx.constraintlayout.solver.widgets.analyzer.f) arrayList.get(i35);
                            if (fVar3.b.W != 8) {
                                if (i35 > 0 && i35 >= i15) {
                                    i4 += fVar3.h.f;
                                }
                                i4 += fVar3.e.g;
                                if (i35 < i16 && i35 < i) {
                                    i4 += -fVar3.i.f;
                                }
                            }
                        }
                    } else {
                        i2 = i34;
                    }
                    i7 = 2;
                    if (this.l == 2 && i29 == 0) {
                        i6 = 0;
                        this.l = 0;
                    } else {
                        i6 = 0;
                    }
                } else {
                    i5 = i26;
                    f2 = 0.5f;
                    i6 = 0;
                    i7 = 2;
                }
                if (i4 > i14) {
                    this.l = i7;
                }
                if (i3 > 0 && i2 == 0 && i15 == i) {
                    this.l = i7;
                }
                int i36 = this.l;
                if (i36 == 1) {
                    int i37 = i3 > 1 ? (i14 - i4) / (i3 - 1) : i3 == 1 ? (i14 - i4) / 2 : i6;
                    if (i2 > 0) {
                        i37 = i6;
                    }
                    int i38 = i5;
                    for (int i39 = i6; i39 < size; i39++) {
                        androidx.constraintlayout.solver.widgets.analyzer.f fVar4 = (androidx.constraintlayout.solver.widgets.analyzer.f) arrayList.get(z ? size - (i39 + 1) : i39);
                        int i40 = fVar4.b.W;
                        androidx.constraintlayout.solver.widgets.analyzer.a aVar3 = fVar4.i;
                        androidx.constraintlayout.solver.widgets.analyzer.a aVar4 = fVar4.h;
                        if (i40 == 8) {
                            aVar4.d(i38);
                            aVar3.d(i38);
                        } else {
                            if (i39 > 0) {
                                i38 = z ? i38 - i37 : i38 + i37;
                            }
                            if (i39 > 0 && i39 >= i15) {
                                i38 = z ? i38 - aVar4.f : i38 + aVar4.f;
                            }
                            if (z) {
                                aVar3.d(i38);
                            } else {
                                aVar4.d(i38);
                            }
                            androidx.constraintlayout.solver.widgets.analyzer.b bVar3 = fVar4.e;
                            int i41 = bVar3.g;
                            if (fVar4.d == constraintWidget$DimensionBehaviour && fVar4.a == 1) {
                                i41 = bVar3.m;
                            }
                            i38 = z ? i38 - i41 : i38 + i41;
                            if (z) {
                                aVar4.d(i38);
                            } else {
                                aVar3.d(i38);
                            }
                            fVar4.g = true;
                            if (i39 < i16 && i39 < i) {
                                i38 = z ? i38 - (-aVar3.f) : i38 + (-aVar3.f);
                            }
                        }
                    }
                    return;
                }
                if (i36 == 0) {
                    int i42 = (i14 - i4) / (i3 + 1);
                    if (i2 > 0) {
                        i42 = i6;
                    }
                    int i43 = i5;
                    for (int i44 = i6; i44 < size; i44++) {
                        androidx.constraintlayout.solver.widgets.analyzer.f fVar5 = (androidx.constraintlayout.solver.widgets.analyzer.f) arrayList.get(z ? size - (i44 + 1) : i44);
                        int i45 = fVar5.b.W;
                        androidx.constraintlayout.solver.widgets.analyzer.a aVar5 = fVar5.i;
                        androidx.constraintlayout.solver.widgets.analyzer.a aVar6 = fVar5.h;
                        if (i45 == 8) {
                            aVar6.d(i43);
                            aVar5.d(i43);
                        } else {
                            int i46 = z ? i43 - i42 : i43 + i42;
                            if (i44 > 0 && i44 >= i15) {
                                i46 = z ? i46 - aVar6.f : i46 + aVar6.f;
                            }
                            if (z) {
                                aVar5.d(i46);
                            } else {
                                aVar6.d(i46);
                            }
                            androidx.constraintlayout.solver.widgets.analyzer.b bVar4 = fVar5.e;
                            int iMin = bVar4.g;
                            if (fVar5.d == constraintWidget$DimensionBehaviour && fVar5.a == 1) {
                                iMin = Math.min(iMin, bVar4.m);
                            }
                            i43 = z ? i46 - iMin : i46 + iMin;
                            if (z) {
                                aVar6.d(i43);
                            } else {
                                aVar5.d(i43);
                            }
                            if (i44 < i16 && i44 < i) {
                                i43 = z ? i43 - (-aVar5.f) : i43 + (-aVar5.f);
                            }
                        }
                    }
                    return;
                }
                if (i36 == 2) {
                    int i47 = this.f;
                    E7 e10 = this.b;
                    float f8 = i47 == 0 ? e10.T : e10.U;
                    if (z) {
                        f8 = 1.0f - f8;
                    }
                    int i48 = (int) (((i14 - i4) * f8) + f2);
                    if (i48 < 0 || i2 > 0) {
                        i48 = i6;
                    }
                    int i49 = z ? i5 - i48 : i5 + i48;
                    for (int i50 = i6; i50 < size; i50++) {
                        androidx.constraintlayout.solver.widgets.analyzer.f fVar6 = (androidx.constraintlayout.solver.widgets.analyzer.f) arrayList.get(z ? size - (i50 + 1) : i50);
                        int i51 = fVar6.b.W;
                        androidx.constraintlayout.solver.widgets.analyzer.a aVar7 = fVar6.i;
                        androidx.constraintlayout.solver.widgets.analyzer.a aVar8 = fVar6.h;
                        if (i51 == 8) {
                            aVar8.d(i49);
                            aVar7.d(i49);
                        } else {
                            if (i50 > 0 && i50 >= i15) {
                                i49 = z ? i49 - aVar8.f : i49 + aVar8.f;
                            }
                            if (z) {
                                aVar7.d(i49);
                            } else {
                                aVar8.d(i49);
                            }
                            androidx.constraintlayout.solver.widgets.analyzer.b bVar5 = fVar6.e;
                            int i52 = bVar5.g;
                            if (fVar6.d == constraintWidget$DimensionBehaviour && fVar6.a == 1) {
                                i52 = bVar5.m;
                            }
                            i49 = z ? i49 - i52 : i49 + i52;
                            if (z) {
                                aVar8.d(i49);
                            } else {
                                aVar7.d(i49);
                            }
                            if (i50 < i16 && i50 < i) {
                                i49 = z ? i49 - (-aVar7.f) : i49 + (-aVar7.f);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final void d() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((androidx.constraintlayout.solver.widgets.analyzer.f) obj).d();
        }
        int size2 = arrayList.size();
        if (size2 < 1) {
            return;
        }
        E7 e7 = ((androidx.constraintlayout.solver.widgets.analyzer.f) arrayList.get(0)).b;
        E7 e8 = ((androidx.constraintlayout.solver.widgets.analyzer.f) arrayList.get(size2 - 1)).b;
        int i2 = this.f;
        androidx.constraintlayout.solver.widgets.analyzer.a aVar = this.i;
        androidx.constraintlayout.solver.widgets.analyzer.a aVar2 = this.h;
        if (i2 == 0) {
            C0478q7 c0478q7 = e7.x;
            C0478q7 c0478q8 = e8.z;
            androidx.constraintlayout.solver.widgets.analyzer.a aVarI = androidx.constraintlayout.solver.widgets.analyzer.f.i(c0478q7, 0);
            int iB = c0478q7.b();
            E7 e7M = m();
            if (e7M != null) {
                iB = e7M.x.b();
            }
            if (aVarI != null) {
                androidx.constraintlayout.solver.widgets.analyzer.f.b(aVar2, aVarI, iB);
            }
            androidx.constraintlayout.solver.widgets.analyzer.a aVarI2 = androidx.constraintlayout.solver.widgets.analyzer.f.i(c0478q8, 0);
            int iB2 = c0478q8.b();
            E7 e7N = n();
            if (e7N != null) {
                iB2 = e7N.z.b();
            }
            if (aVarI2 != null) {
                androidx.constraintlayout.solver.widgets.analyzer.f.b(aVar, aVarI2, -iB2);
            }
        } else {
            C0478q7 c0478q9 = e7.y;
            C0478q7 c0478q10 = e8.A;
            androidx.constraintlayout.solver.widgets.analyzer.a aVarI3 = androidx.constraintlayout.solver.widgets.analyzer.f.i(c0478q9, 1);
            int iB3 = c0478q9.b();
            E7 e7M2 = m();
            if (e7M2 != null) {
                iB3 = e7M2.y.b();
            }
            if (aVarI3 != null) {
                androidx.constraintlayout.solver.widgets.analyzer.f.b(aVar2, aVarI3, iB3);
            }
            androidx.constraintlayout.solver.widgets.analyzer.a aVarI4 = androidx.constraintlayout.solver.widgets.analyzer.f.i(c0478q10, 1);
            int iB4 = c0478q10.b();
            E7 e7N2 = n();
            if (e7N2 != null) {
                iB4 = e7N2.A.b();
            }
            if (aVarI4 != null) {
                androidx.constraintlayout.solver.widgets.analyzer.f.b(aVar, aVarI4, -iB4);
            }
        }
        aVar2.a = this;
        aVar.a = this;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final void e() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.k;
            if (i >= arrayList.size()) {
                return;
            }
            ((androidx.constraintlayout.solver.widgets.analyzer.f) arrayList.get(i)).e();
            i++;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final void f() {
        this.c = null;
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((androidx.constraintlayout.solver.widgets.analyzer.f) obj).f();
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final long j() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            androidx.constraintlayout.solver.widgets.analyzer.f fVar = (androidx.constraintlayout.solver.widgets.analyzer.f) arrayList.get(i);
            j = ((long) fVar.i.f) + fVar.j() + j + ((long) fVar.h.f);
        }
        return j;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final boolean k() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!((androidx.constraintlayout.solver.widgets.analyzer.f) arrayList.get(i)).k()) {
                return false;
            }
        }
        return true;
    }

    public final E7 m() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.k;
            if (i >= arrayList.size()) {
                return null;
            }
            E7 e7 = ((androidx.constraintlayout.solver.widgets.analyzer.f) arrayList.get(i)).b;
            if (e7.W != 8) {
                return e7;
            }
            i++;
        }
    }

    public final E7 n() {
        ArrayList arrayList = this.k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            E7 e7 = ((androidx.constraintlayout.solver.widgets.analyzer.f) arrayList.get(size)).b;
            if (e7.W != 8) {
                return e7;
            }
        }
        return null;
    }

    public final String toString() {
        String strConcat = "ChainRun ".concat(this.f == 0 ? "horizontal : " : "vertical : ");
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            strConcat = com.heytap.log.a.f(com.heytap.log.a.f(strConcat, "<") + ((androidx.constraintlayout.solver.widgets.analyzer.f) obj), "> ");
        }
        return strConcat;
    }
}
