package com.allawn.cryptography.entity;

/* JADX INFO: loaded from: classes.dex */
public enum SignatureAlgorithmEnum {
    ECDSA("NONEwithECDSA"),
    SHA224_WITH_ECDSA("SHA224withECDSA"),
    SHA256_WITH_ECDSA("SHA256withECDSA"),
    SHA384_WITH_ECDSA("SHA384withECDSA"),
    SHA512_WITH_ECDSA("SHA512withECDSA"),
    RSASSAPSS_WITH_SHA224("SHA224withRSA/PSS"),
    RSASSAPSS_WITH_SHA256("SHA256withRSA/PSS"),
    RSASSAPSS_WITH_SHA384("SHA384withRSA/PSS"),
    RSASSAPSS_WITH_SHA512("SHA512withRSA/PSS");

    private final String mName;

    SignatureAlgorithmEnum(String str) {
        this.mName = str;
    }

    public String getName() {
        return this.mName;
    }
}
