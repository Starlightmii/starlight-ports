package p000if;

import android.content.Context;
import android.util.Base64;
import com.allawn.cryptography.util.KeyUtil;
import com.customer.feedback.sdk.R;
import com.customer.feedback.sdk.util.LogUtil;
import hg.k;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static PublicKey f9966a;

    public static synchronized String a(Context context, String str) {
        String strB;
        strB = "";
        try {
            try {
                if (f9966a == null) {
                    try {
                        f9966a = KeyFactory.getInstance(KeyUtil.RSA).generatePublic(new X509EncodedKeySpec(Base64.decode(k.f9727f == 0 ? context.getString(R.string.new_feedback_public_key) : context.getString(R.string.new_feedback_public_key_test), 0)));
                    } catch (NoSuchAlgorithmException unused) {
                        throw new IOException("无此算法");
                    } catch (InvalidKeySpecException unused2) {
                        throw new IOException("公钥非法");
                    }
                }
                strB = b(str, f9966a);
            } catch (Exception e3) {
                LogUtil.e("NewRsaUtil", "exceptionInfo：" + e3);
            }
        } catch (Throwable th) {
            throw th;
        }
        return strB;
    }

    public static String b(String str, PublicKey publicKey) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, IOException {
        Cipher cipher = Cipher.getInstance("RSA/None/OAEPPadding");
        cipher.init(1, publicKey);
        int length = str.getBytes().length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i9 = 0;
        int i10 = 0;
        while (true) {
            int i11 = length - i9;
            if (i11 <= 0) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return Base64.encodeToString(byteArray, 2);
            }
            byte[] bArrDoFinal = i11 > 245 ? cipher.doFinal(str.getBytes(), i9, 245) : cipher.doFinal(str.getBytes(), i9, i11);
            byteArrayOutputStream.write(bArrDoFinal, 0, bArrDoFinal.length);
            i10++;
            i9 = i10 * 245;
        }
    }
}
