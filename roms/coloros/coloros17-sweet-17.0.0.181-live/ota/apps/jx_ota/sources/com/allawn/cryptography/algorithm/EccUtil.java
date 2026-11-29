package com.allawn.cryptography.algorithm;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.digitalenvelope.entity.EciesNegotiationInfo;
import com.allawn.cryptography.entity.CipherInfo;
import com.allawn.cryptography.entity.CryptoParameters;
import com.allawn.cryptography.entity.EncryptEnum;
import com.allawn.cryptography.entity.TransportContainer;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.allawn.cryptography.util.KeyUtil;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.SignatureException;
import java.security.interfaces.ECPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;

/* JADX INFO: loaded from: classes.dex */
public class EccUtil {
    private static final CryptoParameters.AlgorithmEnum CRYPTO_ALGORITHM = CryptoParameters.AlgorithmEnum.AES_GCM_NOPADDING;
    private static final String ECDH = "ECDH";
    private static final String ECDSA = "NONEwithECDSA";
    private static final String HMAC_SHA256 = "HmacSHA256";
    private static final String SHA224_WITH_ECDSA = "SHA224withECDSA";
    private static final String SHA256_WITH_ECDSA = "SHA256withECDSA";
    private static final String SHA384_WITH_ECDSA = "SHA384withECDSA";
    private static final String SHA512_WITH_ECDSA = "SHA512withECDSA";
    private static final String XDH = "XDH";

    public static byte[] X25519(PrivateKey privateKey, PublicKey publicKey) throws EncryptException {
        return keyAgreement(privateKey, publicKey, "XDH");
    }

    public static byte[] ecdh(PrivateKey privateKey, PublicKey publicKey) throws EncryptException {
        return keyAgreement(privateKey, publicKey, ECDH);
    }

    public static byte[] ecdsaSign(byte[] bArr, PrivateKey privateKey) throws EncryptException {
        return sign(bArr, privateKey, ECDSA);
    }

    public static byte[] ecdsaSignWithSha224(byte[] bArr, PrivateKey privateKey) throws EncryptException {
        return sign(bArr, privateKey, SHA224_WITH_ECDSA);
    }

    public static byte[] ecdsaSignWithSha256(byte[] bArr, PrivateKey privateKey) throws EncryptException {
        return sign(bArr, privateKey, SHA256_WITH_ECDSA);
    }

    public static byte[] ecdsaSignWithSha384(byte[] bArr, PrivateKey privateKey) throws EncryptException {
        return sign(bArr, privateKey, SHA384_WITH_ECDSA);
    }

    public static byte[] ecdsaSignWithSha512(byte[] bArr, PrivateKey privateKey) throws EncryptException {
        return sign(bArr, privateKey, SHA512_WITH_ECDSA);
    }

    public static boolean ecdsaVerify(byte[] bArr, byte[] bArr2, PublicKey publicKey) throws EncryptException {
        return verify(bArr, bArr2, publicKey, ECDSA);
    }

    public static boolean ecdsaVerifyWithSha224(byte[] bArr, byte[] bArr2, PublicKey publicKey) throws EncryptException {
        return verify(bArr, bArr2, publicKey, SHA224_WITH_ECDSA);
    }

    public static boolean ecdsaVerifyWithSha256(byte[] bArr, byte[] bArr2, PublicKey publicKey) throws EncryptException {
        return verify(bArr, bArr2, publicKey, SHA256_WITH_ECDSA);
    }

    public static boolean ecdsaVerifyWithSha384(byte[] bArr, byte[] bArr2, PublicKey publicKey) throws EncryptException {
        return verify(bArr, bArr2, publicKey, SHA384_WITH_ECDSA);
    }

    public static boolean ecdsaVerifyWithSha512(byte[] bArr, byte[] bArr2, PublicKey publicKey) throws EncryptException {
        return verify(bArr, bArr2, publicKey, SHA512_WITH_ECDSA);
    }

    public static byte[] eciesDecrypt(TransportContainer transportContainer, PrivateKey privateKey) throws EncryptException {
        return eciesDecrypt(transportContainer, privateKey, CRYPTO_ALGORITHM);
    }

    public static TransportContainer eciesEncrypt(CryptoParameters cryptoParameters) throws EncryptException {
        try {
            if (cryptoParameters == null) {
                throw new InvalidArgumentException("cryptoParameters is null");
            }
            String info = cryptoParameters.getInfo() != null ? cryptoParameters.getInfo() : "";
            int macLength = Mac.getInstance(HMAC_SHA256).getMacLength();
            if (!(cryptoParameters.getKey() instanceof ECPublicKey)) {
                throw new InvalidKeyException("Only supports 'ECPublicKey' type, not '" + cryptoParameters.getKey().getClass().getName() + "'. Please reset a ECPublicKey.");
            }
            ECPublicKey eCPublicKey = (ECPublicKey) cryptoParameters.getKey();
            EciesNegotiationInfo eciesNegotiationInfo = new EciesNegotiationInfo();
            Charset charset = StandardCharsets.UTF_8;
            byte[] bArrNegotiateEncryptKey = negotiateEncryptKey(eCPublicKey, info.getBytes(charset), true, macLength, eciesNegotiationInfo);
            byte[] bArr = new byte[12];
            new SecureRandom().nextBytes(bArr);
            byte[] cipher = AesUtil.encrypt(new CryptoParameters.Builder().setAlgorithm(CRYPTO_ALGORITHM).setCryptoText(cryptoParameters.getCryptoText()).setAuthTagLen(cryptoParameters.getAuthTagLen()).setAad(cryptoParameters.getAad()).setKey(KeyUtil.bytesToSecretKey(bArrNegotiateEncryptKey, EncryptEnum.AES.name())).setIV(bArr).build()).getCipher();
            int length = cipher.length - (cryptoParameters.getAuthTagLen() / 8);
            byte[] bArr2 = new byte[length];
            int authTagLen = cryptoParameters.getAuthTagLen() / 8;
            byte[] bArr3 = new byte[authTagLen];
            System.arraycopy(cipher, 0, bArr2, 0, length);
            System.arraycopy(cipher, length, bArr3, 0, authTagLen);
            return new TransportContainer(eciesNegotiationInfo.getTmpPublicKey(), eciesNegotiationInfo.getSalt(), info.getBytes(charset), macLength, new CipherInfo(bArr, bArr2, bArr3, cryptoParameters.getAad()));
        } catch (EncryptException | InvalidArgumentException | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchProviderException e3) {
            throw new EncryptException(e3);
        }
    }

    private static byte[] keyAgreement(PrivateKey privateKey, PublicKey publicKey, String str) throws EncryptException {
        try {
            if (privateKey == null || publicKey == null) {
                throw new InvalidArgumentException("privateKey is null or publicKey is null");
            }
            KeyAgreement keyAgreement = KeyAgreement.getInstance(str);
            keyAgreement.init(privateKey);
            keyAgreement.doPhase(publicKey, true);
            return keyAgreement.generateSecret();
        } catch (InvalidArgumentException | InvalidKeyException | NoSuchAlgorithmException e3) {
            throw new EncryptException(e3);
        }
    }

    private static byte[] negotiateEncryptKey(ECPublicKey eCPublicKey, byte[] bArr, boolean z10, int i9, EciesNegotiationInfo eciesNegotiationInfo) throws EncryptException, NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyPair keyPairGenerateEcKeyPair = KeyUtil.generateEcKeyPair(eCPublicKey.getParams());
        PublicKey publicKey = keyPairGenerateEcKeyPair.getPublic();
        PrivateKey privateKey = keyPairGenerateEcKeyPair.getPrivate();
        byte[] bArr2 = new byte[32];
        if (z10) {
            new SecureRandom().nextBytes(bArr2);
        } else {
            Arrays.fill(bArr2, (byte) 0);
        }
        if (eciesNegotiationInfo != null) {
            eciesNegotiationInfo.setTmpPublicKey(publicKey.getEncoded());
            if (z10) {
                eciesNegotiationInfo.setSalt(bArr2);
            }
            if (bArr != null) {
                eciesNegotiationInfo.setInfo(bArr);
            }
        }
        if (bArr == null) {
            bArr = "".getBytes(StandardCharsets.UTF_8);
        }
        return negotiateKey(privateKey, eCPublicKey, bArr2, bArr, i9);
    }

    private static byte[] negotiateKey(PrivateKey privateKey, PublicKey publicKey, byte[] bArr, byte[] bArr2, int i9) throws EncryptException {
        return KDFUtil.hkdfWithSha256(ecdh(privateKey, publicKey), bArr, bArr2, i9);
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

    private static byte[] eciesDecrypt(TransportContainer transportContainer, PrivateKey privateKey, CryptoParameters.AlgorithmEnum algorithmEnum) throws EncryptException {
        try {
            if (transportContainer == null) {
                throw new InvalidArgumentException("transportContainer is null");
            }
            if (privateKey == null) {
                throw new InvalidArgumentException("privateKey is null");
            }
            byte[] bArrNegotiateKey = negotiateKey(privateKey, KeyUtil.bytesToPublicKey(transportContainer.getTmpPublicKey(), KeyUtil.EC), transportContainer.getSalt(), transportContainer.getInfo(), transportContainer.getKeyLen());
            CipherInfo cipherInfo = transportContainer.getCipherInfo();
            byte[] cipherText = cipherInfo.getCipherText();
            if (algorithmEnum == null) {
                algorithmEnum = CRYPTO_ALGORITHM;
            }
            int i9 = 0;
            if (algorithmEnum == CryptoParameters.AlgorithmEnum.AES_GCM_NOPADDING) {
                byte[] authTag = cipherInfo.getAuthTag();
                if (authTag == null) {
                    throw new InvalidArgumentException("auth tag is null");
                }
                int length = authTag.length * 8;
                byte[] bArr = new byte[cipherText.length + authTag.length];
                System.arraycopy(cipherText, 0, bArr, 0, cipherText.length);
                System.arraycopy(authTag, 0, bArr, cipherText.length, authTag.length);
                i9 = length;
                cipherText = bArr;
            }
            return AesUtil.decrypt(new CryptoParameters.Builder().setAlgorithm(algorithmEnum).setCryptoText(cipherText).setAuthTagLen(i9).setAad(cipherInfo.getAad()).setKey(KeyUtil.bytesToSecretKey(bArrNegotiateKey, EncryptEnum.AES.name())).setIV(cipherInfo.getIv()).build());
        } catch (EncryptException | InvalidArgumentException | NoSuchAlgorithmException | InvalidKeySpecException e3) {
            throw new EncryptException(e3);
        }
    }
}
