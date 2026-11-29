package com.oplus.systemui.plugins.r8;

import android.widget.PopupWindow;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.lg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0347lg implements PopupWindow.OnDismissListener {
    public final /* synthetic */ C0403ng b;

    public C0347lg(C0403ng c0403ng) {
        this.b = c0403ng;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.b.c();
    }
}
