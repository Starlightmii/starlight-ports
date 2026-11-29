package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultLifecycleObserverAdapter implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f1657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f1658b;

    public DefaultLifecycleObserverAdapter(e eVar, s sVar) {
        this.f1657a = eVar;
        this.f1658b = sVar;
    }

    @Override // androidx.lifecycle.s
    public final void a(u uVar, m mVar) {
        int i7 = f.f1691a[mVar.ordinal()];
        e eVar = this.f1657a;
        switch (i7) {
            case 1:
                eVar.onCreate(uVar);
                break;
            case 2:
                eVar.onStart(uVar);
                break;
            case 3:
                eVar.onResume(uVar);
                break;
            case 4:
                eVar.onPause(uVar);
                break;
            case 5:
                eVar.onStop(uVar);
                break;
            case 6:
                eVar.onDestroy(uVar);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        s sVar = this.f1658b;
        if (sVar != null) {
            sVar.a(uVar, mVar);
        }
    }
}
