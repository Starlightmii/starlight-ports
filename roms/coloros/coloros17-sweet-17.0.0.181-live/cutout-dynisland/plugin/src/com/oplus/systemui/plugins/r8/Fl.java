package com.oplus.systemui.plugins.r8;

import android.graphics.Path;

/* JADX INFO: loaded from: classes.dex */
public final class Fl implements P7 {
    public final boolean a;
    public final Path.FillType b;
    public final String c;
    public final E0 d;
    public final E0 e;
    public final boolean f;

    public Fl(String str, boolean z, Path.FillType fillType, E0 e0, E0 e1, boolean z2) {
        this.c = str;
        this.a = z;
        this.b = fillType;
        this.d = e0;
        this.e = e1;
        this.f = z2;
    }

    @Override // com.oplus.systemui.plugins.r8.P7
    public final I7 a(com.airbnb.lottie.b bVar, C0346lf c0346lf, X2 x2) {
        return new Ha(bVar, x2, this);
    }

    public final String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.a + '}';
    }
}
