package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class SavedStateHandleAttacher implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r0 f1671a;

    public SavedStateHandleAttacher(r0 r0Var) {
        this.f1671a = r0Var;
    }

    @Override // androidx.lifecycle.s
    public final void a(u uVar, m mVar) {
        if (mVar == m.ON_CREATE) {
            uVar.getLifecycle().b(this);
            this.f1671a.b();
        } else {
            throw new IllegalStateException(("Next event must be ON_CREATE, it was " + mVar).toString());
        }
    }
}
