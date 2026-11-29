package com.allawn.cryptography.algorithm;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.exception.InvalidArgumentException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class MACUtil {
    private static final String HMAC_SHA256 = "HmacSHA256";
    private static final String HMAC_SHA384 = "HmacSHA384";
    private static final String HMAC_SHA512 = "HmacSHA512";

    public static byte[] hmacSha256(byte[] bArr, byte[] bArr2) throws EncryptException {
        return mac(bArr, bArr2, HMAC_SHA256);
    }

    public static byte[] hmacSha384(byte[] bArr, byte[] bArr2) throws EncryptException {
        return mac(bArr, bArr2, HMAC_SHA384);
    }

    public static byte[] hmacSha512(byte[] bArr, byte[] bArr2) throws EncryptException {
        return mac(bArr, bArr2, HMAC_SHA512);
    }

    public static byte[] mac(byte[] bArr, byte[] bArr2, String str) throws EncryptException {
        if (bArr2 != null) {
            try {
                if (bArr2.length != 0) {
                    Mac mac = Mac.getInstance(str);
                    mac.init(new SecretKeySpec(bArr2, str));
                    return mac.doFinal(bArr);
                }
            } catch (InvalidArgumentException | InvalidKeyException | NoSuchAlgorithmException e3) {
                throw new EncryptException(e3);
            }
        }
        throw new InvalidArgumentException("key is null or empty");
    }
}
