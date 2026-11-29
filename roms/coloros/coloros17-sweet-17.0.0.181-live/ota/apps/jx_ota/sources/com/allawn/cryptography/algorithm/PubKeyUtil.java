package com.allawn.cryptography.algorithm;

import android.content.Context;
import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.entity.LongTermPublicKeyContainer;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.allawn.cryptography.security.keystore.CryptoKeyStore;
import com.allawn.cryptography.util.Base64Utils;
import com.allawn.cryptography.util.FileUtil;
import com.allawn.cryptography.util.KeyUtil;
import com.allawn.cryptography.util.LogUtil;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class PubKeyUtil {
    private static final String ALG_TAG = "alg";
    private static final String ALIAS_TAG = "alias";
    private static final String CIPHER_TAG = "cipher";
    private static final String EXPIRE_DATE_TAG = "expire_date";
    private static final String IV_TAG = "iv";
    private static final String KEY_ALIAS = "pubKeyIvb";
    private static final ReadWriteLock LOCK = new ReentrantReadWriteLock();
    private static final String PUBLIC_KEY_FILE = "trustLongTermPubKeyStore";
    private static final String PUB_KEY_TAG = "pub_key";
    private static final String TAG = "PubKeyUtil";
    private static final String TRANSFORMATION = "AES/CTR/NoPadding";
    private static ConcurrentHashMap<String, LongTermPublicKeyContainer> sPubKeyMap;

    public static boolean checkLongTermPublicKey(PublicKey publicKey, Context context) throws EncryptException {
        try {
            if (publicKey != null) {
                return getAlias(publicKey, context) != null;
            }
            throw new InvalidArgumentException("The publicKey is null");
        } catch (InvalidArgumentException | IOException | InvalidAlgorithmParameterException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | UnrecoverableEntryException | CertificateException e3) {
            throw new EncryptException(e3);
        }
    }

    private static String cipherToJsonString(byte[] bArr, byte[] bArr2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cipher", Base64Utils.encodeToString(bArr));
        jSONObject.put("iv", Base64Utils.encodeToString(bArr2));
        return jSONObject.toString();
    }

    public static void deleteLongTermPublicKey(String str, Context context) throws EncryptException {
        try {
            if (str == null) {
                throw new InvalidArgumentException("The key alias is null");
            }
            if (sPubKeyMap == null) {
                readKeyFile(context);
            }
            ConcurrentHashMap<String, LongTermPublicKeyContainer> concurrentHashMap = sPubKeyMap;
            if (concurrentHashMap != null) {
                concurrentHashMap.remove(str);
                updateKeyFile(context, sPubKeyMap, LOCK);
            }
        } catch (InvalidArgumentException | IOException | InvalidAlgorithmParameterException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | UnrecoverableEntryException | CertificateException e3) {
            throw new EncryptException(e3);
        }
    }

    private static String getAlias(PublicKey publicKey, Context context) throws NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException, NoSuchProviderException, InvalidAlgorithmParameterException, UnrecoverableEntryException {
        if (publicKey == null) {
            return null;
        }
        if (sPubKeyMap == null) {
            readKeyFile(context);
        }
        ConcurrentHashMap<String, LongTermPublicKeyContainer> concurrentHashMap = sPubKeyMap;
        if (concurrentHashMap != null) {
            Iterator<Map.Entry<String, LongTermPublicKeyContainer>> it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                LongTermPublicKeyContainer value = it.next().getValue();
                if (value != null && value.getPublicKey().equals(publicKey)) {
                    if (!value.isExpired()) {
                        return value.getAlias();
                    }
                    sPubKeyMap.remove(value.getAlias());
                    return null;
                }
            }
        }
        return null;
    }

    private static PublicKey getPublicKey(String str, Context context) throws NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException, NoSuchProviderException, InvalidAlgorithmParameterException, UnrecoverableEntryException {
        LongTermPublicKeyContainer longTermPublicKeyContainer;
        if (str == null) {
            return null;
        }
        if (sPubKeyMap == null) {
            readKeyFile(context);
        }
        ConcurrentHashMap<String, LongTermPublicKeyContainer> concurrentHashMap = sPubKeyMap;
        if (concurrentHashMap == null || (longTermPublicKeyContainer = concurrentHashMap.get(str)) == null) {
            return null;
        }
        if (!longTermPublicKeyContainer.isExpired()) {
            return longTermPublicKeyContainer.getPublicKey();
        }
        sPubKeyMap.remove(str);
        return null;
    }

    private static LongTermPublicKeyContainer jsonToLongTermPublicKeyContainer(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("alias");
            PublicKey publicKeyBytesToPublicKey = KeyUtil.bytesToPublicKey(Base64Utils.decodeFromString(jSONObject.getString(PUB_KEY_TAG)), jSONObject.getString(ALG_TAG));
            String strOptString = jSONObject.optString(EXPIRE_DATE_TAG);
            return new LongTermPublicKeyContainer(string, publicKeyBytesToPublicKey, !strOptString.isEmpty() ? new Date(Long.parseLong(strOptString)) : null);
        } catch (NoSuchAlgorithmException | InvalidKeySpecException | JSONException e3) {
            LogUtil.e(TAG, "jsonToLongTermPublicKeyContainer error: " + e3);
            return null;
        }
    }

    private static String pubKeyContainerToJson(String str, byte[] bArr, String str2, Date date) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("alias", str);
        jSONObject.put(PUB_KEY_TAG, Base64Utils.encodeToString(bArr));
        jSONObject.put(ALG_TAG, str2);
        if (date != null) {
            jSONObject.put(EXPIRE_DATE_TAG, String.valueOf(date.getTime()));
        }
        return jSONObject.toString();
    }

    private static void readKeyFile(Context context) throws NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException, NoSuchProviderException, InvalidAlgorithmParameterException, UnrecoverableEntryException {
        File file = new File(FileUtil.concat(context.getFilesDir().getAbsolutePath(), "trustPubKeyStore"));
        File file2 = FileUtil.getFile(PUBLIC_KEY_FILE, context);
        if (file.exists()) {
            SecretKey secretKeyCreateOrGetSecretKey = CryptoKeyStore.createOrGetSecretKey(context, KEY_ALIAS, "trustPubKeyStore");
            if (secretKeyCreateOrGetSecretKey == null) {
                throw new KeyStoreException("SecretKey generation error, unable to read public key list.");
            }
            if (readKeyFile(file, secretKeyCreateOrGetSecretKey, null)) {
                updateKeyFile(context, sPubKeyMap, LOCK);
                return;
            } else {
                FileUtil.moveFile(file, null, file2, LOCK);
                return;
            }
        }
        SecretKey secretKeyCreateOrGetSecretKey2 = CryptoKeyStore.createOrGetSecretKey(context, KEY_ALIAS, PUBLIC_KEY_FILE);
        if (secretKeyCreateOrGetSecretKey2 == null) {
            throw new KeyStoreException("SecretKey generation error, unable to read public key list.");
        }
        ReadWriteLock readWriteLock = LOCK;
        if (readKeyFile(file2, secretKeyCreateOrGetSecretKey2, readWriteLock)) {
            updateKeyFile(context, sPubKeyMap, readWriteLock);
        }
    }

    public static String saveLongTermPublicKey(PublicKey publicKey, Context context) throws EncryptException {
        return saveLongTermPublicKey(publicKey, null, context);
    }

    private static boolean updateKeyFile(Context context, Map<String, LongTermPublicKeyContainer> map, ReadWriteLock readWriteLock) {
        if (map == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<LongTermPublicKeyContainer> it = map.values().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getCipherInfo());
        }
        return FileUtil.writeFile((List<String>) arrayList, PUBLIC_KEY_FILE, false, context, readWriteLock);
    }

    public static String saveLongTermPublicKey(PublicKey publicKey, Date date, Context context) throws EncryptException {
        boolean z10;
        try {
            if (publicKey == null) {
                throw new InvalidArgumentException("The publicKey is null");
            }
            if (date != null && date.before(Calendar.getInstance().getTime())) {
                throw new InvalidArgumentException("The set expiration time is invalid");
            }
            if (sPubKeyMap == null) {
                readKeyFile(context);
            }
            String alias = getAlias(publicKey, context);
            if (alias != null) {
                LongTermPublicKeyContainer longTermPublicKeyContainer = sPubKeyMap.get(alias);
                if (longTermPublicKeyContainer != null) {
                    Date expireDate = longTermPublicKeyContainer.getExpireDate();
                    if (date == null) {
                        if (expireDate == null) {
                            return alias;
                        }
                    } else if (expireDate != null && expireDate.equals(date)) {
                        return alias;
                    }
                }
                z10 = false;
            } else {
                z10 = true;
            }
            String strEncodeToString = Base64Utils.encodeToString(HashUtil.sha256(publicKey.getEncoded()));
            String strPubKeyContainerToJson = pubKeyContainerToJson(strEncodeToString, publicKey.getEncoded(), publicKey.getAlgorithm(), date);
            LongTermPublicKeyContainer longTermPublicKeyContainer2 = new LongTermPublicKeyContainer(strEncodeToString, publicKey, date);
            SecretKey secretKeyCreateOrGetSecretKey = CryptoKeyStore.createOrGetSecretKey(context, KEY_ALIAS, PUBLIC_KEY_FILE);
            if (secretKeyCreateOrGetSecretKey == null) {
                throw new KeyStoreException("SecretKey generation error, unable to save current public key.");
            }
            Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
            cipher.init(1, secretKeyCreateOrGetSecretKey);
            longTermPublicKeyContainer2.setCipherInfo(cipherToJsonString(cipher.doFinal(strPubKeyContainerToJson.getBytes(StandardCharsets.UTF_8)), cipher.getIV()));
            sPubKeyMap.put(longTermPublicKeyContainer2.getAlias(), longTermPublicKeyContainer2);
            if (z10 ? FileUtil.writeFile(longTermPublicKeyContainer2.getCipherInfo(), PUBLIC_KEY_FILE, true, context, LOCK) : updateKeyFile(context, sPubKeyMap, LOCK)) {
                return strEncodeToString;
            }
            return null;
        } catch (InvalidArgumentException | IOException | InvalidAlgorithmParameterException | InvalidKeyException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | UnrecoverableEntryException | CertificateException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException | JSONException e3) {
            throw new EncryptException(e3);
        }
    }

    public static PublicKey checkLongTermPublicKey(String str, Context context) throws EncryptException {
        try {
            if (str != null) {
                return getPublicKey(str, context);
            }
            throw new InvalidArgumentException("The key alias is null");
        } catch (InvalidArgumentException | IOException | InvalidAlgorithmParameterException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | UnrecoverableEntryException | CertificateException e3) {
            throw new EncryptException(e3);
        }
    }

    public static void deleteLongTermPublicKey(PublicKey publicKey, Context context) throws EncryptException {
        try {
            if (publicKey != null) {
                String alias = getAlias(publicKey, context);
                if (alias != null) {
                    deleteLongTermPublicKey(alias, context);
                    return;
                }
                return;
            }
            throw new InvalidArgumentException("The publicKey is null");
        } catch (InvalidArgumentException | IOException | InvalidAlgorithmParameterException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | UnrecoverableEntryException | CertificateException e3) {
            throw new EncryptException(e3);
        }
    }

    private static boolean readKeyFile(File file, SecretKey secretKey, ReadWriteLock readWriteLock) {
        sPubKeyMap = new ConcurrentHashMap<>();
        boolean z10 = false;
        if (!file.exists()) {
            return false;
        }
        List<String> file2 = FileUtil.readFile(file, readWriteLock);
        if (file2 != null) {
            for (String str : file2) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    String string = jSONObject.getString("cipher");
                    String string2 = jSONObject.getString("iv");
                    Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
                    cipher.init(2, secretKey, new IvParameterSpec(Base64Utils.decodeFromString(string2)));
                    LongTermPublicKeyContainer longTermPublicKeyContainerJsonToLongTermPublicKeyContainer = jsonToLongTermPublicKeyContainer(new String(cipher.doFinal(Base64Utils.decodeFromString(string)), StandardCharsets.UTF_8));
                    if (longTermPublicKeyContainerJsonToLongTermPublicKeyContainer != null) {
                        if (longTermPublicKeyContainerJsonToLongTermPublicKeyContainer.isExpired()) {
                            z10 = true;
                        } else {
                            longTermPublicKeyContainerJsonToLongTermPublicKeyContainer.setCipherInfo(str);
                            sPubKeyMap.put(longTermPublicKeyContainerJsonToLongTermPublicKeyContainer.getAlias(), longTermPublicKeyContainerJsonToLongTermPublicKeyContainer);
                        }
                    }
                } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException | JSONException e3) {
                    LogUtil.e(TAG, "readKeyFile parsing a record error: " + e3);
                }
            }
        }
        return z10;
    }
}
