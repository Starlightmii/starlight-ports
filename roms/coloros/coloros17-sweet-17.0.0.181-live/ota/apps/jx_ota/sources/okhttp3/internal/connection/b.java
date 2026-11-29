package okhttp3.internal.connection;

import androidx.appcompat.widget.l3;
import java.net.UnknownServiceException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f12132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12133b;
    public boolean c;
    public boolean d;

    public b(List connectionSpecs) {
        kotlin.jvm.internal.j.g(connectionSpecs, "connectionSpecs");
        this.f12132a = connectionSpecs;
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [java.io.Serializable, java.lang.String[]] */
    public final okhttp3.k a(SSLSocket sSLSocket) throws UnknownServiceException {
        okhttp3.k kVar;
        int i9;
        boolean z10;
        String[] cipherSuitesIntersection;
        String[] tlsVersionsIntersection;
        int i10 = this.f12133b;
        List list = this.f12132a;
        int size = list.size();
        while (true) {
            if (i10 >= size) {
                kVar = null;
                break;
            }
            kVar = (okhttp3.k) list.get(i10);
            if (kVar.b(sSLSocket)) {
                this.f12133b = i10 + 1;
                break;
            }
            i10++;
        }
        if (kVar == null) {
            StringBuilder sb2 = new StringBuilder("Unable to find acceptable protocols. isFallback=");
            sb2.append(this.d);
            sb2.append(", modes=");
            sb2.append(list);
            sb2.append(", supported protocols=");
            String[] enabledProtocols = sSLSocket.getEnabledProtocols();
            kotlin.jvm.internal.j.d(enabledProtocols);
            String string = Arrays.toString(enabledProtocols);
            kotlin.jvm.internal.j.f(string, "toString(this)");
            sb2.append(string);
            throw new UnknownServiceException(sb2.toString());
        }
        int i11 = this.f12133b;
        int size2 = list.size();
        while (true) {
            i9 = 0;
            if (i11 >= size2) {
                z10 = false;
                break;
            }
            if (((okhttp3.k) list.get(i11)).b(sSLSocket)) {
                z10 = true;
                break;
            }
            i11++;
        }
        this.c = z10;
        boolean z11 = this.d;
        String[] strArr = kVar.c;
        if (strArr != null) {
            String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
            kotlin.jvm.internal.j.f(enabledCipherSuites, "sslSocket.enabledCipherSuites");
            cipherSuitesIntersection = cg.b.q(enabledCipherSuites, strArr, okhttp3.i.c);
        } else {
            cipherSuitesIntersection = sSLSocket.getEnabledCipherSuites();
        }
        ?? r6 = kVar.d;
        if (r6 != 0) {
            String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
            kotlin.jvm.internal.j.f(enabledProtocols2, "sslSocket.enabledProtocols");
            tlsVersionsIntersection = cg.b.q(enabledProtocols2, r6, mf.a.f11631b);
        } else {
            tlsVersionsIntersection = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        kotlin.jvm.internal.j.f(supportedCipherSuites, "supportedCipherSuites");
        androidx.constraintlayout.motion.widget.d dVar = okhttp3.i.c;
        byte[] bArr = cg.b.f2947a;
        int length = supportedCipherSuites.length;
        while (true) {
            if (i9 >= length) {
                i9 = -1;
                break;
            }
            if (dVar.compare(supportedCipherSuites[i9], "TLS_FALLBACK_SCSV") == 0) {
                break;
            }
            i9++;
        }
        if (z11 && i9 != -1) {
            kotlin.jvm.internal.j.f(cipherSuitesIntersection, "cipherSuitesIntersection");
            String str = supportedCipherSuites[i9];
            kotlin.jvm.internal.j.f(str, "supportedCipherSuites[indexOfFallbackScsv]");
            Object[] objArrCopyOf = Arrays.copyOf(cipherSuitesIntersection, cipherSuitesIntersection.length + 1);
            kotlin.jvm.internal.j.f(objArrCopyOf, "copyOf(this, newSize)");
            cipherSuitesIntersection = (String[]) objArrCopyOf;
            cipherSuitesIntersection[cipherSuitesIntersection.length - 1] = str;
        }
        l3 l3Var = new l3();
        l3Var.f807a = kVar.f12205a;
        l3Var.c = strArr;
        l3Var.d = r6;
        l3Var.f808b = kVar.f12206b;
        kotlin.jvm.internal.j.f(cipherSuitesIntersection, "cipherSuitesIntersection");
        l3Var.b((String[]) Arrays.copyOf(cipherSuitesIntersection, cipherSuitesIntersection.length));
        kotlin.jvm.internal.j.f(tlsVersionsIntersection, "tlsVersionsIntersection");
        l3Var.d((String[]) Arrays.copyOf(tlsVersionsIntersection, tlsVersionsIntersection.length));
        okhttp3.k kVarA = l3Var.a();
        if (kVarA.c() != null) {
            sSLSocket.setEnabledProtocols(kVarA.d);
        }
        if (kVarA.a() != null) {
            sSLSocket.setEnabledCipherSuites(kVarA.c);
        }
        return kVar;
    }
}
