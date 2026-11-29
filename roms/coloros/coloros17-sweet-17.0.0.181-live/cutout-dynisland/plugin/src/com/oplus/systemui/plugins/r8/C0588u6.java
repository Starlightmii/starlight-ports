package com.oplus.systemui.plugins.r8;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.u6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0588u6 implements P7 {
    public final String a;
    public final M0 b;
    public final E0 c;
    public final boolean d;
    public final boolean e;

    public C0588u6(String str, M0 m0, E0 e0, boolean z, boolean z2) {
        this.a = str;
        this.b = m0;
        this.c = e0;
        this.d = z;
        this.e = z2;
    }

    @Override // com.oplus.systemui.plugins.r8.P7
    public final I7 a(com.airbnb.lottie.b bVar, C0346lf c0346lf, X2 x2) {
        return new C0507r9(bVar, x2, this);
    }
}
