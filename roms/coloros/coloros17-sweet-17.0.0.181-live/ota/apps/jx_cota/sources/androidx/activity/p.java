package androidx.activity;

/* JADX INFO: loaded from: classes.dex */
public final class p implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f249b;

    public p(q qVar, l lVar) {
        ka.i.e(lVar, "onBackPressedCallback");
        this.f249b = qVar;
        this.f248a = lVar;
    }

    @Override // androidx.activity.a
    public final void cancel() {
        q qVar = this.f249b;
        x9.i iVar = qVar.f251b;
        l lVar = this.f248a;
        iVar.remove(lVar);
        lVar.f241b.remove(this);
        lVar.f242c = null;
        qVar.c();
    }
}
