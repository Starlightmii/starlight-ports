package okhttp3.internal.connection;

import com.allawn.cryptography.util.cbor.CborTagType;
import gg.c0;
import gg.q;
import gg.y;
import gg.z;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.collections.n;
import kotlin.collections.p;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.e0;
import okhttp3.f0;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.j0;
import okhttp3.k0;
import okhttp3.n0;
import okhttp3.r;
import okhttp3.t;
import okhttp3.u;
import okhttp3.x;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends gg.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n0 f12168b;
    public Socket c;
    public Socket d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public u f12169e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Protocol f12170f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public q f12171g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public BufferedSource f12172h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BufferedSink f12173i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f12174j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f12175k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f12176l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f12177m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f12178n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f12179o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ArrayList f12180p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f12181q;

    public k(l connectionPool, n0 route) {
        kotlin.jvm.internal.j.g(connectionPool, "connectionPool");
        kotlin.jvm.internal.j.g(route, "route");
        this.f12168b = route;
        this.f12179o = 1;
        this.f12180p = new ArrayList();
        this.f12181q = Long.MAX_VALUE;
    }

    public static void d(OkHttpClient client, n0 failedRoute, IOException failure) {
        kotlin.jvm.internal.j.g(client, "client");
        kotlin.jvm.internal.j.g(failedRoute, "failedRoute");
        kotlin.jvm.internal.j.g(failure, "failure");
        if (failedRoute.f12237b.type() != Proxy.Type.DIRECT) {
            okhttp3.a aVar = failedRoute.f12236a;
            aVar.f12074h.connectFailed(aVar.f12075i.j(), failedRoute.f12237b.address(), failure);
        }
        m routeDatabase = client.getRouteDatabase();
        synchronized (routeDatabase) {
            routeDatabase.f12184a.add(failedRoute);
        }
    }

    @Override // gg.h
    public final synchronized void a(q connection, c0 settings) {
        kotlin.jvm.internal.j.g(connection, "connection");
        kotlin.jvm.internal.j.g(settings, "settings");
        this.f12179o = (settings.f9250a & 16) != 0 ? settings.f9251b[4] : CborTagType.MAX_VALUE;
    }

    @Override // gg.h
    public final void b(y yVar) {
        yVar.c(ErrorCode.REFUSED_STREAM, null);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:61:0x0111  */
    /* JADX WARN: Code duplicated, block: B:62:0x0117  */
    /* JADX WARN: Code duplicated, block: B:64:0x011c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0122  */
    /* JADX WARN: Code duplicated, block: B:68:0x0126  */
    /* JADX WARN: Code duplicated, block: B:70:0x012a  */
    /* JADX WARN: Code duplicated, block: B:76:0x013a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0140 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0140 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x0140 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0140 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0140 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0140 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:? A[LOOP:0: B:18:0x006f->B:99:?, LOOP_END, SYNTHETIC] */
    public final void c(int i9, int i10, int i11, int i12, boolean z10, okhttp3.f call, r eventListener) throws Throwable {
        Socket socket;
        Socket socket2;
        kotlin.jvm.internal.j.g(call, "call");
        kotlin.jvm.internal.j.g(eventListener, "eventListener");
        if (this.f12170f != null) {
            throw new IllegalStateException("already connected");
        }
        List list = this.f12168b.f12236a.f12077k;
        b bVar = new b(list);
        okhttp3.a aVar = this.f12168b.f12236a;
        if (aVar.c == null) {
            if (!list.contains(okhttp3.k.f12204f)) {
                throw new RouteException(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String str = this.f12168b.f12236a.f12075i.d;
            hg.m mVar = hg.m.f9729a;
            if (!hg.m.f9729a.e(str)) {
                throw new RouteException(new UnknownServiceException(dc.a.u("CLEARTEXT communication to ", str, " not permitted by network security policy")));
            }
        } else if (aVar.f12076j.contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
            throw new RouteException(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        RouteException routeException = null;
        while (true) {
            try {
                n0 n0Var = this.f12168b;
                if (n0Var.f12236a.c != null && n0Var.f12237b.type() == Proxy.Type.HTTP) {
                    f(i9, i10, i11, call, eventListener);
                    if (this.c == null) {
                        break;
                    }
                } else {
                    try {
                        e(i9, i10, call, eventListener);
                    } catch (IOException e3) {
                        e = e3;
                        socket = this.d;
                        if (socket != null) {
                            cg.b.e(socket);
                        }
                        socket2 = this.c;
                        if (socket2 != null) {
                            cg.b.e(socket2);
                        }
                        this.d = null;
                        this.c = null;
                        this.f12172h = null;
                        this.f12173i = null;
                        this.f12169e = null;
                        this.f12170f = null;
                        this.f12171g = null;
                        this.f12179o = 1;
                        InetSocketAddress inetSocketAddress = this.f12168b.c;
                        kotlin.jvm.internal.j.g(inetSocketAddress, "inetSocketAddress");
                        if (routeException == null) {
                            routeException = new RouteException(e);
                        } else {
                            routeException.addConnectException(e);
                        }
                        if (z10) {
                            throw routeException;
                        }
                        bVar.d = true;
                        if (bVar.c) {
                            throw routeException;
                        }
                        if (!(e instanceof ProtocolException)) {
                            throw routeException;
                        }
                        if (!(e instanceof InterruptedIOException)) {
                            throw routeException;
                        }
                        if (!(e instanceof SSLHandshakeException) && (e.getCause() instanceof CertificateException)) {
                            throw routeException;
                        }
                        if (!(e instanceof SSLPeerUnverifiedException)) {
                            throw routeException;
                        }
                        if (e instanceof SSLException) {
                            throw routeException;
                        }
                    }
                }
                try {
                    g(bVar, i12, call, eventListener);
                    InetSocketAddress inetSocketAddress2 = this.f12168b.c;
                    kotlin.jvm.internal.j.g(inetSocketAddress2, "inetSocketAddress");
                    break;
                } catch (IOException e10) {
                    e = e10;
                    socket = this.d;
                    if (socket != null) {
                        cg.b.e(socket);
                    }
                    socket2 = this.c;
                    if (socket2 != null) {
                        cg.b.e(socket2);
                    }
                    this.d = null;
                    this.c = null;
                    this.f12172h = null;
                    this.f12173i = null;
                    this.f12169e = null;
                    this.f12170f = null;
                    this.f12171g = null;
                    this.f12179o = 1;
                    InetSocketAddress inetSocketAddress3 = this.f12168b.c;
                    kotlin.jvm.internal.j.g(inetSocketAddress3, "inetSocketAddress");
                    if (routeException == null) {
                        routeException = new RouteException(e);
                    } else {
                        routeException.addConnectException(e);
                    }
                    if (z10) {
                        throw routeException;
                    }
                    bVar.d = true;
                    if (bVar.c) {
                        throw routeException;
                    }
                    if (!(e instanceof ProtocolException)) {
                        throw routeException;
                    }
                    if (!(e instanceof InterruptedIOException)) {
                        throw routeException;
                    }
                    if (!(e instanceof SSLHandshakeException)) {
                    }
                    if (!(e instanceof SSLPeerUnverifiedException)) {
                        throw routeException;
                    }
                    if (e instanceof SSLException) {
                        throw routeException;
                    }
                }
            } catch (IOException e11) {
                e = e11;
            }
        }
        n0 n0Var2 = this.f12168b;
        if (n0Var2.f12236a.c != null && n0Var2.f12237b.type() == Proxy.Type.HTTP && this.c == null) {
            throw new RouteException(new ProtocolException("Too many tunnel connections attempted: 21"));
        }
        this.f12181q = System.nanoTime();
    }

    public final void e(int i9, int i10, okhttp3.f call, r rVar) throws IOException {
        Socket socketCreateSocket;
        n0 n0Var = this.f12168b;
        Proxy proxy = n0Var.f12237b;
        okhttp3.a aVar = n0Var.f12236a;
        Proxy.Type type = proxy.type();
        int i11 = type == null ? -1 : j.$EnumSwitchMapping$0[type.ordinal()];
        if (i11 == 1 || i11 == 2) {
            socketCreateSocket = aVar.f12070b.createSocket();
            kotlin.jvm.internal.j.d(socketCreateSocket);
        } else {
            socketCreateSocket = new Socket(proxy);
        }
        this.c = socketCreateSocket;
        InetSocketAddress inetSocketAddress = this.f12168b.c;
        rVar.getClass();
        kotlin.jvm.internal.j.g(call, "call");
        kotlin.jvm.internal.j.g(inetSocketAddress, "inetSocketAddress");
        socketCreateSocket.setSoTimeout(i10);
        try {
            hg.m mVar = hg.m.f9729a;
            hg.m mVar2 = hg.m.f9729a;
            InetSocketAddress address = this.f12168b.c;
            mVar2.getClass();
            kotlin.jvm.internal.j.g(address, "address");
            socketCreateSocket.connect(address, i9);
            try {
                this.f12172h = Okio.buffer(Okio.source(socketCreateSocket));
                this.f12173i = Okio.buffer(Okio.sink(socketCreateSocket));
            } catch (NullPointerException e3) {
                if (kotlin.jvm.internal.j.b(e3.getMessage(), "throw with null exception")) {
                    throw new IOException(e3);
                }
            }
        } catch (ConnectException e10) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f12168b.c);
            connectException.initCause(e10);
            throw connectException;
        }
    }

    public final void f(int i9, int i10, int i11, okhttp3.f fVar, r rVar) throws IOException {
        com.oplus.ota.enterprise.download.b bVar = new com.oplus.ota.enterprise.download.b();
        n0 n0Var = this.f12168b;
        x url = n0Var.f12236a.f12075i;
        kotlin.jvm.internal.j.g(url, "url");
        bVar.f8018b = url;
        bVar.d("CONNECT", null);
        okhttp3.a aVar = n0Var.f12236a;
        bVar.c("Host", cg.b.y(aVar.f12075i, true));
        bVar.c("Proxy-Connection", "Keep-Alive");
        bVar.c("User-Agent", "okhttp/4.12.0");
        f0 f0VarB = bVar.b();
        sc.c cVar = new sc.c();
        Protocol protocol = Protocol.HTTP_1_1;
        kotlin.jvm.internal.j.g(protocol, "protocol");
        eg.g gVar = cg.b.c;
        cVar.y("Proxy-Authenticate", "OkHttp-Preemptive");
        new k0(f0VarB, protocol, "Preemptive Authenticate", 407, null, cVar.e(), gVar, null, null, null, -1L, -1L, null);
        ((i6.e) aVar.f12072f).getClass();
        x xVarD = f0VarB.d();
        e(i9, i10, fVar, rVar);
        String str = "CONNECT " + cg.b.y(xVarD, true) + " HTTP/1.1";
        BufferedSource bufferedSource = this.f12172h;
        kotlin.jvm.internal.j.d(bufferedSource);
        BufferedSink bufferedSink = this.f12173i;
        kotlin.jvm.internal.j.d(bufferedSink);
        fg.g gVar2 = new fg.g(null, this, bufferedSource, bufferedSink);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        bufferedSource.getTimeout().timeout(i10, timeUnit);
        bufferedSink.getTimeout().timeout(i11, timeUnit);
        gVar2.k(f0VarB.c, str);
        gVar2.a();
        j0 j0VarG = gVar2.g(false);
        kotlin.jvm.internal.j.d(j0VarG);
        j0VarG.f12192a = f0VarB;
        k0 k0VarA = j0VarG.a();
        long jL = cg.b.l(k0VarA);
        if (jL != -1) {
            fg.d dVarJ = gVar2.j(jL);
            cg.b.w(dVarJ, CborTagType.MAX_VALUE, timeUnit);
            dVarJ.close();
        }
        int iB = k0VarA.b();
        if (iB == 200) {
            if (!bufferedSource.getBuffer().exhausted() || !bufferedSink.getBuffer().exhausted()) {
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
        } else {
            if (iB == 407) {
                ((i6.e) aVar.f12072f).getClass();
                throw new IOException("Failed to authenticate with proxy");
            }
            throw new IOException("Unexpected response code for CONNECT: " + k0VarA.b());
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void g(b bVar, int i9, okhttp3.f call, r rVar) throws Throwable {
        Protocol protocolA;
        okhttp3.a aVar = this.f12168b.f12236a;
        if (aVar.c == null) {
            List list = aVar.f12076j;
            Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
            if (!list.contains(protocol)) {
                this.d = this.c;
                this.f12170f = Protocol.HTTP_1_1;
                return;
            } else {
                this.d = this.c;
                this.f12170f = protocol;
                l(i9);
                return;
            }
        }
        rVar.getClass();
        kotlin.jvm.internal.j.g(call, "call");
        final okhttp3.a aVar2 = this.f12168b.f12236a;
        SSLSocketFactory sSLSocketFactory = aVar2.c;
        SSLSocket sSLSocket = null;
        String strD = null;
        try {
            kotlin.jvm.internal.j.d(sSLSocketFactory);
            Socket socket = this.c;
            x xVar = aVar2.f12075i;
            Socket socketCreateSocket = sSLSocketFactory.createSocket(socket, xVar.d, xVar.f12254e, true);
            kotlin.jvm.internal.j.e(socketCreateSocket, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket;
            try {
                okhttp3.k kVarA = bVar.a(sSLSocket2);
                if (kVarA.f12206b) {
                    hg.m mVar = hg.m.f9729a;
                    hg.m.f9729a.c(sSLSocket2, aVar2.f12075i.d, aVar2.f12076j);
                }
                sSLSocket2.startHandshake();
                SSLSession sslSocketSession = sSLSocket2.getSession();
                kotlin.jvm.internal.j.f(sslSocketSession, "sslSocketSession");
                final u uVarD = t.d(sslSocketSession);
                HostnameVerifier hostnameVerifier = aVar2.d;
                kotlin.jvm.internal.j.d(hostnameVerifier);
                if (hostnameVerifier.verify(aVar2.f12075i.d, sslSocketSession)) {
                    final okhttp3.h hVar = aVar2.f12071e;
                    kotlin.jvm.internal.j.d(hVar);
                    this.f12169e = new u(uVarD.f12242a, uVarD.f12243b, uVarD.c, new sf.a() { // from class: okhttp3.internal.connection.RealConnection$connectTls$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // sf.a
                        /* JADX INFO: renamed from: invoke */
                        public final List<Certificate> mo43invoke() {
                            lg.c cVar = hVar.f12109b;
                            kotlin.jvm.internal.j.d(cVar);
                            return cVar.a(aVar2.f12075i.d, uVarD.a());
                        }
                    });
                    hVar.b(aVar2.f12075i.d, new sf.a() { // from class: okhttp3.internal.connection.RealConnection$connectTls$2
                        {
                            super(0);
                        }

                        @Override // sf.a
                        /* JADX INFO: renamed from: invoke */
                        public final List<X509Certificate> mo43invoke() {
                            u uVar = this.this$0.f12169e;
                            kotlin.jvm.internal.j.d(uVar);
                            List<Certificate> listA = uVar.a();
                            ArrayList arrayList = new ArrayList(p.u0(listA));
                            for (Certificate certificate : listA) {
                                kotlin.jvm.internal.j.e(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                                arrayList.add((X509Certificate) certificate);
                            }
                            return arrayList;
                        }
                    });
                    if (kVarA.f12206b) {
                        hg.m mVar2 = hg.m.f9729a;
                        strD = hg.m.f9729a.d(sSLSocket2);
                    }
                    this.d = sSLSocket2;
                    this.f12172h = Okio.buffer(Okio.source(sSLSocket2));
                    this.f12173i = Okio.buffer(Okio.sink(sSLSocket2));
                    if (strD != null) {
                        Protocol.Companion.getClass();
                        protocolA = e0.a(strD);
                    } else {
                        protocolA = Protocol.HTTP_1_1;
                    }
                    this.f12170f = protocolA;
                    hg.m mVar3 = hg.m.f9729a;
                    hg.m.f9729a.a(sSLSocket2);
                    if (this.f12170f == Protocol.HTTP_2) {
                        l(i9);
                        return;
                    }
                    return;
                }
                List listA = uVarD.a();
                if (listA.isEmpty()) {
                    throw new SSLPeerUnverifiedException("Hostname " + aVar2.f12075i.d + " not verified (no certificates)");
                }
                Object obj = listA.get(0);
                kotlin.jvm.internal.j.e(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                X509Certificate x509Certificate = (X509Certificate) obj;
                StringBuilder sb2 = new StringBuilder("\n              |Hostname ");
                sb2.append(aVar2.f12075i.d);
                sb2.append(" not verified:\n              |    certificate: ");
                okhttp3.h hVar2 = okhttp3.h.c;
                sb2.append(okhttp3.g.a(x509Certificate));
                sb2.append("\n              |    DN: ");
                sb2.append(x509Certificate.getSubjectDN().getName());
                sb2.append("\n              |    subjectAltNames: ");
                sb2.append(n.F0(lg.d.a(x509Certificate, 7), lg.d.a(x509Certificate, 2)));
                sb2.append("\n              ");
                throw new SSLPeerUnverifiedException(kotlin.text.p.J(sb2.toString()));
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    hg.m mVar4 = hg.m.f9729a;
                    hg.m.f9729a.a(sSLSocket);
                }
                if (sSLSocket != null) {
                    cg.b.e(sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final boolean h(okhttp3.a aVar, ArrayList arrayList) {
        u uVar;
        byte[] bArr = cg.b.f2947a;
        if (this.f12180p.size() < this.f12179o && !this.f12174j) {
            n0 n0Var = this.f12168b;
            if (!n0Var.f12236a.a(aVar)) {
                return false;
            }
            x xVar = aVar.f12075i;
            String str = xVar.d;
            okhttp3.a aVar2 = n0Var.f12236a;
            if (kotlin.jvm.internal.j.b(str, aVar2.f12075i.d)) {
                return true;
            }
            if (this.f12171g != null && arrayList != null && !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    n0 n0Var2 = (n0) it.next();
                    Proxy.Type type = n0Var2.f12237b.type();
                    Proxy.Type type2 = Proxy.Type.DIRECT;
                    if (type == type2 && n0Var.f12237b.type() == type2) {
                        if (kotlin.jvm.internal.j.b(n0Var.c, n0Var2.c)) {
                            if (aVar.d == lg.d.f11467a) {
                                byte[] bArr2 = cg.b.f2947a;
                                x xVar2 = aVar2.f12075i;
                                if (xVar.f12254e != xVar2.f12254e) {
                                    break;
                                }
                                String str2 = xVar2.d;
                                String str3 = xVar.d;
                                if (!kotlin.jvm.internal.j.b(str3, str2)) {
                                    if (!this.f12175k && (uVar = this.f12169e) != null) {
                                        List listA = uVar.a();
                                        if (!listA.isEmpty()) {
                                            Object obj = listA.get(0);
                                            kotlin.jvm.internal.j.e(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                                            if (!lg.d.b((X509Certificate) obj, str3)) {
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                    } else {
                                        break;
                                        break;
                                    }
                                }
                                try {
                                    okhttp3.h hVar = aVar.f12071e;
                                    kotlin.jvm.internal.j.d(hVar);
                                    u uVar2 = this.f12169e;
                                    kotlin.jvm.internal.j.d(uVar2);
                                    hVar.a(str3, uVar2.a());
                                    return true;
                                } catch (SSLPeerUnverifiedException unused) {
                                    break;
                                }
                            }
                            return false;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean i(boolean z10) {
        long j2;
        byte[] bArr = cg.b.f2947a;
        long jNanoTime = System.nanoTime();
        Socket socket = this.c;
        kotlin.jvm.internal.j.d(socket);
        Socket socket2 = this.d;
        kotlin.jvm.internal.j.d(socket2);
        BufferedSource bufferedSource = this.f12172h;
        kotlin.jvm.internal.j.d(bufferedSource);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        q qVar = this.f12171g;
        if (qVar != null) {
            synchronized (qVar) {
                if (qVar.f9290f) {
                    return false;
                }
                return qVar.f9299u >= qVar.f9298t || jNanoTime < qVar.f9300v;
            }
        }
        synchronized (this) {
            j2 = jNanoTime - this.f12181q;
        }
        if (j2 < 10000000000L || !z10) {
            return true;
        }
        try {
            int soTimeout = socket2.getSoTimeout();
            try {
                socket2.setSoTimeout(1);
                return !bufferedSource.exhausted();
            } finally {
                socket2.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public final eg.d j(OkHttpClient client, eg.f fVar) throws SocketException {
        kotlin.jvm.internal.j.g(client, "client");
        Socket socket = this.d;
        kotlin.jvm.internal.j.d(socket);
        BufferedSource bufferedSource = this.f12172h;
        kotlin.jvm.internal.j.d(bufferedSource);
        BufferedSink bufferedSink = this.f12173i;
        kotlin.jvm.internal.j.d(bufferedSink);
        q qVar = this.f12171g;
        if (qVar != null) {
            return new gg.r(client, this, fVar, qVar);
        }
        int i9 = fVar.f8762g;
        socket.setSoTimeout(i9);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        bufferedSource.getTimeout().timeout(i9, timeUnit);
        bufferedSink.getTimeout().timeout(fVar.f8763h, timeUnit);
        return new fg.g(client, this, bufferedSource, bufferedSink);
    }

    public final synchronized void k() {
        this.f12174j = true;
    }

    public final void l(int i9) throws SocketException {
        int i10;
        Socket socket = this.d;
        kotlin.jvm.internal.j.d(socket);
        BufferedSource bufferedSource = this.f12172h;
        kotlin.jvm.internal.j.d(bufferedSource);
        BufferedSink bufferedSink = this.f12173i;
        kotlin.jvm.internal.j.d(bufferedSink);
        socket.setSoTimeout(0);
        dg.d dVar = dg.d.f8603h;
        fg.g gVar = new fg.g(dVar);
        String peerName = this.f12168b.f12236a.f12075i.d;
        kotlin.jvm.internal.j.g(peerName, "peerName");
        gVar.f8967e = socket;
        String str = cg.b.f2951g + ' ' + peerName;
        kotlin.jvm.internal.j.g(str, "<set-?>");
        gVar.f8968f = str;
        gVar.f8965a = bufferedSource;
        gVar.f8966b = bufferedSink;
        gVar.f8969g = this;
        gVar.c = i9;
        q qVar = new q(gVar);
        this.f12171g = qVar;
        c0 c0Var = q.G;
        this.f12179o = (c0Var.f9250a & 16) != 0 ? c0Var.f9251b[4] : CborTagType.MAX_VALUE;
        z zVar = qVar.D;
        synchronized (zVar) {
            try {
                if (zVar.d) {
                    throw new IOException("closed");
                }
                Logger logger = z.f9335f;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(cg.b.j(">> CONNECTION " + gg.f.f9261a.hex(), new Object[0]));
                }
                zVar.f9336a.write(gg.f.f9261a);
                zVar.f9336a.flush();
            } catch (Throwable th) {
                throw th;
            }
        }
        z zVar2 = qVar.D;
        c0 settings = qVar.f9301w;
        synchronized (zVar2) {
            try {
                kotlin.jvm.internal.j.g(settings, "settings");
                if (zVar2.d) {
                    throw new IOException("closed");
                }
                zVar2.c(0, Integer.bitCount(settings.f9250a) * 6, 4, 0);
                int i11 = 0;
                while (i11 < 10) {
                    boolean z10 = true;
                    if (((1 << i11) & settings.f9250a) == 0) {
                        z10 = false;
                    }
                    if (z10) {
                        if (i11 != 4) {
                            i10 = i11 != 7 ? i11 : 4;
                        } else {
                            i10 = 3;
                        }
                        zVar2.f9336a.writeShort(i10);
                        zVar2.f9336a.writeInt(settings.f9251b[i11]);
                    }
                    i11++;
                }
                zVar2.f9336a.flush();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        int iA = qVar.f9301w.a();
        if (iA != 65535) {
            qVar.D.h(0, iA - 65535);
        }
        dVar.e().b(new dg.b(0, qVar.c, qVar.E), 0L);
    }

    public final String toString() {
        Object obj;
        StringBuilder sb2 = new StringBuilder("Connection{");
        n0 n0Var = this.f12168b;
        sb2.append(n0Var.f12236a.f12075i.d);
        sb2.append(':');
        sb2.append(n0Var.f12236a.f12075i.f12254e);
        sb2.append(", proxy=");
        sb2.append(n0Var.f12237b);
        sb2.append(" hostAddress=");
        sb2.append(n0Var.c);
        sb2.append(" cipherSuite=");
        u uVar = this.f12169e;
        if (uVar == null || (obj = uVar.f12243b) == null) {
            obj = "none";
        }
        sb2.append(obj);
        sb2.append(" protocol=");
        sb2.append(this.f12170f);
        sb2.append('}');
        return sb2.toString();
    }
}
