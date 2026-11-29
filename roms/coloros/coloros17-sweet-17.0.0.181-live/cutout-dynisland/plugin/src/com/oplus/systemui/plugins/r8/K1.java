package com.oplus.systemui.plugins.r8;

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* JADX INFO: loaded from: classes2.dex */
public final class K1 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ D1 b;
    public final /* synthetic */ L1 c;

    public K1(L1 l1, D1 d1) {
        this.c = l1;
        this.b = d1;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        ViewTreeObserver viewTreeObserver = this.c.E.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.b);
        }
    }
}
