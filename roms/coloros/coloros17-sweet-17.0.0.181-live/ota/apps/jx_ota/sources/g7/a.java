package g7;

import android.security.keystore.KeyGenParameterSpec;
import android.util.Log;
import com.allawn.cryptography.util.KeyUtil;
import d7.b;
import fa.j;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.util.Arrays;
import javax.crypto.KeyGenerator;
import l7.r;
import l7.s;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f9154b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public KeyStore f9155a = (KeyStore) new j(7).f8911b;

    public static void a(String str) {
        if (new a().c(str)) {
            throw new IllegalArgumentException(dc.a.u("cannot generate a new key ", str, " because it already exists; please delete it with deleteKey() and try again"));
        }
        String strB = s.b(str);
        KeyGenerator keyGenerator = KeyGenerator.getInstance(KeyUtil.AES, "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder(strB, 3).setKeySize(256).setBlockModes("GCM").setEncryptionPaddings("NoPadding").build());
        keyGenerator.generateKey();
    }

    public final synchronized b b(String str) {
        b bVar;
        bVar = new b(s.b(str), this.f9155a);
        byte[] bArrA = r.a(10);
        byte[] bArr = new byte[0];
        if (!Arrays.equals(bArrA, bVar.b(bVar.a(bArrA, bArr), bArr))) {
            throw new KeyStoreException("cannot use Android Keystore: encryption/decryption of non-empty message and empty aad returns an incorrect result");
        }
        return bVar;
    }

    public final synchronized boolean c(String str) {
        String strB;
        strB = s.b(str);
        try {
        } catch (NullPointerException unused) {
            Log.w("a", "Keystore is temporarily unavailable, wait 20ms, reinitialize Keystore and try again.");
            try {
                Thread.sleep(20L);
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                this.f9155a = keyStore;
                keyStore.load(null);
            } catch (IOException e3) {
                throw new GeneralSecurityException(e3);
            } catch (InterruptedException unused2) {
            }
            return this.f9155a.containsAlias(strB);
        }
        return this.f9155a.containsAlias(strB);
    }
}
