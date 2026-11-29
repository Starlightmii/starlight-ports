package org.apache.commons.compress.archivers.zip;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class ZipShort implements Cloneable, Serializable {
    public static final ZipShort ZERO = new ZipShort(0);
    private static final long serialVersionUID = 1;
    private final int value;

    public ZipShort(byte[] bArr) {
        this(bArr, 0);
    }

    public static byte[] getBytes(int i9) {
        byte[] bArr = new byte[2];
        putShort(i9, bArr, 0);
        return bArr;
    }

    public static int getValue(byte[] bArr) {
        return getValue(bArr, 0);
    }

    public static ZipShort lengthOf(byte[] bArr) {
        return new ZipShort(org.apache.commons.lang3.e.b(bArr));
    }

    public static void putShort(int i9, byte[] bArr, int i10) {
        ng.b.b(i9, bArr, i10, 2);
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e3) {
            throw new UnsupportedOperationException(e3);
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof ZipShort) && this.value == ((ZipShort) obj).getValue();
    }

    public int hashCode() {
        return this.value;
    }

    public String toString() {
        return "ZipShort value: " + this.value;
    }

    public ZipShort(byte[] bArr, int i9) {
        this.value = getValue(bArr, i9);
    }

    public static int getValue(byte[] bArr, int i9) {
        return (int) ng.b.a(i9, bArr, 2);
    }

    public byte[] getBytes() {
        byte[] bArr = new byte[2];
        ng.b.b(this.value, bArr, 0, 2);
        return bArr;
    }

    public int getValue() {
        return this.value;
    }

    public ZipShort(int i9) {
        this.value = i9;
    }
}
