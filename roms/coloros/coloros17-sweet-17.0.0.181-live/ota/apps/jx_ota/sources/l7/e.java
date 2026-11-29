package l7;

import com.allawn.cryptography.algorithm.AesUtil;
import com.allawn.cryptography.util.KeyUtil;
import com.google.common.reflect.w;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.util.Arrays;
import java.util.List;
import javax.crypto.AEADBadTagException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class e implements c7.d {
    public static final List c = Arrays.asList(64);
    public static final byte[] d = new byte[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f11369e = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f11370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f11371b;

    public e(byte[] bArr) throws InvalidKeyException {
        if (!c.contains(Integer.valueOf(bArr.length))) {
            throw new InvalidKeyException(dc.a.h(new StringBuilder("invalid key size: "), bArr.length, " bytes; key must have 64 bytes"));
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length / 2);
        this.f11371b = Arrays.copyOfRange(bArr, bArr.length / 2, bArr.length);
        this.f11370a = new w(bArrCopyOfRange);
    }

    @Override // c7.d
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length > 2147483631) {
            throw new GeneralSecurityException("plaintext too long");
        }
        Cipher cipher = (Cipher) l.f11381e.a(AesUtil.TRANSFORMATION);
        byte[] bArrC = c(bArr2, bArr);
        byte[] bArr3 = (byte[]) bArrC.clone();
        bArr3[8] = (byte) (bArr3[8] & 127);
        bArr3[12] = (byte) (bArr3[12] & 127);
        cipher.init(1, new SecretKeySpec(this.f11371b, KeyUtil.AES), new IvParameterSpec(bArr3));
        return a8.e.l(bArrC, cipher.doFinal(bArr));
    }

    @Override // c7.d
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 16) {
            throw new GeneralSecurityException("Ciphertext too short.");
        }
        Cipher cipher = (Cipher) l.f11381e.a(AesUtil.TRANSFORMATION);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 16);
        byte[] bArr3 = (byte[]) bArrCopyOfRange.clone();
        bArr3[8] = (byte) (bArr3[8] & 127);
        bArr3[12] = (byte) (bArr3[12] & 127);
        cipher.init(2, new SecretKeySpec(this.f11371b, KeyUtil.AES), new IvParameterSpec(bArr3));
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
        byte[] bArrDoFinal = cipher.doFinal(bArrCopyOfRange2);
        if (bArrCopyOfRange2.length == 0 && bArrDoFinal == null && kotlin.reflect.w.z()) {
            bArrDoFinal = new byte[0];
        }
        if (a8.e.p(bArrCopyOfRange, c(bArr2, bArrDoFinal))) {
            return bArrDoFinal;
        }
        throw new AEADBadTagException("Integrity check failed.");
    }

    public final byte[] c(byte[]... bArr) throws BadPaddingException, IllegalBlockSizeException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArrU;
        int length = bArr.length;
        w wVar = this.f11370a;
        if (length == 0) {
            return wVar.a(16, f11369e);
        }
        byte[] bArrA = wVar.a(16, d);
        for (int i9 = 0; i9 < bArr.length - 1; i9++) {
            byte[] bArr2 = bArr[i9];
            if (bArr2 == null) {
                bArr2 = new byte[0];
            }
            bArrA = a8.e.U(v6.a.o(bArrA), wVar.a(16, bArr2));
        }
        byte[] bArr3 = bArr[bArr.length - 1];
        if (bArr3.length >= 16) {
            if (bArr3.length < bArrA.length) {
                throw new IllegalArgumentException("xorEnd requires a.length >= b.length");
            }
            int length2 = bArr3.length - bArrA.length;
            bArrU = Arrays.copyOf(bArr3, bArr3.length);
            for (int i10 = 0; i10 < bArrA.length; i10++) {
                int i11 = length2 + i10;
                bArrU[i11] = (byte) (bArrU[i11] ^ bArrA[i10]);
            }
        } else {
            if (bArr3.length >= 16) {
                throw new IllegalArgumentException("x must be smaller than a block.");
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr3, 16);
            bArrCopyOf[bArr3.length] = -128;
            bArrU = a8.e.U(bArrCopyOf, v6.a.o(bArrA));
        }
        return wVar.a(16, bArrU);
    }
}
