package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import c0.a;

/* JADX INFO: loaded from: classes.dex */
public class MenuWrapperICS extends BaseMenuWrapper implements Menu {
    private final a mWrappedObject;

    public MenuWrapperICS(Context context, a aVar) {
        super(context);
        if (aVar == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.mWrappedObject = aVar;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return getMenuItemWrapper(this.mWrappedObject.add(charSequence));
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i7, int i10, int i11, ComponentName componentName, Intent[] intentArr, Intent intent, int i12, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int iAddIntentOptions = this.mWrappedObject.addIntentOptions(i7, i10, i11, componentName, intentArr, intent, i12, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i13 = 0; i13 < length; i13++) {
                menuItemArr[i13] = getMenuItemWrapper(menuItemArr2[i13]);
            }
        }
        return iAddIntentOptions;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return getSubMenuWrapper(this.mWrappedObject.addSubMenu(charSequence));
    }

    @Override // android.view.Menu
    public void clear() {
        internalClear();
        this.mWrappedObject.clear();
    }

    @Override // android.view.Menu
    public void close() {
        this.mWrappedObject.close();
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i7) {
        return getMenuItemWrapper(this.mWrappedObject.findItem(i7));
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i7) {
        return getMenuItemWrapper(this.mWrappedObject.getItem(i7));
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        return this.mWrappedObject.hasVisibleItems();
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i7, KeyEvent keyEvent) {
        return this.mWrappedObject.isShortcutKey(i7, keyEvent);
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i7, int i10) {
        return this.mWrappedObject.performIdentifierAction(i7, i10);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i7, KeyEvent keyEvent, int i10) {
        return this.mWrappedObject.performShortcut(i7, keyEvent, i10);
    }

    @Override // android.view.Menu
    public void removeGroup(int i7) {
        internalRemoveGroup(i7);
        this.mWrappedObject.removeGroup(i7);
    }

    @Override // android.view.Menu
    public void removeItem(int i7) {
        internalRemoveItem(i7);
        this.mWrappedObject.removeItem(i7);
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i7, boolean z10, boolean z11) {
        this.mWrappedObject.setGroupCheckable(i7, z10, z11);
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i7, boolean z10) {
        this.mWrappedObject.setGroupEnabled(i7, z10);
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i7, boolean z10) {
        this.mWrappedObject.setGroupVisible(i7, z10);
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z10) {
        this.mWrappedObject.setQwertyMode(z10);
    }

    @Override // android.view.Menu
    public int size() {
        return this.mWrappedObject.size();
    }

    @Override // android.view.Menu
    public MenuItem add(int i7) {
        return getMenuItemWrapper(this.mWrappedObject.add(i7));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i7) {
        return getSubMenuWrapper(this.mWrappedObject.addSubMenu(i7));
    }

    @Override // android.view.Menu
    public MenuItem add(int i7, int i10, int i11, CharSequence charSequence) {
        return getMenuItemWrapper(this.mWrappedObject.add(i7, i10, i11, charSequence));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i7, int i10, int i11, CharSequence charSequence) {
        return getSubMenuWrapper(this.mWrappedObject.addSubMenu(i7, i10, i11, charSequence));
    }

    @Override // android.view.Menu
    public MenuItem add(int i7, int i10, int i11, int i12) {
        return getMenuItemWrapper(this.mWrappedObject.add(i7, i10, i11, i12));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i7, int i10, int i11, int i12) {
        return getSubMenuWrapper(this.mWrappedObject.addSubMenu(i7, i10, i11, i12));
    }
}
