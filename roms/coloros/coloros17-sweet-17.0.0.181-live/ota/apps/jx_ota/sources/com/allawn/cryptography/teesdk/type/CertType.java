package com.allawn.cryptography.teesdk.type;

/* JADX INFO: loaded from: classes.dex */
public enum CertType {
    ROOT_CA_CERT_LABEL(1),
    DEVICE_CA_CERT_LABEL(2),
    SERVICE_CA_CERT_LABEL(3),
    DEVICE_EE_CERT_LABEL(4),
    ALL_CA_CERT_LABEL(5),
    GROUP_DEVICE_EE_CERT_LABEL(6);

    private final int mCode;

    CertType(int i9) {
        this.mCode = i9;
    }

    public static CertType get(int i9) {
        for (CertType certType : values()) {
            if (certType.getCode() == i9) {
                return certType;
            }
        }
        return null;
    }

    public int getCode() {
        return this.mCode;
    }
}
