package org.apache.commons.compress.archivers.zip;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class ZipLong implements Cloneable, Serializable {
    private static final long serialVersionUID = 1;
    private final long value;
    public static final ZipLong CFH_SIG = new ZipLong(33639248L);
    public static final ZipLong LFH_SIG = new ZipLong(67324752L);
    public static final ZipLong DD_SIG = new ZipLong(134695760L);
    static final ZipLong ZIP64_MAGIC = new ZipLong(4294967295L);
    public static final ZipLong SINGLE_SEGMENT_SPLIT_MARKER = new ZipLong(808471376L);
    public static final ZipLong AED_SIG = new ZipLong(134630224L);

    public ZipLong(byte[] bArr) {
        this(bArr, 0);
    }

    public static byte[] getBytes(long j2) {
        byte[] bArr = new byte[4];
        putLong(j2, bArr, 0);
        return bArr;
    }

    public static long getValue(byte[] bArr) {
        return getValue(bArr, 0);
    }

    public static void putLong(long j2, byte[] bArr, int i9) {
        ng.b.b(j2, bArr, i9, 4);
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e3) {
            throw new UnsupportedOperationException(e3);
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof ZipLong) && this.value == ((ZipLong) obj).getValue();
    }

    public int getIntValue() {
        return (int) this.value;
    }

    public int hashCode() {
        return (int) this.value;
    }

    public String toString() {
        return "ZipLong value: " + this.value;
    }

    public ZipLong(byte[] bArr, int i9) {
        this.value = getValue(bArr, i9);
    }

    public static long getValue(byte[] bArr, int i9) {
        return ng.b.a(i9, bArr, 4);
    }

    public void putLong(byte[] bArr, int i9) {
        putLong(this.value, bArr, i9);
    }

    public byte[] getBytes() {
        return getBytes(this.value);
    }

    public long getValue() {
        return this.value;
    }

    public ZipLong(int i9) {
        this.value = i9;
    }

    public ZipLong(long j2) {
        this.value = j2;
    }
}
