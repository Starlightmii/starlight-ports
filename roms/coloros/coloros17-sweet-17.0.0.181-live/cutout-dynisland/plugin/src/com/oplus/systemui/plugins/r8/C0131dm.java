package com.oplus.systemui.plugins.r8;

import androidx.constraintlayout.solver.SolverVariable$Type;
import java.util.Arrays;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.dm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0131dm {
    public boolean a;
    public float e;
    public SolverVariable$Type i;
    public int b = -1;
    public int c = -1;
    public int d = 0;
    public boolean f = false;
    public final float[] g = new float[9];
    public final float[] h = new float[9];
    public A2[] j = new A2[16];
    public int k = 0;
    public int l = 0;

    public C0131dm(SolverVariable$Type solverVariable$Type) {
        this.i = solverVariable$Type;
    }

    public final void a(A2 a2) {
        int i = 0;
        while (true) {
            int i2 = this.k;
            if (i >= i2) {
                A2[] a2Arr = this.j;
                if (i2 >= a2Arr.length) {
                    this.j = (A2[]) Arrays.copyOf(a2Arr, a2Arr.length * 2);
                }
                A2[] a2Arr2 = this.j;
                int i3 = this.k;
                a2Arr2[i3] = a2;
                this.k = i3 + 1;
                return;
            }
            if (this.j[i] == a2) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void b(A2 a2) {
        int i = this.k;
        int i2 = 0;
        while (i2 < i) {
            if (this.j[i2] == a2) {
                while (i2 < i - 1) {
                    A2[] a2Arr = this.j;
                    int i3 = i2 + 1;
                    a2Arr[i2] = a2Arr[i3];
                    i2 = i3;
                }
                this.k--;
                return;
            }
            i2++;
        }
    }

    public final void c() {
        this.i = SolverVariable$Type.e;
        this.d = 0;
        this.b = -1;
        this.c = -1;
        this.e = 0.0f;
        this.f = false;
        int i = this.k;
        for (int i2 = 0; i2 < i; i2++) {
            this.j[i2] = null;
        }
        this.k = 0;
        this.l = 0;
        this.a = false;
        Arrays.fill(this.h, 0.0f);
    }

    public final void d(A2 a2) {
        int i = this.k;
        for (int i2 = 0; i2 < i; i2++) {
            this.j[i2].h(a2, false);
        }
        this.k = 0;
    }

    public final String toString() {
        return "" + this.b;
    }
}
