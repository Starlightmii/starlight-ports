package com.google.common.math;

/* JADX INFO: loaded from: classes.dex */
public final class e extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f6645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f6646b;

    public e(double d, double d10) {
        this.f6645a = d;
        this.f6646b = d10;
    }

    public final String toString() {
        return String.format("y = %g * x + %g", Double.valueOf(this.f6645a), Double.valueOf(this.f6646b));
    }
}
