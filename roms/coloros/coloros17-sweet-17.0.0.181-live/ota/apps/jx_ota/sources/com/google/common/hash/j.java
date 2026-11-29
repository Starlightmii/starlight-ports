package com.google.common.hash;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f6613a = "0123456789abcdef".toCharArray();

    public static int a(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'a' && c <= 'f') {
            return c - 'W';
        }
        throw new IllegalArgumentException("Illegal hexadecimal character: " + c);
    }

    public static j fromBytes(byte[] bArr) {
        com.google.common.base.y.f("A HashCode must contain at least 1 byte.", bArr.length >= 1);
        return fromBytesNoCopy((byte[]) bArr.clone());
    }

    public static j fromBytesNoCopy(byte[] bArr) {
        return new HashCode$BytesHashCode(bArr);
    }

    public static j fromInt(int i9) {
        return new HashCode$IntHashCode(i9);
    }

    public static j fromLong(long j2) {
        return new HashCode$LongHashCode(j2);
    }

    public static j fromString(String str) {
        com.google.common.base.y.i(str.length() >= 2, "input string (%s) must have at least 2 characters", str);
        com.google.common.base.y.i(str.length() % 2 == 0, "input string (%s) must have an even number of characters", str);
        byte[] bArr = new byte[str.length() / 2];
        for (int i9 = 0; i9 < str.length(); i9 += 2) {
            bArr[i9 / 2] = (byte) ((a(str.charAt(i9)) << 4) + a(str.charAt(i9 + 1)));
        }
        return fromBytesNoCopy(bArr);
    }

    public abstract byte[] asBytes();

    public abstract int asInt();

    public abstract long asLong();

    public abstract int bits();

    public final boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return bits() == jVar.bits() && equalsSameBits(jVar);
    }

    public abstract boolean equalsSameBits(j jVar);

    public byte[] getBytesInternal() {
        return asBytes();
    }

    public final int hashCode() {
        if (bits() >= 32) {
            return asInt();
        }
        byte[] bytesInternal = getBytesInternal();
        int i9 = bytesInternal[0] & 255;
        for (int i10 = 1; i10 < bytesInternal.length; i10++) {
            i9 |= (bytesInternal[i10] & 255) << (i10 * 8);
        }
        return i9;
    }

    public final String toString() {
        byte[] bytesInternal = getBytesInternal();
        StringBuilder sb2 = new StringBuilder(bytesInternal.length * 2);
        for (byte b4 : bytesInternal) {
            char[] cArr = f6613a;
            sb2.append(cArr[(b4 >> 4) & 15]);
            sb2.append(cArr[b4 & 15]);
        }
        return sb2.toString();
    }

    public int writeBytesTo(byte[] bArr, int i9, int i10) {
        int iMin = Math.min(i10, bits() / 8);
        com.google.common.base.y.n(i9, i9 + iMin, bArr.length);
        writeBytesToImpl(bArr, i9, iMin);
        return iMin;
    }

    public abstract void writeBytesToImpl(byte[] bArr, int i9, int i10);
}
