package com.allawn.cryptography.util.cbor;

import java.math.BigInteger;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class CborUnsignedInteger extends CborObject {
    private static final int DECIMAL = 10;
    private final BigInteger mValue;

    public CborUnsignedInteger(long j2) {
        this(j2, -1);
    }

    @Override // com.allawn.cryptography.util.cbor.CborObject
    public boolean equals(Object obj) {
        if (obj instanceof CborUnsignedInteger) {
            return super.equals(obj) && this.mValue.equals(((CborUnsignedInteger) obj).mValue);
        }
        return false;
    }

    public BigInteger getValue() {
        return this.mValue;
    }

    @Override // com.allawn.cryptography.util.cbor.CborObject
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), this.mValue);
    }

    @Override // com.allawn.cryptography.util.cbor.CborObject
    public Object toJavaObject() {
        if (this.mValue.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0 || this.mValue.compareTo(BigInteger.valueOf(Long.MIN_VALUE)) < 0) {
            return this.mValue;
        }
        return (this.mValue.compareTo(BigInteger.valueOf(2147483647L)) > 0 || this.mValue.compareTo(BigInteger.valueOf(-2147483648L)) < 0) ? Long.valueOf(this.mValue.longValue()) : Integer.valueOf(this.mValue.intValue());
    }

    public String toString() {
        if (getTag() == -1) {
            return this.mValue.toString(10);
        }
        return getTag() + "(" + this.mValue.toString(10) + ")";
    }

    public CborUnsignedInteger(BigInteger bigInteger) {
        this(bigInteger, -1);
    }

    public CborUnsignedInteger(long j2, int i9) {
        this(BigInteger.valueOf(j2), i9);
    }

    public CborUnsignedInteger(BigInteger bigInteger, int i9) {
        super(0, i9);
        this.mValue = bigInteger;
    }
}
