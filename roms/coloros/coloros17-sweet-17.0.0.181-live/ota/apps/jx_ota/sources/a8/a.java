package a8;

import android.util.Base64;
import com.allawn.cryptography.algorithm.AesUtil;
import com.allawn.cryptography.util.KeyUtil;
import java.nio.charset.Charset;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f161a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f162b;
    public static final byte[] c;

    static {
        byte[] encoded;
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance(KeyUtil.AES);
            keyGenerator.init(256);
            encoded = keyGenerator.generateKey().getEncoded();
        } catch (NoSuchAlgorithmException e3) {
            e9.a.k("AcIntercept.Aes", "generateAesSecretKey Exception:" + e3.getMessage());
            e3.printStackTrace();
            encoded = null;
        }
        f162b = encoded;
        try {
            byte[] bArr = new byte[Cipher.getInstance(AesUtil.TRANSFORMATION).getBlockSize()];
            new SecureRandom().nextBytes(bArr);
            c = bArr;
        } catch (NoSuchAlgorithmException e10) {
            e9.a.k("AcIntercept.Aes", "generateAesIv Exception:" + e10.getMessage());
            throw new RuntimeException(e10);
        } catch (NoSuchPaddingException e11) {
            e9.a.k("AcIntercept.Aes", "generateAesIv Exception:" + e11.getMessage());
            throw new RuntimeException(e11);
        }
    }

    public static String a(String str, byte[] bArr, byte[] bArr2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, KeyUtil.AES);
            Cipher cipher = Cipher.getInstance(AesUtil.TRANSFORMATION);
            cipher.init(1, secretKeySpec, new IvParameterSpec(bArr2));
            return Base64.encodeToString(cipher.doFinal(str.getBytes(f161a)), 2);
        } catch (Exception e3) {
            e9.a.k("AcIntercept.Aes", "decrypt encrypt:" + e3.getMessage());
            e3.printStackTrace();
            return null;
        }
    }
}
