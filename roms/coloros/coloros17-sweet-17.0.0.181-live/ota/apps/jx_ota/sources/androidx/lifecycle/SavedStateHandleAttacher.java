package androidx.lifecycle;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/lifecycle/SavedStateHandleAttacher;", "Landroidx/lifecycle/w;", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SavedStateHandleAttacher implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t0 f1809a;

    public SavedStateHandleAttacher(t0 t0Var) {
        this.f1809a = t0Var;
    }

    @Override // androidx.lifecycle.w
    public final void onStateChanged(y yVar, Lifecycle$Event lifecycle$Event) {
        if (lifecycle$Event != Lifecycle$Event.ON_CREATE) {
            throw new IllegalStateException(("Next event must be ON_CREATE, it was " + lifecycle$Event).toString());
        }
        yVar.getLifecycle().b(this);
        t0 t0Var = this.f1809a;
        if (t0Var.f1854b) {
            return;
        }
        t0Var.c = t0Var.f1853a.c("androidx.lifecycle.internal.SavedStateHandlesProvider");
        t0Var.f1854b = true;
    }
}
