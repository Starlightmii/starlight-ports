package com.oplus.systemui.plugins.r8;

import android.graphics.Path;
import com.airbnb.lottie.model.content.GradientType;

/* JADX INFO: loaded from: classes2.dex */
public final class Hb implements P7 {
    public final GradientType a;
    public final Path.FillType b;
    public final E0 c;
    public final E0 d;
    public final E0 e;
    public final E0 f;
    public final String g;
    public final boolean h;

    public Hb(String str, GradientType gradientType, Path.FillType fillType, E0 e0, E0 e1, E0 e2, E0 e3, boolean z) {
        this.a = gradientType;
        this.b = fillType;
        this.c = e0;
        this.d = e1;
        this.e = e2;
        this.f = e3;
        this.g = str;
        this.h = z;
    }

    @Override // com.oplus.systemui.plugins.r8.P7
    public final I7 a(com.airbnb.lottie.b bVar, C0346lf c0346lf, X2 x2) {
        return new Ib(bVar, c0346lf, x2, this);
    }
}
