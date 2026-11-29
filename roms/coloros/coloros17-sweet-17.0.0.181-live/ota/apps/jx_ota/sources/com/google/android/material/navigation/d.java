package com.google.android.material.navigation;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;

/* JADX INFO: loaded from: classes.dex */
public final class d extends MenuBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f5656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5657b;

    public d(Context context, Class cls, int i9) {
        super(context);
        this.f5656a = cls;
        this.f5657b = i9;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    public final MenuItem addInternal(int i9, int i10, int i11, CharSequence charSequence) {
        int size = size() + 1;
        int i12 = this.f5657b;
        if (size <= i12) {
            stopDispatchingItemsChanged();
            MenuItem menuItemAddInternal = super.addInternal(i9, i10, i11, charSequence);
            if (menuItemAddInternal instanceof MenuItemImpl) {
                ((MenuItemImpl) menuItemAddInternal).setExclusiveCheckable(true);
            }
            startDispatchingItemsChanged();
            return menuItemAddInternal;
        }
        String simpleName = this.f5656a.getSimpleName();
        StringBuilder sb2 = new StringBuilder("Maximum number of items supported by ");
        sb2.append(simpleName);
        sb2.append(" is ");
        sb2.append(i12);
        sb2.append(". Limit can be checked with ");
        throw new IllegalArgumentException(androidx.view.e.p(sb2, simpleName, "#getMaxItemCount()"));
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder, android.view.Menu
    public final SubMenu addSubMenu(int i9, int i10, int i11, CharSequence charSequence) {
        throw new UnsupportedOperationException(this.f5656a.getSimpleName().concat(" does not support submenus"));
    }
}
