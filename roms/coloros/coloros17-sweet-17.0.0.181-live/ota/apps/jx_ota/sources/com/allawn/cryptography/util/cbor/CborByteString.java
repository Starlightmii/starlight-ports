package com.allawn.cryptography.util.cbor;

import androidx.view.e;
import com.allawn.cryptography.util.HexStringUtils;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class CborByteString extends CborObject {
    private static final int DECIMAL = 10;
    private boolean mChunked;
    private final byte[] mValue;

    public CborByteString(byte[] bArr) {
        this(bArr, -1L);
    }

    @Override // com.allawn.cryptography.util.cbor.CborObject
    public boolean equals(Object obj) {
        if (!(obj instanceof CborByteString)) {
            return false;
        }
        CborByteString cborByteString = (CborByteString) obj;
        return this.mChunked == cborByteString.mChunked && super.equals(obj) && Arrays.equals(this.mValue, cborByteString.mValue);
    }

    public byte[] getValue() {
        return this.mValue;
    }

    @Override // com.allawn.cryptography.util.cbor.CborObject
    public int hashCode() {
        return Arrays.hashCode(this.mValue) + (Objects.hash(Integer.valueOf(super.hashCode()), Boolean.valueOf(this.mChunked)) * 31);
    }

    public boolean isChunked() {
        return this.mChunked;
    }

    public CborByteString setChunked(boolean z10) {
        this.mChunked = z10;
        return this;
    }

    public String toString() {
        if (getTag() == 2) {
            return new BigInteger(this.mValue).toString(10);
        }
        if (getTag() == 3) {
            return BigInteger.valueOf(-1L).subtract(new BigInteger(this.mValue)).toString(10);
        }
        String strD = "h'" + HexStringUtils.bytesToHexString(this.mValue) + "'";
        if (isChunked()) {
            strD = e.D("_ ", strD);
        }
        if (getTag() == -1) {
            return strD;
        }
        return getTag() + "(" + strD + ")";
    }

    public CborByteString(byte[] bArr, long j2) {
        super(2, j2);
        this.mChunked = false;
        this.mValue = bArr;
    }

    @Override // com.allawn.cryptography.util.cbor.CborObject
    public byte[] toJavaObject() {
        byte[] bArr = this.mValue;
        return Arrays.copyOf(bArr, bArr.length);
    }
}
