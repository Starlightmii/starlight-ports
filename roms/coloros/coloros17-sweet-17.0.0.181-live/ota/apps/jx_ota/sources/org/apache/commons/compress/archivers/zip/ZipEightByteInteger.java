package org.apache.commons.compress.archivers.zip;

import java.io.Serializable;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes2.dex */
public final class ZipEightByteInteger implements Serializable {
    static final int BYTES = 8;
    public static final ZipEightByteInteger ZERO = new ZipEightByteInteger(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final BigInteger f12281a = BigInteger.ONE.shiftLeft(63);
    private static final long serialVersionUID = 1;
    private final long value;

    public ZipEightByteInteger(BigInteger bigInteger) {
        this.value = bigInteger.longValue();
    }

    public static byte[] getBytes(BigInteger bigInteger) {
        return getBytes(bigInteger.longValue());
    }

    public static long getLongValue(byte[] bArr) {
        return getLongValue(bArr, 0);
    }

    public static BigInteger getValue(byte[] bArr) {
        return getValue(bArr, 0);
    }

    public static BigInteger toUnsignedBigInteger(long j2) {
        return j2 >= 0 ? BigInteger.valueOf(j2) : BigInteger.valueOf(j2 & Long.MAX_VALUE).add(f12281a);
    }

    public boolean equals(Object obj) {
        return (obj instanceof ZipEightByteInteger) && this.value == ((ZipEightByteInteger) obj).value;
    }

    public int hashCode() {
        return Long.hashCode(this.value);
    }

    public String toString() {
        return Long.toUnsignedString(this.value);
    }

    public static byte[] getBytes(long j2) {
        return ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j2).array();
    }

    public static long getLongValue(byte[] bArr, int i9) {
        return ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).getLong(i9);
    }

    public static BigInteger getValue(byte[] bArr, int i9) {
        return toUnsignedBigInteger(getLongValue(bArr, i9));
    }

    public ZipEightByteInteger(byte[] bArr) {
        this(bArr, 0);
    }

    public byte[] getBytes() {
        return getBytes(this.value);
    }

    public long getLongValue() {
        return this.value;
    }

    public BigInteger getValue() {
        return toUnsignedBigInteger(this.value);
    }

    public ZipEightByteInteger(byte[] bArr, int i9) {
        this.value = getLongValue(bArr, i9);
    }

    public ZipEightByteInteger(long j2) {
        this.value = j2;
    }
}
