package androidx.appcompat.app;

import android.content.Context;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.y3;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class q0 extends o9.e {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final y3 f498n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final x f499o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ra.a f500p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f501q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f502r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f503s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ArrayList f504t = new ArrayList();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final a2.k f505u = new a2.k(this, 5);

    public q0(Toolbar toolbar, CharSequence charSequence, x xVar) {
        nd.b bVar = new nd.b(this);
        toolbar.getClass();
        y3 y3Var = new y3(toolbar, false);
        this.f498n = y3Var;
        xVar.getClass();
        this.f499o = xVar;
        y3Var.f907k = xVar;
        toolbar.setOnMenuItemClickListener(bVar);
        if (!y3Var.f903g) {
            y3Var.f904h = charSequence;
            if ((y3Var.f900b & 8) != 0) {
                Toolbar toolbar2 = y3Var.f899a;
                toolbar2.setTitle(charSequence);
                if (y3Var.f903g) {
                    androidx.core.view.t0.k(toolbar2.getRootView(), charSequence);
                }
            }
        }
        this.f500p = new ra.a(this);
    }

    @Override // o9.e
    public final void G() {
    }

    @Override // o9.e
    public final void H() {
        this.f498n.f899a.removeCallbacks(this.f505u);
    }

    @Override // o9.e
    public final boolean I(int i9, KeyEvent keyEvent) {
        Menu menuQ0 = q0();
        if (menuQ0 == null) {
            return false;
        }
        menuQ0.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuQ0.performShortcut(i9, keyEvent, 0);
    }

    @Override // o9.e
    public final boolean J(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            K();
        }
        return true;
    }

    @Override // o9.e
    public final boolean K() {
        return this.f498n.f899a.showOverflowMenu();
    }

    @Override // o9.e
    public final void b0(boolean z10) {
    }

    @Override // o9.e
    public final void c0(boolean z10) {
        y3 y3Var = this.f498n;
        y3Var.a(y3Var.f900b & (-5));
    }

    @Override // o9.e
    public final void d0() {
        y3 y3Var = this.f498n;
        y3Var.a(y3Var.f900b & (-9));
    }

    @Override // o9.e
    public final void f0(boolean z10) {
    }

    @Override // o9.e
    public final void g0(String str) {
        y3 y3Var = this.f498n;
        y3Var.f903g = true;
        y3Var.f904h = str;
        if ((y3Var.f900b & 8) != 0) {
            Toolbar toolbar = y3Var.f899a;
            toolbar.setTitle(str);
            if (y3Var.f903g) {
                androidx.core.view.t0.k(toolbar.getRootView(), str);
            }
        }
    }

    @Override // o9.e
    public final void h0(CharSequence charSequence) {
        y3 y3Var = this.f498n;
        if (y3Var.f903g) {
            return;
        }
        y3Var.f904h = charSequence;
        if ((y3Var.f900b & 8) != 0) {
            Toolbar toolbar = y3Var.f899a;
            toolbar.setTitle(charSequence);
            if (y3Var.f903g) {
                androidx.core.view.t0.k(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // o9.e
    public final void i0() {
        this.f498n.f899a.setVisibility(0);
    }

    @Override // o9.e
    public final boolean j() {
        return this.f498n.f899a.hideOverflowMenu();
    }

    @Override // o9.e
    public final boolean k() {
        y3 y3Var = this.f498n;
        if (!y3Var.f899a.hasExpandedActionView()) {
            return false;
        }
        y3Var.f899a.collapseActionView();
        return true;
    }

    @Override // o9.e
    public final void l(boolean z10) {
        if (z10 == this.f503s) {
            return;
        }
        this.f503s = z10;
        ArrayList arrayList = this.f504t;
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    public final Menu q0() {
        boolean z10 = this.f502r;
        y3 y3Var = this.f498n;
        if (!z10) {
            y3Var.f899a.setMenuCallbacks(new o0(this), new p0(this));
            this.f502r = true;
        }
        return y3Var.f899a.getMenu();
    }

    @Override // o9.e
    public final int r() {
        return this.f498n.f900b;
    }

    @Override // o9.e
    public final Context v() {
        return this.f498n.f899a.getContext();
    }

    @Override // o9.e
    public final void x() {
        this.f498n.f899a.setVisibility(8);
    }

    @Override // o9.e
    public final boolean y() {
        y3 y3Var = this.f498n;
        Toolbar toolbar = y3Var.f899a;
        a2.k kVar = this.f505u;
        toolbar.removeCallbacks(kVar);
        Toolbar toolbar2 = y3Var.f899a;
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        androidx.core.view.e0.m(toolbar2, kVar);
        return true;
    }
}
