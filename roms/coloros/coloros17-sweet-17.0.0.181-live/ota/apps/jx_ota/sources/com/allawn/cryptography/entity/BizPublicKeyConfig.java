package com.allawn.cryptography.entity;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class BizPublicKeyConfig {
    private String mPublicKey4Encrypt;
    private String mPublicKey4Sign;
    private long mVersion;

    public BizPublicKeyConfig(String str, String str2, long j2) {
        this.mPublicKey4Sign = str;
        this.mPublicKey4Encrypt = str2;
        this.mVersion = j2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BizPublicKeyConfig bizPublicKeyConfig = (BizPublicKeyConfig) obj;
        return this.mVersion == bizPublicKeyConfig.mVersion && Objects.equals(this.mPublicKey4Sign, bizPublicKeyConfig.mPublicKey4Sign) && Objects.equals(this.mPublicKey4Encrypt, bizPublicKeyConfig.mPublicKey4Encrypt);
    }

    public String getPublicKeyForEncrypt() {
        return this.mPublicKey4Encrypt;
    }

    public String getPublicKeyForSign() {
        return this.mPublicKey4Sign;
    }

    public long getVersion() {
        return this.mVersion;
    }

    public int hashCode() {
        return Objects.hash(this.mPublicKey4Sign, this.mPublicKey4Encrypt, Long.valueOf(this.mVersion));
    }

    public void setPublicKeyForEncrypt(String str) {
        this.mPublicKey4Encrypt = str;
    }

    public void setPublicKeyForSign(String str) {
        this.mPublicKey4Sign = str;
    }

    public void setVersion(long j2) {
        this.mVersion = j2;
    }
}
