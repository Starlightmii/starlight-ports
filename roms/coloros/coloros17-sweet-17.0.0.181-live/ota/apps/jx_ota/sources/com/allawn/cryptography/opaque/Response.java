package com.allawn.cryptography.opaque;

import java.math.BigInteger;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Arrays;
import javax.crypto.SecretKey;

/* JADX INFO: loaded from: classes.dex */
public class Response {
    private BigInteger mCPrivKey;
    private byte[] mCPubKey;
    private PrivateKey mClientPrivateKey;
    private PublicKey mClientPublicKey;
    private byte[] mExportKey;
    private SecretKey mExportSecretKey;
    private byte[] mRelatedData;
    private byte[] mSPubKey;
    private PublicKey mServerPublicKey;

    public void clear() {
        byte[] bArr = this.mRelatedData;
        if (bArr != null) {
            Arrays.fill(bArr, (byte) 0);
            this.mRelatedData = null;
        }
        byte[] bArr2 = this.mExportKey;
        if (bArr2 != null) {
            Arrays.fill(bArr2, (byte) 0);
            this.mExportKey = null;
        }
        byte[] bArr3 = this.mCPubKey;
        if (bArr3 != null) {
            Arrays.fill(bArr3, (byte) 0);
            this.mCPubKey = null;
        }
        byte[] bArr4 = this.mSPubKey;
        if (bArr4 != null) {
            Arrays.fill(bArr4, (byte) 0);
            this.mSPubKey = null;
        }
        this.mCPrivKey = null;
        this.mExportSecretKey = null;
        this.mClientPublicKey = null;
        this.mClientPrivateKey = null;
        this.mServerPublicKey = null;
    }

    public BigInteger getCPrivKey() {
        return this.mCPrivKey;
    }

    public byte[] getCPubKey() {
        return this.mCPubKey;
    }

    public PrivateKey getClientPrivateKey() {
        return this.mClientPrivateKey;
    }

    public PublicKey getClientPublicKey() {
        return this.mClientPublicKey;
    }

    public byte[] getExportKey() {
        return this.mExportKey;
    }

    public SecretKey getExportSecretKey() {
        return this.mExportSecretKey;
    }

    public byte[] getRelatedData() {
        return this.mRelatedData;
    }

    public byte[] getSPubKey() {
        return this.mSPubKey;
    }

    public PublicKey getServerPublicKey() {
        return this.mServerPublicKey;
    }

    public void setCPrivKey(BigInteger bigInteger) {
        this.mCPrivKey = bigInteger;
    }

    public void setCPubKey(byte[] bArr) {
        if (bArr != null) {
            this.mCPubKey = (byte[]) bArr.clone();
        }
    }

    public void setClientPrivateKey(PrivateKey privateKey) {
        this.mClientPrivateKey = privateKey;
    }

    public void setClientPublicKey(PublicKey publicKey) {
        this.mClientPublicKey = publicKey;
    }

    public void setExportKey(byte[] bArr) {
        if (bArr != null) {
            this.mExportKey = (byte[]) bArr.clone();
        }
    }

    public void setExportSecretKey(SecretKey secretKey) {
        this.mExportSecretKey = secretKey;
    }

    public void setRelatedData(byte[] bArr) {
        if (bArr != null) {
            this.mRelatedData = (byte[]) bArr.clone();
        }
    }

    public void setSPubKey(byte[] bArr) {
        if (bArr != null) {
            this.mSPubKey = (byte[]) bArr.clone();
        }
    }

    public void setServerPublicKey(PublicKey publicKey) {
        this.mServerPublicKey = publicKey;
    }
}
