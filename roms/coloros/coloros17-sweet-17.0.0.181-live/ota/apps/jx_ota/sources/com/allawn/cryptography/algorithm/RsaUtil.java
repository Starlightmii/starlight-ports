package com.allawn.cryptography.algorithm;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.allawn.cryptography.util.Base64Utils;
import com.allawn.cryptography.util.KeyUtil;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: loaded from: classes.dex */
public class RsaUtil {
    private static final int PADDING_BYTE = 41;
    private static final String RSASSAPSS_WITH_SHA224 = "SHA224withRSA/PSS";
    private static final String RSASSAPSS_WITH_SHA256 = "SHA256withRSA/PSS";
    private static final String RSASSAPSS_WITH_SHA384 = "SHA384withRSA/PSS";
    private static final String RSASSAPSS_WITH_SHA512 = "SHA512withRSA/PSS";
    private static final String TRANSFORMATION = "RSA/None/OAEPPadding";

    @Deprecated
    public static String decrypt(String str, String str2) throws EncryptException, InvalidKeySpecException, NoSuchAlgorithmException {
        return Base64Utils.encodeToString(decrypt(str.getBytes(StandardCharsets.UTF_8), KeyFactory.getInstance(KeyUtil.RSA).generatePrivate(new PKCS8EncodedKeySpec(Base64Utils.decodeFromString(str2)))));
    }

    @Deprecated
    public static String encrypt(String str, String str2) throws EncryptException, InvalidKeySpecException, NoSuchAlgorithmException {
        return Base64Utils.encodeToString(encrypt(str.getBytes(StandardCharsets.UTF_8), KeyFactory.getInstance(KeyUtil.RSA).generatePublic(new X509EncodedKeySpec(Base64Utils.decodeFromString(str2)))));
    }

    public static byte[] rsaPssSignWithSha224(byte[] bArr, PrivateKey privateKey) throws EncryptException {
        return sign(bArr, privateKey, RSASSAPSS_WITH_SHA224);
    }

    public static byte[] rsaPssSignWithSha256(byte[] bArr, PrivateKey privateKey) throws EncryptException {
        return sign(bArr, privateKey, RSASSAPSS_WITH_SHA256);
    }

    public static byte[] rsaPssSignWithSha384(byte[] bArr, PrivateKey privateKey) throws EncryptException {
        return sign(bArr, privateKey, RSASSAPSS_WITH_SHA384);
    }

    public static byte[] rsaPssSignWithSha512(byte[] bArr, PrivateKey privateKey) throws EncryptException {
        return sign(bArr, privateKey, RSASSAPSS_WITH_SHA512);
    }

    public static boolean rsaPssVerifyWithSha224(byte[] bArr, byte[] bArr2, PublicKey publicKey) throws EncryptException {
        return verify(bArr, bArr2, publicKey, RSASSAPSS_WITH_SHA224);
    }

    public static boolean rsaPssVerifyWithSha256(byte[] bArr, byte[] bArr2, PublicKey publicKey) throws EncryptException {
        return verify(bArr, bArr2, publicKey, RSASSAPSS_WITH_SHA256);
    }

    public static boolean rsaPssVerifyWithSha384(byte[] bArr, byte[] bArr2, PublicKey publicKey) throws EncryptException {
        return verify(bArr, bArr2, publicKey, RSASSAPSS_WITH_SHA384);
    }

    public static boolean rsaPssVerifyWithSha512(byte[] bArr, byte[] bArr2, PublicKey publicKey) throws EncryptException {
        return verify(bArr, bArr2, publicKey, RSASSAPSS_WITH_SHA512);
    }

    private static byte[] sign(byte[] bArr, PrivateKey privateKey, String str) throws EncryptException {
        try {
            if (bArr == null) {
                throw new InvalidArgumentException("data is null");
            }
            if (privateKey == null) {
                throw new InvalidArgumentException("privateKey is null");
            }
            Signature signature = Signature.getInstance(str);
            signature.initSign(privateKey);
            signature.update(bArr);
            return signature.sign();
        } catch (InvalidArgumentException | InvalidKeyException | NoSuchAlgorithmException | SignatureException e3) {
            throw new EncryptException(e3);
        }
    }

    private static boolean verify(byte[] bArr, byte[] bArr2, PublicKey publicKey, String str) throws EncryptException {
        try {
            if (bArr == null) {
                throw new InvalidArgumentException("data is null");
            }
            if (bArr2 == null) {
                throw new InvalidArgumentException("signatureStr is null");
            }
            if (publicKey == null) {
                throw new InvalidArgumentException("publicKey is null");
            }
            Signature signature = Signature.getInstance(str);
            signature.initVerify(publicKey);
            signature.update(bArr);
            return signature.verify(bArr2);
        } catch (InvalidArgumentException | InvalidKeyException | NoSuchAlgorithmException | SignatureException e3) {
            throw new EncryptException(e3);
        }
    }

    public static byte[] decrypt(byte[] bArr, PrivateKey privateKey) throws EncryptException {
        try {
            if (bArr == null) {
                throw new InvalidArgumentException("cipherText is null");
            }
            if (privateKey != null) {
                Cipher cipher = Cipher.getInstance(TRANSFORMATION);
                cipher.init(2, privateKey);
                return cipher.doFinal(bArr);
            }
            throw new InvalidArgumentException("privateKey is null");
        } catch (InvalidArgumentException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e3) {
            throw new EncryptException(e3);
        }
    }

    public static byte[] encrypt(byte[] bArr, PublicKey publicKey) throws EncryptException {
        try {
            if (bArr == null) {
                throw new InvalidArgumentException("plain is null");
            }
            if (publicKey != null) {
                Cipher cipher = Cipher.getInstance(TRANSFORMATION);
                cipher.init(1, publicKey);
                try {
                    return cipher.doFinal(bArr);
                } catch (IllegalBlockSizeException unused) {
                    throw new IllegalBlockSizeException("Data is too large for key size, input must be under " + ((((RSAPublicKey) publicKey).getModulus().bitLength() / 8) - 41) + " bytes.");
                }
            }
            throw new InvalidArgumentException("publicKey is null");
        } catch (InvalidArgumentException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e3) {
            throw new EncryptException(e3);
        }
    }
}
