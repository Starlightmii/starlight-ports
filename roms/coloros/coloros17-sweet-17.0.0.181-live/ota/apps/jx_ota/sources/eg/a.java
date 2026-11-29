package eg;

import com.allawn.cryptography.util.cbor.CborTagType;
import com.platform.usercenter.network.header.HeaderConstant;
import g4.p;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import kotlin.collections.EmptyList;
import kotlin.collections.n;
import kotlin.collections.o;
import kotlin.jvm.internal.j;
import kotlin.text.Regex;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.f0;
import okhttp3.h;
import okhttp3.i0;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.connection.i;
import okhttp3.internal.connection.k;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.j0;
import okhttp3.k0;
import okhttp3.l;
import okhttp3.m;
import okhttp3.m0;
import okhttp3.n0;
import okhttp3.v;
import okhttp3.w;
import okhttp3.x;
import okhttp3.y;
import okhttp3.z;
import okio.GzipSource;
import okio.Okio;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8754a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8755b;

    public a(m cookieJar) {
        j.g(cookieJar, "cookieJar");
        this.f8755b = cookieJar;
    }

    public static int c(k0 k0Var, int i9) {
        String strC = k0.c("Retry-After", k0Var);
        if (strC == null) {
            return i9;
        }
        if (!new Regex("\\d+").matches(strC)) {
            return CborTagType.MAX_VALUE;
        }
        Integer numValueOf = Integer.valueOf(strC);
        j.f(numValueOf, "valueOf(header)");
        return numValueOf.intValue();
    }

    public f0 a(k0 k0Var, p pVar) throws ProtocolException {
        String strC;
        k kVar;
        n0 n0Var = (pVar == null || (kVar = (k) pVar.f9127f) == null) ? null : kVar.f12168b;
        int iB = k0Var.b();
        String str = k0Var.f12207a.f12103b;
        if (iB != 307 && iB != 308) {
            if (iB == 401) {
                ((i6.e) ((OkHttpClient) this.f8755b).authenticator()).getClass();
                return null;
            }
            if (iB == 421) {
                if (pVar == null || j.b(((okhttp3.internal.connection.e) pVar.d).f12142b.f12075i.d, ((k) pVar.f9127f).f12168b.f12236a.f12075i.d)) {
                    return null;
                }
                k kVar2 = (k) pVar.f9127f;
                synchronized (kVar2) {
                    kVar2.f12175k = true;
                }
                return k0Var.f12207a;
            }
            if (iB == 503) {
                k0 k0Var2 = k0Var.f12214j;
                if ((k0Var2 == null || k0Var2.b() != 503) && c(k0Var, CborTagType.MAX_VALUE) == 0) {
                    return k0Var.f12207a;
                }
                return null;
            }
            if (iB == 407) {
                j.d(n0Var);
                if (n0Var.f12237b.type() != Proxy.Type.HTTP) {
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                ((i6.e) ((OkHttpClient) this.f8755b).proxyAuthenticator()).getClass();
                return null;
            }
            if (iB == 408) {
                if (!((OkHttpClient) this.f8755b).retryOnConnectionFailure()) {
                    return null;
                }
                i0 i0Var = k0Var.f12207a.d;
                k0 k0Var3 = k0Var.f12214j;
                if ((k0Var3 == null || k0Var3.b() != 408) && c(k0Var, 0) <= 0) {
                    return k0Var.f12207a;
                }
                return null;
            }
            switch (iB) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    return null;
            }
        }
        OkHttpClient okHttpClient = (OkHttpClient) this.f8755b;
        if (!okHttpClient.followRedirects() || (strC = k0.c(HeaderConstant.HEAD_K_302_LOCATION, k0Var)) == null) {
            return null;
        }
        f0 f0Var = k0Var.f12207a;
        x xVarD = f0Var.d();
        xVarD.getClass();
        w wVarG = xVarD.g(strC);
        x xVarA = wVarG != null ? wVarG.a() : null;
        if (xVarA == null) {
            return null;
        }
        if (!j.b(xVarA.f12252a, f0Var.d().f12252a) && !okHttpClient.followSslRedirects()) {
            return null;
        }
        com.oplus.ota.enterprise.download.b bVarC = f0Var.c();
        if (re.c.O(str)) {
            int iB2 = k0Var.b();
            boolean z10 = str.equals("PROPFIND") || iB2 == 308 || iB2 == 307;
            if (str.equals("PROPFIND") || iB2 == 308 || iB2 == 307) {
                bVarC.d(str, z10 ? f0Var.d : null);
            } else {
                bVarC.d("GET", null);
            }
            if (!z10) {
                bVarC.g("Transfer-Encoding");
                bVarC.g("Content-Length");
                bVarC.g("Content-Type");
            }
        }
        if (!cg.b.a(f0Var.d(), xVarA)) {
            bVarC.g("Authorization");
        }
        bVarC.f8018b = xVarA;
        return bVarC.b();
    }

    public boolean b(IOException iOException, i iVar, f0 f0Var, boolean z10) {
        hd.g gVar;
        boolean zL;
        k kVar;
        if (!((OkHttpClient) this.f8755b).retryOnConnectionFailure()) {
            return false;
        }
        if ((z10 && (iOException instanceof FileNotFoundException)) || (iOException instanceof ProtocolException) || (!(iOException instanceof InterruptedIOException) ? !(((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) : (iOException instanceof SocketTimeoutException) && !z10)) {
            return false;
        }
        okhttp3.internal.connection.e eVar = iVar.f12159i;
        j.d(eVar);
        int i9 = eVar.f12145g;
        if (i9 == 0 && eVar.f12146h == 0 && eVar.f12147i == 0) {
            zL = false;
        } else if (eVar.f12148j != null) {
            zL = true;
        } else {
            n0 n0Var = null;
            if (i9 <= 1 && eVar.f12146h <= 1 && eVar.f12147i <= 0 && (kVar = eVar.c.f12160j) != null) {
                synchronized (kVar) {
                    if (kVar.f12176l == 0 && cg.b.a(kVar.f12168b.f12236a.f12075i, eVar.f12142b.f12075i)) {
                        n0Var = kVar.f12168b;
                    }
                }
            }
            if (n0Var != null) {
                eVar.f12148j = n0Var;
            } else {
                androidx.appcompat.app.i iVar2 = eVar.f12143e;
                if ((iVar2 == null || !iVar2.c()) && (gVar = eVar.f12144f) != null) {
                    zL = gVar.l();
                }
            }
            zL = true;
        }
        return zL;
    }

    @Override // okhttp3.z
    public final k0 intercept(y yVar) {
        boolean z10;
        m0 m0Var;
        k0 k0VarB;
        SSLSocketFactory sslSocketFactory;
        HostnameVerifier hostnameVerifier;
        h hVarCertificatePinner;
        switch (this.f8754a) {
            case 0:
                f fVar = (f) yVar;
                f0 f0Var = fVar.f8760e;
                com.oplus.ota.enterprise.download.b bVarC = f0Var.c();
                i0 i0Var = f0Var.d;
                if (i0Var != null) {
                    MediaType mediaTypeB = i0Var.b();
                    if (mediaTypeB != null) {
                        bVarC.c("Content-Type", mediaTypeB.getMediaType());
                    }
                    long jA = i0Var.a();
                    if (jA != -1) {
                        bVarC.c("Content-Length", String.valueOf(jA));
                        bVarC.g("Transfer-Encoding");
                    } else {
                        bVarC.c("Transfer-Encoding", "chunked");
                        bVarC.g("Content-Length");
                    }
                }
                int i9 = 0;
                if (f0Var.a("Host") == null) {
                    bVarC.c("Host", cg.b.y(f0Var.d(), false));
                }
                if (f0Var.a("Connection") == null) {
                    bVarC.c("Connection", "Keep-Alive");
                }
                if (f0Var.a("Accept-Encoding") == null && f0Var.a("Range") == null) {
                    bVarC.c("Accept-Encoding", "gzip");
                    z10 = true;
                } else {
                    z10 = false;
                }
                x url = f0Var.d();
                m mVar = (m) this.f8755b;
                ((te.a) mVar).getClass();
                j.g(url, "url");
                EmptyList emptyList = EmptyList.INSTANCE;
                if (!emptyList.isEmpty()) {
                    StringBuilder sb2 = new StringBuilder();
                    for (Object obj : emptyList) {
                        int i10 = i9 + 1;
                        if (i9 < 0) {
                            o.t0();
                            throw null;
                        }
                        l lVar = (l) obj;
                        if (i9 > 0) {
                            sb2.append("; ");
                        }
                        sb2.append(lVar.f12222a);
                        sb2.append('=');
                        sb2.append(lVar.f12223b);
                        i9 = i10;
                    }
                    String string = sb2.toString();
                    j.f(string, "StringBuilder().apply(builderAction).toString()");
                    bVarC.c("Cookie", string);
                }
                if (f0Var.a("User-Agent") == null) {
                    bVarC.c("User-Agent", "okhttp/4.12.0");
                }
                k0 k0VarB2 = fVar.b(bVarC.b());
                x xVarD = f0Var.d();
                v vVar = k0VarB2.f12210f;
                e.b(mVar, xVarD, vVar);
                j0 j0VarE = k0VarB2.e();
                j0VarE.f12192a = f0Var;
                if (z10 && "gzip".equalsIgnoreCase(k0.c("Content-Encoding", k0VarB2)) && e.a(k0VarB2) && (m0Var = k0VarB2.f12211g) != null) {
                    GzipSource gzipSource = new GzipSource(m0Var.d());
                    sc.c cVarI = vVar.i();
                    cVarI.x("Content-Encoding");
                    cVarI.x("Content-Length");
                    j0VarE.f12195f = cVarI.e().i();
                    j0VarE.f12196g = new g(k0.c("Content-Type", k0VarB2), -1L, Okio.buffer(gzipSource));
                }
                return j0VarE.a();
            default:
                f fVar2 = (f) yVar;
                f0 f0Var2 = fVar2.f8760e;
                i iVar = fVar2.f8758a;
                List suppressed = EmptyList.INSTANCE;
                k0 k0Var = null;
                int i11 = 0;
                f0 request = f0Var2;
                while (true) {
                    boolean z11 = true;
                    while (true) {
                        iVar.getClass();
                        j.g(request, "request");
                        if (iVar.f12161p != null) {
                            throw new IllegalStateException("Check failed.");
                        }
                        synchronized (iVar) {
                            try {
                                if (iVar.f12163s) {
                                    throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
                                }
                                if (iVar.f12162r) {
                                    throw new IllegalStateException("Check failed.");
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (z11) {
                            okhttp3.internal.connection.l lVar2 = iVar.d;
                            x xVarD2 = request.d();
                            boolean z12 = xVarD2.f12259j;
                            OkHttpClient okHttpClient = iVar.f12153a;
                            if (z12) {
                                sslSocketFactory = okHttpClient.sslSocketFactory();
                                hostnameVerifier = okHttpClient.hostnameVerifier();
                                hVarCertificatePinner = okHttpClient.certificatePinner();
                            } else {
                                sslSocketFactory = null;
                                hostnameVerifier = null;
                                hVarCertificatePinner = null;
                            }
                            iVar.f12159i = new okhttp3.internal.connection.e(lVar2, new okhttp3.a(xVarD2.d, xVarD2.f12254e, okHttpClient.dns(), okHttpClient.socketFactory(), sslSocketFactory, hostnameVerifier, hVarCertificatePinner, okHttpClient.proxyAuthenticator(), okHttpClient.proxy(), okHttpClient.protocols(), okHttpClient.connectionSpecs(), okHttpClient.proxySelector()), iVar, iVar.f12155e);
                        }
                        try {
                            if (iVar.f12165u) {
                                throw new IOException("Canceled");
                            }
                            try {
                                k0VarB = fVar2.b(request);
                            } catch (IOException e3) {
                                if (!b(e3, iVar, request, !(e3 instanceof ConnectionShutdownException))) {
                                    j.g(suppressed, "suppressed");
                                    Iterator it = suppressed.iterator();
                                    while (it.hasNext()) {
                                        hg.c.a(e3, (Exception) it.next());
                                    }
                                    throw e3;
                                }
                                suppressed = n.G0(suppressed, e3);
                                iVar.g(true);
                                z11 = false;
                            } catch (RouteException e10) {
                                if (!b(e10.getLastConnectException(), iVar, request, false)) {
                                    IOException firstConnectException = e10.getFirstConnectException();
                                    j.g(firstConnectException, "<this>");
                                    j.g(suppressed, "suppressed");
                                    Iterator it2 = suppressed.iterator();
                                    while (it2.hasNext()) {
                                        hg.c.a(firstConnectException, (Exception) it2.next());
                                    }
                                    throw firstConnectException;
                                }
                                suppressed = n.G0(suppressed, e10.getFirstConnectException());
                                iVar.g(true);
                                z11 = false;
                            }
                        } catch (Throwable th2) {
                            iVar.g(true);
                            throw th2;
                        }
                        break;
                        iVar.g(true);
                        z11 = false;
                    }
                    if (k0Var != null) {
                        j0 j0VarE2 = k0VarB.e();
                        j0 j0VarE3 = k0Var.e();
                        j0VarE3.f12196g = null;
                        k0 k0VarA = j0VarE3.a();
                        if (k0VarA.f12211g != null) {
                            throw new IllegalArgumentException("priorResponse.body != null");
                        }
                        j0VarE2.f12199j = k0VarA;
                        k0VarB = j0VarE2.a();
                    }
                    k0Var = k0VarB;
                    request = a(k0Var, iVar.f12161p);
                    if (request == null) {
                        iVar.g(false);
                        return k0Var;
                    }
                    m0 m0Var2 = k0Var.f12211g;
                    if (m0Var2 != null) {
                        cg.b.d(m0Var2);
                    }
                    i11++;
                    if (i11 > 20) {
                        throw new ProtocolException("Too many follow-up requests: " + i11);
                    }
                    iVar.g(true);
                }
                break;
        }
    }

    public a(OkHttpClient client) {
        j.g(client, "client");
        this.f8755b = client;
    }
}
