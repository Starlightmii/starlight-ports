package androidx.transition;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class d extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2293a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f2294b;

    public d(ViewGroup viewGroup) {
        this.f2294b = viewGroup;
    }

    @Override // androidx.transition.q, androidx.transition.o
    public final void b() {
        this.f2294b.suppressLayout(false);
    }

    @Override // androidx.transition.q, androidx.transition.o
    public final void c() {
        this.f2294b.suppressLayout(true);
    }

    @Override // androidx.transition.q, androidx.transition.o
    public final void d() {
        this.f2294b.suppressLayout(false);
        this.f2293a = true;
    }

    @Override // androidx.transition.o
    public final void e(p pVar) {
        if (!this.f2293a) {
            this.f2294b.suppressLayout(false);
        }
        pVar.removeListener(this);
    }
}
