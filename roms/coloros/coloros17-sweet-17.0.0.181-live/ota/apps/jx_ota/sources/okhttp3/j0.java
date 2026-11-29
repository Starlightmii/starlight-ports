package okhttp3;

/* JADX INFO: loaded from: classes2.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f0 f12192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Protocol f12193b;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public u f12194e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public m0 f12196g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public k0 f12197h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public k0 f12198i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public k0 f12199j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f12200k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f12201l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public g4.p f12202m;
    public int c = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public sc.c f12195f = new sc.c();

    public static void b(String str, k0 k0Var) {
        if (k0Var != null) {
            if (k0Var.f12211g != null) {
                throw new IllegalArgumentException(str.concat(".body != null").toString());
            }
            if (k0Var.f12212h != null) {
                throw new IllegalArgumentException(str.concat(".networkResponse != null").toString());
            }
            if (k0Var.f12213i != null) {
                throw new IllegalArgumentException(str.concat(".cacheResponse != null").toString());
            }
            if (k0Var.f12214j != null) {
                throw new IllegalArgumentException(str.concat(".priorResponse != null").toString());
            }
        }
    }

    public final k0 a() {
        int i9 = this.c;
        if (i9 < 0) {
            throw new IllegalStateException(("code < 0: " + this.c).toString());
        }
        f0 f0Var = this.f12192a;
        if (f0Var == null) {
            throw new IllegalStateException("request == null");
        }
        Protocol protocol = this.f12193b;
        if (protocol == null) {
            throw new IllegalStateException("protocol == null");
        }
        String str = this.d;
        if (str != null) {
            return new k0(f0Var, protocol, str, i9, this.f12194e, this.f12195f.e(), this.f12196g, this.f12197h, this.f12198i, this.f12199j, this.f12200k, this.f12201l, this.f12202m);
        }
        throw new IllegalStateException("message == null");
    }
}
