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
import androidx.core.view.p;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes.dex */
public final class h {
    public CharSequence A;
    public CharSequence B;
    public final /* synthetic */ i E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Menu f8985a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f8990h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8991i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f8992j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f8993k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CharSequence f8994l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f8995m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public char f8996n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f8997o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public char f8998p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f8999q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f9000r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f9001s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f9002t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f9003u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f9004v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f9005w;
    public String x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f9006y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public androidx.core.view.f f9007z;
    public ColorStateList C = null;
    public PorterDuff.Mode D = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8986b = 0;
    public int c = 0;
    public int d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8987e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8988f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8989g = true;

    public h(i iVar, Menu menu) {
        this.E = iVar;
        this.f8985a = menu;
    }

    public final Object a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.E.c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e3) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e3);
            return null;
        }
    }

    public final void b(MenuItem menuItem) {
        boolean z10 = false;
        menuItem.setChecked(this.f9001s).setVisible(this.f9002t).setEnabled(this.f9003u).setCheckable(this.f9000r >= 1).setTitleCondensed(this.f8994l).setIcon(this.f8995m);
        int i9 = this.f9004v;
        if (i9 >= 0) {
            menuItem.setShowAsAction(i9);
        }
        String str = this.f9006y;
        i iVar = this.E;
        if (str != null) {
            if (iVar.c.isRestricted()) {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
            if (iVar.d == null) {
                iVar.d = i.a(iVar.c);
            }
            Object obj = iVar.d;
            String str2 = this.f9006y;
            g gVar = new g();
            gVar.f8983a = obj;
            Class<?> cls = obj.getClass();
            try {
                gVar.f8984b = cls.getMethod(str2, g.c);
                menuItem.setOnMenuItemClickListener(gVar);
            } catch (Exception e3) {
                StringBuilder sbV = androidx.view.e.v("Couldn't resolve menu item onClick handler ", str2, " in class ");
                sbV.append(cls.getName());
                InflateException inflateException = new InflateException(sbV.toString());
                inflateException.initCause(e3);
                throw inflateException;
            }
        }
        if (this.f9000r >= 2) {
            if (menuItem instanceof MenuItemImpl) {
                ((MenuItemImpl) menuItem).setExclusiveCheckable(true);
            } else if (menuItem instanceof MenuItemWrapperICS) {
                ((MenuItemWrapperICS) menuItem).setExclusiveCheckable(true);
            }
        }
        String str3 = this.x;
        if (str3 != null) {
            menuItem.setActionView((View) a(str3, i.f9008e, iVar.f9010a));
            z10 = true;
        }
        int i10 = this.f9005w;
        if (i10 > 0) {
            if (z10) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            } else {
                menuItem.setActionView(i10);
            }
        }
        androidx.core.view.f fVar = this.f9007z;
        if (fVar != null) {
            if (menuItem instanceof w.b) {
                ((w.b) menuItem).setSupportActionProvider(fVar);
            } else {
                Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
            }
        }
        CharSequence charSequence = this.A;
        boolean z11 = menuItem instanceof w.b;
        if (z11) {
            ((w.b) menuItem).setContentDescription(charSequence);
        } else {
            p.h(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.B;
        if (z11) {
            ((w.b) menuItem).setTooltipText(charSequence2);
        } else {
            p.m(menuItem, charSequence2);
        }
        char c = this.f8996n;
        int i11 = this.f8997o;
        if (z11) {
            ((w.b) menuItem).setAlphabeticShortcut(c, i11);
        } else {
            p.g(menuItem, c, i11);
        }
        char c4 = this.f8998p;
        int i12 = this.f8999q;
        if (z11) {
            ((w.b) menuItem).setNumericShortcut(c4, i12);
        } else {
            p.k(menuItem, c4, i12);
        }
        PorterDuff.Mode mode = this.D;
        if (mode != null) {
            if (z11) {
                ((w.b) menuItem).setIconTintMode(mode);
            } else {
                p.j(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.C;
        if (colorStateList != null) {
            if (z11) {
                ((w.b) menuItem).setIconTintList(colorStateList);
            } else {
                p.i(menuItem, colorStateList);
            }
        }
    }
}
