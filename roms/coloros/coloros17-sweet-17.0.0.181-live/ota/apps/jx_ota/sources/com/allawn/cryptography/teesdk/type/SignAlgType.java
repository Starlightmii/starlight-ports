package com.allawn.cryptography.teesdk.type;

/* JADX INFO: loaded from: classes.dex */
public enum SignAlgType {
    ECDSA_SHA256(1);

    private final int mCode;

    SignAlgType(int i9) {
        this.mCode = i9;
    }

    public static SignAlgType get(int i9) {
        for (SignAlgType signAlgType : values()) {
            if (signAlgType.getCode() == i9) {
                return signAlgType;
            }
        }
        return null;
    }

    public int getCode() {
        return this.mCode;
    }
}
