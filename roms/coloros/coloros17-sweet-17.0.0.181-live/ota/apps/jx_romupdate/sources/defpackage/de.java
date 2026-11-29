package defpackage;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.b;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class de extends b1 implements z9 {
    public Context c;
    public ActionBarContextView d;
    public n2 e;
    public WeakReference f;
    public boolean g;
    public ba h;

    @Override // defpackage.b1
    public final void a() {
        if (this.g) {
            return;
        }
        this.g = true;
        this.d.sendAccessibilityEvent(32);
        this.e.c(this);
    }

    @Override // defpackage.z9
    public final boolean b(ba baVar, MenuItem menuItem) {
        return ((je) this.e.a).b(this, menuItem);
    }

    @Override // defpackage.z9
    public final void c(ba baVar) {
        i();
        b bVar = this.d.d;
        if (bVar != null) {
            bVar.l();
        }
    }

    @Override // defpackage.b1
    public final View d() {
        WeakReference weakReference = this.f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // defpackage.b1
    public final ba e() {
        return this.h;
    }

    @Override // defpackage.b1
    public final MenuInflater f() {
        return new oe(this.d.getContext());
    }

    @Override // defpackage.b1
    public final CharSequence g() {
        return this.d.j;
    }

    @Override // defpackage.b1
    public final CharSequence h() {
        return this.d.i;
    }

    @Override // defpackage.b1
    public final void i() {
        this.e.d(this, this.h);
    }

    @Override // defpackage.b1
    public final boolean j() {
        return this.d.r;
    }

    @Override // defpackage.b1
    public final void k(View view) {
        this.d.h(view);
        this.f = view != null ? new WeakReference(view) : null;
    }

    @Override // defpackage.b1
    public final void l(int i) {
        m(this.c.getString(i));
    }

    @Override // defpackage.b1
    public final void m(CharSequence charSequence) {
        ActionBarContextView actionBarContextView = this.d;
        actionBarContextView.j = charSequence;
        actionBarContextView.g();
    }

    @Override // defpackage.b1
    public final void n(int i) {
        o(this.c.getString(i));
    }

    @Override // defpackage.b1
    public final void o(CharSequence charSequence) {
        ActionBarContextView actionBarContextView = this.d;
        actionBarContextView.i = charSequence;
        actionBarContextView.g();
    }

    @Override // defpackage.b1
    public final void p(boolean z) {
        this.b = z;
        ActionBarContextView actionBarContextView = this.d;
        if (z != actionBarContextView.r) {
            actionBarContextView.requestLayout();
        }
        actionBarContextView.r = z;
    }
}
