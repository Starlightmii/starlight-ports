package hg;

import android.net.http.X509TrustManagerExtensions;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends m {
    public static final boolean d = re.c.F();
    public final ArrayList c;

    public a() {
        ArrayList arrayListR = kotlin.collections.k.R(new ig.m[]{re.c.F() ? new ig.a() : null, new ig.l(ig.f.f9975f), new ig.l(ig.j.f9980a), new ig.l(ig.h.f9979a)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListR) {
            if (((ig.m) obj).e()) {
                arrayList.add(obj);
            }
        }
        this.c = arrayList;
    }

    @Override // hg.m
    public final lg.c b(X509TrustManager trustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        kotlin.jvm.internal.j.g(trustManager, "trustManager");
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(trustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        ig.b bVar = x509TrustManagerExtensions != null ? new ig.b(trustManager, x509TrustManagerExtensions) : null;
        return bVar != null ? bVar : super.b(trustManager);
    }

    @Override // hg.m
    public final void c(SSLSocket sSLSocket, String str, List protocols) {
        Object next;
        kotlin.jvm.internal.j.g(protocols, "protocols");
        Iterator it = this.c.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((ig.m) next).a(sSLSocket));
        ig.m mVar = (ig.m) next;
        if (mVar != null) {
            mVar.f(sSLSocket, str, protocols);
        }
    }

    @Override // hg.m
    public final String d(SSLSocket sSLSocket) {
        Object next;
        Iterator it = this.c.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((ig.m) next).a(sSLSocket));
        ig.m mVar = (ig.m) next;
        if (mVar != null) {
            return mVar.b(sSLSocket);
        }
        return null;
    }

    @Override // hg.m
    public final boolean e(String hostname) {
        kotlin.jvm.internal.j.g(hostname, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(hostname);
    }

    @Override // hg.m
    public final X509TrustManager j(SSLSocketFactory sslSocketFactory) {
        Object next;
        kotlin.jvm.internal.j.g(sslSocketFactory, "sslSocketFactory");
        Iterator it = this.c.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((ig.m) next).d(sslSocketFactory));
        ig.m mVar = (ig.m) next;
        if (mVar != null) {
            return mVar.c(sslSocketFactory);
        }
        return null;
    }
}
