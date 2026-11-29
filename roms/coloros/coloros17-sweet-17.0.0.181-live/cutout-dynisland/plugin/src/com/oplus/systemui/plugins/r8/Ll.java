package com.oplus.systemui.plugins.r8;

/* JADX INFO: loaded from: classes.dex */
public final class Ll implements P7 {
    public final String a;
    public final int b;
    public final E0 c;
    public final boolean d;

    public Ll(String str, int i, E0 e0, boolean z) {
        this.a = str;
        this.b = i;
        this.c = e0;
        this.d = z;
    }

    @Override // com.oplus.systemui.plugins.r8.P7
    public final I7 a(com.airbnb.lottie.b bVar, C0346lf c0346lf, X2 x2) {
        return new Cl(bVar, x2, this);
    }

    public final String toString() {
        return "ShapePath{name=" + this.a + ", index=" + this.b + '}';
    }
}
