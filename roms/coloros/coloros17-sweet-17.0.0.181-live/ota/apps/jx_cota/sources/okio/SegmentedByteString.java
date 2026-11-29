package okio;

import ka.i;
import sa.m;

/* JADX INFO: renamed from: okio.-SegmentedByteString, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class SegmentedByteString {
    private static final Buffer.UnsafeCursor DEFAULT__new_UnsafeCursor = new Buffer.UnsafeCursor();
    private static final int DEFAULT__ByteString_size = -1234567890;

    public static final int and(byte b10, int i7) {
        return b10 & i7;
    }

    public static final boolean arrayRangeEquals(byte[] bArr, int i7, byte[] bArr2, int i10, int i11) {
        i.e(bArr, "a");
        i.e(bArr2, "b");
        for (int i12 = 0; i12 < i11; i12++) {
            if (bArr[i12 + i7] != bArr2[i12 + i10]) {
                return false;
            }
        }
        return true;
    }

    public static final void checkOffsetAndCount(long j, long j3, long j4) {
        if ((j3 | j4) < 0 || j3 > j || j - j3 < j4) {
            throw new ArrayIndexOutOfBoundsException("size=" + j + " offset=" + j3 + " byteCount=" + j4);
        }
    }

    public static final int getDEFAULT__ByteString_size() {
        return DEFAULT__ByteString_size;
    }

    public static final Buffer.UnsafeCursor getDEFAULT__new_UnsafeCursor() {
        return DEFAULT__new_UnsafeCursor;
    }

    public static /* synthetic */ void getDEFAULT__new_UnsafeCursor$annotations() {
    }

    public static final int leftRotate(int i7, int i10) {
        return (i7 >>> (32 - i10)) | (i7 << i10);
    }

    public static final long minOf(long j, int i7) {
        return Math.min(j, i7);
    }

    public static final Buffer.UnsafeCursor resolveDefaultParameter(Buffer.UnsafeCursor unsafeCursor) {
        i.e(unsafeCursor, "unsafeCursor");
        return unsafeCursor == DEFAULT__new_UnsafeCursor ? new Buffer.UnsafeCursor() : unsafeCursor;
    }

    public static final int reverseBytes(int i7) {
        return ((i7 & 255) << 24) | (((-16777216) & i7) >>> 24) | ((16711680 & i7) >>> 8) | ((65280 & i7) << 8);
    }

    public static final long rightRotate(long j, int i7) {
        return (j << (64 - i7)) | (j >>> i7);
    }

    public static final int shl(byte b10, int i7) {
        return b10 << i7;
    }

    public static final int shr(byte b10, int i7) {
        return b10 >> i7;
    }

    public static final String toHexString(byte b10) {
        return new String(new char[]{okio.internal.ByteString.getHEX_DIGIT_CHARS()[(b10 >> 4) & 15], okio.internal.ByteString.getHEX_DIGIT_CHARS()[b10 & 15]});
    }

    public static final byte xor(byte b10, byte b11) {
        return (byte) (b10 ^ b11);
    }

    public static final long and(byte b10, long j) {
        return ((long) b10) & j;
    }

    public static final long minOf(int i7, long j) {
        return Math.min(i7, j);
    }

    public static final int resolveDefaultParameter(ByteString byteString, int i7) {
        i.e(byteString, "<this>");
        return i7 == DEFAULT__ByteString_size ? byteString.size() : i7;
    }

    public static final long reverseBytes(long j) {
        return ((j & 255) << 56) | (((-72057594037927936L) & j) >>> 56) | ((71776119061217280L & j) >>> 40) | ((280375465082880L & j) >>> 24) | ((1095216660480L & j) >>> 8) | ((4278190080L & j) << 8) | ((16711680 & j) << 24) | ((65280 & j) << 40);
    }

    public static final long and(int i7, long j) {
        return ((long) i7) & j;
    }

    public static final int resolveDefaultParameter(byte[] bArr, int i7) {
        i.e(bArr, "<this>");
        return i7 == DEFAULT__ByteString_size ? bArr.length : i7;
    }

    public static final short reverseBytes(short s9) {
        return (short) (((s9 & 255) << 8) | ((65280 & s9) >>> 8));
    }

    public static final String toHexString(int i7) {
        int i10 = 0;
        if (i7 == 0) {
            return "0";
        }
        char[] cArr = {okio.internal.ByteString.getHEX_DIGIT_CHARS()[(i7 >> 28) & 15], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(i7 >> 24) & 15], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(i7 >> 20) & 15], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(i7 >> 16) & 15], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(i7 >> 12) & 15], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(i7 >> 8) & 15], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(i7 >> 4) & 15], okio.internal.ByteString.getHEX_DIGIT_CHARS()[i7 & 15]};
        while (i10 < 8 && cArr[i10] == '0') {
            i10++;
        }
        return m.B(cArr, i10, 8);
    }

    public static final String toHexString(long j) {
        if (j == 0) {
            return "0";
        }
        char[] cArr = {okio.internal.ByteString.getHEX_DIGIT_CHARS()[(int) ((j >> 60) & 15)], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(int) ((j >> 56) & 15)], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(int) ((j >> 52) & 15)], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(int) ((j >> 48) & 15)], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(int) ((j >> 44) & 15)], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(int) ((j >> 40) & 15)], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(int) ((j >> 36) & 15)], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(int) ((j >> 32) & 15)], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(int) ((j >> 28) & 15)], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(int) ((j >> 24) & 15)], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(int) ((j >> 20) & 15)], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(int) ((j >> 16) & 15)], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(int) ((j >> 12) & 15)], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(int) ((j >> 8) & 15)], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(int) ((j >> 4) & 15)], okio.internal.ByteString.getHEX_DIGIT_CHARS()[(int) (j & 15)]};
        int i7 = 0;
        while (i7 < 16 && cArr[i7] == '0') {
            i7++;
        }
        return m.B(cArr, i7, 16);
    }
}
