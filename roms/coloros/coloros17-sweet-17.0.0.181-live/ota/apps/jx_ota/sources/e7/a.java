package e7;

import a8.b;
import androidx.view.e;
import com.allawn.cryptography.util.KeyUtil;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.reflect.w;
import l7.r;
import l7.s;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c7.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f8704b = new b(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SecretKeySpec f8705a;

    public a(byte[] bArr) throws InvalidAlgorithmParameterException {
        s.a(bArr.length);
        this.f8705a = new SecretKeySpec(bArr, KeyUtil.AES);
    }

    public static AlgorithmParameterSpec c(int i9, byte[] bArr) throws GeneralSecurityException {
        try {
            Class.forName("javax.crypto.spec.GCMParameterSpec");
            return new GCMParameterSpec(128, bArr, 0, i9);
        } catch (ClassNotFoundException unused) {
            if (w.z()) {
                return new IvParameterSpec(bArr, 0, i9);
            }
            throw new GeneralSecurityException("cannot use AES-GCM: javax.crypto.spec.GCMParameterSpec not found");
        }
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
        b bVar = f8704b;
        ((Cipher) bVar.get()).init(1, this.f8705a, algorithmParameterSpecC);
        if (bArr2 != null && bArr2.length != 0) {
            ((Cipher) bVar.get()).updateAAD(bArr2);
        }
        int iDoFinal = ((Cipher) bVar.get()).doFinal(bArr, 0, bArr.length, bArr3, 12);
        if (iDoFinal == bArr.length + 16) {
            return bArr3;
        }
        throw new GeneralSecurityException(e.h(iDoFinal - bArr.length, "encryption failed; GCM tag must be 16 bytes, but got only ", " bytes"));
    }

    @Override // c7.a
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        AlgorithmParameterSpec algorithmParameterSpecC = c(12, bArr);
        b bVar = f8704b;
        ((Cipher) bVar.get()).init(2, this.f8705a, algorithmParameterSpecC);
        if (bArr2 != null && bArr2.length != 0) {
            ((Cipher) bVar.get()).updateAAD(bArr2);
        }
        return ((Cipher) bVar.get()).doFinal(bArr, 12, bArr.length - 12);
    }
}
