package g;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuItemWrapperICS;
import i0.n;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes.dex */
public final class h {
    public CharSequence A;
    public CharSequence B;
    public final /* synthetic */ i E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Menu f5805a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5811h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5812i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f5813k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CharSequence f5814l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5815m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public char f5816n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5817o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public char f5818p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f5819q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f5820r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f5821s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f5822t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f5823u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f5824v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f5825w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f5826x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f5827y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public i0.e f5828z;
    public ColorStateList C = null;
    public PorterDuff.Mode D = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5806b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5807c = 0;
    public int d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5808e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5809f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5810g = true;

    public h(i iVar, Menu menu) {
        this.E = iVar;
        this.f5805a = menu;
    }

    public final Object a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.E.f5833c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e10) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e10);
            return null;
        }
    }

    public final void b(MenuItem menuItem) {
        boolean z10 = false;
        menuItem.setChecked(this.f5821s).setVisible(this.f5822t).setEnabled(this.f5823u).setCheckable(this.f5820r >= 1).setTitleCondensed(this.f5814l).setIcon(this.f5815m);
        int i7 = this.f5824v;
        if (i7 >= 0) {
            menuItem.setShowAsAction(i7);
        }
        String str = this.f5827y;
        i iVar = this.E;
        if (str != null) {
            if (iVar.f5833c.isRestricted()) {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
            if (iVar.d == null) {
                iVar.d = i.a(iVar.f5833c);
            }
            Object obj = iVar.d;
            String str2 = this.f5827y;
            g gVar = new g();
            gVar.f5803a = obj;
            Class<?> cls = obj.getClass();
            try {
                gVar.f5804b = cls.getMethod(str2, g.f5802c);
                menuItem.setOnMenuItemClickListener(gVar);
            } catch (Exception e10) {
                StringBuilder sbT = a0.c.t("Couldn't resolve menu item onClick handler ", str2, " in class ");
                sbT.append(cls.getName());
                InflateException inflateException = new InflateException(sbT.toString());
                inflateException.initCause(e10);
                throw inflateException;
            }
        }
        if (this.f5820r >= 2) {
            if (menuItem instanceof MenuItemImpl) {
                ((MenuItemImpl) menuItem).setExclusiveCheckable(true);
            } else if (menuItem instanceof MenuItemWrapperICS) {
                ((MenuItemWrapperICS) menuItem).setExclusiveCheckable(true);
            }
        }
        String str3 = this.f5826x;
        if (str3 != null) {
            menuItem.setActionView((View) a(str3, i.f5829e, iVar.f5831a));
            z10 = true;
        }
        int i10 = this.f5825w;
        if (i10 > 0) {
            if (z10) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            } else {
                menuItem.setActionView(i10);
            }
        }
        i0.e eVar = this.f5828z;
        if (eVar != null) {
            if (menuItem instanceof c0.b) {
                ((c0.b) menuItem).setSupportActionProvider(eVar);
            } else {
                Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
            }
        }
        CharSequence charSequence = this.A;
        boolean z11 = menuItem instanceof c0.b;
        if (z11) {
            ((c0.b) menuItem).setContentDescription(charSequence);
        } else {
            n.h(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.B;
        if (z11) {
            ((c0.b) menuItem).setTooltipText(charSequence2);
        } else {
            n.m(menuItem, charSequence2);
        }
        char c5 = this.f5816n;
        int i11 = this.f5817o;
        if (z11) {
            ((c0.b) menuItem).setAlphabeticShortcut(c5, i11);
        } else {
            n.g(menuItem, c5, i11);
        }
        char c10 = this.f5818p;
        int i12 = this.f5819q;
        if (z11) {
            ((c0.b) menuItem).setNumericShortcut(c10, i12);
        } else {
            n.k(menuItem, c10, i12);
        }
        PorterDuff.Mode mode = this.D;
        if (mode != null) {
            if (z11) {
                ((c0.b) menuItem).setIconTintMode(mode);
            } else {
                n.j(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.C;
        if (colorStateList != null) {
            if (z11) {
                ((c0.b) menuItem).setIconTintList(colorStateList);
            } else {
                n.i(menuItem, colorStateList);
            }
        }
    }
}
