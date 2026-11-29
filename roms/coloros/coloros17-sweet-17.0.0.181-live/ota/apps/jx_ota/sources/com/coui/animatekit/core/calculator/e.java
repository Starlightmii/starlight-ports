package com.coui.animatekit.core.calculator;

import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f3089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f3090b;
    public double c;
    public final double d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f3091e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f3092f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f3093g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f3094h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final double f3095i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public SpringValueCalculator$Regime f3096j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public double f3097k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public double f3098l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public double f3099m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final a f3100n;

    public e(float f3, float f10, float f11, float f12, float f13, float f14, long j2, Float f15) {
        this.f3089a = f14;
        this.f3090b = f3;
        this.c = f11;
        this.d = f10;
        float fG = hg.c.g(f12, 0.01f);
        this.f3091e = f15 != null ? f15.floatValue() : fG;
        this.f3092f = fG;
        this.f3093g = (f15 == null || j.a(f15, fG) || j2 <= 0) ? 0L : j2;
        this.f3095i = hg.c.g(1.0f - f13, 0.01f);
        this.f3096j = SpringValueCalculator$Regime.UNDERDAMPED;
        a((float) Math.pow(6.283185307179586d / ((double) hg.c.g(this.f3091e, 0.01f)), 2.0d));
        a aVar = new a();
        aVar.f3083a = 0.0f;
        aVar.f3084b = 0.0f;
        aVar.c = false;
        this.f3100n = aVar;
    }

    public final void a(float f3) {
        double dSqrt = Math.sqrt(f3);
        this.f3094h = dSqrt;
        double d = this.f3095i;
        if (d <= 1.0d) {
            this.f3096j = SpringValueCalculator$Regime.UNDERDAMPED;
            this.f3097k = 0.0d;
            this.f3098l = 0.0d;
            double d10 = 1.0d - (d * d);
            this.f3099m = Math.sqrt(d10 >= 0.0d ? d10 : 0.0d) * dSqrt;
            return;
        }
        this.f3096j = SpringValueCalculator$Regime.OVERDAMPED;
        double dSqrt2 = Math.sqrt((d * d) - 1.0d);
        double d11 = this.f3094h;
        this.f3097k = (d11 * dSqrt2) + ((-d) * d11);
        this.f3098l = ((-d) * d11) - (d11 * dSqrt2);
        this.f3099m = 0.0d;
    }
}
