package okio;

import defpackage.a9;
import defpackage.k3;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class ByteString implements Serializable, Comparable<ByteString> {
    public static final char[] d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final ByteString e = j(new byte[0]);
    public final byte[] a;
    public transient int b;
    public transient String c;

    public ByteString(byte[] bArr) {
        this.a = bArr;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e3 A[RETURN] */
    public static ByteString b(String str) {
        ByteString byteString;
        int i;
        char cCharAt;
        if (str == null) {
            k3.w("base64 == null");
            return null;
        }
        int length = str.length();
        while (length > 0 && ((cCharAt = str.charAt(length - 1)) == '=' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == ' ' || cCharAt == '\t')) {
            length--;
        }
        int i2 = (int) ((((long) length) * 6) / 8);
        byte[] bArr = new byte[i2];
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < length; i6++) {
            char cCharAt2 = str.charAt(i6);
            if (cCharAt2 >= 'A' && cCharAt2 <= 'Z') {
                i = cCharAt2 - 'A';
            } else if (cCharAt2 >= 'a' && cCharAt2 <= 'z') {
                i = cCharAt2 - 'G';
            } else if (cCharAt2 >= '0' && cCharAt2 <= '9') {
                i = cCharAt2 + 4;
            } else if (cCharAt2 == '+' || cCharAt2 == '-') {
                i = 62;
            } else {
                if (cCharAt2 == '/' || cCharAt2 == '_') {
                    i = 63;
                } else if (cCharAt2 != '\n' && cCharAt2 != '\r' && cCharAt2 != ' ' && cCharAt2 != '\t') {
                    bArr = null;
                    byteString = null;
                    if (bArr != null) {
                        return new ByteString(bArr);
                    }
                    return byteString;
                }
            }
            i4 = (i4 << 6) | ((byte) i);
            i3++;
            if (i3 % 4 == 0) {
                bArr[i5] = (byte) (i4 >> 16);
                int i7 = i5 + 2;
                bArr[i5 + 1] = (byte) (i4 >> 8);
                i5 += 3;
                bArr[i7] = (byte) i4;
            }
        }
        byteString = null;
        int i8 = i3 % 4;
        if (i8 == 1) {
            bArr = null;
        } else {
            if (i8 == 2) {
                bArr[i5] = (byte) ((i4 << 12) >> 16);
                i5++;
            } else if (i8 == 3) {
                int i9 = i4 << 6;
                int i10 = i5 + 1;
                bArr[i5] = (byte) (i9 >> 16);
                i5 += 2;
                bArr[i10] = (byte) (i9 >> 8);
            }
            if (i5 != i2) {
                byte[] bArr2 = new byte[i5];
                System.arraycopy(bArr, 0, bArr2, 0, i5);
                bArr = bArr2;
            }
        }
        if (bArr != null) {
            return new ByteString(bArr);
        }
        return byteString;
    }

    public static ByteString c(String str) {
        if (str.length() % 2 != 0) {
            k3.w("Unexpected hex string: ".concat(str));
            return null;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (d(str.charAt(i2 + 1)) + (d(str.charAt(i2)) << 4));
        }
        return j(bArr);
    }

    public static int d(char c) {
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

    public static ByteString f(String str) {
        if (str == null) {
            k3.w("s == null");
            return null;
        }
        ByteString byteString = new ByteString(str.getBytes(Util.a));
        byteString.c = str;
        return byteString;
    }

    public static ByteString j(byte... bArr) {
        if (bArr != null) {
            return new ByteString((byte[]) bArr.clone());
        }
        k3.w("data == null");
        return null;
    }

    public String a() {
        byte[] bArr;
        byte[] bArr2 = this.a;
        byte[] bArr3 = new byte[((bArr2.length + 2) / 3) * 4];
        int length = bArr2.length - (bArr2.length % 3);
        int i = 0;
        int i2 = 0;
        while (true) {
            bArr = Base64.a;
            if (i >= length) {
                break;
            }
            bArr3[i2] = bArr[(bArr2[i] & 255) >> 2];
            int i3 = i + 1;
            bArr3[i2 + 1] = bArr[((bArr2[i] & 3) << 4) | ((bArr2[i3] & 255) >> 4)];
            int i4 = i2 + 3;
            int i5 = (bArr2[i3] & 15) << 2;
            int i6 = i + 2;
            bArr3[i2 + 2] = bArr[i5 | ((bArr2[i6] & 255) >> 6)];
            i2 += 4;
            bArr3[i4] = bArr[bArr2[i6] & 63];
            i += 3;
        }
        int length2 = bArr2.length % 3;
        if (length2 == 1) {
            bArr3[i2] = bArr[(bArr2[length] & 255) >> 2];
            bArr3[i2 + 1] = bArr[(bArr2[length] & 3) << 4];
            bArr3[i2 + 2] = 61;
            bArr3[i2 + 3] = 61;
        } else if (length2 == 2) {
            bArr3[i2] = bArr[(bArr2[length] & 255) >> 2];
            int i7 = (bArr2[length] & 3) << 4;
            int i8 = length + 1;
            bArr3[i2 + 1] = bArr[((bArr2[i8] & 255) >> 4) | i7];
            bArr3[i2 + 2] = bArr[(bArr2[i8] & 15) << 2];
            bArr3[i2 + 3] = 61;
        }
        try {
            return new String(bArr3, "US-ASCII");
        } catch (UnsupportedEncodingException e2) {
            throw new AssertionError(e2);
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(ByteString byteString) {
        ByteString byteString2 = byteString;
        int iM = m();
        int iM2 = byteString2.m();
        int iMin = Math.min(iM, iM2);
        for (int i = 0; i < iMin; i++) {
            int iG = g(i) & 255;
            int iG2 = byteString2.g(i) & 255;
            if (iG != iG2) {
                return iG < iG2 ? -1 : 1;
            }
        }
        if (iM == iM2) {
            return 0;
        }
        return iM < iM2 ? -1 : 1;
    }

    public final ByteString e(String str) {
        try {
            return j(MessageDigest.getInstance(str).digest(this.a));
        } catch (NoSuchAlgorithmException e2) {
            throw new AssertionError(e2);
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            int iM = byteString.m();
            byte[] bArr = this.a;
            if (iM == bArr.length && byteString.k(0, 0, bArr, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public byte g(int i) {
        return this.a[i];
    }

    public String h() {
        byte[] bArr = this.a;
        char[] cArr = new char[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = d;
            cArr[i] = cArr2[(b >> 4) & 15];
            i += 2;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    public int hashCode() {
        int i = this.b;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.a);
        this.b = iHashCode;
        return iHashCode;
    }

    public byte[] i() {
        return this.a;
    }

    public boolean k(int i, int i2, byte[] bArr, int i3) {
        if (i >= 0) {
            byte[] bArr2 = this.a;
            if (i <= bArr2.length - i3 && i2 >= 0 && i2 <= bArr.length - i3) {
                Charset charset = Util.a;
                for (int i4 = 0; i4 < i3; i4++) {
                    if (bArr2[i4 + i] == bArr[i4 + i2]) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public boolean l(ByteString byteString, int i) {
        return byteString.k(0, 0, this.a, i);
    }

    public int m() {
        return this.a.length;
    }

    public ByteString n() {
        byte[] bArr = this.a;
        if (64 <= bArr.length) {
            if (64 == bArr.length) {
                return this;
            }
            byte[] bArr2 = new byte[64];
            System.arraycopy(bArr, 0, bArr2, 0, 64);
            return new ByteString(bArr2);
        }
        throw new IllegalArgumentException("endIndex > length(" + bArr.length + ")");
    }

    public ByteString o() {
        int i = 0;
        while (true) {
            byte[] bArr = this.a;
            if (i >= bArr.length) {
                return this;
            }
            byte b = bArr[i];
            if (b >= 65 && b <= 90) {
                byte[] bArr2 = (byte[]) bArr.clone();
                bArr2[i] = (byte) (b + 32);
                for (int i2 = i + 1; i2 < bArr2.length; i2++) {
                    byte b2 = bArr2[i2];
                    if (b2 >= 65 && b2 <= 90) {
                        bArr2[i2] = (byte) (b2 + 32);
                    }
                }
                return new ByteString(bArr2);
            }
            i++;
        }
    }

    public byte[] p() {
        return (byte[]) this.a.clone();
    }

    public String q() {
        String str = this.c;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.a, Util.a);
        this.c = str2;
        return str2;
    }

    public void r(Buffer buffer) {
        byte[] bArr = this.a;
        buffer.m1write(bArr, 0, bArr.length);
    }

    public String toString() {
        byte[] bArr = this.a;
        if (bArr.length == 0) {
            return "[size=0]";
        }
        String strQ = q();
        int length = strQ.length();
        int length2 = 0;
        int i = 0;
        while (true) {
            if (length2 >= length) {
                length2 = strQ.length();
                break;
            }
            if (i != 64) {
                int iCodePointAt = strQ.codePointAt(length2);
                if ((Character.isISOControl(iCodePointAt) && iCodePointAt != 10 && iCodePointAt != 13) || iCodePointAt == 65533) {
                    length2 = -1;
                    break;
                }
                i++;
                length2 += Character.charCount(iCodePointAt);
            } else {
                break;
            }
        }
        if (length2 != -1) {
            String strReplace = strQ.substring(0, length2).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
            if (length2 >= strQ.length()) {
                return a9.d("[text=", strReplace, "]");
            }
            return "[size=" + bArr.length + " text=" + strReplace + "…]";
        }
        if (bArr.length <= 64) {
            return "[hex=" + h() + "]";
        }
        return "[size=" + bArr.length + " hex=" + n().h() + "…]";
    }
}
