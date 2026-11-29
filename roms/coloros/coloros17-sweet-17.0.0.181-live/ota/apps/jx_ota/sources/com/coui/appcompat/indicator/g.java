package com.coui.appcompat.indicator;

import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3704b;
    public float c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f3705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f3706f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RectF f3707g;

    public final void a() {
        e2.a.b("COUIPageIndicator2", "id = " + this.f3704b + " dot = (" + this.d + ", " + this.f3705e + ", " + this.c + ") bounds = " + this.f3707g + " offsetX = " + this.f3706f, COUIPageIndicator2.f3659u);
    }

    public final void b() {
        RectF rectF = this.f3707g;
        float f3 = this.f3706f;
        float f10 = this.d;
        float f11 = this.c;
        float f12 = this.f3705e;
        rectF.set((f3 + f10) - f11, f12 - f11, f3 + f10 + f11, f12 + f11);
    }
}
