package gg;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Ref$IntRef;
import okhttp3.internal.http2.ErrorCode;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes2.dex */
public final class q implements Closeable {
    public static final c0 G;
    public long A;
    public long B;
    public final Socket C;
    public final z D;
    public final k E;
    public final LinkedHashSet F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f9287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f9288b = new LinkedHashMap();
    public final String c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9289e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f9290f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dg.d f9291g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dg.c f9292h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dg.c f9293i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dg.c f9294j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final b0 f9295p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f9296r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f9297s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f9298t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f9299u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f9300v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final c0 f9301w;
    public c0 x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f9302y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f9303z;

    static {
        c0 c0Var = new c0();
        c0Var.c(7, 65535);
        c0Var.c(5, 16384);
        G = c0Var;
    }

    public q(fg.g gVar) {
        this.f9287a = (h) gVar.f8969g;
        String str = (String) gVar.f8968f;
        if (str == null) {
            kotlin.jvm.internal.j.n("connectionName");
            throw null;
        }
        this.c = str;
        this.f9289e = 3;
        dg.d dVar = (dg.d) gVar.d;
        this.f9291g = dVar;
        dg.c cVarE = dVar.e();
        this.f9292h = cVarE;
        this.f9293i = dVar.e();
        this.f9294j = dVar.e();
        this.f9295p = b0.f9244a;
        c0 c0Var = new c0();
        c0Var.c(7, 16777216);
        this.f9301w = c0Var;
        c0 c0Var2 = G;
        this.x = c0Var2;
        this.B = c0Var2.a();
        Socket socket = (Socket) gVar.f8967e;
        if (socket == null) {
            kotlin.jvm.internal.j.n("socket");
            throw null;
        }
        this.C = socket;
        BufferedSink bufferedSink = gVar.f8966b;
        if (bufferedSink == null) {
            kotlin.jvm.internal.j.n("sink");
            throw null;
        }
        this.D = new z(bufferedSink);
        BufferedSource bufferedSource = gVar.f8965a;
        if (bufferedSource == null) {
            kotlin.jvm.internal.j.n("source");
            throw null;
        }
        this.E = new k(this, new u(bufferedSource));
        this.F = new LinkedHashSet();
        int i9 = gVar.c;
        if (i9 != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(i9);
            cVarE.b(new o(str.concat(" ping"), this, nanos), nanos);
        }
    }

    public final void a(ErrorCode connectionCode, ErrorCode streamCode, IOException iOException) {
        int i9;
        Object[] array;
        kotlin.jvm.internal.j.g(connectionCode, "connectionCode");
        kotlin.jvm.internal.j.g(streamCode, "streamCode");
        byte[] bArr = cg.b.f2947a;
        try {
            e(connectionCode);
        } catch (IOException unused) {
        }
        synchronized (this) {
            if (this.f9288b.isEmpty()) {
                array = null;
            } else {
                array = this.f9288b.values().toArray(new y[0]);
                this.f9288b.clear();
            }
        }
        y[] yVarArr = (y[]) array;
        if (yVarArr != null) {
            for (y yVar : yVarArr) {
                try {
                    yVar.c(streamCode, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.D.close();
        } catch (IOException unused3) {
        }
        try {
            this.C.close();
        } catch (IOException unused4) {
        }
        this.f9292h.d();
        this.f9293i.d();
        this.f9294j.d();
    }

    public final void b(IOException iOException) {
        ErrorCode errorCode = ErrorCode.PROTOCOL_ERROR;
        a(errorCode, errorCode, iOException);
    }

    public final synchronized y c(int i9) {
        return (y) this.f9288b.get(Integer.valueOf(i9));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        a(ErrorCode.NO_ERROR, ErrorCode.CANCEL, null);
    }

    public final synchronized y d(int i9) {
        y yVar;
        yVar = (y) this.f9288b.remove(Integer.valueOf(i9));
        notifyAll();
        return yVar;
    }

    public final void e(ErrorCode statusCode) {
        kotlin.jvm.internal.j.g(statusCode, "statusCode");
        synchronized (this.D) {
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            synchronized (this) {
                if (this.f9290f) {
                    return;
                }
                this.f9290f = true;
                int i9 = this.d;
                ref$IntRef.element = i9;
                this.D.d(i9, statusCode, cg.b.f2947a);
            }
        }
    }

    public final synchronized void f(long j2) {
        long j3 = this.f9302y + j2;
        this.f9302y = j3;
        long j4 = j3 - this.f9303z;
        if (j4 >= this.f9301w.a() / 2) {
            i(0, j4);
            this.f9303z += j4;
        }
    }

    public final void g(int i9, boolean z10, Buffer buffer, long j2) {
        long j3;
        long j4;
        int iMin;
        long j10;
        if (j2 == 0) {
            this.D.b(z10, i9, buffer, 0);
            return;
        }
        while (j2 > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            j3 = this.A;
                            j4 = this.B;
                            if (j3 >= j4) {
                                if (!this.f9288b.containsKey(Integer.valueOf(i9))) {
                                    throw new IOException("stream closed");
                                }
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                iMin = Math.min((int) Math.min(j2, j4 - j3), this.D.c);
                j10 = iMin;
                this.A += j10;
            }
            j2 -= j10;
            this.D.b(z10 && j2 == 0, i9, buffer, iMin);
        }
    }

    public final void h(int i9, ErrorCode errorCode) {
        kotlin.jvm.internal.j.g(errorCode, "errorCode");
        this.f9292h.b(new m(this.c + '[' + i9 + "] writeSynReset", this, i9, errorCode, 2), 0L);
    }

    public final void i(int i9, long j2) {
        this.f9292h.b(new p(this.c + '[' + i9 + "] windowUpdate", this, i9, j2), 0L);
    }
}
