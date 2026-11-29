package com.allawn.cryptography.cpace;

import com.allawn.cryptography.entity.NegotiationParam;

/* JADX INFO: loaded from: classes.dex */
public class CPaceNegotiationParam implements NegotiationParam {
    private String CI;

    /* JADX INFO: renamed from: ad, reason: collision with root package name */
    private byte[] f3048ad;
    private byte[] sid;

    public byte[] getAd() {
        return this.f3048ad;
    }

    public String getCI() {
        return this.CI;
    }

    public byte[] getSid() {
        return this.sid;
    }

    public void setAd(byte[] bArr) {
        this.f3048ad = bArr;
    }

    public void setCI(String str) {
        this.CI = str;
    }

    public void setSid(byte[] bArr) {
        this.sid = bArr;
    }
}
