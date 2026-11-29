package com.allawn.cryptography.keymanager.entity;

import com.allawn.cryptography.keymanager.KeyRegisterManager;
import com.allawn.cryptography.util.Base64Utils;
import java.security.PublicKey;

/* JADX INFO: loaded from: classes.dex */
public class KeyRegisterParameters {
    private final boolean isNeedAntiReplay;
    private final String mAccountAuthMsg;
    private final String mApplicationCustomizeData;
    private final String mApplicationId;
    private final String mBiz;
    private final CustomSimpleAuthCallback mCustomSimpleAuthCallback;
    private final String mDeviceId;
    private final int mExpireDays;
    private final String mHostname;
    private final PublicKey mPeerPublicKey4Encrypt;
    private final long mPeerPublicKeyVersion;
    private final String mPublicKey4Encrypt;
    private final String mPublicKey4Sign;
    private final String mPublicKeyAlgorithm;
    private final int mUniProofTargetFormat;

    public static class Builder {
        private String mDeviceId = null;
        private String mApplicationId = null;
        private String mAccountAuthMsg = null;
        private String mApplicationCustomizeData = null;
        private String mBiz = null;
        private String mHostname = null;
        private CustomSimpleAuthCallback mCustomSimpleAuthCallback = null;
        private String mPublicKey4Sign = null;
        private String mPublicKey4Encrypt = null;
        private int mExpireDays = KeyRegisterManager.DEFAULT_VALID_DAYS;
        private PublicKey mPeerPublicKey4Encrypt = null;
        private long mPeerPublicKeyVersion = 0;
        private boolean isNeedAntiReplay = true;
        private int mUniProofTargetFormat = 2;
        private String mPublicKeyAlgorithm = null;

        public KeyRegisterParameters build() {
            return new KeyRegisterParameters(this);
        }

        public Builder setAccountAuthMsg(String str) {
            this.mAccountAuthMsg = str;
            return this;
        }

        public Builder setApplicationCustomizeData(String str) {
            this.mApplicationCustomizeData = str;
            return this;
        }

        public Builder setApplicationId(String str) {
            this.mApplicationId = str;
            return this;
        }

        public Builder setBiz(String str) {
            this.mBiz = str;
            return this;
        }

        public Builder setCustomSimpleAuthCallback(CustomSimpleAuthCallback customSimpleAuthCallback) {
            this.mCustomSimpleAuthCallback = customSimpleAuthCallback;
            return this;
        }

        public Builder setDeviceId(String str) {
            this.mDeviceId = str;
            return this;
        }

        public Builder setExpireDays(int i9) {
            this.mExpireDays = i9;
            return this;
        }

        public Builder setHostname(String str) {
            this.mHostname = str;
            return this;
        }

        public Builder setNeedAntiReplay(boolean z10) {
            this.isNeedAntiReplay = z10;
            return this;
        }

        public Builder setPeerPublicKey(PublicKey publicKey, long j2) {
            this.mPeerPublicKey4Encrypt = publicKey;
            this.mPeerPublicKeyVersion = j2;
            return this;
        }

        public Builder setPublicKeyAlgorithm(String str) {
            this.mPublicKeyAlgorithm = str;
            return this;
        }

        public Builder setPublicKeyForEncrypt(String str) {
            this.mPublicKey4Encrypt = str;
            return this;
        }

        public Builder setPublicKeyForSign(String str) {
            this.mPublicKey4Sign = str;
            return this;
        }

        public Builder setUniProofTargetFormat(int i9) {
            this.mUniProofTargetFormat = i9;
            return this;
        }

        public Builder setPublicKeyForEncrypt(PublicKey publicKey) {
            if (publicKey != null) {
                this.mPublicKey4Encrypt = Base64Utils.encodeToString(publicKey.getEncoded());
            }
            return this;
        }

        public Builder setPublicKeyForSign(PublicKey publicKey) {
            if (publicKey != null) {
                this.mPublicKey4Sign = Base64Utils.encodeToString(publicKey.getEncoded());
            }
            return this;
        }
    }

    public String getAccountAuthMsg() {
        return this.mAccountAuthMsg;
    }

    public String getApplicationCustomizeData() {
        return this.mApplicationCustomizeData;
    }

    public String getApplicationId() {
        return this.mApplicationId;
    }

    public String getBiz() {
        return this.mBiz;
    }

    public CustomSimpleAuthCallback getCustomSimpleAuthCallback() {
        return this.mCustomSimpleAuthCallback;
    }

    public String getDevice() {
        return this.mDeviceId;
    }

    public int getExpireDays() {
        return this.mExpireDays;
    }

    public String getHostname() {
        return this.mHostname;
    }

    public PublicKey getPeerPublicKey4Encrypt() {
        return this.mPeerPublicKey4Encrypt;
    }

    public long getPeerPublicKeyVersion() {
        return this.mPeerPublicKeyVersion;
    }

    public String getPublicKey4Encrypt() {
        return this.mPublicKey4Encrypt;
    }

    public String getPublicKey4Sign() {
        return this.mPublicKey4Sign;
    }

    public String getPublicKeyAlgorithm() {
        return this.mPublicKeyAlgorithm;
    }

    public int getUniProofTargetFormat() {
        return this.mUniProofTargetFormat;
    }

    public boolean isNeedAntiReplay() {
        return this.isNeedAntiReplay;
    }

    private KeyRegisterParameters(Builder builder) {
        this.mDeviceId = builder.mDeviceId;
        this.mApplicationId = builder.mApplicationId;
        this.mAccountAuthMsg = builder.mAccountAuthMsg;
        this.mApplicationCustomizeData = builder.mApplicationCustomizeData;
        this.mBiz = builder.mBiz;
        this.mHostname = builder.mHostname;
        this.mCustomSimpleAuthCallback = builder.mCustomSimpleAuthCallback;
        this.mPublicKey4Sign = builder.mPublicKey4Sign;
        this.mPublicKey4Encrypt = builder.mPublicKey4Encrypt;
        this.mExpireDays = builder.mExpireDays;
        this.mPeerPublicKey4Encrypt = builder.mPeerPublicKey4Encrypt;
        this.mPeerPublicKeyVersion = builder.mPeerPublicKeyVersion;
        this.isNeedAntiReplay = builder.isNeedAntiReplay;
        this.mUniProofTargetFormat = builder.mUniProofTargetFormat;
        this.mPublicKeyAlgorithm = builder.mPublicKeyAlgorithm;
    }
}
