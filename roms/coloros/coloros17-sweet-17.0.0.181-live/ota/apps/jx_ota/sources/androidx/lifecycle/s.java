package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f1851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lifecycle$State f1852b;
    public final h c;
    public final androidx.core.view.l d;

    public s(r lifecycle, Lifecycle$State minState, h dispatchQueue, kotlinx.coroutines.w0 w0Var) {
        kotlin.jvm.internal.j.g(lifecycle, "lifecycle");
        kotlin.jvm.internal.j.g(minState, "minState");
        kotlin.jvm.internal.j.g(dispatchQueue, "dispatchQueue");
        this.f1851a = lifecycle;
        this.f1852b = minState;
        this.c = dispatchQueue;
        androidx.core.view.l lVar = new androidx.core.view.l(1, this, w0Var);
        this.d = lVar;
        if (((b0) lifecycle).c != Lifecycle$State.DESTROYED) {
            lifecycle.a(lVar);
        } else {
            w0Var.b(null);
            a();
        }
    }

    public final void a() {
        this.f1851a.b(this.d);
        h hVar = this.c;
        hVar.f1834b = true;
        hVar.a();
    }
}
