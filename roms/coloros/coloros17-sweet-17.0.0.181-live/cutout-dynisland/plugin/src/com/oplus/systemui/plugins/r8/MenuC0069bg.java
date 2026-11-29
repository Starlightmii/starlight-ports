package com.oplus.systemui.plugins.r8;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.bg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class MenuC0069bg implements Menu {
    public static final int[] z = {1, 4, 5, 3, 2, 0};
    public final Context a;
    public final Resources b;
    public boolean c;
    public final boolean d;
    public Zf e;
    public final ArrayList f;
    public final ArrayList g;
    public boolean h;
    public final ArrayList i;
    public final ArrayList j;
    public boolean k;
    public CharSequence m;
    public Drawable n;
    public View o;
    public C0180fg w;
    public boolean y;
    public int l = 0;
    public boolean p = false;
    public boolean q = false;
    public boolean r = false;
    public boolean s = false;
    public boolean t = false;
    public final ArrayList u = new ArrayList();
    public final CopyOnWriteArrayList v = new CopyOnWriteArrayList();
    public boolean x = false;

    public MenuC0069bg(Context context) {
        boolean z2 = false;
        this.a = context;
        Resources resources = context.getResources();
        this.b = resources;
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = true;
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = true;
        if (resources.getConfiguration().keyboard != 1 && AbstractC0051aq.b(ViewConfiguration.get(context))) {
            z2 = true;
        }
        this.d = z2;
    }

    public final C0180fg a(int i, int i2, int i3, CharSequence charSequence) {
        int i4;
        int i5 = ((-65536) & i3) >> 16;
        if (i5 < 0 || i5 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        int i6 = (z[i5] << 16) | (65535 & i3);
        C0180fg c0180fg = new C0180fg(this, i, i2, i3, i6, charSequence, this.l);
        ArrayList arrayList = this.f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((C0180fg) arrayList.get(size)).d <= i6) {
                i4 = size + 1;
                arrayList.add(i4, c0180fg);
                p(true);
                return c0180fg;
            }
        }
        i4 = 0;
        arrayList.add(i4, c0180fg);
        p(true);
        return c0180fg;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        int i5;
        PackageManager packageManager = this.a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i4 & 1) == 0) {
            removeGroup(i);
        }
        for (int i6 = 0; i6 < size; i6++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i6);
            int i7 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i7 < 0 ? intent : intentArr[i7]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            C0180fg c0180fgA = a(i, i2, i3, resolveInfo.loadLabel(packageManager));
            c0180fgA.setIcon(resolveInfo.loadIcon(packageManager));
            c0180fgA.g = intent2;
            if (menuItemArr != null && (i5 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i5] = c0180fgA;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public final void b(InterfaceC0598ug interfaceC0598ug, Context context) {
        this.v.add(new WeakReference(interfaceC0598ug));
        interfaceC0598ug.j(context, this);
        this.k = true;
    }

    public final void c(boolean z2) {
        if (this.t) {
            return;
        }
        this.t = true;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.v;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            InterfaceC0598ug interfaceC0598ug = (InterfaceC0598ug) weakReference.get();
            if (interfaceC0598ug == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                interfaceC0598ug.a(this, z2);
            }
        }
        this.t = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        C0180fg c0180fg = this.w;
        if (c0180fg != null) {
            d(c0180fg);
        }
        this.f.clear();
        p(true);
    }

    public final void clearHeader() {
        this.n = null;
        this.m = null;
        this.o = null;
        p(false);
    }

    @Override // android.view.Menu
    public final void close() {
        c(true);
    }

    public boolean d(C0180fg c0180fg) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.v;
        boolean zE = false;
        if (!copyOnWriteArrayList.isEmpty() && this.w == c0180fg) {
            w();
            for (WeakReference weakReference : copyOnWriteArrayList) {
                InterfaceC0598ug interfaceC0598ug = (InterfaceC0598ug) weakReference.get();
                if (interfaceC0598ug != null) {
                    zE = interfaceC0598ug.e(c0180fg);
                    if (zE) {
                        break;
                    }
                } else {
                    copyOnWriteArrayList.remove(weakReference);
                }
            }
            v();
            if (zE) {
                this.w = null;
            }
        }
        return zE;
    }

    public boolean e(MenuC0069bg menuC0069bg, MenuItem menuItem) {
        Zf zf = this.e;
        return zf != null && zf.g(menuC0069bg, menuItem);
    }

    public boolean f(C0180fg c0180fg) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.v;
        boolean zK = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        w();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            InterfaceC0598ug interfaceC0598ug = (InterfaceC0598ug) weakReference.get();
            if (interfaceC0598ug != null) {
                zK = interfaceC0598ug.k(c0180fg);
                if (zK) {
                    break;
                }
            } else {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        v();
        if (zK) {
            this.w = c0180fg;
        }
        return zK;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i) {
        MenuItem menuItemFindItem;
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0180fg c0180fg = (C0180fg) arrayList.get(i2);
            if (c0180fg.a == i) {
                return c0180fg;
            }
            if (c0180fg.hasSubMenu() && (menuItemFindItem = c0180fg.o.findItem(i)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    public final C0180fg g(int i, KeyEvent keyEvent) {
        ArrayList arrayList = this.u;
        arrayList.clear();
        h(arrayList, i, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (C0180fg) arrayList.get(0);
        }
        boolean zN = n();
        for (int i2 = 0; i2 < size; i2++) {
            C0180fg c0180fg = (C0180fg) arrayList.get(i2);
            char c = zN ? c0180fg.j : c0180fg.h;
            char[] cArr = keyData.meta;
            if ((c == cArr[0] && (metaState & 2) == 0) || ((c == cArr[2] && (metaState & 2) != 0) || (zN && c == '\b' && i == 67))) {
                return c0180fg;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i) {
        return (MenuItem) this.f.get(i);
    }

    public final void h(ArrayList arrayList, int i, KeyEvent keyEvent) {
        boolean zN = n();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i == 67) {
            ArrayList arrayList2 = this.f;
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                C0180fg c0180fg = (C0180fg) arrayList2.get(i2);
                if (c0180fg.hasSubMenu()) {
                    c0180fg.o.h(arrayList, i, keyEvent);
                }
                char c = zN ? c0180fg.j : c0180fg.h;
                if ((modifiers & 69647) == ((zN ? c0180fg.k : c0180fg.i) & 69647) && c != 0) {
                    char[] cArr = keyData.meta;
                    if ((c == cArr[0] || c == cArr[2] || (zN && c == '\b' && i == 67)) && c0180fg.isEnabled()) {
                        arrayList.add(c0180fg);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        if (this.y) {
            return true;
        }
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((C0180fg) arrayList.get(i)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public final void i() {
        ArrayList arrayListL = l();
        if (this.k) {
            CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.v;
            boolean zH = false;
            for (WeakReference weakReference : copyOnWriteArrayList) {
                InterfaceC0598ug interfaceC0598ug = (InterfaceC0598ug) weakReference.get();
                if (interfaceC0598ug == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    zH |= interfaceC0598ug.h();
                }
            }
            ArrayList arrayList = this.i;
            ArrayList arrayList2 = this.j;
            if (zH) {
                arrayList.clear();
                arrayList2.clear();
                int size = arrayListL.size();
                for (int i = 0; i < size; i++) {
                    C0180fg c0180fg = (C0180fg) arrayListL.get(i);
                    if ((c0180fg.x & 32) == 32) {
                        arrayList.add(c0180fg);
                    } else {
                        arrayList2.add(c0180fg);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(l());
            }
            this.k = false;
        }
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return g(i, keyEvent) != null;
    }

    public String j() {
        return "android:menu:actionviewstates";
    }

    public MenuC0069bg k() {
        return this;
    }

    public final ArrayList l() {
        boolean z2 = this.h;
        ArrayList arrayList = this.g;
        if (!z2) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            C0180fg c0180fg = (C0180fg) arrayList2.get(i);
            if (c0180fg.isVisible()) {
                arrayList.add(c0180fg);
            }
        }
        this.h = false;
        this.k = true;
        return arrayList;
    }

    public boolean m() {
        return this.x;
    }

    public boolean n() {
        return this.c;
    }

    public boolean o() {
        return this.d;
    }

    public final void p(boolean z2) {
        if (this.p) {
            this.q = true;
            if (z2) {
                this.r = true;
                return;
            }
            return;
        }
        if (z2) {
            this.h = true;
            this.k = true;
        }
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.v;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        w();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            InterfaceC0598ug interfaceC0598ug = (InterfaceC0598ug) weakReference.get();
            if (interfaceC0598ug == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                interfaceC0598ug.c();
            }
        }
        v();
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i, int i2) {
        return q(findItem(i), null, i2);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        C0180fg c0180fgG = g(i, keyEvent);
        boolean zQ = c0180fgG != null ? q(c0180fgG, null, i2) : false;
        if ((i2 & 2) != 0) {
            c(true);
        }
        return zQ;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0018  */
    /* JADX WARN: Code duplicated, block: B:32:0x0051  */
    /* JADX WARN: Code duplicated, block: B:35:0x0058  */
    /* JADX WARN: Code duplicated, block: B:37:0x005f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0064  */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x0079  */
    /* JADX WARN: Code duplicated, block: B:50:0x0082  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x00ae A[SYNTHETIC] */
    public final boolean q(MenuItem menuItem, InterfaceC0598ug interfaceC0598ug, int i) {
        ActionProviderVisibilityListenerC0208gg actionProviderVisibilityListenerC0208gg;
        boolean zExpandActionView;
        ActionProviderVisibilityListenerC0208gg actionProviderVisibilityListenerC0208gg2;
        boolean z2;
        Qm qm;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList;
        InterfaceC0598ug interfaceC0598ug2;
        C0180fg c0180fg = (C0180fg) menuItem;
        boolean zG = false;
        if (c0180fg == null || !c0180fg.isEnabled()) {
            return false;
        }
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = c0180fg.p;
        if (onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(c0180fg)) {
            MenuC0069bg menuC0069bg = c0180fg.n;
            if (menuC0069bg.e(menuC0069bg, c0180fg)) {
                zExpandActionView = true;
            } else {
                Intent intent = c0180fg.g;
                if (intent != null) {
                    try {
                        menuC0069bg.a.startActivity(intent);
                    } catch (ActivityNotFoundException e) {
                        Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e);
                        actionProviderVisibilityListenerC0208gg = c0180fg.A;
                        if (actionProviderVisibilityListenerC0208gg == null) {
                        }
                        zExpandActionView = false;
                        actionProviderVisibilityListenerC0208gg2 = c0180fg.A;
                        if (actionProviderVisibilityListenerC0208gg2 == null) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (c0180fg.e()) {
                            zExpandActionView |= c0180fg.expandActionView();
                            if (zExpandActionView) {
                                c(true);
                            }
                        } else if (c0180fg.hasSubMenu()) {
                            if ((i & 4) == 0) {
                                c(false);
                            }
                            if (!c0180fg.hasSubMenu()) {
                                Qm qm2 = new Qm(this.a, this, c0180fg);
                                c0180fg.o = qm2;
                                qm2.setHeaderTitle(c0180fg.e);
                            }
                            qm = c0180fg.o;
                            if (z2) {
                                MenuItemC0291jg menuItemC0291jg = actionProviderVisibilityListenerC0208gg2.b;
                                actionProviderVisibilityListenerC0208gg2.a.onPrepareSubMenu(qm);
                            }
                            copyOnWriteArrayList = this.v;
                            if (!copyOnWriteArrayList.isEmpty()) {
                                if (interfaceC0598ug != null) {
                                }
                                for (WeakReference weakReference : copyOnWriteArrayList) {
                                    interfaceC0598ug2 = (InterfaceC0598ug) weakReference.get();
                                    if (interfaceC0598ug2 == null) {
                                        copyOnWriteArrayList.remove(weakReference);
                                    } else if (!zG) {
                                        zG = interfaceC0598ug2.g(qm);
                                    }
                                }
                            }
                            zExpandActionView |= zG;
                            if (!zExpandActionView) {
                                c(true);
                            }
                        } else {
                            if ((i & 4) == 0) {
                                c(false);
                            }
                            if (!c0180fg.hasSubMenu()) {
                                Qm qm3 = new Qm(this.a, this, c0180fg);
                                c0180fg.o = qm3;
                                qm3.setHeaderTitle(c0180fg.e);
                            }
                            qm = c0180fg.o;
                            if (z2) {
                                MenuItemC0291jg menuItemC0291jg2 = actionProviderVisibilityListenerC0208gg2.b;
                                actionProviderVisibilityListenerC0208gg2.a.onPrepareSubMenu(qm);
                            }
                            copyOnWriteArrayList = this.v;
                            if (!copyOnWriteArrayList.isEmpty()) {
                                zG = interfaceC0598ug != null ? interfaceC0598ug.g(qm) : false;
                                while (r8.hasNext()) {
                                    interfaceC0598ug2 = (InterfaceC0598ug) weakReference.get();
                                    if (interfaceC0598ug2 == null) {
                                        copyOnWriteArrayList.remove(weakReference);
                                    } else if (!zG) {
                                        zG = interfaceC0598ug2.g(qm);
                                    }
                                }
                            }
                            zExpandActionView |= zG;
                            if (!zExpandActionView) {
                                c(true);
                            }
                        }
                        return zExpandActionView;
                    }
                    zExpandActionView = true;
                } else {
                    actionProviderVisibilityListenerC0208gg = c0180fg.A;
                    if (actionProviderVisibilityListenerC0208gg == null && actionProviderVisibilityListenerC0208gg.a.onPerformDefaultAction()) {
                        zExpandActionView = true;
                    } else {
                        zExpandActionView = false;
                    }
                }
            }
        } else {
            zExpandActionView = true;
        }
        actionProviderVisibilityListenerC0208gg2 = c0180fg.A;
        if (actionProviderVisibilityListenerC0208gg2 == null && actionProviderVisibilityListenerC0208gg2.a.hasSubMenu()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (c0180fg.e()) {
            zExpandActionView |= c0180fg.expandActionView();
            if (zExpandActionView) {
                c(true);
            }
        } else if (c0180fg.hasSubMenu() || z2) {
            if ((i & 4) == 0) {
                c(false);
            }
            if (!c0180fg.hasSubMenu()) {
                Qm qm4 = new Qm(this.a, this, c0180fg);
                c0180fg.o = qm4;
                qm4.setHeaderTitle(c0180fg.e);
            }
            qm = c0180fg.o;
            if (z2) {
                MenuItemC0291jg menuItemC0291jg3 = actionProviderVisibilityListenerC0208gg2.b;
                actionProviderVisibilityListenerC0208gg2.a.onPrepareSubMenu(qm);
            }
            copyOnWriteArrayList = this.v;
            if (!copyOnWriteArrayList.isEmpty()) {
                if (interfaceC0598ug != null) {
                }
                while (r8.hasNext()) {
                    interfaceC0598ug2 = (InterfaceC0598ug) weakReference.get();
                    if (interfaceC0598ug2 == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    } else if (!zG) {
                        zG = interfaceC0598ug2.g(qm);
                    }
                }
            }
            zExpandActionView |= zG;
            if (!zExpandActionView) {
                c(true);
            }
        } else if ((i & 1) == 0) {
            c(true);
        }
        return zExpandActionView;
    }

    public final void r(InterfaceC0598ug interfaceC0598ug) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.v;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            InterfaceC0598ug interfaceC0598ug2 = (InterfaceC0598ug) weakReference.get();
            if (interfaceC0598ug2 == null || interfaceC0598ug2 == interfaceC0598ug) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
    }

    @Override // android.view.Menu
    public final void removeGroup(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (((C0180fg) arrayList.get(i3)).b == i) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 >= 0) {
            int size2 = arrayList.size() - i3;
            while (true) {
                int i4 = i2 + 1;
                if (i2 >= size2 || ((C0180fg) arrayList.get(i3)).b != i) {
                    break;
                }
                if (i3 >= 0) {
                    ArrayList arrayList2 = this.f;
                    if (i3 < arrayList2.size()) {
                        arrayList2.remove(i3);
                    }
                }
                i2 = i4;
            }
            p(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (((C0180fg) arrayList.get(i2)).a == i) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 >= 0) {
            ArrayList arrayList2 = this.f;
            if (i2 >= arrayList2.size()) {
                return;
            }
            arrayList2.remove(i2);
            p(true);
        }
    }

    public final void s(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(j());
        int size = this.f.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((Qm) item.getSubMenu()).s(bundle);
            }
        }
        int i2 = bundle.getInt("android:menu:expandedactionview");
        if (i2 <= 0 || (menuItemFindItem = findItem(i2)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i, boolean z2, boolean z3) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0180fg c0180fg = (C0180fg) arrayList.get(i2);
            if (c0180fg.b == i) {
                c0180fg.x = (c0180fg.x & (-5)) | (z3 ? 4 : 0);
                c0180fg.setCheckable(z2);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z2) {
        this.x = z2;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i, boolean z2) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0180fg c0180fg = (C0180fg) arrayList.get(i2);
            if (c0180fg.b == i) {
                c0180fg.setEnabled(z2);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i, boolean z2) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        boolean z3 = false;
        for (int i2 = 0; i2 < size; i2++) {
            C0180fg c0180fg = (C0180fg) arrayList.get(i2);
            if (c0180fg.b == i) {
                int i3 = c0180fg.x;
                int i4 = (i3 & (-9)) | (z2 ? 0 : 8);
                c0180fg.x = i4;
                if (i3 != i4) {
                    z3 = true;
                }
            }
        }
        if (z3) {
            p(true);
        }
    }

    public final void setOptionalIconsVisible(boolean z2) {
        this.s = z2;
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z2) {
        this.c = z2;
        p(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f.size();
    }

    public final void t(Bundle bundle) {
        int size = this.f.size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((Qm) item.getSubMenu()).t(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(j(), sparseArray);
        }
    }

    public final void u(int i, CharSequence charSequence, int i2, Drawable drawable, View view) {
        if (view != null) {
            this.o = view;
            this.m = null;
            this.n = null;
        } else {
            if (i > 0) {
                this.m = this.b.getText(i);
            } else if (charSequence != null) {
                this.m = charSequence;
            }
            if (i2 > 0) {
                this.n = S7.b(this.a, i2);
            } else if (drawable != null) {
                this.n = drawable;
            }
            this.o = null;
        }
        p(false);
    }

    public final void v() {
        this.p = false;
        if (this.q) {
            this.q = false;
            p(this.r);
        }
    }

    public final void w() {
        if (this.p) {
            return;
        }
        this.p = true;
        this.q = false;
        this.r = false;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i) {
        return a(0, 0, 0, this.b.getString(i));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, this.b.getString(i));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return a(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        C0180fg c0180fgA = a(i, i2, i3, charSequence);
        Qm qm = new Qm(this.a, this, c0180fgA);
        c0180fgA.o = qm;
        qm.setHeaderTitle(c0180fgA.e);
        return qm;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, int i4) {
        return a(i, i2, i3, this.b.getString(i4));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return addSubMenu(i, i2, i3, this.b.getString(i4));
    }
}
