package com.coui.appcompat.indicator;

import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3677b;
    public float c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f3678e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f3679f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RectF f3680g;

    public final void a() {
        e2.a.b("COUIPageIndicator", "id = " + this.f3677b + " dot = (" + this.d + ", " + this.f3678e + ", " + this.c + ") bounds = " + this.f3680g + " offsetX = " + this.f3679f, COUIPageIndicator.f3641w);
    }

    public final void b() {
        RectF rectF = this.f3680g;
        float f3 = this.f3679f;
        float f10 = this.d;
        float f11 = this.c;
        float f12 = this.f3678e;
        rectF.set((f3 + f10) - f11, f12 - f11, f3 + f10 + f11, f12 + f11);
    }
}
