package com.oplus.systemui.plugins.r8;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class Y5 extends AbstractC0411no {
    public boolean a = false;
    public final ViewGroup b;

    public Y5(ViewGroup viewGroup) {
        this.b = viewGroup;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0411no, com.oplus.systemui.plugins.r8.InterfaceC0355lo
    public final void a(AbstractC0383mo abstractC0383mo) {
        AbstractC0134dq.b(this.b, false);
        this.a = true;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0411no, com.oplus.systemui.plugins.r8.InterfaceC0355lo
    public final void b() {
        AbstractC0134dq.b(this.b, false);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0411no, com.oplus.systemui.plugins.r8.InterfaceC0355lo
    public final void c() {
        AbstractC0134dq.b(this.b, true);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0355lo
    public final void d(AbstractC0383mo abstractC0383mo) {
        if (!this.a) {
            AbstractC0134dq.b(this.b, false);
        }
        abstractC0383mo.y(this);
    }
}
