package androidx.fragment.app;

/* JADX INFO: loaded from: classes.dex */
public final class l0 implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Fragment f1554a;

    public l0(Fragment fragment) {
        this.f1554a = fragment;
    }

    @Override // androidx.fragment.app.s0
    public final void a(Fragment fragment) {
        this.f1554a.onAttachFragment(fragment);
    }
}
