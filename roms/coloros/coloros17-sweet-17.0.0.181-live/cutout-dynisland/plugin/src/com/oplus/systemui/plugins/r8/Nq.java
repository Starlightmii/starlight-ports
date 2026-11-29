package com.oplus.systemui.plugins.r8;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Nq extends Pq {
    public final WindowInsets.Builder a;

    public Nq() {
        this.a = new WindowInsets.Builder();
    }

    @Override // com.oplus.systemui.plugins.r8.Pq
    public Wq b() {
        a();
        Wq wqB = Wq.b(this.a.build(), null);
        wqB.a.k(null);
        return wqB;
    }

    public void c(Lc lc) {
        this.a.setStableInsets(lc.b());
    }

    public void d(Lc lc) {
        this.a.setSystemWindowInsets(lc.b());
    }

    public Nq(Wq wq) {
        WindowInsets.Builder builder;
        super(wq);
        WindowInsets windowInsetsA = wq.a();
        if (windowInsetsA != null) {
            builder = new WindowInsets.Builder(windowInsetsA);
        } else {
            builder = new WindowInsets.Builder();
        }
        this.a = builder;
    }
}
