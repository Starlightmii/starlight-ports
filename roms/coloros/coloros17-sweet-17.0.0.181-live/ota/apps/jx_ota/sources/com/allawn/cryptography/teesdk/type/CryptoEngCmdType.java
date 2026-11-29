package com.allawn.cryptography.teesdk.type;

import com.allawn.cryptography.entity.ExceptionCode;

/* JADX INFO: loaded from: classes.dex */
public enum CryptoEngCmdType {
    CE_CMD_PKI_VERIFY(25),
    CE_CMD_GROUP_PKI_VERIFY(30),
    CE_CMD_RUN_PKI_FIRST_CMD(ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR),
    CE_CMD_RUN_PKI_HASH(10001),
    CE_CMD_RUN_PKI_HMAC(10002),
    CE_CMD_RUN_PKI_HKDF(10003),
    CE_CMD_RUN_PKI_AES(10004),
    CE_CMD_RUN_PKI_RSA(10005),
    CE_CMD_RUN_PKI_ECDH(10006),
    CE_CMD_RUN_PKI_ECIES(10007),
    CE_CMD_RUN_PKI_ECDSA(10008),
    CE_CMD_RUN_PKI_CERT_VERIFY(10009),
    CE_CMD_RUN_PKI_SIGN(10010),
    CE_CMD_RUN_PKI_ECIES_CERT_ENC(10011),
    CE_CMD_RUN_PKI_ECIES_CERT_DEC(10012),
    CE_CMD_RUN_PKI_PRESET_DATA_DEC(10013),
    CE_CMD_RUN_PKI_BASIC_ATTESTATION(10014),
    CE_CMD_RUN_PKI_COMMON_ID_ATTESTATION(10015),
    CE_CMD_RUN_PKI_PRIVACY_ID_ATTESTATION(10100),
    CE_CMD_RUN_PKI_EXPORT_CERT(10020),
    CE_CMD_RUN_PKI_MAX(10021);

    private final int mCode;

    CryptoEngCmdType(int i9) {
        this.mCode = i9;
    }

    public static CryptoEngCmdType get(int i9) {
        for (CryptoEngCmdType cryptoEngCmdType : values()) {
            if (cryptoEngCmdType.getCode() == i9) {
                return cryptoEngCmdType;
            }
        }
        return null;
    }

    public int getCode() {
        return this.mCode;
    }
}
