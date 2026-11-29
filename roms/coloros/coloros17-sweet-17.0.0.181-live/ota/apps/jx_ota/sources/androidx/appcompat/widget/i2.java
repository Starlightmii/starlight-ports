package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import androidx.appcompat.view.menu.MenuAdapter;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;

/* JADX INFO: loaded from: classes.dex */
public final class i2 extends d2 implements e2 {
    public e2 F;

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.appcompat.widget.MenuPopupWindow$MenuDropDownListView, androidx.appcompat.widget.r1] */
    @Override // androidx.appcompat.widget.d2
    public final r1 l(final Context context, final boolean z10) {
        ?? r0 = new r1(context, z10) { // from class: androidx.appcompat.widget.MenuPopupWindow$MenuDropDownListView

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            public final int f632s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public final int f633t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public e2 f634u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public MenuItemImpl f635v;

            {
                super(context, z10);
                if (1 == h2.a(context.getResources().getConfiguration())) {
                    this.f632s = 21;
                    this.f633t = 22;
                } else {
                    this.f632s = 22;
                    this.f633t = 21;
                }
            }

            @Override // androidx.appcompat.widget.r1, android.view.View
            public final boolean onHoverEvent(MotionEvent motionEvent) {
                MenuAdapter menuAdapter;
                int headersCount;
                int iPointToPosition;
                int i9;
                if (this.f634u != null) {
                    ListAdapter adapter = getAdapter();
                    if (adapter instanceof HeaderViewListAdapter) {
                        HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                        headersCount = headerViewListAdapter.getHeadersCount();
                        menuAdapter = (MenuAdapter) headerViewListAdapter.getWrappedAdapter();
                    } else {
                        menuAdapter = (MenuAdapter) adapter;
                        headersCount = 0;
                    }
                    MenuItemImpl item = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i9 = iPointToPosition - headersCount) < 0 || i9 >= menuAdapter.getCount()) ? null : menuAdapter.getItem(i9);
                    MenuItemImpl menuItemImpl = this.f635v;
                    if (menuItemImpl != item) {
                        MenuBuilder adapterMenu = menuAdapter.getAdapterMenu();
                        if (menuItemImpl != null) {
                            this.f634u.onItemHoverExit(adapterMenu, menuItemImpl);
                        }
                        this.f635v = item;
                        if (item != null) {
                            this.f634u.onItemHoverEnter(adapterMenu, item);
                        }
                    }
                }
                return super.onHoverEvent(motionEvent);
            }

            @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
            public final boolean onKeyDown(int i9, KeyEvent keyEvent) {
                ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
                if (listMenuItemView != null && i9 == this.f632s) {
                    if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                        performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                    }
                    return true;
                }
                if (listMenuItemView == null || i9 != this.f633t) {
                    return super.onKeyDown(i9, keyEvent);
                }
                setSelection(-1);
                ListAdapter adapter = getAdapter();
                (adapter instanceof HeaderViewListAdapter ? (MenuAdapter) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (MenuAdapter) adapter).getAdapterMenu().close(false);
                return true;
            }

            public void setHoverListener(e2 e2Var) {
                this.f634u = e2Var;
            }

            @Override // androidx.appcompat.widget.r1, android.widget.AbsListView
            public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
                super.setSelector(drawable);
            }
        };
        r0.setHoverListener(this);
        return r0;
    }

    @Override // androidx.appcompat.widget.e2
    public final void onItemHoverEnter(MenuBuilder menuBuilder, MenuItem menuItem) {
        e2 e2Var = this.F;
        if (e2Var != null) {
            e2Var.onItemHoverEnter(menuBuilder, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.e2
    public final void onItemHoverExit(MenuBuilder menuBuilder, MenuItem menuItem) {
        e2 e2Var = this.F;
        if (e2Var != null) {
            e2Var.onItemHoverExit(menuBuilder, menuItem);
        }
    }
}
