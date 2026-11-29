package a7;

import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f157a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f158b;

    public /* synthetic */ a() {
    }

    public String toString() {
        boolean zContainsAlias;
        switch (this.f157a) {
            case 1:
                StringBuilder sb2 = new StringBuilder("MasterKey{keyAlias=");
                String str = this.f158b;
                sb2.append(str);
                sb2.append(", isKeyStoreBacked=");
                try {
                    KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                    keyStore.load(null);
                    zContainsAlias = keyStore.containsAlias(str);
                    break;
                } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException unused) {
                    zContainsAlias = false;
                }
                sb2.append(zContainsAlias);
                sb2.append("}");
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public a(String str, Object obj) {
        this.f158b = str;
    }
}
