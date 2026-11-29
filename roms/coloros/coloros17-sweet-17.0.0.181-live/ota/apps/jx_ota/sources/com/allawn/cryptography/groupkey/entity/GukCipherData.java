package com.allawn.cryptography.groupkey.entity;

/* JADX INFO: loaded from: classes.dex */
public class GukCipherData {
    private byte[] cipher;
    private String hash;
    private byte[] info;
    private byte[] iv;
    private String keyLabel;
    private int keyLen = 0;
    private String keyVersion;
    private byte[] salt;

    public byte[] getCipher() {
        return this.cipher;
    }

    public String getHash() {
        return this.hash;
    }

    public byte[] getInfo() {
        return this.info;
    }

    public byte[] getIv() {
        return this.iv;
    }

    public String getKeyLabel() {
        return this.keyLabel;
    }

    public int getKeyLen() {
        return this.keyLen;
    }

    public String getKeyVersion() {
        return this.keyVersion;
    }

    public byte[] getSalt() {
        return this.salt;
    }

    public void setCipher(byte[] bArr) {
        this.cipher = bArr;
    }

    public void setHash(String str) {
        this.hash = str;
    }

    public void setInfo(byte[] bArr) {
        this.info = bArr;
    }

    public void setIv(byte[] bArr) {
        this.iv = bArr;
    }

    public void setKeyLabel(String str) {
        this.keyLabel = str;
    }

    public void setKeyLen(int i9) {
        this.keyLen = i9;
    }

    public void setKeyVersion(String str) {
        this.keyVersion = str;
    }

    public void setSalt(byte[] bArr) {
        this.salt = bArr;
    }
}
