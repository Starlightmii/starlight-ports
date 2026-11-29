package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
final class SavedStateHandleController implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1810a;

    @Override // androidx.lifecycle.w
    public final void onStateChanged(y yVar, Lifecycle$Event lifecycle$Event) {
        if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
            this.f1810a = false;
            yVar.getLifecycle().b(this);
        }
    }
}
