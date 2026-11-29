package com.oplus.pantanal.plugin;

import android.os.SystemClock;
import android.util.Base64;
import com.heytap.log.a;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.Oh;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes.dex */
public final class DigestUtils {
    private static final String ALGORITHM_SHA256 = "SHA-256";
    private static final int BUFFER_SIZE = 4096;
    private static final String HEX_CHARS = "0123456789abcdef";
    private static final int HEX_HIGH_MASK = 240;
    private static final int HEX_LOW_MASK = 15;
    private static final int HEX_MASK_BITS = 4;
    public static final DigestUtils INSTANCE = new DigestUtils();
    private static final String PRIVATE_KEY_STRING = "MIICdwIBADANBgkqhkiG9w0BAQEFAASCAmEwggJdAgEAAoGBAIRHKJNUUMGluDeasHRyL6e3bL3NS7NHnqoo9VrWZi9P8UqBziutFigzg8ShuYyYkqbdM87lSKnua6G3lKk+3i5/j3KGE+a6SHXqG8aGpL2lwEy7xsZHm47Si6HThtyxaw7MsL3HevllwpDUNTt85aMgd2IulfUAvthZzsUocNpdAgMBAAECgYALKFVr1/jX3LqlNg8cQ2VxqC8r810nSis//yRy/RKxevTHbBuP45Gy4mWC+IFGMrhsCsyL7xsp+kpp4apQfFURR9P08opAZIMow6ag5B4ppgBmfTu3Chow632ptM+3eCOT5lET/NjEerWbJlS0nzPPE5XJXdoFtdoMYvkBin1uoQJBAMnTw8BT5RLfdFSX8Z7/O9c7MDhhLE1Xc5B6mEH2SfO7nwD5ecgHSRFKCozATF6nDxPil+ASZuu/5xZvtFvLoQcCQQCnyG2jVSxQ7KbfRKPf6QmUQpaCjckhG/R3HEgQkpkLtwealRMw4C1j7y0upDfr1uyfEKvCUQFOblo/C96ffqR7AkEAoUsqmo6xeHa6Ckzv3UhO84Aq1jPaaujjw2gmPDju+ulLdkTp7VDdNQL+EWQw5EgQRa0GAR3TwL45mPWmpuHCiwJBAJvAFe7KMSJKHLojuNAxPuAvVBKLVgrzLWOokEk6HPJgDKH2AuObJuee7l1euj6mu+8JBbiTg9fv3ryp4xZB9KMCQESs8Ita9k8tOBGehIPf7Jg+02+EAU/dGblt10oYIKRxr7qPkNPkMdr/1T934Py/HDDyZvKi8wM8ZjsSd8E9hSw=";
    private static final String PUBLIC_KEY_STRING = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCRQ+6nTqMd+KQybI1rgCshl+kE79RAd6lsPvw8EXsW814wI0fNj4APoy7lMovhyebIJk7VVHKeOyRoENtMHcUty3i1eYQ94CBbXpmOovYa6xG/16a3vO1tyaA8/GDJrQLHo/CgNbzko8hZF1kGrO5zc4jcZweKdiMQB2pl+DN2owIDAQAB";
    private static final String RSA_OAEP_PADDING = "RSA/ECB/OAEPPadding";
    private static final String RSA_PK_PADDING = "RSA/ECB/PKCS1Padding";
    private static final String TAG = "DigestUtils";

    private DigestUtils() {
    }

    @JvmStatic
    public static final String decryptData(String encryptedData, boolean z) {
        Cipher cipher;
        Intrinsics.checkNotNullParameter(encryptedData, "encryptedData");
        try {
            Oh oh = Oh.b;
            ILog.DefaultImpls.d$default(oh, TAG, "decryptData, usePrivateKey=" + z + ", encryptedData=" + encryptedData, false, null, false, 0, false, null, 252, null);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (z) {
                PrivateKey privateKeyFromString = getPrivateKeyFromString(PRIVATE_KEY_STRING);
                cipher = Cipher.getInstance("RSA/ECB/OAEPPadding");
                Intrinsics.checkNotNullExpressionValue(cipher, "getInstance(RSA_OAEP_PADDING)");
                cipher.init(2, privateKeyFromString);
            } else {
                PublicKey publicKeyFromString = getPublicKeyFromString(PUBLIC_KEY_STRING);
                cipher = Cipher.getInstance(RSA_PK_PADDING);
                Intrinsics.checkNotNullExpressionValue(cipher, "getInstance(RSA_PK_PADDING)");
                cipher.init(2, publicKeyFromString);
            }
            byte[] decryptedData = cipher.doFinal(Base64.decode(encryptedData, 0));
            Intrinsics.checkNotNullExpressionValue(decryptedData, "decryptedData");
            String str = new String(decryptedData, Charsets.UTF_8);
            ILog.DefaultImpls.d$default(oh, TAG, "decryptData,decryptedString=" + str + ", const " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms", false, null, false, 0, false, null, 252, null);
            return str;
        } catch (Throwable th) {
            Throwable thA = Result.a(b.a(th));
            if (thA == null) {
                return "";
            }
            ILog.DefaultImpls.e$default(Oh.b, TAG, "decryptData error, " + thA, false, null, false, 0, false, null, 252, null);
            return "";
        }
    }

    public static /* synthetic */ String decryptData$default(String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return decryptData(str, z);
    }

    @JvmStatic
    public static final PrivateKey getPrivateKeyFromString(String privateKeyString) throws InvalidKeySpecException {
        Intrinsics.checkNotNullParameter(privateKeyString, "privateKeyString");
        PrivateKey privateKeyGeneratePrivate = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(privateKeyString, 0)));
        Intrinsics.checkNotNullExpressionValue(privateKeyGeneratePrivate, "keyFactory.generatePrivate(keySpec)");
        return privateKeyGeneratePrivate;
    }

    @JvmStatic
    public static final PublicKey getPublicKeyFromString(String publicKeyString) throws InvalidKeySpecException {
        Intrinsics.checkNotNullParameter(publicKeyString, "publicKeyString");
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(publicKeyString, 0)));
        Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "keyFactory.generatePublic(keySpec)");
        return publicKeyGeneratePublic;
    }

    @JvmStatic
    public static final String sha256(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        ILog.DefaultImpls.i$default(Oh.b, TAG, a.C("Start sha for ", file.getName(), "."), false, null, false, 0, false, null, 252, null);
        MessageDigest messageDigest = MessageDigest.getInstance(ALGORITHM_SHA256);
        try {
            byte[] bArr = new byte[4096];
            FileInputStream fileInputStream = new FileInputStream(file);
            while (true) {
                try {
                    int i = fileInputStream.read(bArr);
                    if (i == -1) {
                        Unit unit = Unit.a;
                        fileInputStream.close();
                        ILog.DefaultImpls.i$default(Oh.b, TAG, "Success sha 256.", false, null, false, 0, false, null, 252, null);
                        byte[] bArrDigest = messageDigest.digest();
                        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest.digest()");
                        return toHex(bArrDigest);
                    }
                    messageDigest.update(bArr, 0, i);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC0423o8.g(fileInputStream, th);
                        throw th2;
                    }
                }
            }
        } catch (IOException e) {
            ILog.DefaultImpls.e$default(Oh.b, TAG, a.B("IOException exception:", e.getMessage()), false, null, false, 0, false, null, 252, null);
            return null;
        } catch (IllegalStateException e2) {
            ILog.DefaultImpls.e$default(Oh.b, TAG, a.B("IllegalStateException exception:", e2.getMessage()), false, null, false, 0, false, null, 252, null);
            return null;
        }
    }

    @JvmStatic
    private static final String toHex(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            sb.append(HEX_CHARS.charAt((b & 240) >>> 4));
            sb.append(HEX_CHARS.charAt(b & 15));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
