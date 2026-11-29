package com.google.android.material.navigation;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.MenuItem;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.view.menu.SubMenuBuilder;
import androidx.transition.t;
import com.google.android.material.badge.BadgeState$State;
import com.google.android.material.internal.ParcelableSparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class f implements MenuPresenter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public NavigationBarMenuView f5658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5659b;
    public int c;

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final boolean collapseItemActionView(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final boolean expandItemActionView(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final boolean flagActionItems() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final int getId() {
        return this.c;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final MenuView getMenuView(ViewGroup viewGroup) {
        return this.f5658a;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final void initForMenu(Context context, MenuBuilder menuBuilder) {
        this.f5658a.H = menuBuilder;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final void onCloseMenu(MenuBuilder menuBuilder, boolean z10) {
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SparseArray sparseArray;
        if (parcelable instanceof NavigationBarPresenter$SavedState) {
            NavigationBarMenuView navigationBarMenuView = this.f5658a;
            NavigationBarPresenter$SavedState navigationBarPresenter$SavedState = (NavigationBarPresenter$SavedState) parcelable;
            int i9 = navigationBarPresenter$SavedState.f5633a;
            int size = navigationBarMenuView.H.size();
            for (int i10 = 0; i10 < size; i10++) {
                MenuItem item = navigationBarMenuView.H.getItem(i10);
                if (i9 == item.getItemId()) {
                    navigationBarMenuView.f5620g = i9;
                    navigationBarMenuView.f5621h = i10;
                    item.setChecked(true);
                    break;
                }
            }
            Context context = this.f5658a.getContext();
            ParcelableSparseArray parcelableSparseArray = navigationBarPresenter$SavedState.f5634b;
            SparseArray sparseArray2 = new SparseArray(parcelableSparseArray.size());
            for (int i11 = 0; i11 < parcelableSparseArray.size(); i11++) {
                int iKeyAt = parcelableSparseArray.keyAt(i11);
                BadgeState$State badgeState$State = (BadgeState$State) parcelableSparseArray.valueAt(i11);
                if (badgeState$State == null) {
                    throw new IllegalArgumentException("BadgeDrawable's savedState cannot be null");
                }
                sparseArray2.put(iKeyAt, new o5.a(context, o5.a.f11996u, o5.a.f11995t, badgeState$State));
            }
            NavigationBarMenuView navigationBarMenuView2 = this.f5658a;
            navigationBarMenuView2.getClass();
            int i12 = 0;
            while (true) {
                int size2 = sparseArray2.size();
                sparseArray = navigationBarMenuView2.f5630w;
                if (i12 >= size2) {
                    break;
                }
                int iKeyAt2 = sparseArray2.keyAt(i12);
                if (sparseArray.indexOfKey(iKeyAt2) < 0) {
                    sparseArray.append(iKeyAt2, sparseArray2.get(iKeyAt2));
                }
                i12++;
            }
            NavigationBarItemView[] navigationBarItemViewArr = navigationBarMenuView2.f5619f;
            if (navigationBarItemViewArr != null) {
                for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                    navigationBarItemView.setBadge((o5.a) sparseArray.get(navigationBarItemView.getId()));
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final Parcelable onSaveInstanceState() {
        NavigationBarPresenter$SavedState navigationBarPresenter$SavedState = new NavigationBarPresenter$SavedState();
        navigationBarPresenter$SavedState.f5633a = this.f5658a.getSelectedItemId();
        SparseArray<o5.a> badgeDrawables = this.f5658a.getBadgeDrawables();
        ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
        for (int i9 = 0; i9 < badgeDrawables.size(); i9++) {
            int iKeyAt = badgeDrawables.keyAt(i9);
            o5.a aVarValueAt = badgeDrawables.valueAt(i9);
            if (aVarValueAt == null) {
                throw new IllegalArgumentException("badgeDrawable cannot be null");
            }
            parcelableSparseArray.put(iKeyAt, aVarValueAt.f11999e.f12008a);
        }
        navigationBarPresenter$SavedState.f5634b = parcelableSparseArray;
        return navigationBarPresenter$SavedState;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final boolean onSubMenuSelected(SubMenuBuilder subMenuBuilder) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final void setCallback(MenuPresenter.Callback callback) {
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final void updateMenuView(boolean z10) {
        androidx.transition.a aVar;
        if (this.f5659b) {
            return;
        }
        if (z10) {
            this.f5658a.a();
            return;
        }
        NavigationBarMenuView navigationBarMenuView = this.f5658a;
        MenuBuilder menuBuilder = navigationBarMenuView.H;
        if (menuBuilder == null || navigationBarMenuView.f5619f == null) {
            return;
        }
        int size = menuBuilder.size();
        if (size != navigationBarMenuView.f5619f.length) {
            navigationBarMenuView.a();
            return;
        }
        int i9 = navigationBarMenuView.f5620g;
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = navigationBarMenuView.H.getItem(i10);
            if (item.isChecked()) {
                navigationBarMenuView.f5620g = item.getItemId();
                navigationBarMenuView.f5621h = i10;
            }
        }
        if (i9 != navigationBarMenuView.f5620g && (aVar = navigationBarMenuView.f5616a) != null) {
            t.a(navigationBarMenuView, aVar);
        }
        boolean zE = NavigationBarMenuView.e(navigationBarMenuView.f5618e, navigationBarMenuView.H.getVisibleItems().size());
        for (int i11 = 0; i11 < size; i11++) {
            navigationBarMenuView.G.f5659b = true;
            navigationBarMenuView.f5619f[i11].setLabelVisibilityMode(navigationBarMenuView.f5618e);
            navigationBarMenuView.f5619f[i11].setShifting(zE);
            navigationBarMenuView.f5619f[i11].initialize((MenuItemImpl) navigationBarMenuView.H.getItem(i11), 0);
            navigationBarMenuView.G.f5659b = false;
        }
    }
}
