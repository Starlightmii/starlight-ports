package androidx.core.os;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f1369b;
    public boolean c;

    public final void a(a aVar) {
        synchronized (this) {
            while (this.c) {
                try {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f1369b == aVar) {
                return;
            }
            this.f1369b = aVar;
            if (this.f1368a) {
                aVar.a();
            }
        }
    }
}
