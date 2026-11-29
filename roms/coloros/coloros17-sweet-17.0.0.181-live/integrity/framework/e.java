package k;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.KeyStoreSpi;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.Enumeration;
import java.util.Locale;

/* JADX INFO: loaded from: /home/starlight/rom-work/v176/native/framework/dex/classes.dex */
public final class e extends KeyStoreSpi {
    public final KeyStoreSpi a;
    public final boolean b;

    public e(Provider provider, boolean z) {
        this.b = z;
        KeyStoreSpi keyStoreSpi = null;
        try {
            Provider.Service service = provider.getService("KeyStore", "AndroidKeyStore");
            if (service != null) {
                Object objNewInstance = service.newInstance(null);
                if (objNewInstance instanceof KeyStoreSpi) {
                    keyStoreSpi = (KeyStoreSpi) objNewInstance;
                }
            }
        } catch (Throwable th) {
            Log.e("CosKeybox", "Failed to instantiate delegate AndroidKeyStoreSpi", th);
        }
        if (keyStoreSpi == null) {
            throw new IllegalStateException("Missing delegate AndroidKeyStoreSpi");
        }
        this.a = keyStoreSpi;
    }

    @Override // java.security.KeyStoreSpi
    public final Key engineGetKey(String str, char[] cArr) {
        return this.a.engineGetKey(str, cArr);
    }

    @Override // java.security.KeyStoreSpi
    public final Certificate engineGetCertificate(String str) {
        Certificate[] certificateArrEngineGetCertificateChain;
        if (d.a != 2 && d.q() != null && (certificateArrEngineGetCertificateChain = engineGetCertificateChain(str)) != null && certificateArrEngineGetCertificateChain.length > 0) {
            return certificateArrEngineGetCertificateChain[0];
        }
        return this.a.engineGetCertificate(str);
    }

    @Override // java.security.KeyStoreSpi
    public final Certificate[] engineGetCertificateChain(String str) {
        if (d.a == 2) {
            return this.a.engineGetCertificateChain(str);
        }
        if (d.q() == null && this.b) {
            try {
                if (!"com.google.android.gms.unstable".equals(Class.forName("android.app.Application").getMethod("getProcessName", null).invoke(null, null))) {
                    for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                        if (!stackTraceElement.toString().toLowerCase(Locale.ROOT).contains("droidguard")) {
                        }
                    }
                }
            } catch (Throwable unused) {
            }
            throw new UnsupportedOperationException("AndroidKeyStore blocked for DroidGuard without keybox");
        }
        Certificate[] certificateArrEngineGetCertificateChain = this.a.engineGetCertificateChain(str);
        if (certificateArrEngineGetCertificateChain == null || certificateArrEngineGetCertificateChain.length == 0 || d.q() == null || certificateArrEngineGetCertificateChain.length == 0 || !(certificateArrEngineGetCertificateChain[0] instanceof X509Certificate)) {
            return certificateArrEngineGetCertificateChain;
        }
        try {
            c cVarJ = d.j();
            if (cVarJ == null) {
                return certificateArrEngineGetCertificateChain;
            }
            Certificate[] certificateArrP = d.p(certificateArrEngineGetCertificateChain, cVarJ);
            if (certificateArrP != certificateArrEngineGetCertificateChain) {
                Log.i("CosKeybox", "Re-signed attestation chain len=" + certificateArrP.length);
            }
            return certificateArrP;
        } catch (Throwable th) {
            Log.e("CosKeybox", "Failed to resign attestation chain", th);
            return certificateArrEngineGetCertificateChain;
        }
    }

    @Override // java.security.KeyStoreSpi
    public final Date engineGetCreationDate(String str) {
        return this.a.engineGetCreationDate(str);
    }

    @Override // java.security.KeyStoreSpi
    public final void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) throws KeyStoreException {
        this.a.engineSetKeyEntry(str, key, cArr, certificateArr);
    }

    @Override // java.security.KeyStoreSpi
    public final void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) throws KeyStoreException {
        this.a.engineSetKeyEntry(str, bArr, certificateArr);
    }

    @Override // java.security.KeyStoreSpi
    public final void engineSetCertificateEntry(String str, Certificate certificate) throws KeyStoreException {
        this.a.engineSetCertificateEntry(str, certificate);
    }

    @Override // java.security.KeyStoreSpi
    public final void engineDeleteEntry(String str) throws KeyStoreException {
        this.a.engineDeleteEntry(str);
    }

    @Override // java.security.KeyStoreSpi
    public final Enumeration engineAliases() {
        return this.a.engineAliases();
    }

    @Override // java.security.KeyStoreSpi
    public final boolean engineContainsAlias(String str) {
        return this.a.engineContainsAlias(str);
    }

    @Override // java.security.KeyStoreSpi
    public final int engineSize() {
        return this.a.engineSize();
    }

    @Override // java.security.KeyStoreSpi
    public final boolean engineIsKeyEntry(String str) {
        return this.a.engineIsKeyEntry(str);
    }

    @Override // java.security.KeyStoreSpi
    public final boolean engineIsCertificateEntry(String str) {
        return this.a.engineIsCertificateEntry(str);
    }

    @Override // java.security.KeyStoreSpi
    public final String engineGetCertificateAlias(Certificate certificate) {
        return this.a.engineGetCertificateAlias(certificate);
    }

    @Override // java.security.KeyStoreSpi
    public final void engineStore(OutputStream outputStream, char[] cArr) throws NoSuchAlgorithmException, IOException, CertificateException {
        this.a.engineStore(outputStream, cArr);
    }

    @Override // java.security.KeyStoreSpi
    public final void engineStore(KeyStore.LoadStoreParameter loadStoreParameter) throws NoSuchAlgorithmException, IOException, CertificateException {
        this.a.engineStore(loadStoreParameter);
    }

    @Override // java.security.KeyStoreSpi
    public final void engineLoad(InputStream inputStream, char[] cArr) throws NoSuchAlgorithmException, IOException, CertificateException {
        this.a.engineLoad(inputStream, cArr);
    }

    @Override // java.security.KeyStoreSpi
    public final void engineLoad(KeyStore.LoadStoreParameter loadStoreParameter) throws NoSuchAlgorithmException, IOException, CertificateException {
        this.a.engineLoad(loadStoreParameter);
    }

    @Override // java.security.KeyStoreSpi
    public final void engineSetEntry(String str, KeyStore.Entry entry, KeyStore.ProtectionParameter protectionParameter) throws KeyStoreException {
        this.a.engineSetEntry(str, entry, protectionParameter);
    }
}
