package h1;

import j1.d;
import j1.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g1.d f9366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9367b = false;
    public q c;

    @Override // j1.d
    public final boolean a() {
        return !this.f9367b;
    }

    @Override // j1.d
    public final void b() {
        f(false);
        this.f9366a = null;
    }

    @Override // j1.d
    public final void c(g1.d dVar) {
        this.c = dVar;
    }

    @Override // j1.d
    public void f(boolean z10) {
        this.f9367b = false;
    }

    @Override // j1.d
    public final void g(g1.d dVar) {
        this.f9366a = dVar;
    }

    @Override // j1.d
    public final void h(int i9, int i10) {
    }
}
