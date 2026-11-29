package q;

/* JADX INFO: loaded from: classes.dex */
public abstract class o implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p.e f8351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l f8352c;
    public p.d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f8353e = new g(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8354f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8355g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f f8356h = new f(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f f8357i = new f(this);
    public int j = 1;

    public o(p.e eVar) {
        this.f8351b = eVar;
    }

    public static void b(f fVar, f fVar2, int i7) {
        fVar.f8337l.add(fVar2);
        fVar.f8332f = i7;
        fVar2.f8336k.add(fVar);
    }

    public static f h(p.c cVar) {
        p.c cVar2 = cVar.f8013f;
        if (cVar2 == null) {
            return null;
        }
        int iC = n.f.c(cVar2.f8012e);
        p.e eVar = cVar2.d;
        if (iC == 1) {
            return eVar.d.f8356h;
        }
        if (iC == 2) {
            return eVar.f8027e.f8356h;
        }
        if (iC == 3) {
            return eVar.d.f8357i;
        }
        if (iC == 4) {
            return eVar.f8027e.f8357i;
        }
        if (iC != 5) {
            return null;
        }
        return eVar.f8027e.f8343k;
    }

    public static f i(p.c cVar, int i7) {
        p.c cVar2 = cVar.f8013f;
        if (cVar2 == null) {
            return null;
        }
        p.e eVar = cVar2.d;
        o oVar = i7 == 0 ? eVar.d : eVar.f8027e;
        int iC = n.f.c(cVar2.f8012e);
        if (iC == 1 || iC == 2) {
            return oVar.f8356h;
        }
        if (iC == 3 || iC == 4) {
            return oVar.f8357i;
        }
        return null;
    }

    public final void c(f fVar, f fVar2, int i7, g gVar) {
        fVar.f8337l.add(fVar2);
        fVar.f8337l.add(this.f8353e);
        fVar.f8334h = i7;
        fVar.f8335i = gVar;
        fVar2.f8336k.add(fVar);
        gVar.f8336k.add(fVar);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i7, int i10) {
        if (i10 == 0) {
            p.e eVar = this.f8351b;
            int i11 = eVar.f8059v;
            int iMax = Math.max(eVar.f8058u, i7);
            if (i11 > 0) {
                iMax = Math.min(i11, i7);
            }
            if (iMax != i7) {
                return iMax;
            }
        } else {
            p.e eVar2 = this.f8351b;
            int i12 = eVar2.f8062y;
            int iMax2 = Math.max(eVar2.f8061x, i7);
            if (i12 > 0) {
                iMax2 = Math.min(i12, i7);
            }
            if (iMax2 != i7) {
                return iMax2;
            }
        }
        return i7;
    }

    public long j() {
        g gVar = this.f8353e;
        if (gVar.j) {
            return gVar.f8333g;
        }
        return 0L;
    }

    public abstract boolean k();

    /* JADX WARN: Code duplicated, block: B:29:0x0056 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    public final void l(p.c cVar, p.c cVar2, int i7) {
        g gVar;
        float f2;
        int i10;
        f fVarH = h(cVar);
        f fVarH2 = h(cVar2);
        if (fVarH.j && fVarH2.j) {
            int iE = cVar.e() + fVarH.f8333g;
            int iE2 = fVarH2.f8333g - cVar2.e();
            int i11 = iE2 - iE;
            g gVar2 = this.f8353e;
            if (!gVar2.j) {
                p.d dVar = this.d;
                p.d dVar2 = p.d.f8019c;
                if (dVar == dVar2) {
                    int i12 = this.f8350a;
                    if (i12 == 0) {
                        gVar2.d(g(i11, i7));
                    } else if (i12 == 1) {
                        gVar2.d(Math.min(g(gVar2.f8338m, i7), i11));
                    } else if (i12 == 2) {
                        p.e eVar = this.f8351b;
                        p.e eVar2 = eVar.V;
                        if (eVar2 != null) {
                            g gVar3 = (i7 == 0 ? eVar2.d : eVar2.f8027e).f8353e;
                            if (gVar3.j) {
                                gVar2.d(g((int) ((gVar3.f8333g * (i7 == 0 ? eVar.f8060w : eVar.f8063z)) + 0.5f), i7));
                            }
                        }
                    } else if (i12 == 3) {
                        p.e eVar3 = this.f8351b;
                        o oVar = eVar3.d;
                        if (oVar.d == dVar2 && oVar.f8350a == 3) {
                            m mVar = eVar3.f8027e;
                            if (mVar.d != dVar2 || mVar.f8350a != 3) {
                                if (i7 == 0) {
                                    oVar = eVar3.f8027e;
                                }
                                gVar = oVar.f8353e;
                                if (gVar.j) {
                                    f2 = eVar3.Y;
                                    if (i7 == 1) {
                                        i10 = (int) ((gVar.f8333g / f2) + 0.5f);
                                    } else {
                                        i10 = (int) ((f2 * gVar.f8333g) + 0.5f);
                                    }
                                    gVar2.d(i10);
                                }
                            }
                        } else {
                            if (i7 == 0) {
                                oVar = eVar3.f8027e;
                            }
                            gVar = oVar.f8353e;
                            if (gVar.j) {
                                f2 = eVar3.Y;
                                if (i7 == 1) {
                                    i10 = (int) ((gVar.f8333g / f2) + 0.5f);
                                } else {
                                    i10 = (int) ((f2 * gVar.f8333g) + 0.5f);
                                }
                                gVar2.d(i10);
                            }
                        }
                    }
                }
            }
            if (gVar2.j) {
                int i13 = gVar2.f8333g;
                f fVar = this.f8357i;
                f fVar2 = this.f8356h;
                if (i13 == i11) {
                    fVar2.d(iE);
                    fVar.d(iE2);
                    return;
                }
                p.e eVar4 = this.f8351b;
                float f10 = i7 == 0 ? eVar4.f8030f0 : eVar4.f8032g0;
                if (fVarH == fVarH2) {
                    iE = fVarH.f8333g;
                    iE2 = fVarH2.f8333g;
                    f10 = 0.5f;
                }
                fVar2.d((int) ((((iE2 - iE) - i13) * f10) + iE + 0.5f));
                fVar.d(fVar2.f8333g + gVar2.f8333g);
            }
        }
    }
}
