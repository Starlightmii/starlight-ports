package com.allawn.cryptography.noiseprotocol.entity;

import com.allawn.cryptography.entity.CryptoParameters;

/* JADX INFO: loaded from: classes.dex */
public enum NoiseCipherEnum {
    AESGCM(32, 12, CryptoParameters.AlgorithmEnum.AES_GCM_NOPADDING),
    AESCTR(32, 16, CryptoParameters.AlgorithmEnum.AES_CTR_NOPADDING);

    private final CryptoParameters.AlgorithmEnum mAlgorithm;
    private final int mIvLen;
    private final int mKeyLen;

    NoiseCipherEnum(int i9, int i10, CryptoParameters.AlgorithmEnum algorithmEnum) {
        this.mKeyLen = i9;
        this.mIvLen = i10;
        this.mAlgorithm = algorithmEnum;
    }

    public CryptoParameters.AlgorithmEnum getAlgorithm() {
        return this.mAlgorithm;
    }

    public int getIvLen() {
        return this.mIvLen;
    }

    public int getKeyLen() {
        return this.mKeyLen;
    }
}
