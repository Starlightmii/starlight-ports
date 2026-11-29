package com.airbnb.lottie;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f2852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f2853c;

    public /* synthetic */ s(x xVar, float f2, int i7) {
        this.f2851a = i7;
        this.f2852b = xVar;
        this.f2853c = f2;
    }

    @Override // com.airbnb.lottie.w
    public final void run() {
        switch (this.f2851a) {
            case 0:
                x xVar = this.f2852b;
                j jVar = xVar.f2861a;
                float f2 = this.f2853c;
                if (jVar != null) {
                    float fE = q1.f.e(jVar.f2823l, jVar.f2824m, f2);
                    q1.d dVar = xVar.f2862b;
                    dVar.i(dVar.j, fE);
                } else {
                    xVar.f2865f.add(new s(xVar, f2, 0));
                }
                break;
            case 1:
                x xVar2 = this.f2852b;
                j jVar2 = xVar2.f2861a;
                float f10 = this.f2853c;
                if (jVar2 != null) {
                    xVar2.q((int) q1.f.e(jVar2.f2823l, jVar2.f2824m, f10));
                } else {
                    xVar2.f2865f.add(new s(xVar2, f10, 1));
                }
                break;
            default:
                this.f2852b.s(this.f2853c);
                break;
        }
    }
}
