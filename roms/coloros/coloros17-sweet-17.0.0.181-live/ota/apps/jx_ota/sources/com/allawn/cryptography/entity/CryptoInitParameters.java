package com.allawn.cryptography.entity;

import android.content.Context;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class CryptoInitParameters {
    private final Map<String, String> mAccountAuthMsgMap;
    private final Map<String, String> mBizHostnameMap;
    private final Map<String, BizPublicKeyConfig> mBizPublicKeyMap;
    private final CertUpgradeCycleEnum mCertUpgradeCycle;
    private final Context mContext;
    private final String mDeviceId;
    private final boolean mIsInitWithoutInternetConnection;
    private final Map<String, Boolean> mKeyRegisterMap;
    private final Set<String> mNoCertificateDownload;
    private final List<SceneConfig> mSceneConfigList;
    private final int mSessionExpireTime;
    private final String[] mUseHardcodedPublicKeyList;

    public static class Builder {
        private final Context mContext;
        private String mDeviceId = null;
        private Map<String, String> mBizHostnameMap = null;
        private Map<String, BizPublicKeyConfig> mBizPublicKeyMap = null;
        private List<SceneConfig> mSceneConfigList = null;
        private CertUpgradeCycleEnum mCertUpgradeCycle = CertUpgradeCycleEnum.TWO_WEEKS;
        private Map<String, Boolean> mKeyRegisterMap = null;
        private String[] mUseHardcodedPublicKeyList = null;
        private boolean mIsInitWithoutInternetConnection = false;
        private Map<String, String> mAccountAuthMsgMap = null;
        private Set<String> mNoCertificateDownload = null;
        private int mSessionExpireTime = 60;

        public Builder(Context context) {
            this.mContext = context;
        }

        public Builder addAccountLoginState(String str, String str2) {
            if (this.mAccountAuthMsgMap == null) {
                this.mAccountAuthMsgMap = new HashMap();
            }
            this.mAccountAuthMsgMap.put(str, str2);
            return this;
        }

        public CryptoInitParameters build() {
            return new CryptoInitParameters(this);
        }

        public Builder enablePublicKeyRegister(String... strArr) {
            if (this.mKeyRegisterMap == null) {
                this.mKeyRegisterMap = new HashMap();
            }
            for (String str : strArr) {
                this.mKeyRegisterMap.put(str, Boolean.FALSE);
            }
            return this;
        }

        public Builder setBizHostnameMap(Map<String, String> map) {
            this.mBizHostnameMap = map;
            return this;
        }

        public Builder setBizPublicKeyMap(Map<String, BizPublicKeyConfig> map) {
            this.mBizPublicKeyMap = map;
            return this;
        }

        public Builder setCertificateUpgradeCycle(CertUpgradeCycleEnum certUpgradeCycleEnum) {
            this.mCertUpgradeCycle = certUpgradeCycleEnum;
            return this;
        }

        public Builder setDeviceId(String str) {
            this.mDeviceId = str;
            return this;
        }

        public Builder setInitWithoutInternetConnection(boolean z10) {
            this.mIsInitWithoutInternetConnection = z10;
            return this;
        }

        public Builder setSceneConfigList(List<SceneConfig> list) {
            this.mSceneConfigList = list;
            return this;
        }

        public Builder setSessionExpireTime(int i9) {
            this.mSessionExpireTime = i9;
            return this;
        }

        public Builder turnOffCertificateDownload(String str) {
            if (this.mNoCertificateDownload == null) {
                this.mNoCertificateDownload = new HashSet();
            }
            this.mNoCertificateDownload.add(str);
            return this;
        }

        public Builder turnOnPublicKeyRegister(String str, boolean z10) {
            if (this.mKeyRegisterMap == null) {
                this.mKeyRegisterMap = new HashMap();
            }
            this.mKeyRegisterMap.put(str, Boolean.valueOf(z10));
            return this;
        }

        public Builder useHardcodedPublicKey(String... strArr) {
            this.mUseHardcodedPublicKeyList = strArr;
            return this;
        }
    }

    public Map<String, String> getAccountAuthMsgMap() {
        return this.mAccountAuthMsgMap;
    }

    public Map<String, String> getBizHostnameMap() {
        return this.mBizHostnameMap;
    }

    public Map<String, BizPublicKeyConfig> getBizPublicKeyMap() {
        return this.mBizPublicKeyMap;
    }

    public CertUpgradeCycleEnum getCertUpgradeCycle() {
        return this.mCertUpgradeCycle;
    }

    public Context getContext() {
        return this.mContext;
    }

    public String getDevice() {
        return this.mDeviceId;
    }

    public Map<String, Boolean> getKeyRegisterMap() {
        return this.mKeyRegisterMap;
    }

    public Set<String> getNoCertificateDownload() {
        return this.mNoCertificateDownload;
    }

    public List<SceneConfig> getSceneConfigList() {
        return this.mSceneConfigList;
    }

    public int getSessionExpireTime() {
        return this.mSessionExpireTime;
    }

    public String[] getUseHardcodedPublicKeyList() {
        return this.mUseHardcodedPublicKeyList;
    }

    public boolean isInitWithoutInternetConnection() {
        return this.mIsInitWithoutInternetConnection;
    }

    private CryptoInitParameters(Builder builder) {
        this.mContext = builder.mContext;
        this.mDeviceId = builder.mDeviceId;
        this.mBizHostnameMap = builder.mBizHostnameMap;
        this.mSceneConfigList = builder.mSceneConfigList;
        this.mCertUpgradeCycle = builder.mCertUpgradeCycle;
        this.mKeyRegisterMap = builder.mKeyRegisterMap;
        this.mUseHardcodedPublicKeyList = builder.mUseHardcodedPublicKeyList;
        this.mBizPublicKeyMap = builder.mBizPublicKeyMap;
        this.mIsInitWithoutInternetConnection = builder.mIsInitWithoutInternetConnection;
        this.mAccountAuthMsgMap = builder.mAccountAuthMsgMap;
        this.mSessionExpireTime = builder.mSessionExpireTime;
        this.mNoCertificateDownload = builder.mNoCertificateDownload;
    }
}
