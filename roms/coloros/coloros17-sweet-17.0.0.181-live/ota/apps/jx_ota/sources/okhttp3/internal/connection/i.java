package okhttp3.internal.connection;

import g4.p;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import kotlin.collections.t;
import okhttp3.OkHttpClient;
import okhttp3.f0;
import okhttp3.k0;
import okhttp3.n;
import okhttp3.r;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements okhttp3.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OkHttpClient f12153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f0 f12154b;
    public final boolean c;
    public final l d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r f12155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f12156f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f12157g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Throwable f12158h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f12159i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public k f12160j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public p f12161p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f12162r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f12163s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f12164t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public volatile boolean f12165u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public volatile p f12166v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public volatile k f12167w;

    public i(OkHttpClient client, f0 originalRequest, boolean z10) {
        kotlin.jvm.internal.j.g(client, "client");
        kotlin.jvm.internal.j.g(originalRequest, "originalRequest");
        this.f12153a = client;
        this.f12154b = originalRequest;
        this.c = z10;
        this.d = client.connectionPool().f12191a;
        r this_asFactory = (r) ((androidx.window.area.c) client.eventListenerFactory()).f2436b;
        kotlin.jvm.internal.j.g(this_asFactory, "$this_asFactory");
        this.f12155e = this_asFactory;
        h hVar = new h(this);
        hVar.timeout(client.callTimeoutMillis(), TimeUnit.MILLISECONDS);
        this.f12156f = hVar;
        this.f12157g = new AtomicBoolean();
        this.f12164t = true;
    }

    public static final String b(i iVar) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(iVar.f12165u ? "canceled " : "");
        sb2.append(iVar.c ? "web socket" : "call");
        sb2.append(" to ");
        sb2.append(iVar.f12154b.d().i());
        return sb2.toString();
    }

    public final void c(k kVar) {
        byte[] bArr = cg.b.f2947a;
        if (this.f12160j != null) {
            throw new IllegalStateException("Check failed.");
        }
        this.f12160j = kVar;
        kVar.f12180p.add(new g(this, this.f12158h));
    }

    public final void cancel() {
        Socket socket;
        if (this.f12165u) {
            return;
        }
        this.f12165u = true;
        p pVar = this.f12166v;
        if (pVar != null) {
            ((eg.d) pVar.f9126e).cancel();
        }
        k kVar = this.f12167w;
        if (kVar != null && (socket = kVar.c) != null) {
            cg.b.e(socket);
        }
        this.f12155e.getClass();
    }

    public final Object clone() {
        return new i(this.f12153a, this.f12154b, this.c);
    }

    public final IOException d(IOException iOException) {
        IOException interruptedIOException;
        Socket socketL;
        byte[] bArr = cg.b.f2947a;
        k kVar = this.f12160j;
        if (kVar != null) {
            synchronized (kVar) {
                socketL = l();
            }
            if (this.f12160j == null) {
                if (socketL != null) {
                    cg.b.e(socketL);
                }
                this.f12155e.getClass();
            } else if (socketL != null) {
                throw new IllegalStateException("Check failed.");
            }
        }
        if (this.f12156f.exit()) {
            interruptedIOException = new InterruptedIOException("timeout");
            if (iOException != null) {
                interruptedIOException.initCause(iOException);
            }
        } else {
            interruptedIOException = iOException;
        }
        if (iOException != null) {
            r rVar = this.f12155e;
            kotlin.jvm.internal.j.d(interruptedIOException);
            rVar.getClass();
        } else {
            this.f12155e.getClass();
        }
        return interruptedIOException;
    }

    public final void e() {
        hg.m mVar = hg.m.f9729a;
        hg.m.f9729a.getClass();
        this.f12158h = hg.m.f9730b.isLoggable(Level.FINE) ? new Throwable("response.body().close()") : null;
        this.f12155e.getClass();
    }

    public final k0 f() {
        if (!this.f12157g.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        this.f12156f.enter();
        e();
        try {
            n nVarDispatcher = this.f12153a.dispatcher();
            synchronized (nVarDispatcher) {
                nVarDispatcher.d.add(this);
            }
            k0 k0VarH = h();
            n nVarDispatcher2 = this.f12153a.dispatcher();
            nVarDispatcher2.getClass();
            nVarDispatcher2.a(nVarDispatcher2.d, this);
            return k0VarH;
        } catch (Throwable th) {
            n nVarDispatcher3 = this.f12153a.dispatcher();
            nVarDispatcher3.getClass();
            nVarDispatcher3.a(nVarDispatcher3.d, this);
            throw th;
        }
    }

    public final void g(boolean z10) {
        p pVar;
        synchronized (this) {
            if (!this.f12164t) {
                throw new IllegalStateException("released");
            }
        }
        if (z10 && (pVar = this.f12166v) != null) {
            ((eg.d) pVar.f9126e).cancel();
            ((i) pVar.f9125b).i(pVar, true, true, null);
        }
        this.f12161p = null;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x009f  */
    public final k0 h() throws Throwable {
        ArrayList arrayList = new ArrayList();
        t.w0(arrayList, this.f12153a.interceptors());
        arrayList.add(new eg.a(this.f12153a));
        arrayList.add(new eg.a(this.f12153a.cookieJar()));
        this.f12153a.cache();
        arrayList.add(new okhttp3.internal.cache.b());
        arrayList.add(a.f12131a);
        if (!this.c) {
            t.w0(arrayList, this.f12153a.networkInterceptors());
        }
        arrayList.add(new eg.b(this.c));
        boolean z10 = false;
        try {
            k0 k0VarB = new eg.f(this, arrayList, 0, null, this.f12154b, this.f12153a.connectTimeoutMillis(), this.f12153a.readTimeoutMillis(), this.f12153a.writeTimeoutMillis()).b(this.f12154b);
            if (this.f12165u) {
                cg.b.d(k0VarB);
                throw new IOException("Canceled");
            }
            j(null);
            return k0VarB;
        } catch (IOException e3) {
            try {
                IOException iOExceptionJ = j(e3);
                kotlin.jvm.internal.j.e(iOExceptionJ, "null cannot be cast to non-null type kotlin.Throwable");
                throw iOExceptionJ;
            } catch (Throwable th) {
                th = th;
                z10 = true;
                if (!z10) {
                    j(null);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            if (!z10) {
                j(null);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0020 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0022 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:8:0x0013, B:17:0x0022, B:19:0x0026, B:20:0x0028, B:22:0x002c, B:27:0x0035, B:29:0x0039, B:14:0x001c), top: B:53:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0026 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:8:0x0013, B:17:0x0022, B:19:0x0026, B:20:0x0028, B:22:0x002c, B:27:0x0035, B:29:0x0039, B:14:0x001c), top: B:53:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0032  */
    public final IOException i(p exchange, boolean z10, boolean z11, IOException iOException) {
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        kotlin.jvm.internal.j.g(exchange, "exchange");
        if (!exchange.equals(this.f12166v)) {
            return iOException;
        }
        synchronized (this) {
            z12 = false;
            if (z10) {
                try {
                    if (this.f12162r) {
                        if (z10) {
                            this.f12162r = false;
                        }
                        if (z11) {
                            this.f12163s = false;
                        }
                        z14 = this.f12162r;
                        if (z14) {
                            z15 = false;
                        } else {
                            z15 = false;
                        }
                        if (!z14) {
                            z12 = true;
                        }
                        z13 = z12;
                        z12 = z15;
                    } else if (z11 || !this.f12163s) {
                        z13 = false;
                    } else {
                        if (z10) {
                            this.f12162r = false;
                        }
                        if (z11) {
                            this.f12163s = false;
                        }
                        z14 = this.f12162r;
                        if (z14 || this.f12163s) {
                            z15 = false;
                        } else {
                            z15 = true;
                        }
                        if (!z14 && !this.f12163s && !this.f12164t) {
                            z12 = true;
                        }
                        z13 = z12;
                        z12 = z15;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                if (z11) {
                }
                z13 = false;
            }
        }
        if (z12) {
            this.f12166v = null;
            k kVar = this.f12160j;
            if (kVar != null) {
                synchronized (kVar) {
                    kVar.f12177m++;
                }
            }
        }
        return z13 ? d(iOException) : iOException;
    }

    public final IOException j(IOException iOException) {
        boolean z10;
        synchronized (this) {
            z10 = false;
            if (this.f12164t) {
                this.f12164t = false;
                if (!this.f12162r && !this.f12163s) {
                    z10 = true;
                }
            }
        }
        return z10 ? d(iOException) : iOException;
    }

    public final Socket l() {
        k kVar = this.f12160j;
        kotlin.jvm.internal.j.d(kVar);
        byte[] bArr = cg.b.f2947a;
        ArrayList arrayList = kVar.f12180p;
        Iterator it = arrayList.iterator();
        int i9 = 0;
        while (true) {
            if (!it.hasNext()) {
                i9 = -1;
                break;
            }
            if (kotlin.jvm.internal.j.b(((Reference) it.next()).get(), this)) {
                break;
            }
            i9++;
        }
        if (i9 == -1) {
            throw new IllegalStateException("Check failed.");
        }
        arrayList.remove(i9);
        this.f12160j = null;
        if (arrayList.isEmpty()) {
            kVar.f12181q = System.nanoTime();
            l lVar = this.d;
            lVar.getClass();
            byte[] bArr2 = cg.b.f2947a;
            if (kVar.f12174j) {
                kVar.f12174j = true;
                ConcurrentLinkedQueue concurrentLinkedQueue = lVar.d;
                concurrentLinkedQueue.remove(kVar);
                if (concurrentLinkedQueue.isEmpty()) {
                    dg.c cVar = lVar.f12183b;
                    cVar.getClass();
                    synchronized (cVar.f8599a) {
                        if (cVar.a()) {
                            cVar.f8599a.d(cVar);
                        }
                    }
                }
                Socket socket = kVar.d;
                kotlin.jvm.internal.j.d(socket);
                return socket;
            }
            lVar.f12183b.b(lVar.c, 0L);
        }
        return null;
    }
}
