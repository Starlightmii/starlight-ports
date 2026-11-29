package defpackage;

import android.util.Base64;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.spec.X509EncodedKeySpec;
import java.util.concurrent.atomic.AtomicLong;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class dd {
    public static final /* synthetic */ int a = 0;

    static {
        new AtomicLong();
    }

    public static bd a(ad adVar) throws NoSuchAlgorithmException {
        bd bdVar = new bd();
        bdVar.a = "TEST_SCENE_1";
        bdVar.b = "AES";
        bdVar.c = 86400;
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        keyGenerator.init(CpioConstants.C_IRUSR);
        bdVar.d = Base64.encodeToString(keyGenerator.generateKey().getEncoded(), 2);
        long jCurrentTimeMillis = System.currentTimeMillis() + ((long) (bdVar.c * TarArchiveEntry.MILLIS_PER_SECOND));
        bdVar.e = String.valueOf(jCurrentTimeMillis);
        bdVar.f = jCurrentTimeMillis;
        return bdVar;
    }

    public static String b(String str, String str2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        Cipher cipher = Cipher.getInstance("RSA/None/OAEPPadding");
        cipher.init(1, KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str2, 2))));
        return Base64.encodeToString(cipher.doFinal(str.getBytes()), 2);
    }
}
