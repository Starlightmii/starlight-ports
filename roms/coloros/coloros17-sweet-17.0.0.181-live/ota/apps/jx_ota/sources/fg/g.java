package fg;

import androidx.recyclerview.widget.l;
import gg.h;
import java.io.EOFException;
import java.io.IOException;
import java.net.Proxy;
import java.net.Socket;
import kotlin.jvm.internal.j;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.f0;
import okhttp3.internal.connection.k;
import okhttp3.j0;
import okhttp3.k0;
import okhttp3.v;
import okhttp3.x;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ForwardingTimeout;
import okio.Sink;
import okio.Source;
import okio.Timeout;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements eg.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BufferedSource f8965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BufferedSink f8966b;
    public int c;
    public final Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f8967e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f8968f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f8969g;

    public g(OkHttpClient okHttpClient, k connection, BufferedSource source, BufferedSink sink) {
        j.g(connection, "connection");
        j.g(source, "source");
        j.g(sink, "sink");
        this.d = okHttpClient;
        this.f8967e = connection;
        this.f8965a = source;
        this.f8966b = sink;
        this.f8968f = new l(source);
    }

    public static final void i(g gVar, ForwardingTimeout forwardingTimeout) {
        gVar.getClass();
        Timeout delegate = forwardingTimeout.getDelegate();
        forwardingTimeout.setDelegate(Timeout.NONE);
        delegate.clearDeadline();
        delegate.clearTimeout();
    }

    @Override // eg.d
    public void a() throws IOException {
        this.f8966b.flush();
    }

    @Override // eg.d
    public void b(f0 request) throws IOException {
        j.g(request, "request");
        Proxy.Type type = ((k) this.f8967e).f12168b.f12237b.type();
        j.f(type, "connection.route().proxy.type()");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(request.f12103b);
        sb2.append(' ');
        if (request.b() || type != Proxy.Type.HTTP) {
            x url = request.d();
            j.g(url, "url");
            String strB = url.b();
            String strD = url.d();
            if (strD != null) {
                strB = strB + '?' + strD;
            }
            sb2.append(strB);
        } else {
            sb2.append(request.d());
        }
        sb2.append(" HTTP/1.1");
        String string = sb2.toString();
        j.f(string, "StringBuilder().apply(builderAction).toString()");
        k(request.c, string);
    }

    @Override // eg.d
    public void c() throws IOException {
        this.f8966b.flush();
    }

    @Override // eg.d
    public void cancel() {
        Socket socket = ((k) this.f8967e).c;
        if (socket != null) {
            cg.b.e(socket);
        }
    }

    @Override // eg.d
    public long d(k0 k0Var) {
        if (!eg.e.a(k0Var)) {
            return 0L;
        }
        if ("chunked".equalsIgnoreCase(k0.c("Transfer-Encoding", k0Var))) {
            return -1L;
        }
        return cg.b.l(k0Var);
    }

    @Override // eg.d
    public Source e(k0 k0Var) {
        if (!eg.e.a(k0Var)) {
            return j(0L);
        }
        if ("chunked".equalsIgnoreCase(k0.c("Transfer-Encoding", k0Var))) {
            x xVarD = k0Var.f12207a.d();
            if (this.c == 4) {
                this.c = 5;
                return new c(this, xVarD);
            }
            throw new IllegalStateException(("state: " + this.c).toString());
        }
        long jL = cg.b.l(k0Var);
        if (jL != -1) {
            return j(jL);
        }
        if (this.c == 4) {
            this.c = 5;
            ((k) this.f8967e).k();
            return new f(this);
        }
        throw new IllegalStateException(("state: " + this.c).toString());
    }

    @Override // eg.d
    public Sink f(f0 request, long j2) {
        j.g(request, "request");
        if ("chunked".equalsIgnoreCase(request.a("Transfer-Encoding"))) {
            if (this.c == 1) {
                this.c = 2;
                return new b(this);
            }
            throw new IllegalStateException(("state: " + this.c).toString());
        }
        if (j2 == -1) {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
        if (this.c == 1) {
            this.c = 2;
            return new e(this);
        }
        throw new IllegalStateException(("state: " + this.c).toString());
    }

    @Override // eg.d
    public j0 g(boolean z10) throws IOException {
        l lVar = (l) this.f8968f;
        int i9 = this.c;
        if (i9 != 1 && i9 != 2 && i9 != 3) {
            throw new IllegalStateException(("state: " + this.c).toString());
        }
        try {
            String utf8LineStrict = ((BufferedSource) lVar.c).readUtf8LineStrict(lVar.f2149b);
            lVar.f2149b -= (long) utf8LineStrict.length();
            c2.e eVarL = s4.a.L(utf8LineStrict);
            int i10 = eVarL.f2714b;
            j0 j0Var = new j0();
            Protocol protocol = (Protocol) eVarL.c;
            j.g(protocol, "protocol");
            j0Var.f12193b = protocol;
            j0Var.c = i10;
            j0Var.d = (String) eVarL.d;
            j0Var.f12195f = lVar.f().i();
            if (z10 && i10 == 100) {
                return null;
            }
            if (i10 == 100) {
                this.c = 3;
                return j0Var;
            }
            if (102 > i10 || i10 >= 200) {
                this.c = 4;
                return j0Var;
            }
            this.c = 3;
            return j0Var;
        } catch (EOFException e3) {
            throw new IOException("unexpected end of stream on ".concat(((k) this.f8967e).f12168b.f12236a.f12075i.i()), e3);
        }
    }

    @Override // eg.d
    public k h() {
        return (k) this.f8967e;
    }

    public d j(long j2) {
        if (this.c == 4) {
            this.c = 5;
            return new d(this, j2);
        }
        throw new IllegalStateException(("state: " + this.c).toString());
    }

    public void k(v vVar, String requestLine) throws IOException {
        j.g(requestLine, "requestLine");
        if (this.c != 0) {
            throw new IllegalStateException(("state: " + this.c).toString());
        }
        BufferedSink bufferedSink = this.f8966b;
        bufferedSink.writeUtf8(requestLine).writeUtf8("\r\n");
        int size = vVar.size();
        for (int i9 = 0; i9 < size; i9++) {
            bufferedSink.writeUtf8(vVar.b(i9)).writeUtf8(": ").writeUtf8(vVar.j(i9)).writeUtf8("\r\n");
        }
        bufferedSink.writeUtf8("\r\n");
        this.c = 1;
    }

    public g(dg.d taskRunner) {
        j.g(taskRunner, "taskRunner");
        this.d = taskRunner;
        this.f8969g = h.f9263a;
    }
}
