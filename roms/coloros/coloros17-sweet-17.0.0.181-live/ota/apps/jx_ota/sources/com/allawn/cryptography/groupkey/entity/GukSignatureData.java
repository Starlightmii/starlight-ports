package com.allawn.cryptography.groupkey.entity;

/* JADX INFO: loaded from: classes.dex */
public class GukSignatureData {
    private byte[] digest;
    private String hash;
    private byte[] info;
    private String keyLabel;
    private int keyLen = 0;
    private String keyVersion;
    private byte[] salt;
    private byte[] signature;

    public byte[] getDigest() {
        return this.digest;
    }

    public String getHash() {
        return this.hash;
    }

    public byte[] getInfo() {
        return this.info;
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

    public byte[] getSignature() {
        return this.signature;
    }

    public void setDigest(byte[] bArr) {
        this.digest = bArr;
    }

    public void setHash(String str) {
        this.hash = str;
    }

    public void setInfo(byte[] bArr) {
        this.info = bArr;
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

    public void setSignature(byte[] bArr) {
        this.signature = bArr;
    }
}
