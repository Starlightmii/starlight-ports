package q;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class c extends o {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f8319k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f8320l;

    public c(p.e eVar, int i7) {
        p.e eVar2;
        super(eVar);
        this.f8319k = new ArrayList();
        this.f8354f = i7;
        p.e eVar3 = this.f8351b;
        p.e eVarN = eVar3.n(i7);
        while (true) {
            p.e eVar4 = eVarN;
            eVar2 = eVar3;
            eVar3 = eVar4;
            if (eVar3 == null) {
                break;
            } else {
                eVarN = eVar3.n(this.f8354f);
            }
        }
        this.f8351b = eVar2;
        int i10 = this.f8354f;
        o oVar = i10 == 0 ? eVar2.d : i10 == 1 ? eVar2.f8027e : null;
        ArrayList arrayList = this.f8319k;
        arrayList.add(oVar);
        p.e eVarM = eVar2.m(this.f8354f);
        while (eVarM != null) {
            int i11 = this.f8354f;
            arrayList.add(i11 == 0 ? eVarM.d : i11 == 1 ? eVarM.f8027e : null);
            eVarM = eVarM.m(this.f8354f);
        }
        int size = arrayList.size();
        int i12 = 0;
        while (i12 < size) {
            Object obj = arrayList.get(i12);
            i12++;
            o oVar2 = (o) obj;
            int i13 = this.f8354f;
            if (i13 == 0) {
                oVar2.f8351b.f8023b = this;
            } else if (i13 == 1) {
                oVar2.f8351b.f8025c = this;
            }
        }
        if (this.f8354f == 0 && ((p.f) this.f8351b.V).f8069z0 && arrayList.size() > 1) {
            this.f8351b = ((o) arrayList.get(arrayList.size() - 1)).f8351b;
        }
        this.f8320l = this.f8354f == 0 ? this.f8351b.f8041l0 : this.f8351b.f8043m0;
    }

    /* JADX WARN: Code duplicated, block: B:293:0x00f0 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00df  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:92:0x015b  */
    @Override // q.d
    public final void a(d dVar) {
        int i7;
        p.d dVar2;
        boolean z10;
        float f2;
        int i10;
        int i11;
        int i12;
        int i13;
        float f10;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        float f11;
        f fVar = this.f8356h;
        if (fVar.j) {
            f fVar2 = this.f8357i;
            if (fVar2.j) {
                p.e eVar = this.f8351b.V;
                boolean z11 = eVar instanceof p.f ? ((p.f) eVar).f8069z0 : false;
                int i22 = fVar2.f8333g - fVar.f8333g;
                ArrayList arrayList = this.f8319k;
                int size = arrayList.size();
                int i23 = 0;
                while (true) {
                    i7 = -1;
                    if (i23 >= size) {
                        i23 = -1;
                        break;
                    } else if (((o) arrayList.get(i23)).f8351b.f8036i0 != 8) {
                        break;
                    } else {
                        i23++;
                    }
                }
                int i24 = size - 1;
                for (int i25 = i24; i25 >= 0; i25--) {
                    if (((o) arrayList.get(i25)).f8351b.f8036i0 != 8) {
                        i7 = i25;
                        break;
                    }
                }
                int i26 = 0;
                while (true) {
                    dVar2 = p.d.f8019c;
                    if (i26 >= 2) {
                        z10 = z11;
                        f2 = 0.0f;
                        i10 = 0;
                        i11 = 0;
                        i12 = 0;
                        break;
                    }
                    f2 = 0.0f;
                    int i27 = 0;
                    i12 = 0;
                    int i28 = 0;
                    int i29 = 0;
                    while (i27 < size) {
                        o oVar = (o) arrayList.get(i27);
                        p.e eVar2 = oVar.f8351b;
                        boolean z12 = z11;
                        int i30 = i26;
                        if (eVar2.f8036i0 != 8) {
                            i29++;
                            if (i27 > 0 && i27 >= i23) {
                                i12 += oVar.f8356h.f8332f;
                            }
                            g gVar = oVar.f8353e;
                            int i31 = gVar.f8333g;
                            boolean z13 = oVar.d != dVar2;
                            if (z13) {
                                int i32 = this.f8354f;
                                if (i32 == 0 && !eVar2.d.f8353e.j) {
                                    return;
                                }
                                if (i32 == 1 && !eVar2.f8027e.f8353e.j) {
                                    return;
                                } else {
                                    i20 = i12;
                                }
                            } else {
                                i20 = i12;
                                if (oVar.f8350a == 1 && i30 == 0) {
                                    i21 = gVar.f8338m;
                                    i28++;
                                } else {
                                    if (gVar.j) {
                                        i21 = i31;
                                    }
                                    if (z13) {
                                        i12 = i20 + i21;
                                    } else {
                                        i28++;
                                        f11 = eVar2.f8045n0[this.f8354f];
                                        if (f11 >= 0.0f) {
                                            f2 += f11;
                                        }
                                        i12 = i20;
                                    }
                                    if (i27 >= i24 && i27 < i7) {
                                        i12 += -oVar.f8357i.f8332f;
                                    }
                                }
                                z13 = true;
                                if (z13) {
                                    i28++;
                                    f11 = eVar2.f8045n0[this.f8354f];
                                    if (f11 >= 0.0f) {
                                        f2 += f11;
                                    }
                                    i12 = i20;
                                } else {
                                    i12 = i20 + i21;
                                }
                                if (i27 >= i24) {
                                }
                            }
                            i21 = i31;
                            if (z13) {
                                i28++;
                                f11 = eVar2.f8045n0[this.f8354f];
                                if (f11 >= 0.0f) {
                                    f2 += f11;
                                }
                                i12 = i20;
                            } else {
                                i12 = i20 + i21;
                            }
                            if (i27 >= i24) {
                            }
                        }
                        i27++;
                        z11 = z12;
                        i26 = i30;
                    }
                    z10 = z11;
                    int i33 = i26;
                    if (i12 < i22 || i28 == 0) {
                        i10 = i28;
                        i11 = i29;
                        break;
                    } else {
                        i26 = i33 + 1;
                        z11 = z10;
                    }
                }
                int i34 = fVar.f8333g;
                if (z10) {
                    i34 = fVar2.f8333g;
                }
                float f12 = 0.5f;
                if (i12 > i22) {
                    i34 = z10 ? i34 + ((int) (((i12 - i22) / 2.0f) + 0.5f)) : i34 - ((int) (((i12 - i22) / 2.0f) + 0.5f));
                }
                if (i10 > 0) {
                    float f13 = i22 - i12;
                    int i35 = (int) ((f13 / i10) + 0.5f);
                    int i36 = 0;
                    int i37 = 0;
                    while (i36 < size) {
                        float f14 = f12;
                        o oVar2 = (o) arrayList.get(i36);
                        int i38 = i34;
                        p.e eVar3 = oVar2.f8351b;
                        int i39 = i10;
                        float f15 = f13;
                        if (eVar3.f8036i0 != 8 && oVar2.d == dVar2) {
                            g gVar2 = oVar2.f8353e;
                            if (gVar2.j) {
                                i17 = i35;
                            } else {
                                if (f2 > 0.0f) {
                                    i16 = (int) (((eVar3.f8045n0[this.f8354f] * f15) / f2) + f14);
                                    i17 = i35;
                                } else {
                                    i16 = i35;
                                    i17 = i16;
                                }
                                if (this.f8354f == 0) {
                                    i18 = eVar3.f8059v;
                                    i19 = eVar3.f8058u;
                                } else {
                                    i18 = eVar3.f8062y;
                                    i19 = eVar3.f8061x;
                                }
                                int iMax = Math.max(i19, oVar2.f8350a == 1 ? Math.min(i16, gVar2.f8338m) : i16);
                                if (i18 > 0) {
                                    iMax = Math.min(i18, iMax);
                                }
                                if (iMax != i16) {
                                    i37++;
                                    i16 = iMax;
                                }
                                gVar2.d(i16);
                            }
                        } else {
                            i17 = i35;
                        }
                        i36++;
                        i34 = i38;
                        f12 = f14;
                        i10 = i39;
                        f13 = f15;
                        i35 = i17;
                    }
                    i13 = i34;
                    f10 = f12;
                    int i40 = i10;
                    if (i37 > 0) {
                        i10 = i40 - i37;
                        i12 = 0;
                        for (int i41 = 0; i41 < size; i41++) {
                            o oVar3 = (o) arrayList.get(i41);
                            if (oVar3.f8351b.f8036i0 != 8) {
                                if (i41 > 0 && i41 >= i23) {
                                    i12 += oVar3.f8356h.f8332f;
                                }
                                i12 += oVar3.f8353e.f8333g;
                                if (i41 < i24 && i41 < i7) {
                                    i12 += -oVar3.f8357i.f8332f;
                                }
                            }
                        }
                    } else {
                        i10 = i40;
                    }
                    i15 = 2;
                    if (this.f8320l == 2 && i37 == 0) {
                        i14 = 0;
                        this.f8320l = 0;
                    } else {
                        i14 = 0;
                    }
                } else {
                    i13 = i34;
                    f10 = 0.5f;
                    i14 = 0;
                    i15 = 2;
                }
                if (i12 > i22) {
                    this.f8320l = i15;
                }
                if (i11 > 0 && i10 == 0 && i23 == i7) {
                    this.f8320l = i15;
                }
                int i42 = this.f8320l;
                if (i42 == 1) {
                    int i43 = i11 > 1 ? (i22 - i12) / (i11 - 1) : i11 == 1 ? (i22 - i12) / 2 : i14;
                    if (i10 > 0) {
                        i43 = i14;
                    }
                    int i44 = i13;
                    for (int i45 = i14; i45 < size; i45++) {
                        o oVar4 = (o) arrayList.get(z10 ? size - (i45 + 1) : i45);
                        int i46 = oVar4.f8351b.f8036i0;
                        f fVar3 = oVar4.f8357i;
                        f fVar4 = oVar4.f8356h;
                        if (i46 == 8) {
                            fVar4.d(i44);
                            fVar3.d(i44);
                        } else {
                            if (i45 > 0) {
                                i44 = z10 ? i44 - i43 : i44 + i43;
                            }
                            if (i45 > 0 && i45 >= i23) {
                                i44 = z10 ? i44 - fVar4.f8332f : i44 + fVar4.f8332f;
                            }
                            if (z10) {
                                fVar3.d(i44);
                            } else {
                                fVar4.d(i44);
                            }
                            g gVar3 = oVar4.f8353e;
                            int i47 = gVar3.f8333g;
                            if (oVar4.d == dVar2 && oVar4.f8350a == 1) {
                                i47 = gVar3.f8338m;
                            }
                            i44 = z10 ? i44 - i47 : i44 + i47;
                            if (z10) {
                                fVar4.d(i44);
                            } else {
                                fVar3.d(i44);
                            }
                            oVar4.f8355g = true;
                            if (i45 < i24 && i45 < i7) {
                                i44 = z10 ? i44 - (-fVar3.f8332f) : i44 + (-fVar3.f8332f);
                            }
                        }
                    }
                    return;
                }
                if (i42 == 0) {
                    int i48 = (i22 - i12) / (i11 + 1);
                    if (i10 > 0) {
                        i48 = i14;
                    }
                    int i49 = i13;
                    for (int i50 = i14; i50 < size; i50++) {
                        o oVar5 = (o) arrayList.get(z10 ? size - (i50 + 1) : i50);
                        int i51 = oVar5.f8351b.f8036i0;
                        f fVar5 = oVar5.f8357i;
                        f fVar6 = oVar5.f8356h;
                        if (i51 == 8) {
                            fVar6.d(i49);
                            fVar5.d(i49);
                        } else {
                            int i52 = z10 ? i49 - i48 : i49 + i48;
                            if (i50 > 0 && i50 >= i23) {
                                i52 = z10 ? i52 - fVar6.f8332f : i52 + fVar6.f8332f;
                            }
                            if (z10) {
                                fVar5.d(i52);
                            } else {
                                fVar6.d(i52);
                            }
                            g gVar4 = oVar5.f8353e;
                            int iMin = gVar4.f8333g;
                            if (oVar5.d == dVar2 && oVar5.f8350a == 1) {
                                iMin = Math.min(iMin, gVar4.f8338m);
                            }
                            i49 = z10 ? i52 - iMin : i52 + iMin;
                            if (z10) {
                                fVar6.d(i49);
                            } else {
                                fVar5.d(i49);
                            }
                            if (i50 < i24 && i50 < i7) {
                                i49 = z10 ? i49 - (-fVar5.f8332f) : i49 + (-fVar5.f8332f);
                            }
                        }
                    }
                    return;
                }
                if (i42 == 2) {
                    int i53 = this.f8354f;
                    p.e eVar4 = this.f8351b;
                    float f16 = i53 == 0 ? eVar4.f8030f0 : eVar4.f8032g0;
                    if (z10) {
                        f16 = 1.0f - f16;
                    }
                    int i54 = (int) (((i22 - i12) * f16) + f10);
                    if (i54 < 0 || i10 > 0) {
                        i54 = i14;
                    }
                    int i55 = z10 ? i13 - i54 : i13 + i54;
                    for (int i56 = i14; i56 < size; i56++) {
                        o oVar6 = (o) arrayList.get(z10 ? size - (i56 + 1) : i56);
                        int i57 = oVar6.f8351b.f8036i0;
                        f fVar7 = oVar6.f8357i;
                        f fVar8 = oVar6.f8356h;
                        if (i57 == 8) {
                            fVar8.d(i55);
                            fVar7.d(i55);
                        } else {
                            if (i56 > 0 && i56 >= i23) {
                                i55 = z10 ? i55 - fVar8.f8332f : i55 + fVar8.f8332f;
                            }
                            if (z10) {
                                fVar7.d(i55);
                            } else {
                                fVar8.d(i55);
                            }
                            g gVar5 = oVar6.f8353e;
                            int i58 = gVar5.f8333g;
                            if (oVar6.d == dVar2 && oVar6.f8350a == 1) {
                                i58 = gVar5.f8338m;
                            }
                            i55 = z10 ? i55 - i58 : i55 + i58;
                            if (z10) {
                                fVar8.d(i55);
                            } else {
                                fVar7.d(i55);
                            }
                            if (i56 < i24 && i56 < i7) {
                                i55 = z10 ? i55 - (-fVar7.f8332f) : i55 + (-fVar7.f8332f);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // q.o
    public final void d() {
        ArrayList arrayList = this.f8319k;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            ((o) obj).d();
        }
        int size2 = arrayList.size();
        if (size2 < 1) {
            return;
        }
        p.e eVar = ((o) arrayList.get(0)).f8351b;
        p.e eVar2 = ((o) arrayList.get(size2 - 1)).f8351b;
        int i10 = this.f8354f;
        f fVar = this.f8357i;
        f fVar2 = this.f8356h;
        if (i10 == 0) {
            p.c cVar = eVar.J;
            p.c cVar2 = eVar2.L;
            f fVarI = o.i(cVar, 0);
            int iE = cVar.e();
            p.e eVarM = m();
            if (eVarM != null) {
                iE = eVarM.J.e();
            }
            if (fVarI != null) {
                o.b(fVar2, fVarI, iE);
            }
            f fVarI2 = o.i(cVar2, 0);
            int iE2 = cVar2.e();
            p.e eVarN = n();
            if (eVarN != null) {
                iE2 = eVarN.L.e();
            }
            if (fVarI2 != null) {
                o.b(fVar, fVarI2, -iE2);
            }
        } else {
            p.c cVar3 = eVar.K;
            p.c cVar4 = eVar2.M;
            f fVarI3 = o.i(cVar3, 1);
            int iE3 = cVar3.e();
            p.e eVarM2 = m();
            if (eVarM2 != null) {
                iE3 = eVarM2.K.e();
            }
            if (fVarI3 != null) {
                o.b(fVar2, fVarI3, iE3);
            }
            f fVarI4 = o.i(cVar4, 1);
            int iE4 = cVar4.e();
            p.e eVarN2 = n();
            if (eVarN2 != null) {
                iE4 = eVarN2.M.e();
            }
            if (fVarI4 != null) {
                o.b(fVar, fVarI4, -iE4);
            }
        }
        fVar2.f8328a = this;
        fVar.f8328a = this;
    }

    @Override // q.o
    public final void e() {
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f8319k;
            if (i7 >= arrayList.size()) {
                return;
            }
            ((o) arrayList.get(i7)).e();
            i7++;
        }
    }

    @Override // q.o
    public final void f() {
        this.f8352c = null;
        ArrayList arrayList = this.f8319k;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            ((o) obj).f();
        }
    }

    @Override // q.o
    public final long j() {
        ArrayList arrayList = this.f8319k;
        int size = arrayList.size();
        long j = 0;
        for (int i7 = 0; i7 < size; i7++) {
            o oVar = (o) arrayList.get(i7);
            j = ((long) oVar.f8357i.f8332f) + oVar.j() + j + ((long) oVar.f8356h.f8332f);
        }
        return j;
    }

    @Override // q.o
    public final boolean k() {
        ArrayList arrayList = this.f8319k;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            if (!((o) arrayList.get(i7)).k()) {
                return false;
            }
        }
        return true;
    }

    public final p.e m() {
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f8319k;
            if (i7 >= arrayList.size()) {
                return null;
            }
            p.e eVar = ((o) arrayList.get(i7)).f8351b;
            if (eVar.f8036i0 != 8) {
                return eVar;
            }
            i7++;
        }
    }

    public final p.e n() {
        ArrayList arrayList = this.f8319k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            p.e eVar = ((o) arrayList.get(size)).f8351b;
            if (eVar.f8036i0 != 8) {
                return eVar;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f8354f == 0 ? "horizontal : " : "vertical : ");
        ArrayList arrayList = this.f8319k;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            sb.append("<");
            sb.append((o) obj);
            sb.append("> ");
        }
        return sb.toString();
    }
}
