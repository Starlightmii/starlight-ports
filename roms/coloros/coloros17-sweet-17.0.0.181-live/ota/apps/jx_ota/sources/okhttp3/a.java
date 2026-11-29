package okhttp3;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f12069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SocketFactory f12070b;
    public final SSLSocketFactory c;
    public final HostnameVerifier d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f12071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f12072f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Proxy f12073g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ProxySelector f12074h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final x f12075i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f12076j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f12077k;

    public a(String uriHost, int i9, o dns, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, h hVar, b proxyAuthenticator, Proxy proxy, List protocols, List connectionSpecs, ProxySelector proxySelector) {
        kotlin.jvm.internal.j.g(uriHost, "uriHost");
        kotlin.jvm.internal.j.g(dns, "dns");
        kotlin.jvm.internal.j.g(socketFactory, "socketFactory");
        kotlin.jvm.internal.j.g(proxyAuthenticator, "proxyAuthenticator");
        kotlin.jvm.internal.j.g(protocols, "protocols");
        kotlin.jvm.internal.j.g(connectionSpecs, "connectionSpecs");
        kotlin.jvm.internal.j.g(proxySelector, "proxySelector");
        this.f12069a = dns;
        this.f12070b = socketFactory;
        this.c = sSLSocketFactory;
        this.d = hostnameVerifier;
        this.f12071e = hVar;
        this.f12072f = proxyAuthenticator;
        this.f12073g = proxy;
        this.f12074h = proxySelector;
        w wVar = new w();
        wVar.g(sSLSocketFactory != null ? "https" : "http");
        wVar.d(uriHost);
        wVar.f(i9);
        this.f12075i = wVar.a();
        this.f12076j = cg.b.z(protocols);
        this.f12077k = cg.b.z(connectionSpecs);
    }

    public final boolean a(a that) {
        kotlin.jvm.internal.j.g(that, "that");
        return kotlin.jvm.internal.j.b(this.f12069a, that.f12069a) && kotlin.jvm.internal.j.b(this.f12072f, that.f12072f) && kotlin.jvm.internal.j.b(this.f12076j, that.f12076j) && kotlin.jvm.internal.j.b(this.f12077k, that.f12077k) && kotlin.jvm.internal.j.b(this.f12074h, that.f12074h) && kotlin.jvm.internal.j.b(this.f12073g, that.f12073g) && kotlin.jvm.internal.j.b(this.c, that.c) && kotlin.jvm.internal.j.b(this.d, that.d) && kotlin.jvm.internal.j.b(this.f12071e, that.f12071e) && this.f12075i.f12254e == that.f12075i.f12254e;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (kotlin.jvm.internal.j.b(this.f12075i, aVar.f12075i) && a(aVar)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f12071e) + ((Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((Objects.hashCode(this.f12073g) + ((this.f12074h.hashCode() + ((this.f12077k.hashCode() + ((this.f12076j.hashCode() + ((this.f12072f.hashCode() + ((this.f12069a.hashCode() + dc.a.b(527, 31, this.f12075i.f12258i)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("Address{");
        x xVar = this.f12075i;
        sb2.append(xVar.d);
        sb2.append(':');
        sb2.append(xVar.f12254e);
        sb2.append(", ");
        Proxy proxy = this.f12073g;
        if (proxy != null) {
            str = "proxy=" + proxy;
        } else {
            str = "proxySelector=" + this.f12074h;
        }
        return androidx.view.e.o(sb2, str, '}');
    }
}
