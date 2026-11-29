package com.oplus.systemui.plugins.r8;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes2.dex */
public final class Dg {
    public final SparseArray a;
    public G9 b;

    public Dg(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(G9 g9, int i, int i2) {
        int iA = g9.a(i);
        SparseArray sparseArray = this.a;
        Dg dg = sparseArray == null ? null : (Dg) sparseArray.get(iA);
        if (dg == null) {
            dg = new Dg(1);
            sparseArray.put(g9.a(i), dg);
        }
        if (i2 > i) {
            dg.a(g9, i + 1, i2);
        } else {
            dg.b = g9;
        }
    }
}
