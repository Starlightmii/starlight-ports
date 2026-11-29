package com.oplus.systemui.plugins.r8;

import android.view.ActionProvider;
import android.view.View;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.gg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class ActionProviderVisibilityListenerC0208gg implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public final /* synthetic */ MenuItemC0291jg b;
    public Wg c;

    public ActionProviderVisibilityListenerC0208gg(MenuItemC0291jg menuItemC0291jg, ActionProvider actionProvider) {
        this.b = menuItemC0291jg;
        this.a = actionProvider;
    }

    public final View a(C0180fg c0180fg) {
        return this.a.onCreateActionView(c0180fg);
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        Wg wg = this.c;
        if (wg != null) {
            MenuC0069bg menuC0069bg = ((C0180fg) wg.c).n;
            menuC0069bg.h = true;
            menuC0069bg.p(true);
        }
    }
}
