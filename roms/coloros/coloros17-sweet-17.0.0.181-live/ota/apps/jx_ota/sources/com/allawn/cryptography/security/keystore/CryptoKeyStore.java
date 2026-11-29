package com.allawn.cryptography.security.keystore;

import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.algorithm.AesUtil;
import com.allawn.cryptography.entity.CipherContainer;
import com.allawn.cryptography.entity.CryptoParameters;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.allawn.cryptography.security.keystore.entity.EcKeyGenParameterSpec;
import com.allawn.cryptography.security.keystore.entity.KeyPairContainer;
import com.allawn.cryptography.util.FileUtil;
import com.allawn.cryptography.util.KeyUtil;
import com.allawn.cryptography.util.LogUtil;
import com.coloros.operationmanual.sdk.a;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class CryptoKeyStore {
    private static final String ANDROID_KEY_STORE = "AndroidKeyStore";
    private static final String EC_KEYPAIR_ALIAS = "pki_sdk_ecKeyPairGen_key";
    private static final String EC_KEYPAIR_FOLDER = "eckeypairstore";
    private static final ReadWriteLock LOCK = new ReentrantReadWriteLock();
    private static final String TAG = "CryptoKeyStore";

    public static SecretKey createOrGetSecretKey(Context context, String str, String str2) throws NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException, NoSuchProviderException, InvalidAlgorithmParameterException, UnrecoverableEntryException {
        return createOrGetSecretKey(str, new a(context, 1, str2));
    }

    public static SecretKey createOrGetSecretKeyToSP(Context context, String str, String str2) throws KeyStoreException {
        try {
            return createOrGetSecretKey(str, new a(context, 2, str2));
        } catch (IOException | InvalidAlgorithmParameterException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | UnrecoverableEntryException | CertificateException e3) {
            LogUtil.e(TAG, "createOrGetSecretKeyToSP error. " + e3);
            throw new KeyStoreException(e3);
        }
    }

    public static void deleteEcKeyPair(Context context, String str) throws EncryptException {
        try {
            KeyStore keyStore = KeyStore.getInstance(ANDROID_KEY_STORE);
            keyStore.load(null);
            if (keyStore.containsAlias(str)) {
                LogUtil.d(TAG, "deleteEcKeyPair key pair is recorded in the android keystore, delete now, alias = " + str);
                keyStore.deleteEntry(str);
                return;
            }
            File file = FileUtil.getFile(FileUtil.concat(EC_KEYPAIR_FOLDER, str), context);
            if (file.exists()) {
                LogUtil.d(TAG, "deleteEcKeyPair key pair is recorded in the private directory, delete now, alias = " + str);
                file.delete();
            }
        } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException e3) {
            throw new EncryptException(e3);
        }
    }

    public static void deleteKeyEntry(String str) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        KeyStore keyStore = KeyStore.getInstance(ANDROID_KEY_STORE);
        keyStore.load(null);
        if (keyStore.containsAlias(str)) {
            keyStore.deleteEntry(str);
        }
    }

    public static KeyPair generateEcKeyPair(Context context, EcKeyGenParameterSpec ecKeyGenParameterSpec) throws EncryptException {
        try {
            String keystoreAlias = ecKeyGenParameterSpec.getKeystoreAlias();
            ecKeyGenParameterSpec.getPurposes();
            int i9 = 64;
            if ((ecKeyGenParameterSpec.getPurposes() & 64) != 0 && (ecKeyGenParameterSpec.getPurposes() & 4) != 0) {
                i9 = 68;
            } else if ((ecKeyGenParameterSpec.getPurposes() & 64) == 0) {
                i9 = 4;
            }
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(KeyUtil.EC, ANDROID_KEY_STORE);
            KeyGenParameterSpec.Builder digests = new KeyGenParameterSpec.Builder(ecKeyGenParameterSpec.getKeystoreAlias(), i9).setAlgorithmParameterSpec(new ECGenParameterSpec(ecKeyGenParameterSpec.getStdName())).setDigests("NONE", "SHA-1", "SHA-224", "SHA-256", "SHA-384", "SHA-512");
            if (ecKeyGenParameterSpec.getExpireTimeInMillis() != -1) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(ecKeyGenParameterSpec.getExpireTimeInMillis());
                digests.setCertificateNotAfter(calendar.getTime());
            }
            keyPairGenerator.initialize(digests.build());
            File file = FileUtil.getFile(FileUtil.concat(EC_KEYPAIR_FOLDER, keystoreAlias), context);
            if (file.exists()) {
                file.delete();
            }
            KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
            LogUtil.d(TAG, "generateEcKeyPair generate success(android keystore solution), alias = " + keystoreAlias);
            return keyPairGenerateKeyPair;
        } catch (InvalidArgumentException | IOException | InvalidAlgorithmParameterException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | UnrecoverableEntryException | CertificateException | JSONException e3) {
            throw new EncryptException(e3);
        }
    }

    public static KeyPair getEcKeyPair(Context context, String str) throws EncryptException {
        try {
            KeyStore keyStore = KeyStore.getInstance(ANDROID_KEY_STORE);
            keyStore.load(null);
            if (keyStore.containsAlias(str)) {
                LogUtil.d(TAG, "getEcKeyPair key pair is recorded in the android keystore, alias = " + str);
                X509Certificate x509Certificate = (X509Certificate) keyStore.getCertificate(str);
                if (!x509Certificate.getNotAfter().before(Calendar.getInstance().getTime())) {
                    return new KeyPair(x509Certificate.getPublicKey(), (PrivateKey) keyStore.getKey(str, null));
                }
                LogUtil.d(TAG, "getEcKeyPair certificate has expired and has been deleted, alias = " + str);
                keyStore.deleteEntry(str);
                return null;
            }
            File file = FileUtil.getFile(FileUtil.concat(EC_KEYPAIR_FOLDER, str), context);
            if (file.exists()) {
                LogUtil.d(TAG, "getEcKeyPair key pair is recorded in the private directory, alias = " + str);
                KeyPairContainer keyPairFile = readKeyPairFile(context, str);
                if (keyPairFile != null) {
                    if (!keyPairFile.isExpired()) {
                        return keyPairFile.getKeyPair();
                    }
                    LogUtil.d(TAG, "getEcKeyPair key pair has expired and has been deleted, alias = " + str);
                    file.delete();
                    return null;
                }
            }
            return null;
        } catch (InvalidArgumentException | IOException | InvalidAlgorithmParameterException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | UnrecoverableEntryException | CertificateException | InvalidKeySpecException | JSONException e3) {
            throw new EncryptException(e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$createOrGetSecretKey$0(String str, Context context) {
        if (str != null) {
            File file = FileUtil.getFile(FileUtil.concat(str), context);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$createOrGetSecretKeyToSP$1(String str, Context context) {
        if (str != null) {
            FileUtil.deleteSharedPreferences(context, str);
        }
    }

    private static KeyPairContainer readKeyPairFile(Context context, String str) throws EncryptException, JSONException, InvalidKeySpecException, NoSuchAlgorithmException, InvalidArgumentException, IOException, CertificateException, KeyStoreException, NoSuchProviderException, InvalidAlgorithmParameterException, UnrecoverableEntryException {
        List<String> file;
        KeyPairContainer keyPairContainerJsonToKeyPair;
        SecretKey secretKeyCreateOrGetSecretKey = createOrGetSecretKey(context, EC_KEYPAIR_ALIAS, EC_KEYPAIR_FOLDER);
        if (secretKeyCreateOrGetSecretKey == null) {
            throw new KeyStoreException("SecretKey generation error, unable to read key pair list.");
        }
        File file2 = FileUtil.getFile(FileUtil.concat(EC_KEYPAIR_FOLDER, str), context);
        if (file2.exists() && (file = FileUtil.readFile(file2, LOCK)) != null) {
            for (String str2 : file) {
                CipherContainer cipherContainerJsonToCipherContainer = Util.jsonToCipherContainer(str2);
                if (cipherContainerJsonToCipherContainer != null && (keyPairContainerJsonToKeyPair = Util.jsonToKeyPair(new String(AesUtil.decrypt(new CryptoParameters.Builder().setCryptoText(cipherContainerJsonToCipherContainer.getCipher()).setKey(secretKeyCreateOrGetSecretKey).setIV(cipherContainerJsonToCipherContainer.getIv()).build()), StandardCharsets.UTF_8))) != null) {
                    keyPairContainerJsonToKeyPair.setCipherInfo(str2);
                    return keyPairContainerJsonToKeyPair;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1013)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:967)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:117)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
     */
    public static SecretKey createOrGetSecretKey(String str, Runnable runnable) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, UnrecoverableEntryException, InvalidAlgorithmParameterException {
        KeyStore keyStore = KeyStore.getInstance(ANDROID_KEY_STORE);
        keyStore.load(null);
        if (keyStore.containsAlias(str)) {
            return ((KeyStore.SecretKeyEntry) keyStore.getEntry(str, null)).getSecretKey();
        }
        if (runnable != null) {
            runnable.run();
        }
        KeyGenerator keyGenerator = KeyGenerator.getInstance(KeyUtil.AES, ANDROID_KEY_STORE);
        keyGenerator.init(new KeyGenParameterSpec.Builder(str, 3).setBlockModes("CTR", "GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build());
        return keyGenerator.generateKey();
    }
}
