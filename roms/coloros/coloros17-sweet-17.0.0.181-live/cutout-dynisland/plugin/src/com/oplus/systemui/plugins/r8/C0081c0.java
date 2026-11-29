package com.oplus.systemui.plugins.r8;

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0081c0 extends AbstractViewOnTouchListenerC0398nb {
    public final /* synthetic */ int k = 0;
    public final /* synthetic */ View l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0081c0(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.l = actionMenuItemView;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractViewOnTouchListenerC0398nb
    public final Wl b() {
        C0136e0 c0136e0;
        switch (this.k) {
            case 0:
                AbstractC0109d0 abstractC0109d0 = ((ActionMenuItemView) this.l).m;
                if (abstractC0109d0 == null || (c0136e0 = ((C0164f0) abstractC0109d0).a.u) == null) {
                    return null;
                }
                return c0136e0.a();
            default:
                C0136e0 c0136e1 = ((C0220h0) this.l).e.t;
                if (c0136e1 == null) {
                    return null;
                }
                return c0136e1.a();
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractViewOnTouchListenerC0398nb
    public final boolean c() {
        Wl wlB;
        switch (this.k) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) this.l;
                InterfaceC0041ag interfaceC0041ag = actionMenuItemView.k;
                return interfaceC0041ag != null && interfaceC0041ag.b(actionMenuItemView.h) && (wlB = b()) != null && wlB.b();
            default:
                ((C0220h0) this.l).e.l();
                return true;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractViewOnTouchListenerC0398nb
    public boolean d() {
        switch (this.k) {
            case 1:
                C0275j0 c0275j0 = ((C0220h0) this.l).e;
                if (c0275j0.v != null) {
                    return false;
                }
                c0275j0.d();
                return true;
            default:
                return super.d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0081c0(C0220h0 c0220h0, C0220h0 c0220h1) {
        super(c0220h1);
        this.l = c0220h0;
    }
}
