package q;

/* JADX INFO: loaded from: classes.dex */
public final class m extends o {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f8343k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public a f8344l;

    @Override // q.d
    public final void a(d dVar) {
        float f2;
        float f10;
        float f11;
        int i7;
        if (n.f.c(this.j) == 3) {
            p.e eVar = this.f8351b;
            l(eVar.K, eVar.M, 1);
            return;
        }
        g gVar = this.f8353e;
        boolean z10 = gVar.f8330c;
        p.d dVar2 = p.d.f8019c;
        if (z10 && !gVar.j && this.d == dVar2) {
            p.e eVar2 = this.f8351b;
            int i10 = eVar2.f8054s;
            if (i10 == 2) {
                p.e eVar3 = eVar2.V;
                if (eVar3 != null) {
                    g gVar2 = eVar3.f8027e.f8353e;
                    if (gVar2.j) {
                        gVar.d((int) ((gVar2.f8333g * eVar2.f8063z) + 0.5f));
                    }
                }
            } else if (i10 == 3) {
                g gVar3 = eVar2.d.f8353e;
                if (gVar3.j) {
                    int i11 = eVar2.Z;
                    if (i11 != -1) {
                        if (i11 == 0) {
                            f11 = gVar3.f8333g * eVar2.Y;
                            i7 = (int) (f11 + 0.5f);
                        } else if (i11 != 1) {
                            i7 = 0;
                        } else {
                            f2 = gVar3.f8333g;
                            f10 = eVar2.Y;
                        }
                        gVar.d(i7);
                    } else {
                        f2 = gVar3.f8333g;
                        f10 = eVar2.Y;
                    }
                    f11 = f2 / f10;
                    i7 = (int) (f11 + 0.5f);
                    gVar.d(i7);
                }
            }
        }
        f fVar = this.f8356h;
        if (fVar.f8330c) {
            f fVar2 = this.f8357i;
            if (fVar2.f8330c) {
                if (fVar.j && fVar2.j && gVar.j) {
                    return;
                }
                if (!gVar.j && this.d == dVar2) {
                    p.e eVar4 = this.f8351b;
                    if (eVar4.f8052r == 0 && !eVar4.z()) {
                        f fVar3 = (f) fVar.f8337l.get(0);
                        f fVar4 = (f) fVar2.f8337l.get(0);
                        int i12 = fVar3.f8333g + fVar.f8332f;
                        int i13 = fVar4.f8333g + fVar2.f8332f;
                        fVar.d(i12);
                        fVar2.d(i13);
                        gVar.d(i13 - i12);
                        return;
                    }
                }
                if (!gVar.j && this.d == dVar2 && this.f8350a == 1 && fVar.f8337l.size() > 0 && fVar2.f8337l.size() > 0) {
                    f fVar5 = (f) fVar.f8337l.get(0);
                    int i14 = (((f) fVar2.f8337l.get(0)).f8333g + fVar2.f8332f) - (fVar5.f8333g + fVar.f8332f);
                    int i15 = gVar.f8338m;
                    if (i14 < i15) {
                        gVar.d(i14);
                    } else {
                        gVar.d(i15);
                    }
                }
                if (gVar.j && fVar.f8337l.size() > 0 && fVar2.f8337l.size() > 0) {
                    f fVar6 = (f) fVar.f8337l.get(0);
                    f fVar7 = (f) fVar2.f8337l.get(0);
                    int i16 = fVar6.f8333g;
                    int i17 = fVar.f8332f + i16;
                    int i18 = fVar7.f8333g;
                    int i19 = fVar2.f8332f + i18;
                    float f12 = this.f8351b.f8032g0;
                    if (fVar6 == fVar7) {
                        f12 = 0.5f;
                    } else {
                        i16 = i17;
                        i18 = i19;
                    }
                    fVar.d((int) ((((i18 - i16) - gVar.f8333g) * f12) + i16 + 0.5f));
                    fVar2.d(fVar.f8333g + gVar.f8333g);
                }
            }
        }
    }

    @Override // q.o
    public final void d() {
        p.e eVar;
        p.e eVar2;
        p.e eVar3;
        p.e eVar4;
        p.e eVar5 = this.f8351b;
        boolean z10 = eVar5.f8021a;
        g gVar = this.f8353e;
        if (z10) {
            gVar.d(eVar5.l());
        }
        boolean z11 = gVar.j;
        p.d dVar = p.d.d;
        p.d dVar2 = p.d.f8017a;
        p.d dVar3 = p.d.f8019c;
        f fVar = this.f8357i;
        f fVar2 = this.f8356h;
        if (!z11) {
            p.e eVar6 = this.f8351b;
            this.d = eVar6.U[1];
            if (eVar6.E) {
                this.f8344l = new a(this);
            }
            p.d dVar4 = this.d;
            if (dVar4 != dVar3) {
                if (dVar4 == dVar && (eVar4 = this.f8351b.V) != null && eVar4.U[1] == dVar2) {
                    int iL = (eVar4.l() - this.f8351b.K.e()) - this.f8351b.M.e();
                    o.b(fVar2, eVar4.f8027e.f8356h, this.f8351b.K.e());
                    o.b(fVar, eVar4.f8027e.f8357i, -this.f8351b.M.e());
                    gVar.d(iL);
                    return;
                }
                if (dVar4 == dVar2) {
                    gVar.d(this.f8351b.l());
                }
            }
        } else if (this.d == dVar && (eVar2 = (eVar = this.f8351b).V) != null && eVar2.U[1] == dVar2) {
            o.b(fVar2, eVar2.f8027e.f8356h, eVar.K.e());
            o.b(fVar, eVar2.f8027e.f8357i, -this.f8351b.M.e());
            return;
        }
        boolean z12 = gVar.j;
        f fVar3 = this.f8343k;
        if (z12) {
            p.e eVar7 = this.f8351b;
            if (eVar7.f8021a) {
                p.c[] cVarArr = eVar7.R;
                p.c cVar = cVarArr[2];
                p.c cVar2 = cVar.f8013f;
                if (cVar2 != null && cVarArr[3].f8013f != null) {
                    if (eVar7.z()) {
                        fVar2.f8332f = this.f8351b.R[2].e();
                        fVar.f8332f = -this.f8351b.R[3].e();
                    } else {
                        f fVarH = o.h(this.f8351b.R[2]);
                        if (fVarH != null) {
                            o.b(fVar2, fVarH, this.f8351b.R[2].e());
                        }
                        f fVarH2 = o.h(this.f8351b.R[3]);
                        if (fVarH2 != null) {
                            o.b(fVar, fVarH2, -this.f8351b.R[3].e());
                        }
                        fVar2.f8329b = true;
                        fVar.f8329b = true;
                    }
                    p.e eVar8 = this.f8351b;
                    if (eVar8.E) {
                        o.b(fVar3, fVar2, eVar8.f8026c0);
                        return;
                    }
                    return;
                }
                if (cVar2 != null) {
                    f fVarH3 = o.h(cVar);
                    if (fVarH3 != null) {
                        o.b(fVar2, fVarH3, this.f8351b.R[2].e());
                        o.b(fVar, fVar2, gVar.f8333g);
                        p.e eVar9 = this.f8351b;
                        if (eVar9.E) {
                            o.b(fVar3, fVar2, eVar9.f8026c0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                p.c cVar3 = cVarArr[3];
                if (cVar3.f8013f != null) {
                    f fVarH4 = o.h(cVar3);
                    if (fVarH4 != null) {
                        o.b(fVar, fVarH4, -this.f8351b.R[3].e());
                        o.b(fVar2, fVar, -gVar.f8333g);
                    }
                    p.e eVar10 = this.f8351b;
                    if (eVar10.E) {
                        o.b(fVar3, fVar2, eVar10.f8026c0);
                        return;
                    }
                    return;
                }
                p.c cVar4 = cVarArr[4];
                if (cVar4.f8013f != null) {
                    f fVarH5 = o.h(cVar4);
                    if (fVarH5 != null) {
                        o.b(fVar3, fVarH5, 0);
                        o.b(fVar2, fVar3, -this.f8351b.f8026c0);
                        o.b(fVar, fVar2, gVar.f8333g);
                        return;
                    }
                    return;
                }
                if ((eVar7 instanceof p.j) || eVar7.V == null || eVar7.j(7).f8013f != null) {
                    return;
                }
                p.e eVar11 = this.f8351b;
                o.b(fVar2, eVar11.V.f8027e.f8356h, eVar11.t());
                o.b(fVar, fVar2, gVar.f8333g);
                p.e eVar12 = this.f8351b;
                if (eVar12.E) {
                    o.b(fVar3, fVar2, eVar12.f8026c0);
                    return;
                }
                return;
            }
        }
        if (z12 || this.d != dVar3) {
            gVar.b(this);
        } else {
            p.e eVar13 = this.f8351b;
            int i7 = eVar13.f8054s;
            if (i7 == 2) {
                p.e eVar14 = eVar13.V;
                if (eVar14 != null) {
                    g gVar2 = eVar14.f8027e.f8353e;
                    gVar.f8337l.add(gVar2);
                    gVar2.f8336k.add(gVar);
                    gVar.f8329b = true;
                    gVar.f8336k.add(fVar2);
                    gVar.f8336k.add(fVar);
                }
            } else if (i7 == 3 && !eVar13.z()) {
                p.e eVar15 = this.f8351b;
                if (eVar15.f8052r != 3) {
                    g gVar3 = eVar15.d.f8353e;
                    gVar.f8337l.add(gVar3);
                    gVar3.f8336k.add(gVar);
                    gVar.f8329b = true;
                    gVar.f8336k.add(fVar2);
                    gVar.f8336k.add(fVar);
                }
            }
        }
        p.e eVar16 = this.f8351b;
        p.c[] cVarArr2 = eVar16.R;
        p.c cVar5 = cVarArr2[2];
        p.c cVar6 = cVar5.f8013f;
        if (cVar6 != null && cVarArr2[3].f8013f != null) {
            if (eVar16.z()) {
                fVar2.f8332f = this.f8351b.R[2].e();
                fVar.f8332f = -this.f8351b.R[3].e();
            } else {
                f fVarH6 = o.h(this.f8351b.R[2]);
                f fVarH7 = o.h(this.f8351b.R[3]);
                if (fVarH6 != null) {
                    fVarH6.b(this);
                }
                if (fVarH7 != null) {
                    fVarH7.b(this);
                }
                this.j = 4;
            }
            if (this.f8351b.E) {
                c(fVar3, fVar2, 1, this.f8344l);
            }
        } else if (cVar6 != null) {
            f fVarH8 = o.h(cVar5);
            if (fVarH8 != null) {
                o.b(fVar2, fVarH8, this.f8351b.R[2].e());
                c(fVar, fVar2, 1, gVar);
                if (this.f8351b.E) {
                    c(fVar3, fVar2, 1, this.f8344l);
                }
                if (this.d == dVar3) {
                    p.e eVar17 = this.f8351b;
                    if (eVar17.Y > 0.0f) {
                        k kVar = eVar17.d;
                        if (kVar.d == dVar3) {
                            kVar.f8353e.f8336k.add(gVar);
                            gVar.f8337l.add(this.f8351b.d.f8353e);
                            gVar.f8328a = this;
                        }
                    }
                }
            }
        } else {
            p.c cVar7 = cVarArr2[3];
            if (cVar7.f8013f != null) {
                f fVarH9 = o.h(cVar7);
                if (fVarH9 != null) {
                    o.b(fVar, fVarH9, -this.f8351b.R[3].e());
                    c(fVar2, fVar, -1, gVar);
                    if (this.f8351b.E) {
                        c(fVar3, fVar2, 1, this.f8344l);
                    }
                }
            } else {
                p.c cVar8 = cVarArr2[4];
                if (cVar8.f8013f != null) {
                    f fVarH10 = o.h(cVar8);
                    if (fVarH10 != null) {
                        o.b(fVar3, fVarH10, 0);
                        c(fVar2, fVar3, -1, this.f8344l);
                        c(fVar, fVar2, 1, gVar);
                    }
                } else if (!(eVar16 instanceof p.j) && (eVar3 = eVar16.V) != null) {
                    o.b(fVar2, eVar3.f8027e.f8356h, eVar16.t());
                    c(fVar, fVar2, 1, gVar);
                    if (this.f8351b.E) {
                        c(fVar3, fVar2, 1, this.f8344l);
                    }
                    if (this.d == dVar3) {
                        p.e eVar18 = this.f8351b;
                        if (eVar18.Y > 0.0f) {
                            k kVar2 = eVar18.d;
                            if (kVar2.d == dVar3) {
                                kVar2.f8353e.f8336k.add(gVar);
                                gVar.f8337l.add(this.f8351b.d.f8353e);
                                gVar.f8328a = this;
                            }
                        }
                    }
                }
            }
        }
        if (gVar.f8337l.size() == 0) {
            gVar.f8330c = true;
        }
    }

    @Override // q.o
    public final void e() {
        f fVar = this.f8356h;
        if (fVar.j) {
            this.f8351b.f8024b0 = fVar.f8333g;
        }
    }

    @Override // q.o
    public final void f() {
        this.f8352c = null;
        this.f8356h.c();
        this.f8357i.c();
        this.f8343k.c();
        this.f8353e.c();
        this.f8355g = false;
    }

    @Override // q.o
    public final boolean k() {
        return this.d != p.d.f8019c || this.f8351b.f8054s == 0;
    }

    public final void m() {
        this.f8355g = false;
        f fVar = this.f8356h;
        fVar.c();
        fVar.j = false;
        f fVar2 = this.f8357i;
        fVar2.c();
        fVar2.j = false;
        f fVar3 = this.f8343k;
        fVar3.c();
        fVar3.j = false;
        this.f8353e.j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.f8351b.f8039k0;
    }
}
