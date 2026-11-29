package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class Qm extends MenuC0069bg implements SubMenu {
    public final MenuC0069bg A;
    public final C0180fg B;

    public Qm(Context context, MenuC0069bg menuC0069bg, C0180fg c0180fg) {
        super(context);
        this.A = menuC0069bg;
        this.B = c0180fg;
    }

    @Override // com.oplus.systemui.plugins.r8.MenuC0069bg
    public final boolean d(C0180fg c0180fg) {
        return this.A.d(c0180fg);
    }

    @Override // com.oplus.systemui.plugins.r8.MenuC0069bg
    public final boolean e(MenuC0069bg menuC0069bg, MenuItem menuItem) {
        return super.e(menuC0069bg, menuItem) || this.A.e(menuC0069bg, menuItem);
    }

    @Override // com.oplus.systemui.plugins.r8.MenuC0069bg
    public final boolean f(C0180fg c0180fg) {
        return this.A.f(c0180fg);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.B;
    }

    @Override // com.oplus.systemui.plugins.r8.MenuC0069bg
    public final String j() {
        C0180fg c0180fg = this.B;
        int i = c0180fg != null ? c0180fg.a : 0;
        if (i == 0) {
            return null;
        }
        return AbstractC0517rj.h(i, "android:menu:actionviewstates:");
    }

    @Override // com.oplus.systemui.plugins.r8.MenuC0069bg
    public final MenuC0069bg k() {
        return this.A.k();
    }

    @Override // com.oplus.systemui.plugins.r8.MenuC0069bg
    public final boolean m() {
        return this.A.m();
    }

    @Override // com.oplus.systemui.plugins.r8.MenuC0069bg
    public final boolean n() {
        return this.A.n();
    }

    @Override // com.oplus.systemui.plugins.r8.MenuC0069bg
    public final boolean o() {
        return this.A.o();
    }

    @Override // com.oplus.systemui.plugins.r8.MenuC0069bg, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.A.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        u(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        u(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        u(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.B.setIcon(drawable);
        return this;
    }

    @Override // com.oplus.systemui.plugins.r8.MenuC0069bg, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.A.setQwertyMode(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i) {
        u(0, null, i, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i) {
        u(i, null, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i) {
        this.B.setIcon(i);
        return this;
    }
}
