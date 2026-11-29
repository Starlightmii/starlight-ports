package com.oplus.systemui.plugins.r8;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Qq extends Vq {
    public final WindowInsets c;
    public Lc d;

    public Qq(Wq wq, WindowInsets windowInsets) {
        super(wq);
        this.d = null;
        this.c = windowInsets;
    }

    @Override // com.oplus.systemui.plugins.r8.Vq
    public final Lc g() {
        if (this.d == null) {
            WindowInsets windowInsets = this.c;
            this.d = Lc.a(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.d;
    }

    @Override // com.oplus.systemui.plugins.r8.Vq
    public boolean j() {
        return this.c.isRound();
    }

    @Override // com.oplus.systemui.plugins.r8.Vq
    public void k(Lc[] lcArr) {
    }

    @Override // com.oplus.systemui.plugins.r8.Vq
    public void l(Wq wq) {
    }
}
