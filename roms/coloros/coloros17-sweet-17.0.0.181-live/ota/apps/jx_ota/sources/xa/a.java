package xa;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f13600b;

    public /* synthetic */ a(c cVar, int i9) {
        this.f13599a = i9;
        this.f13600b = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13599a) {
            case 0:
                this.f13600b.b();
                return;
            default:
                c cVar = this.f13600b;
                synchronized (cVar) {
                    cVar.f13610i = false;
                    break;
                }
                if (cVar.f13608g.get()) {
                    return;
                }
                cVar.b();
                return;
        }
    }
}
