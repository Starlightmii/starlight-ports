package ig;

import android.net.http.X509TrustManagerExtensions;
import com.allawn.cryptography.util.KeyUtil;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends lg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X509TrustManager f9970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X509TrustManagerExtensions f9971b;

    public b(X509TrustManager trustManager, X509TrustManagerExtensions x509TrustManagerExtensions) {
        kotlin.jvm.internal.j.g(trustManager, "trustManager");
        this.f9970a = trustManager;
        this.f9971b = x509TrustManagerExtensions;
    }

    @Override // lg.c
    public final List a(String hostname, List chain) throws SSLPeerUnverifiedException {
        kotlin.jvm.internal.j.g(chain, "chain");
        kotlin.jvm.internal.j.g(hostname, "hostname");
        try {
            List<X509Certificate> listCheckServerTrusted = this.f9971b.checkServerTrusted((X509Certificate[]) chain.toArray(new X509Certificate[0]), KeyUtil.RSA, hostname);
            kotlin.jvm.internal.j.f(listCheckServerTrusted, "x509TrustManagerExtensio…ficates, \"RSA\", hostname)");
            return listCheckServerTrusted;
        } catch (CertificateException e3) {
            SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e3.getMessage());
            sSLPeerUnverifiedException.initCause(e3);
            throw sSLPeerUnverifiedException;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof b) && ((b) obj).f9970a == this.f9970a;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f9970a);
    }
}
