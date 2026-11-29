package com.oplus.systemui.plugins.r8;

import android.view.animation.BaseInterpolator;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.j5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0280j5 extends BaseInterpolator {
    public final double a;
    public final double b;
    public final double c;
    public final float d;
    public final double e;
    public float f = -1.0f;
    public final double g;
    public boolean h;

    public C0280j5(double d, double d2, double d3) {
        double dSqrt = Math.sqrt(d <= 0.0d ? 40.0d : d);
        this.a = dSqrt;
        d2 = d2 <= 0.0d ? 1.15d : d2;
        this.b = d2;
        double dMin = Math.min(Math.abs(d3), 20000.0d) / ((double) 15000.0f);
        this.c = dMin;
        this.d = 1.0f;
        if (d2 < 1.0d) {
            double dSqrt2 = Math.sqrt(1.0d - (d2 * d2)) * dSqrt;
            this.g = dSqrt2;
            this.e = ((d2 * dSqrt) - dMin) / dSqrt2;
        } else if (Double.compare(1.0d, d2) == 0) {
            this.e = (-dMin) + dSqrt;
        } else {
            this.e = (d2 * dSqrt) + (-dMin);
        }
    }

    public final float a(float f) {
        double d;
        double dCosh;
        float f2 = (f >= 0.0f ? f : 0.0f) * this.d;
        double d2 = this.b;
        double d3 = this.a;
        double d4 = f2;
        double dExp = Math.exp((-d2) * d3 * d4);
        double d5 = this.e;
        if (d2 >= 1.0d) {
            if (Double.compare(1.0d, d2) == 0) {
                dCosh = Math.exp(((double) (-f2)) * d3) * ((d5 * d4) + 1.0d);
            } else {
                double dSqrt = Math.sqrt((d2 * d2) - 1.0d) * d3;
                boolean z = this.h;
                d = 1.0d;
                double d6 = this.c;
                if (z) {
                    double d7 = (d3 * d2) + (-d6);
                    double d8 = d2 * d4;
                    dCosh = ((Math.cosh(d8) * dSqrt) + (Math.sinh(d8) * d7)) * (dExp / dSqrt);
                } else {
                    double d9 = ((double) f) * dSqrt;
                    dCosh = ((Math.cosh(d9) * dSqrt) + (Math.sinh(d9) * ((d2 * d3) + (-d6)))) * (dExp / dSqrt);
                }
            }
            return (float) (d - dCosh);
        }
        double d10 = this.g * d4;
        dCosh = ((Math.sin(d10) * d5) + Math.cos(d10)) * dExp;
        d = 1.0d;
        return (float) (d - dCosh);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        if (this.f == -1.0f) {
            float f2 = 1.0f;
            float fA = a(1.0f);
            if (fA != 0.0f && !Float.isNaN(fA)) {
                f2 = fA;
            }
            this.f = f2;
        }
        return a(f) / this.f;
    }
}
