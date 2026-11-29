package androidx.fragment.app;

/* JADX INFO: loaded from: classes.dex */
public final class s extends x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Fragment f1597a;

    public s(Fragment fragment) {
        this.f1597a = fragment;
    }

    @Override // androidx.fragment.app.x
    public final void a() {
        Fragment fragment = this.f1597a;
        fragment.mSavedStateRegistryController.a();
        androidx.lifecycle.p0.d(fragment);
    }
}
