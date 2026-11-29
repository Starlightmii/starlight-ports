package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.R$layout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.BaseMenuPresenter;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.view.menu.SubMenuBuilder;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class q extends BaseMenuPresenter implements i0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Drawable f823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f824c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f825e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f826f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f827g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f828h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f829i;
    public final SparseBooleanArray j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public n f830k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public i f831l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public k f832m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public j f833n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final o f834o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f835p;

    public q(Context context) {
        super(context, R$layout.abc_action_menu_layout, R$layout.abc_action_menu_item_layout);
        this.j = new SparseBooleanArray();
        this.f834o = new o(this);
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter
    public final void bindItemView(MenuItemImpl menuItemImpl, MenuView.ItemView itemView) {
        itemView.initialize(menuItemImpl, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) itemView;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.mMenuView);
        if (this.f833n == null) {
            this.f833n = new j(this);
        }
        actionMenuItemView.setPopupCallback(this.f833n);
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter
    public final boolean filterLeftoverView(ViewGroup viewGroup, int i7) {
        if (viewGroup.getChildAt(i7) == this.f822a) {
            return false;
        }
        return super.filterLeftoverView(viewGroup, i7);
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    public final boolean flagActionItems() {
        ArrayList<MenuItemImpl> visibleItems;
        int size;
        boolean z10;
        boolean z11;
        boolean z12;
        MenuBuilder menuBuilder = this.mMenu;
        View view = null;
        boolean z13 = false;
        if (menuBuilder != null) {
            visibleItems = menuBuilder.getVisibleItems();
            size = visibleItems.size();
        } else {
            visibleItems = null;
            size = 0;
        }
        int i7 = this.f828h;
        int i10 = this.f827g;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) this.mMenuView;
        int i11 = 0;
        boolean z14 = false;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            z10 = true;
            if (i11 >= size) {
                break;
            }
            MenuItemImpl menuItemImpl = visibleItems.get(i11);
            if (menuItemImpl.requiresActionButton()) {
                i12++;
            } else if (menuItemImpl.requestsActionButton()) {
                i13++;
            } else {
                z14 = true;
            }
            if (this.f829i && menuItemImpl.isActionViewExpanded()) {
                i7 = 0;
            }
            i11++;
        }
        if (this.d && (z14 || i13 + i12 > i7)) {
            i7--;
        }
        int i14 = i7 - i12;
        SparseBooleanArray sparseBooleanArray = this.j;
        sparseBooleanArray.clear();
        int i15 = 0;
        int i16 = 0;
        while (i15 < size) {
            MenuItemImpl menuItemImpl2 = visibleItems.get(i15);
            if (menuItemImpl2.requiresActionButton()) {
                View itemView = getItemView(menuItemImpl2, view, viewGroup);
                itemView.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = itemView.getMeasuredWidth();
                i10 -= measuredWidth;
                if (i16 == 0) {
                    i16 = measuredWidth;
                }
                int groupId = menuItemImpl2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, z10);
                }
                menuItemImpl2.setIsActionButton(z10);
                z11 = z13;
                z12 = z10;
            } else if (menuItemImpl2.requestsActionButton()) {
                int groupId2 = menuItemImpl2.getGroupId();
                boolean z15 = sparseBooleanArray.get(groupId2);
                boolean z16 = ((i14 > 0 || z15) && i10 > 0) ? z10 : z13;
                if (z16) {
                    View itemView2 = getItemView(menuItemImpl2, view, viewGroup);
                    itemView2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    int measuredWidth2 = itemView2.getMeasuredWidth();
                    i10 -= measuredWidth2;
                    if (i16 == 0) {
                        i16 = measuredWidth2;
                    }
                    z16 &= i10 + i16 > 0 ? z10 : false;
                }
                boolean z17 = z16;
                if (z17 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, z10);
                } else if (z15) {
                    sparseBooleanArray.put(groupId2, false);
                    int i17 = 0;
                    while (i17 < i15) {
                        MenuItemImpl menuItemImpl3 = visibleItems.get(i17);
                        boolean z18 = z10;
                        if (menuItemImpl3.getGroupId() == groupId2) {
                            if (menuItemImpl3.isActionButton()) {
                                i14++;
                            }
                            menuItemImpl3.setIsActionButton(false);
                        }
                        i17++;
                        z10 = z18;
                    }
                }
                z12 = z10;
                if (z17) {
                    i14--;
                }
                menuItemImpl2.setIsActionButton(z17);
                z11 = false;
            } else {
                z11 = z13;
                z12 = z10;
                menuItemImpl2.setIsActionButton(z11);
            }
            i15++;
            z13 = z11;
            z10 = z12;
            view = null;
        }
        return z10;
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter
    public final View getItemView(MenuItemImpl menuItemImpl, View view, ViewGroup viewGroup) {
        View actionView = menuItemImpl.getActionView();
        if (actionView == null || menuItemImpl.hasCollapsibleActionView()) {
            actionView = super.getItemView(menuItemImpl, view, viewGroup);
        }
        actionView.setVisibility(menuItemImpl.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    public final MenuView getMenuView(ViewGroup viewGroup) {
        MenuView menuView = this.mMenuView;
        MenuView menuView2 = super.getMenuView(viewGroup);
        if (menuView != menuView2) {
            ((ActionMenuView) menuView2).setPresenter(this);
        }
        return menuView2;
    }

    public final boolean h() {
        Object obj;
        k kVar = this.f832m;
        if (kVar != null && (obj = this.mMenuView) != null) {
            ((View) obj).removeCallbacks(kVar);
            this.f832m = null;
            return true;
        }
        n nVar = this.f830k;
        if (nVar == null) {
            return false;
        }
        nVar.dismiss();
        return true;
    }

    public final boolean i() {
        n nVar = this.f830k;
        return nVar != null && nVar.isShowing();
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    public final void initForMenu(Context context, MenuBuilder menuBuilder) {
        super.initForMenu(context, menuBuilder);
        Resources resources = context.getResources();
        androidx.emoji2.text.l lVarB = androidx.emoji2.text.l.b(context);
        if (!this.f825e) {
            this.d = true;
        }
        this.f826f = lVarB.f1397a.getResources().getDisplayMetrics().widthPixels / 2;
        this.f828h = lVarB.c();
        int measuredWidth = this.f826f;
        if (this.d) {
            if (this.f822a == null) {
                m mVar = new m(this, this.mSystemContext);
                this.f822a = mVar;
                if (this.f824c) {
                    mVar.setImageDrawable(this.f823b);
                    this.f823b = null;
                    this.f824c = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f822a.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f822a.getMeasuredWidth();
        } else {
            this.f822a = null;
        }
        this.f827g = measuredWidth;
        float f2 = resources.getDisplayMetrics().density;
    }

    public final void j() {
        this.f828h = androidx.emoji2.text.l.b(this.mContext).c();
        MenuBuilder menuBuilder = this.mMenu;
        if (menuBuilder != null) {
            menuBuilder.onItemsChanged(true);
        }
    }

    public final void k(boolean z10) {
        if (z10) {
            super.onSubMenuSelected(null);
            return;
        }
        MenuBuilder menuBuilder = this.mMenu;
        if (menuBuilder != null) {
            menuBuilder.close(false);
        }
    }

    public final void l(ActionMenuView actionMenuView) {
        this.mMenuView = actionMenuView;
        actionMenuView.initialize(this.mMenu);
    }

    public final boolean m() {
        MenuBuilder menuBuilder;
        if (!this.d || i() || (menuBuilder = this.mMenu) == null || this.mMenuView == null || this.f832m != null || menuBuilder.getNonActionItems().isEmpty()) {
            return false;
        }
        k kVar = new k(0, this, new n(this, this.mContext, this.mMenu, this.f822a));
        this.f832m = kVar;
        ((View) this.mMenuView).post(kVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    public final void onCloseMenu(MenuBuilder menuBuilder, boolean z10) {
        h();
        i iVar = this.f831l;
        if (iVar != null) {
            iVar.dismiss();
        }
        super.onCloseMenu(menuBuilder, z10);
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final void onRestoreInstanceState(Parcelable parcelable) {
        int i7;
        MenuItem menuItemFindItem;
        if ((parcelable instanceof ActionMenuPresenter$SavedState) && (i7 = ((ActionMenuPresenter$SavedState) parcelable).f512a) > 0 && (menuItemFindItem = this.mMenu.findItem(i7)) != null) {
            onSubMenuSelected((SubMenuBuilder) menuItemFindItem.getSubMenu());
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public final Parcelable onSaveInstanceState() {
        ActionMenuPresenter$SavedState actionMenuPresenter$SavedState = new ActionMenuPresenter$SavedState();
        actionMenuPresenter$SavedState.f512a = this.f835p;
        return actionMenuPresenter$SavedState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    public final boolean onSubMenuSelected(SubMenuBuilder subMenuBuilder) {
        boolean z10 = false;
        if (subMenuBuilder.hasVisibleItems()) {
            SubMenuBuilder subMenuBuilder2 = subMenuBuilder;
            while (subMenuBuilder2.getParentMenu() != this.mMenu) {
                subMenuBuilder2 = (SubMenuBuilder) subMenuBuilder2.getParentMenu();
            }
            MenuItem item = subMenuBuilder2.getItem();
            ViewGroup viewGroup = (ViewGroup) this.mMenuView;
            View view = null;
            view = null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                for (int i7 = 0; i7 < childCount; i7++) {
                    View childAt = viewGroup.getChildAt(i7);
                    if ((childAt instanceof MenuView.ItemView) && ((MenuView.ItemView) childAt).getItemData() == item) {
                        view = childAt;
                        break;
                    }
                }
            }
            if (view != null) {
                this.f835p = subMenuBuilder.getItem().getItemId();
                int size = subMenuBuilder.size();
                for (int i10 = 0; i10 < size; i10++) {
                    MenuItem item2 = subMenuBuilder.getItem(i10);
                    if (item2.isVisible() && item2.getIcon() != null) {
                        z10 = true;
                        break;
                    }
                }
                i iVar = new i(this, this.mContext, subMenuBuilder, view);
                this.f831l = iVar;
                iVar.setForceShowIcon(z10);
                this.f831l.show();
                super.onSubMenuSelected(subMenuBuilder);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter
    public final boolean shouldIncludeItem(int i7, MenuItemImpl menuItemImpl) {
        return menuItemImpl.isActionButton();
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    public final void updateMenuView(boolean z10) {
        super.updateMenuView(z10);
        ((View) this.mMenuView).requestLayout();
        MenuBuilder menuBuilder = this.mMenu;
        boolean z11 = false;
        if (menuBuilder != null) {
            ArrayList<MenuItemImpl> actionItems = menuBuilder.getActionItems();
            int size = actionItems.size();
            for (int i7 = 0; i7 < size; i7++) {
                i0.e supportActionProvider = actionItems.get(i7).getSupportActionProvider();
                if (supportActionProvider != null) {
                    supportActionProvider.setSubUiVisibilityListener(this);
                }
            }
        }
        MenuBuilder menuBuilder2 = this.mMenu;
        ArrayList<MenuItemImpl> nonActionItems = menuBuilder2 != null ? menuBuilder2.getNonActionItems() : null;
        if (this.d && nonActionItems != null) {
            int size2 = nonActionItems.size();
            if (size2 == 1) {
                z11 = !nonActionItems.get(0).isActionViewExpanded();
            } else if (size2 > 0) {
                z11 = true;
            }
        }
        if (z11) {
            if (this.f822a == null) {
                this.f822a = new m(this, this.mSystemContext);
            }
            ViewGroup viewGroup = (ViewGroup) this.f822a.getParent();
            if (viewGroup != this.mMenuView) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f822a);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.mMenuView;
                actionMenuView.addView(this.f822a, actionMenuView.generateOverflowButtonLayoutParams());
            }
        } else {
            m mVar = this.f822a;
            if (mVar != null) {
                Object parent = mVar.getParent();
                Object obj = this.mMenuView;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f822a);
                }
            }
        }
        ((ActionMenuView) this.mMenuView).setOverflowReserved(this.d);
    }
}
