package e0;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f5532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5533c;

    public final void a(d dVar) {
        synchronized (this) {
            while (this.f5533c) {
                try {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f5532b == dVar) {
                return;
            }
            this.f5532b = dVar;
            if (this.f5531a) {
                dVar.onCancel();
            }
        }
    }
}
