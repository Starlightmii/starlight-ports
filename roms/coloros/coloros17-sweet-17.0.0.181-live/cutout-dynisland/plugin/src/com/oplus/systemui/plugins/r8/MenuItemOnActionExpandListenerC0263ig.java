package com.oplus.systemui.plugins.r8;

import android.view.MenuItem;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ig, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class MenuItemOnActionExpandListenerC0263ig implements MenuItem.OnActionExpandListener {
    public final MenuItem.OnActionExpandListener a;
    public final /* synthetic */ MenuItemC0291jg b;

    public MenuItemOnActionExpandListenerC0263ig(MenuItemC0291jg menuItemC0291jg, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.b = menuItemC0291jg;
        this.a = onActionExpandListener;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionCollapse(MenuItem menuItem) {
        return this.a.onMenuItemActionCollapse(this.b.f(menuItem));
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionExpand(MenuItem menuItem) {
        return this.a.onMenuItemActionExpand(this.b.f(menuItem));
    }
}
