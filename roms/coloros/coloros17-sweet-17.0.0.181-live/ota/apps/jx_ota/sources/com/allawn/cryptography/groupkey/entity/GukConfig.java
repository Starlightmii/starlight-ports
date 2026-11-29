package com.allawn.cryptography.groupkey.entity;

import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
public class GukConfig {
    private String hash;
    private byte[] info;
    private String keyLabel;
    private int keyLen;
    private String keyVersion;
    private byte[] salt;

    public String getHash() {
        return this.hash;
    }

    public byte[] getInfo() {
        return this.info;
    }

    public String getKeyLabel() {
        return this.keyLabel;
    }

    public int getKeyLen() {
        return this.keyLen;
    }

    public String getKeyVersion() {
        return this.keyVersion;
    }

    public byte[] getSalt() {
        return this.salt;
    }

    public void setHash(String str) {
        this.hash = str;
    }

    public void setInfo(byte[] bArr) {
        this.info = bArr;
    }

    public void setKeyLabel(String str) {
        this.keyLabel = str;
    }

    public void setKeyLen(int i9) {
        this.keyLen = i9;
    }

    public void setKeyVersion(String str) {
        this.keyVersion = str;
    }

    public void setSalt(byte[] bArr) {
        this.salt = bArr;
    }

    public GukConfig() {
        this(new Builder());
    }

    private GukConfig(Builder builder) {
        this.keyLabel = builder.keyLabel;
        this.keyVersion = builder.keyVersion;
        this.info = builder.info;
        this.salt = builder.salt;
        this.keyLen = builder.keyLen;
        this.hash = builder.hash;
    }

    public static class Builder {
        private String hash;
        private byte[] info;
        private String keyLabel;
        private int keyLen;
        private String keyVersion;
        private byte[] salt;

        public Builder() {
            this.keyLabel = "SMYijOgbT1JfVMug";
            this.keyVersion = null;
            this.info = "".getBytes(StandardCharsets.UTF_8);
            this.salt = new byte[32];
            this.keyLen = 32;
            this.hash = "sha256";
        }

        public GukConfig build() {
            return new GukConfig(this);
        }

        public Builder setHash(String str) {
            if (str != null) {
                this.hash = str;
            }
            return this;
        }

        public Builder setInfo(byte[] bArr) {
            if (bArr != null) {
                this.info = bArr;
            }
            return this;
        }

        public Builder setKeyLabel(String str) {
            if (str != null) {
                this.keyLabel = str;
            }
            return this;
        }

        public Builder setKeyLen(int i9) {
            if (i9 > 0) {
                this.keyLen = i9;
            }
            return this;
        }

        public Builder setKeyVersion(String str) {
            this.keyVersion = str;
            return this;
        }

        public Builder setSalt(byte[] bArr) {
            if (bArr != null) {
                this.salt = bArr;
            }
            return this;
        }

        public Builder(GukConfig gukConfig) {
            this.keyLabel = gukConfig.getKeyLabel();
            this.keyVersion = gukConfig.getKeyVersion();
            this.info = gukConfig.getInfo();
            this.salt = gukConfig.getSalt();
            this.keyLen = gukConfig.getKeyLen();
            this.hash = gukConfig.getHash();
        }
    }
}
