package com.heytap.baselib.utils;

import androidx.view.e;
import com.allawn.cryptography.util.KeyUtil;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u000e\u000fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0016\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004J\u0010\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\u0004J\u0012\u0010\f\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0004¨\u0006\u0010"}, d2 = {"Lcom/heytap/baselib/utils/SecurityUtils;", "", "()V", "binToHex", "", "buf", "", "getHmacSHA1", ClientDataEntity.COL_DATA, "key", "hexToBin", "src", "md5Encode", "str", "ECDSA", KeyUtil.RSA, "lib_utils_release"}, k = 1, mv = {1, 1, 15})
public final class SecurityUtils {
    public static final SecurityUtils INSTANCE = new SecurityUtils();

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004J\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/heytap/baselib/utils/SecurityUtils$ECDSA;", "", "()V", "KEY_ALGORITHM", "", "genKey", "Lcom/heytap/baselib/utils/SecurityUtils$ECDSA$ECDSAKey;", "keySize", "", "sign", "", ClientDataEntity.COL_DATA, "privateKey", "verify", "", "publicKey", "ECDSAKey", "lib_utils_release"}, k = 1, mv = {1, 1, 15})
    public static final class ECDSA {
        public static final ECDSA INSTANCE = new ECDSA();
        private static final String KEY_ALGORITHM = KeyUtil.EC;

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\b\u0010\t\u001a\u00020\u0003H\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/heytap/baselib/utils/SecurityUtils$ECDSA$ECDSAKey;", "", "publicKey", "", "privateKey", "(Ljava/lang/String;Ljava/lang/String;)V", "getPrivateKey", "()Ljava/lang/String;", "getPublicKey", "toString", "lib_utils_release"}, k = 1, mv = {1, 1, 15})
        public static final class ECDSAKey {
            private final String privateKey;
            private final String publicKey;

            public ECDSAKey(String publicKey, String privateKey) {
                j.h(publicKey, "publicKey");
                j.h(privateKey, "privateKey");
                this.publicKey = publicKey;
                this.privateKey = privateKey;
            }

            public final String getPrivateKey() {
                return this.privateKey;
            }

            public final String getPublicKey() {
                return this.publicKey;
            }

            public String toString() {
                StringBuilder sb2 = new StringBuilder("ECDSAKey{publicKey='");
                sb2.append(this.publicKey);
                sb2.append("', privateKey='");
                return e.p(sb2, this.privateKey, "'}");
            }
        }

        private ECDSA() {
        }

        public final ECDSAKey genKey(int keySize) {
            try {
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(KEY_ALGORITHM);
                keyPairGenerator.initialize(keySize);
                KeyPair keyPair = keyPairGenerator.generateKeyPair();
                j.c(keyPair, "keyPair");
                PublicKey publicKey = keyPair.getPublic();
                PrivateKey privateKey = keyPair.getPrivate();
                SecurityUtils securityUtils = SecurityUtils.INSTANCE;
                j.c(publicKey, "publicKey");
                byte[] encoded = publicKey.getEncoded();
                j.c(encoded, "publicKey.encoded");
                String strBinToHex = securityUtils.binToHex(encoded);
                j.c(privateKey, "privateKey");
                byte[] encoded2 = privateKey.getEncoded();
                j.c(encoded2, "privateKey.encoded");
                return new ECDSAKey(strBinToHex, securityUtils.binToHex(encoded2));
            } catch (Exception e3) {
                throw new RuntimeException(e3);
            }
        }

        public final byte[] sign(byte[] data, String privateKey) {
            j.h(data, "data");
            j.h(privateKey, "privateKey");
            try {
                PrivateKey privateKeyGeneratePrivate = KeyFactory.getInstance(KEY_ALGORITHM).generatePrivate(new PKCS8EncodedKeySpec(SecurityUtils.INSTANCE.hexToBin(privateKey)));
                Signature signature = Signature.getInstance("SHA1withECDSA");
                signature.initSign(privateKeyGeneratePrivate);
                signature.update(data);
                byte[] bArrSign = signature.sign();
                j.c(bArrSign, "signature.sign()");
                return bArrSign;
            } catch (Exception e3) {
                throw new RuntimeException("sign with ecdsa error", e3);
            }
        }

        public final boolean verify(byte[] data, byte[] sign, String publicKey) {
            j.h(data, "data");
            j.h(sign, "sign");
            j.h(publicKey, "publicKey");
            try {
                PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(KEY_ALGORITHM).generatePublic(new X509EncodedKeySpec(SecurityUtils.INSTANCE.hexToBin(publicKey)));
                Signature signature = Signature.getInstance("SHA1withECDSA");
                signature.initVerify(publicKeyGeneratePublic);
                signature.update(data);
                return signature.verify(sign);
            } catch (Exception e3) {
                throw new RuntimeException("verify sign with ecdsa error", e3);
            }
        }
    }

    private SecurityUtils() {
    }

    public final String binToHex(byte[] buf) {
        j.h(buf, "buf");
        StringBuilder sb2 = new StringBuilder(buf.length * 2);
        for (int i9 = 0; i9 < buf.length; i9++) {
            if ((buf[i9] & 255) < 16) {
                sb2.append("0");
            }
            sb2.append(Long.toString(buf[i9] & 255, 16));
        }
        String string = sb2.toString();
        j.c(string, "sb.toString()");
        return string;
    }

    public final String getHmacSHA1(byte[] data, String key) {
        j.h(data, "data");
        j.h(key, "key");
        try {
            Mac mac = Mac.getInstance("HmacSHA1");
            Charset charsetForName = Charset.forName("UTF-8");
            j.c(charsetForName, "Charset.forName(charsetName)");
            byte[] bytes = key.getBytes(charsetForName);
            j.c(bytes, "(this as java.lang.String).getBytes(charset)");
            j.c(mac, "mac");
            mac.init(new SecretKeySpec(bytes, mac.getAlgorithm()));
            byte[] bArrDoFinal = mac.doFinal(data);
            j.c(bArrDoFinal, "mac.doFinal(data)");
            return binToHex(bArrDoFinal);
        } catch (Exception e3) {
            throw new RuntimeException("HMAC-SHA1 encode error", e3);
        }
    }

    public final byte[] hexToBin(String src) {
        j.h(src, "src");
        if (src.length() < 1) {
            return null;
        }
        byte[] bArr = new byte[src.length() / 2];
        int length = src.length() / 2;
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = i9 * 2;
            int i11 = i10 + 1;
            String strSubstring = src.substring(i10, i11);
            j.c(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            int i12 = Integer.parseInt(strSubstring, 16);
            String strSubstring2 = src.substring(i11, i10 + 2);
            j.c(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            bArr[i9] = (byte) ((i12 * 16) + Integer.parseInt(strSubstring2, 16));
        }
        return bArr;
    }

    public final String md5Encode(String str) {
        if (str == null) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            j.c(messageDigest, "MessageDigest.getInstance(\"MD5\")");
            messageDigest.reset();
            Charset charsetForName = Charset.forName("UTF-8");
            j.c(charsetForName, "Charset.forName(charsetName)");
            byte[] bytes = str.getBytes(charsetForName);
            j.c(bytes, "(this as java.lang.String).getBytes(charset)");
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb2 = new StringBuilder();
            for (byte b4 : bArrDigest) {
                byte b6 = (byte) (b4 & ((byte) 255));
                if (b6 < 10) {
                    sb2.append("0");
                    sb2.append((int) b6);
                } else {
                    sb2.append((int) b6);
                }
            }
            return sb2.toString();
        } catch (UnsupportedEncodingException e3) {
            throw new RuntimeException("md5 encode error", e3);
        } catch (NoSuchAlgorithmException e10) {
            throw new RuntimeException("md5 encode error", e10);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0015B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\bJ\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004J\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\bJ\u0016\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0004J\u001e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0004R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0016"}, d2 = {"Lcom/heytap/baselib/utils/SecurityUtils$RSA;", "", "()V", "KEY_ALGORITHM", "", "getKEY_ALGORITHM", "()Ljava/lang/String;", "decryptByPrivateKey", "", ClientDataEntity.COL_DATA, "key", "encryptByPublicKey", "genKey", "Lcom/heytap/baselib/utils/SecurityUtils$RSA$RSAKey;", "keySize", "", "sign", "privateKey", "verify", "", "publicKey", "RSAKey", "lib_utils_release"}, k = 1, mv = {1, 1, 15})
    public static final class RSA {
        public static final RSA INSTANCE = new RSA();
        private static final String KEY_ALGORITHM = KeyUtil.RSA;

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\f\u001a\u00020\u0004H\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\r"}, d2 = {"Lcom/heytap/baselib/utils/SecurityUtils$RSA$RSAKey;", "", "()V", "privateKey", "", "getPrivateKey", "()Ljava/lang/String;", "setPrivateKey", "(Ljava/lang/String;)V", "publicKey", "getPublicKey", "setPublicKey", "toString", "lib_utils_release"}, k = 1, mv = {1, 1, 15})
        public static final class RSAKey {
            private String privateKey;
            private String publicKey;

            public final String getPrivateKey() {
                return this.privateKey;
            }

            public final String getPublicKey() {
                return this.publicKey;
            }

            public final void setPrivateKey(String str) {
                this.privateKey = str;
            }

            public final void setPublicKey(String str) {
                this.publicKey = str;
            }

            public String toString() {
                StringBuilder sb2 = new StringBuilder("RSAKey{publicKey='");
                sb2.append(this.publicKey);
                sb2.append("', privateKey='");
                return e.p(sb2, this.privateKey, "'}");
            }
        }

        private RSA() {
        }

        public final byte[] decryptByPrivateKey(byte[] data, byte[] key) {
            j.h(data, "data");
            try {
                PKCS8EncodedKeySpec pKCS8EncodedKeySpec = new PKCS8EncodedKeySpec(key);
                KeyFactory keyFactory = KeyFactory.getInstance(KEY_ALGORITHM);
                PrivateKey privateKeyGeneratePrivate = keyFactory.generatePrivate(pKCS8EncodedKeySpec);
                Cipher cipher = Cipher.getInstance(keyFactory.getAlgorithm());
                cipher.init(2, privateKeyGeneratePrivate);
                byte[] bArrDoFinal = cipher.doFinal(data);
                j.c(bArrDoFinal, "cipher.doFinal(data)");
                return bArrDoFinal;
            } catch (Exception e3) {
                throw new RuntimeException(e3);
            }
        }

        public final byte[] encryptByPublicKey(byte[] data, byte[] key) {
            j.h(data, "data");
            try {
                X509EncodedKeySpec x509EncodedKeySpec = new X509EncodedKeySpec(key);
                KeyFactory keyFactory = KeyFactory.getInstance(KEY_ALGORITHM);
                PublicKey publicKeyGeneratePublic = keyFactory.generatePublic(x509EncodedKeySpec);
                Cipher cipher = Cipher.getInstance(keyFactory.getAlgorithm());
                cipher.init(1, publicKeyGeneratePublic);
                byte[] bArrDoFinal = cipher.doFinal(data);
                j.c(bArrDoFinal, "cipher.doFinal(data)");
                return bArrDoFinal;
            } catch (Exception e3) {
                throw new RuntimeException(e3);
            }
        }

        public final RSAKey genKey(int keySize) {
            try {
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(KEY_ALGORITHM);
                keyPairGenerator.initialize(keySize);
                KeyPair keyPair = keyPairGenerator.generateKeyPair();
                j.c(keyPair, "keyPair");
                PublicKey publicKey = keyPair.getPublic();
                PrivateKey privateKey = keyPair.getPrivate();
                RSAKey rSAKey = new RSAKey();
                SecurityUtils securityUtils = SecurityUtils.INSTANCE;
                j.c(publicKey, "publicKey");
                byte[] encoded = publicKey.getEncoded();
                j.c(encoded, "publicKey.encoded");
                rSAKey.setPublicKey(securityUtils.binToHex(encoded));
                j.c(privateKey, "privateKey");
                byte[] encoded2 = privateKey.getEncoded();
                j.c(encoded2, "privateKey.encoded");
                rSAKey.setPrivateKey(securityUtils.binToHex(encoded2));
                return rSAKey;
            } catch (Exception e3) {
                throw new RuntimeException(e3);
            }
        }

        public final String getKEY_ALGORITHM() {
            return KEY_ALGORITHM;
        }

        public final byte[] sign(byte[] data, String privateKey) {
            j.h(data, "data");
            j.h(privateKey, "privateKey");
            try {
                PrivateKey privateKeyGeneratePrivate = KeyFactory.getInstance(KEY_ALGORITHM).generatePrivate(new PKCS8EncodedKeySpec(SecurityUtils.INSTANCE.hexToBin(privateKey)));
                Signature signature = Signature.getInstance("SHA1withRSA");
                signature.initSign(privateKeyGeneratePrivate);
                signature.update(data);
                byte[] bArrSign = signature.sign();
                j.c(bArrSign, "signature.sign()");
                return bArrSign;
            } catch (Exception e3) {
                throw new RuntimeException("sign with rsa error", e3);
            }
        }

        public final boolean verify(byte[] data, byte[] sign, String publicKey) {
            j.h(data, "data");
            j.h(sign, "sign");
            j.h(publicKey, "publicKey");
            try {
                PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(KEY_ALGORITHM).generatePublic(new X509EncodedKeySpec(SecurityUtils.INSTANCE.hexToBin(publicKey)));
                Signature signature = Signature.getInstance("SHA1withRSA");
                signature.initVerify(publicKeyGeneratePublic);
                signature.update(data);
                return signature.verify(sign);
            } catch (Exception e3) {
                throw new RuntimeException("verify sign with rsa error", e3);
            }
        }

        public final byte[] decryptByPrivateKey(byte[] data, String key) {
            j.h(data, "data");
            j.h(key, "key");
            return decryptByPrivateKey(data, SecurityUtils.INSTANCE.hexToBin(key));
        }

        public final byte[] encryptByPublicKey(byte[] data, String key) {
            j.h(data, "data");
            j.h(key, "key");
            return encryptByPublicKey(data, SecurityUtils.INSTANCE.hexToBin(key));
        }
    }
}
