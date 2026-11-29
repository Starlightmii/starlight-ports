package com.oplus.systemui.plugins.r8;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Zj implements R2, I7 {
    public final com.airbnb.lottie.b a;
    public final V2 b;
    public Dl c;

    public Zj(com.airbnb.lottie.b bVar, X2 x2, Yj yj) {
        this.a = bVar;
        yj.getClass();
        V2 v2A = yj.a.a();
        this.b = v2A;
        x2.e(v2A);
        v2A.a(this);
    }

    public static int d(int i, int i2) {
        int i3 = i / i2;
        if ((i ^ i2) < 0 && i3 * i2 != i) {
            i3--;
        }
        return i - (i3 * i2);
    }

    @Override // com.oplus.systemui.plugins.r8.R2
    public final void b() {
        this.a.invalidateSelf();
    }

    @Override // com.oplus.systemui.plugins.r8.I7
    public final void c(List list, List list2) {
    }
}
