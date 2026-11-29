package com.allawn.cryptography.opaque;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes.dex */
public class FirstRequestRecord {
    private final BigInteger mBlind;
    private final byte[] mBlindedMessage;

    public FirstRequestRecord(BigInteger bigInteger, byte[] bArr) {
        this.mBlind = bigInteger;
        this.mBlindedMessage = bArr;
    }

    public BigInteger getBlind() {
        return this.mBlind;
    }

    public byte[] getBlindedMessage() {
        return this.mBlindedMessage;
    }
}
