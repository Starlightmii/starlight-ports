package com.google.common.math;

import com.google.common.base.y;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f6652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f6653b;
    public double c;
    public double d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f6654e;

    public static double c(double d, double d10) {
        if (Double.isFinite(d)) {
            return d10;
        }
        if (Double.isFinite(d10) || d == d10) {
            return d;
        }
        return Double.NaN;
    }

    public final void a(double d) {
        long j2 = this.f6652a;
        if (j2 == 0) {
            this.f6652a = 1L;
            this.f6653b = d;
            this.d = d;
            this.f6654e = d;
            if (Double.isFinite(d)) {
                return;
            }
            this.c = Double.NaN;
            return;
        }
        this.f6652a = j2 + 1;
        if (Double.isFinite(d) && Double.isFinite(this.f6653b)) {
            double d10 = this.f6653b;
            double d11 = d - d10;
            double d12 = (d11 / this.f6652a) + d10;
            this.f6653b = d12;
            this.c = ((d - d12) * d11) + this.c;
        } else {
            this.f6653b = c(this.f6653b, d);
            this.c = Double.NaN;
        }
        this.d = Math.min(this.d, d);
        this.f6654e = Math.max(this.f6654e, d);
    }

    public final void b(p pVar) {
        long j2 = pVar.f6652a;
        if (j2 == 0) {
            return;
        }
        y.q(j2 != 0);
        double d = pVar.f6653b;
        double d10 = pVar.c;
        y.q(pVar.f6652a != 0);
        double d11 = pVar.d;
        y.q(pVar.f6652a != 0);
        double d12 = pVar.f6654e;
        long j3 = this.f6652a;
        if (j3 == 0) {
            this.f6652a = j2;
            this.f6653b = d;
            this.c = d10;
            this.d = d11;
            this.f6654e = d12;
            return;
        }
        this.f6652a = j3 + j2;
        if (Double.isFinite(this.f6653b) && Double.isFinite(d)) {
            double d13 = this.f6653b;
            double d14 = d - d13;
            double d15 = j2;
            double d16 = ((d14 * d15) / this.f6652a) + d13;
            this.f6653b = d16;
            this.c = ((d - d16) * d14 * d15) + d10 + this.c;
        } else {
            this.f6653b = c(this.f6653b, d);
            this.c = Double.NaN;
        }
        this.d = Math.min(this.d, d11);
        this.f6654e = Math.max(this.f6654e, d12);
    }

    public final Stats d() {
        return new Stats(this.f6652a, this.f6653b, this.c, this.d, this.f6654e);
    }
}
