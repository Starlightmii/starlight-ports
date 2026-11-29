package w3;

import b4.o;

/* JADX INFO: loaded from: classes.dex */
public final class c extends e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f10004h = 1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f10005i = 1.0f;
    public float j = 0.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f10006k = 1.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f10007l = 1.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f10008m = 1.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f10009n = 0.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f10010o = 1.0f;

    @Override // b4.f
    public final String b() {
        return "MenuTransitionUnit";
    }

    @Override // b4.f
    public final void c(o oVar) {
        oVar.c(this.f10004h, 4);
        oVar.c(this.f10005i, 5);
        oVar.c(this.j, 2);
        oVar.c(this.f10006k, 6);
    }

    @Override // w3.e, z3.b, b4.f
    public final void e(boolean z10) {
        super.e(z10);
        if (z10) {
            return;
        }
        this.f10004h = 1.0f;
        this.f10005i = 1.0f;
        this.j = 0.0f;
        this.f10006k = 1.0f;
        this.f10007l = 1.0f;
        this.f10008m = 1.0f;
        this.f10009n = 0.0f;
        this.f10010o = 1.0f;
    }

    @Override // w3.e
    public final void m(float f2) {
        this.f10004h = v5.f.g(1.0f, this.f10007l, f2);
        this.f10005i = v5.f.g(1.0f, this.f10008m, f2);
        this.j = v5.f.g(0.0f, this.f10009n, f2);
        this.f10006k = v5.f.g(1.0f, this.f10010o, f2);
        h(this.f10018g);
    }
}
