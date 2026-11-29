package com.allawn.cryptography.cpace;

import com.allawn.cryptography.ec.HashingSuites;

/* JADX INFO: loaded from: classes.dex */
public enum SuitesEnum {
    P256XMD_SHA256_SSWU_NU(HashingSuites.P256XMD_SHA256_SSWU_NU);

    private final String value;

    SuitesEnum(String str) {
        this.value = str;
    }

    public String getValue() {
        return this.value;
    }
}
