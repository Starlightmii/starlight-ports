package com.oplus.systemui.plugins.r8;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Tq extends Sq {
    public Tq(Wq wq, WindowInsets windowInsets) {
        super(wq, windowInsets);
    }

    @Override // com.oplus.systemui.plugins.r8.Vq
    public Wq h(int i, int i2, int i3, int i4) {
        return Wq.b(this.c.inset(i, i2, i3, i4), null);
    }
}
