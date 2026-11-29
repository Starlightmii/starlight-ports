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
public final class h2 extends d2 implements e2 {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public e2 f751z;

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.appcompat.widget.MenuPopupWindow$MenuDropDownListView, androidx.appcompat.widget.r1] */
    @Override // androidx.appcompat.widget.d2
    public final r1 l(final Context context, final boolean z10) {
        ?? r5 = new r1(context, z10) { // from class: androidx.appcompat.widget.MenuPopupWindow$MenuDropDownListView

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            public final int f571m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            public final int f572n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            public e2 f573o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            public MenuItemImpl f574p;

            {
                super(context, z10);
                if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
                    this.f571m = 21;
                    this.f572n = 22;
                } else {
                    this.f571m = 22;
                    this.f572n = 21;
                }
            }

            @Override // androidx.appcompat.widget.r1, android.view.View
            public final boolean onHoverEvent(MotionEvent motionEvent) {
                MenuAdapter menuAdapter;
                int headersCount;
                int iPointToPosition;
                int i7;
                if (this.f573o != null) {
                    ListAdapter adapter = getAdapter();
                    if (adapter instanceof HeaderViewListAdapter) {
                        HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                        headersCount = headerViewListAdapter.getHeadersCount();
                        menuAdapter = (MenuAdapter) headerViewListAdapter.getWrappedAdapter();
                    } else {
                        menuAdapter = (MenuAdapter) adapter;
                        headersCount = 0;
                    }
                    MenuItemImpl item = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i7 = iPointToPosition - headersCount) < 0 || i7 >= menuAdapter.getCount()) ? null : menuAdapter.getItem(i7);
                    MenuItemImpl menuItemImpl = this.f574p;
                    if (menuItemImpl != item) {
                        MenuBuilder adapterMenu = menuAdapter.getAdapterMenu();
                        if (menuItemImpl != null) {
                            this.f573o.onItemHoverExit(adapterMenu, menuItemImpl);
                        }
                        this.f574p = item;
                        if (item != null) {
                            this.f573o.onItemHoverEnter(adapterMenu, item);
                        }
                    }
                }
                return super.onHoverEvent(motionEvent);
            }

            @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
            public final boolean onKeyDown(int i7, KeyEvent keyEvent) {
                ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
                if (listMenuItemView != null && i7 == this.f571m) {
                    if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                        performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                    }
                    return true;
                }
                if (listMenuItemView == null || i7 != this.f572n) {
                    return super.onKeyDown(i7, keyEvent);
                }
                setSelection(-1);
                ListAdapter adapter = getAdapter();
                (adapter instanceof HeaderViewListAdapter ? (MenuAdapter) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (MenuAdapter) adapter).getAdapterMenu().close(false);
                return true;
            }

            public void setHoverListener(e2 e2Var) {
                this.f573o = e2Var;
            }

            @Override // androidx.appcompat.widget.r1, android.widget.AbsListView
            public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
                super.setSelector(drawable);
            }
        };
        r5.setHoverListener(this);
        return r5;
    }

    @Override // androidx.appcompat.widget.e2
    public final void onItemHoverEnter(MenuBuilder menuBuilder, MenuItem menuItem) {
        e2 e2Var = this.f751z;
        if (e2Var != null) {
            e2Var.onItemHoverEnter(menuBuilder, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.e2
    public final void onItemHoverExit(MenuBuilder menuBuilder, MenuItem menuItem) {
        e2 e2Var = this.f751z;
        if (e2Var != null) {
            e2Var.onItemHoverExit(menuBuilder, menuItem);
        }
    }
}
