package com.allawn.cryptography.entity;

/* JADX INFO: loaded from: classes.dex */
public class CipherContainer {
    private final byte[] cipher;
    private final byte[] iv;

    public CipherContainer(byte[] bArr, byte[] bArr2) {
        this.cipher = bArr;
        this.iv = bArr2;
    }

    public byte[] getCipher() {
        return this.cipher;
    }

    public byte[] getIv() {
        return this.iv;
    }
}
