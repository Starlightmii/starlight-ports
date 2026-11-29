package com.oplus.systemui.plugins.r8;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes2.dex */
public final class Nn extends ViewGroup.MarginLayoutParams {
    public int a;
    public int b;

    public Nn(Nn nn) {
        super((ViewGroup.MarginLayoutParams) nn);
        this.a = 0;
        this.a = nn.a;
    }

    public Nn(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.a = 0;
    }
}
