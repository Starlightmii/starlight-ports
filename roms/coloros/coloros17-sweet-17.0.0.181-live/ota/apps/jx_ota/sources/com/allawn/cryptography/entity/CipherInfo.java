package com.allawn.cryptography.entity;

/* JADX INFO: loaded from: classes.dex */
public class CipherInfo {
    private final byte[] aad;
    private final byte[] authTag;
    private final byte[] cipherText;
    private final byte[] iv;

    public CipherInfo(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        this.iv = bArr;
        this.cipherText = bArr2;
        this.authTag = bArr3;
        this.aad = bArr4;
    }

    public byte[] getAad() {
        return this.aad;
    }

    public byte[] getAuthTag() {
        return this.authTag;
    }

    public byte[] getCipherText() {
        return this.cipherText;
    }

    public byte[] getIv() {
        return this.iv;
    }
}
