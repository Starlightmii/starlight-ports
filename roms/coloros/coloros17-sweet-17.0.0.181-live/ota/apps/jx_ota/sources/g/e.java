package g;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.o;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class e extends a implements MenuBuilder.Callback {
    public Context c;
    public ActionBarContextView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public aa.g f8977e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WeakReference f8978f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8979g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public MenuBuilder f8980h;

    @Override // g.a
    public final void a() {
        if (this.f8979g) {
            return;
        }
        this.f8979g = true;
        this.f8977e.l(this);
    }

    @Override // g.a
    public final View b() {
        WeakReference weakReference = this.f8978f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // g.a
    public final MenuBuilder c() {
        return this.f8980h;
    }

    @Override // g.a
    public final MenuInflater d() {
        return new i(this.d.getContext());
    }

    @Override // g.a
    public final CharSequence e() {
        return this.d.getSubtitle();
    }

    @Override // g.a
    public final CharSequence f() {
        return this.d.getTitle();
    }

    @Override // g.a
    public final void g() {
        this.f8977e.o(this, this.f8980h);
    }

    @Override // g.a
    public final boolean h() {
        return this.d.f566y;
    }

    @Override // g.a
    public final void i(View view) {
        this.d.setCustomView(view);
        this.f8978f = view != null ? new WeakReference(view) : null;
    }

    @Override // g.a
    public final void j(int i9) {
        k(this.c.getString(i9));
    }

    @Override // g.a
    public final void k(CharSequence charSequence) {
        this.d.setSubtitle(charSequence);
    }

    @Override // g.a
    public final void l(int i9) {
        m(this.c.getString(i9));
    }

    @Override // g.a
    public final void m(CharSequence charSequence) {
        this.d.setTitle(charSequence);
    }

    @Override // g.a
    public final void n(boolean z10) {
        this.f8972b = z10;
        this.d.setTitleOptional(z10);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    public final boolean onMenuItemSelected(MenuBuilder menuBuilder, MenuItem menuItem) {
        return ((cb.a) this.f8977e.f195b).f(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    public final void onMenuModeChange(MenuBuilder menuBuilder) {
        g();
        o oVar = this.d.d;
        if (oVar != null) {
            oVar.m();
        }
    }
}
