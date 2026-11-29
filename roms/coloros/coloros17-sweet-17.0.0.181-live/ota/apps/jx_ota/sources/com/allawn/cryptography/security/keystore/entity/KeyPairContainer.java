package com.allawn.cryptography.security.keystore.entity;

import com.allawn.cryptography.util.DateUtil;
import java.security.KeyPair;

/* JADX INFO: loaded from: classes.dex */
public class KeyPairContainer {
    private final String mAlias;
    private String mCipherInfo = null;
    private final long mExpireTime;
    private final KeyPair mKeyPair;

    public KeyPairContainer(String str, KeyPair keyPair, long j2) {
        this.mAlias = str;
        this.mKeyPair = keyPair;
        this.mExpireTime = j2;
    }

    public String getAlias() {
        return this.mAlias;
    }

    public String getCipherInfo() {
        return this.mCipherInfo;
    }

    public KeyPair getKeyPair() {
        return this.mKeyPair;
    }

    public boolean isExpired() {
        return this.mExpireTime != -1 && DateUtil.now() > this.mExpireTime;
    }

    public void setCipherInfo(String str) {
        this.mCipherInfo = str;
    }
}
