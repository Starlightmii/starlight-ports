package q;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class k extends o {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f8340k = new int[2];

    public static void m(int[] iArr, int i7, int i10, int i11, int i12, float f2, int i13) {
        int i14 = i10 - i7;
        int i15 = i12 - i11;
        if (i13 != -1) {
            if (i13 == 0) {
                iArr[0] = (int) ((i15 * f2) + 0.5f);
                iArr[1] = i15;
                return;
            } else {
                if (i13 != 1) {
                    return;
                }
                iArr[0] = i14;
                iArr[1] = (int) ((i14 * f2) + 0.5f);
                return;
            }
        }
        int i16 = (int) ((i15 * f2) + 0.5f);
        int i17 = (int) ((i14 / f2) + 0.5f);
        if (i16 <= i14) {
            iArr[0] = i16;
            iArr[1] = i15;
        } else if (i17 <= i15) {
            iArr[0] = i14;
            iArr[1] = i17;
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x026a  */
    /* JADX WARN: Code duplicated, block: B:118:0x027a  */
    /* JADX WARN: Code duplicated, block: B:11:0x0028  */
    @Override // q.d
    public final void a(d dVar) {
        float f2;
        int iG;
        int i7;
        int iG2;
        float f10;
        float f11;
        float f12;
        int i10;
        if (n.f.c(this.j) == 3) {
            p.e eVar = this.f8351b;
            l(eVar.J, eVar.L, 0);
            return;
        }
        g gVar = this.f8353e;
        boolean z10 = gVar.j;
        p.d dVar2 = p.d.f8019c;
        f fVar = this.f8356h;
        f fVar2 = this.f8357i;
        if (z10 || this.d != dVar2) {
            f2 = 0.5f;
        } else {
            p.e eVar2 = this.f8351b;
            int i11 = eVar2.f8052r;
            if (i11 == 2) {
                f2 = 0.5f;
                p.e eVar3 = eVar2.V;
                if (eVar3 != null) {
                    g gVar2 = eVar3.d.f8353e;
                    if (gVar2.j) {
                        gVar.d((int) ((gVar2.f8333g * eVar2.f8060w) + 0.5f));
                    }
                }
            } else if (i11 == 3) {
                int i12 = eVar2.f8054s;
                if (i12 == 0 || i12 == 3) {
                    m mVar = eVar2.f8027e;
                    f fVar3 = mVar.f8356h;
                    f fVar4 = mVar.f8357i;
                    boolean z11 = eVar2.J.f8013f != null;
                    boolean z12 = eVar2.K.f8013f != null;
                    boolean z13 = eVar2.L.f8013f != null;
                    boolean z14 = eVar2.M.f8013f != null;
                    f2 = 0.5f;
                    int i13 = eVar2.Z;
                    if (z11 && z12 && z13 && z14) {
                        float f13 = eVar2.Y;
                        boolean z15 = fVar3.j;
                        int[] iArr = f8340k;
                        if (z15 && fVar4.j) {
                            if (fVar.f8330c && fVar2.f8330c) {
                                m(iArr, ((f) fVar.f8337l.get(0)).f8333g + fVar.f8332f, ((f) fVar2.f8337l.get(0)).f8333g - fVar2.f8332f, fVar3.f8333g + fVar3.f8332f, fVar4.f8333g - fVar4.f8332f, f13, i13);
                                gVar.d(iArr[0]);
                                this.f8351b.f8027e.f8353e.d(iArr[1]);
                                return;
                            }
                            return;
                        }
                        boolean z16 = fVar.j;
                        ArrayList arrayList = fVar3.f8337l;
                        if (z16 && fVar2.j) {
                            if (!fVar3.f8330c || !fVar4.f8330c) {
                                return;
                            }
                            m(iArr, fVar.f8333g + fVar.f8332f, fVar2.f8333g - fVar2.f8332f, ((f) arrayList.get(0)).f8333g + fVar3.f8332f, ((f) fVar4.f8337l.get(0)).f8333g - fVar4.f8332f, f13, i13);
                            gVar.d(iArr[0]);
                            this.f8351b.f8027e.f8353e.d(iArr[1]);
                        }
                        if (!fVar.f8330c || !fVar2.f8330c || !fVar3.f8330c || !fVar4.f8330c) {
                            return;
                        }
                        m(iArr, ((f) fVar.f8337l.get(0)).f8333g + fVar.f8332f, ((f) fVar2.f8337l.get(0)).f8333g - fVar2.f8332f, ((f) arrayList.get(0)).f8333g + fVar3.f8332f, ((f) fVar4.f8337l.get(0)).f8333g - fVar4.f8332f, f13, i13);
                        gVar.d(iArr[0]);
                        this.f8351b.f8027e.f8353e.d(iArr[1]);
                    } else if (z11 && z13) {
                        if (!fVar.f8330c || !fVar2.f8330c) {
                            return;
                        }
                        float f14 = eVar2.Y;
                        int i14 = ((f) fVar.f8337l.get(0)).f8333g + fVar.f8332f;
                        int i15 = ((f) fVar2.f8337l.get(0)).f8333g - fVar2.f8332f;
                        if (i13 == -1 || i13 == 0) {
                            int iG3 = g(i15 - i14, 0);
                            int i16 = (int) ((iG3 * f14) + 0.5f);
                            int iG4 = g(i16, 1);
                            if (i16 != iG4) {
                                iG3 = (int) ((iG4 / f14) + 0.5f);
                            }
                            gVar.d(iG3);
                            this.f8351b.f8027e.f8353e.d(iG4);
                        } else if (i13 == 1) {
                            int iG5 = g(i15 - i14, 0);
                            int i17 = (int) ((iG5 / f14) + 0.5f);
                            int iG6 = g(i17, 1);
                            if (i17 != iG6) {
                                iG5 = (int) ((iG6 * f14) + 0.5f);
                            }
                            gVar.d(iG5);
                            this.f8351b.f8027e.f8353e.d(iG6);
                        }
                    } else if (z12 && z14) {
                        if (!fVar3.f8330c || !fVar4.f8330c) {
                            return;
                        }
                        float f15 = eVar2.Y;
                        int i18 = ((f) fVar3.f8337l.get(0)).f8333g + fVar3.f8332f;
                        int i19 = ((f) fVar4.f8337l.get(0)).f8333g - fVar4.f8332f;
                        if (i13 == -1) {
                            iG = g(i19 - i18, 1);
                            i7 = (int) ((iG / f15) + 0.5f);
                            iG2 = g(i7, 0);
                            if (i7 != iG2) {
                                iG = (int) ((iG2 * f15) + 0.5f);
                            }
                            gVar.d(iG2);
                            this.f8351b.f8027e.f8353e.d(iG);
                        } else if (i13 == 0) {
                            int iG7 = g(i19 - i18, 1);
                            int i20 = (int) ((iG7 * f15) + 0.5f);
                            int iG8 = g(i20, 0);
                            if (i20 != iG8) {
                                iG7 = (int) ((iG8 / f15) + 0.5f);
                            }
                            gVar.d(iG8);
                            this.f8351b.f8027e.f8353e.d(iG7);
                        } else if (i13 == 1) {
                            iG = g(i19 - i18, 1);
                            i7 = (int) ((iG / f15) + 0.5f);
                            iG2 = g(i7, 0);
                            if (i7 != iG2) {
                                iG = (int) ((iG2 * f15) + 0.5f);
                            }
                            gVar.d(iG2);
                            this.f8351b.f8027e.f8353e.d(iG);
                        }
                    }
                } else {
                    int i21 = eVar2.Z;
                    if (i21 != -1) {
                        if (i21 == 0) {
                            f12 = eVar2.f8027e.f8353e.f8333g / eVar2.Y;
                            i10 = (int) (f12 + 0.5f);
                        } else if (i21 != 1) {
                            i10 = 0;
                        } else {
                            f10 = eVar2.f8027e.f8353e.f8333g;
                            f11 = eVar2.Y;
                        }
                        gVar.d(i10);
                        f2 = 0.5f;
                    } else {
                        f10 = eVar2.f8027e.f8353e.f8333g;
                        f11 = eVar2.Y;
                    }
                    f12 = f10 * f11;
                    i10 = (int) (f12 + 0.5f);
                    gVar.d(i10);
                    f2 = 0.5f;
                }
            } else {
                f2 = 0.5f;
            }
        }
        if (fVar.f8330c && fVar2.f8330c) {
            if (fVar.j && fVar2.j && gVar.j) {
                return;
            }
            if (!gVar.j && this.d == dVar2) {
                p.e eVar4 = this.f8351b;
                if (eVar4.f8052r == 0 && !eVar4.y()) {
                    f fVar5 = (f) fVar.f8337l.get(0);
                    f fVar6 = (f) fVar2.f8337l.get(0);
                    int i22 = fVar5.f8333g + fVar.f8332f;
                    int i23 = fVar6.f8333g + fVar2.f8332f;
                    fVar.d(i22);
                    fVar2.d(i23);
                    gVar.d(i23 - i22);
                    return;
                }
            }
            if (!gVar.j && this.d == dVar2 && this.f8350a == 1 && fVar.f8337l.size() > 0 && fVar2.f8337l.size() > 0) {
                int iMin = Math.min((((f) fVar2.f8337l.get(0)).f8333g + fVar2.f8332f) - (((f) fVar.f8337l.get(0)).f8333g + fVar.f8332f), gVar.f8338m);
                p.e eVar5 = this.f8351b;
                int i24 = eVar5.f8059v;
                int iMax = Math.max(eVar5.f8058u, iMin);
                if (i24 > 0) {
                    iMax = Math.min(i24, iMax);
                }
                gVar.d(iMax);
            }
            if (gVar.j) {
                f fVar7 = (f) fVar.f8337l.get(0);
                f fVar8 = (f) fVar2.f8337l.get(0);
                int i25 = fVar7.f8333g;
                int i26 = fVar.f8332f + i25;
                int i27 = fVar8.f8333g;
                int i28 = fVar2.f8332f + i27;
                float f16 = this.f8351b.f8030f0;
                if (fVar7 == fVar8) {
                    f16 = f2;
                } else {
                    i25 = i26;
                    i27 = i28;
                }
                fVar.d((int) ((((i27 - i25) - gVar.f8333g) * f16) + i25 + f2));
                fVar2.d(fVar.f8333g + gVar.f8333g);
            }
        }
    }

    @Override // q.o
    public final void d() {
        p.e eVar;
        p.e eVar2;
        p.d dVar;
        p.e eVar3;
        p.e eVar4;
        p.d dVar2;
        p.e eVar5 = this.f8351b;
        boolean z10 = eVar5.f8021a;
        g gVar = this.f8353e;
        if (z10) {
            gVar.d(eVar5.r());
        }
        boolean z11 = gVar.j;
        p.d dVar3 = p.d.d;
        p.d dVar4 = p.d.f8019c;
        p.d dVar5 = p.d.f8017a;
        f fVar = this.f8357i;
        f fVar2 = this.f8356h;
        if (!z11) {
            p.e eVar6 = this.f8351b;
            p.d dVar6 = eVar6.U[0];
            this.d = dVar6;
            if (dVar6 != dVar4) {
                if (dVar6 == dVar3 && (eVar4 = eVar6.V) != null && ((dVar2 = eVar4.U[0]) == dVar5 || dVar2 == dVar3)) {
                    int iR = (eVar4.r() - this.f8351b.J.e()) - this.f8351b.L.e();
                    o.b(fVar2, eVar4.d.f8356h, this.f8351b.J.e());
                    o.b(fVar, eVar4.d.f8357i, -this.f8351b.L.e());
                    gVar.d(iR);
                    return;
                }
                if (dVar6 == dVar5) {
                    gVar.d(eVar6.r());
                }
            }
        } else if (this.d == dVar3 && (eVar2 = (eVar = this.f8351b).V) != null && ((dVar = eVar2.U[0]) == dVar5 || dVar == dVar3)) {
            o.b(fVar2, eVar2.d.f8356h, eVar.J.e());
            o.b(fVar, eVar2.d.f8357i, -this.f8351b.L.e());
            return;
        }
        if (gVar.j) {
            p.e eVar7 = this.f8351b;
            if (eVar7.f8021a) {
                p.c[] cVarArr = eVar7.R;
                p.c cVar = cVarArr[0];
                p.c cVar2 = cVar.f8013f;
                if (cVar2 != null && cVarArr[1].f8013f != null) {
                    if (eVar7.y()) {
                        fVar2.f8332f = this.f8351b.R[0].e();
                        fVar.f8332f = -this.f8351b.R[1].e();
                        return;
                    }
                    f fVarH = o.h(this.f8351b.R[0]);
                    if (fVarH != null) {
                        o.b(fVar2, fVarH, this.f8351b.R[0].e());
                    }
                    f fVarH2 = o.h(this.f8351b.R[1]);
                    if (fVarH2 != null) {
                        o.b(fVar, fVarH2, -this.f8351b.R[1].e());
                    }
                    fVar2.f8329b = true;
                    fVar.f8329b = true;
                    return;
                }
                if (cVar2 != null) {
                    f fVarH3 = o.h(cVar);
                    if (fVarH3 != null) {
                        o.b(fVar2, fVarH3, this.f8351b.R[0].e());
                        o.b(fVar, fVar2, gVar.f8333g);
                        return;
                    }
                    return;
                }
                p.c cVar3 = cVarArr[1];
                if (cVar3.f8013f != null) {
                    f fVarH4 = o.h(cVar3);
                    if (fVarH4 != null) {
                        o.b(fVar, fVarH4, -this.f8351b.R[1].e());
                        o.b(fVar2, fVar, -gVar.f8333g);
                        return;
                    }
                    return;
                }
                if ((eVar7 instanceof p.j) || eVar7.V == null || eVar7.j(7).f8013f != null) {
                    return;
                }
                p.e eVar8 = this.f8351b;
                o.b(fVar2, eVar8.V.d.f8356h, eVar8.s());
                o.b(fVar, fVar2, gVar.f8333g);
                return;
            }
        }
        if (this.d == dVar4) {
            p.e eVar9 = this.f8351b;
            int i7 = eVar9.f8052r;
            if (i7 == 2) {
                p.e eVar10 = eVar9.V;
                if (eVar10 != null) {
                    g gVar2 = eVar10.f8027e.f8353e;
                    gVar.f8337l.add(gVar2);
                    gVar2.f8336k.add(gVar);
                    gVar.f8329b = true;
                    gVar.f8336k.add(fVar2);
                    gVar.f8336k.add(fVar);
                }
            } else if (i7 == 3) {
                if (eVar9.f8054s == 3) {
                    fVar2.f8328a = this;
                    fVar.f8328a = this;
                    m mVar = eVar9.f8027e;
                    mVar.f8356h.f8328a = this;
                    mVar.f8357i.f8328a = this;
                    gVar.f8328a = this;
                    if (eVar9.z()) {
                        gVar.f8337l.add(this.f8351b.f8027e.f8353e);
                        this.f8351b.f8027e.f8353e.f8336k.add(gVar);
                        m mVar2 = this.f8351b.f8027e;
                        mVar2.f8353e.f8328a = this;
                        gVar.f8337l.add(mVar2.f8356h);
                        gVar.f8337l.add(this.f8351b.f8027e.f8357i);
                        this.f8351b.f8027e.f8356h.f8336k.add(gVar);
                        this.f8351b.f8027e.f8357i.f8336k.add(gVar);
                    } else if (this.f8351b.y()) {
                        this.f8351b.f8027e.f8353e.f8337l.add(gVar);
                        gVar.f8336k.add(this.f8351b.f8027e.f8353e);
                    } else {
                        this.f8351b.f8027e.f8353e.f8337l.add(gVar);
                    }
                } else {
                    g gVar3 = eVar9.f8027e.f8353e;
                    gVar.f8337l.add(gVar3);
                    gVar3.f8336k.add(gVar);
                    this.f8351b.f8027e.f8356h.f8336k.add(gVar);
                    this.f8351b.f8027e.f8357i.f8336k.add(gVar);
                    gVar.f8329b = true;
                    gVar.f8336k.add(fVar2);
                    gVar.f8336k.add(fVar);
                    fVar2.f8337l.add(gVar);
                    fVar.f8337l.add(gVar);
                }
            }
        }
        p.e eVar11 = this.f8351b;
        p.c[] cVarArr2 = eVar11.R;
        p.c cVar4 = cVarArr2[0];
        p.c cVar5 = cVar4.f8013f;
        if (cVar5 != null && cVarArr2[1].f8013f != null) {
            if (eVar11.y()) {
                fVar2.f8332f = this.f8351b.R[0].e();
                fVar.f8332f = -this.f8351b.R[1].e();
                return;
            }
            f fVarH5 = o.h(this.f8351b.R[0]);
            f fVarH6 = o.h(this.f8351b.R[1]);
            if (fVarH5 != null) {
                fVarH5.b(this);
            }
            if (fVarH6 != null) {
                fVarH6.b(this);
            }
            this.j = 4;
            return;
        }
        if (cVar5 != null) {
            f fVarH7 = o.h(cVar4);
            if (fVarH7 != null) {
                o.b(fVar2, fVarH7, this.f8351b.R[0].e());
                c(fVar, fVar2, 1, gVar);
                return;
            }
            return;
        }
        p.c cVar6 = cVarArr2[1];
        if (cVar6.f8013f != null) {
            f fVarH8 = o.h(cVar6);
            if (fVarH8 != null) {
                o.b(fVar, fVarH8, -this.f8351b.R[1].e());
                c(fVar2, fVar, -1, gVar);
                return;
            }
            return;
        }
        if ((eVar11 instanceof p.j) || (eVar3 = eVar11.V) == null) {
            return;
        }
        o.b(fVar2, eVar3.d.f8356h, eVar11.s());
        c(fVar, fVar2, 1, gVar);
    }

    @Override // q.o
    public final void e() {
        f fVar = this.f8356h;
        if (fVar.j) {
            this.f8351b.f8022a0 = fVar.f8333g;
        }
    }

    @Override // q.o
    public final void f() {
        this.f8352c = null;
        this.f8356h.c();
        this.f8357i.c();
        this.f8353e.c();
        this.f8355g = false;
    }

    @Override // q.o
    public final boolean k() {
        return this.d != p.d.f8019c || this.f8351b.f8052r == 0;
    }

    public final void n() {
        this.f8355g = false;
        f fVar = this.f8356h;
        fVar.c();
        fVar.j = false;
        f fVar2 = this.f8357i;
        fVar2.c();
        fVar2.j = false;
        this.f8353e.j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.f8351b.f8039k0;
    }
}
