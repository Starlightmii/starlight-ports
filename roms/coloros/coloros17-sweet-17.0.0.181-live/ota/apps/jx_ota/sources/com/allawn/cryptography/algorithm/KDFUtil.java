package com.allawn.cryptography.algorithm;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.exception.InvalidArgumentException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.Mac;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class KDFUtil {
    private static final String HMAC_SHA1 = "HmacSHA1";
    private static final String HMAC_SHA224 = "HmacSHA224";
    private static final String HMAC_SHA256 = "HmacSHA256";
    private static final String HMAC_SHA384 = "HmacSHA384";
    private static final String HMAC_SHA512 = "HmacSHA512";
    private static final int MIN_SALT_LENGTH = 8;

    public enum PBKDF2Algorithm {
        PBKDF2_WITH_HMAC_SHA224("PBKDF2WithHmacSHA224"),
        PBKDF2_WITH_HMAC_SHA256("PBKDF2WithHmacSHA256"),
        PBKDF2_WITH_HMAC_SHA384("PBKDF2WithHmacSHA384"),
        PBKDF2_WITH_HMAC_SHA512("PBKDF2WithHmacSHA512");

        private final String algorithm;

        PBKDF2Algorithm(String str) {
            this.algorithm = str;
        }

        public String getAlgorithm() {
            return this.algorithm;
        }
    }

    public static byte[] PBKDF2(char[] cArr, byte[] bArr, int i9, int i10, PBKDF2Algorithm pBKDF2Algorithm) throws InvalidKeySpecException, NoSuchAlgorithmException {
        PBEKeySpec pBEKeySpec = new PBEKeySpec(cArr, bArr, i9, i10 * 8);
        if (bArr.length >= 8) {
            return SecretKeyFactory.getInstance(pBKDF2Algorithm.getAlgorithm()).generateSecret(pBEKeySpec).getEncoded();
        }
        throw new IllegalArgumentException("Salt must be at least 8 bytes long");
    }

    private static byte[] hkdf(byte[] bArr, byte[] bArr2, byte[] bArr3, int i9, String str) throws EncryptException {
        try {
            if (bArr3 == null) {
                throw new InvalidArgumentException("info is null");
            }
            Mac mac = Mac.getInstance(str);
            if (i9 > mac.getMacLength() * 255 || i9 < 0) {
                throw new InvalidArgumentException("keyLen is too large or negative");
            }
            if (bArr2 == null || bArr2.length == 0) {
                bArr2 = new byte[mac.getMacLength()];
            }
            mac.init(new SecretKeySpec(bArr2, str));
            byte[] bArr4 = new byte[i9];
            mac.init(new SecretKeySpec(mac.doFinal(bArr), str));
            byte[] bArrDoFinal = new byte[0];
            int i10 = 1;
            int length = 0;
            while (true) {
                mac.update(bArrDoFinal);
                mac.update(bArr3);
                mac.update((byte) i10);
                bArrDoFinal = mac.doFinal();
                if (bArrDoFinal.length + length >= i9) {
                    System.arraycopy(bArrDoFinal, 0, bArr4, length, i9 - length);
                    return bArr4;
                }
                System.arraycopy(bArrDoFinal, 0, bArr4, length, bArrDoFinal.length);
                length += bArrDoFinal.length;
                i10++;
            }
        } catch (InvalidArgumentException | InvalidKeyException | NoSuchAlgorithmException e3) {
            throw new EncryptException(e3);
        }
    }

    public static byte[] hkdfWithSha1(byte[] bArr, byte[] bArr2, byte[] bArr3, int i9) throws EncryptException {
        return hkdf(bArr, bArr2, bArr3, i9, HMAC_SHA1);
    }

    public static byte[] hkdfWithSha224(byte[] bArr, byte[] bArr2, byte[] bArr3, int i9) throws EncryptException {
        return hkdf(bArr, bArr2, bArr3, i9, HMAC_SHA224);
    }

    public static byte[] hkdfWithSha256(byte[] bArr, byte[] bArr2, byte[] bArr3, int i9) throws EncryptException {
        return hkdf(bArr, bArr2, bArr3, i9, HMAC_SHA256);
    }

    public static byte[] hkdfWithSha384(byte[] bArr, byte[] bArr2, byte[] bArr3, int i9) throws EncryptException {
        return hkdf(bArr, bArr2, bArr3, i9, HMAC_SHA384);
    }

    public static byte[] hkdfWithSha512(byte[] bArr, byte[] bArr2, byte[] bArr3, int i9) throws EncryptException {
        return hkdf(bArr, bArr2, bArr3, i9, HMAC_SHA512);
    }
}
