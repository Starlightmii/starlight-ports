package androidx.fragment.app;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class p extends c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f1564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f1565b;

    public p(q qVar, c0 c0Var) {
        this.f1565b = qVar;
        this.f1564a = c0Var;
    }

    @Override // androidx.fragment.app.c0
    public final View b(int i7) {
        c0 c0Var = this.f1564a;
        return c0Var.c() ? c0Var.b(i7) : this.f1565b.onFindViewById(i7);
    }

    @Override // androidx.fragment.app.c0
    public final boolean c() {
        return this.f1564a.c() || this.f1565b.onHasView();
    }
}
