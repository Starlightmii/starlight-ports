package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class LegacySavedStateHandleController$tryToAddRecreator$1 implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f1659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z0.d f1660b;

    public LegacySavedStateHandleController$tryToAddRecreator$1(o oVar, z0.d dVar) {
        this.f1659a = oVar;
        this.f1660b = dVar;
    }

    @Override // androidx.lifecycle.s
    public final void a(u uVar, m mVar) {
        if (mVar == m.ON_START) {
            this.f1659a.b(this);
            this.f1660b.d();
        }
    }
}
