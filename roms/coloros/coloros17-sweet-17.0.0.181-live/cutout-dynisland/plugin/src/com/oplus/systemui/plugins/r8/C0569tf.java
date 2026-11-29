package com.oplus.systemui.plugins.r8;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.tf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0569tf implements InterfaceC0737zf {
    public final /* synthetic */ int a;
    public final /* synthetic */ com.airbnb.lottie.b b;
    public final /* synthetic */ int c;

    public /* synthetic */ C0569tf(com.airbnb.lottie.b bVar, int i, int i2) {
        this.a = i2;
        this.b = bVar;
        this.c = i;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0737zf
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.o(this.c);
                break;
            case 1:
                this.b.r(this.c);
                break;
            default:
                this.b.n(this.c);
                break;
        }
    }
}
