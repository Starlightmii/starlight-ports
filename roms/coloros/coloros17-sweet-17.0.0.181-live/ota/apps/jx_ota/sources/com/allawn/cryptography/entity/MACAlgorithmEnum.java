package com.allawn.cryptography.entity;

/* JADX INFO: loaded from: classes.dex */
public enum MACAlgorithmEnum {
    HMAC_SHA256("HmacSHA256"),
    HMAC_SHA384("HmacSHA384"),
    HMAC_SHA512("HmacSHA512");

    private final String mAlgorithm;

    MACAlgorithmEnum(String str) {
        this.mAlgorithm = str;
    }

    public String getAlgorithm() {
        return this.mAlgorithm;
    }
}
