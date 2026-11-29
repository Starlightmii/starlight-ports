package org.apache.commons.io;

import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Objects;
import og.h;

/* JADX INFO: loaded from: classes2.dex */
public class ByteOrderMark implements Serializable {
    public static final char UTF_BOM = 65279;
    private static final long serialVersionUID = 1;
    private final int[] bytes;
    private final String charsetName;
    public static final ByteOrderMark UTF_8 = new ByteOrderMark(StandardCharsets.UTF_8.name(), 239, 187, 191);
    public static final ByteOrderMark UTF_16BE = new ByteOrderMark(StandardCharsets.UTF_16BE.name(), 254, 255);
    public static final ByteOrderMark UTF_16LE = new ByteOrderMark(StandardCharsets.UTF_16LE.name(), 255, 254);
    public static final ByteOrderMark UTF_32BE = new ByteOrderMark("UTF-32BE", 0, 0, 254, 255);
    public static final ByteOrderMark UTF_32LE = new ByteOrderMark("UTF-32LE", 255, 254, 0, 0);

    public ByteOrderMark(String str, int... iArr) {
        Objects.requireNonNull(str, "charsetName");
        Objects.requireNonNull(iArr, "bytes");
        if (str.isEmpty()) {
            throw new IllegalArgumentException("No charsetName specified");
        }
        if (iArr.length == 0) {
            throw new IllegalArgumentException("No bytes specified");
        }
        this.charsetName = str;
        this.bytes = (int[]) iArr.clone();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ByteOrderMark)) {
            return false;
        }
        ByteOrderMark byteOrderMark = (ByteOrderMark) obj;
        if (this.bytes.length != byteOrderMark.length()) {
            return false;
        }
        int i9 = 0;
        while (true) {
            int[] iArr = this.bytes;
            if (i9 >= iArr.length) {
                return true;
            }
            if (iArr[i9] != byteOrderMark.get(i9)) {
                return false;
            }
            i9++;
        }
    }

    public int get(int i9) {
        return this.bytes[i9];
    }

    public byte[] getBytes() {
        int length = this.bytes.length;
        byte[] bArr = h.f12065a;
        byte[] bArr2 = new byte[length];
        int i9 = 0;
        while (true) {
            int[] iArr = this.bytes;
            if (i9 >= iArr.length) {
                return bArr2;
            }
            bArr2[i9] = (byte) iArr[i9];
            i9++;
        }
    }

    public String getCharsetName() {
        return this.charsetName;
    }

    public int[] getRawBytes() {
        return this.bytes;
    }

    public int hashCode() {
        int iHashCode = getClass().hashCode();
        for (int i9 : this.bytes) {
            iHashCode += i9;
        }
        return iHashCode;
    }

    public int length() {
        return this.bytes.length;
    }

    public boolean matches(int[] iArr) {
        int length;
        int[] iArr2 = this.bytes;
        if (iArr2 == iArr) {
            return true;
        }
        if (iArr == null || iArr.length < (length = iArr2.length)) {
            return false;
        }
        for (int i9 = 0; i9 < length; i9++) {
            if (this.bytes[i9] != iArr[i9]) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append('[');
        sb2.append(this.charsetName);
        sb2.append(": ");
        for (int i9 = 0; i9 < this.bytes.length; i9++) {
            if (i9 > 0) {
                sb2.append(",");
            }
            sb2.append("0x");
            sb2.append(Integer.toHexString(this.bytes[i9] & 255).toUpperCase(Locale.ROOT));
        }
        sb2.append(']');
        return sb2.toString();
    }
}
