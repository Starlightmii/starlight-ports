package z7;

import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509Certificate;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes.dex */
public final class b implements X509TrustManager {
    @Override // javax.net.ssl.X509TrustManager
    public final void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
    }

    @Override // javax.net.ssl.X509TrustManager
    public final void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        for (X509Certificate x509Certificate : x509CertificateArr) {
            e9.a.G("AcIntercept.RetrofitMgr", "Chain All Count:" + x509CertificateArr.length + ", Subject: " + x509Certificate.getSubjectDN().getName() + ", issuer: " + x509Certificate.getIssuerDN().getName() + ", not before Date: " + x509Certificate.getNotBefore() + ", not after Data: " + x509Certificate.getNotAfter());
            try {
                x509Certificate.checkValidity();
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance("X509");
                trustManagerFactory.init((KeyStore) null);
                for (TrustManager trustManager : trustManagerFactory.getTrustManagers()) {
                    ((X509TrustManager) trustManager).checkServerTrusted(x509CertificateArr, str);
                }
            } catch (KeyStoreException e3) {
                e9.a.k("AcIntercept.RetrofitMgr", "checkServerTrusted error: " + e3.getMessage());
                throw new RuntimeException(e3);
            } catch (NoSuchAlgorithmException e10) {
                e9.a.k("AcIntercept.RetrofitMgr", "checkServerTrusted error: " + e10.getMessage());
                throw new RuntimeException(e10);
            } catch (CertificateExpiredException unused) {
                e9.a.G("AcIntercept.RetrofitMgr", "CertificateExpiredException!!!!!!!!!!!!!!");
                throw new RuntimeException("CertificateExpiredException");
            } catch (CertificateNotYetValidException unused2) {
                e9.a.G("AcIntercept.RetrofitMgr", "CertificateNotYetValidException!!!!!!!!!!!");
                throw new RuntimeException("CertificateNotYetValidException");
            }
        }
    }

    @Override // javax.net.ssl.X509TrustManager
    public final X509Certificate[] getAcceptedIssuers() {
        return new X509Certificate[0];
    }
}
