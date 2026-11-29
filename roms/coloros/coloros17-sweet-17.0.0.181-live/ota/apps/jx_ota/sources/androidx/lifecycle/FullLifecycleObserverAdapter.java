package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
class FullLifecycleObserverAdapter implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f1795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f1796b;

    public FullLifecycleObserverAdapter(g gVar, w wVar) {
        this.f1795a = gVar;
        this.f1796b = wVar;
    }

    @Override // androidx.lifecycle.w
    public final void onStateChanged(y yVar, Lifecycle$Event lifecycle$Event) {
        int i9 = m.f1841a[lifecycle$Event.ordinal()];
        g gVar = this.f1795a;
        switch (i9) {
            case 1:
                gVar.onCreate(yVar);
                break;
            case 2:
                gVar.onStart(yVar);
                break;
            case 3:
                gVar.onResume(yVar);
                break;
            case 4:
                gVar.onPause(yVar);
                break;
            case 5:
                gVar.onStop(yVar);
                break;
            case 6:
                gVar.onDestroy(yVar);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        w wVar = this.f1796b;
        if (wVar != null) {
            wVar.onStateChanged(yVar, lifecycle$Event);
        }
    }
}
