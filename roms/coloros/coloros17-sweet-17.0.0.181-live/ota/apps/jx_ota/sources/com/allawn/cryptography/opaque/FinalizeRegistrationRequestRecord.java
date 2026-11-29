package com.allawn.cryptography.opaque;

/* JADX INFO: loaded from: classes.dex */
public class FinalizeRegistrationRequestRecord {
    private final byte[] mCPubCompress;
    private final byte[] mEnvelopeAuthTag;
    private final byte[] mEnvelopeNonce;
    private final byte[] mMaskingKey;

    public FinalizeRegistrationRequestRecord(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        this.mCPubCompress = bArr;
        this.mMaskingKey = bArr2;
        this.mEnvelopeNonce = bArr3;
        this.mEnvelopeAuthTag = bArr4;
    }

    public byte[] getCPubCompress() {
        return this.mCPubCompress;
    }

    public byte[] getEnvelopeAuthTag() {
        return this.mEnvelopeAuthTag;
    }

    public byte[] getEnvelopeNonce() {
        return this.mEnvelopeNonce;
    }

    public byte[] getMaskingKey() {
        return this.mMaskingKey;
    }
}
