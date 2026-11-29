package com.oplus.pantanal.log.printer;

import com.heytap.log.a;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes2.dex */
public final class RSAUtilsKt {
    public static final int RSA_KEY_LEN = 2048;
    public static final String RSA_OAEP_PADDING = "RSA/ECB/OAEPWithSHA-256AndMGF1Padding";
    public static final String RSA_PK_PADDING = "RSA/ECB/OAEPPadding";

    public static final String convertKeyToBase64String(Object key) {
        byte[] encoded;
        Intrinsics.checkNotNullParameter(key, "key");
        if (key instanceof PublicKey) {
            encoded = ((PublicKey) key).getEncoded();
        } else {
            if (!(key instanceof PrivateKey)) {
                throw new IllegalArgumentException("Unsupported key type");
            }
            encoded = ((PrivateKey) key).getEncoded();
        }
        String strEncodeToString = Base64.getEncoder().encodeToString(encoded);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "getEncoder().encodeToString(keyBytes)");
        return strEncodeToString;
    }

    public static final PrivateKey convertStringToPrivateKey(String keyString) throws InvalidKeySpecException {
        Intrinsics.checkNotNullParameter(keyString, "keyString");
        PrivateKey privateKeyGeneratePrivate = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(Base64.getDecoder().decode(keyString)));
        Intrinsics.checkNotNullExpressionValue(privateKeyGeneratePrivate, "keyFactory.generatePrivate(keySpec)");
        return privateKeyGeneratePrivate;
    }

    public static final PublicKey convertStringToPublicKey(String keyString) throws InvalidKeySpecException {
        Intrinsics.checkNotNullParameter(keyString, "keyString");
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.getDecoder().decode(keyString)));
        Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "keyFactory.generatePublic(keySpec)");
        return publicKeyGeneratePublic;
    }

    public static final String decryptMessageWithRsaPrivateKey(String encryptedMessage, PrivateKey privateKey, String rsaTransformation) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        Intrinsics.checkNotNullParameter(encryptedMessage, "encryptedMessage");
        Intrinsics.checkNotNullParameter(privateKey, "privateKey");
        Intrinsics.checkNotNullParameter(rsaTransformation, "rsaTransformation");
        Cipher cipher = Cipher.getInstance(rsaTransformation);
        cipher.init(2, privateKey);
        byte[] decryptedBytes = cipher.doFinal(Base64.getDecoder().decode(encryptedMessage));
        Intrinsics.checkNotNullExpressionValue(decryptedBytes, "decryptedBytes");
        return new String(decryptedBytes, Charsets.UTF_8);
    }

    public static final String encryptMessageWithRsaPubkey(String message, PublicKey publicKey, String rsaTransformation) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        Intrinsics.checkNotNullParameter(rsaTransformation, "rsaTransformation");
        Cipher cipher = Cipher.getInstance(rsaTransformation);
        cipher.init(1, publicKey);
        byte[] bytes = message.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        String strEncodeToString = Base64.getEncoder().encodeToString(cipher.doFinal(bytes));
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "getEncoder().encodeToString(encryptedBytes)");
        return strEncodeToString;
    }

    public static final KeyPair generateRSAKeyPair() throws NoSuchAlgorithmException {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
        keyPairGenerator.initialize(2048);
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        Intrinsics.checkNotNullExpressionValue(keyPairGenerateKeyPair, "keyGen.generateKeyPair()");
        return keyPairGenerateKeyPair;
    }

    public static final void main() throws BadPaddingException, InvalidKeySpecException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        KeyPair keyPairGenerateRSAKeyPair = generateRSAKeyPair();
        PublicKey publicKey = keyPairGenerateRSAKeyPair.getPublic();
        PrivateKey privateKey = keyPairGenerateRSAKeyPair.getPrivate();
        Intrinsics.checkNotNullExpressionValue(publicKey, "publicKey");
        String strConvertKeyToBase64String = convertKeyToBase64String(publicKey);
        System.out.println((Object) a.B("pub key = ", strConvertKeyToBase64String));
        Intrinsics.checkNotNullExpressionValue(privateKey, "privateKey");
        String strConvertKeyToBase64String2 = convertKeyToBase64String(privateKey);
        System.out.println((Object) a.B("private key = ", strConvertKeyToBase64String2));
        PublicKey publicKeyConvertStringToPublicKey = convertStringToPublicKey(strConvertKeyToBase64String);
        PrivateKey privateKeyConvertStringToPrivateKey = convertStringToPrivateKey(strConvertKeyToBase64String2);
        String strEncryptMessageWithRsaPubkey = encryptMessageWithRsaPubkey("hello this is origin msg.", publicKeyConvertStringToPublicKey, RSA_PK_PADDING);
        System.out.println((Object) a.B("加密后的msg:", strEncryptMessageWithRsaPubkey));
        System.out.println((Object) a.B("解密后的msg:", decryptMessageWithRsaPrivateKey(strEncryptMessageWithRsaPubkey, privateKeyConvertStringToPrivateKey, RSA_PK_PADDING)));
    }
}
