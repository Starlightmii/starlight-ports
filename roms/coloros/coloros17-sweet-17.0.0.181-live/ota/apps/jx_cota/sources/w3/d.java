package w3;

import b4.o;

/* JADX INFO: loaded from: classes.dex */
public final class d extends z3.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f10011e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f10012f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f10013g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f10014h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f10015i;

    @Override // b4.f
    public final String b() {
        return "ParentInfluenceUnit";
    }

    @Override // b4.f
    public final void c(o oVar) {
        oVar.c(this.f10011e, 1);
        oVar.c(this.f10012f, 2);
        oVar.c(this.f10013g, 4);
        oVar.c(this.f10014h, 5);
        oVar.c(this.f10015i, 6);
    }

    @Override // z3.b, b4.f
    public final void cancel() {
    }

    @Override // z3.b, b4.f
    public final void e(boolean z10) {
        super.e(z10);
        if (z10) {
            return;
        }
        this.f10011e = 0.0f;
        this.f10012f = 0.0f;
        this.f10013g = 1.0f;
        this.f10014h = 1.0f;
        this.f10015i = 1.0f;
    }

    public final void j(float f2, float f10, float f11, float f12, float f13) {
        boolean z10 = (this.f10011e == f2 && this.f10012f == f10 && this.f10013g == f11 && this.f10014h == f12 && this.f10015i == f13) ? false : true;
        this.f10011e = f2;
        this.f10012f = f10;
        this.f10013g = f11;
        this.f10014h = f12;
        this.f10015i = f13;
        if (z10) {
            h(null);
        }
    }
}
