package com.oplus.systemui.plugins.r8;

import android.window.OnBackInvokedCallback;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.e1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0137e1 implements OnBackInvokedCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0137e1(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        switch (this.a) {
            case 0:
                ((LayoutInflaterFactory2C0332l1) this.b).t();
                break;
            case 1:
                ((Runnable) this.b).run();
                break;
            default:
                ((com.oplus.systemui.plugins.seedling.card.window.b) this.b).r.c("navigation back");
                break;
        }
    }
}
