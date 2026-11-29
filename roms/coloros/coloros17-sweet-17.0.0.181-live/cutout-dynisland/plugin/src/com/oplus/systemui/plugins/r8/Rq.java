package com.oplus.systemui.plugins.r8;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Rq extends Qq {
    public Lc e;

    public Rq(Wq wq, WindowInsets windowInsets) {
        super(wq, windowInsets);
        this.e = null;
    }

    @Override // com.oplus.systemui.plugins.r8.Vq
    public Wq b() {
        return Wq.b(this.c.consumeStableInsets(), null);
    }

    @Override // com.oplus.systemui.plugins.r8.Vq
    public Wq c() {
        return Wq.b(this.c.consumeSystemWindowInsets(), null);
    }

    @Override // com.oplus.systemui.plugins.r8.Vq
    public final Lc f() {
        if (this.e == null) {
            WindowInsets windowInsets = this.c;
            this.e = Lc.a(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.e;
    }

    @Override // com.oplus.systemui.plugins.r8.Vq
    public boolean i() {
        return this.c.isConsumed();
    }
}
