package com.oplus.systemui.plugins.r8;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0439oo extends AbstractC0411no {
    public final /* synthetic */ C0668x2 a;
    public final /* synthetic */ ViewTreeObserverOnPreDrawListenerC0467po b;

    public C0439oo(ViewTreeObserverOnPreDrawListenerC0467po viewTreeObserverOnPreDrawListenerC0467po, C0668x2 c0668x2) {
        this.b = viewTreeObserverOnPreDrawListenerC0467po;
        this.a = c0668x2;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0355lo
    public final void d(AbstractC0383mo abstractC0383mo) {
        ((ArrayList) this.a.get(this.b.c)).remove(abstractC0383mo);
        abstractC0383mo.y(this);
    }
}
