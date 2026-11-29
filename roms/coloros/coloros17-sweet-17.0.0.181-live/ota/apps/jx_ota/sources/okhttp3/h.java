package okhttp3;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes2.dex */
public final class h {
    public static final h c = new h(kotlin.collections.n.N0(new ArrayList()), null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f12108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final lg.c f12109b;

    public h(Set pins, lg.c cVar) {
        kotlin.jvm.internal.j.g(pins, "pins");
        this.f12108a = pins;
        this.f12109b = cVar;
    }

    public final void a(final String hostname, final List peerCertificates) throws SSLPeerUnverifiedException {
        kotlin.jvm.internal.j.g(hostname, "hostname");
        kotlin.jvm.internal.j.g(peerCertificates, "peerCertificates");
        b(hostname, new sf.a() { // from class: okhttp3.CertificatePinner$check$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final List<X509Certificate> mo43invoke() {
                lg.c cVar = this.this$0.f12109b;
                List<Certificate> listA = cVar != null ? cVar.a(hostname, peerCertificates) : peerCertificates;
                ArrayList arrayList = new ArrayList(kotlin.collections.p.u0(listA));
                for (Certificate certificate : listA) {
                    kotlin.jvm.internal.j.e(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                    arrayList.add((X509Certificate) certificate);
                }
                return arrayList;
            }
        });
    }

    public final void b(String hostname, sf.a aVar) throws SSLPeerUnverifiedException {
        kotlin.jvm.internal.j.g(hostname, "hostname");
        EmptyList emptyList = EmptyList.INSTANCE;
        Iterator it = this.f12108a.iterator();
        if (it.hasNext()) {
            throw androidx.view.e.e(it);
        }
        if (emptyList.isEmpty()) {
            return;
        }
        List<X509Certificate> list = (List) aVar.mo43invoke();
        for (X509Certificate x509Certificate : list) {
            Iterator it2 = emptyList.iterator();
            if (it2.hasNext()) {
                throw androidx.view.e.e(it2);
            }
        }
        StringBuilder sb2 = new StringBuilder("Certificate pinning failure!\n  Peer certificate chain:");
        for (X509Certificate x509Certificate2 : list) {
            sb2.append("\n    ");
            sb2.append(g.a(x509Certificate2));
            sb2.append(": ");
            sb2.append(x509Certificate2.getSubjectDN().getName());
        }
        sb2.append("\n  Pinned certificates for ");
        sb2.append(hostname);
        sb2.append(":");
        Iterator it3 = emptyList.iterator();
        while (it3.hasNext()) {
            if (it3.next() != null) {
                throw new ClassCastException();
            }
            sb2.append("\n    null");
        }
        String string = sb2.toString();
        kotlin.jvm.internal.j.f(string, "StringBuilder().apply(builderAction).toString()");
        throw new SSLPeerUnverifiedException(string);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (kotlin.jvm.internal.j.b(hVar.f12108a, this.f12108a) && kotlin.jvm.internal.j.b(hVar.f12109b, this.f12109b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f12108a.hashCode() + 1517) * 41;
        lg.c cVar = this.f12109b;
        return iHashCode + (cVar != null ? cVar.hashCode() : 0);
    }
}
