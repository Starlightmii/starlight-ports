package com.google.android.material.navigation;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;

/* JADX INFO: loaded from: classes.dex */
public final class d extends MenuBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f4635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4636b;

    public d(Context context, Class cls, int i7) {
        super(context);
        this.f4635a = cls;
        this.f4636b = i7;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    public final MenuItem addInternal(int i7, int i10, int i11, CharSequence charSequence) {
        int size = size() + 1;
        int i12 = this.f4636b;
        if (size <= i12) {
            stopDispatchingItemsChanged();
            MenuItem menuItemAddInternal = super.addInternal(i7, i10, i11, charSequence);
            if (menuItemAddInternal instanceof MenuItemImpl) {
                ((MenuItemImpl) menuItemAddInternal).setExclusiveCheckable(true);
            }
            startDispatchingItemsChanged();
            return menuItemAddInternal;
        }
        String simpleName = this.f4635a.getSimpleName();
        StringBuilder sb = new StringBuilder("Maximum number of items supported by ");
        sb.append(simpleName);
        sb.append(" is ");
        sb.append(i12);
        sb.append(". Limit can be checked with ");
        throw new IllegalArgumentException(a0.c.q(sb, simpleName, "#getMaxItemCount()"));
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder, android.view.Menu
    public final SubMenu addSubMenu(int i7, int i10, int i11, CharSequence charSequence) {
        throw new UnsupportedOperationException(this.f4635a.getSimpleName().concat(" does not support submenus"));
    }
}
