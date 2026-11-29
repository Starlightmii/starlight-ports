package gg;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.f0;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import okhttp3.j0;
import okhttp3.k0;
import okio.ByteString;
import okio.Sink;
import okio.Source;

/* JADX INFO: loaded from: classes2.dex */
public final class r implements eg.d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final List f9304g = cg.b.m("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final List f9305h = cg.b.m("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final okhttp3.internal.connection.k f9306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final eg.f f9307b;
    public final q c;
    public volatile y d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Protocol f9308e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f9309f;

    public r(OkHttpClient client, okhttp3.internal.connection.k connection, eg.f fVar, q http2Connection) {
        kotlin.jvm.internal.j.g(client, "client");
        kotlin.jvm.internal.j.g(connection, "connection");
        kotlin.jvm.internal.j.g(http2Connection, "http2Connection");
        this.f9306a = connection;
        this.f9307b = fVar;
        this.c = http2Connection;
        List<Protocol> listProtocols = client.protocols();
        Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
        this.f9308e = listProtocols.contains(protocol) ? protocol : Protocol.HTTP_2;
    }

    @Override // eg.d
    public final void a() {
        y yVar = this.d;
        kotlin.jvm.internal.j.d(yVar);
        yVar.f().close();
    }

    @Override // eg.d
    public final void b(f0 request) throws IOException {
        int i9;
        y yVar;
        kotlin.jvm.internal.j.g(request, "request");
        if (this.d != null) {
            return;
        }
        boolean z10 = true;
        boolean z11 = request.d != null;
        okhttp3.v vVar = request.c;
        ArrayList arrayList = new ArrayList(vVar.size() + 4);
        arrayList.add(new b(b.f9238f, request.f12103b));
        ByteString byteString = b.f9239g;
        okhttp3.x url = request.d();
        kotlin.jvm.internal.j.g(url, "url");
        String strB = url.b();
        String strD = url.d();
        if (strD != null) {
            strB = strB + '?' + strD;
        }
        arrayList.add(new b(byteString, strB));
        String strA = request.a("Host");
        if (strA != null) {
            arrayList.add(new b(b.f9241i, strA));
        }
        arrayList.add(new b(b.f9240h, request.d().f12252a));
        int size = vVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            String strB2 = vVar.b(i10);
            Locale US = Locale.US;
            kotlin.jvm.internal.j.f(US, "US");
            String lowerCase = strB2.toLowerCase(US);
            kotlin.jvm.internal.j.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (!f9304g.contains(lowerCase) || (lowerCase.equals("te") && kotlin.jvm.internal.j.b(vVar.j(i10), "trailers"))) {
                arrayList.add(new b(lowerCase, vVar.j(i10)));
            }
        }
        q qVar = this.c;
        qVar.getClass();
        boolean z12 = !z11;
        synchronized (qVar.D) {
            synchronized (qVar) {
                try {
                    if (qVar.f9289e > 1073741823) {
                        qVar.e(ErrorCode.REFUSED_STREAM);
                    }
                    if (qVar.f9290f) {
                        throw new ConnectionShutdownException();
                    }
                    i9 = qVar.f9289e;
                    qVar.f9289e = i9 + 2;
                    yVar = new y(i9, qVar, z12, false, null);
                    if (z11 && qVar.A < qVar.B && yVar.f9325e < yVar.f9326f) {
                        z10 = false;
                    }
                    if (yVar.h()) {
                        qVar.f9288b.put(Integer.valueOf(i9), yVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            qVar.D.e(z12, i9, arrayList);
        }
        if (z10) {
            qVar.D.flush();
        }
        this.d = yVar;
        if (this.f9309f) {
            y yVar2 = this.d;
            kotlin.jvm.internal.j.d(yVar2);
            yVar2.e(ErrorCode.CANCEL);
            throw new IOException("Canceled");
        }
        y yVar3 = this.d;
        kotlin.jvm.internal.j.d(yVar3);
        x xVar = yVar3.f9331k;
        long j2 = this.f9307b.f8762g;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xVar.timeout(j2, timeUnit);
        y yVar4 = this.d;
        kotlin.jvm.internal.j.d(yVar4);
        yVar4.f9332l.timeout(this.f9307b.f8763h, timeUnit);
    }

    @Override // eg.d
    public final void c() {
        this.c.D.flush();
    }

    @Override // eg.d
    public final void cancel() {
        this.f9309f = true;
        y yVar = this.d;
        if (yVar != null) {
            yVar.e(ErrorCode.CANCEL);
        }
    }

    @Override // eg.d
    public final long d(k0 k0Var) {
        if (eg.e.a(k0Var)) {
            return cg.b.l(k0Var);
        }
        return 0L;
    }

    @Override // eg.d
    public final Source e(k0 k0Var) {
        y yVar = this.d;
        kotlin.jvm.internal.j.d(yVar);
        return yVar.f9329i;
    }

    @Override // eg.d
    public final Sink f(f0 request, long j2) {
        kotlin.jvm.internal.j.g(request, "request");
        y yVar = this.d;
        kotlin.jvm.internal.j.d(yVar);
        return yVar.f();
    }

    @Override // eg.d
    public final j0 g(boolean z10) throws IOException {
        okhttp3.v vVar;
        y yVar = this.d;
        if (yVar == null) {
            throw new IOException("stream wasn't created");
        }
        synchronized (yVar) {
            yVar.f9331k.enter();
            while (yVar.f9327g.isEmpty() && yVar.f9333m == null) {
                try {
                    yVar.k();
                } catch (Throwable th) {
                    yVar.f9331k.a();
                    throw th;
                }
            }
            yVar.f9331k.a();
            if (yVar.f9327g.isEmpty()) {
                IOException iOException = yVar.f9334n;
                if (iOException != null) {
                    throw iOException;
                }
                ErrorCode errorCode = yVar.f9333m;
                kotlin.jvm.internal.j.d(errorCode);
                throw new StreamResetException(errorCode);
            }
            Object objRemoveFirst = yVar.f9327g.removeFirst();
            kotlin.jvm.internal.j.f(objRemoveFirst, "headersQueue.removeFirst()");
            vVar = (okhttp3.v) objRemoveFirst;
        }
        Protocol protocol = this.f9308e;
        kotlin.jvm.internal.j.g(protocol, "protocol");
        ArrayList arrayList = new ArrayList(20);
        int size = vVar.size();
        c2.e eVarL = null;
        for (int i9 = 0; i9 < size; i9++) {
            String name = vVar.b(i9);
            String value = vVar.j(i9);
            if (kotlin.jvm.internal.j.b(name, ":status")) {
                eVarL = s4.a.L("HTTP/1.1 " + value);
            } else if (!f9305h.contains(name)) {
                kotlin.jvm.internal.j.g(name, "name");
                kotlin.jvm.internal.j.g(value, "value");
                arrayList.add(name);
                arrayList.add(kotlin.text.o.w0(value).toString());
            }
        }
        if (eVarL == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        j0 j0Var = new j0();
        j0Var.f12193b = protocol;
        j0Var.c = eVarL.f2714b;
        j0Var.d = (String) eVarL.d;
        String[] elements = (String[]) arrayList.toArray(new String[0]);
        sc.c cVar = new sc.c();
        ArrayList arrayList2 = (ArrayList) cVar.f13066a;
        kotlin.jvm.internal.j.g(arrayList2, "<this>");
        kotlin.jvm.internal.j.g(elements, "elements");
        arrayList2.addAll(kotlin.collections.k.I(elements));
        j0Var.f12195f = cVar;
        if (z10 && j0Var.c == 100) {
            return null;
        }
        return j0Var;
    }

    @Override // eg.d
    public final okhttp3.internal.connection.k h() {
        return this.f9306a;
    }
}
