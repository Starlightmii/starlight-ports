package com.allawn.cryptography.core;

import android.content.Context;
import androidx.appcompat.app.l0;
import androidx.core.util.d;
import androidx.core.util.f;
import androidx.emoji2.text.k;
import bf.b;
import com.allawn.cryptography.AuthException;
import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.Session;
import com.allawn.cryptography.algorithm.HashUtil;
import com.allawn.cryptography.authentication.AuthenticationSignatureMethod;
import com.allawn.cryptography.authentication.ChallengeClient;
import com.allawn.cryptography.data.source.CryptoSceneDataRepository;
import com.allawn.cryptography.data.source.memory.BizCertMemoryDataSource;
import com.allawn.cryptography.entity.BizPublicKeyConfig;
import com.allawn.cryptography.entity.CertUpgradeCycleEnum;
import com.allawn.cryptography.entity.CryptoInitParameters;
import com.allawn.cryptography.entity.ExceptionCode;
import com.allawn.cryptography.entity.ExceptionResponse;
import com.allawn.cryptography.entity.NegotiationParam;
import com.allawn.cryptography.entity.SceneConfig;
import com.allawn.cryptography.entity.SceneData;
import com.allawn.cryptography.entity.SignatureAlgorithmEnum;
import com.allawn.cryptography.exception.BizDataNotFoundException;
import com.allawn.cryptography.exception.InvalidAccountException;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.allawn.cryptography.exception.InvalidChallengeException;
import com.allawn.cryptography.exception.InvalidTimestampException;
import com.allawn.cryptography.exception.SceneNotFoundException;
import com.allawn.cryptography.filecipher.FileCipherFunction;
import com.allawn.cryptography.filecipher.FileCipherSession;
import com.allawn.cryptography.keymanager.CertUpgradeManager;
import com.allawn.cryptography.keymanager.KeyRegisterManager;
import com.allawn.cryptography.keymanager.Util;
import com.allawn.cryptography.keymanager.entity.ApplicationKeyPairs;
import com.allawn.cryptography.keymanager.entity.BizPublicKeys;
import com.allawn.cryptography.keymanager.entity.KeyRegisterParameters;
import com.allawn.cryptography.keymanager.entity.KeyRegisterResponse;
import com.allawn.cryptography.keymanager.entity.UpgradeCertResponse;
import com.allawn.cryptography.util.Base64Utils;
import com.allawn.cryptography.util.DateUtil;
import com.allawn.cryptography.util.HttpUtil;
import com.allawn.cryptography.util.KeyUtil;
import com.allawn.cryptography.util.LogUtil;
import com.allawn.cryptography.util.SceneUtil;
import com.allawn.cryptography.util.ThreadUtil;
import dc.a;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.KeyException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CryptoCore {
    private static final int INIT_WAIT_TIME = 3;
    private static final int REGISTER_PUB_KEY_WAIT_TIME = 25;
    private static final String TAG = "CryptoCore";
    private static final int UPGRADE_CERT_WAIT_TIME = 15;
    private final Map<String, String> mAccountAuthMsgMap;
    private final BizCertMemoryDataSource mBizCertMemoryDataSource;
    private final Map<String, String> mBizHostnameMap;
    private final Context mContext;
    private final CryptoSceneDataRepository mCryptoSceneDataRepository;
    private final String mDeviceId;
    private final boolean mIsInitWithoutInternetConnection;
    private final Set<String> mNeedCertificateDownloadSet;
    private final Map<String, Boolean> mNeedRegisterPubKeyMap;
    private final Map<String, SceneConfig> mSceneConfigMap;
    private final int mSessionExpireTime;
    private final CertUpgradeCycleEnum mUpgradeCycle;
    private final Set<String> mUseHardcodedPublicKeyBizSet;
    private final d sSessionPool = new f(5);
    private final AtomicInteger mSessionAcquired = new AtomicInteger(0);
    private final Object mLock = new Object();
    private final Object mCheckBizCertLock = new Object();
    private final Object mCheckLocalKey = new Object();
    private final Object mInitLock = new Object();
    private Future mInitCryptoResourceFuture = null;

    public CryptoCore(CryptoInitParameters cryptoInitParameters, int i9) {
        LogUtil.d(TAG, "Crypto init");
        this.mContext = cryptoInitParameters.getContext();
        this.mDeviceId = cryptoInitParameters.getDevice();
        Map<String, String> mapOrganizeBizHostnameMap = SceneUtil.organizeBizHostnameMap(cryptoInitParameters.getBizHostnameMap());
        this.mBizHostnameMap = mapOrganizeBizHostnameMap;
        this.mSceneConfigMap = SceneUtil.createSceneConfigMap(cryptoInitParameters.getSceneConfigList());
        this.mCryptoSceneDataRepository = new CryptoSceneDataRepository();
        BizCertMemoryDataSource bizCertMemoryDataSource = new BizCertMemoryDataSource(mapOrganizeBizHostnameMap.keySet());
        this.mBizCertMemoryDataSource = bizCertMemoryDataSource;
        this.mSessionExpireTime = i9;
        this.mNeedRegisterPubKeyMap = SceneUtil.initNeedRegisterPubKeyMap(cryptoInitParameters.getKeyRegisterMap());
        this.mUseHardcodedPublicKeyBizSet = SceneUtil.initHardcodedPublicKeySettings(cryptoInitParameters.getUseHardcodedPublicKeyList(), cryptoInitParameters.getBizPublicKeyMap(), bizCertMemoryDataSource);
        this.mIsInitWithoutInternetConnection = cryptoInitParameters.isInitWithoutInternetConnection();
        this.mAccountAuthMsgMap = cryptoInitParameters.getAccountAuthMsgMap() != null ? cryptoInitParameters.getAccountAuthMsgMap() : new HashMap<>();
        this.mUpgradeCycle = cryptoInitParameters.getCertUpgradeCycle();
        this.mNeedCertificateDownloadSet = SceneUtil.initNeedCertificateDownloadSet(mapOrganizeBizHostnameMap.keySet(), cryptoInitParameters.getNoCertificateDownload());
        initCryptoResource(cryptoInitParameters);
    }

    private KeyRegisterManager createKeyRegisterManager(ApplicationKeyPairs applicationKeyPairs) {
        String bizId = applicationKeyPairs.getBizId();
        String str = this.mBizHostnameMap.get(bizId);
        Boolean bool = this.mNeedRegisterPubKeyMap.get(bizId);
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        KeyRegisterParameters.Builder accountAuthMsg = new KeyRegisterParameters.Builder().setBiz(bizId).setDeviceId(this.mDeviceId).setHostname(str).setPublicKeyForEncrypt(applicationKeyPairs.getPublicKeyForEncrypt()).setPublicKeyForSign(applicationKeyPairs.getPublicKeyForSign()).setApplicationId(this.mContext.getPackageName()).setNeedAntiReplay(bool.booleanValue()).setAccountAuthMsg(applicationKeyPairs.getAccountAuthMsg());
        BizPublicKeys bizPublicKeys = getBizPublicKeys(bizId, false, null, null);
        if (bizPublicKeys != null) {
            accountAuthMsg.setPeerPublicKey(bizPublicKeys.getPublic4Enc(), bizPublicKeys.getVersion());
        }
        return new KeyRegisterManager(accountAuthMsg.build());
    }

    private void deleteMemoryData(String str) {
        this.mBizCertMemoryDataSource.clearUpgradeCertResponse(str);
        ApplicationKeyPairs localBizKeyPairs = this.mBizCertMemoryDataSource.getLocalBizKeyPairs(str);
        if (localBizKeyPairs != null) {
            Util.deleteApplicationKeyPairsKeystoreData(this.mContext, localBizKeyPairs);
            this.mBizCertMemoryDataSource.removeLocalBizKeyPairs(str);
        }
        HashSet hashSet = new HashSet();
        for (String str2 : this.mSceneConfigMap.keySet()) {
            synchronized (this.mLock) {
                try {
                    SceneData sceneData = this.mCryptoSceneDataRepository.getSceneData(str, str2);
                    if (sceneData != null) {
                        this.mCryptoSceneDataRepository.lambda$addSceneData$0(str, sceneData);
                        hashSet.add(SceneUtil.spliceKeyAlias(str, str2));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        SceneUtil.deleteLocalSceneDataList(this.mContext, hashSet);
    }

    private UpgradeCertResponse fetchByVersion(CertUpgradeManager certUpgradeManager) {
        UpgradeCertResponse upgradeCertResponse = new UpgradeCertResponse();
        Future<?> futurePostOnBackgroundThread = ThreadUtil.postOnBackgroundThread(new l0(3, certUpgradeManager, upgradeCertResponse));
        try {
            futurePostOnBackgroundThread.get(15L, TimeUnit.SECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e3) {
            futurePostOnBackgroundThread.cancel(true);
            LogUtil.e(TAG, "fetchByVersion thread timeout. " + e3);
        }
        return upgradeCertResponse;
    }

    private PublicKey getPublicKeyForSign(String str, ExceptionResponse exceptionResponse) {
        if (!isUseHardcodedPublicKey(str)) {
            UpgradeCertResponse bizCertificate = getBizCertificate(str, exceptionResponse);
            if (bizCertificate != null) {
                return bizCertificate.getCert4Sign().getPublicKey();
            }
            return null;
        }
        try {
            BizPublicKeyConfig hardcodedPublicKey = this.mBizCertMemoryDataSource.getHardcodedPublicKey(str);
            if (hardcodedPublicKey == null || hardcodedPublicKey.getPublicKeyForSign() == null) {
                return null;
            }
            return KeyUtil.bytesToPublicKey(Base64Utils.decodeFromString(hardcodedPublicKey.getPublicKeyForSign()));
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e3) {
            LogUtil.w(TAG, "getPublicKeyForSign generatePublic fail. " + e3);
            exceptionResponse.setException(e3);
            return null;
        }
    }

    private void initCertUpgrade(Set<String> set) {
        if (this.mNeedCertificateDownloadSet.isEmpty()) {
            return;
        }
        if (Util.upgradeCertInSeconds(this.mBizCertMemoryDataSource.getBizUpgradeTime(), this.mUpgradeCycle.getSeconds()) < 0) {
            LogUtil.d(TAG, "initCertUpgrade upgrade the biz certificate immediately");
            upgradeAllCertAndSave(this.mNeedCertificateDownloadSet, DateUtil.now());
        } else {
            HashSet hashSet = new HashSet(this.mNeedCertificateDownloadSet);
            if (set != null) {
                hashSet.removeAll(set);
            }
            upgradeAllCertAndSave(hashSet, -1L);
        }
    }

    private void initCryptoResource(CryptoInitParameters cryptoInitParameters) {
        this.mInitCryptoResourceFuture = ThreadUtil.postOnBackgroundThread(new l0(5, this, cryptoInitParameters));
    }

    private void initKeyRegister() {
        Set<String> setKeySet = this.mNeedRegisterPubKeyMap.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        Set<String> localBizKeyPairsMapKeySet = this.mBizCertMemoryDataSource.getLocalBizKeyPairsMapKeySet();
        HashSet hashSet = new HashSet(setKeySet);
        hashSet.removeAll(this.mAccountAuthMsgMap.keySet());
        hashSet.removeAll(localBizKeyPairsMapKeySet);
        registerLocalPublicKeys(hashSet, (Map<String, ExceptionResponse>) null);
    }

    private boolean isAccountTokenChange(ApplicationKeyPairs applicationKeyPairs) {
        String bizId = applicationKeyPairs.getBizId();
        boolean z10 = true;
        if (this.mAccountAuthMsgMap.containsKey(bizId)) {
            String str = this.mAccountAuthMsgMap.get(bizId);
            String accountAuthMsg = applicationKeyPairs.getAccountAuthMsg();
            z10 = !(accountAuthMsg == null ? Objects.equals(HashUtil.sha256(str), applicationKeyPairs.getAccountAuthMsgHash()) : accountAuthMsg.equals(str));
        } else if (applicationKeyPairs.getAccountAuthMsgHash() == null) {
            z10 = false;
        }
        if (z10) {
            LogUtil.d(TAG, "isAccountTokenChange " + bizId + " account auth msg has changed");
        }
        return z10;
    }

    private boolean isApplicationKeyValid(ApplicationKeyPairs applicationKeyPairs) {
        String bizId = applicationKeyPairs.getBizId();
        if (!applicationKeyPairs.consistencyCheck()) {
            LogUtil.d(TAG, "isApplicationKeyValid " + bizId + " application key not available");
            this.mBizCertMemoryDataSource.removeLocalBizKeyPairs(bizId);
            return false;
        }
        if (this.mSessionAcquired.get() != 1 || !applicationKeyPairs.isExpired()) {
            return true;
        }
        LogUtil.d(TAG, "isApplicationKeyValid " + bizId + " application key has expired");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$fetchByVersion$5(CertUpgradeManager certUpgradeManager, UpgradeCertResponse upgradeCertResponse) {
        try {
            certUpgradeManager.upgradeCertByVersion(upgradeCertResponse);
        } catch (InvalidArgumentException | IOException | CertificateException | JSONException e3) {
            LogUtil.e(TAG, "fetchByVersion upgrade error. " + e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getBizCertificate$1(CertUpgradeManager certUpgradeManager, String str, ExceptionResponse exceptionResponse) {
        try {
            UpgradeCertResponse upgradeCertResponseUpgradeCert = certUpgradeManager.upgradeCert();
            if (!Thread.currentThread().isInterrupted()) {
                if (upgradeCertResponseUpgradeCert.isNull()) {
                    return;
                }
                this.mBizCertMemoryDataSource.getUpgradeCertResponse(str).assign(upgradeCertResponseUpgradeCert);
            } else {
                LogUtil.d(TAG, "getBizCertificate current thread is interrupted while upgrading " + str + " certificate");
            }
        } catch (BizDataNotFoundException | InvalidArgumentException | IOException | CertificateException | JSONException e3) {
            LogUtil.e(TAG, "getBizCertificate download " + str + " certificate error. " + e3);
            if (exceptionResponse != null) {
                exceptionResponse.setException(e3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getBizCertificate$2(String str) {
        try {
            HashSet hashSet = new HashSet();
            hashSet.add(str);
            Util.saveBizCertRecordInSP(this.mContext, hashSet, this.mBizCertMemoryDataSource, -1L);
        } catch (KeyStoreException e3) {
            LogUtil.w(TAG, "getBizCertificate failed to store the downloaded " + str + " certificate record locally. " + e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initCryptoResource$4(CryptoInitParameters cryptoInitParameters) {
        Set<String> setLoadAllBizCertRecordInSP = Util.loadAllBizCertRecordInSP(this.mContext, this.mBizCertMemoryDataSource, this.mBizHostnameMap);
        Util.readAllLocalKeysRecordInSP(this.mContext, this.mNeedRegisterPubKeyMap.keySet(), this.mBizCertMemoryDataSource, this.mBizHostnameMap, this.mDeviceId);
        if (!this.mIsInitWithoutInternetConnection) {
            initCertUpgrade(setLoadAllBizCertRecordInSP);
            initKeyRegister();
        }
        HashSet hashSet = new HashSet(setLoadAllBizCertRecordInSP);
        hashSet.addAll(this.mUseHardcodedPublicKeyBizSet);
        Set<String> noCertificateDownload = cryptoInitParameters.getNoCertificateDownload();
        if (noCertificateDownload != null) {
            hashSet.addAll(noCertificateDownload);
        }
        loadLocalSceneData(hashSet);
        LogUtil.d(TAG, "initCryptoResource finish");
    }

    private void loadLocalSceneData(Set<String> set) {
        Map<String, SceneData> mapLoadLocalSceneDataInSP = SceneUtil.loadLocalSceneDataInSP(this, set);
        if (mapLoadLocalSceneDataInSP == null) {
            return;
        }
        for (Map.Entry<String, SceneData> entry : mapLoadLocalSceneDataInSP.entrySet()) {
            String[] strArrSplitKeyAlias = SceneUtil.splitKeyAlias(entry.getKey());
            if (strArrSplitKeyAlias != null) {
                String str = strArrSplitKeyAlias[0];
                synchronized (this.mLock) {
                    this.mCryptoSceneDataRepository.addSceneData(str, entry.getValue());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: localSaveSceneData, reason: merged with bridge method [inline-methods] */
    public void lambda$saveSceneData$0(String str, SceneConfig sceneConfig, SceneData sceneData) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (SceneUtil.importSceneData(jSONObject, sceneData, this.mBizHostnameMap.get(str), this.mDeviceId) && SceneUtil.importCertMemoryData(jSONObject, str, sceneData, this.mBizCertMemoryDataSource, isUseHardcodedPublicKey(str))) {
                SceneUtil.saveSceneDataMemoryData(this.mContext, str, sceneConfig.getScene(), jSONObject.toString());
            }
        } catch (KeyStoreException | JSONException e3) {
            LogUtil.w(TAG, "localSaveSceneData " + str + " sceneData save error. " + e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: registerLocalPublicKeys, reason: merged with bridge method [inline-methods] */
    public void lambda$getApplicationKeyPairs$3(String str, ExceptionResponse exceptionResponse) {
        HashMap map;
        HashSet hashSet = new HashSet();
        hashSet.add(str);
        if (exceptionResponse != null) {
            map = new HashMap();
            map.put(str, exceptionResponse);
        } else {
            map = null;
        }
        registerLocalPublicKeys(hashSet, map);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x009f  */
    /* JADX WARN: Code duplicated, block: B:35:0x00fa A[Catch: InvalidKeyException -> 0x0075, TryCatch #0 {InvalidKeyException -> 0x0075, blocks: (B:10:0x0049, B:12:0x0053, B:20:0x0099, B:23:0x00a1, B:25:0x00a7, B:27:0x00b9, B:28:0x00bd, B:30:0x00c3, B:31:0x00d3, B:33:0x00e8, B:35:0x00fa, B:37:0x0102, B:38:0x0128, B:40:0x012c, B:41:0x0146, B:43:0x014c, B:45:0x016f, B:46:0x0174, B:48:0x018e, B:15:0x007a, B:17:0x007e), top: B:73:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0102 A[Catch: InvalidKeyException -> 0x0075, TryCatch #0 {InvalidKeyException -> 0x0075, blocks: (B:10:0x0049, B:12:0x0053, B:20:0x0099, B:23:0x00a1, B:25:0x00a7, B:27:0x00b9, B:28:0x00bd, B:30:0x00c3, B:31:0x00d3, B:33:0x00e8, B:35:0x00fa, B:37:0x0102, B:38:0x0128, B:40:0x012c, B:41:0x0146, B:43:0x014c, B:45:0x016f, B:46:0x0174, B:48:0x018e, B:15:0x007a, B:17:0x007e), top: B:73:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0128 A[Catch: InvalidKeyException -> 0x0075, TryCatch #0 {InvalidKeyException -> 0x0075, blocks: (B:10:0x0049, B:12:0x0053, B:20:0x0099, B:23:0x00a1, B:25:0x00a7, B:27:0x00b9, B:28:0x00bd, B:30:0x00c3, B:31:0x00d3, B:33:0x00e8, B:35:0x00fa, B:37:0x0102, B:38:0x0128, B:40:0x012c, B:41:0x0146, B:43:0x014c, B:45:0x016f, B:46:0x0174, B:48:0x018e, B:15:0x007a, B:17:0x007e), top: B:73:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x012c A[Catch: InvalidKeyException -> 0x0075, TryCatch #0 {InvalidKeyException -> 0x0075, blocks: (B:10:0x0049, B:12:0x0053, B:20:0x0099, B:23:0x00a1, B:25:0x00a7, B:27:0x00b9, B:28:0x00bd, B:30:0x00c3, B:31:0x00d3, B:33:0x00e8, B:35:0x00fa, B:37:0x0102, B:38:0x0128, B:40:0x012c, B:41:0x0146, B:43:0x014c, B:45:0x016f, B:46:0x0174, B:48:0x018e, B:15:0x007a, B:17:0x007e), top: B:73:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x014c A[Catch: InvalidKeyException -> 0x0075, TryCatch #0 {InvalidKeyException -> 0x0075, blocks: (B:10:0x0049, B:12:0x0053, B:20:0x0099, B:23:0x00a1, B:25:0x00a7, B:27:0x00b9, B:28:0x00bd, B:30:0x00c3, B:31:0x00d3, B:33:0x00e8, B:35:0x00fa, B:37:0x0102, B:38:0x0128, B:40:0x012c, B:41:0x0146, B:43:0x014c, B:45:0x016f, B:46:0x0174, B:48:0x018e, B:15:0x007a, B:17:0x007e), top: B:73:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x016f A[Catch: InvalidKeyException -> 0x0075, TryCatch #0 {InvalidKeyException -> 0x0075, blocks: (B:10:0x0049, B:12:0x0053, B:20:0x0099, B:23:0x00a1, B:25:0x00a7, B:27:0x00b9, B:28:0x00bd, B:30:0x00c3, B:31:0x00d3, B:33:0x00e8, B:35:0x00fa, B:37:0x0102, B:38:0x0128, B:40:0x012c, B:41:0x0146, B:43:0x014c, B:45:0x016f, B:46:0x0174, B:48:0x018e, B:15:0x007a, B:17:0x007e), top: B:73:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x018e A[Catch: InvalidKeyException -> 0x0075, TRY_LEAVE, TryCatch #0 {InvalidKeyException -> 0x0075, blocks: (B:10:0x0049, B:12:0x0053, B:20:0x0099, B:23:0x00a1, B:25:0x00a7, B:27:0x00b9, B:28:0x00bd, B:30:0x00c3, B:31:0x00d3, B:33:0x00e8, B:35:0x00fa, B:37:0x0102, B:38:0x0128, B:40:0x012c, B:41:0x0146, B:43:0x014c, B:45:0x016f, B:46:0x0174, B:48:0x018e, B:15:0x007a, B:17:0x007e), top: B:73:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x01a2 A[Catch: InvalidKeyException -> 0x01a0, TryCatch #1 {InvalidKeyException -> 0x01a0, blocks: (B:52:0x0198, B:55:0x01a2, B:57:0x01aa, B:60:0x01b0, B:62:0x01be, B:64:0x01ca), top: B:74:0x009d }] */
    /* JADX WARN: Code duplicated, block: B:57:0x01aa A[Catch: InvalidKeyException -> 0x01a0, TryCatch #1 {InvalidKeyException -> 0x01a0, blocks: (B:52:0x0198, B:55:0x01a2, B:57:0x01aa, B:60:0x01b0, B:62:0x01be, B:64:0x01ca), top: B:74:0x009d }] */
    /* JADX WARN: Code duplicated, block: B:59:0x01ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x01b0 A[Catch: InvalidKeyException -> 0x01a0, TryCatch #1 {InvalidKeyException -> 0x01a0, blocks: (B:52:0x0198, B:55:0x01a2, B:57:0x01aa, B:60:0x01b0, B:62:0x01be, B:64:0x01ca), top: B:74:0x009d }] */
    /* JADX WARN: Code duplicated, block: B:62:0x01be A[Catch: InvalidKeyException -> 0x01a0, TryCatch #1 {InvalidKeyException -> 0x01a0, blocks: (B:52:0x0198, B:55:0x01a2, B:57:0x01aa, B:60:0x01b0, B:62:0x01be, B:64:0x01ca), top: B:74:0x009d }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01ca A[Catch: InvalidKeyException -> 0x01a0, TRY_LEAVE, TryCatch #1 {InvalidKeyException -> 0x01a0, blocks: (B:52:0x0198, B:55:0x01a2, B:57:0x01aa, B:60:0x01b0, B:62:0x01be, B:64:0x01ca), top: B:74:0x009d }] */
    /* JADX WARN: Code duplicated, block: B:70:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:37:0x0102, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:40:0x012c, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private ApplicationKeyPairs registerPublicKey(ApplicationKeyPairs applicationKeyPairs, ExceptionResponse exceptionResponse) {
        ExceptionResponse exceptionResponse2;
        KeyRegisterResponse keyRegisterResponseRegister;
        Exception exception;
        PrivateKey privateKeyForSign;
        KeyRegisterResponse keyRegisterResponseCommit;
        Exception exception2;
        ApplicationKeyPairs applicationKeyPairs2 = applicationKeyPairs;
        try {
            String bizId = applicationKeyPairs.getBizId();
            KeyRegisterManager keyRegisterManagerCreateKeyRegisterManager = createKeyRegisterManager(applicationKeyPairs);
            ApplicationKeyPairs localBizKeyPairs = this.mBizCertMemoryDataSource.getLocalBizKeyPairs(bizId);
            boolean z10 = localBizKeyPairs == null;
            LogUtil.d(TAG, "registerPublicKey register " + bizId + " application public key");
            KeyRegisterResponse keyRegisterResponseRegister2 = keyRegisterManagerCreateKeyRegisterManager.register(z10);
            try {
                if (!keyRegisterResponseRegister2.isSuccess()) {
                    try {
                        Exception exception3 = keyRegisterResponseRegister2.getException();
                        if (exception3 instanceof InvalidTimestampException) {
                            LogUtil.d(TAG, "registerPublicKey invalid timestamp, retry register(" + bizId + ")");
                            DateUtil.removeServiceTime(this.mBizHostnameMap.get(bizId));
                            keyRegisterResponseRegister = keyRegisterManagerCreateKeyRegisterManager.register(z10);
                        } else if (exception3 instanceof InvalidChallengeException) {
                            LogUtil.d(TAG, "registerPublicKey invalid nonce, retry register(" + bizId + ")");
                            keyRegisterResponseRegister = keyRegisterManagerCreateKeyRegisterManager.register(z10);
                        }
                        if (keyRegisterResponseRegister.isSuccess()) {
                            exception = keyRegisterResponseRegister.getException();
                            if (exception != null) {
                                return null;
                            }
                            if (exception instanceof InvalidAccountException) {
                                if (exceptionResponse != null) {
                                    exceptionResponse.setExceptionCode(ExceptionCode.ACCOUNT_AUTH_ERROR);
                                    exceptionResponse.setSecondaryExceptionCode(keyRegisterResponseRegister.getExceptionCode());
                                }
                                if (localBizKeyPairs != null) {
                                    Util.deleteApplicationKeyPairsKeystoreData(this.mContext, localBizKeyPairs);
                                    this.mBizCertMemoryDataSource.removeLocalBizKeyPairs(bizId);
                                }
                            }
                            if (exceptionResponse != null) {
                                return null;
                            }
                            exceptionResponse.setException(exception);
                            return null;
                        }
                        if (z10 && keyRegisterResponseRegister.isNoNeedReset()) {
                            Util.deleteApplicationKeyPairsKeystoreData(this.mContext, applicationKeyPairs2);
                            String accountAuthMsg = keyRegisterManagerCreateKeyRegisterManager.getParameters().getAccountAuthMsg();
                            localBizKeyPairs.setAccountAuthMsg(accountAuthMsg);
                            if (accountAuthMsg != null) {
                                localBizKeyPairs.setRegisterWithTrustRoot(true);
                            }
                            if (localBizKeyPairs.isExpired()) {
                                localBizKeyPairs.setInvalidTime(DateUtil.now() + TimeUnit.DAYS.toMillis(1L));
                            }
                            LogUtil.d(TAG, "registerPublicKey " + bizId + " application key association data updated");
                            return localBizKeyPairs;
                        }
                        privateKeyForSign = applicationKeyPairs.getPrivateKeyForSign();
                        keyRegisterResponseCommit = keyRegisterManagerCreateKeyRegisterManager.commit(keyRegisterResponseRegister.getAccessId(), privateKeyForSign);
                        if (!keyRegisterResponseCommit.isSuccess()) {
                            exception2 = keyRegisterResponseCommit.getException();
                            if (exception2 instanceof InvalidTimestampException) {
                                LogUtil.d(TAG, "registerPublicKey invalid timestamp, retry commit(" + bizId + ")");
                                DateUtil.removeServiceTime(this.mBizHostnameMap.get(bizId));
                                keyRegisterResponseCommit = keyRegisterManagerCreateKeyRegisterManager.commit(keyRegisterResponseRegister.getAccessId(), privateKeyForSign);
                            } else if (exception2 instanceof InvalidChallengeException) {
                                LogUtil.d(TAG, "registerPublicKey invalid nonce, retry commit(" + bizId + ")");
                                keyRegisterResponseCommit = keyRegisterManagerCreateKeyRegisterManager.commit(keyRegisterResponseRegister.getAccessId(), privateKeyForSign);
                            }
                        }
                        if (keyRegisterResponseCommit.isSuccess()) {
                            if (keyRegisterResponseCommit.getException() == null && exceptionResponse != null) {
                                exceptionResponse.setException(keyRegisterResponseCommit.getException());
                                return null;
                            }
                        }
                        applicationKeyPairs2.setRegisterWithTrustRoot(keyRegisterResponseRegister.isSignWithTrustRoot());
                        applicationKeyPairs2.setAccessId(keyRegisterResponseRegister.getAccessId());
                        applicationKeyPairs2.setInvalidTime(DateUtil.now() + TimeUnit.DAYS.toMillis(keyRegisterManagerCreateKeyRegisterManager.getExpireDays()));
                        if (localBizKeyPairs != null) {
                            Util.deleteApplicationKeyPairsKeystoreData(this.mContext, localBizKeyPairs);
                        }
                        this.mBizCertMemoryDataSource.setLocalBizKeyPairs(bizId, applicationKeyPairs2);
                        LogUtil.d(TAG, "registerPublicKey commit and updated " + bizId + " application key completed");
                        return applicationKeyPairs2;
                    } catch (InvalidKeyException e3) {
                        e = e3;
                        exceptionResponse2 = exceptionResponse;
                        LogUtil.e(TAG, "registerPublicKey error. " + e);
                        if (exceptionResponse2 != 0) {
                            return null;
                        }
                        exceptionResponse2.setException(e);
                        return null;
                    }
                }
                if (keyRegisterResponseRegister.isSuccess()) {
                    exception = keyRegisterResponseRegister.getException();
                    if (exception != null) {
                        return null;
                    }
                    if (exception instanceof InvalidAccountException) {
                        if (exceptionResponse != null) {
                            exceptionResponse.setExceptionCode(ExceptionCode.ACCOUNT_AUTH_ERROR);
                            exceptionResponse.setSecondaryExceptionCode(keyRegisterResponseRegister.getExceptionCode());
                        }
                        if (localBizKeyPairs != null) {
                            Util.deleteApplicationKeyPairsKeystoreData(this.mContext, localBizKeyPairs);
                            this.mBizCertMemoryDataSource.removeLocalBizKeyPairs(bizId);
                        }
                    }
                    if (exceptionResponse != null) {
                        return null;
                    }
                    exceptionResponse.setException(exception);
                    return null;
                }
                if (z10) {
                }
                privateKeyForSign = applicationKeyPairs.getPrivateKeyForSign();
                keyRegisterResponseCommit = keyRegisterManagerCreateKeyRegisterManager.commit(keyRegisterResponseRegister.getAccessId(), privateKeyForSign);
                if (!keyRegisterResponseCommit.isSuccess()) {
                    exception2 = keyRegisterResponseCommit.getException();
                    if (exception2 instanceof InvalidTimestampException) {
                        LogUtil.d(TAG, "registerPublicKey invalid timestamp, retry commit(" + bizId + ")");
                        DateUtil.removeServiceTime(this.mBizHostnameMap.get(bizId));
                        keyRegisterResponseCommit = keyRegisterManagerCreateKeyRegisterManager.commit(keyRegisterResponseRegister.getAccessId(), privateKeyForSign);
                    } else if (exception2 instanceof InvalidChallengeException) {
                        LogUtil.d(TAG, "registerPublicKey invalid nonce, retry commit(" + bizId + ")");
                        keyRegisterResponseCommit = keyRegisterManagerCreateKeyRegisterManager.commit(keyRegisterResponseRegister.getAccessId(), privateKeyForSign);
                    }
                }
                if (keyRegisterResponseCommit.isSuccess()) {
                    return keyRegisterResponseCommit.getException() == null ? null : null;
                }
                applicationKeyPairs2.setRegisterWithTrustRoot(keyRegisterResponseRegister.isSignWithTrustRoot());
                applicationKeyPairs2.setAccessId(keyRegisterResponseRegister.getAccessId());
                applicationKeyPairs2.setInvalidTime(DateUtil.now() + TimeUnit.DAYS.toMillis(keyRegisterManagerCreateKeyRegisterManager.getExpireDays()));
                if (localBizKeyPairs != null) {
                    Util.deleteApplicationKeyPairsKeystoreData(this.mContext, localBizKeyPairs);
                }
                this.mBizCertMemoryDataSource.setLocalBizKeyPairs(bizId, applicationKeyPairs2);
                LogUtil.d(TAG, "registerPublicKey commit and updated " + bizId + " application key completed");
                return applicationKeyPairs2;
            } catch (InvalidKeyException e10) {
                e = e10;
                exceptionResponse2 = applicationKeyPairs2;
                LogUtil.e(TAG, "registerPublicKey error. " + e);
                if (exceptionResponse2 != 0) {
                    return null;
                }
                exceptionResponse2.setException(e);
                return null;
            }
            keyRegisterResponseRegister = keyRegisterResponseRegister2;
        } catch (InvalidKeyException e11) {
            e = e11;
            exceptionResponse2 = exceptionResponse;
        }
    }

    private Set<String> upgradeAllCert(Set<String> set) {
        HashSet hashSet = new HashSet();
        for (String str : set) {
            if (Thread.currentThread().isInterrupted()) {
                LogUtil.d(TAG, "upgradeAllCert current thread is interrupted before upgrade " + str + " certificate");
                break;
            }
            try {
                String str2 = this.mBizHostnameMap.get(str);
                CertUpgradeManager certUpgradeManager = new CertUpgradeManager(this.mContext);
                certUpgradeManager.setHostname(str2);
                certUpgradeManager.setBiz(str);
                certUpgradeManager.setVersion(this.mBizCertMemoryDataSource.getUpgradeCertResponse(str).getVersion());
                UpgradeCertResponse upgradeCertResponseUpgradeCert = certUpgradeManager.upgradeCert();
                if (Thread.currentThread().isInterrupted()) {
                    LogUtil.d(TAG, "upgradeAllCert current thread is interrupted while upgrading " + str + " certificate");
                    break;
                }
                if (!upgradeCertResponseUpgradeCert.isNull()) {
                    this.mBizCertMemoryDataSource.getUpgradeCertResponse(str).assign(upgradeCertResponseUpgradeCert);
                }
                hashSet.add(str);
            } catch (BizDataNotFoundException | InvalidArgumentException | IOException | CertificateException | JSONException e3) {
                LogUtil.e(TAG, "upgradeAllCert download " + str + " certificate error. " + e3);
            }
        }
        return hashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void upgradeAllCertAndSave(Set<String> set, long j2) {
        if (upgradeAllCert(set).isEmpty()) {
            return;
        }
        try {
            Util.saveBizCertRecordInSP(this.mContext, set, this.mBizCertMemoryDataSource, j2);
        } catch (KeyStoreException e3) {
            LogUtil.w(TAG, "upgradeAllCertAndSave failed to store the downloaded certificate record locally. " + e3);
        }
    }

    public ChallengeClient acquireChallengeClient(String str) throws BizDataNotFoundException {
        if (this.mBizHostnameMap.containsKey(str)) {
            return new ChallengeClient(str, this.mDeviceId, this.mBizHostnameMap.get(str));
        }
        throw new BizDataNotFoundException("Please set a domain name for the biz");
    }

    public FileCipherSession acquireFileCipherSession(String str, String str2) {
        ApplicationKeyPairs applicationKeyPairs;
        FileCipherFunction fileCipherFunction = new FileCipherFunction(this.mContext, str2);
        String accessId = null;
        if (isNeedRegisterPublicKey(str) && (applicationKeyPairs = getApplicationKeyPairs(str, null)) != null) {
            accessId = applicationKeyPairs.getAccessId();
        }
        if (accessId == null) {
            LogUtil.e(TAG, "acquireFileCipherSession no accessId, use deviceId");
            accessId = this.mDeviceId;
        }
        fileCipherFunction.setAccessId(accessId);
        return new FileCipherSession(str, this, fileCipherFunction);
    }

    public Session acquireSession(String str, Map<String, NegotiationParam> map) {
        Session session = (Session) this.sSessionPool.b();
        if (session == null) {
            session = new Session(this, this.mSessionExpireTime);
        }
        session.acquire(str, map, this.mSessionAcquired);
        this.mSessionAcquired.getAndIncrement();
        return session;
    }

    public boolean auth(String str, String str2, String str3) throws AuthException {
        try {
            String strCheckBizList = checkBizList(str);
            waitInitCryptoResource();
            ExceptionResponse exceptionResponse = new ExceptionResponse();
            PublicKey publicKeyForSign = getPublicKeyForSign(strCheckBizList, exceptionResponse);
            if (publicKeyForSign != null) {
                return AuthenticationSignatureMethod.defaultVerify(str2, str3, publicKeyForSign);
            }
            throw new BizDataNotFoundException("Missing biz certificate. " + exceptionResponse.getException());
        } catch (EncryptException | BizDataNotFoundException e3) {
            throw new AuthException(e3);
        }
    }

    public String checkBizList(String str) throws BizDataNotFoundException {
        if (str == null) {
            throw new BizDataNotFoundException("Please specify the correct biz name but not null");
        }
        if (this.mBizHostnameMap.containsKey(str) || isUseHardcodedPublicKey(str)) {
            return str;
        }
        throw new BizDataNotFoundException("Please use the correct biz name but not ".concat(str));
    }

    public void clearBizMemoryData(String str) {
        try {
            checkBizList(str);
            waitInitCryptoResource();
            Util.deleteBizCertRecordInSP(this.mContext, str);
            deleteMemoryData(str);
        } catch (BizDataNotFoundException unused) {
        }
    }

    public String getApplicationKeyAccessId(String str, boolean z10) throws EncryptException {
        ApplicationKeyPairs localBizKeyPairs;
        waitInitCryptoResource();
        try {
            if (str == null) {
                throw new BizDataNotFoundException("Please specify the correct biz name but not null");
            }
            if (!this.mBizHostnameMap.containsKey(str)) {
                throw new BizDataNotFoundException("Please set a domain name for the biz");
            }
            if (z10) {
                ExceptionResponse exceptionResponse = new ExceptionResponse();
                localBizKeyPairs = getApplicationKeyPairs(str, exceptionResponse);
                if (localBizKeyPairs == null) {
                    throw new KeyException("Missing application key pair. " + exceptionResponse.getException());
                }
            } else {
                localBizKeyPairs = this.mBizCertMemoryDataSource.getLocalBizKeyPairs(str);
            }
            if (localBizKeyPairs == null) {
                return null;
            }
            return localBizKeyPairs.getAccessId();
        } catch (BizDataNotFoundException | KeyException e3) {
            throw new EncryptException(e3);
        }
    }

    public ApplicationKeyPairs getApplicationKeyPairs(String str, ExceptionResponse exceptionResponse) {
        if (!this.mNeedRegisterPubKeyMap.containsKey(str)) {
            if (exceptionResponse == null) {
                return null;
            }
            exceptionResponse.setException(new InvalidArgumentException(a.u("Biz(", str, ") is not set in publicKey register list")));
            return null;
        }
        synchronized (this.mCheckLocalKey) {
            try {
                ApplicationKeyPairs localBizKeyPairs = this.mBizCertMemoryDataSource.getLocalBizKeyPairs(str);
                boolean z10 = localBizKeyPairs == null;
                if (!z10 && !isApplicationKeyValid(localBizKeyPairs)) {
                    z10 = true;
                }
                if (!z10 && isAccountTokenChange(localBizKeyPairs)) {
                    z10 = true;
                }
                if (!z10) {
                    LogUtil.d(TAG, "getApplicationKeyPairs " + str + " application public key has been uploaded");
                    return localBizKeyPairs;
                }
                Future<?> futurePostOnBackgroundThread = ThreadUtil.postOnBackgroundThread(new k(this, 1, str, exceptionResponse));
                try {
                    futurePostOnBackgroundThread.get(25L, TimeUnit.SECONDS);
                } catch (InterruptedException | ExecutionException | TimeoutException e3) {
                    futurePostOnBackgroundThread.cancel(true);
                    LogUtil.e(TAG, "getApplicationKeyPairs error. " + e3);
                }
                return this.mBizCertMemoryDataSource.getLocalBizKeyPairs(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public long getBizCertVersion(String str) throws BizDataNotFoundException {
        String strCheckBizList = checkBizList(str);
        waitInitCryptoResource();
        ExceptionResponse exceptionResponse = new ExceptionResponse();
        UpgradeCertResponse bizCertificate = getBizCertificate(strCheckBizList, exceptionResponse);
        if (bizCertificate != null) {
            return bizCertificate.getVersion();
        }
        BizPublicKeyConfig hardcodedPublicKey = this.mBizCertMemoryDataSource.getHardcodedPublicKey(strCheckBizList);
        if (hardcodedPublicKey != null) {
            return hardcodedPublicKey.getVersion();
        }
        throw new BizDataNotFoundException("Missing biz certificate. " + exceptionResponse.getException());
    }

    public UpgradeCertResponse getBizCertificate(String str, ExceptionResponse exceptionResponse) {
        try {
            synchronized (this.mCheckBizCertLock) {
                UpgradeCertResponse upgradeCertResponse = this.mBizCertMemoryDataSource.getUpgradeCertResponse(str);
                if (upgradeCertResponse.isNull()) {
                    CertUpgradeManager certUpgradeManager = new CertUpgradeManager(this.mContext);
                    certUpgradeManager.setBiz(str);
                    certUpgradeManager.setHostname(getBizHostname(str));
                    Future<?> futurePostOnBackgroundThread = ThreadUtil.postOnBackgroundThread(new b(this, certUpgradeManager, str, exceptionResponse, 1));
                    try {
                        futurePostOnBackgroundThread.get(15L, TimeUnit.SECONDS);
                    } catch (InterruptedException | ExecutionException | TimeoutException e3) {
                        futurePostOnBackgroundThread.cancel(true);
                        LogUtil.e(TAG, "getBizCertificate error. " + e3);
                        if (exceptionResponse != null) {
                            exceptionResponse.setException(e3);
                        }
                    }
                    UpgradeCertResponse upgradeCertResponse2 = this.mBizCertMemoryDataSource.getUpgradeCertResponse(str);
                    boolean zIsNull = upgradeCertResponse2.isNull();
                    StringBuilder sb2 = new StringBuilder("getBizCertificate download ");
                    sb2.append(str);
                    sb2.append(" certificate ");
                    sb2.append(!zIsNull);
                    LogUtil.d(TAG, sb2.toString());
                    if (zIsNull) {
                        return null;
                    }
                    ThreadUtil.postOnBackgroundThread(new l0(4, this, str));
                    return upgradeCertResponse2;
                }
                if (this.mIsInitWithoutInternetConnection) {
                    if (Util.upgradeCertInSeconds(this.mBizCertMemoryDataSource.getBizUpgradeTime(), this.mUpgradeCycle.getSeconds()) < 0) {
                        LogUtil.d(TAG, "getBizCertificate upgrade the biz certificate immediately");
                        Future<?> futurePostOnBackgroundThread2 = ThreadUtil.postOnBackgroundThread(new Runnable() { // from class: com.allawn.cryptography.core.CryptoCore.1
                            @Override // java.lang.Runnable
                            public void run() {
                                CryptoCore cryptoCore = CryptoCore.this;
                                cryptoCore.upgradeAllCertAndSave(cryptoCore.mNeedCertificateDownloadSet, DateUtil.now());
                            }
                        });
                        try {
                            futurePostOnBackgroundThread2.get(15L, TimeUnit.SECONDS);
                        } catch (InterruptedException | ExecutionException | TimeoutException e10) {
                            futurePostOnBackgroundThread2.cancel(true);
                            LogUtil.e(TAG, "getBizCertificate error. " + e10);
                        }
                        UpgradeCertResponse upgradeCertResponse3 = this.mBizCertMemoryDataSource.getUpgradeCertResponse(str);
                        boolean zIsNull2 = upgradeCertResponse3.isNull();
                        StringBuilder sb3 = new StringBuilder("getBizCertificate get ");
                        sb3.append(str);
                        sb3.append(" certificate ");
                        sb3.append(!zIsNull2);
                        LogUtil.d(TAG, sb3.toString());
                        if (zIsNull2) {
                            return null;
                        }
                        return upgradeCertResponse3;
                    }
                }
                LogUtil.d(TAG, "getBizCertificate already have " + str + " certificate");
                return upgradeCertResponse;
                throw th;
            }
        } catch (BizDataNotFoundException e11) {
            if (exceptionResponse == null) {
                return null;
            }
            exceptionResponse.setException(e11);
            return null;
        }
    }

    public String getBizHostname(String str) {
        return this.mBizHostnameMap.get(str);
    }

    public BizCertMemoryDataSource getBizKeyMemoryDataSource() {
        return this.mBizCertMemoryDataSource;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0069  */
    public BizPublicKeys getBizPublicKeys(String str, boolean z10, String str2, ExceptionResponse exceptionResponse) {
        BizPublicKeys bizPublicKeys;
        PublicKey publicKeyBytesToPublicKey;
        PublicKey publicKeyBytesToPublicKey2 = null;
        if (isUseHardcodedPublicKey(str)) {
            bizPublicKeys = null;
        } else {
            if (z10) {
                UpgradeCertResponse bizCertificate = getBizCertificate(str, exceptionResponse);
                if (bizCertificate != null) {
                    bizPublicKeys = new BizPublicKeys(bizCertificate.getCert4Sign().getPublicKey(), bizCertificate.getCert4Encrypt().getPublicKey(), bizCertificate.getVersion());
                } else {
                    bizPublicKeys = null;
                }
            } else {
                try {
                    UpgradeCertResponse upgradeCertResponse = this.mBizCertMemoryDataSource.getUpgradeCertResponse(str);
                    if (upgradeCertResponse.isNull()) {
                        bizPublicKeys = null;
                    } else {
                        bizPublicKeys = new BizPublicKeys(upgradeCertResponse.getCert4Sign().getPublicKey(), upgradeCertResponse.getCert4Encrypt().getPublicKey(), upgradeCertResponse.getVersion());
                    }
                } catch (BizDataNotFoundException e3) {
                    LogUtil.d(TAG, "getBizPublicKeys No online certificate: " + e3.getMessage());
                }
            }
            if (bizPublicKeys == null) {
                LogUtil.d(TAG, "getBizPublicKeys missing " + str + " online certificate");
            }
        }
        if (bizPublicKeys == null) {
            try {
                BizPublicKeyConfig hardcodedPublicKey = this.mBizCertMemoryDataSource.getHardcodedPublicKey(str);
                if (hardcodedPublicKey != null) {
                    if (hardcodedPublicKey.getPublicKeyForSign() != null) {
                        publicKeyBytesToPublicKey = str2 == null ? KeyUtil.bytesToPublicKey(Base64Utils.decodeFromString(hardcodedPublicKey.getPublicKeyForSign())) : KeyUtil.bytesToPublicKey(Base64Utils.decodeFromString(hardcodedPublicKey.getPublicKeyForSign()), str2);
                    } else {
                        publicKeyBytesToPublicKey = null;
                    }
                    if (hardcodedPublicKey.getPublicKeyForEncrypt() != null) {
                        publicKeyBytesToPublicKey2 = str2 == null ? KeyUtil.bytesToPublicKey(Base64Utils.decodeFromString(hardcodedPublicKey.getPublicKeyForEncrypt())) : KeyUtil.bytesToPublicKey(Base64Utils.decodeFromString(hardcodedPublicKey.getPublicKeyForEncrypt()), str2);
                    }
                    bizPublicKeys = new BizPublicKeys(publicKeyBytesToPublicKey, publicKeyBytesToPublicKey2, hardcodedPublicKey.getVersion());
                }
            } catch (NoSuchAlgorithmException | InvalidKeySpecException e10) {
                LogUtil.w(TAG, "getBizPublicKeys generatePublic fail. " + e10);
            }
            if (bizPublicKeys == null) {
                LogUtil.d(TAG, "getBizPublicKeys missing " + str + " hardcoded public key");
            }
        }
        return bizPublicKeys;
    }

    public Context getContext() {
        return this.mContext;
    }

    public String getDevice() {
        return this.mDeviceId;
    }

    public SceneConfig getSceneConfig(String str) throws SceneNotFoundException {
        SceneConfig sceneConfig = this.mSceneConfigMap.get(str);
        if (sceneConfig != null) {
            return sceneConfig;
        }
        throw new SceneNotFoundException(str);
    }

    public SceneData getSceneData(String str, String str2) {
        SceneData sceneData;
        synchronized (this.mLock) {
            sceneData = this.mCryptoSceneDataRepository.getSceneData(str, str2);
        }
        return sceneData;
    }

    public boolean isNeedRegisterPublicKey(String str) {
        return this.mNeedRegisterPubKeyMap.containsKey(str);
    }

    public boolean isUseHardcodedPublicKey(String str) {
        return this.mUseHardcodedPublicKeyBizSet.contains(str);
    }

    public void refreshApplicationKeyPair(String str) {
        waitInitCryptoResource();
        if (this.mNeedRegisterPubKeyMap.containsKey(str)) {
            ApplicationKeyPairs localBizKeyPairs = this.mBizCertMemoryDataSource.getLocalBizKeyPairs(str);
            if (localBizKeyPairs != null) {
                Util.deleteApplicationKeyPairsKeystoreData(this.mContext, localBizKeyPairs);
                this.mBizCertMemoryDataSource.removeLocalBizKeyPairs(str);
            }
            HashSet hashSet = new HashSet();
            for (String str2 : this.mSceneConfigMap.keySet()) {
                synchronized (this.mLock) {
                    try {
                        SceneData sceneData = this.mCryptoSceneDataRepository.getSceneData(str, str2);
                        if (sceneData != null && sceneData.isRelatedPublicKey()) {
                            this.mCryptoSceneDataRepository.lambda$addSceneData$0(str, sceneData);
                            hashSet.add(SceneUtil.spliceKeyAlias(str, str2));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            SceneUtil.deleteLocalSceneDataList(this.mContext, hashSet);
            getApplicationKeyPairs(str, null);
            LogUtil.d(TAG, "refreshApplicationKeyPair " + str + " application key change");
        }
    }

    public boolean releaseSession(Session session) {
        if (!session.release()) {
            return false;
        }
        this.mSessionAcquired.getAndDecrement();
        return this.sSessionPool.a(session);
    }

    public void saveSceneData(String str, SceneData sceneData) {
        synchronized (this.mLock) {
            this.mCryptoSceneDataRepository.addSceneData(str, sceneData);
        }
        SceneConfig sceneConfig = this.mSceneConfigMap.get(sceneData.getScene());
        if (sceneConfig == null || !sceneConfig.isNeedLongTermReuse()) {
            return;
        }
        ThreadUtil.postOnBackgroundThread(new b(this, str, sceneConfig, sceneData, 2));
    }

    public void updateAccountAuthMsg(String str, String str2) {
        if (this.mAccountAuthMsgMap.containsKey(str)) {
            this.mAccountAuthMsgMap.put(str, str2);
        }
    }

    public void updateBizHostname(String str, String str2) {
        String strOrganizeHostname;
        if (str == null || !this.mBizHostnameMap.containsKey(str) || (strOrganizeHostname = HttpUtil.organizeHostname(str2)) == null || strOrganizeHostname.equals(this.mBizHostnameMap.get(str))) {
            return;
        }
        waitInitCryptoResource();
        this.mBizHostnameMap.put(str, strOrganizeHostname);
        Util.updateBizCertHashHostRecordInSP(this.mContext, str, this.mBizHostnameMap);
        deleteMemoryData(str);
        LogUtil.d(TAG, "updateBizHostname " + str + " hostname change");
    }

    public void updateBizPublicKey(String str, BizPublicKeyConfig bizPublicKeyConfig) {
        if (str == null || !this.mBizCertMemoryDataSource.hasSetHardcodedPublicKey(str) || bizPublicKeyConfig == null || bizPublicKeyConfig.equals(this.mBizCertMemoryDataSource.getHardcodedPublicKey(str))) {
            return;
        }
        waitInitCryptoResource();
        this.mBizCertMemoryDataSource.setHardcodedPublicKey(str, bizPublicKeyConfig);
        HashSet hashSet = new HashSet();
        for (String str2 : this.mSceneConfigMap.keySet()) {
            synchronized (this.mLock) {
                try {
                    SceneData sceneData = this.mCryptoSceneDataRepository.getSceneData(str, str2);
                    if (sceneData != null && sceneData.isRelatedCertificate()) {
                        this.mCryptoSceneDataRepository.lambda$addSceneData$0(str, sceneData);
                        hashSet.add(SceneUtil.spliceKeyAlias(str, str2));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        SceneUtil.deleteLocalSceneDataList(this.mContext, hashSet);
        LogUtil.d(TAG, "updateBizPublicKey " + str + " hardcoded public key change");
    }

    public boolean verify(String str, long j2, byte[] bArr, byte[] bArr2, SignatureAlgorithmEnum signatureAlgorithmEnum) throws AuthException {
        try {
            String strCheckBizList = checkBizList(str);
            waitInitCryptoResource();
            PublicKey publicKeyForSign = getPublicKeyForSign(strCheckBizList, j2);
            if (publicKeyForSign == null) {
                throw new BizDataNotFoundException("Missing biz certificate");
            }
            Signature signature = Signature.getInstance(signatureAlgorithmEnum.getName());
            signature.initVerify(publicKeyForSign);
            signature.update(bArr);
            return signature.verify(bArr2);
        } catch (BizDataNotFoundException | InvalidKeyException | NoSuchAlgorithmException | SignatureException e3) {
            throw new AuthException(e3);
        }
    }

    public void waitInitCryptoResource() {
        if (this.mInitCryptoResourceFuture == null) {
            return;
        }
        synchronized (this.mInitLock) {
            Future future = this.mInitCryptoResourceFuture;
            if (future != null && !future.isCancelled()) {
                try {
                    this.mInitCryptoResourceFuture.get(3L, TimeUnit.SECONDS);
                } catch (InterruptedException | ExecutionException | TimeoutException unused) {
                    this.mInitCryptoResourceFuture.cancel(true);
                    this.mInitCryptoResourceFuture = null;
                    LogUtil.e(TAG, "waitInitCryptoResource CryptoCore init interrupt");
                }
            }
        }
    }

    private void registerLocalPublicKeys(Set<String> set, Map<String, ExceptionResponse> map) {
        if (set.isEmpty()) {
            return;
        }
        if (Thread.currentThread().isInterrupted()) {
            LogUtil.d(TAG, "registerLocalPublicKeys current thread is interrupted before register");
            return;
        }
        final HashSet hashSet = new HashSet();
        for (String str : set) {
            ExceptionResponse exceptionResponse = map != null ? map.get(str) : null;
            try {
                ApplicationKeyPairs applicationKeyPairsGenerateInternalApplicationKeyPairs = Util.generateInternalApplicationKeyPairs(this.mContext, str, String.valueOf(DateUtil.now()));
                applicationKeyPairsGenerateInternalApplicationKeyPairs.setDeviceId(this.mDeviceId);
                if (this.mAccountAuthMsgMap.containsKey(str)) {
                    applicationKeyPairsGenerateInternalApplicationKeyPairs.setAccountAuthMsg(this.mAccountAuthMsgMap.get(str));
                }
                if (Thread.currentThread().isInterrupted()) {
                    LogUtil.d(TAG, "registerLocalPublicKeys current thread is interrupted before register " + applicationKeyPairsGenerateInternalApplicationKeyPairs.getBizId() + " application public key");
                    Util.deleteApplicationKeyPairsKeystoreData(this.mContext, applicationKeyPairsGenerateInternalApplicationKeyPairs);
                    break;
                }
                ApplicationKeyPairs applicationKeyPairsRegisterPublicKey = registerPublicKey(applicationKeyPairsGenerateInternalApplicationKeyPairs, exceptionResponse);
                if (applicationKeyPairsRegisterPublicKey == null) {
                    Util.deleteApplicationKeyPairsKeystoreData(this.mContext, applicationKeyPairsGenerateInternalApplicationKeyPairs);
                } else {
                    hashSet.add(applicationKeyPairsRegisterPublicKey.getBizId());
                }
            } catch (EncryptException | NoSuchAlgorithmException | InvalidKeySpecException e3) {
                if (exceptionResponse != null) {
                    exceptionResponse.setException(e3);
                }
            }
        }
        ThreadUtil.postOnBackgroundThread(new Runnable() { // from class: com.allawn.cryptography.core.CryptoCore.2
            @Override // java.lang.Runnable
            public void run() {
                HashMap map2 = new HashMap();
                if (!hashSet.isEmpty()) {
                    for (String str2 : hashSet) {
                        try {
                            String strEncryptApplicationKeyRecord = Util.encryptApplicationKeyRecord(CryptoCore.this.mBizCertMemoryDataSource.getLocalBizKeyPairs(str2), (String) CryptoCore.this.mBizHostnameMap.get(str2), CryptoCore.this.mContext);
                            if (strEncryptApplicationKeyRecord != null) {
                                map2.put(str2, strEncryptApplicationKeyRecord);
                            }
                        } catch (EncryptException | InvalidArgumentException | KeyStoreException | JSONException e10) {
                            LogUtil.e(CryptoCore.TAG, "registerLocalPublicKeys " + str2 + " success register record encrypt failed. " + e10);
                        }
                    }
                }
                Util.saveLocalKeysRecordInSP(CryptoCore.this.mContext, map2);
            }
        });
    }

    private PublicKey getPublicKeyForSign(String str, long j2) {
        try {
            UpgradeCertResponse upgradeCertResponse = this.mBizCertMemoryDataSource.getUpgradeCertResponse(str);
            if (!upgradeCertResponse.isNull() && upgradeCertResponse.getVersion() == j2) {
                LogUtil.d(TAG, "getPublicKeyForSign data using memory");
                return upgradeCertResponse.getCert4Sign().getPublicKey();
            }
        } catch (BizDataNotFoundException unused) {
            LogUtil.d(TAG, "getPublicKeyForSign no valid domain name set");
        }
        UpgradeCertResponse bizCertificateByVersionInSP = Util.readBizCertificateByVersionInSP(this.mContext, str, j2);
        if (bizCertificateByVersionInSP != null && !bizCertificateByVersionInSP.isNull()) {
            LogUtil.d(TAG, "getPublicKeyForSign data using sp");
            return bizCertificateByVersionInSP.getCert4Sign().getPublicKey();
        }
        String str2 = this.mBizHostnameMap.get(str);
        CertUpgradeManager certUpgradeManager = new CertUpgradeManager(this.mContext);
        certUpgradeManager.setHostname(str2);
        certUpgradeManager.setBiz(str);
        certUpgradeManager.setVersion(j2);
        UpgradeCertResponse upgradeCertResponseFetchByVersion = fetchByVersion(certUpgradeManager);
        if (!upgradeCertResponseFetchByVersion.isNull() && upgradeCertResponseFetchByVersion.getVersion() == j2) {
            try {
                Util.saveBizCertificateWithVersionRecordInSP(this.mContext, upgradeCertResponseFetchByVersion);
            } catch (KeyStoreException e3) {
                LogUtil.w(TAG, "getPublicKeyForSign save biz certificate error. " + e3);
            }
            LogUtil.d(TAG, "getPublicKeyForSign data using latest downloaded");
            return upgradeCertResponseFetchByVersion.getCert4Sign().getPublicKey();
        }
        try {
            BizPublicKeyConfig hardcodedPublicKey = this.mBizCertMemoryDataSource.getHardcodedPublicKey(str);
            if (hardcodedPublicKey == null || hardcodedPublicKey.getVersion() != j2) {
                return null;
            }
            String publicKeyForSign = hardcodedPublicKey.getPublicKeyForSign();
            LogUtil.d(TAG, "getPublicKeyForSign data using hardcode");
            return KeyUtil.bytesToPublicKey(Base64Utils.decodeFromString(publicKeyForSign));
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e10) {
            LogUtil.w(TAG, "getPublicKeyForSign generatePublic fail. " + e10);
            return null;
        }
    }
}
