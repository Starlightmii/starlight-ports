package com.allawn.cryptography.filecipher;

import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyProtection;
import androidx.view.e;
import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.digitalenvelope.EciesDigitalEnvelope;
import com.allawn.cryptography.digitalenvelope.RsaDigitalEnvelope;
import com.allawn.cryptography.digitalenvelope.entity.DigitalEnvelopeCipherEnum;
import com.allawn.cryptography.digitalenvelope.entity.EciesNegotiationParam;
import com.allawn.cryptography.util.Base64Utils;
import com.allawn.cryptography.util.FileUtil;
import com.allawn.cryptography.util.KeyUtil;
import com.allawn.cryptography.util.LogUtil;
import dc.a;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import java.util.List;
import java.util.concurrent.locks.ReadWriteLock;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class FileCipherKeyManager {
    private static final String DEFAULT_ENCRYPT_ALGORITHM = "AES_GCM_NO_PADDING";
    private static final String DEFAULT_ENCRYPT_KEY_LENGTH = "SHA256";
    private static final String DEK_ADDITIONAL_ALIAS = "_dek_otci";
    private static final String DEK_CIPHER = "dekCipher";
    private static final String DEK_CIPHERTEXT_FILE = "_dekCipherText";
    private static final String DEK_CIPHER_FOLDER = "dekcipher/";
    private static final String DEK_ENVELOPE = "dekEnvelope";
    private static final String DEK_IV = "dekIV";
    private static final int DEK_LENGTH = 32;
    private static final String HEADER_ALGORITHM = "algorithm";
    private static final String HEADER_CERT_VERSION = "certVersion";
    private static final String HEADER_CIPHER_INFO = "cipherInfo";
    private static final String HEADER_DEK = "dek";
    private static final String HEADER_VERSION = "version";
    private static final String IMPORT_KEYSTORE = "isImportKeystore";
    private static final String KEK_ADDITIONAL_ALIAS = "_kek_otci";
    private static final String KEYSTORE = "AndroidKeyStore";
    private static final String KEY_AES_ALGORITHM = "AES/GCM/NoPadding";
    private static final int RANDOM_RANGE = 10000;
    private static final String TAG = "FileCipherKeyManager";

    /* JADX WARN: Code duplicated, block: B:10:0x0032  */
    private static SecretKey decryptDek(String str, byte[] bArr, byte[] bArr2) throws BadPaddingException, IllegalBlockSizeException, KeyStoreException {
        SecretKey secretKey;
        try {
            KeyStore keyStore = KeyStore.getInstance(KEYSTORE);
            keyStore.load(null);
            String str2 = str + KEK_ADDITIONAL_ALIAS;
            if (keyStore.containsAlias(str2)) {
                KeyStore.Entry entry = keyStore.getEntry(str2, null);
                if (entry instanceof KeyStore.SecretKeyEntry) {
                    secretKey = ((KeyStore.SecretKeyEntry) entry).getSecretKey();
                } else {
                    secretKey = null;
                }
            } else {
                secretKey = null;
            }
            if (secretKey == null) {
                return null;
            }
            try {
                Cipher cipher = Cipher.getInstance(KEY_AES_ALGORITHM);
                cipher.init(2, secretKey, new GCMParameterSpec(128, bArr2));
                return KeyUtil.bytesToSecretKey(cipher.doFinal(bArr), KeyUtil.AES);
            } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e3) {
                throw new KeyStoreException("Cipher init error. ", e3);
            }
        } catch (IOException | KeyStoreException | NoSuchAlgorithmException | UnrecoverableEntryException | CertificateException e10) {
            throw new KeyStoreException("Get kek error.", e10);
        }
    }

    public static void deleteDekAllData(Context context, String str) {
        FileUtil.getFile(DEK_CIPHER_FOLDER + str + DEK_CIPHERTEXT_FILE, context).delete();
        deleteDekInKeyStore(str);
        deleteKekInKeyStore(str);
    }

    private static void deleteDekInKeyStore(String str) {
        deleteInKeyStore(e.l(str, DEK_ADDITIONAL_ALIAS));
    }

    private static void deleteInKeyStore(String str) {
        try {
            KeyStore keyStore = KeyStore.getInstance(KEYSTORE);
            keyStore.load(null);
            if (keyStore.containsAlias(str)) {
                keyStore.deleteEntry(str);
            }
        } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException e3) {
            LogUtil.w(TAG, "deleteInKeyStore error. " + e3);
        }
    }

    private static void deleteKekInKeyStore(String str) {
        deleteInKeyStore(e.l(str, KEK_ADDITIONAL_ALIAS));
    }

    private static String digitalEnvelopeEncryptDek(byte[] bArr, PublicKey publicKey, long j2) throws EncryptException, JSONException, InvalidKeyException {
        String strEncrypt;
        String algorithm = publicKey.getAlgorithm();
        if (KeyUtil.RSA.equals(algorithm)) {
            RsaDigitalEnvelope rsaDigitalEnvelope = new RsaDigitalEnvelope(DigitalEnvelopeCipherEnum.AES256GCM);
            rsaDigitalEnvelope.setEncryptPublicKey(publicKey);
            strEncrypt = rsaDigitalEnvelope.encrypt(bArr);
        } else {
            if (!KeyUtil.EC.equals(algorithm)) {
                throw new InvalidKeyException(e.l(algorithm, " public key is not currently supported."));
            }
            EciesDigitalEnvelope eciesDigitalEnvelope = new EciesDigitalEnvelope(DigitalEnvelopeCipherEnum.AES256GCM);
            eciesDigitalEnvelope.setNegotiationParam(new EciesNegotiationParam(true, null));
            eciesDigitalEnvelope.setEncryptPublicKey(publicKey);
            strEncrypt = eciesDigitalEnvelope.encrypt(bArr);
        }
        JSONObject jSONObject = new JSONObject(strEncrypt);
        JSONObject jSONObject2 = jSONObject.getJSONObject("cipherInfo");
        jSONObject.remove("cipherInfo");
        jSONObject.put(HEADER_CERT_VERSION, j2);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(HEADER_DEK, jSONObject2);
        jSONObject3.put(HEADER_ALGORITHM, new JSONArray().put(algorithm).put(DEFAULT_ENCRYPT_ALGORITHM).put(DEFAULT_ENCRYPT_KEY_LENGTH));
        jSONObject3.put("cipherInfo", jSONObject);
        jSONObject3.put("version", (System.currentTimeMillis() * 10000) + ((long) new SecureRandom().nextInt(10000)));
        return jSONObject3.toString();
    }

    private static void encryptDek(String str, byte[] bArr, JSONObject jSONObject) throws JSONException, KeyStoreException {
        try {
            String str2 = str + KEK_ADDITIONAL_ALIAS;
            KeyGenerator keyGenerator = KeyGenerator.getInstance(KeyUtil.AES, KEYSTORE);
            keyGenerator.init(new KeyGenParameterSpec.Builder(str2, 3).setBlockModes("CTR", "GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build());
            SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
            Cipher cipher = Cipher.getInstance(KEY_AES_ALGORITHM);
            cipher.init(1, secretKeyGenerateKey);
            byte[] bArrDoFinal = cipher.doFinal(bArr);
            byte[] iv = cipher.getIV();
            jSONObject.put(DEK_CIPHER, Base64Utils.encodeToString(bArrDoFinal));
            jSONObject.put(DEK_IV, Base64Utils.encodeToString(iv));
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchProviderException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e3) {
            throw new KeyStoreException(e3);
        }
    }

    public static FileCipherDekResponse generateDek(Context context, String str, boolean z10, PublicKey publicKey, long j2) throws EncryptException, JSONException, InvalidKeyException, KeyStoreException {
        byte[] bArr = new byte[32];
        new SecureRandom().nextBytes(bArr);
        SecretKey secretKeyBytesToSecretKey = KeyUtil.bytesToSecretKey(bArr, KeyUtil.AES);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(IMPORT_KEYSTORE, z10);
        String strDigitalEnvelopeEncryptDek = digitalEnvelopeEncryptDek(bArr, publicKey, j2);
        jSONObject.put(DEK_ENVELOPE, strDigitalEnvelopeEncryptDek);
        if (z10) {
            deleteKekInKeyStore(str);
            importDekToKeyStore(str, bArr);
        } else {
            deleteDekInKeyStore(str);
            encryptDek(str, bArr, jSONObject);
        }
        FileUtil.writeFile(jSONObject.toString(), a.u(DEK_CIPHER_FOLDER, str, DEK_CIPHERTEXT_FILE), false, context, (ReadWriteLock) null);
        return new FileCipherDekResponse(strDigitalEnvelopeEncryptDek, secretKeyBytesToSecretKey);
    }

    private static SecretKey getDekFromKeyStore(String str) throws KeyStoreException {
        try {
            KeyStore keyStore = KeyStore.getInstance(KEYSTORE);
            keyStore.load(null);
            String str2 = str + DEK_ADDITIONAL_ALIAS;
            if (keyStore.containsAlias(str2)) {
                KeyStore.Entry entry = keyStore.getEntry(str2, null);
                if (entry instanceof KeyStore.SecretKeyEntry) {
                    return ((KeyStore.SecretKeyEntry) entry).getSecretKey();
                }
            }
            return null;
        } catch (IOException | KeyStoreException | NoSuchAlgorithmException | UnrecoverableEntryException | CertificateException e3) {
            throw new KeyStoreException(e3);
        }
    }

    private static void importDekToKeyStore(String str, byte[] bArr) throws KeyStoreException {
        try {
            KeyStore keyStore = KeyStore.getInstance(KEYSTORE);
            keyStore.load(null);
            keyStore.setEntry(str + DEK_ADDITIONAL_ALIAS, new KeyStore.SecretKeyEntry(new SecretKeySpec(bArr, KeyUtil.AES)), new KeyProtection.Builder(3).setBlockModes("CTR", "GCM").setEncryptionPaddings("NoPadding").setRandomizedEncryptionRequired(false).build());
        } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException e3) {
            throw new KeyStoreException(e3);
        }
    }

    public static FileCipherDekResponse restoreDek(Context context, String str) throws JSONException, BadPaddingException, IllegalBlockSizeException, KeyStoreException {
        SecretKey secretKeyDecryptDek;
        List<String> file = FileUtil.readFile(FileUtil.getFile(DEK_CIPHER_FOLDER + str + DEK_CIPHERTEXT_FILE, context), null);
        if (file == null || file.size() != 1) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(file.get(0));
        String string = jSONObject.getString(DEK_ENVELOPE);
        if (jSONObject.getBoolean(IMPORT_KEYSTORE)) {
            secretKeyDecryptDek = getDekFromKeyStore(str);
        } else {
            secretKeyDecryptDek = decryptDek(str, Base64Utils.decodeFromString(jSONObject.getString(DEK_CIPHER)), Base64Utils.decodeFromString(jSONObject.getString(DEK_IV)));
        }
        return new FileCipherDekResponse(string, secretKeyDecryptDek);
    }
}
