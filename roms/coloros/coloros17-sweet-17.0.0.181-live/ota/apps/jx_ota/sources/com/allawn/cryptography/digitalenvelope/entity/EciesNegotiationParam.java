package com.allawn.cryptography.digitalenvelope.entity;

import com.allawn.cryptography.entity.NegotiationParam;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
public class EciesNegotiationParam implements NegotiationParam {
    private byte[] info;
    private boolean useSalt;

    public EciesNegotiationParam() {
        this.useSalt = false;
        this.info = null;
    }

    public byte[] getInfo() {
        return this.info;
    }

    public boolean getUseSalt() {
        return this.useSalt;
    }

    public void setInfo(String str) {
        this.info = str.getBytes(StandardCharsets.UTF_8);
    }

    public void setUseSalt(boolean z10) {
        this.useSalt = z10;
    }

    public void setInfo(byte[] bArr) {
        this.info = bArr;
    }

    public EciesNegotiationParam(boolean z10, byte[] bArr) {
        this.useSalt = z10;
        this.info = bArr;
    }
}
