package okhttp3;

import java.io.Closeable;

/* JADX INFO: loaded from: classes2.dex */
public final class k0 implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f0 f12207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Protocol f12208b;
    public final String c;
    private final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u f12209e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final v f12210f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m0 f12211g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k0 f12212h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k0 f12213i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final k0 f12214j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final long f12215p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final long f12216r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final g4.p f12217s;

    public k0(f0 request, Protocol protocol, String message, int i9, u uVar, v vVar, m0 m0Var, k0 k0Var, k0 k0Var2, k0 k0Var3, long j2, long j3, g4.p pVar) {
        kotlin.jvm.internal.j.g(request, "request");
        kotlin.jvm.internal.j.g(protocol, "protocol");
        kotlin.jvm.internal.j.g(message, "message");
        this.f12207a = request;
        this.f12208b = protocol;
        this.c = message;
        this.d = i9;
        this.f12209e = uVar;
        this.f12210f = vVar;
        this.f12211g = m0Var;
        this.f12212h = k0Var;
        this.f12213i = k0Var2;
        this.f12214j = k0Var3;
        this.f12215p = j2;
        this.f12216r = j3;
        this.f12217s = pVar;
    }

    public static String c(String name, k0 k0Var) {
        k0Var.getClass();
        kotlin.jvm.internal.j.g(name, "name");
        String strA = k0Var.f12210f.a(name);
        if (strA == null) {
            return null;
        }
        return strA;
    }

    public final m0 a() {
        return this.f12211g;
    }

    public final int b() {
        return this.d;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        m0 m0Var = this.f12211g;
        if (m0Var == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        m0Var.close();
    }

    public final boolean d() {
        int i9 = this.d;
        return 200 <= i9 && i9 < 300;
    }

    public final j0 e() {
        j0 j0Var = new j0();
        j0Var.c = -1;
        j0Var.f12192a = this.f12207a;
        j0Var.f12193b = this.f12208b;
        j0Var.c = b();
        j0Var.d = this.c;
        j0Var.f12194e = this.f12209e;
        j0Var.f12195f = this.f12210f.i();
        j0Var.f12196g = this.f12211g;
        j0Var.f12197h = this.f12212h;
        j0Var.f12198i = this.f12213i;
        j0Var.f12199j = this.f12214j;
        j0Var.f12200k = this.f12215p;
        j0Var.f12201l = this.f12216r;
        j0Var.f12202m = this.f12217s;
        return j0Var;
    }

    public final String toString() {
        return "Response{protocol=" + this.f12208b + ", code=" + this.d + ", message=" + this.c + ", url=" + this.f12207a.d() + '}';
    }
}
