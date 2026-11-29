package retrofit2;

import java.io.IOException;
import okhttp3.MediaType;
import okio.BufferedSource;
import okio.Okio;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends okhttp3.m0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final okhttp3.m0 f12894b;
    public final BufferedSource c;
    public IOException d;

    public q(okhttp3.m0 m0Var) {
        this.f12894b = m0Var;
        this.c = Okio.buffer(new p(this, m0Var.d()));
    }

    @Override // okhttp3.m0
    public final long a() {
        return this.f12894b.a();
    }

    @Override // okhttp3.m0
    public final MediaType b() {
        return this.f12894b.b();
    }

    @Override // okhttp3.m0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f12894b.close();
    }

    @Override // okhttp3.m0
    public final BufferedSource d() {
        return this.c;
    }
}
