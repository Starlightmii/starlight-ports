package androidx.fragment.app;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1671b;

    public /* synthetic */ g(Object obj, int i9) {
        this.f1670a = i9;
        this.f1671b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1670a) {
            case 0:
                h hVar = (h) this.f1671b;
                hVar.f1673a.endViewTransition(hVar.f1674b);
                hVar.c.b();
                break;
            case 1:
                q qVar = (q) this.f1671b;
                qVar.f1724b0.onDismiss(qVar.f1731j0);
                break;
            default:
                ((k0) this.f1671b).u(true);
                break;
        }
    }
}
