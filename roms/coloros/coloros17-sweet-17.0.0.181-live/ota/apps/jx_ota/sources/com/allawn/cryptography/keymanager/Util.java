package com.allawn.cryptography.keymanager;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.view.e;
import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.algorithm.AesUtil;
import com.allawn.cryptography.algorithm.HashUtil;
import com.allawn.cryptography.data.source.memory.BizCertMemoryDataSource;
import com.allawn.cryptography.entity.CipherContainer;
import com.allawn.cryptography.entity.CryptoParameters;
import com.allawn.cryptography.exception.BizDataNotFoundException;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.allawn.cryptography.keymanager.entity.ApplicationKeyPairs;
import com.allawn.cryptography.keymanager.entity.UpgradeCertResponse;
import com.allawn.cryptography.security.cert.CertUtils;
import com.allawn.cryptography.security.cert.CertificateTrustManager;
import com.allawn.cryptography.security.cert.TrustCAListEnum;
import com.allawn.cryptography.security.keystore.CryptoKeyStore;
import com.allawn.cryptography.security.keystore.entity.EcKeyGenParameterSpec;
import com.allawn.cryptography.util.Base64Utils;
import com.allawn.cryptography.util.CipherUtil;
import com.allawn.cryptography.util.DateUtil;
import com.allawn.cryptography.util.FileUtil;
import com.allawn.cryptography.util.KeyUtil;
import com.allawn.cryptography.util.LogUtil;
import com.allawn.cryptography.util.PackUtil;
import com.heytap.backup.sdk.common.plugin.BRPluginConfig;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.security.spec.InvalidKeySpecException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import javax.crypto.SecretKey;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class Util {
    private static final String ACCESS_ID = "accessId";
    private static final String ACCOUNT_MSG_HASH = "accountHash";
    private static final String BIZ_CERTS_FILE = "allbizcerts";
    private static final String BIZ_CERTS_SP = "pki_sdk_biz_certs_sp";
    private static final int BIZ_CERTS_SP_CAPACITY = 5;
    private static final String BIZ_CERT_KEY_ALIAS = "pki_sdk_all_bizCerts_alias_v2";
    private static final String BIZ_ID = "bizId";
    private static final String BIZ_MULTIPLE_VERSION_CERTS_ALIAS = "pki_sdk_version_certs_alias_";
    private static final String BIZ_MULTIPLE_VERSION_CERTS_SP = "pki_sdk_version_certs_sp_";
    private static final String CERTS_VERSION_TAG = "version";
    private static final String DEVICE_ID = "deviceId";
    private static final String ENCRYPT_CERT = "cert4Encrypt";
    private static final String ENCRYPT_KEY = "localKey4Encrypt";
    private static final String INVALID_TIME = "invalidTime";
    private static final String IS_TRUST = "isTrust";
    private static final String KEYS_VERSION = "version";
    private static final String KEY_ALIAS_SPLICE_IDENTIFIER = "&";
    private static final String KEY_ENCRYPT_ALIAS = "pki_sdk_key4Encrypt";
    private static final String KEY_SIGN_ALIAS = "pki_sdk_key4Sign";
    private static final String LOCAL_KEY_ALIAS = "pki_sdk_all_localKeys_alias_v2";
    private static final String MODIFIED_DATE_TAG = "modifiedDate";
    private static final long NO_VERSION = -1;
    private static final String PRIORITY_IDENTIFIER = ":p:";
    private static final String PRIORITY_TAG = "priority";
    private static final String REGISTER_KEY_FILE = "allregisterkeysrecord";
    private static final String REGISTER_KEY_SP = "pki_sdk_register_local_key_sp";
    private static final String SHA256_HOST = "sha256_host";
    private static final String SIGN_CERT = "cert4Sign";
    private static final String SIGN_KEY = "localKey4Sign";
    private static final String TAG = "Util";

    private static List<String> cutPriorityList(SharedPreferences sharedPreferences, List<String> list, List<String> list2, int i9, String str) {
        if (list == null) {
            list = sortBizCertificateWithVersion(sharedPreferences);
            i9++;
        }
        if (str != null) {
            list.remove(str);
            list.add(str);
        }
        if (list.size() <= i9 || i9 <= 0) {
            return list;
        }
        list2.addAll(list.subList(0, i9));
        return list.subList(i9, list.size());
    }

    private static String decryptARecord(String str, SecretKey secretKey) throws EncryptException, JSONException, InvalidArgumentException {
        CipherContainer cipherContainerUnwrap = CipherUtil.unwrap(str);
        return new String(AesUtil.decrypt(new CryptoParameters.Builder().setAlgorithm(CryptoParameters.AlgorithmEnum.AES_GCM_NOPADDING).setCryptoText(cipherContainerUnwrap.getCipher()).setKey(secretKey).setIV(cipherContainerUnwrap.getIv()).build()), StandardCharsets.UTF_8);
    }

    private static JSONObject decryptHashHostToJSONObject(String str, SecretKey secretKey) {
        if (str.equals("")) {
            return null;
        }
        try {
            return new JSONObject(decryptARecord(str, secretKey));
        } catch (EncryptException | InvalidArgumentException | JSONException e3) {
            LogUtil.w(TAG, "decryptHashHostToJSONObject decrypt error. " + e3);
            return null;
        }
    }

    public static void deleteApplicationKeyPairsKeystoreData(Context context, ApplicationKeyPairs applicationKeyPairs) {
        if (applicationKeyPairs == null) {
            return;
        }
        String aliasForEncrypt = applicationKeyPairs.getAliasForEncrypt();
        String aliasForSign = applicationKeyPairs.getAliasForSign();
        if (aliasForEncrypt == null || aliasForSign == null) {
            return;
        }
        try {
            CryptoKeyStore.deleteEcKeyPair(context, aliasForEncrypt);
            CryptoKeyStore.deleteEcKeyPair(context, aliasForSign);
        } catch (EncryptException e3) {
            LogUtil.w(TAG, "deleteApplicationKeyPairsKeystoreData delete key pair error. " + e3);
        }
    }

    public static void deleteBizCertRecordInSP(Context context, String str) {
        FileUtil.deleteSharedPreferences(context, BIZ_MULTIPLE_VERSION_CERTS_SP + str);
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(BIZ_CERTS_SP, 0).edit();
        editorEdit.remove(str);
        editorEdit.apply();
    }

    private static void deleteBizVersionCertificateSP(Set<String> set, Context context) {
        for (String str : set) {
            FileUtil.deleteSharedPreferences(context, BIZ_MULTIPLE_VERSION_CERTS_SP + str);
            try {
                CryptoKeyStore.deleteKeyEntry(BIZ_MULTIPLE_VERSION_CERTS_ALIAS + str);
            } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException e3) {
                LogUtil.w(TAG, "deleteBizVersionCertificateSP delete key entry error. " + e3);
            }
        }
    }

    public static void deleteLocalBizKeyPairsKeystoreData(Context context, String str, String str2) {
        String strSpliceKeyAlias = spliceKeyAlias(KEY_ENCRYPT_ALIAS, str, str2);
        String strSpliceKeyAlias2 = spliceKeyAlias(KEY_SIGN_ALIAS, str, str2);
        try {
            CryptoKeyStore.deleteEcKeyPair(context, strSpliceKeyAlias);
            CryptoKeyStore.deleteEcKeyPair(context, strSpliceKeyAlias2);
        } catch (EncryptException e3) {
            LogUtil.w(TAG, "deleteLocalBizKeyPairsKeystoreData delete key pair error. " + e3);
        }
    }

    private static String encryptABizCertRecord(UpgradeCertResponse upgradeCertResponse, SecretKey secretKey) throws EncryptException, JSONException, InvalidArgumentException, CertificateEncodingException {
        if (upgradeCertResponse == null || upgradeCertResponse.isNull()) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(BIZ_ID, upgradeCertResponse.getBizId());
        jSONObject.put(BRPluginConfig.VERSION, upgradeCertResponse.getVersion());
        jSONObject.put(SIGN_CERT, Base64Utils.encodeToString(upgradeCertResponse.getCert4Sign().getEncoded()));
        jSONObject.put(ENCRYPT_CERT, Base64Utils.encodeToString(upgradeCertResponse.getCert4Encrypt().getEncoded()));
        return encryptARecord(jSONObject.toString(), secretKey);
    }

    private static String encryptARecord(String str, SecretKey secretKey) throws EncryptException, JSONException, InvalidArgumentException {
        return CipherUtil.wrap(AesUtil.encrypt(new CryptoParameters.Builder().setAlgorithm(CryptoParameters.AlgorithmEnum.AES_GCM_NOPADDING).setKey(secretKey).setCryptoText(str.getBytes(StandardCharsets.UTF_8)).build()));
    }

    public static String encryptApplicationKeyRecord(ApplicationKeyPairs applicationKeyPairs, String str, Context context) throws EncryptException, JSONException, InvalidArgumentException, KeyStoreException {
        if (applicationKeyPairs == null) {
            return null;
        }
        SecretKey secretKeyCreateOrGetSecretKeyToSP = CryptoKeyStore.createOrGetSecretKeyToSP(context, LOCAL_KEY_ALIAS, REGISTER_KEY_SP);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(BIZ_ID, applicationKeyPairs.getBizId());
        if (applicationKeyPairs.getVersion() != null) {
            jSONObject.put(BRPluginConfig.VERSION, applicationKeyPairs.getVersion());
        }
        jSONObject.put(SIGN_KEY, Base64Utils.encodeToString(applicationKeyPairs.getPublicKeyForSign().getEncoded()));
        jSONObject.put(ENCRYPT_KEY, Base64Utils.encodeToString(applicationKeyPairs.getPublicKeyForEncrypt().getEncoded()));
        jSONObject.put(ACCESS_ID, applicationKeyPairs.getAccessId());
        jSONObject.put(SHA256_HOST, HashUtil.sha256(str));
        jSONObject.put(DEVICE_ID, applicationKeyPairs.getDevice());
        jSONObject.put(IS_TRUST, applicationKeyPairs.isRegisterWithTrustRoot());
        jSONObject.put(ACCOUNT_MSG_HASH, applicationKeyPairs.getAccountAuthMsgHash());
        jSONObject.put(INVALID_TIME, applicationKeyPairs.getInvalidTime());
        return encryptARecord(jSONObject.toString(), secretKeyCreateOrGetSecretKeyToSP);
    }

    private static String encryptHashHost(Map<String, String> map, SecretKey secretKey) throws EncryptException, JSONException, InvalidArgumentException {
        JSONObject jSONObject = new JSONObject();
        for (String str : map.keySet()) {
            try {
                jSONObject.put(str, HashUtil.sha256(map.get(str)));
            } catch (JSONException e3) {
                LogUtil.w(TAG, "encryptHashHost json put error. " + e3);
            }
        }
        return encryptARecord(jSONObject.toString(), secretKey);
    }

    private static boolean extractBizCert(Context context, BizCertMemoryDataSource bizCertMemoryDataSource, String str, String str2, SecretKey secretKey) {
        try {
            UpgradeCertResponse upgradeCertResponseRestoreBizCertificate = restoreBizCertificate(decryptARecord(str2, secretKey), str, -1L, context);
            UpgradeCertResponse upgradeCertResponse = bizCertMemoryDataSource.getUpgradeCertResponse(str);
            if (upgradeCertResponse == null || upgradeCertResponseRestoreBizCertificate == null) {
                return false;
            }
            upgradeCertResponse.assign(upgradeCertResponseRestoreBizCertificate);
            return true;
        } catch (EncryptException | BizDataNotFoundException | InvalidArgumentException | JSONException e3) {
            LogUtil.w(TAG, "extractBizCert read " + str + " record error. " + e3);
            return false;
        }
    }

    public static ApplicationKeyPairs generateInternalApplicationKeyPairs(Context context, String str, String str2) throws EncryptException, InvalidKeySpecException, NoSuchAlgorithmException {
        String strSpliceKeyAlias = spliceKeyAlias(KEY_ENCRYPT_ALIAS, str, str2);
        String strSpliceKeyAlias2 = spliceKeyAlias(KEY_SIGN_ALIAS, str, str2);
        try {
            KeyPair keyPairGenerateEcKeyPair = CryptoKeyStore.generateEcKeyPair(context, new EcKeyGenParameterSpec.Builder(strSpliceKeyAlias, 64).build());
            KeyPair keyPairGenerateEcKeyPair2 = CryptoKeyStore.generateEcKeyPair(context, new EcKeyGenParameterSpec.Builder(strSpliceKeyAlias2, 4).build());
            ApplicationKeyPairs applicationKeyPairs = new ApplicationKeyPairs(context);
            applicationKeyPairs.setBizId(str);
            applicationKeyPairs.setVersion(str2);
            applicationKeyPairs.setPublicKeyForSign(KeyUtil.bytesToPublicKey(keyPairGenerateEcKeyPair2.getPublic().getEncoded(), KeyUtil.EC), strSpliceKeyAlias2);
            applicationKeyPairs.setPublicKeyForEncrypt(KeyUtil.bytesToPublicKey(keyPairGenerateEcKeyPair.getPublic().getEncoded(), KeyUtil.EC), strSpliceKeyAlias);
            return applicationKeyPairs;
        } catch (EncryptException | NoSuchAlgorithmException | InvalidKeySpecException e3) {
            LogUtil.e(TAG, "generateInternalApplicationKeyPairs generate " + str + " application keys failed. " + e3);
            try {
                CryptoKeyStore.deleteEcKeyPair(context, strSpliceKeyAlias);
                CryptoKeyStore.deleteEcKeyPair(context, strSpliceKeyAlias2);
            } catch (EncryptException e10) {
                LogUtil.w(TAG, "generateInternalApplicationKeyPairs delete key pair error. " + e10);
            }
            throw e3;
        }
    }

    private static List<String> getAndUpdatePriorityList(SharedPreferences sharedPreferences, String str) {
        if (!sharedPreferences.contains("priority")) {
            return null;
        }
        List<String> certPriorityList = getCertPriorityList(sharedPreferences);
        if (certPriorityList != null && str != null) {
            certPriorityList.remove(str);
            certPriorityList.add(str);
        }
        return certPriorityList;
    }

    private static List<String> getCertPriorityList(SharedPreferences sharedPreferences) {
        String string = sharedPreferences.getString("priority", "");
        if (string.equals("")) {
            return null;
        }
        return new ArrayList(Arrays.asList(string.split(PRIORITY_IDENTIFIER)));
    }

    private static boolean getReusableBizList(JSONObject jSONObject, Map<String, String> map, Set<String> set, Set<String> set2) {
        HashMap map2 = new HashMap(map);
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                String string = jSONObject.getString(next);
                if (map2.containsKey(next) && string.equals(HashUtil.sha256((String) map2.get(next)))) {
                    set.add(next);
                } else {
                    set2.add(next);
                }
            } catch (JSONException unused) {
                set2.add(next);
            }
            map2.remove(next);
        }
        set2.addAll(map2.keySet());
        return set2.isEmpty();
    }

    public static Set<String> loadAllBizCertRecordInSP(Context context, BizCertMemoryDataSource bizCertMemoryDataSource, Map<String, String> map) {
        SecretKey secretKeyCreateOrGetSecretKeyToSP;
        File file = FileUtil.getFile(BIZ_CERTS_FILE, context);
        if (file.exists()) {
            LogUtil.d(TAG, "loadAllBizCertRecordInSP old BIZ_CERTS_FILE delete: " + file.delete());
        }
        try {
            secretKeyCreateOrGetSecretKeyToSP = CryptoKeyStore.createOrGetSecretKeyToSP(context, BIZ_CERT_KEY_ALIAS, BIZ_CERTS_SP);
        } catch (KeyStoreException e3) {
            LogUtil.w(TAG, "loadAllBizCertRecordInSP secretKey get error, unable to read biz certs. " + e3);
            secretKeyCreateOrGetSecretKeyToSP = null;
        }
        if (secretKeyCreateOrGetSecretKeyToSP != null) {
            return loadAllBizCertRecordInSP(secretKeyCreateOrGetSecretKeyToSP, context, bizCertMemoryDataSource, map);
        }
        deleteBizVersionCertificateSP(map.keySet(), context);
        return new HashSet();
    }

    private static ApplicationKeyPairs parseApplicationKeysRecord(String str, Context context, Set<String> set, Map<String, String> map, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString(BIZ_ID);
        String string2 = jSONObject.getString(BRPluginConfig.VERSION);
        if (set.contains(string)) {
            try {
                if (!jSONObject.getString(DEVICE_ID).equals(str2)) {
                    LogUtil.d(TAG, "parseApplicationKeysRecord device has changed, biz is " + string);
                    deleteLocalBizKeyPairsKeystoreData(context, string, string2);
                    return null;
                }
                if (!jSONObject.getString(SHA256_HOST).equals(HashUtil.sha256(map.get(string)))) {
                    LogUtil.d(TAG, "parseApplicationKeysRecord hostname has changed, biz is " + string);
                    deleteLocalBizKeyPairsKeystoreData(context, string, string2);
                    return null;
                }
                long jOptLong = jSONObject.optLong(INVALID_TIME, -1L);
                if (jOptLong != -1 && jOptLong >= DateUtil.now()) {
                    String string3 = jSONObject.getString(ACCESS_ID);
                    boolean z10 = jSONObject.getBoolean(IS_TRUST);
                    ApplicationKeyPairs internalKeys = parseInternalKeys(context, string, string2, jSONObject.getString(SIGN_KEY), jSONObject.getString(ENCRYPT_KEY));
                    if (internalKeys != null) {
                        internalKeys.setAccessId(string3);
                        internalKeys.setRegisterWithTrustRoot(z10);
                        internalKeys.setDeviceId(str2);
                        internalKeys.setInvalidTime(jOptLong);
                        String strOptString = jSONObject.optString(ACCOUNT_MSG_HASH);
                        if (!strOptString.isEmpty()) {
                            internalKeys.setAccountAuthMsgHash(strOptString);
                        }
                    }
                    return internalKeys;
                }
                LogUtil.d(TAG, "parseApplicationKeysRecord key has expired, biz is " + string);
                deleteLocalBizKeyPairsKeystoreData(context, string, string2);
                return null;
            } catch (JSONException unused) {
                LogUtil.d(TAG, "parseApplicationKeysRecord Incomplete records, biz is " + string);
                deleteLocalBizKeyPairsKeystoreData(context, string, string2);
            }
        } else {
            LogUtil.d(TAG, "parseApplicationKeysRecord the record that is no longer used, biz is " + string);
            deleteLocalBizKeyPairsKeystoreData(context, string, string2);
        }
        return null;
    }

    private static ApplicationKeyPairs parseInternalKeys(Context context, String str, String str2, String str3, String str4) {
        try {
            String strSpliceKeyAlias = spliceKeyAlias(KEY_ENCRYPT_ALIAS, str, str2);
            String strSpliceKeyAlias2 = spliceKeyAlias(KEY_SIGN_ALIAS, str, str2);
            KeyPair ecKeyPair = CryptoKeyStore.getEcKeyPair(context, strSpliceKeyAlias);
            KeyPair ecKeyPair2 = CryptoKeyStore.getEcKeyPair(context, strSpliceKeyAlias2);
            if (ecKeyPair == null || ecKeyPair2 == null) {
                LogUtil.d(TAG, "parseInternalKeys key pair is lost, biz is " + str + ", version is " + str2);
                return null;
            }
            if (!str4.equals(Base64Utils.encodeToString(ecKeyPair.getPublic().getEncoded()))) {
                LogUtil.w(TAG, "parseInternalKeys public key record for encrypt does not match, biz is " + str);
                return null;
            }
            if (!str3.equals(Base64Utils.encodeToString(ecKeyPair2.getPublic().getEncoded()))) {
                LogUtil.w(TAG, "parseInternalKeys public key record for sign does not match, biz is " + str);
                return null;
            }
            ApplicationKeyPairs applicationKeyPairs = new ApplicationKeyPairs(context);
            applicationKeyPairs.setBizId(str);
            applicationKeyPairs.setVersion(str2);
            applicationKeyPairs.setPublicKeyForEncrypt(KeyUtil.bytesToPublicKey(ecKeyPair.getPublic().getEncoded(), KeyUtil.EC), strSpliceKeyAlias);
            applicationKeyPairs.setPublicKeyForSign(KeyUtil.bytesToPublicKey(ecKeyPair2.getPublic().getEncoded(), KeyUtil.EC), strSpliceKeyAlias2);
            LogUtil.d(TAG, "parseInternalKeys successfully read a record, biz is " + str + ", version is " + str2);
            return applicationKeyPairs;
        } catch (EncryptException | NoSuchAlgorithmException | InvalidKeySpecException e3) {
            deleteLocalBizKeyPairsKeystoreData(context, str, str2);
            LogUtil.w(TAG, "parseInternalKeys failed to get key data. " + e3);
        }
    }

    public static void readAllLocalKeysRecordInSP(Context context, Set<String> set, BizCertMemoryDataSource bizCertMemoryDataSource, Map<String, String> map, String str) {
        File file = FileUtil.getFile(REGISTER_KEY_FILE, context);
        if (file.exists()) {
            LogUtil.d(TAG, "readAllLocalKeysRecordInSP old REGISTER_KEY_FILE delete: " + file.delete());
        }
        try {
            SecretKey secretKeyCreateOrGetSecretKeyToSP = CryptoKeyStore.createOrGetSecretKeyToSP(context, LOCAL_KEY_ALIAS, REGISTER_KEY_SP);
            SharedPreferences sharedPreferences = context.getSharedPreferences(REGISTER_KEY_SP, 0);
            Map<String, ?> all = sharedPreferences.getAll();
            if (all.isEmpty()) {
                LogUtil.d(TAG, "readAllLocalKeysRecordInSP no cache record");
                return;
            }
            HashMap map2 = new HashMap();
            for (String str2 : all.keySet()) {
                String string = sharedPreferences.getString(str2, "");
                if (string.equals("")) {
                    LogUtil.w(TAG, "readAllLocalKeysRecordInSP corrupted data, discard this record");
                } else {
                    try {
                        try {
                            ApplicationKeyPairs applicationKeysRecord = parseApplicationKeysRecord(decryptARecord(string, secretKeyCreateOrGetSecretKeyToSP), context, set, map, str);
                            if (applicationKeysRecord != null) {
                                String bizId = applicationKeysRecord.getBizId();
                                if (str2.equals(bizId)) {
                                    try {
                                        bizCertMemoryDataSource.setLocalBizKeyPairs(bizId, applicationKeysRecord);
                                        map2.put(bizId, string);
                                    } catch (EncryptException | InvalidArgumentException | NumberFormatException | JSONException e3) {
                                        e = e3;
                                        LogUtil.w(TAG, "readAllLocalKeysRecordInSP error parsing a record. " + e);
                                    }
                                } else {
                                    LogUtil.e(TAG, "readAllLocalKeysRecordInSP the record have been illegally altered, because " + bizId + " is not equal to " + str2);
                                }
                            }
                        } catch (EncryptException | InvalidArgumentException | NumberFormatException | JSONException e10) {
                            e = e10;
                        }
                    } catch (EncryptException | InvalidArgumentException | NumberFormatException | JSONException e11) {
                        e = e11;
                    }
                }
            }
            if (map2.isEmpty()) {
                FileUtil.deleteSharedPreferences(context, REGISTER_KEY_SP);
            } else if (map2.size() != all.size()) {
                updateSP(sharedPreferences, map2);
            }
        } catch (KeyStoreException e12) {
            LogUtil.w(TAG, "readAllLocalKeysRecordInSP secretKey generation error, unable to read register pub key record. " + e12);
        }
    }

    public static UpgradeCertResponse readBizCertificateByVersionInSP(Context context, String str, long j2) {
        String strD = e.D(BIZ_MULTIPLE_VERSION_CERTS_ALIAS, str);
        String strD2 = e.D(BIZ_MULTIPLE_VERSION_CERTS_SP, str);
        try {
            SecretKey secretKeyCreateOrGetSecretKeyToSP = CryptoKeyStore.createOrGetSecretKeyToSP(context, strD, strD2);
            SharedPreferences sharedPreferences = context.getSharedPreferences(strD2, 0);
            int size = sharedPreferences.getAll().size();
            String strValueOf = String.valueOf(j2);
            if (sharedPreferences.contains(strValueOf)) {
                String string = sharedPreferences.getString(strValueOf, "");
                if (string.equals("")) {
                    return null;
                }
                try {
                    UpgradeCertResponse upgradeCertResponseRestoreBizCertificate = restoreBizCertificate(decryptARecord(string, secretKeyCreateOrGetSecretKeyToSP), str, j2, context);
                    if (upgradeCertResponseRestoreBizCertificate != null && !upgradeCertResponseRestoreBizCertificate.isNull()) {
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        if (updateBizCertAndPriorityList(sharedPreferences, editorEdit, getAndUpdatePriorityList(sharedPreferences, strValueOf), size, strValueOf)) {
                            editorEdit.apply();
                        }
                    }
                    return upgradeCertResponseRestoreBizCertificate;
                } catch (EncryptException | InvalidArgumentException | JSONException e3) {
                    LogUtil.w(TAG, "readBizCertificateByVersionInSP decrypt " + str + "(" + j2 + ") certificate error. " + e3);
                }
            }
            return null;
        } catch (KeyStoreException e10) {
            LogUtil.w(TAG, "readBizCertificateByVersionInSP secretKey get error, unable to read " + str + " certificate. " + e10);
            return null;
        }
    }

    private static UpgradeCertResponse restoreBizCertificate(String str, String str2, long j2, Context context) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString(BIZ_ID);
            if (!string.equals(str2)) {
                LogUtil.d(TAG, "restoreBizCertificate non-specified biz, get biz id = ".concat(string));
                return null;
            }
            long j3 = jSONObject.getLong(BRPluginConfig.VERSION);
            if (j2 != -1 && j3 != j2) {
                LogUtil.d(TAG, "restoreBizCertificate non-specified version, get version = " + j3);
                return null;
            }
            X509Certificate certificate = CertUtils.readCertificate(Base64Utils.decodeFromString(jSONObject.getString(SIGN_CERT)));
            X509Certificate certificate2 = CertUtils.readCertificate(Base64Utils.decodeFromString(jSONObject.getString(ENCRYPT_CERT)));
            CertificateTrustManager certificateTrustManager = new CertificateTrustManager(TrustCAListEnum.OPLUS_LIST);
            certificateTrustManager.setContext(context);
            try {
                certificateTrustManager.check(certificate);
                certificateTrustManager.check(certificate2);
                UpgradeCertResponse upgradeCertResponse = new UpgradeCertResponse();
                upgradeCertResponse.assign(str2, certificate, certificate2, j3);
                LogUtil.d(TAG, "restoreBizCertificate successfully read " + str2 + "(" + j3 + ") certificate");
                return upgradeCertResponse;
            } catch (CertificateException e3) {
                LogUtil.w(TAG, "restoreBizCertificate certificate verification failed. " + e3);
                return null;
            }
        } catch (IOException | CertificateException | JSONException e10) {
            LogUtil.w(TAG, "restoreBizCertificate error parsing a record. " + e10);
        }
    }

    public static void saveBizCertRecordInSP(Context context, Set<String> set, BizCertMemoryDataSource bizCertMemoryDataSource, long j2) throws KeyStoreException {
        SecretKey secretKeyCreateOrGetSecretKeyToSP = CryptoKeyStore.createOrGetSecretKeyToSP(context, BIZ_CERT_KEY_ALIAS, BIZ_CERTS_SP);
        SharedPreferences sharedPreferences = context.getSharedPreferences(BIZ_CERTS_SP, 0);
        if (j2 == -1 && sharedPreferences.getString(MODIFIED_DATE_TAG, "").equals("")) {
            j2 = DateUtil.now();
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        ArrayList arrayList = new ArrayList();
        for (String str : set) {
            try {
                String strEncryptABizCertRecord = encryptABizCertRecord(bizCertMemoryDataSource.getUpgradeCertResponse(str), secretKeyCreateOrGetSecretKeyToSP);
                if (strEncryptABizCertRecord != null) {
                    editorEdit.putString(str, strEncryptABizCertRecord);
                    arrayList.add(strEncryptABizCertRecord);
                }
            } catch (EncryptException | BizDataNotFoundException | InvalidArgumentException | CertificateEncodingException | JSONException e3) {
                LogUtil.w(TAG, "saveBizCertRecordInSP pack " + str + " record error. " + e3);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        if (j2 != -1) {
            bizCertMemoryDataSource.setBizUpgradeTime(j2);
            try {
                editorEdit.putString(MODIFIED_DATE_TAG, encryptARecord(String.valueOf(j2), secretKeyCreateOrGetSecretKeyToSP));
            } catch (EncryptException | InvalidArgumentException | JSONException e10) {
                LogUtil.w(TAG, "saveBizCertRecordInSP encrypt upgrade time error. " + e10);
            }
        }
        editorEdit.apply();
    }

    public static void saveBizCertificateWithVersionRecordInSP(Context context, UpgradeCertResponse upgradeCertResponse) throws KeyStoreException {
        String bizId = upgradeCertResponse.getBizId();
        String strD = e.D(BIZ_MULTIPLE_VERSION_CERTS_ALIAS, bizId);
        String strD2 = e.D(BIZ_MULTIPLE_VERSION_CERTS_SP, bizId);
        SecretKey secretKeyCreateOrGetSecretKeyToSP = CryptoKeyStore.createOrGetSecretKeyToSP(context, strD, strD2);
        SharedPreferences sharedPreferences = context.getSharedPreferences(strD2, 0);
        long version = upgradeCertResponse.getVersion();
        try {
            String strEncryptABizCertRecord = encryptABizCertRecord(upgradeCertResponse, secretKeyCreateOrGetSecretKeyToSP);
            if (strEncryptABizCertRecord != null) {
                int size = sharedPreferences.getAll().size() + 1;
                String strValueOf = String.valueOf(version);
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString(strValueOf, strEncryptABizCertRecord);
                updateBizCertAndPriorityList(sharedPreferences, editorEdit, getAndUpdatePriorityList(sharedPreferences, strValueOf), size, strValueOf);
                editorEdit.apply();
            }
        } catch (EncryptException | InvalidArgumentException | CertificateEncodingException | JSONException e3) {
            LogUtil.w(TAG, "saveBizCertificateWithVersionRecordInSP encrypt " + bizId + "(" + version + ") certificate error. " + e3);
        }
    }

    public static void saveLocalKeysRecordInSP(Context context, Map<String, String> map) {
        if (map.isEmpty()) {
            return;
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(REGISTER_KEY_SP, 0).edit();
        for (String str : map.keySet()) {
            editorEdit.putString(str, map.get(str));
        }
        editorEdit.apply();
    }

    private static List<String> sortBizCertificateWithVersion(SharedPreferences sharedPreferences) {
        Long lValueOf;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (String str : sharedPreferences.getAll().keySet()) {
            try {
                lValueOf = Long.valueOf(Long.parseLong(str));
            } catch (NumberFormatException e3) {
                LogUtil.w(TAG, "sortBizCertificateWithVersion parse long error. " + e3);
                lValueOf = null;
            }
            if (lValueOf != null) {
                if (arrayList2.isEmpty()) {
                    arrayList2.add(lValueOf);
                    arrayList.add(str);
                } else {
                    int size = arrayList2.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        if (lValueOf.longValue() < ((Long) arrayList2.get(i9)).longValue()) {
                            arrayList2.add(i9, lValueOf);
                            arrayList.add(i9, str);
                            break;
                        }
                    }
                    if (!arrayList.contains(str)) {
                        arrayList2.add(lValueOf);
                        arrayList.add(str);
                    }
                }
            }
        }
        return arrayList;
    }

    private static String spliceKeyAlias(String... strArr) {
        return PackUtil.concat(KEY_ALIAS_SPLICE_IDENTIFIER, strArr);
    }

    private static boolean updateBizCertAndPriorityList(SharedPreferences sharedPreferences, SharedPreferences.Editor editor, List<String> list, int i9, String str) {
        int i10 = 5 - i9;
        if (i10 < 0) {
            ArrayList arrayList = new ArrayList();
            List<String> listCutPriorityList = cutPriorityList(sharedPreferences, list, arrayList, -i10, str);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                editor.remove((String) it.next());
            }
            editor.putString("priority", String.join(PRIORITY_IDENTIFIER, listCutPriorityList));
            return true;
        }
        if (i10 == 0) {
            if (list != null) {
                String strJoin = String.join(PRIORITY_IDENTIFIER, list);
                if (sharedPreferences.getString("priority", "").equals(strJoin)) {
                    return false;
                }
                editor.putString("priority", strJoin);
                return true;
            }
        } else if (list != null) {
            editor.remove("priority");
            return true;
        }
        return false;
    }

    public static void updateBizCertHashHostRecordInSP(Context context, String str, Map<String, String> map) {
        SecretKey secretKeyCreateOrGetSecretKeyToSP;
        FileUtil.deleteSharedPreferences(context, BIZ_MULTIPLE_VERSION_CERTS_SP + str);
        try {
            secretKeyCreateOrGetSecretKeyToSP = CryptoKeyStore.createOrGetSecretKeyToSP(context, BIZ_CERT_KEY_ALIAS, BIZ_CERTS_SP);
        } catch (KeyStoreException e3) {
            LogUtil.w(TAG, "updateBizCertHashHostRecordInSP secretKey get error, unable to update. " + e3);
            secretKeyCreateOrGetSecretKeyToSP = null;
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(BIZ_CERTS_SP, 0).edit();
        if (secretKeyCreateOrGetSecretKeyToSP == null) {
            editorEdit.remove(SHA256_HOST);
        } else {
            try {
                editorEdit.putString(SHA256_HOST, encryptHashHost(map, secretKeyCreateOrGetSecretKeyToSP));
            } catch (EncryptException | InvalidArgumentException | JSONException e10) {
                LogUtil.w(TAG, "updateBizCertHashHostRecordInSP encrypt hash host error. " + e10);
                editorEdit.remove(SHA256_HOST);
            }
        }
        editorEdit.remove(str);
        editorEdit.apply();
    }

    private static void updateSP(SharedPreferences sharedPreferences, Map<String, String> map) {
        if (map.isEmpty()) {
            sharedPreferences.edit().clear().apply();
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.clear();
        for (String str : map.keySet()) {
            editorEdit.putString(str, map.get(str));
        }
        editorEdit.apply();
    }

    public static long upgradeCertInSeconds(long j2, int i9) {
        if (j2 == -1) {
            return -1L;
        }
        return ((long) i9) - TimeUnit.MILLISECONDS.toSeconds(DateUtil.now() - j2);
    }

    private static Set<String> loadAllBizCertRecordInSP(SecretKey secretKey, Context context, BizCertMemoryDataSource bizCertMemoryDataSource, Map<String, String> map) throws EncryptException, JSONException, InvalidArgumentException {
        HashSet hashSet = new HashSet();
        SharedPreferences sharedPreferences = context.getSharedPreferences(BIZ_CERTS_SP, 0);
        String string = sharedPreferences.getString(SHA256_HOST, "");
        JSONObject jSONObjectDecryptHashHostToJSONObject = decryptHashHostToJSONObject(string, secretKey);
        if (jSONObjectDecryptHashHostToJSONObject == null) {
            jSONObjectDecryptHashHostToJSONObject = new JSONObject();
        }
        HashSet<String> hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        boolean reusableBizList = getReusableBizList(jSONObjectDecryptHashHostToJSONObject, map, hashSet2, hashSet3);
        HashMap map2 = new HashMap();
        if (!reusableBizList) {
            try {
                string = encryptHashHost(map, secretKey);
            } catch (EncryptException | InvalidArgumentException | JSONException e3) {
                LogUtil.e(TAG, "loadAllBizCertRecordInSP re-encrypt hash host error. " + e3);
                string = "";
            }
            deleteBizVersionCertificateSP(hashSet3, context);
        }
        if (!string.equals("")) {
            map2.put(SHA256_HOST, string);
        }
        for (String str : hashSet2) {
            String string2 = sharedPreferences.getString(str, "");
            if (!string2.equals("") && extractBizCert(context, bizCertMemoryDataSource, str, string2, secretKey)) {
                map2.put(str, string2);
                hashSet.add(str);
            }
        }
        String string3 = sharedPreferences.getString(MODIFIED_DATE_TAG, "");
        if (!string3.equals("")) {
            try {
                long j2 = Long.parseLong(decryptARecord(string3, secretKey));
                if (j2 != 0) {
                    bizCertMemoryDataSource.setBizUpgradeTime(j2);
                    map2.put(MODIFIED_DATE_TAG, string3);
                }
            } catch (EncryptException | InvalidArgumentException | NumberFormatException | JSONException e10) {
                LogUtil.w(TAG, "loadAllBizCertRecordInSP load modified date fail. " + e10);
            }
        }
        if (!reusableBizList || map2.size() != sharedPreferences.getAll().size()) {
            updateSP(sharedPreferences, map2);
        }
        return hashSet;
    }
}
