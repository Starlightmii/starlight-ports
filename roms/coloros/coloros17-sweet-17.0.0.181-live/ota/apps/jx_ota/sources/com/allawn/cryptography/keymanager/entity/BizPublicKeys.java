package com.allawn.cryptography.keymanager.entity;

import java.security.PublicKey;

/* JADX INFO: loaded from: classes.dex */
public class BizPublicKeys {
    private final PublicKey mPublic4Enc;
    private final PublicKey mPublic4Sign;
    private final long mVersion;

    public BizPublicKeys(PublicKey publicKey, PublicKey publicKey2, long j2) {
        this.mPublic4Sign = publicKey;
        this.mPublic4Enc = publicKey2;
        this.mVersion = j2;
    }

    public PublicKey getPublic4Enc() {
        return this.mPublic4Enc;
    }

    public PublicKey getPublic4Sign() {
        return this.mPublic4Sign;
    }

    public long getVersion() {
        return this.mVersion;
    }
}
