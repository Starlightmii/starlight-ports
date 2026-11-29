package com.oplus.systemui.plugins.r8;

import android.animation.ArgbEvaluator;

/* JADX INFO: loaded from: classes2.dex */
public final class Km {
    public static final ArgbEvaluator j = new ArgbEvaluator();
    public final B4 a;
    public int c;
    public final int d;
    public C0086c5 g;
    public final C0336l5 h;
    public final C0448p5 i;
    public final Jm b = new Jm(this);
    public float e = 0.0f;
    public float f = Float.MAX_VALUE;

    public Km(C0336l5 c0336l5, C0448p5 c0448p5, String str, int i) {
        this.h = c0336l5;
        this.i = c0448p5;
        this.a = new B4(str, 5);
        b();
        this.d = i;
    }

    public final void a(float f, boolean z) {
        b();
        this.g.f(this.b);
        if (z) {
            this.g.j(this.e);
            this.g.k(f);
        } else {
            C0086c5 c0086c5 = this.g;
            if (c0086c5.i) {
                c0086c5.k(f);
                this.g.n();
            }
            c(f);
        }
        this.f = Float.MAX_VALUE;
    }

    public final void b() {
        if (this.g != null) {
            return;
        }
        C0086c5 c0086c5 = new C0086c5(this, this.a);
        this.g = c0086c5;
        c0086c5.z = new C0253i5();
    }

    public final void c(float f) {
        this.e = f;
        this.c = ((Integer) j.evaluate(f / 10000.0f, 0, Integer.valueOf(this.d))).intValue();
        C0336l5 c0336l5 = this.h;
        if (c0336l5 != null) {
            c0336l5.invalidateSelf();
        }
        C0448p5 c0448p5 = this.i;
        if (c0448p5 != null) {
            c0448p5.invalidate();
        }
        float f2 = this.e;
        if (f2 > this.f) {
            this.f = Float.MAX_VALUE;
            if (f2 >= 10000.0f) {
                this.g.a(this.b);
            } else {
                a(0.0f, true);
            }
        }
    }
}
