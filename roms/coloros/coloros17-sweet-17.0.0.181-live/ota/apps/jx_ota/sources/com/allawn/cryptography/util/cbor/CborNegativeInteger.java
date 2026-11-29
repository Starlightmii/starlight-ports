package com.allawn.cryptography.util.cbor;

import java.math.BigInteger;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class CborNegativeInteger extends CborObject {
    private static final int DECIMAL = 10;
    private final BigInteger mValue;

    public CborNegativeInteger(long j2) {
        this(j2, -1L);
    }

    @Override // com.allawn.cryptography.util.cbor.CborObject
    public boolean equals(Object obj) {
        if (obj instanceof CborNegativeInteger) {
            return super.equals(obj) && this.mValue.equals(((CborNegativeInteger) obj).mValue);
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

    public String toString() {
        if (getTag() == -1) {
            return this.mValue.toString(10);
        }
        return getTag() + "(" + this.mValue.toString(10) + ")";
    }

    public CborNegativeInteger(BigInteger bigInteger) {
        this(bigInteger, -1L);
    }

    @Override // com.allawn.cryptography.util.cbor.CborObject
    public Number toJavaObject() {
        if (this.mValue.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0 || this.mValue.compareTo(BigInteger.valueOf(Long.MIN_VALUE)) < 0) {
            return this.mValue;
        }
        return (this.mValue.compareTo(BigInteger.valueOf(2147483647L)) > 0 || this.mValue.compareTo(BigInteger.valueOf(-2147483648L)) < 0) ? Long.valueOf(this.mValue.longValue()) : Integer.valueOf(this.mValue.intValue());
    }

    public CborNegativeInteger(long j2, long j3) {
        this(BigInteger.valueOf(j2), -1L);
    }

    public CborNegativeInteger(BigInteger bigInteger, long j2) {
        super(1, j2);
        this.mValue = bigInteger;
        assertTrue(bigInteger.signum() < 0, "value " + bigInteger + " is not < 0");
    }
}
