package com.oplus.systemui.plugins.r8;

import androidx.appcompat.widget.SearchView;

/* JADX INFO: loaded from: classes2.dex */
public final class Hk implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ SearchView c;

    public /* synthetic */ Hk(SearchView searchView, int i) {
        this.b = i;
        this.c = searchView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                this.c.s();
                break;
            default:
                AbstractC0311k8 abstractC0311k8 = this.c.P;
                if (abstractC0311k8 instanceof Tm) {
                    abstractC0311k8.b(null);
                }
                break;
        }
    }
}
