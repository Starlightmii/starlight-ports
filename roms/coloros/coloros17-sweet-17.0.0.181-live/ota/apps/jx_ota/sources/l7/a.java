package l7;

import com.allawn.cryptography.util.KeyUtil;
import com.allawn.cryptography.util.cbor.CborTagType;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class a implements n {
    public static final a8.b d = new a8.b(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SecretKeySpec f11360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11361b;
    public final int c;

    public a(byte[] bArr, int i9) throws GeneralSecurityException {
        s.a(bArr.length);
        this.f11360a = new SecretKeySpec(bArr, KeyUtil.AES);
        int blockSize = ((Cipher) d.get()).getBlockSize();
        this.c = blockSize;
        if (i9 < 12 || i9 > blockSize) {
            throw new GeneralSecurityException("invalid IV size");
        }
        this.f11361b = i9;
    }

    @Override // l7.n
    public final byte[] a(byte[] bArr) throws GeneralSecurityException {
        int length = bArr.length;
        int i9 = this.f11361b;
        if (length > CborTagType.MAX_VALUE - i9) {
            throw new GeneralSecurityException("plaintext length can not exceed " + (CborTagType.MAX_VALUE - i9));
        }
        byte[] bArr2 = new byte[bArr.length + i9];
        byte[] bArrA = r.a(i9);
        System.arraycopy(bArrA, 0, bArr2, 0, i9);
        c(bArr, 0, bArr.length, bArr2, this.f11361b, bArrA, true);
        return bArr2;
    }

    @Override // l7.n
    public final byte[] b(byte[] bArr) throws GeneralSecurityException {
        int length = bArr.length;
        int i9 = this.f11361b;
        if (length < i9) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArr2 = new byte[i9];
        System.arraycopy(bArr, 0, bArr2, 0, i9);
        int length2 = bArr.length;
        int i10 = this.f11361b;
        byte[] bArr3 = new byte[length2 - i10];
        c(bArr, i10, bArr.length - i10, bArr3, 0, bArr2, false);
        return bArr3;
    }

    public final void c(byte[] bArr, int i9, int i10, byte[] bArr2, int i11, byte[] bArr3, boolean z10) throws GeneralSecurityException {
        Cipher cipher = (Cipher) d.get();
        byte[] bArr4 = new byte[this.c];
        System.arraycopy(bArr3, 0, bArr4, 0, this.f11361b);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr4);
        SecretKeySpec secretKeySpec = this.f11360a;
        if (z10) {
            cipher.init(1, secretKeySpec, ivParameterSpec);
        } else {
            cipher.init(2, secretKeySpec, ivParameterSpec);
        }
        if (cipher.doFinal(bArr, i9, i10, bArr2, i11) != i10) {
            throw new GeneralSecurityException("stored output's length does not match input's length");
        }
    }
}
