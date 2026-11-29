package lg;

import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.j;
import kotlin.text.o;
import kotlin.text.v;
import okio.Utf8;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements HostnameVerifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f11467a = new d();

    public static List a(X509Certificate x509Certificate, int i9) {
        Object obj;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return EmptyList.INSTANCE;
            }
            ArrayList arrayList = new ArrayList();
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && j.b(list.get(0), Integer.valueOf(i9)) && (obj = list.get(1)) != null) {
                    arrayList.add((String) obj);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return EmptyList.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0111  */
    public static boolean b(X509Certificate x509Certificate, String host) {
        boolean zB;
        int length;
        j.g(host, "host");
        byte[] bArr = cg.b.f2947a;
        if (cg.b.f2950f.matches(host)) {
            String strE0 = e9.a.e0(host);
            List listA = a(x509Certificate, 7);
            if (!(listA instanceof Collection) || !listA.isEmpty()) {
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    if (j.b(strE0, e9.a.e0((String) it.next()))) {
                        return true;
                    }
                }
            }
        } else {
            if (host.length() == ((int) Utf8.size$default(host, 0, 0, 3, null))) {
                Locale US = Locale.US;
                j.f(US, "US");
                host = host.toLowerCase(US);
                j.f(host, "this as java.lang.String).toLowerCase(locale)");
            }
            List<String> listA2 = a(x509Certificate, 2);
            if (!(listA2 instanceof Collection) || !listA2.isEmpty()) {
                for (String lowerCase : listA2) {
                    if (host.length() == 0 || v.U(host, ".", false) || v.N(host, "..", false) || lowerCase == null || lowerCase.length() == 0 || v.U(lowerCase, ".", false) || v.N(lowerCase, "..", false)) {
                        zB = false;
                    } else {
                        String strConcat = !v.N(host, ".", false) ? host.concat(".") : host;
                        if (!v.N(lowerCase, ".", false)) {
                            lowerCase = lowerCase.concat(".");
                        }
                        if (lowerCase.length() == ((int) Utf8.size$default(lowerCase, 0, 0, 3, null))) {
                            Locale US2 = Locale.US;
                            j.f(US2, "US");
                            lowerCase = lowerCase.toLowerCase(US2);
                            j.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                        }
                        if (!o.a0(lowerCase, "*")) {
                            zB = j.b(strConcat, lowerCase);
                        } else if (!v.U(lowerCase, "*.", false) || o.e0(lowerCase, '*', 1, false, 4) != -1 || strConcat.length() < lowerCase.length() || "*.".equals(lowerCase)) {
                            zB = false;
                        } else {
                            String strSubstring = lowerCase.substring(1);
                            j.f(strSubstring, "this as java.lang.String).substring(startIndex)");
                            if (v.N(strConcat, strSubstring, false) && ((length = strConcat.length() - strSubstring.length()) <= 0 || o.j0(strConcat, '.', length - 1, 4) == -1)) {
                                zB = true;
                            } else {
                                zB = false;
                            }
                        }
                    }
                    if (zB) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String host, SSLSession session) {
        j.g(host, "host");
        j.g(session, "session");
        if (!(host.length() == ((int) Utf8.size$default(host, 0, 0, 3, null)))) {
            return false;
        }
        try {
            Certificate certificate = session.getPeerCertificates()[0];
            j.e(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            return b((X509Certificate) certificate, host);
        } catch (SSLException unused) {
            return false;
        }
    }
}
