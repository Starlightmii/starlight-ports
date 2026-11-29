package com.allawn.cryptography.util;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Security;
import java.security.interfaces.ECPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.ECFieldFp;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.InvalidParameterSpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class KeyUtil {
    public static final String AES = "AES";
    private static final String DEFAULT_EC_ALG = "secp256r1";
    public static final String EC = "EC";
    private static final String EC_PROVIDER = "AndroidOpenSSL";
    private static final String PUB_PEM_BEGIN = "-----BEGIN PUBLIC KEY-----";
    private static final String PUB_PEM_END = "-----END PUBLIC KEY-----";
    public static final String RSA = "RSA";
    private static final String TAG = "KeyUtil";
    public static final String XDH = "XDH";

    public static PrivateKey bytesToPrivateKey(byte[] bArr, String str) throws InvalidKeySpecException, NoSuchAlgorithmException {
        if (bArr == null) {
            return null;
        }
        return KeyFactory.getInstance(str).generatePrivate(new PKCS8EncodedKeySpec(bArr));
    }

    public static PublicKey bytesToPublicKey(byte[] bArr) throws InvalidKeySpecException, NoSuchAlgorithmException {
        try {
            return bytesToPublicKey(bArr, EC);
        } catch (InvalidKeySpecException unused) {
            return bytesToPublicKey(bArr, RSA);
        }
    }

    public static SecretKey bytesToSecretKey(byte[] bArr, String str) {
        if (bArr == null) {
            return null;
        }
        return new SecretKeySpec(bArr, str);
    }

    public static boolean checkECGroup(PublicKey publicKey, String str) throws NoSuchAlgorithmException, InvalidParameterSpecException {
        if (!(publicKey instanceof ECPublicKey)) {
            return false;
        }
        ECParameterSpec params = ((ECPublicKey) publicKey).getParams();
        AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance(EC);
        algorithmParameters.init(new ECGenParameterSpec(str));
        ECParameterSpec eCParameterSpec = (ECParameterSpec) algorithmParameters.getParameterSpec(ECParameterSpec.class);
        return (params.getCurve().getField() instanceof ECFieldFp) && ((ECFieldFp) params.getCurve().getField()).getP().equals(((ECFieldFp) eCParameterSpec.getCurve().getField()).getP()) && params.getCurve().getA().equals(eCParameterSpec.getCurve().getA()) && params.getCurve().getB().equals(eCParameterSpec.getCurve().getB()) && params.getGenerator().getAffineX().equals(eCParameterSpec.getGenerator().getAffineX()) && params.getGenerator().getAffineY().equals(eCParameterSpec.getGenerator().getAffineY()) && params.getOrder().equals(eCParameterSpec.getOrder()) && params.getCofactor() == eCParameterSpec.getCofactor();
    }

    public static SecretKey generateAesKey() throws NoSuchAlgorithmException {
        return generateAesKey(256);
    }

    public static KeyPair generateEcKeyPair() throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        return generateEcKeyPair(DEFAULT_EC_ALG);
    }

    public static KeyPair generateRsaKeyPair() throws NoSuchAlgorithmException {
        return generateRsaKeyPair(2048);
    }

    public static String pemToPublicKey(String str) {
        String str2 = str.endsWith("\n") ? "-----END PUBLIC KEY-----\n" : PUB_PEM_END;
        if (!str.startsWith(PUB_PEM_BEGIN) || !str.endsWith(str2)) {
            return str;
        }
        String strSubstring = str.substring(str.startsWith("-----BEGIN PUBLIC KEY-----\n") ? 27 : 26);
        String strSubstring2 = strSubstring.substring(0, strSubstring.length() - str2.length());
        return strSubstring2.endsWith("\n") ? strSubstring2.substring(0, strSubstring2.length() - 1) : strSubstring2;
    }

    private static void printProviderStatus() {
        for (Provider provider : Security.getProviders()) {
            LogUtil.d(TAG, "printProviderStatus provider: " + provider.getName());
        }
    }

    public static String publicKeyToPem(String str) {
        if (str.startsWith(PUB_PEM_BEGIN)) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("-----BEGIN PUBLIC KEY-----\n");
        sb2.append(str);
        sb2.append("\n-----END PUBLIC KEY-----\n");
        return new String(sb2);
    }

    public static SecretKey generateAesKey(int i9) throws NoSuchAlgorithmException {
        KeyGenerator keyGenerator = KeyGenerator.getInstance(AES);
        keyGenerator.init(i9);
        return keyGenerator.generateKey();
    }

    public static KeyPair generateEcKeyPair(String str) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        return generateEcKeyPair(new ECGenParameterSpec(str));
    }

    public static KeyPair generateRsaKeyPair(int i9) throws NoSuchAlgorithmException {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(RSA);
        keyPairGenerator.initialize(i9);
        return keyPairGenerator.generateKeyPair();
    }

    public static PublicKey bytesToPublicKey(byte[] bArr, String str) throws InvalidKeySpecException, NoSuchAlgorithmException {
        if (bArr == null) {
            return null;
        }
        return KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(bArr));
    }

    public static KeyPair generateEcKeyPair(AlgorithmParameterSpec algorithmParameterSpec) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(EC);
        try {
            keyPairGenerator.initialize(algorithmParameterSpec, new SecureRandom());
        } catch (InvalidAlgorithmParameterException e3) {
            LogUtil.w(TAG, "generateEcKeyPair failed: " + e3);
            if (!keyPairGenerator.getProvider().getName().equals(EC_PROVIDER)) {
                printProviderStatus();
                keyPairGenerator = KeyPairGenerator.getInstance(EC, EC_PROVIDER);
                keyPairGenerator.initialize(algorithmParameterSpec, new SecureRandom());
            } else {
                throw e3;
            }
        }
        return keyPairGenerator.generateKeyPair();
    }
}
