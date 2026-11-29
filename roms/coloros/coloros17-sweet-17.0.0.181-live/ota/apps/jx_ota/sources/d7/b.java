package d7;

import android.util.Log;
import c7.k;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.ProviderException;
import java.util.Arrays;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8483a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8484b;

    public b(sd.a aVar) {
        this.f8484b = aVar;
    }

    @Override // c7.a
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        switch (this.f8483a) {
            case 0:
                sd.a aVar = (sd.a) this.f8484b;
                return a8.e.l(((k) aVar.f13068b).a(), ((c7.a) ((k) aVar.f13068b).f2753a).a(bArr, bArr2));
            default:
                try {
                    return d(bArr, bArr2);
                } catch (GeneralSecurityException | ProviderException e3) {
                    Log.w("b", "encountered a potentially transient KeyStore error, will wait and retry", e3);
                    try {
                        Thread.sleep((int) (Math.random() * 100.0d));
                        break;
                    } catch (InterruptedException unused) {
                    }
                    return d(bArr, bArr2);
                }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007b  */
    @Override // c7.a
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        Iterator it;
        byte[] bArrB;
        switch (this.f8483a) {
            case 0:
                int length = bArr.length;
                sd.a aVar = (sd.a) this.f8484b;
                if (length <= 5) {
                    it = aVar.a(c7.c.f2744a).iterator();
                    while (it.hasNext()) {
                        bArrB = ((c7.a) ((k) it.next()).f2753a).b(bArr, bArr2);
                    }
                    throw new GeneralSecurityException("decryption failed");
                }
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 5);
                byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, 5, bArr.length);
                Iterator it2 = aVar.a(bArrCopyOfRange).iterator();
                while (it2.hasNext()) {
                    try {
                        bArrB = ((c7.a) ((k) it2.next()).f2753a).b(bArrCopyOfRange2, bArr2);
                    } catch (GeneralSecurityException e3) {
                        c.f8485a.info("ciphertext prefix matches a key, but cannot decrypt: " + e3.toString());
                    }
                }
                it = aVar.a(c7.c.f2744a).iterator();
                while (it.hasNext()) {
                    try {
                        bArrB = ((c7.a) ((k) it.next()).f2753a).b(bArr, bArr2);
                    } catch (GeneralSecurityException unused) {
                    }
                }
                throw new GeneralSecurityException("decryption failed");
                return bArrB;
            default:
                try {
                    return c(bArr, bArr2);
                } catch (GeneralSecurityException | ProviderException e10) {
                    Log.w("b", "encountered a potentially transient KeyStore error, will wait and retry", e10);
                    try {
                        Thread.sleep((int) (Math.random() * 100.0d));
                        break;
                    } catch (InterruptedException unused2) {
                    }
                    return c(bArr, bArr2);
                }
        }
    }

    public byte[] c(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, bArr, 0, 12);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, (SecretKey) this.f8484b, gCMParameterSpec);
        cipher.updateAAD(bArr2);
        return cipher.doFinal(bArr, 12, bArr.length - 12);
    }

    public byte[] d(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length > 2147483619) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[bArr.length + 28];
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, (SecretKey) this.f8484b);
        cipher.updateAAD(bArr2);
        cipher.doFinal(bArr, 0, bArr.length, bArr3, 12);
        System.arraycopy(cipher.getIV(), 0, bArr3, 0, 12);
        return bArr3;
    }

    public b(String str, KeyStore keyStore) throws InvalidKeyException {
        SecretKey secretKey = (SecretKey) keyStore.getKey(str, null);
        this.f8484b = secretKey;
        if (secretKey == null) {
            throw new InvalidKeyException(androidx.view.e.D("Keystore cannot load the key with ID: ", str));
        }
    }
}
