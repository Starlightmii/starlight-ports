package com.oplus.systemui.plugins.r8;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.c4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0085c4 extends RecyclerView.OnScrollListener {
    public boolean a = false;
    public final /* synthetic */ C0113d4 b;

    public C0085c4(C0113d4 c0113d4) {
        this.b = c0113d4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0 && this.a) {
            this.a = false;
            this.b.d();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        if (i == 0 && i2 == 0) {
            return;
        }
        this.a = true;
    }
}
