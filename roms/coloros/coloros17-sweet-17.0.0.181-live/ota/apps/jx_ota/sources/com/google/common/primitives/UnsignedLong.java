package com.google.common.primitives;

import com.google.common.base.y;
import java.math.BigInteger;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes.dex */
public final class UnsignedLong extends Number implements Comparable<UnsignedLong> {
    private final long value;
    public static final UnsignedLong ZERO = new UnsignedLong(0);
    public static final UnsignedLong ONE = new UnsignedLong(1);
    public static final UnsignedLong MAX_VALUE = new UnsignedLong(-1);

    public UnsignedLong(long j2) {
        this.value = j2;
    }

    public static UnsignedLong fromLongBits(long j2) {
        return new UnsignedLong(j2);
    }

    public static UnsignedLong valueOf(long j2) {
        y.h(j2 >= 0, "value (%s) is outside the range for an unsigned long value", j2);
        return fromLongBits(j2);
    }

    public BigInteger bigIntegerValue() {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(this.value & Long.MAX_VALUE);
        return this.value < 0 ? bigIntegerValueOf.setBit(63) : bigIntegerValueOf;
    }

    public UnsignedLong dividedBy(UnsignedLong unsignedLong) {
        long j2 = this.value;
        unsignedLong.getClass();
        return fromLongBits(w.j(j2, unsignedLong.value));
    }

    @Override // java.lang.Number
    public double doubleValue() {
        long j2 = this.value;
        if (j2 >= 0) {
            return j2;
        }
        return ((j2 & 1) | (j2 >>> 1)) * 2.0d;
    }

    public boolean equals(Object obj) {
        return (obj instanceof UnsignedLong) && this.value == ((UnsignedLong) obj).value;
    }

    @Override // java.lang.Number
    public float floatValue() {
        long j2 = this.value;
        if (j2 >= 0) {
            return j2;
        }
        return ((j2 & 1) | (j2 >>> 1)) * 2.0f;
    }

    public int hashCode() {
        return Long.hashCode(this.value);
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) this.value;
    }

    @Override // java.lang.Number
    public long longValue() {
        return this.value;
    }

    public UnsignedLong minus(UnsignedLong unsignedLong) {
        long j2 = this.value;
        unsignedLong.getClass();
        return fromLongBits(j2 - unsignedLong.value);
    }

    public UnsignedLong mod(UnsignedLong unsignedLong) {
        long j2 = this.value;
        unsignedLong.getClass();
        return fromLongBits(w.F(j2, unsignedLong.value));
    }

    public UnsignedLong plus(UnsignedLong unsignedLong) {
        long j2 = this.value;
        unsignedLong.getClass();
        return fromLongBits(j2 + unsignedLong.value);
    }

    public UnsignedLong times(UnsignedLong unsignedLong) {
        long j2 = this.value;
        unsignedLong.getClass();
        return fromLongBits(j2 * unsignedLong.value);
    }

    public String toString() {
        return w.H(10, this.value);
    }

    @Override // java.lang.Comparable
    public int compareTo(UnsignedLong unsignedLong) {
        unsignedLong.getClass();
        return w.e(this.value, unsignedLong.value);
    }

    public static UnsignedLong valueOf(String str) {
        return valueOf(str, 10);
    }

    public String toString(int i9) {
        return w.H(i9, this.value);
    }

    public static UnsignedLong valueOf(String str, int i9) {
        str.getClass();
        if (str.length() == 0) {
            throw new NumberFormatException("empty string");
        }
        if (i9 >= 2 && i9 <= 36) {
            int i10 = k.c[i9] - 1;
            long j2 = 0;
            for (int i11 = 0; i11 < str.length(); i11++) {
                int iDigit = Character.digit(str.charAt(i11), i9);
                if (iDigit == -1) {
                    throw new NumberFormatException(str);
                }
                if (i11 > i10) {
                    if (j2 >= 0) {
                        long j3 = k.f6684a[i9];
                        if (j2 >= j3 && (j2 > j3 || iDigit > k.f6685b[i9])) {
                        }
                    }
                    throw new NumberFormatException("Too large for unsigned long: ".concat(str));
                }
                j2 = (j2 * ((long) i9)) + ((long) iDigit);
            }
            return fromLongBits(j2);
        }
        throw new NumberFormatException(androidx.view.e.f(i9, "illegal radix: "));
    }

    public static UnsignedLong valueOf(BigInteger bigInteger) {
        bigInteger.getClass();
        y.i(bigInteger.signum() >= 0 && bigInteger.bitLength() <= 64, "value (%s) is outside the range for an unsigned long value", bigInteger);
        return fromLongBits(bigInteger.longValue());
    }
}
