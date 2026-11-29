package androidx.appcompat.app;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class v0 extends g.b implements MenuBuilder.Callback {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f423c;
    public final MenuBuilder d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public r8.y f424e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WeakReference f425f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w0 f426g;

    public v0(w0 w0Var, Context context, r8.y yVar) {
        this.f426g = w0Var;
        this.f423c = context;
        this.f424e = yVar;
        MenuBuilder defaultShowAsAction = new MenuBuilder(context).setDefaultShowAsAction(1);
        this.d = defaultShowAsAction;
        defaultShowAsAction.setCallback(this);
    }

    @Override // g.b
    public final void a() {
        w0 w0Var = this.f426g;
        if (w0Var.f441i != this) {
            return;
        }
        boolean z10 = w0Var.f447p;
        boolean z11 = w0Var.f448q;
        if (z10 || z11) {
            w0Var.j = this;
            w0Var.f442k = this.f424e;
        } else {
            this.f424e.l(this);
        }
        this.f424e = null;
        w0Var.a(false);
        ActionBarContextView actionBarContextView = w0Var.f438f;
        if (actionBarContextView.f478k == null) {
            actionBarContextView.e();
        }
        w0Var.f436c.setHideOnContentScrollEnabled(w0Var.f453v);
        w0Var.f441i = null;
    }

    @Override // g.b
    public final View b() {
        WeakReference weakReference = this.f425f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // g.b
    public final MenuBuilder c() {
        return this.d;
    }

    @Override // g.b
    public final MenuInflater d() {
        return new g.i(this.f423c);
    }

    @Override // g.b
    public final CharSequence e() {
        return this.f426g.f438f.getSubtitle();
    }

    @Override // g.b
    public final CharSequence f() {
        return this.f426g.f438f.getTitle();
    }

    @Override // g.b
    public final void g() {
        if (this.f426g.f441i != this) {
            return;
        }
        MenuBuilder menuBuilder = this.d;
        menuBuilder.stopDispatchingItemsChanged();
        try {
            this.f424e.m(this, menuBuilder);
        } finally {
            menuBuilder.startDispatchingItemsChanged();
        }
    }

    @Override // g.b
    public final boolean h() {
        return this.f426g.f438f.f486s;
    }

    @Override // g.b
    public final void i(View view) {
        this.f426g.f438f.setCustomView(view);
        this.f425f = new WeakReference(view);
    }

    @Override // g.b
    public final void j(int i7) {
        k(this.f426g.f434a.getResources().getString(i7));
    }

    @Override // g.b
    public final void k(CharSequence charSequence) {
        this.f426g.f438f.setSubtitle(charSequence);
    }

    @Override // g.b
    public final void l(int i7) {
        m(this.f426g.f434a.getResources().getString(i7));
    }

    @Override // g.b
    public final void m(CharSequence charSequence) {
        this.f426g.f438f.setTitle(charSequence);
    }

    @Override // g.b
    public final void n(boolean z10) {
        this.f5789b = z10;
        this.f426g.f438f.setTitleOptional(z10);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    public final boolean onMenuItemSelected(MenuBuilder menuBuilder, MenuItem menuItem) {
        r8.y yVar = this.f424e;
        if (yVar != null) {
            return ((androidx.emoji2.text.t) yVar.f8691b).c(this, menuItem);
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    public final void onMenuModeChange(MenuBuilder menuBuilder) {
        if (this.f424e == null) {
            return;
        }
        g();
        androidx.appcompat.widget.q qVar = this.f426g.f438f.d;
        if (qVar != null) {
            qVar.m();
        }
    }
}
