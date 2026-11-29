package com.allawn.cryptography.sigma;

import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: classes.dex */
public class SigmaParameters {
    private static final String DEFAULT_ALGORITHM = "secp256r1";
    private static final int DEFAULT_KDF_KEY_LENGTH = 32;
    private final boolean isUseRandomN;
    private final String mEncKdfInfo;
    private final String mID;
    private final int mKeyLength;
    private final String mKsKdfInfo;
    private final X509Certificate mLocalCertificate;
    private final PrivateKey mLocalPrivateKey;
    private final PublicKey mLocalPublicKey;
    private final LocalPublicKeyFormatEnum mLocalPublicKeyFormat;
    private final String mMacKdfInfo;
    private final String mMsg4KdfAck;
    private final byte[] mOtherData;
    private final String mPeerPublicKeyAlgorithm;
    private final Sigma.PeerPublicKeyChecker mPeerPublicKeyChecker;

    public static class Builder {
        private X509Certificate mLocalCertificate = null;
        private String mID = null;
        private PublicKey mLocalPublicKey = null;
        private PrivateKey mLocalPrivateKey = null;
        private byte[] mOtherData = null;
        private String mPeerPublicKeyAlgorithm = SigmaParameters.DEFAULT_ALGORITHM;
        private LocalPublicKeyFormatEnum mLocalPublicKeyFormat = LocalPublicKeyFormatEnum.PUB_FORMAT_KEY;
        private boolean isUseRandomN = true;
        private int mKeyLength = 32;
        private Sigma.PeerPublicKeyChecker mPeerPublicKeyChecker = null;
        private String mEncKdfInfo = null;
        private String mMacKdfInfo = null;
        private String mKsKdfInfo = null;
        private String mMsg4KdfAck = null;

        public SigmaParameters build() {
            return new SigmaParameters(this);
        }

        public Builder setEncKdfInfo(String str) {
            if (str != null) {
                this.mEncKdfInfo = str;
            }
            return this;
        }

        public Builder setId(String str) {
            this.mID = str;
            return this;
        }

        public Builder setKeyLength(int i9) {
            this.mKeyLength = i9;
            return this;
        }

        public Builder setKsKdfInfo(String str) {
            this.mKsKdfInfo = str;
            return this;
        }

        public Builder setLocalCertificate(X509Certificate x509Certificate) {
            this.mLocalCertificate = x509Certificate;
            return this;
        }

        public Builder setLocalPrivateKey(PrivateKey privateKey) {
            this.mLocalPrivateKey = privateKey;
            return this;
        }

        public Builder setLocalPublicKey(PublicKey publicKey) {
            this.mLocalPublicKey = publicKey;
            return this;
        }

        public Builder setLocalPublicKeyFormat(LocalPublicKeyFormatEnum localPublicKeyFormatEnum) {
            this.mLocalPublicKeyFormat = localPublicKeyFormatEnum;
            return this;
        }

        public Builder setMacKdfInfo(String str) {
            this.mMacKdfInfo = str;
            return this;
        }

        public Builder setMsg4Ack(String str) {
            this.mMsg4KdfAck = str;
            return this;
        }

        public Builder setOtherData(byte[] bArr) {
            this.mOtherData = bArr;
            return this;
        }

        public Builder setPeerPublicKeyAlgorithm(String str) {
            this.mPeerPublicKeyAlgorithm = str;
            return this;
        }

        public Builder setPeerPublicKeyChecker(Sigma.PeerPublicKeyChecker peerPublicKeyChecker) {
            this.mPeerPublicKeyChecker = peerPublicKeyChecker;
            return this;
        }

        public Builder setUseRandomN(boolean z10) {
            this.isUseRandomN = z10;
            return this;
        }
    }

    public String getEncKdfInfo() {
        return this.mEncKdfInfo;
    }

    public String getID() {
        return this.mID;
    }

    public int getKeyLength() {
        return this.mKeyLength;
    }

    public String getKsKdfInfo() {
        return this.mKsKdfInfo;
    }

    public X509Certificate getLocalCertificate() {
        return this.mLocalCertificate;
    }

    public PrivateKey getLocalPrivateKey() {
        return this.mLocalPrivateKey;
    }

    public PublicKey getLocalPublicKey() {
        return this.mLocalPublicKey;
    }

    public LocalPublicKeyFormatEnum getLocalPublicKeyFormat() {
        return this.mLocalPublicKeyFormat;
    }

    public String getMacKdfInfo() {
        return this.mMacKdfInfo;
    }

    public String getMsg4KdfAck() {
        return this.mMsg4KdfAck;
    }

    public byte[] getOtherData() {
        return this.mOtherData;
    }

    public String getPeerPublicKeyAlgorithm() {
        return this.mPeerPublicKeyAlgorithm;
    }

    public Sigma.PeerPublicKeyChecker getPeerPublicKeyChecker() {
        return this.mPeerPublicKeyChecker;
    }

    public boolean isUseRandomN() {
        return this.isUseRandomN;
    }

    private SigmaParameters(Builder builder) {
        this.mLocalCertificate = builder.mLocalCertificate;
        this.mID = builder.mID;
        this.mLocalPublicKey = builder.mLocalPublicKey;
        this.mLocalPrivateKey = builder.mLocalPrivateKey;
        this.mOtherData = builder.mOtherData;
        this.mPeerPublicKeyAlgorithm = builder.mPeerPublicKeyAlgorithm;
        this.mLocalPublicKeyFormat = builder.mLocalPublicKeyFormat;
        this.isUseRandomN = builder.isUseRandomN;
        this.mKeyLength = builder.mKeyLength;
        this.mPeerPublicKeyChecker = builder.mPeerPublicKeyChecker;
        this.mEncKdfInfo = builder.mEncKdfInfo;
        this.mMacKdfInfo = builder.mMacKdfInfo;
        this.mKsKdfInfo = builder.mKsKdfInfo;
        this.mMsg4KdfAck = builder.mMsg4KdfAck;
    }
}
