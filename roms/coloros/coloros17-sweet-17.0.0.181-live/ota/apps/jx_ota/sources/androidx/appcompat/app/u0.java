package androidx.appcompat.app;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class u0 extends g.a implements MenuBuilder.Callback {
    public final Context c;
    public final MenuBuilder d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public aa.g f517e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WeakReference f518f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v0 f519g;

    public u0(v0 v0Var, Context context, aa.g gVar) {
        this.f519g = v0Var;
        this.c = context;
        this.f517e = gVar;
        MenuBuilder defaultShowAsAction = new MenuBuilder(context).setDefaultShowAsAction(1);
        this.d = defaultShowAsAction;
        defaultShowAsAction.setCallback(this);
    }

    @Override // g.a
    public final void a() {
        v0 v0Var = this.f519g;
        if (v0Var.f530v != this) {
            return;
        }
        boolean z10 = v0Var.C;
        boolean z11 = v0Var.D;
        if (z10 || z11) {
            v0Var.f531w = this;
            v0Var.x = this.f517e;
        } else {
            this.f517e.l(this);
        }
        this.f517e = null;
        v0Var.q0(false);
        ActionBarContextView actionBarContextView = v0Var.f527s;
        if (actionBarContextView.f559p == null) {
            actionBarContextView.e();
        }
        v0Var.f524p.setHideOnContentScrollEnabled(v0Var.I);
        v0Var.f530v = null;
    }

    @Override // g.a
    public final View b() {
        WeakReference weakReference = this.f518f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // g.a
    public final MenuBuilder c() {
        return this.d;
    }

    @Override // g.a
    public final MenuInflater d() {
        return new g.i(this.c);
    }

    @Override // g.a
    public final CharSequence e() {
        return this.f519g.f527s.getSubtitle();
    }

    @Override // g.a
    public final CharSequence f() {
        return this.f519g.f527s.getTitle();
    }

    @Override // g.a
    public final void g() {
        if (this.f519g.f530v != this) {
            return;
        }
        MenuBuilder menuBuilder = this.d;
        menuBuilder.stopDispatchingItemsChanged();
        try {
            this.f517e.o(this, menuBuilder);
        } finally {
            menuBuilder.startDispatchingItemsChanged();
        }
    }

    @Override // g.a
    public final boolean h() {
        return this.f519g.f527s.f566y;
    }

    @Override // g.a
    public final void i(View view) {
        this.f519g.f527s.setCustomView(view);
        this.f518f = new WeakReference(view);
    }

    @Override // g.a
    public final void j(int i9) {
        k(this.f519g.f522n.getResources().getString(i9));
    }

    @Override // g.a
    public final void k(CharSequence charSequence) {
        this.f519g.f527s.setSubtitle(charSequence);
    }

    @Override // g.a
    public final void l(int i9) {
        m(this.f519g.f522n.getResources().getString(i9));
    }

    @Override // g.a
    public final void m(CharSequence charSequence) {
        this.f519g.f527s.setTitle(charSequence);
    }

    @Override // g.a
    public final void n(boolean z10) {
        this.f8972b = z10;
        this.f519g.f527s.setTitleOptional(z10);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    public final boolean onMenuItemSelected(MenuBuilder menuBuilder, MenuItem menuItem) {
        aa.g gVar = this.f517e;
        if (gVar != null) {
            return ((cb.a) gVar.f195b).f(this, menuItem);
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    public final void onMenuModeChange(MenuBuilder menuBuilder) {
        if (this.f517e == null) {
            return;
        }
        g();
        androidx.appcompat.widget.o oVar = this.f519g.f527s.d;
        if (oVar != null) {
            oVar.m();
        }
    }
}
