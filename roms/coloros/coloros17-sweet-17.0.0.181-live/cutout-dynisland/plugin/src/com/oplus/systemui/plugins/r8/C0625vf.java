package com.oplus.systemui.plugins.r8;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.vf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0625vf implements InterfaceC0737zf {
    public final /* synthetic */ int a;
    public final /* synthetic */ com.airbnb.lottie.b b;
    public final /* synthetic */ float c;

    public /* synthetic */ C0625vf(com.airbnb.lottie.b bVar, float f, int i) {
        this.a = i;
        this.b = bVar;
        this.c = f;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0737zf
    public final void run() {
        switch (this.a) {
            case 0:
                com.airbnb.lottie.b bVar = this.b;
                C0346lf c0346lf = bVar.b;
                float f = this.c;
                if (c0346lf != null) {
                    float fE = Fg.e(c0346lf.l, c0346lf.m, f);
                    Jf jf = bVar.c;
                    jf.i(jf.k, fE);
                } else {
                    bVar.h.add(new C0625vf(bVar, f, 0));
                }
                break;
            case 1:
                com.airbnb.lottie.b bVar2 = this.b;
                C0346lf c0346lf2 = bVar2.b;
                float f2 = this.c;
                if (c0346lf2 != null) {
                    bVar2.r((int) Fg.e(c0346lf2.l, c0346lf2.m, f2));
                } else {
                    bVar2.h.add(new C0625vf(bVar2, f2, 1));
                }
                break;
            default:
                this.b.t(this.c);
                break;
        }
    }
}
