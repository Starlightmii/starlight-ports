package ig;

import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f9981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public m f9982b;

    public l(k kVar) {
        this.f9981a = kVar;
    }

    @Override // ig.m
    public final boolean a(SSLSocket sSLSocket) {
        return this.f9981a.a(sSLSocket);
    }

    @Override // ig.m
    public final String b(SSLSocket sSLSocket) {
        m mVarG = g(sSLSocket);
        if (mVarG != null) {
            return mVarG.b(sSLSocket);
        }
        return null;
    }

    @Override // ig.m
    public final X509TrustManager c(SSLSocketFactory sslSocketFactory) {
        kotlin.jvm.internal.j.g(sslSocketFactory, "sslSocketFactory");
        return null;
    }

    @Override // ig.m
    public final boolean d(SSLSocketFactory sslSocketFactory) {
        kotlin.jvm.internal.j.g(sslSocketFactory, "sslSocketFactory");
        return false;
    }

    @Override // ig.m
    public final boolean e() {
        return true;
    }

    @Override // ig.m
    public final void f(SSLSocket sSLSocket, String str, List protocols) {
        kotlin.jvm.internal.j.g(protocols, "protocols");
        m mVarG = g(sSLSocket);
        if (mVarG != null) {
            mVarG.f(sSLSocket, str, protocols);
        }
    }

    public final synchronized m g(SSLSocket sSLSocket) {
        try {
            if (this.f9982b == null && this.f9981a.a(sSLSocket)) {
                this.f9982b = this.f9981a.b(sSLSocket);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f9982b;
    }
}
