package com.oplus.systemui.plugins.r8;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Hl implements P7 {
    public final String a;
    public final List b;
    public final boolean c;

    public Hl(String str, List list, boolean z) {
        this.a = str;
        this.b = list;
        this.c = z;
    }

    @Override // com.oplus.systemui.plugins.r8.P7
    public final I7 a(com.airbnb.lottie.b bVar, C0346lf c0346lf, X2 x2) {
        return new L7(bVar, x2, this, c0346lf);
    }

    public final String toString() {
        return "ShapeGroup{name='" + this.a + "' Shapes: " + Arrays.toString(this.b.toArray()) + '}';
    }
}
