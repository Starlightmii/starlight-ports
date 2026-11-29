package gg;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;

/* JADX INFO: loaded from: classes2.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f9324b;
    public long c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f9325e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f9326f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayDeque f9327g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f9328h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final w f9329i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final v f9330j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final x f9331k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final x f9332l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ErrorCode f9333m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public IOException f9334n;

    public y(int i9, q connection, boolean z10, boolean z11, okhttp3.v vVar) {
        kotlin.jvm.internal.j.g(connection, "connection");
        this.f9323a = i9;
        this.f9324b = connection;
        this.f9326f = connection.x.a();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f9327g = arrayDeque;
        this.f9329i = new w(this, connection.f9301w.a(), z11);
        this.f9330j = new v(this, z10);
        this.f9331k = new x(this);
        this.f9332l = new x(this);
        if (vVar == null) {
            if (!g()) {
                throw new IllegalStateException("remotely-initiated streams should have headers");
            }
        } else {
            if (g()) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
            }
            arrayDeque.add(vVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x001b  */
    public final void a() {
        boolean z10;
        boolean zH;
        byte[] bArr = cg.b.f2947a;
        synchronized (this) {
            try {
                w wVar = this.f9329i;
                if (wVar.f9319b || !wVar.f9320e) {
                    z10 = false;
                } else {
                    v vVar = this.f9330j;
                    if (vVar.f9316a || vVar.c) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                zH = h();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            c(ErrorCode.CANCEL, null);
        } else {
            if (zH) {
                return;
            }
            this.f9324b.d(this.f9323a);
        }
    }

    public final void b() throws IOException {
        v vVar = this.f9330j;
        if (vVar.c) {
            throw new IOException("stream closed");
        }
        if (vVar.f9316a) {
            throw new IOException("stream finished");
        }
        if (this.f9333m != null) {
            IOException iOException = this.f9334n;
            if (iOException != null) {
                throw iOException;
            }
            ErrorCode errorCode = this.f9333m;
            kotlin.jvm.internal.j.d(errorCode);
            throw new StreamResetException(errorCode);
        }
    }

    public final void c(ErrorCode rstStatusCode, IOException iOException) {
        kotlin.jvm.internal.j.g(rstStatusCode, "rstStatusCode");
        if (d(rstStatusCode, iOException)) {
            q qVar = this.f9324b;
            qVar.getClass();
            qVar.D.g(this.f9323a, rstStatusCode);
        }
    }

    public final boolean d(ErrorCode errorCode, IOException iOException) {
        byte[] bArr = cg.b.f2947a;
        synchronized (this) {
            if (this.f9333m != null) {
                return false;
            }
            this.f9333m = errorCode;
            this.f9334n = iOException;
            notifyAll();
            if (this.f9329i.f9319b && this.f9330j.f9316a) {
                return false;
            }
            this.f9324b.d(this.f9323a);
            return true;
        }
    }

    public final void e(ErrorCode errorCode) {
        kotlin.jvm.internal.j.g(errorCode, "errorCode");
        if (d(errorCode, null)) {
            this.f9324b.h(this.f9323a, errorCode);
        }
    }

    public final v f() {
        synchronized (this) {
            if (!this.f9328h && !g()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.f9330j;
    }

    public final boolean g() {
        boolean z10 = (this.f9323a & 1) == 1;
        this.f9324b.getClass();
        return true == z10;
    }

    public final synchronized boolean h() {
        if (this.f9333m != null) {
            return false;
        }
        w wVar = this.f9329i;
        if (wVar.f9319b || wVar.f9320e) {
            v vVar = this.f9330j;
            if ((vVar.f9316a || vVar.c) && this.f9328h) {
                return false;
            }
        }
        return true;
    }

    public final void i(okhttp3.v headers, boolean z10) {
        boolean zH;
        kotlin.jvm.internal.j.g(headers, "headers");
        byte[] bArr = cg.b.f2947a;
        synchronized (this) {
            try {
                if (this.f9328h && z10) {
                    this.f9329i.getClass();
                } else {
                    this.f9328h = true;
                    this.f9327g.add(headers);
                }
                if (z10) {
                    this.f9329i.f9319b = true;
                }
                zH = h();
                notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zH) {
            return;
        }
        this.f9324b.d(this.f9323a);
    }

    public final synchronized void j(ErrorCode errorCode) {
        kotlin.jvm.internal.j.g(errorCode, "errorCode");
        if (this.f9333m == null) {
            this.f9333m = errorCode;
            notifyAll();
        }
    }

    public final void k() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }
}
