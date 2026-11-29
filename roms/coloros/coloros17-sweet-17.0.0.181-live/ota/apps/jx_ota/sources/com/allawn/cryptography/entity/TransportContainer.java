package com.allawn.cryptography.entity;

/* JADX INFO: loaded from: classes.dex */
public class TransportContainer {
    private final CipherInfo cipherInfo;
    private final byte[] info;
    private final int keyLen;
    private final byte[] salt;
    private final byte[] tmpPublicKey;

    public TransportContainer(byte[] bArr, byte[] bArr2, byte[] bArr3, int i9, CipherInfo cipherInfo) {
        this.tmpPublicKey = bArr;
        this.salt = bArr2;
        this.info = bArr3;
        this.keyLen = i9;
        this.cipherInfo = cipherInfo;
    }

    public CipherInfo getCipherInfo() {
        return this.cipherInfo;
    }

    public byte[] getInfo() {
        return this.info;
    }

    public int getKeyLen() {
        return this.keyLen;
    }

    public byte[] getSalt() {
        return this.salt;
    }

    public byte[] getTmpPublicKey() {
        return this.tmpPublicKey;
    }
}
