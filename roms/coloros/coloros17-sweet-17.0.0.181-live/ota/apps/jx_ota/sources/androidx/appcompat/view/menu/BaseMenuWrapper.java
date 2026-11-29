package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import k.j;
import w.b;

/* JADX INFO: loaded from: classes.dex */
abstract class BaseMenuWrapper {
    final Context mContext;
    private j mMenuItems;
    private j mSubMenus;

    public BaseMenuWrapper(Context context) {
        this.mContext = context;
    }

    public final MenuItem getMenuItemWrapper(MenuItem menuItem) {
        if (!(menuItem instanceof b)) {
            return menuItem;
        }
        b bVar = (b) menuItem;
        if (this.mMenuItems == null) {
            this.mMenuItems = new j();
        }
        MenuItem menuItem2 = (MenuItem) this.mMenuItems.getOrDefault(bVar, null);
        if (menuItem2 != null) {
            return menuItem2;
        }
        MenuItemWrapperICS menuItemWrapperICS = new MenuItemWrapperICS(this.mContext, bVar);
        this.mMenuItems.put(bVar, menuItemWrapperICS);
        return menuItemWrapperICS;
    }

    public final SubMenu getSubMenuWrapper(SubMenu subMenu) {
        return subMenu;
    }

    public final void internalClear() {
        j jVar = this.mMenuItems;
        if (jVar != null) {
            jVar.clear();
        }
        j jVar2 = this.mSubMenus;
        if (jVar2 != null) {
            jVar2.clear();
        }
    }

    public final void internalRemoveGroup(int i9) {
        if (this.mMenuItems == null) {
            return;
        }
        int i10 = 0;
        while (true) {
            j jVar = this.mMenuItems;
            if (i10 >= jVar.c) {
                return;
            }
            if (((b) jVar.h(i10)).getGroupId() == i9) {
                this.mMenuItems.i(i10);
                i10--;
            }
            i10++;
        }
    }

    public final void internalRemoveItem(int i9) {
        if (this.mMenuItems == null) {
            return;
        }
        int i10 = 0;
        while (true) {
            j jVar = this.mMenuItems;
            if (i10 >= jVar.c) {
                return;
            }
            if (((b) jVar.h(i10)).getItemId() == i9) {
                this.mMenuItems.i(i10);
                return;
            }
            i10++;
        }
    }
}
