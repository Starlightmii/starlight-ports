package androidx.transition;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class d extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2158a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f2159b;

    public d(ViewGroup viewGroup) {
        this.f2159b = viewGroup;
    }

    @Override // androidx.transition.v, androidx.transition.t
    public final void a() {
        this.f2159b.suppressLayout(false);
    }

    @Override // androidx.transition.v, androidx.transition.t
    public final void c() {
        this.f2159b.suppressLayout(true);
    }

    @Override // androidx.transition.v, androidx.transition.t
    public final void d() {
        this.f2159b.suppressLayout(false);
        this.f2158a = true;
    }

    @Override // androidx.transition.t
    public final void e(u uVar) {
        if (!this.f2158a) {
            this.f2159b.suppressLayout(false);
        }
        uVar.removeListener(this);
    }
}
