package m2;

import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f7149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public X509Certificate f7150c;
    public X509Certificate d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f7148a = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f7151e = 0;

    public final void a(b bVar) {
        synchronized (this.f7148a) {
            this.f7149b = bVar.f7149b;
            this.f7150c = bVar.f7150c;
            this.d = bVar.d;
            this.f7151e = bVar.f7151e;
        }
    }

    public final boolean b() {
        return this.f7150c == null || this.d == null;
    }

    public final b c() {
        b bVar;
        synchronized (this.f7148a) {
            bVar = new b();
            bVar.f7150c = this.f7150c;
            bVar.d = this.d;
            bVar.f7151e = this.f7151e;
        }
        return bVar;
    }
}
