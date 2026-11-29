package com.allawn.cryptography.teesdk.type;

/* JADX INFO: loaded from: classes.dex */
public enum OperationMode {
    ENCRYPT_MODE(0),
    DECRYPT_MODE(1),
    SIGN_MODE(2),
    VERIFY_MODE(3);

    private final int mCode;

    OperationMode(int i9) {
        this.mCode = i9;
    }

    public static OperationMode get(int i9) {
        for (OperationMode operationMode : values()) {
            if (operationMode.getCode() == i9) {
                return operationMode;
            }
        }
        return null;
    }

    public int getCode() {
        return this.mCode;
    }
}
