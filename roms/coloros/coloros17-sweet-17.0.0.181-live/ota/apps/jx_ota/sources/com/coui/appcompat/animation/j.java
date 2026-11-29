package com.coui.appcompat.animation;

import android.view.animation.BaseInterpolator;

/* JADX INFO: loaded from: classes.dex */
public final class j extends BaseInterpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f3293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f3294b;
    public final double c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f3295e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f3296f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double f3297g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3298h;

    public j(double d, double d10) {
        this(Math.pow(6.283185307179586d / (d == 0.0d ? 1.0d : d), 2.0d), 1.0d - d10, 0.0d);
    }

    public final float a(float f3) {
        double dCosh;
        double d;
        float f10 = (f3 >= 0.0f ? f3 : 0.0f) * this.d;
        double d10 = this.f3294b;
        double d11 = this.f3293a;
        double d12 = f10;
        double dExp = Math.exp((-d10) * d11 * d12);
        double d13 = this.f3295e;
        if (d10 >= 1.0d) {
            if (Double.compare(1.0d, d10) == 0) {
                dCosh = Math.exp(((double) (-f10)) * d11) * ((d13 * d12) + 1.0d);
            } else {
                double dSqrt = Math.sqrt((d10 * d10) - 1.0d) * d11;
                boolean z10 = this.f3298h;
                double d14 = this.c;
                if (z10) {
                    double d15 = (d11 * d10) + (-d14);
                    double d16 = d10 * d12;
                    dCosh = ((Math.cosh(d16) * dSqrt) + (Math.sinh(d16) * d15)) * (dExp / dSqrt);
                } else {
                    double d17 = ((double) f3) * dSqrt;
                    dCosh = ((Math.cosh(d17) * dSqrt) + (Math.sinh(d17) * ((d10 * d11) + (-d14)))) * (dExp / dSqrt);
                }
                d = 1.0d;
            }
            return (float) (d - dCosh);
        }
        double d18 = this.f3297g * d12;
        dCosh = ((Math.sin(d18) * d13) + Math.cos(d18)) * dExp;
        d = 1.0d;
        return (float) (d - dCosh);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f3) {
        if (this.f3296f == -1.0f) {
            float f10 = 1.0f;
            float fA = a(1.0f);
            if (fA != 0.0f && !Float.isNaN(fA)) {
                f10 = fA;
            }
            this.f3296f = f10;
        }
        return a(f3) / this.f3296f;
    }

    public j(double d, double d10, double d11) {
        this.f3296f = -1.0f;
        double dSqrt = Math.sqrt(d <= 0.0d ? 40.0d : d);
        this.f3293a = dSqrt;
        d10 = d10 <= 0.0d ? 1.15d : d10;
        this.f3294b = d10;
        double dMin = Math.min(Math.abs(d11), 20000.0d) / ((double) 15000.0f);
        this.c = dMin;
        this.d = 1.0f;
        if (d10 < 1.0d) {
            double dSqrt2 = Math.sqrt(1.0d - (d10 * d10)) * dSqrt;
            this.f3297g = dSqrt2;
            this.f3295e = ((d10 * dSqrt) - dMin) / dSqrt2;
        } else if (Double.compare(1.0d, d10) == 0) {
            this.f3295e = (-dMin) + dSqrt;
        } else {
            this.f3295e = (d10 * dSqrt) + (-dMin);
        }
    }
}
