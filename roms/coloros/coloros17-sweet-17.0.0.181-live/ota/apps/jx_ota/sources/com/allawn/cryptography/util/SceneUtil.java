package com.allawn.cryptography.util;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.view.e;
import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.algorithm.AesUtil;
import com.allawn.cryptography.algorithm.HashUtil;
import com.allawn.cryptography.core.CryptoCore;
import com.allawn.cryptography.cpace.CPaceSceneData;
import com.allawn.cryptography.data.source.memory.BizCertMemoryDataSource;
import com.allawn.cryptography.digitalenvelope.entity.EciesSceneData;
import com.allawn.cryptography.digitalenvelope.entity.RsaSceneData;
import com.allawn.cryptography.entity.BizPublicKeyConfig;
import com.allawn.cryptography.entity.CipherContainer;
import com.allawn.cryptography.entity.CryptoParameters;
import com.allawn.cryptography.entity.NegotiationAlgorithmEnum;
import com.allawn.cryptography.entity.SceneConfig;
import com.allawn.cryptography.entity.SceneData;
import com.allawn.cryptography.exception.BizDataNotFoundException;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.allawn.cryptography.exception.SceneNotFoundException;
import com.allawn.cryptography.keymanager.entity.ApplicationKeyPairs;
import com.allawn.cryptography.keymanager.entity.UpgradeCertResponse;
import com.allawn.cryptography.noiseprotocol.entity.NoiseSceneData;
import com.allawn.cryptography.security.keystore.CryptoKeyStore;
import com.allawn.cryptography.sigma.SigmaSceneData;
import dc.a;
import java.nio.charset.StandardCharsets;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateEncodingException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.SecretKey;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class SceneUtil {
    private static final String APPLICATION_PUBLIC_KEY = "appPubKey";
    private static final String BACKUP_SCENEDATA_SP = "pki_sdk_crypto_scene_data_sp";
    private static final String BIZ_CERT_ENCRYPT_SHA256 = "sha256Cert";
    private static final String BIZ_CERT_KEY_ENCRYPT = "certKey";
    private static final String DEVICE_ID = "device";
    private static final String EXPIRED_TIME = "expiredTime";
    private static final String KEY_ALIAS_SPLICE_IDENTIFIER = ":s:";
    private static final int RANDOM_RANGE = 10000;
    private static final String SCENEDATA_SP_KEY_ALIAS = "pki_sdk_scene_data_sp_alias";
    private static final String SCENE_DATA = "sceneData";
    private static final String SCENE_TYPE = "type";
    private static final String SHA256_HOST = "sha256Host";
    private static final String TAG = "SceneUtil";

    private static boolean compareCertMemoryData(JSONObject jSONObject, String str, SceneData sceneData, BizCertMemoryDataSource bizCertMemoryDataSource, boolean z10) throws JSONException, InvalidArgumentException {
        UpgradeCertResponse upgradeCertResponse;
        NegotiationAlgorithmEnum negotiationAlgorithm = sceneData.getNegotiationAlgorithm();
        if (sceneData.isRelatedCertificate()) {
            if (z10) {
                upgradeCertResponse = null;
            } else {
                try {
                    upgradeCertResponse = bizCertMemoryDataSource.getUpgradeCertResponse(str);
                } catch (BizDataNotFoundException unused) {
                    upgradeCertResponse = null;
                }
            }
            if (upgradeCertResponse == null || upgradeCertResponse.getCert4Encrypt() == null) {
                BizPublicKeyConfig hardcodedPublicKey = bizCertMemoryDataSource.getHardcodedPublicKey(str);
                if (hardcodedPublicKey == null || hardcodedPublicKey.getPublicKeyForEncrypt() == null) {
                    LogUtil.d(TAG, "compareCertMemoryData the biz public key is missing, discard this record");
                    return false;
                }
                if (!jSONObject.optString(BIZ_CERT_KEY_ENCRYPT).equals(hardcodedPublicKey.getPublicKeyForEncrypt())) {
                    LogUtil.d(TAG, "compareCertMemoryData the biz public key has been changed, discard this record");
                    return false;
                }
            } else {
                try {
                    if (!jSONObject.optString(BIZ_CERT_ENCRYPT_SHA256).equals(Base64Utils.encodeToString(HashUtil.sha256(upgradeCertResponse.getCert4Encrypt().getEncoded())))) {
                        LogUtil.d(TAG, "compareCertMemoryData the biz certificate has been changed, discard this record");
                        return false;
                    }
                } catch (NoSuchAlgorithmException | CertificateEncodingException e3) {
                    LogUtil.w(TAG, "compareCertMemoryData getCert4Encrypt fail. " + e3);
                    return false;
                }
            }
        }
        if (!sceneData.isRelatedPublicKey()) {
            return true;
        }
        ApplicationKeyPairs localBizKeyPairs = bizCertMemoryDataSource.getLocalBizKeyPairs(str);
        if (localBizKeyPairs == null || localBizKeyPairs.getPublicKeyForSign() == null || localBizKeyPairs.getPublicKeyForEncrypt() == null) {
            LogUtil.d(TAG, "compareCertMemoryData the application key is missing, discard this record");
            return false;
        }
        if (jSONObject.getString(APPLICATION_PUBLIC_KEY).equals(Base64Utils.encodeToString((negotiationAlgorithm == NegotiationAlgorithmEnum.SIGMA ? localBizKeyPairs.getPublicKeyForSign() : localBizKeyPairs.getPublicKeyForEncrypt()).getEncoded()))) {
            return true;
        }
        LogUtil.d(TAG, "compareCertMemoryData the application key has been changed, discard this record");
        return false;
    }

    public static Map<String, SceneConfig> createSceneConfigMap(List<SceneConfig> list) {
        HashMap map = new HashMap();
        if (list == null) {
            return map;
        }
        for (SceneConfig sceneConfig : list) {
            if (sceneConfig != null) {
                map.put(sceneConfig.getScene(), sceneConfig);
            }
        }
        return map;
    }

    public static Map<String, UpgradeCertResponse> createUpgradeCertResponseMap(Set<String> set) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        if (set != null && !set.isEmpty()) {
            for (String str : set) {
                if (str != null) {
                    concurrentHashMap.put(str, new UpgradeCertResponse());
                }
            }
        }
        return concurrentHashMap;
    }

    private static String decryptARecord(String str, SecretKey secretKey) throws EncryptException, JSONException, InvalidArgumentException {
        CipherContainer cipherContainerUnwrap = CipherUtil.unwrap(str);
        return new String(AesUtil.decrypt(new CryptoParameters.Builder().setAlgorithm(CryptoParameters.AlgorithmEnum.AES_GCM_NOPADDING).setCryptoText(cipherContainerUnwrap.getCipher()).setKey(secretKey).setIV(cipherContainerUnwrap.getIv()).build()), StandardCharsets.UTF_8);
    }

    public static void deleteLocalSceneDataList(Context context, Set<String> set) {
        if (set.isEmpty()) {
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences(BACKUP_SCENEDATA_SP, 0);
        if (sharedPreferences.getAll().isEmpty()) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            editorEdit.remove(it.next());
        }
        editorEdit.apply();
    }

    private static String encryptARecord(String str, SecretKey secretKey) throws EncryptException, JSONException, InvalidArgumentException {
        return CipherUtil.wrap(AesUtil.encrypt(new CryptoParameters.Builder().setAlgorithm(CryptoParameters.AlgorithmEnum.AES_GCM_NOPADDING).setKey(secretKey).setCryptoText(str.getBytes(StandardCharsets.UTF_8)).build()));
    }

    public static boolean importCertMemoryData(JSONObject jSONObject, String str, SceneData sceneData, BizCertMemoryDataSource bizCertMemoryDataSource, boolean z10) throws JSONException {
        UpgradeCertResponse upgradeCertResponse;
        NegotiationAlgorithmEnum negotiationAlgorithm = sceneData.getNegotiationAlgorithm();
        if (negotiationAlgorithm == NegotiationAlgorithmEnum.NOISE_NN) {
            LogUtil.d(TAG, "importCertMemoryData long-term reuse of keys is not supported in noise nn");
            return false;
        }
        if (sceneData.isRelatedCertificate()) {
            if (z10) {
                upgradeCertResponse = null;
            } else {
                try {
                    upgradeCertResponse = bizCertMemoryDataSource.getUpgradeCertResponse(str);
                } catch (BizDataNotFoundException unused) {
                    upgradeCertResponse = null;
                }
            }
            if (upgradeCertResponse == null || upgradeCertResponse.getCert4Encrypt() == null) {
                BizPublicKeyConfig hardcodedPublicKey = bizCertMemoryDataSource.getHardcodedPublicKey(str);
                if (hardcodedPublicKey == null || hardcodedPublicKey.getPublicKeyForEncrypt() == null) {
                    LogUtil.w(TAG, "importCertMemoryData biz public key lost(" + str + ")");
                    return false;
                }
                jSONObject.put(BIZ_CERT_KEY_ENCRYPT, hardcodedPublicKey.getPublicKeyForEncrypt());
            } else {
                try {
                    jSONObject.put(BIZ_CERT_ENCRYPT_SHA256, Base64Utils.encodeToString(HashUtil.sha256(upgradeCertResponse.getCert4Encrypt().getEncoded())));
                } catch (NoSuchAlgorithmException | CertificateEncodingException e3) {
                    LogUtil.w(TAG, "importCertMemoryData getCert4Encrypt fail " + e3);
                    return false;
                }
            }
        }
        if (!sceneData.isRelatedPublicKey() || sceneData.getNegotiationAlgorithm() == NegotiationAlgorithmEnum.EC) {
            return true;
        }
        ApplicationKeyPairs localBizKeyPairs = bizCertMemoryDataSource.getLocalBizKeyPairs(str);
        if (localBizKeyPairs != null && localBizKeyPairs.getPublicKeyForEncrypt() != null && localBizKeyPairs.getPublicKeyForSign() != null) {
            jSONObject.put(APPLICATION_PUBLIC_KEY, Base64Utils.encodeToString((negotiationAlgorithm == NegotiationAlgorithmEnum.SIGMA ? localBizKeyPairs.getPublicKeyForSign() : localBizKeyPairs.getPublicKeyForEncrypt()).getEncoded()));
            return true;
        }
        LogUtil.w(TAG, "importCertMemoryData localBizKeyPairs lost(" + str + ")");
        return false;
    }

    public static boolean importSceneData(JSONObject jSONObject, SceneData sceneData, String str, String str2) throws JSONException {
        jSONObject.put(SHA256_HOST, HashUtil.sha256(str));
        jSONObject.put("type", sceneData.getNegotiationAlgorithm().name());
        if (sceneData.isRelatedDevice()) {
            jSONObject.put(DEVICE_ID, str2);
        }
        jSONObject.put(SCENE_DATA, sceneData.backup());
        jSONObject.put(EXPIRED_TIME, sceneData.getExpiredTime());
        return true;
    }

    public static Set<String> initHardcodedPublicKeySettings(String[] strArr, Map<String, BizPublicKeyConfig> map, BizCertMemoryDataSource bizCertMemoryDataSource) {
        HashSet hashSet = new HashSet();
        if (strArr != null) {
            for (String str : strArr) {
                if (str != null) {
                    hashSet.add(str);
                }
            }
        }
        if (map != null) {
            for (String str2 : map.keySet()) {
                bizCertMemoryDataSource.setHardcodedPublicKey(str2, map.get(str2));
            }
        }
        return hashSet;
    }

    public static Set<String> initNeedCertificateDownloadSet(Set<String> set, Set<String> set2) {
        HashSet hashSet = new HashSet(set);
        if (set2 != null) {
            hashSet.removeAll(set2);
        }
        return hashSet;
    }

    public static Map<String, Boolean> initNeedRegisterPubKeyMap(Map<String, Boolean> map) {
        HashMap map2 = new HashMap();
        if (map == null) {
            return map2;
        }
        map.remove(null);
        map2.putAll(map);
        return map2;
    }

    public static Map<String, SceneData> loadLocalSceneDataInSP(CryptoCore cryptoCore, Set<String> set) {
        if (Thread.currentThread().isInterrupted()) {
            LogUtil.d(TAG, "loadLocalSceneDataInSP current thread interrupted");
            return null;
        }
        Context context = cryptoCore.getContext();
        if (set.isEmpty()) {
            FileUtil.deleteSharedPreferences(context, BACKUP_SCENEDATA_SP);
            return null;
        }
        try {
            SecretKey secretKeyCreateOrGetSecretKeyToSP = CryptoKeyStore.createOrGetSecretKeyToSP(context, SCENEDATA_SP_KEY_ALIAS, BACKUP_SCENEDATA_SP);
            char c = 0;
            SharedPreferences sharedPreferences = context.getSharedPreferences(BACKUP_SCENEDATA_SP, 0);
            Map<String, ?> all = sharedPreferences.getAll();
            if (all.isEmpty()) {
                return null;
            }
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            for (String str : all.keySet()) {
                String[] strArrSplitKeyAlias = splitKeyAlias(str);
                if (strArrSplitKeyAlias == null) {
                    LogUtil.d(TAG, "loadLocalSceneDataInSP invalid biz, discard this record");
                } else {
                    String str2 = strArrSplitKeyAlias[c];
                    String str3 = strArrSplitKeyAlias[1];
                    LogUtil.d(TAG, e.m("loadLocalSceneDataInSP load sceneData(", str2, ", ", str3, ")"));
                    if (set.contains(str2)) {
                        try {
                            SceneConfig sceneConfig = cryptoCore.getSceneConfig(str3);
                            String string = sharedPreferences.getString(str, "");
                            if (string.equals("")) {
                                LogUtil.w(TAG, "loadLocalSceneDataInSP corrupted data, discard this record");
                            } else {
                                try {
                                    JSONObject jSONObject = new JSONObject(decryptARecord(string, secretKeyCreateOrGetSecretKeyToSP));
                                    if (sceneConfig.isNeedLongTermReuse()) {
                                        SceneData sceneDataRestoreSceneData = restoreSceneData(jSONObject, sceneConfig, cryptoCore.getBizHostname(str2), cryptoCore.getDevice());
                                        if (sceneDataRestoreSceneData != null && compareCertMemoryData(jSONObject, str2, sceneDataRestoreSceneData, cryptoCore.getBizKeyMemoryDataSource(), cryptoCore.isUseHardcodedPublicKey(str2))) {
                                            String strSpliceKeyAlias = spliceKeyAlias(str2, str3);
                                            map.put(strSpliceKeyAlias, sceneDataRestoreSceneData);
                                            map2.put(strSpliceKeyAlias, string);
                                            if (Thread.currentThread().isInterrupted()) {
                                                LogUtil.d(TAG, "loadLocalSceneDataInSP current thread interrupted");
                                                return null;
                                            }
                                        }
                                    } else {
                                        LogUtil.d(TAG, "loadLocalSceneDataInSP no long-term reuse requirements, discard this record");
                                    }
                                } catch (EncryptException | InvalidArgumentException | JSONException e3) {
                                    LogUtil.w(TAG, "loadLocalSceneDataInSP load a sceneData record error. " + e3);
                                }
                            }
                        } catch (SceneNotFoundException unused) {
                            LogUtil.d(TAG, "loadLocalSceneDataInSP invalid scene, discard this record");
                        }
                    } else {
                        LogUtil.d(TAG, "loadLocalSceneDataInSP invalid biz, discard this record");
                    }
                    c = 0;
                }
            }
            if (map2.size() != sharedPreferences.getAll().size()) {
                updateSP(sharedPreferences, map2);
            }
            return map;
        } catch (KeyStoreException e10) {
            LogUtil.e(TAG, "loadLocalSceneDataInSP get secret key error. " + e10);
            FileUtil.deleteSharedPreferences(context, BACKUP_SCENEDATA_SP);
            return null;
        }
    }

    public static Map<String, String> organizeBizHostnameMap(Map<String, String> map) {
        HashMap map2 = new HashMap();
        if (map == null) {
            return map2;
        }
        map.remove(null);
        for (String str : map.keySet()) {
            String str2 = map.get(str);
            String strOrganizeHostname = HttpUtil.organizeHostname(str2);
            if (strOrganizeHostname != null) {
                map2.put(str, strOrganizeHostname);
            } else {
                LogUtil.d(TAG, "organizeBizMap domain name is not compliant, biz is " + str + ", domain name is " + str2);
            }
        }
        return map2;
    }

    private static SceneData restoreSceneData(JSONObject jSONObject, SceneConfig sceneConfig, String str, String str2) throws JSONException, InvalidArgumentException {
        SceneData noiseSceneData;
        String strOptString = jSONObject.optString(SHA256_HOST);
        if ((strOptString.isEmpty() && str != null) || ((!strOptString.isEmpty() && str == null) || (!strOptString.isEmpty() && !strOptString.equals(HashUtil.sha256(str))))) {
            LogUtil.d(TAG, "restoreSceneData host name has changed, discard this record");
            return null;
        }
        String string = jSONObject.getString("type");
        NegotiationAlgorithmEnum type = NegotiationAlgorithmEnum.getType(string);
        if (sceneConfig.getNegotiationAlgorithm() == null || type != sceneConfig.getNegotiationAlgorithm()) {
            LogUtil.d(TAG, "restoreSceneData negotiation algorithm change, discard this record");
            return null;
        }
        long j2 = jSONObject.getLong(EXPIRED_TIME);
        long jNow = DateUtil.now();
        if (jNow > j2) {
            LogUtil.d(TAG, "restoreSceneData the valid time has expired, discard this record");
            return null;
        }
        if (type == NegotiationAlgorithmEnum.RSA) {
            noiseSceneData = new RsaSceneData(type);
        } else if (type == NegotiationAlgorithmEnum.EC) {
            noiseSceneData = new EciesSceneData(type);
        } else if (type == NegotiationAlgorithmEnum.NOISE_NK || type == NegotiationAlgorithmEnum.NOISE_KK || type == NegotiationAlgorithmEnum.NOISE_IK || type == NegotiationAlgorithmEnum.NOISE_IX) {
            noiseSceneData = new NoiseSceneData(type);
        } else if (type == NegotiationAlgorithmEnum.CPACE) {
            noiseSceneData = new CPaceSceneData(type);
        } else {
            if (type != NegotiationAlgorithmEnum.SIGMA) {
                throw new InvalidArgumentException(e.D("Unexpected type: ", string));
            }
            noiseSceneData = new SigmaSceneData(type);
        }
        if (noiseSceneData.isRelatedDevice() && !jSONObject.getString(DEVICE_ID).equals(str2)) {
            LogUtil.d(TAG, "restoreSceneData unique id has changed, discard this record");
            return null;
        }
        if (!noiseSceneData.restore(jSONObject.getJSONObject(SCENE_DATA))) {
            LogUtil.d(TAG, "restoreSceneData the sceneData restoration failed, discard this record");
            return null;
        }
        if (!noiseSceneData.getScene().equals(sceneConfig.getScene())) {
            LogUtil.d(TAG, "restoreSceneData scene names are inconsistent, discard this record");
            return null;
        }
        if (!(noiseSceneData instanceof NoiseSceneData) && sceneConfig.getEncryptAlgorithm() != null) {
            if (noiseSceneData.getKeyLength() != sceneConfig.getEncryptAlgorithm().getKeyLength() / 8) {
                LogUtil.d(TAG, "restoreSceneData symmetric algorithm key length change, discard this record");
                return null;
            }
        }
        noiseSceneData.setEncryptAlgorithm(sceneConfig.getEncryptAlgorithm());
        noiseSceneData.setExpireTime(j2 - jNow);
        noiseSceneData.setExpiredTime(j2);
        return noiseSceneData;
    }

    public static void saveSceneDataMemoryData(Context context, String str, String str2, String str3) throws KeyStoreException {
        SecretKey secretKeyCreateOrGetSecretKeyToSP = CryptoKeyStore.createOrGetSecretKeyToSP(context, SCENEDATA_SP_KEY_ALIAS, BACKUP_SCENEDATA_SP);
        try {
            context.getSharedPreferences(BACKUP_SCENEDATA_SP, 0).edit().putString(spliceKeyAlias(str, str2), encryptARecord(str3, secretKeyCreateOrGetSecretKeyToSP)).apply();
            LogUtil.d(TAG, "saveSceneDataMemoryData sceneData(" + str + ", " + str2 + ") save success");
        } catch (EncryptException | InvalidArgumentException | JSONException e3) {
            StringBuilder sbL = a.l("saveSceneDataMemoryData sceneData(", str, ", ", str2, ") save error. ");
            sbL.append(e3);
            LogUtil.w(TAG, sbL.toString());
        }
    }

    public static void setSceneData(SceneConfig sceneConfig, SceneData sceneData) {
        sceneData.setScene(sceneConfig.getScene());
        sceneData.setEncryptAlgorithm(sceneConfig.getEncryptAlgorithm());
        sceneData.setExpireTime(((long) sceneConfig.getExpireTime()) * 1000);
        long jNow = DateUtil.now();
        long expireTime = sceneData.getExpireTime() + jNow;
        if (sceneConfig.isNeedReuse()) {
            sceneData.setVersion((10000 * expireTime) + ((long) new SecureRandom().nextInt(10000)));
        } else {
            sceneData.setVersion((jNow * 10000) + ((long) new SecureRandom().nextInt(10000)));
        }
        sceneData.setExpiredTime(expireTime);
    }

    public static String spliceKeyAlias(String... strArr) {
        return PackUtil.concat(KEY_ALIAS_SPLICE_IDENTIFIER, strArr);
    }

    public static String[] splitKeyAlias(String str) {
        String[] strArrSplit = str.split(KEY_ALIAS_SPLICE_IDENTIFIER);
        if (strArrSplit.length == 2) {
            return strArrSplit;
        }
        return null;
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
}
