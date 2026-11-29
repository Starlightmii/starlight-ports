package com.platform.usercenter.tools.datastructure;

import androidx.view.e;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import dc.a;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class ByteString implements Serializable, Comparable<ByteString> {
    private static final long serialVersionUID = 1;
    final byte[] data;
    transient int hashCode;
    transient String utf8;
    static final char[] HEX_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final ByteString EMPTY = of(new byte[0]);

    public ByteString(byte[] bArr) {
        this.data = bArr;
    }

    public static ByteString decodeHex(String str) {
        if (str == null) {
            throw new IllegalArgumentException("hex == null");
        }
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: ".concat(str));
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = i9 * 2;
            bArr[i9] = (byte) ((decodeHexDigit(str.charAt(i10)) << 4) + decodeHexDigit(str.charAt(i10 + 1)));
        }
        return of(bArr);
    }

    private static int decodeHexDigit(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'a' && c <= 'f') {
            return c - 'W';
        }
        if (c >= 'A' && c <= 'F') {
            return c - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c);
    }

    private ByteString digest(String str) {
        try {
            return of(MessageDigest.getInstance(str).digest(this.data));
        } catch (NoSuchAlgorithmException e3) {
            throw new AssertionError(e3);
        }
    }

    public static ByteString of(byte... bArr) {
        if (bArr != null) {
            return new ByteString((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    public static ByteString read(InputStream inputStream, int i9) throws IOException {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        if (i9 < 0) {
            throw new IllegalArgumentException(e.f(i9, "byteCount < 0: "));
        }
        byte[] bArr = new byte[i9];
        int i10 = 0;
        while (i10 < i9) {
            int i11 = inputStream.read(bArr, i10, i9 - i10);
            if (i11 == -1) {
                throw new EOFException();
            }
            i10 += i11;
        }
        return new ByteString(bArr);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        ByteString byteString = read(objectInputStream, objectInputStream.readInt());
        try {
            Field declaredField = ByteString.class.getDeclaredField(ClientDataEntity.COL_DATA);
            declaredField.setAccessible(true);
            declaredField.set(this, byteString.data);
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        } catch (NoSuchFieldException unused2) {
            throw new AssertionError();
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.data.length);
        objectOutputStream.write(this.data);
    }

    public byte getByte(int i9) {
        return this.data[i9];
    }

    public int hashCode() {
        int i9 = this.hashCode;
        if (i9 != 0) {
            return i9;
        }
        int iHashCode = Arrays.hashCode(this.data);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    public String hex() {
        byte[] bArr = this.data;
        char[] cArr = new char[bArr.length * 2];
        int i9 = 0;
        for (byte b4 : bArr) {
            int i10 = i9 + 1;
            char[] cArr2 = HEX_DIGITS;
            cArr[i9] = cArr2[(b4 >> 4) & 15];
            i9 += 2;
            cArr[i10] = cArr2[b4 & 15];
        }
        return new String(cArr);
    }

    public ByteString md5() {
        return digest("MD5");
    }

    public int size() {
        return this.data.length;
    }

    public ByteString substring(int i9) {
        return substring(i9, this.data.length);
    }

    public ByteString toAsciiLowercase() {
        int i9 = 0;
        while (true) {
            byte[] bArr = this.data;
            if (i9 >= bArr.length) {
                return this;
            }
            byte b4 = bArr[i9];
            if (b4 >= 65 && b4 <= 90) {
                byte[] bArr2 = (byte[]) bArr.clone();
                bArr2[i9] = (byte) (b4 + 32);
                for (int i10 = i9 + 1; i10 < bArr2.length; i10++) {
                    byte b6 = bArr2[i10];
                    if (b6 >= 65 && b6 <= 90) {
                        bArr2[i10] = (byte) (b6 + 32);
                    }
                }
                return new ByteString(bArr2);
            }
            i9++;
        }
    }

    public ByteString toAsciiUppercase() {
        int i9 = 0;
        while (true) {
            byte[] bArr = this.data;
            if (i9 >= bArr.length) {
                return this;
            }
            byte b4 = bArr[i9];
            if (b4 >= 97 && b4 <= 122) {
                byte[] bArr2 = (byte[]) bArr.clone();
                bArr2[i9] = (byte) (b4 - 32);
                for (int i10 = i9 + 1; i10 < bArr2.length; i10++) {
                    byte b6 = bArr2[i10];
                    if (b6 >= 97 && b6 <= 122) {
                        bArr2[i10] = (byte) (b6 - 32);
                    }
                }
                return new ByteString(bArr2);
            }
            i9++;
        }
    }

    public byte[] toByteArray() {
        return (byte[]) this.data.clone();
    }

    public String toString() {
        byte[] bArr = this.data;
        if (bArr.length == 0) {
            return "ByteString[size=0]";
        }
        if (bArr.length <= 16) {
            return "ByteString[size=" + bArr.length + " data=" + hex() + "]";
        }
        return "ByteString[size=" + bArr.length + " md5=" + md5().hex() + "]";
    }

    @Override // java.lang.Comparable
    public int compareTo(ByteString byteString) {
        int size = size();
        int size2 = byteString.size();
        int iMin = Math.min(size, size2);
        for (int i9 = 0; i9 < iMin; i9++) {
            int i10 = getByte(i9) & 255;
            int i11 = byteString.getByte(i9) & 255;
            if (i10 != i11) {
                return i10 < i11 ? -1 : 1;
            }
        }
        if (size == size2) {
            return 0;
        }
        return size < size2 ? -1 : 1;
    }

    public ByteString substring(int i9, int i10) {
        if (i9 < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        byte[] bArr = this.data;
        if (i10 > bArr.length) {
            throw new IllegalArgumentException(a.h(new StringBuilder("endIndex > length("), this.data.length, ")"));
        }
        int i11 = i10 - i9;
        if (i11 < 0) {
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        if (i9 == 0 && i10 == bArr.length) {
            return this;
        }
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i9, bArr2, 0, i11);
        return new ByteString(bArr2);
    }
}
