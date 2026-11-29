package com.allawn.cryptography.filecipher;

import javax.crypto.SecretKey;

/* JADX INFO: loaded from: classes.dex */
public class FileCipherDekResponse {
    private final String mDekEnvelope;
    private final SecretKey mSecretKey;

    public FileCipherDekResponse(String str, SecretKey secretKey) {
        this.mDekEnvelope = str;
        this.mSecretKey = secretKey;
    }

    public String getDekEnvelope() {
        return this.mDekEnvelope;
    }

    public SecretKey getSecretKey() {
        return this.mSecretKey;
    }
}
