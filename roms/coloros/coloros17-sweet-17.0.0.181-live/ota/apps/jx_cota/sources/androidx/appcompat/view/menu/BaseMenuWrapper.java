package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import c0.b;
import l.l;

/* JADX INFO: loaded from: classes.dex */
abstract class BaseMenuWrapper {
    final Context mContext;
    private l mMenuItems;
    private l mSubMenus;

    public BaseMenuWrapper(Context context) {
        this.mContext = context;
    }

    public final MenuItem getMenuItemWrapper(MenuItem menuItem) {
        if (!(menuItem instanceof b)) {
            return menuItem;
        }
        b bVar = (b) menuItem;
        if (this.mMenuItems == null) {
            this.mMenuItems = new l();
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
        l lVar = this.mMenuItems;
        if (lVar != null) {
            lVar.clear();
        }
        l lVar2 = this.mSubMenus;
        if (lVar2 != null) {
            lVar2.clear();
        }
    }

    public final void internalRemoveGroup(int i7) {
        if (this.mMenuItems == null) {
            return;
        }
        int i10 = 0;
        while (true) {
            l lVar = this.mMenuItems;
            if (i10 >= lVar.f6872c) {
                return;
            }
            if (((b) lVar.h(i10)).getGroupId() == i7) {
                this.mMenuItems.j(i10);
                i10--;
            }
            i10++;
        }
    }

    public final void internalRemoveItem(int i7) {
        if (this.mMenuItems == null) {
            return;
        }
        int i10 = 0;
        while (true) {
            l lVar = this.mMenuItems;
            if (i10 >= lVar.f6872c) {
                return;
            }
            if (((b) lVar.h(i10)).getItemId() == i7) {
                this.mMenuItems.j(i10);
                return;
            }
            i10++;
        }
    }
}
