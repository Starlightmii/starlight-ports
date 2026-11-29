package androidx.fragment.app;

import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.y0;
import androidx.lifecycle.z0;

/* JADX INFO: loaded from: classes.dex */
public final class s0 implements androidx.lifecycle.o, androidx.p001savedstate.c, z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y0 f1751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.lifecycle.b0 f1752b = null;
    public a5.g c = null;

    public s0(y0 y0Var) {
        this.f1751a = y0Var;
    }

    @Override // androidx.lifecycle.z0
    public final y0 Q() {
        c();
        return this.f1751a;
    }

    public final void a(Lifecycle$Event lifecycle$Event) {
        this.f1752b.e(lifecycle$Event);
    }

    @Override // androidx.p001savedstate.c
    public final androidx.appcompat.widget.b0 b() {
        c();
        return (androidx.appcompat.widget.b0) this.c.d;
    }

    public final void c() {
        if (this.f1752b == null) {
            this.f1752b = new androidx.lifecycle.b0(this);
            this.c = new a5.g(this);
        }
    }

    @Override // androidx.lifecycle.y
    public final androidx.lifecycle.r getLifecycle() {
        c();
        return this.f1752b;
    }
}
