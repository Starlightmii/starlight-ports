package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class SavedStateHandleController implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o0 f1673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1674c;

    public SavedStateHandleController(String str, o0 o0Var) {
        this.f1672a = str;
        this.f1673b = o0Var;
    }

    @Override // androidx.lifecycle.s
    public final void a(u uVar, m mVar) {
        if (mVar == m.ON_DESTROY) {
            this.f1674c = false;
            uVar.getLifecycle().b(this);
        }
    }

    public final void b(o oVar, z0.d dVar) {
        ka.i.e(dVar, "registry");
        ka.i.e(oVar, "lifecycle");
        if (this.f1674c) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.f1674c = true;
        oVar.a(this);
        dVar.c(this.f1672a, this.f1673b.f1726e);
    }
}
