package x3;

import android.view.animation.BaseInterpolator;

/* JADX INFO: loaded from: classes.dex */
public final class k extends BaseInterpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f10448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f10449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f10450c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f10451e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f10452f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double f10453g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f10454h;

    public k(double d, double d2) {
        this(Math.pow(6.283185307179586d / (d == 0.0d ? 1.0d : d), 2.0d), 1.0d - d2, 0.0d);
    }

    public final float a(float f2) {
        double d;
        double dCosh;
        float f10 = (f2 >= 0.0f ? f2 : 0.0f) * this.d;
        double d2 = this.f10449b;
        double d9 = this.f10448a;
        double d10 = f10;
        double dExp = Math.exp((-d2) * d9 * d10);
        double d11 = this.f10451e;
        if (d2 >= 1.0d) {
            if (Double.compare(1.0d, d2) == 0) {
                dCosh = Math.exp(((double) (-f10)) * d9) * ((d11 * d10) + 1.0d);
            } else {
                double dSqrt = Math.sqrt((d2 * d2) - 1.0d) * d9;
                boolean z10 = this.f10454h;
                d = 1.0d;
                double d12 = this.f10450c;
                if (z10) {
                    double d13 = (d9 * d2) + (-d12);
                    double d14 = d2 * d10;
                    dCosh = ((Math.cosh(d14) * dSqrt) + (Math.sinh(d14) * d13)) * (dExp / dSqrt);
                } else {
                    double d15 = ((double) f2) * dSqrt;
                    dCosh = ((Math.cosh(d15) * dSqrt) + (Math.sinh(d15) * ((d2 * d9) + (-d12)))) * (dExp / dSqrt);
                }
            }
            return (float) (d - dCosh);
        }
        double d16 = this.f10453g * d10;
        dCosh = ((Math.sin(d16) * d11) + Math.cos(d16)) * dExp;
        d = 1.0d;
        return (float) (d - dCosh);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f2) {
        if (this.f10452f == -1.0f) {
            float f10 = 1.0f;
            float fA = a(1.0f);
            if (fA != 0.0f && !Float.isNaN(fA)) {
                f10 = fA;
            }
            this.f10452f = f10;
        }
        return a(f2) / this.f10452f;
    }

    public k(double d, double d2, double d9) {
        this.f10452f = -1.0f;
        double dSqrt = Math.sqrt(d <= 0.0d ? 40.0d : d);
        this.f10448a = dSqrt;
        d2 = d2 <= 0.0d ? 1.15d : d2;
        this.f10449b = d2;
        double dMin = Math.min(Math.abs(d9), 20000.0d) / ((double) 15000.0f);
        this.f10450c = dMin;
        this.d = 1.0f;
        if (d2 < 1.0d) {
            double dSqrt2 = Math.sqrt(1.0d - (d2 * d2)) * dSqrt;
            this.f10453g = dSqrt2;
            this.f10451e = ((d2 * dSqrt) - dMin) / dSqrt2;
        } else if (Double.compare(1.0d, d2) == 0) {
            this.f10451e = (-dMin) + dSqrt;
        } else {
            this.f10451e = (d2 * dSqrt) + (-dMin);
        }
    }
}
