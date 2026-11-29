package com.oplus.systemui.plugins.r8;

import android.util.SparseArray;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public final class H9 {
    public int a = 1;
    public final Dg b;
    public Dg c;
    public Dg d;
    public int e;
    public int f;

    public H9(Dg dg) {
        this.b = dg;
        this.c = dg;
    }

    public final int a(int i) {
        SparseArray sparseArray = this.c.a;
        Dg dg = sparseArray == null ? null : (Dg) sparseArray.get(i);
        int i2 = 1;
        int i3 = 2;
        if (this.a == 2) {
            if (dg != null) {
                this.c = dg;
                this.f++;
            } else if (i == 65038) {
                b();
            } else if (i != 65039) {
                Dg dg2 = this.c;
                if (dg2.b != null) {
                    i3 = 3;
                    if (this.f != 1) {
                        this.d = dg2;
                        b();
                    } else if (c()) {
                        this.d = this.c;
                        b();
                    } else {
                        b();
                    }
                } else {
                    b();
                }
            }
            i2 = i3;
        } else if (dg == null) {
            b();
        } else {
            this.a = 2;
            this.c = dg;
            this.f = 1;
            i2 = i3;
        }
        this.e = i;
        return i2;
    }

    public final void b() {
        this.a = 1;
        this.c = this.b;
        this.f = 0;
    }

    public final boolean c() {
        Bg bgB = this.c.b.b();
        int iA = bgB.a(6);
        return !(iA == 0 || ((ByteBuffer) bgB.e).get(iA + bgB.b) == 0) || this.e == 65039;
    }
}
