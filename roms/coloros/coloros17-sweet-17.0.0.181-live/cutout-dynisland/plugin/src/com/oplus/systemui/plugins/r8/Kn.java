package com.oplus.systemui.plugins.r8;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class Kn {
    public final double a;
    public final double b;

    public Kn(double d, double d2) {
        new HashMap();
        this.a = d;
        this.b = d2;
    }

    public static Kn a(double d, double d2) {
        C0093cc c0093ccA = C0093cc.a(d, d2, 50.0d);
        double dAbs = Math.abs(c0093ccA.b - d2);
        for (double d3 = 1.0d; d3 < 50.0d && Math.round(d2) != Math.round(c0093ccA.b); d3 += 1.0d) {
            C0093cc c0093ccA2 = C0093cc.a(d, d2, 50.0d + d3);
            double dAbs2 = Math.abs(c0093ccA2.b - d2);
            if (dAbs2 < dAbs) {
                dAbs = dAbs2;
                c0093ccA = c0093ccA2;
            }
            C0093cc c0093ccA3 = C0093cc.a(d, d2, 50.0d - d3);
            double dAbs3 = Math.abs(c0093ccA3.b - d2);
            if (dAbs3 < dAbs) {
                dAbs = dAbs3;
                c0093ccA = c0093ccA3;
            }
        }
        return new Kn(d, d2);
    }
}
