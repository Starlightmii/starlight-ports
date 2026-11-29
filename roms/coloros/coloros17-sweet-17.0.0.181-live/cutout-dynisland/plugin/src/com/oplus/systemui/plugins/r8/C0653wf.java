package com.oplus.systemui.plugins.r8;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.wf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0653wf implements InterfaceC0737zf {
    public final /* synthetic */ com.airbnb.lottie.b a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ C0653wf(com.airbnb.lottie.b bVar, int i, int i2) {
        this.a = bVar;
        this.b = i;
        this.c = i2;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0737zf
    public final void run() {
        com.airbnb.lottie.b bVar = this.a;
        C0346lf c0346lf = bVar.b;
        int i = this.b;
        int i2 = this.c;
        if (c0346lf == null) {
            bVar.h.add(new C0653wf(bVar, i, i2));
        } else {
            bVar.c.i(i, i2 + 0.99f);
        }
    }
}
