package g;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.q;
import androidx.emoji2.text.t;
import java.lang.ref.WeakReference;
import r8.y;

/* JADX INFO: loaded from: classes.dex */
public final class e extends b implements MenuBuilder.Callback {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f5795c;
    public ActionBarContextView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public y f5796e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WeakReference f5797f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5798g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public MenuBuilder f5799h;

    @Override // g.b
    public final void a() {
        if (this.f5798g) {
            return;
        }
        this.f5798g = true;
        this.f5796e.l(this);
    }

    @Override // g.b
    public final View b() {
        WeakReference weakReference = this.f5797f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // g.b
    public final MenuBuilder c() {
        return this.f5799h;
    }

    @Override // g.b
    public final MenuInflater d() {
        return new i(this.d.getContext());
    }

    @Override // g.b
    public final CharSequence e() {
        return this.d.getSubtitle();
    }

    @Override // g.b
    public final CharSequence f() {
        return this.d.getTitle();
    }

    @Override // g.b
    public final void g() {
        this.f5796e.m(this, this.f5799h);
    }

    @Override // g.b
    public final boolean h() {
        return this.d.f486s;
    }

    @Override // g.b
    public final void i(View view) {
        this.d.setCustomView(view);
        this.f5797f = view != null ? new WeakReference(view) : null;
    }

    @Override // g.b
    public final void j(int i7) {
        k(this.f5795c.getString(i7));
    }

    @Override // g.b
    public final void k(CharSequence charSequence) {
        this.d.setSubtitle(charSequence);
    }

    @Override // g.b
    public final void l(int i7) {
        m(this.f5795c.getString(i7));
    }

    @Override // g.b
    public final void m(CharSequence charSequence) {
        this.d.setTitle(charSequence);
    }

    @Override // g.b
    public final void n(boolean z10) {
        this.f5789b = z10;
        this.d.setTitleOptional(z10);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    public final boolean onMenuItemSelected(MenuBuilder menuBuilder, MenuItem menuItem) {
        return ((t) this.f5796e.f8691b).c(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    public final void onMenuModeChange(MenuBuilder menuBuilder) {
        g();
        q qVar = this.d.d;
        if (qVar != null) {
            qVar.m();
        }
    }
}
