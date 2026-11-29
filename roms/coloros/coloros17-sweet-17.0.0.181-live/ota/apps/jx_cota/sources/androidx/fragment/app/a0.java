package androidx.fragment.app;

import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends d0 implements y.f, y.g, w.j, w.k, androidx.lifecycle.a1, androidx.activity.r, androidx.activity.result.h, z0.f, s0, i0.i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f1481e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        this.f1481e = fragmentActivity;
    }

    @Override // androidx.fragment.app.s0
    public final void a(Fragment fragment) {
    }

    @Override // i0.i
    public final void addMenuProvider(i0.o oVar) {
        this.f1481e.addMenuProvider(oVar);
    }

    @Override // androidx.fragment.app.c0
    public final View b(int i7) {
        return this.f1481e.findViewById(i7);
    }

    @Override // androidx.fragment.app.c0
    public final boolean c() {
        Window window = this.f1481e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // y.g
    public final void f(g0 g0Var) {
        this.f1481e.f(g0Var);
    }

    @Override // w.k
    public final void g(g0 g0Var) {
        this.f1481e.g(g0Var);
    }

    @Override // androidx.lifecycle.u
    public final androidx.lifecycle.o getLifecycle() {
        return this.f1481e.f1447t;
    }

    @Override // androidx.activity.r
    public final androidx.activity.q getOnBackPressedDispatcher() {
        return this.f1481e.f208g;
    }

    @Override // z0.f
    public final z0.d getSavedStateRegistry() {
        return this.f1481e.f206e.f10888b;
    }

    @Override // androidx.lifecycle.a1
    public final androidx.lifecycle.z0 getViewModelStore() {
        return this.f1481e.getViewModelStore();
    }

    @Override // y.f
    public final void h(h0.a aVar) {
        this.f1481e.h(aVar);
    }

    @Override // y.f
    public final void i(g0 g0Var) {
        this.f1481e.i(g0Var);
    }

    @Override // androidx.activity.result.h
    public final androidx.activity.result.g j() {
        return this.f1481e.j;
    }

    @Override // y.g
    public final void k(g0 g0Var) {
        this.f1481e.k(g0Var);
    }

    @Override // w.k
    public final void l(g0 g0Var) {
        this.f1481e.l(g0Var);
    }

    @Override // w.j
    public final void m(g0 g0Var) {
        this.f1481e.m(g0Var);
    }

    @Override // w.j
    public final void n(g0 g0Var) {
        this.f1481e.n(g0Var);
    }

    @Override // i0.i
    public final void removeMenuProvider(i0.o oVar) {
        this.f1481e.removeMenuProvider(oVar);
    }
}
