package com.allawn.cryptography.teesdk.type;

/* JADX INFO: loaded from: classes.dex */
public enum PrivKeyLabelType {
    DEFAULT_DEVICE_EE_PRIV_KEY_LABEL(0),
    DEVICE_EE_PRIV_KEY_LABEL(1),
    GROUP_DEVICE_EE_PRIV_KEY_LABEL(2);

    private final int mCode;

    PrivKeyLabelType(int i9) {
        this.mCode = i9;
    }

    public int getCode() {
        return this.mCode;
    }
}
