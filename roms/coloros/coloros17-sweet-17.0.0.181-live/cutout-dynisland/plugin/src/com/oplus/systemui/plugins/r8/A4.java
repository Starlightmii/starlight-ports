package com.oplus.systemui.plugins.r8;

import android.graphics.RectF;
import com.coui.appcompat.indicator.COUIPageIndicator;

/* JADX INFO: loaded from: classes.dex */
public final class A4 {
    public int a;
    public int b;
    public float c;
    public float d;
    public float e;
    public float f;
    public RectF g;

    public final void a() {
        AbstractC0586u4.b("id = " + this.b + " dot = (" + this.d + ", " + this.e + ", " + this.c + ") bounds = " + this.g + " offsetX = " + this.f, COUIPageIndicator.p);
    }

    public final void b() {
        RectF rectF = this.g;
        float f = this.f;
        float f2 = this.d;
        float f3 = this.c;
        float f4 = this.e;
        rectF.set((f + f2) - f3, f4 - f3, f + f2 + f3, f4 + f3);
    }
}
