package com.google.common.primitives;

import com.google.common.base.y;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes.dex */
public final class UnsignedInteger extends Number implements Comparable<UnsignedInteger> {
    private final int value;
    public static final UnsignedInteger ZERO = fromIntBits(0);
    public static final UnsignedInteger ONE = fromIntBits(1);
    public static final UnsignedInteger MAX_VALUE = fromIntBits(-1);

    public UnsignedInteger(int i9) {
        this.value = i9;
    }

    public static UnsignedInteger fromIntBits(int i9) {
        return new UnsignedInteger(i9);
    }

    public static UnsignedInteger valueOf(long j2) {
        y.h((4294967295L & j2) == j2, "value (%s) is outside the range for an unsigned integer value", j2);
        return fromIntBits((int) j2);
    }

    public BigInteger bigIntegerValue() {
        return BigInteger.valueOf(longValue());
    }

    public UnsignedInteger dividedBy(UnsignedInteger unsignedInteger) {
        int i9 = this.value;
        unsignedInteger.getClass();
        return fromIntBits((int) ((((long) i9) & 4294967295L) / (((long) unsignedInteger.value) & 4294967295L)));
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return longValue();
    }

    public boolean equals(Object obj) {
        return (obj instanceof UnsignedInteger) && this.value == ((UnsignedInteger) obj).value;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return longValue();
    }

    public int hashCode() {
        return this.value;
    }

    @Override // java.lang.Number
    public int intValue() {
        return this.value;
    }

    @Override // java.lang.Number
    public long longValue() {
        return ((long) this.value) & 4294967295L;
    }

    public UnsignedInteger minus(UnsignedInteger unsignedInteger) {
        int i9 = this.value;
        unsignedInteger.getClass();
        return fromIntBits(i9 - unsignedInteger.value);
    }

    public UnsignedInteger mod(UnsignedInteger unsignedInteger) {
        int i9 = this.value;
        unsignedInteger.getClass();
        return fromIntBits((int) ((((long) i9) & 4294967295L) % (((long) unsignedInteger.value) & 4294967295L)));
    }

    public UnsignedInteger plus(UnsignedInteger unsignedInteger) {
        int i9 = this.value;
        unsignedInteger.getClass();
        return fromIntBits(i9 + unsignedInteger.value);
    }

    public UnsignedInteger times(UnsignedInteger unsignedInteger) {
        int i9 = this.value;
        unsignedInteger.getClass();
        return fromIntBits(i9 * unsignedInteger.value);
    }

    public String toString() {
        return toString(10);
    }

    @Override // java.lang.Comparable
    public int compareTo(UnsignedInteger unsignedInteger) {
        unsignedInteger.getClass();
        return Integer.compare(this.value ^ Integer.MIN_VALUE, unsignedInteger.value ^ Integer.MIN_VALUE);
    }

    public String toString(int i9) {
        return Long.toString(((long) this.value) & 4294967295L, i9);
    }

    public static UnsignedInteger valueOf(String str) {
        return valueOf(str, 10);
    }

    public static UnsignedInteger valueOf(String str, int i9) {
        str.getClass();
        long j2 = Long.parseLong(str, i9);
        if ((4294967295L & j2) == j2) {
            return fromIntBits((int) j2);
        }
        throw new NumberFormatException("Input " + str + " in base " + i9 + " is not in the range of an unsigned integer");
    }

    public static UnsignedInteger valueOf(BigInteger bigInteger) {
        bigInteger.getClass();
        y.i(bigInteger.signum() >= 0 && bigInteger.bitLength() <= 32, "value (%s) is outside the range for an unsigned integer value", bigInteger);
        return fromIntBits(bigInteger.intValue());
    }
}
