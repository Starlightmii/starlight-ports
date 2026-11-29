package com.allawn.cryptography;

import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.l0;
import com.allawn.cryptography.core.CryptoCore;
import com.allawn.cryptography.cpace.CPaceFunction;
import com.allawn.cryptography.data.source.SessionSceneDataRepository;
import com.allawn.cryptography.digitalenvelope.EccDigitalEnvelopeFunction;
import com.allawn.cryptography.digitalenvelope.RsaDigitalEnvelopeFunction;
import com.allawn.cryptography.entity.CryptoConfig;
import com.allawn.cryptography.entity.ExceptionResponse;
import com.allawn.cryptography.entity.Function;
import com.allawn.cryptography.entity.NegotiationAlgorithmEnum;
import com.allawn.cryptography.entity.NegotiationParam;
import com.allawn.cryptography.entity.SceneConfig;
import com.allawn.cryptography.exception.BizDataNotFoundException;
import com.allawn.cryptography.exception.SceneNotFoundException;
import com.allawn.cryptography.exception.SessionExpiredException;
import com.allawn.cryptography.keymanager.entity.ApplicationKeyPairs;
import com.allawn.cryptography.noiseprotocol.NoiseNegotiationFunction;
import com.allawn.cryptography.security.cert.Constant;
import com.allawn.cryptography.sigma.SigmaFunction;
import com.allawn.cryptography.util.CryptoConfigUtil;
import com.allawn.cryptography.util.LogUtil;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class Session {
    public static final int DEFAULT_EXPIRE_TIME = 60;
    private static final String TAG = "Session";
    private String mBiz;
    private final Map<String, CryptoConfig> mCryptoConfigMap;
    private final CryptoCore mCryptoCore;
    private final ExceptionResponse mExceptionResponse;
    private Handler mExpireHandler;
    private Runnable mExpireRunnable;
    private final int mExpireTime;
    private final Object mFunctionLock;
    private final Map<String, Function> mFunctionMap;
    private boolean mIsExpired;
    private final Map<String, NegotiationParam> mNegotiationParamMap;
    private final SessionSceneDataRepository mSceneDataRepository;
    private final SessionAccessId mSessionAccessId;

    /* JADX INFO: renamed from: com.allawn.cryptography.Session$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$allawn$cryptography$entity$NegotiationAlgorithmEnum;

        static {
            int[] iArr = new int[NegotiationAlgorithmEnum.values().length];
            $SwitchMap$com$allawn$cryptography$entity$NegotiationAlgorithmEnum = iArr;
            try {
                iArr[NegotiationAlgorithmEnum.RSA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$allawn$cryptography$entity$NegotiationAlgorithmEnum[NegotiationAlgorithmEnum.EC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$allawn$cryptography$entity$NegotiationAlgorithmEnum[NegotiationAlgorithmEnum.NOISE_NN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$allawn$cryptography$entity$NegotiationAlgorithmEnum[NegotiationAlgorithmEnum.NOISE_NK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$allawn$cryptography$entity$NegotiationAlgorithmEnum[NegotiationAlgorithmEnum.NOISE_KK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$allawn$cryptography$entity$NegotiationAlgorithmEnum[NegotiationAlgorithmEnum.NOISE_IK.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$allawn$cryptography$entity$NegotiationAlgorithmEnum[NegotiationAlgorithmEnum.NOISE_IX.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$allawn$cryptography$entity$NegotiationAlgorithmEnum[NegotiationAlgorithmEnum.CPACE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$allawn$cryptography$entity$NegotiationAlgorithmEnum[NegotiationAlgorithmEnum.SIGMA.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public static class SessionAccessId {
        private String mAccessId;
        private final Set<String> mSceneSet = new HashSet();

        public void addScene(String str) {
            this.mSceneSet.add(str);
        }

        public void clear() {
            this.mSceneSet.clear();
            this.mAccessId = null;
        }

        public String getAccessId() {
            return this.mAccessId;
        }

        public Set<String> getSceneSet() {
            return this.mSceneSet;
        }

        public void remove(String str) {
            this.mSceneSet.remove(str);
            if (this.mSceneSet.isEmpty()) {
                this.mAccessId = null;
            }
        }

        public void setAccessId(String str) {
            this.mAccessId = str;
        }
    }

    public Session(CryptoCore cryptoCore) {
        this(cryptoCore, 60);
    }

    private void clear() {
        this.mSceneDataRepository.clearSceneData();
        this.mCryptoConfigMap.clear();
        this.mNegotiationParamMap.clear();
        this.mExceptionResponse.clear();
        this.mSessionAccessId.clear();
        synchronized (this.mFunctionLock) {
            this.mFunctionMap.clear();
        }
    }

    private Function getFunction(String str) throws SceneNotFoundException {
        NegotiationAlgorithmEnum negotiationAlgorithm = getSceneConfig(str).getNegotiationAlgorithm();
        synchronized (this.mFunctionLock) {
            try {
                switch (AnonymousClass1.$SwitchMap$com$allawn$cryptography$entity$NegotiationAlgorithmEnum[negotiationAlgorithm.ordinal()]) {
                    case 1:
                        if (!this.mFunctionMap.containsKey("rsa")) {
                            this.mFunctionMap.put("rsa", new RsaDigitalEnvelopeFunction(this.mCryptoCore, this.mSceneDataRepository, this.mCryptoConfigMap));
                        }
                        return this.mFunctionMap.get("rsa");
                    case 2:
                        if (!this.mFunctionMap.containsKey(Constant.SP_ECC)) {
                            this.mFunctionMap.put(Constant.SP_ECC, new EccDigitalEnvelopeFunction(this.mCryptoCore, this.mNegotiationParamMap, this.mSceneDataRepository, this.mCryptoConfigMap, this.mExceptionResponse, this.mSessionAccessId));
                        }
                        return this.mFunctionMap.get(Constant.SP_ECC);
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        if (!this.mFunctionMap.containsKey("noise")) {
                            this.mFunctionMap.put("noise", new NoiseNegotiationFunction(this.mCryptoCore, this.mNegotiationParamMap, this.mSceneDataRepository, this.mCryptoConfigMap, this.mExceptionResponse));
                        }
                        return this.mFunctionMap.get("noise");
                    case 8:
                        if (!this.mFunctionMap.containsKey("cpace")) {
                            this.mFunctionMap.put("cpace", new CPaceFunction(this.mCryptoCore, this.mNegotiationParamMap, this.mSceneDataRepository, this.mCryptoConfigMap));
                        }
                        return this.mFunctionMap.get("cpace");
                    case 9:
                        if (!this.mFunctionMap.containsKey("sigma")) {
                            this.mFunctionMap.put("sigma", new SigmaFunction(this.mCryptoCore, this.mNegotiationParamMap, this.mSceneDataRepository, this.mCryptoConfigMap, this.mExceptionResponse));
                        }
                        return this.mFunctionMap.get("sigma");
                    default:
                        throw new IllegalArgumentException(negotiationAlgorithm.name());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private SceneConfig getSceneConfig(String str) throws SceneNotFoundException {
        return this.mCryptoCore.getSceneConfig(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$acquire$0(AtomicInteger atomicInteger) {
        this.mIsExpired = true;
        atomicInteger.getAndDecrement();
        clear();
    }

    public void acquire(String str, Map<String, NegotiationParam> map, AtomicInteger atomicInteger) {
        Runnable runnable;
        this.mIsExpired = false;
        Handler handler = this.mExpireHandler;
        if (handler != null && (runnable = this.mExpireRunnable) != null) {
            handler.removeCallbacks(runnable);
        }
        if (this.mExpireHandler == null) {
            this.mExpireHandler = new Handler(Looper.getMainLooper());
        }
        if (this.mExpireRunnable == null) {
            this.mExpireRunnable = new l0(2, this, atomicInteger);
        }
        int i9 = this.mExpireTime;
        if (i9 != Integer.MAX_VALUE) {
            this.mExpireHandler.postDelayed(this.mExpireRunnable, ((long) i9) * 1000);
        }
        if (map != null) {
            this.mNegotiationParamMap.putAll(map);
        }
        this.mBiz = str;
    }

    public void clearDataRepository() {
        this.mSceneDataRepository.clearSceneData();
        this.mCryptoConfigMap.clear();
        this.mExceptionResponse.clear();
        this.mSessionAccessId.clear();
    }

    public String decrypt(String str, String str2) throws EncryptException {
        return new String(decryptToByteArray(str, str2), StandardCharsets.UTF_8);
    }

    public byte[] decryptToByteArray(String str, String str2) throws EncryptException {
        this.mExceptionResponse.clear();
        try {
            if (this.mIsExpired) {
                throw new SessionExpiredException();
            }
            this.mCryptoCore.waitInitCryptoResource();
            return getFunction(str2).decrypt(str, this.mCryptoCore.checkBizList(this.mBiz), str2);
        } catch (EncryptException | BizDataNotFoundException | SceneNotFoundException | SessionExpiredException e3) {
            LogUtil.e(TAG, "decrypt error. " + e3);
            throw new EncryptException(e3);
        }
    }

    public String encrypt(String str, String str2) throws EncryptException {
        return encrypt(str.getBytes(StandardCharsets.UTF_8), str2);
    }

    public String getApplicationKeyAccessId() {
        this.mCryptoCore.waitInitCryptoResource();
        if (this.mSessionAccessId.getAccessId() != null) {
            return this.mSessionAccessId.getAccessId();
        }
        ApplicationKeyPairs localBizKeyPairs = this.mCryptoCore.getBizKeyMemoryDataSource().getLocalBizKeyPairs(this.mBiz);
        if (localBizKeyPairs == null) {
            return null;
        }
        return localBizKeyPairs.getAccessId();
    }

    public int getExceptionCode() {
        return this.mExceptionResponse.getExceptionCode();
    }

    public String getHeader(String... strArr) throws EncryptException {
        return getHeader(Arrays.asList(strArr));
    }

    @Deprecated
    public String getProtectedKey(String... strArr) throws EncryptException {
        return getHeader(Arrays.asList(strArr));
    }

    public int getSecondaryExceptionCode() {
        return this.mExceptionResponse.getSecondaryExceptionCode();
    }

    public boolean isApplicationKeyChanged() {
        this.mCryptoCore.waitInitCryptoResource();
        if (this.mSessionAccessId.getAccessId() == null) {
            return false;
        }
        String accessId = this.mSessionAccessId.getAccessId();
        ApplicationKeyPairs localBizKeyPairs = this.mCryptoCore.getBizKeyMemoryDataSource().getLocalBizKeyPairs(this.mBiz);
        if (localBizKeyPairs == null || localBizKeyPairs.getAccessId() == null) {
            return true;
        }
        return !accessId.equals(localBizKeyPairs.getAccessId());
    }

    public String mac(byte[] bArr, String str) throws EncryptException {
        this.mExceptionResponse.clear();
        try {
            if (this.mIsExpired) {
                throw new SessionExpiredException();
            }
            this.mCryptoCore.waitInitCryptoResource();
            return getFunction(str).mac(bArr, this.mCryptoCore.checkBizList(this.mBiz), str);
        } catch (EncryptException | BizDataNotFoundException | SceneNotFoundException | SessionExpiredException e3) {
            LogUtil.e(TAG, "mac error. " + e3);
            throw new EncryptException(e3);
        }
    }

    public boolean release() {
        if (this.mIsExpired) {
            return false;
        }
        this.mExpireHandler.removeCallbacks(this.mExpireRunnable);
        clear();
        return true;
    }

    public Session(CryptoCore cryptoCore, int i9) {
        this.mFunctionLock = new Object();
        this.mCryptoCore = cryptoCore;
        this.mSceneDataRepository = new SessionSceneDataRepository();
        this.mCryptoConfigMap = new HashMap();
        this.mNegotiationParamMap = new HashMap();
        this.mExpireTime = i9;
        this.mFunctionMap = new HashMap();
        this.mExceptionResponse = new ExceptionResponse();
        this.mSessionAccessId = new SessionAccessId();
    }

    private String getHeader(Collection<String> collection) throws EncryptException {
        this.mExceptionResponse.clear();
        try {
            if (this.mIsExpired) {
                throw new SessionExpiredException();
            }
            this.mCryptoCore.waitInitCryptoResource();
            String strCheckBizList = this.mCryptoCore.checkBizList(this.mBiz);
            if (isApplicationKeyChanged()) {
                Iterator<String> it = this.mSessionAccessId.getSceneSet().iterator();
                while (it.hasNext()) {
                    this.mCryptoConfigMap.remove(it.next());
                }
                this.mSessionAccessId.clear();
            }
            HashMap map = new HashMap();
            try {
                for (String str : collection) {
                    CryptoConfig cryptoConfig = this.mCryptoConfigMap.get(str);
                    if (cryptoConfig == null) {
                        cryptoConfig = getFunction(str).getCryptoConfig(strCheckBizList, str);
                    }
                    map.put(str, cryptoConfig);
                }
                return CryptoConfigUtil.toJson(map);
            } catch (EncryptException | SceneNotFoundException e3) {
                if (this.mExceptionResponse.getExceptionCode() == 10000) {
                    LogUtil.d(TAG, "getHeader accessId inconsistent, try again isApplicationKeyChanged " + isApplicationKeyChanged());
                    if (isApplicationKeyChanged()) {
                        Iterator<String> it2 = this.mSessionAccessId.getSceneSet().iterator();
                        while (it2.hasNext()) {
                            this.mCryptoConfigMap.remove(it2.next());
                        }
                        this.mSessionAccessId.clear();
                    }
                    map.clear();
                    for (String str2 : collection) {
                        CryptoConfig cryptoConfig2 = this.mCryptoConfigMap.get(str2);
                        if (cryptoConfig2 == null) {
                            cryptoConfig2 = getFunction(str2).getCryptoConfig(strCheckBizList, str2);
                        }
                        map.put(str2, cryptoConfig2);
                    }
                }
                throw e3;
            }
        } catch (EncryptException | BizDataNotFoundException | SceneNotFoundException | SessionExpiredException | JSONException e10) {
            LogUtil.e(TAG, "getHeader error. " + e10);
            throw new EncryptException(e10);
        }
    }

    public String encrypt(byte[] bArr, String str) throws EncryptException {
        this.mExceptionResponse.clear();
        try {
            if (this.mIsExpired) {
                throw new SessionExpiredException();
            }
            this.mCryptoCore.waitInitCryptoResource();
            return getFunction(str).encrypt(bArr, this.mCryptoCore.checkBizList(this.mBiz), str);
        } catch (EncryptException | BizDataNotFoundException | SceneNotFoundException | SessionExpiredException e3) {
            LogUtil.e(TAG, "encrypt error. " + e3);
            throw new EncryptException(e3);
        }
    }
}
