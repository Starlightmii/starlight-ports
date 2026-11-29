package com.oplus.systemui.plugins.r8;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public final class Xm {
    public CharSequence A;
    public CharSequence B;
    public final /* synthetic */ Ym E;
    public final Menu a;
    public boolean h;
    public int i;
    public int j;
    public CharSequence k;
    public CharSequence l;
    public int m;
    public char n;
    public int o;
    public char p;
    public int q;
    public int r;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public int w;
    public String x;
    public String y;
    public ActionProviderVisibilityListenerC0208gg z;
    public ColorStateList C = null;
    public PorterDuff.Mode D = null;
    public int b = 0;
    public int c = 0;
    public int d = 0;
    public int e = 0;
    public boolean f = true;
    public boolean g = true;

    public Xm(Ym ym, Menu menu) {
        this.E = ym;
        this.a = menu;
    }

    public final Object a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.E.c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e);
            return null;
        }
    }

    public final void b(MenuItem menuItem) {
        boolean z = false;
        menuItem.setChecked(this.s).setVisible(this.t).setEnabled(this.u).setCheckable(this.r >= 1).setTitleCondensed(this.l).setIcon(this.m);
        int i = this.v;
        if (i >= 0) {
            menuItem.setShowAsAction(i);
        }
        String str = this.y;
        Ym ym = this.E;
        if (str != null) {
            if (ym.c.isRestricted()) {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
            if (ym.d == null) {
                ym.d = Ym.a(ym.c);
            }
            Object obj = ym.d;
            String str2 = this.y;
            Wm wm = new Wm();
            wm.b = obj;
            Class<?> cls = obj.getClass();
            try {
                wm.c = cls.getMethod(str2, Wm.d);
                menuItem.setOnMenuItemClickListener(wm);
            } catch (Exception e) {
                StringBuilder sbO = com.heytap.log.a.o("Couldn't resolve menu item onClick handler ", str2, " in class ");
                sbO.append(cls.getName());
                InflateException inflateException = new InflateException(sbO.toString());
                inflateException.initCause(e);
                throw inflateException;
            }
        }
        if (this.r >= 2) {
            if (menuItem instanceof C0180fg) {
                C0180fg c0180fg = (C0180fg) menuItem;
                c0180fg.x = (c0180fg.x & (-5)) | 4;
            } else if (menuItem instanceof MenuItemC0291jg) {
                MenuItemC0291jg menuItemC0291jg = (MenuItemC0291jg) menuItem;
                try {
                    Method method = menuItemC0291jg.d;
                    Zm zm = menuItemC0291jg.c;
                    if (method == null) {
                        menuItemC0291jg.d = zm.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                    }
                    menuItemC0291jg.d.invoke(zm, Boolean.TRUE);
                } catch (Exception e2) {
                    Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e2);
                }
            }
        }
        String str3 = this.x;
        if (str3 != null) {
            menuItem.setActionView((View) a(str3, Ym.e, ym.a));
            z = true;
        }
        int i2 = this.w;
        if (i2 > 0) {
            if (z) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            } else {
                menuItem.setActionView(i2);
            }
        }
        ActionProviderVisibilityListenerC0208gg actionProviderVisibilityListenerC0208gg = this.z;
        if (actionProviderVisibilityListenerC0208gg != null) {
            if (menuItem instanceof Zm) {
                ((Zm) menuItem).b(actionProviderVisibilityListenerC0208gg);
            } else {
                Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
            }
        }
        CharSequence charSequence = this.A;
        boolean z2 = menuItem instanceof Zm;
        if (z2) {
            ((Zm) menuItem).setContentDescription(charSequence);
        } else {
            AbstractC0125dg.h(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.B;
        if (z2) {
            ((Zm) menuItem).setTooltipText(charSequence2);
        } else {
            AbstractC0125dg.m(menuItem, charSequence2);
        }
        char c = this.n;
        int i3 = this.o;
        if (z2) {
            ((Zm) menuItem).setAlphabeticShortcut(c, i3);
        } else {
            AbstractC0125dg.g(menuItem, c, i3);
        }
        char c2 = this.p;
        int i4 = this.q;
        if (z2) {
            ((Zm) menuItem).setNumericShortcut(c2, i4);
        } else {
            AbstractC0125dg.k(menuItem, c2, i4);
        }
        PorterDuff.Mode mode = this.D;
        if (mode != null) {
            if (z2) {
                ((Zm) menuItem).setIconTintMode(mode);
            } else {
                AbstractC0125dg.j(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.C;
        if (colorStateList != null) {
            if (z2) {
                ((Zm) menuItem).setIconTintList(colorStateList);
            } else {
                AbstractC0125dg.i(menuItem, colorStateList);
            }
        }
    }
}
