package com.allawn.cryptography.security.keystore.entity;

/* JADX INFO: loaded from: classes.dex */
public class EcKeyGenParameterSpec {
    private final long mExpireTimeInMillis;
    private final String mKeystoreAlias;
    private final int mPurposes;
    private final String mStdName;

    public static class Builder {
        private long mExpireTimeInMillis;
        private final String mKeystoreAlias;
        private final int mPurposes;
        private String mStdName;

        public Builder(String str, int i9) {
            if (str == null) {
                throw new NullPointerException("keystoreAlias == null");
            }
            if (str.isEmpty()) {
                throw new IllegalArgumentException("keystoreAlias must not be empty");
            }
            this.mKeystoreAlias = str;
            this.mPurposes = i9;
            this.mStdName = "secp256r1";
            this.mExpireTimeInMillis = -1L;
        }

        public EcKeyGenParameterSpec build() {
            return new EcKeyGenParameterSpec(this);
        }

        public Builder setExpireTimeInMillis(long j2) {
            this.mExpireTimeInMillis = j2;
            return this;
        }

        public Builder setStdName(String str) {
            this.mStdName = str;
            return this;
        }
    }

    public long getExpireTimeInMillis() {
        return this.mExpireTimeInMillis;
    }

    public String getKeystoreAlias() {
        return this.mKeystoreAlias;
    }

    public int getPurposes() {
        return this.mPurposes;
    }

    public String getStdName() {
        return this.mStdName;
    }

    private EcKeyGenParameterSpec(Builder builder) {
        this.mKeystoreAlias = builder.mKeystoreAlias;
        this.mPurposes = builder.mPurposes;
        this.mStdName = builder.mStdName;
        this.mExpireTimeInMillis = builder.mExpireTimeInMillis;
    }
}
