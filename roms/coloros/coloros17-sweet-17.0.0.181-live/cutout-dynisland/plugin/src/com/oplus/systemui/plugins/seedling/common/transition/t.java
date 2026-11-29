package com.oplus.systemui.plugins.seedling.common.transition;

import com.oplus.graphics.OplusBlurParam;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class t {
    public int a;
    public int b;
    public int c;
    public int d;
    public float e;
    public float f;
    public int g;
    public OplusBlurParam h;
    public final int i;
    public boolean j;
    public float k;

    public t(int i, int i2, int i3, int i4, float f, float f2, int i5) {
        i = (i5 & 1) != 0 ? 0 : i;
        i2 = (i5 & 2) != 0 ? 0 : i2;
        i3 = (i5 & 4) != 0 ? 0 : i3;
        i4 = (i5 & 8) != 0 ? 0 : i4;
        f = (i5 & 16) != 0 ? 0.0f : f;
        f2 = (i5 & 32) != 0 ? 0.0f : f2;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = f;
        this.f = f2;
        this.g = 0;
        this.h = null;
        this.i = i;
        this.j = true;
        this.k = 1.0f;
    }

    public final t a() {
        Intrinsics.checkNotNullParameter(this, "state");
        t tVar = new t(this.i, this.b, this.c, this.d, this.e, this.f, 192);
        tVar.a = this.a;
        tVar.j = this.j;
        tVar.k = this.k;
        tVar.g = this.g;
        tVar.h = this.h;
        return tVar;
    }

    public final float b() {
        return (e() / 2.0f) + this.c;
    }

    public final float c() {
        return (d() / 2.0f) + this.a;
    }

    public final int d() {
        return this.b - this.a;
    }

    public final int e() {
        return this.d - this.c;
    }
}
