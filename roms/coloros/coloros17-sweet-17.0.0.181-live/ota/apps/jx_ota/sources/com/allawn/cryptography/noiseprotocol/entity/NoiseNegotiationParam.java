package com.allawn.cryptography.noiseprotocol.entity;

import com.allawn.cryptography.entity.NegotiationParam;

/* JADX INFO: loaded from: classes.dex */
public class NoiseNegotiationParam implements NegotiationParam {
    private byte[] psk = null;
    private byte[] prologue = null;

    public byte[] getPrologue() {
        return this.prologue;
    }

    public byte[] getPsk() {
        return this.psk;
    }

    public void setPrologue(byte[] bArr) {
        this.prologue = bArr;
    }

    public void setPsk(byte[] bArr) {
        this.psk = bArr;
    }
}
