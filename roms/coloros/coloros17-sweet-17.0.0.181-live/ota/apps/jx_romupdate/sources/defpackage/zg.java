package defpackage;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.b;
import androidx.appcompat.widget.j;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class zg extends b1 implements z9 {
    public Context c;
    public ba d;
    public n2 e;
    public WeakReference f;
    public /* synthetic */ ah g;

    @Override // defpackage.b1
    public final void a() {
        ah ahVar = this.g;
        if (ahVar.i != this) {
            return;
        }
        if (ahVar.p) {
            ahVar.j = this;
            ahVar.k = this.e;
        } else {
            this.e.c(this);
        }
        this.e = null;
        ahVar.a(false);
        ActionBarContextView actionBarContextView = ahVar.f;
        if (actionBarContextView.k == null) {
            actionBarContextView.removeAllViews();
            actionBarContextView.l = null;
            actionBarContextView.c = null;
        }
        ((j) ahVar.e).a.sendAccessibilityEvent(32);
        ahVar.c.l(ahVar.u);
        ahVar.i = null;
    }

    @Override // defpackage.z9
    public final boolean b(ba baVar, MenuItem menuItem) {
        n2 n2Var = this.e;
        if (n2Var != null) {
            return ((je) n2Var.a).b(this, menuItem);
        }
        return false;
    }

    @Override // defpackage.z9
    public final void c(ba baVar) {
        if (this.e == null) {
            return;
        }
        i();
        b bVar = this.g.f.d;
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
        return this.d;
    }

    @Override // defpackage.b1
    public final MenuInflater f() {
        return new oe(this.c);
    }

    @Override // defpackage.b1
    public final CharSequence g() {
        return this.g.f.j;
    }

    @Override // defpackage.b1
    public final CharSequence h() {
        return this.g.f.i;
    }

    @Override // defpackage.b1
    public final void i() {
        ba baVar = this.d;
        if (this.g.i != this) {
            return;
        }
        baVar.w();
        try {
            this.e.d(this, baVar);
        } finally {
            baVar.v();
        }
    }

    @Override // defpackage.b1
    public final boolean j() {
        return this.g.f.r;
    }

    @Override // defpackage.b1
    public final void k(View view) {
        this.g.f.h(view);
        this.f = new WeakReference(view);
    }

    @Override // defpackage.b1
    public final void l(int i) {
        m(this.g.a.getResources().getString(i));
    }

    @Override // defpackage.b1
    public final void m(CharSequence charSequence) {
        ActionBarContextView actionBarContextView = this.g.f;
        actionBarContextView.j = charSequence;
        actionBarContextView.g();
    }

    @Override // defpackage.b1
    public final void n(int i) {
        o(this.g.a.getResources().getString(i));
    }

    @Override // defpackage.b1
    public final void o(CharSequence charSequence) {
        ActionBarContextView actionBarContextView = this.g.f;
        actionBarContextView.i = charSequence;
        actionBarContextView.g();
    }

    @Override // defpackage.b1
    public final void p(boolean z) {
        this.b = z;
        ActionBarContextView actionBarContextView = this.g.f;
        if (z != actionBarContextView.r) {
            actionBarContextView.requestLayout();
        }
        actionBarContextView.r = z;
    }
}
