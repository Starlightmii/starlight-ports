package com.allawn.cryptography.util.cbor;

import java.io.ByteArrayOutputStream;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class CborObject {
    private final int mMajorType;
    private long mTag;

    public CborObject(int i9, long j2) {
        if (!CborTagType.isValid(j2)) {
            throw new IllegalArgumentException("the given tag value is considered invalid.");
        }
        this.mMajorType = i9;
        this.mTag = j2;
    }

    public void assertTrue(boolean z10, String str) {
        if (!z10) {
            throw new IllegalArgumentException(str);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CborObject)) {
            return false;
        }
        CborObject cborObject = (CborObject) obj;
        return this.mTag == cborObject.mTag && this.mMajorType == cborObject.mMajorType;
    }

    public int getMajorType() {
        return this.mMajorType;
    }

    public long getTag() {
        return this.mTag;
    }

    public boolean hasTag() {
        return this.mTag != -1;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mMajorType), Long.valueOf(this.mTag));
    }

    public void removeTag() {
        this.mTag = -1L;
    }

    public void setTag(long j2) {
        if (!CborTagType.isValid(j2)) {
            throw new IllegalArgumentException("the given tag value is considered invalid.");
        }
        this.mTag = j2;
    }

    public final byte[] toCborByteArray() throws CborException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        new CborEncoder(byteArrayOutputStream).encode(this);
        return byteArrayOutputStream.toByteArray();
    }

    public abstract Object toJavaObject();

    public void setTag(CborTag cborTag) {
        this.mTag = cborTag.getValue();
    }
}
