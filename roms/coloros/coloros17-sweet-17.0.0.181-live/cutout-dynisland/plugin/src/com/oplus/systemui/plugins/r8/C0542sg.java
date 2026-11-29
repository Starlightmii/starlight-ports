package com.oplus.systemui.plugins.r8;

import android.content.Context;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.sg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0542sg extends Je implements InterfaceC0152eg {
    public C0248i0 A;

    @Override // com.oplus.systemui.plugins.r8.Je
    public final C0340l9 a(Context context, boolean z) {
        C0514rg c0514rg = new C0514rg(context, z);
        c0514rg.setHoverListener(this);
        return c0514rg;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0152eg
    public final void n(MenuC0069bg menuC0069bg, C0180fg c0180fg) {
        C0248i0 c0248i0 = this.A;
        if (c0248i0 != null) {
            c0248i0.n(menuC0069bg, c0180fg);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0152eg
    public final void o(MenuC0069bg menuC0069bg, C0180fg c0180fg) {
        C0248i0 c0248i0 = this.A;
        if (c0248i0 != null) {
            c0248i0.o(menuC0069bg, c0180fg);
        }
    }
}
