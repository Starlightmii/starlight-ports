package com.oplus.systemui.plugins.r8;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.xf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0681xf implements InterfaceC0737zf {
    public final /* synthetic */ int a;
    public final /* synthetic */ com.airbnb.lottie.b b;

    public /* synthetic */ C0681xf(com.airbnb.lottie.b bVar, int i) {
        this.a = i;
        this.b = bVar;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0737zf
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.m();
                break;
            default:
                this.b.k();
                break;
        }
    }
}
