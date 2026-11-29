package l7;

import com.allawn.cryptography.util.KeyUtil;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes.dex */
public final class d implements c7.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a8.b f11367b = new a8.b(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SecretKeySpec f11368a;

    public d(byte[] bArr) throws InvalidAlgorithmParameterException {
        s.a(bArr.length);
        this.f11368a = new SecretKeySpec(bArr, KeyUtil.AES);
    }

    public static AlgorithmParameterSpec c(int i9, byte[] bArr) {
        int i10;
        if (w.z()) {
            try {
                i10 = Class.forName("android.os.Build$VERSION").getDeclaredField("SDK_INT").getInt(null);
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
                i10 = -1;
            }
            if (i10 <= 19) {
                return new IvParameterSpec(bArr, 0, i9);
            }
        }
        return new GCMParameterSpec(128, bArr, 0, i9);
    }

    @Override // c7.a
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length > 2147483619) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[bArr.length + 28];
        byte[] bArrA = r.a(12);
        System.arraycopy(bArrA, 0, bArr3, 0, 12);
        AlgorithmParameterSpec algorithmParameterSpecC = c(bArrA.length, bArrA);
        a8.b bVar = f11367b;
        ((Cipher) bVar.get()).init(1, this.f11368a, algorithmParameterSpecC);
        if (bArr2 != null && bArr2.length != 0) {
            ((Cipher) bVar.get()).updateAAD(bArr2);
        }
        int iDoFinal = ((Cipher) bVar.get()).doFinal(bArr, 0, bArr.length, bArr3, 12);
        if (iDoFinal == bArr.length + 16) {
            return bArr3;
        }
        throw new GeneralSecurityException(androidx.view.e.h(iDoFinal - bArr.length, "encryption failed; GCM tag must be 16 bytes, but got only ", " bytes"));
    }

    @Override // c7.a
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        AlgorithmParameterSpec algorithmParameterSpecC = c(12, bArr);
        a8.b bVar = f11367b;
        ((Cipher) bVar.get()).init(2, this.f11368a, algorithmParameterSpecC);
        if (bArr2 != null && bArr2.length != 0) {
            ((Cipher) bVar.get()).updateAAD(bArr2);
        }
        return ((Cipher) bVar.get()).doFinal(bArr, 12, bArr.length - 12);
    }
}
