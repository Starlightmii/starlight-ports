package com.allawn.cryptography.sigma;

import com.allawn.cryptography.entity.NegotiationParam;

/* JADX INFO: loaded from: classes.dex */
public class SigmaNegotiationParam implements NegotiationParam {
    private byte[] mOtherData;
    private boolean isUseRandomN = true;
    private boolean isNeedBizRandomNumber = true;

    public byte[] getOtherData() {
        return this.mOtherData;
    }

    public boolean isNeedBizRandomNumber() {
        return this.isNeedBizRandomNumber;
    }

    public boolean isUseRandomN() {
        return this.isUseRandomN;
    }

    public void setNeedBizRandomNumber(boolean z10) {
        this.isNeedBizRandomNumber = z10;
    }

    public void setOtherData(byte[] bArr) {
        this.mOtherData = bArr;
    }

    public void setUseRandomN(boolean z10) {
        this.isUseRandomN = z10;
    }
}
