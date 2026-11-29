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
import androidx.transition.y;
import com.google.android.material.badge.BadgeState$State;
import com.google.android.material.internal.ParcelableSparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class f implements MenuPresenter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public NavigationBarMenuView f4637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4639c;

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
        return this.f4639c;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final MenuView getMenuView(ViewGroup viewGroup) {
        return this.f4637a;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final void initForMenu(Context context, MenuBuilder menuBuilder) {
        this.f4637a.B = menuBuilder;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final void onCloseMenu(MenuBuilder menuBuilder, boolean z10) {
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SparseArray sparseArray;
        if (parcelable instanceof NavigationBarPresenter$SavedState) {
            NavigationBarMenuView navigationBarMenuView = this.f4637a;
            NavigationBarPresenter$SavedState navigationBarPresenter$SavedState = (NavigationBarPresenter$SavedState) parcelable;
            int i7 = navigationBarPresenter$SavedState.f4611a;
            int size = navigationBarMenuView.B.size();
            for (int i10 = 0; i10 < size; i10++) {
                MenuItem item = navigationBarMenuView.B.getItem(i10);
                if (i7 == item.getItemId()) {
                    navigationBarMenuView.f4592g = i7;
                    navigationBarMenuView.f4593h = i10;
                    item.setChecked(true);
                    break;
                }
            }
            Context context = this.f4637a.getContext();
            ParcelableSparseArray parcelableSparseArray = navigationBarPresenter$SavedState.f4612b;
            SparseArray sparseArray2 = new SparseArray(parcelableSparseArray.size());
            for (int i11 = 0; i11 < parcelableSparseArray.size(); i11++) {
                int iKeyAt = parcelableSparseArray.keyAt(i11);
                BadgeState$State badgeState$State = (BadgeState$State) parcelableSparseArray.valueAt(i11);
                if (badgeState$State == null) {
                    throw new IllegalArgumentException("BadgeDrawable's savedState cannot be null");
                }
                sparseArray2.put(iKeyAt, new d6.a(context, badgeState$State));
            }
            NavigationBarMenuView navigationBarMenuView2 = this.f4637a;
            navigationBarMenuView2.getClass();
            int i12 = 0;
            while (true) {
                int size2 = sparseArray2.size();
                sparseArray = navigationBarMenuView2.f4601q;
                if (i12 >= size2) {
                    break;
                }
                int iKeyAt2 = sparseArray2.keyAt(i12);
                if (sparseArray.indexOfKey(iKeyAt2) < 0) {
                    sparseArray.append(iKeyAt2, sparseArray2.get(iKeyAt2));
                }
                i12++;
            }
            NavigationBarItemView[] navigationBarItemViewArr = navigationBarMenuView2.f4591f;
            if (navigationBarItemViewArr != null) {
                for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                    navigationBarItemView.setBadge((d6.a) sparseArray.get(navigationBarItemView.getId()));
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final Parcelable onSaveInstanceState() {
        NavigationBarPresenter$SavedState navigationBarPresenter$SavedState = new NavigationBarPresenter$SavedState();
        navigationBarPresenter$SavedState.f4611a = this.f4637a.getSelectedItemId();
        SparseArray<d6.a> badgeDrawables = this.f4637a.getBadgeDrawables();
        ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
        for (int i7 = 0; i7 < badgeDrawables.size(); i7++) {
            int iKeyAt = badgeDrawables.keyAt(i7);
            d6.a aVarValueAt = badgeDrawables.valueAt(i7);
            if (aVarValueAt == null) {
                throw new IllegalArgumentException("badgeDrawable cannot be null");
            }
            parcelableSparseArray.put(iKeyAt, aVarValueAt.f5494e.f5502a);
        }
        navigationBarPresenter$SavedState.f4612b = parcelableSparseArray;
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
        if (this.f4638b) {
            return;
        }
        if (z10) {
            this.f4637a.a();
            return;
        }
        NavigationBarMenuView navigationBarMenuView = this.f4637a;
        MenuBuilder menuBuilder = navigationBarMenuView.B;
        if (menuBuilder == null || navigationBarMenuView.f4591f == null) {
            return;
        }
        int size = menuBuilder.size();
        if (size != navigationBarMenuView.f4591f.length) {
            navigationBarMenuView.a();
            return;
        }
        int i7 = navigationBarMenuView.f4592g;
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = navigationBarMenuView.B.getItem(i10);
            if (item.isChecked()) {
                navigationBarMenuView.f4592g = item.getItemId();
                navigationBarMenuView.f4593h = i10;
            }
        }
        if (i7 != navigationBarMenuView.f4592g && (aVar = navigationBarMenuView.f4587a) != null) {
            y.a(navigationBarMenuView, aVar);
        }
        boolean zE = NavigationBarMenuView.e(navigationBarMenuView.f4590e, navigationBarMenuView.B.getVisibleItems().size());
        for (int i11 = 0; i11 < size; i11++) {
            navigationBarMenuView.A.f4638b = true;
            navigationBarMenuView.f4591f[i11].setLabelVisibilityMode(navigationBarMenuView.f4590e);
            navigationBarMenuView.f4591f[i11].setShifting(zE);
            navigationBarMenuView.f4591f[i11].initialize((MenuItemImpl) navigationBarMenuView.B.getItem(i11), 0);
            navigationBarMenuView.A.f4638b = false;
        }
    }
}
