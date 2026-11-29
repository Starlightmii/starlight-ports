package com.allawn.cryptography.teesdk.type;

import com.heytap.msp.okipc.Constants;

/* JADX INFO: loaded from: classes.dex */
public enum CeMemType {
    PKI_CAL_TYPE_T(Constants.STATUS_EMPTY_RESPONSE),
    PKI_CERT_TYPE_T(601),
    PKI_RSP_TYPE_T(602),
    PKI_ROOT_CA_CERT_TYPE_T(603),
    PKI_DEVICE_CA_CERT_TYPE_T(604),
    PKI_SERVICE_CA_CERT_TYPE_T(605),
    PKI_DEVICE_EE_CERT_TYPE_T(606),
    PKI_GROUP_DEVICE_EE_CERT_TYPE_T(607);

    private final int mCode;

    CeMemType(int i9) {
        this.mCode = i9;
    }

    public static CeMemType get(int i9) {
        for (CeMemType ceMemType : values()) {
            if (ceMemType.getCode() == i9) {
                return ceMemType;
            }
        }
        return null;
    }

    public int getCode() {
        return this.mCode;
    }
}
