package com.oplus.systemui.plugins.r8;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.sf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0541sf implements InterfaceC0737zf {
    public final /* synthetic */ int a;
    public final /* synthetic */ com.airbnb.lottie.b b;
    public final /* synthetic */ String c;

    public /* synthetic */ C0541sf(com.airbnb.lottie.b bVar, String str, int i) {
        this.a = i;
        this.b = bVar;
        this.c = str;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0737zf
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.q(this.c);
                break;
            case 1:
                this.b.p(this.c);
                break;
            default:
                this.b.s(this.c);
                break;
        }
    }
}
