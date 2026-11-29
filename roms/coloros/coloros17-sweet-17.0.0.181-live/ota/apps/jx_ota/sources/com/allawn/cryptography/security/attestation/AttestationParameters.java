package com.allawn.cryptography.security.attestation;

import com.allawn.cryptography.algorithm.HashUtil;
import com.allawn.cryptography.util.HexStringUtils;
import com.allawn.cryptography.util.LogUtil;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;

/* JADX INFO: loaded from: classes.dex */
public class AttestationParameters {
    private static final String TAG = "AttestationParameters";
    private final String mApplicationCustomizeDataDgst;
    private final AttestationProperties.ApplicationKeyAlgorithmEnum mApplicationKeyAlgorithm;
    private final String mApplicationKeyAlias;
    private final PublicKey mApplicationPublicKey;
    private final String mApplicationPublicKeyStr;
    private final String mDeviceId;
    private final int mExpireDays;
    private final boolean mIdAttestationIncluded;
    private final boolean mIncludedAttestationIdImei;
    private final boolean mIncludedAttestationIdSerial;
    private final boolean mIncludedOSVersion;
    private final String mNonce;
    private final String mRotateDeviceId;
    private final int mSigningKeyAlias;
    private final long mTimestamp;
    private final boolean mUseRandomPublicKey;

    public static class Builder {
        private long mTimestamp = -1;
        private String mNonce = null;
        private String mDeviceId = null;
        private String mRotateDeviceId = null;
        private int mExpireDays = 0;
        private String mApplicationKeyAlias = null;
        private PublicKey mApplicationPublicKey = null;
        private String mApplicationPublicKeyStr = null;
        private AttestationProperties.ApplicationKeyAlgorithmEnum mApplicationKeyAlgorithm = null;
        private String mApplicationCustomizeDataDgst = null;
        private int mSigningKeyAlias = 2;
        private boolean mIdAttestationIncluded = false;
        private boolean mIncludedAttestationIdSerial = false;
        private boolean mIncludedAttestationIdImei = false;
        private boolean mIncludedOSVersion = false;
        private boolean mUseRandomPublicKey = false;

        public AttestationParameters build() {
            return new AttestationParameters(this);
        }

        public Builder setApplicationCustomizeData(String str) {
            if (str != null) {
                try {
                    this.mApplicationCustomizeDataDgst = HexStringUtils.bytesToHexString(HashUtil.sha256(str.getBytes(StandardCharsets.UTF_8)));
                } catch (NoSuchAlgorithmException e3) {
                    LogUtil.e(AttestationParameters.TAG, "setApplicationCustomizeData error. " + e3);
                }
            }
            return this;
        }

        public Builder setApplicationCustomizeDataDgst(String str) {
            this.mApplicationCustomizeDataDgst = str;
            return this;
        }

        public Builder setApplicationKeyAlgorithm(AttestationProperties.ApplicationKeyAlgorithmEnum applicationKeyAlgorithmEnum) {
            this.mApplicationKeyAlgorithm = applicationKeyAlgorithmEnum;
            return this;
        }

        public Builder setApplicationKeyAlias(String str) {
            this.mApplicationKeyAlias = str;
            return this;
        }

        public Builder setApplicationPublicKey(PublicKey publicKey) {
            this.mApplicationPublicKey = publicKey;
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

        public Builder setIdAttestationIncluded(boolean z10) {
            this.mIdAttestationIncluded = z10;
            return this;
        }

        public Builder setNonce(String str) {
            this.mNonce = str;
            return this;
        }

        public Builder setRotateDeviceId(String str) {
            this.mRotateDeviceId = str;
            return this;
        }

        public Builder setSigningKeyAlias(int i9) {
            this.mSigningKeyAlias = i9;
            return this;
        }

        public Builder setTimestamp(long j2) {
            this.mTimestamp = j2;
            return this;
        }

        public Builder setUseRandomPublicKey(boolean z10) {
            this.mUseRandomPublicKey = z10;
            return this;
        }

        public Builder withAttestationIdImei(boolean z10) {
            this.mIncludedAttestationIdImei = z10;
            return this;
        }

        public Builder withAttestationIdSerial(boolean z10) {
            this.mIncludedAttestationIdSerial = z10;
            return this;
        }

        public Builder withOSVersion(boolean z10) {
            this.mIncludedOSVersion = z10;
            return this;
        }

        public Builder setApplicationPublicKey(String str) {
            this.mApplicationPublicKeyStr = str;
            return this;
        }
    }

    public String getApplicationCustomizeDataDgst() {
        return this.mApplicationCustomizeDataDgst;
    }

    public AttestationProperties.ApplicationKeyAlgorithmEnum getApplicationKeyAlgorithm() {
        return this.mApplicationKeyAlgorithm;
    }

    public String getApplicationKeyAlias() {
        return this.mApplicationKeyAlias;
    }

    public PublicKey getApplicationPublicKey() {
        return this.mApplicationPublicKey;
    }

    public String getApplicationPublicKeyStr() {
        return this.mApplicationPublicKeyStr;
    }

    public String getDevice() {
        return this.mDeviceId;
    }

    public int getExpireDays() {
        return this.mExpireDays;
    }

    public String getNonce() {
        return this.mNonce;
    }

    public String getRotateDevice() {
        return this.mRotateDeviceId;
    }

    public int getSigningKeyAlias() {
        return this.mSigningKeyAlias;
    }

    public long getTimestamp() {
        return this.mTimestamp;
    }

    public boolean isIdAttestationIncluded() {
        return this.mIdAttestationIncluded;
    }

    public boolean isIncludedAttestationIdImei() {
        return this.mIncludedAttestationIdImei;
    }

    public boolean isIncludedAttestationIdSerial() {
        return this.mIncludedAttestationIdSerial;
    }

    public boolean isIncludedOSVersion() {
        return this.mIncludedOSVersion;
    }

    public boolean isUseRandomPublicKey() {
        return this.mUseRandomPublicKey;
    }

    private AttestationParameters(Builder builder) {
        this.mTimestamp = builder.mTimestamp;
        this.mNonce = builder.mNonce;
        this.mDeviceId = builder.mDeviceId;
        this.mRotateDeviceId = builder.mRotateDeviceId;
        this.mExpireDays = builder.mExpireDays;
        this.mApplicationKeyAlias = builder.mApplicationKeyAlias;
        this.mApplicationKeyAlgorithm = builder.mApplicationKeyAlgorithm;
        this.mApplicationPublicKey = builder.mApplicationPublicKey;
        this.mApplicationPublicKeyStr = builder.mApplicationPublicKeyStr;
        this.mApplicationCustomizeDataDgst = builder.mApplicationCustomizeDataDgst;
        this.mSigningKeyAlias = builder.mSigningKeyAlias;
        this.mIdAttestationIncluded = builder.mIdAttestationIncluded;
        this.mIncludedAttestationIdSerial = builder.mIncludedAttestationIdSerial;
        this.mIncludedAttestationIdImei = builder.mIncludedAttestationIdImei;
        this.mIncludedOSVersion = builder.mIncludedOSVersion;
        this.mUseRandomPublicKey = builder.mUseRandomPublicKey;
    }
}
