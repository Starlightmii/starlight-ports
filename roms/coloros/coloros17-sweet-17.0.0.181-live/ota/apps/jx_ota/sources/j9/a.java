package j9;

import com.allawn.cryptography.util.KeyUtil;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a8.b f10403a = new a8.b(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final SecureRandom f10404b = new SecureRandom();
    public static final a8.b c = new a8.b(5);

    public static byte[] a(String str, byte[] bArr) throws BadPaddingException, IllegalBlockSizeException, InvalidKeyException, InvalidAlgorithmParameterException, ShortBufferException {
        if (bArr == null || bArr.length <= 16) {
            throw new IllegalArgumentException("CryptoHelper: encrypted blob is null or too short");
        }
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("CryptoHelper: key must not be null or empty");
        }
        byte[] bArr2 = (byte[]) c.get();
        System.arraycopy(bArr, 0, bArr2, 0, 16);
        int length = bArr.length - 16;
        Cipher cipher = (Cipher) f10403a.get();
        cipher.init(2, c(str), new IvParameterSpec(bArr2));
        byte[] bArr3 = new byte[length];
        cipher.doFinal(bArr, 16, length, bArr3, 0);
        return bArr3;
    }

    public static byte[] b(String str, byte[] bArr) throws BadPaddingException, IllegalBlockSizeException, InvalidKeyException, InvalidAlgorithmParameterException, ShortBufferException {
        if (bArr == null) {
            return null;
        }
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("CryptoHelper: key must not be null or empty");
        }
        byte[] bArr2 = (byte[]) c.get();
        f10404b.nextBytes(bArr2);
        Cipher cipher = (Cipher) f10403a.get();
        cipher.init(1, c(str), new IvParameterSpec(bArr2));
        byte[] bArr3 = new byte[bArr.length + 16];
        System.arraycopy(bArr2, 0, bArr3, 0, 16);
        cipher.doFinal(bArr, 0, bArr.length, bArr3, 16);
        return bArr3;
    }

    public static SecretKeySpec c(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        byte[] bArr = new byte[16];
        for (int i9 = 0; i9 < bytes.length && i9 < 16; i9++) {
            bArr[i9] = bytes[i9];
        }
        return new SecretKeySpec(bArr, KeyUtil.AES);
    }
}
