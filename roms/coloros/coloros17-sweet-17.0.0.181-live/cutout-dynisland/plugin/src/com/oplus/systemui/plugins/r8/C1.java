package com.oplus.systemui.plugins.r8;

/* JADX INFO: loaded from: classes2.dex */
public final class C1 extends AbstractViewOnTouchListenerC0398nb {
    public final /* synthetic */ L1 k;
    public final /* synthetic */ P1 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1(P1 p1, P1 p2, L1 l1) {
        super(p2);
        this.l = p1;
        this.k = l1;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractViewOnTouchListenerC0398nb
    public final Wl b() {
        return this.k;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractViewOnTouchListenerC0398nb
    public final boolean c() {
        P1 p1 = this.l;
        if (p1.getInternalPopup().b()) {
            return true;
        }
        p1.g.l(F1.b(p1), F1.a(p1));
        return true;
    }
}
