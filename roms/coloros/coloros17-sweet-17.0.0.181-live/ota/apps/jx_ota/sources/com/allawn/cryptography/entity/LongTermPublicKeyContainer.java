package com.allawn.cryptography.entity;

import com.allawn.cryptography.util.DateUtil;
import java.security.PublicKey;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public class LongTermPublicKeyContainer {
    private final String mAlias;
    private String mCipherInfo = null;
    private final Date mExpireDate;
    private final PublicKey mPublicKey;

    public LongTermPublicKeyContainer(String str, PublicKey publicKey, Date date) {
        this.mAlias = str;
        this.mPublicKey = publicKey;
        this.mExpireDate = date;
    }

    public String getAlias() {
        return this.mAlias;
    }

    public String getCipherInfo() {
        return this.mCipherInfo;
    }

    public Date getExpireDate() {
        return this.mExpireDate;
    }

    public PublicKey getPublicKey() {
        return this.mPublicKey;
    }

    public boolean isExpired() {
        return this.mExpireDate != null && DateUtil.now() > this.mExpireDate.getTime();
    }

    public void setCipherInfo(String str) {
        this.mCipherInfo = str;
    }
}
