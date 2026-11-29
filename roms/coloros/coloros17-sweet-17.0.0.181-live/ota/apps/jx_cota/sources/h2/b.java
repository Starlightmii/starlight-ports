package h2;

import android.util.Base64;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.interfaces.ECPublicKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.ECParameterSpec;
import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONException;
import org.json.JSONObject;
import r8.y;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f6179a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f6180b = new Object();

    public static byte[] a(SecretKey secretKey, PublicKey publicKey) throws c2.c, InvalidKeyException {
        if (publicKey == null) {
            throw new InvalidKeyException("Biz public key is null, please check whether the biz host is configured correctly.");
        }
        if (!publicKey.getAlgorithm().equals("RSA")) {
            throw new InvalidKeyException("Current scene only supports rsa key, not " + publicKey.getAlgorithm() + ". Please specify the correct biz or biz public Key.");
        }
        byte[] encoded = secretKey.getEncoded();
        try {
            if (encoded == null) {
                throw new k2.c("plain is null");
            }
            Cipher cipher = Cipher.getInstance("RSA/None/OAEPPadding");
            cipher.init(1, publicKey);
            try {
                return cipher.doFinal(encoded);
            } catch (IllegalBlockSizeException unused) {
                throw new IllegalBlockSizeException("Data is too large for key size, input must be under " + ((((RSAPublicKey) publicKey).getModulus().bitLength() / 8) - 41) + " bytes.");
            }
        } catch (InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException | k2.c e10) {
            throw new c2.c(e10);
        }
    }

    public static SecretKeySpec b(PublicKey publicKey, int i7, r7.b bVar) throws NoSuchAlgorithmException, c2.c, InvalidKeyException, InvalidAlgorithmParameterException {
        if (!(publicKey instanceof ECPublicKey)) {
            throw new InvalidKeyException("Only supports 'ECPublicKey' type, not '".concat(publicKey.getClass().getName()));
        }
        ECParameterSpec params = ((ECPublicKey) publicKey).getParams();
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC");
        keyPairGenerator.initialize(params, new SecureRandom());
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        PublicKey publicKey2 = keyPairGenerateKeyPair.getPublic();
        PrivateKey privateKey = keyPairGenerateKeyPair.getPrivate();
        bVar.f8510a = publicKey2.getEncoded();
        try {
            if (privateKey == null || publicKey == null) {
                throw new k2.c("privateKey is null or publicKey is null");
            }
            KeyAgreement keyAgreement = KeyAgreement.getInstance("ECDH");
            keyAgreement.init(privateKey);
            keyAgreement.doPhase(publicKey, true);
            byte[] bArrGenerateSecret = keyAgreement.generateSecret();
            byte[] bArr = new byte[32];
            Arrays.fill(bArr, (byte) 0);
            byte[] bytes = "".getBytes(StandardCharsets.UTF_8);
            try {
                if (bytes == null) {
                    throw new k2.c("info is null");
                }
                Mac mac = Mac.getInstance("HmacSHA256");
                if (i7 > mac.getMacLength() * 255 || i7 < 0) {
                    throw new k2.c("keyLen is too large or negative");
                }
                if (bArr.length == 0) {
                    bArr = new byte[mac.getMacLength()];
                }
                mac.init(new SecretKeySpec(bArr, "HmacSHA256"));
                byte[] bArr2 = new byte[i7];
                mac.init(new SecretKeySpec(mac.doFinal(bArrGenerateSecret), "HmacSHA256"));
                byte[] bArrDoFinal = new byte[0];
                int i10 = 1;
                int length = 0;
                while (true) {
                    mac.update(bArrDoFinal);
                    mac.update(bytes);
                    mac.update((byte) i10);
                    bArrDoFinal = mac.doFinal();
                    if (bArrDoFinal.length + length >= i7) {
                        System.arraycopy(bArrDoFinal, 0, bArr2, length, i7 - length);
                        return new SecretKeySpec(bArr2, "AES");
                    }
                    System.arraycopy(bArrDoFinal, 0, bArr2, length, bArrDoFinal.length);
                    length += bArrDoFinal.length;
                    i10++;
                }
            } catch (InvalidKeyException | NoSuchAlgorithmException | k2.c e10) {
                throw new c2.c(e10);
            }
        } catch (InvalidKeyException | NoSuchAlgorithmException | k2.c e11) {
            throw new c2.c(e11);
        }
    }

    public static String c(y yVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cipher", Base64.encodeToString((byte[]) yVar.f8691b, 2));
        jSONObject.put("iv", Base64.encodeToString((byte[]) yVar.f8692c, 2));
        return jSONObject.toString();
    }
}
