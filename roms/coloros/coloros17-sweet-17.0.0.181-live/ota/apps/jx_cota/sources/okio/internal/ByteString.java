package okio.internal;

import java.util.Arrays;
import ka.i;
import okio.Base64;
import okio.Buffer;
import okio.SegmentedByteString;
import okio._JvmPlatformKt;
import org.apache.commons.compress.harmony.unpack200.bytecode.ConstantPoolEntry;
import org.apache.commons.lang3.StringUtils;
import sa.m;
import x9.j;

/* JADX INFO: renamed from: okio.internal.-ByteString, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class ByteString {
    private static final char[] HEX_DIGIT_CHARS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: Access modifiers changed from: private */
    public static final int codePointIndexToCharIndex(byte[] bArr, int i7) {
        byte b10;
        int i10;
        int length = bArr.length;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 < length) {
            byte b11 = bArr[i11];
            if (b11 >= 0) {
                int i14 = i13 + 1;
                if (i13 == i7) {
                    break;
                }
                if ((b11 != 10 && b11 != 13 && ((b11 >= 0 && b11 < 32) || (127 <= b11 && b11 < 160))) || b11 == 65533) {
                    return -1;
                }
                i12 += b11 < 65536 ? 1 : 2;
                i11++;
                while (true) {
                    i13 = i14;
                    if (i11 >= length || (b10 = bArr[i11]) < 0) {
                        break;
                    }
                    i11++;
                    i14 = i13 + 1;
                    if (i13 == i7) {
                        return i12;
                    }
                    if ((b10 != 10 && b10 != 13 && ((b10 >= 0 && b10 < 32) || (127 <= b10 && b10 < 160))) || b10 == 65533) {
                        return -1;
                    }
                    i12 += b10 < 65536 ? 1 : 2;
                }
            } else if ((b11 >> 5) == -2) {
                int i15 = i11 + 1;
                if (length <= i15) {
                    if (i13 == i7) {
                        break;
                    }
                    return -1;
                }
                byte b12 = bArr[i15];
                if ((b12 & 192) != 128) {
                    if (i13 == i7) {
                        break;
                    }
                    return -1;
                }
                int i16 = (b11 << 6) ^ (b12 ^ 3968);
                if (i16 < 128) {
                    if (i13 == i7) {
                        break;
                    }
                    return -1;
                }
                int i17 = i13 + 1;
                if (i13 == i7) {
                    break;
                }
                if ((i16 != 10 && i16 != 13 && ((i16 >= 0 && i16 < 32) || (127 <= i16 && i16 < 160))) || i16 == 65533) {
                    return -1;
                }
                i12 += i16 < 65536 ? 1 : 2;
                i11 += 2;
                i13 = i17;
            } else if ((b11 >> 4) == -2) {
                int i18 = i11 + 2;
                if (length <= i18) {
                    if (i13 == i7) {
                        break;
                    }
                    return -1;
                }
                byte b13 = bArr[i11 + 1];
                if ((b13 & 192) != 128) {
                    if (i13 == i7) {
                        break;
                    }
                    return -1;
                }
                byte b14 = bArr[i18];
                if ((b14 & 192) != 128) {
                    if (i13 == i7) {
                        break;
                    }
                    return -1;
                }
                int i19 = (b11 << ConstantPoolEntry.CP_NameAndType) ^ ((b14 ^ (-123008)) ^ (b13 << 6));
                if (i19 < 2048) {
                    if (i13 == i7) {
                        break;
                    }
                    return -1;
                }
                if (55296 <= i19 && i19 < 57344) {
                    if (i13 == i7) {
                        break;
                    }
                    return -1;
                }
                i10 = i13 + 1;
                if (i13 == i7) {
                    break;
                }
                if ((i19 != 10 && i19 != 13 && ((i19 >= 0 && i19 < 32) || (127 <= i19 && i19 < 160))) || i19 == 65533) {
                    return -1;
                }
                i12 += i19 < 65536 ? 1 : 2;
                i11 += 3;
                i13 = i10;
            } else {
                if ((b11 >> 3) != -2) {
                    if (i13 == i7) {
                        break;
                    }
                    return -1;
                }
                int i20 = i11 + 3;
                if (length <= i20) {
                    if (i13 == i7) {
                        break;
                    }
                    return -1;
                }
                byte b15 = bArr[i11 + 1];
                if ((b15 & 192) != 128) {
                    if (i13 == i7) {
                        break;
                    }
                    return -1;
                }
                byte b16 = bArr[i11 + 2];
                if ((b16 & 192) != 128) {
                    if (i13 == i7) {
                        break;
                    }
                    return -1;
                }
                byte b17 = bArr[i20];
                if ((b17 & 192) != 128) {
                    if (i13 == i7) {
                        break;
                    }
                    return -1;
                }
                int i21 = (b11 << 18) ^ (((b17 ^ 3678080) ^ (b16 << 6)) ^ (b15 << ConstantPoolEntry.CP_NameAndType));
                if (i21 > 1114111) {
                    if (i13 == i7) {
                        break;
                    }
                    return -1;
                }
                if (55296 <= i21 && i21 < 57344) {
                    if (i13 == i7) {
                        break;
                    }
                    return -1;
                }
                if (i21 < 65536) {
                    if (i13 == i7) {
                        break;
                    }
                    return -1;
                }
                i10 = i13 + 1;
                if (i13 == i7) {
                    break;
                }
                if ((i21 != 10 && i21 != 13 && ((i21 >= 0 && i21 < 32) || (127 <= i21 && i21 < 160))) || i21 == 65533) {
                    return -1;
                }
                i12 += i21 < 65536 ? 1 : 2;
                i11 += 4;
                i13 = i10;
            }
        }
        return i12;
    }

    public static final String commonBase64(okio.ByteString byteString) {
        i.e(byteString, "<this>");
        return Base64.encodeBase64$default(byteString.getData$okio(), null, 1, null);
    }

    public static final String commonBase64Url(okio.ByteString byteString) {
        i.e(byteString, "<this>");
        return Base64.encodeBase64(byteString.getData$okio(), Base64.getBASE64_URL_SAFE());
    }

    public static final int commonCompareTo(okio.ByteString byteString, okio.ByteString byteString2) {
        i.e(byteString, "<this>");
        i.e(byteString2, "other");
        int size = byteString.size();
        int size2 = byteString2.size();
        int iMin = Math.min(size, size2);
        for (int i7 = 0; i7 < iMin; i7++) {
            int i10 = byteString.getByte(i7) & 255;
            int i11 = byteString2.getByte(i7) & 255;
            if (i10 != i11) {
                return i10 < i11 ? -1 : 1;
            }
        }
        if (size == size2) {
            return 0;
        }
        return size < size2 ? -1 : 1;
    }

    public static final void commonCopyInto(okio.ByteString byteString, int i7, byte[] bArr, int i10, int i11) {
        i.e(byteString, "<this>");
        i.e(bArr, "target");
        j.C(byteString.getData$okio(), i10, bArr, i7, i11 + i7);
    }

    public static final okio.ByteString commonDecodeBase64(String str) {
        i.e(str, "<this>");
        byte[] bArrDecodeBase64ToArray = Base64.decodeBase64ToArray(str);
        if (bArrDecodeBase64ToArray != null) {
            return new okio.ByteString(bArrDecodeBase64ToArray);
        }
        return null;
    }

    public static final okio.ByteString commonDecodeHex(String str) {
        i.e(str, "<this>");
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: ".concat(str).toString());
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i7 = 0; i7 < length; i7++) {
            int i10 = i7 * 2;
            bArr[i7] = (byte) (decodeHexDigit(str.charAt(i10 + 1)) + (decodeHexDigit(str.charAt(i10)) << 4));
        }
        return new okio.ByteString(bArr);
    }

    public static final okio.ByteString commonEncodeUtf8(String str) {
        i.e(str, "<this>");
        okio.ByteString byteString = new okio.ByteString(_JvmPlatformKt.asUtf8ToByteArray(str));
        byteString.setUtf8$okio(str);
        return byteString;
    }

    public static final boolean commonEndsWith(okio.ByteString byteString, okio.ByteString byteString2) {
        i.e(byteString, "<this>");
        i.e(byteString2, "suffix");
        return byteString.rangeEquals(byteString.size() - byteString2.size(), byteString2, 0, byteString2.size());
    }

    public static final boolean commonEquals(okio.ByteString byteString, Object obj) {
        i.e(byteString, "<this>");
        if (obj == byteString) {
            return true;
        }
        if (obj instanceof okio.ByteString) {
            okio.ByteString byteString2 = (okio.ByteString) obj;
            if (byteString2.size() == byteString.getData$okio().length && byteString2.rangeEquals(0, byteString.getData$okio(), 0, byteString.getData$okio().length)) {
                return true;
            }
        }
        return false;
    }

    public static final byte commonGetByte(okio.ByteString byteString, int i7) {
        i.e(byteString, "<this>");
        return byteString.getData$okio()[i7];
    }

    public static final int commonGetSize(okio.ByteString byteString) {
        i.e(byteString, "<this>");
        return byteString.getData$okio().length;
    }

    public static final int commonHashCode(okio.ByteString byteString) {
        i.e(byteString, "<this>");
        int hashCode$okio = byteString.getHashCode$okio();
        if (hashCode$okio != 0) {
            return hashCode$okio;
        }
        int iHashCode = Arrays.hashCode(byteString.getData$okio());
        byteString.setHashCode$okio(iHashCode);
        return iHashCode;
    }

    public static final String commonHex(okio.ByteString byteString) {
        i.e(byteString, "<this>");
        char[] cArr = new char[byteString.getData$okio().length * 2];
        int i7 = 0;
        for (byte b10 : byteString.getData$okio()) {
            int i10 = i7 + 1;
            cArr[i7] = getHEX_DIGIT_CHARS()[(b10 >> 4) & 15];
            i7 += 2;
            cArr[i10] = getHEX_DIGIT_CHARS()[b10 & 15];
        }
        return new String(cArr);
    }

    public static final int commonIndexOf(okio.ByteString byteString, byte[] bArr, int i7) {
        i.e(byteString, "<this>");
        i.e(bArr, "other");
        int length = byteString.getData$okio().length - bArr.length;
        int iMax = Math.max(i7, 0);
        if (iMax > length) {
            return -1;
        }
        while (!SegmentedByteString.arrayRangeEquals(byteString.getData$okio(), iMax, bArr, 0, bArr.length)) {
            if (iMax == length) {
                return -1;
            }
            iMax++;
        }
        return iMax;
    }

    public static final byte[] commonInternalArray(okio.ByteString byteString) {
        i.e(byteString, "<this>");
        return byteString.getData$okio();
    }

    public static final int commonLastIndexOf(okio.ByteString byteString, okio.ByteString byteString2, int i7) {
        i.e(byteString, "<this>");
        i.e(byteString2, "other");
        return byteString.lastIndexOf(byteString2.internalArray$okio(), i7);
    }

    public static final okio.ByteString commonOf(byte[] bArr) {
        i.e(bArr, "data");
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        i.d(bArrCopyOf, "copyOf(this, size)");
        return new okio.ByteString(bArrCopyOf);
    }

    public static final boolean commonRangeEquals(okio.ByteString byteString, int i7, okio.ByteString byteString2, int i10, int i11) {
        i.e(byteString, "<this>");
        i.e(byteString2, "other");
        return byteString2.rangeEquals(i10, byteString.getData$okio(), i7, i11);
    }

    public static final boolean commonStartsWith(okio.ByteString byteString, okio.ByteString byteString2) {
        i.e(byteString, "<this>");
        i.e(byteString2, "prefix");
        return byteString.rangeEquals(0, byteString2, 0, byteString2.size());
    }

    public static final okio.ByteString commonSubstring(okio.ByteString byteString, int i7, int i10) {
        i.e(byteString, "<this>");
        int iResolveDefaultParameter = SegmentedByteString.resolveDefaultParameter(byteString, i10);
        if (i7 < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        if (iResolveDefaultParameter <= byteString.getData$okio().length) {
            if (iResolveDefaultParameter - i7 >= 0) {
                return (i7 == 0 && iResolveDefaultParameter == byteString.getData$okio().length) ? byteString : new okio.ByteString(j.E(i7, iResolveDefaultParameter, byteString.getData$okio()));
            }
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        throw new IllegalArgumentException(("endIndex > length(" + byteString.getData$okio().length + ')').toString());
    }

    public static final okio.ByteString commonToAsciiLowercase(okio.ByteString byteString) {
        i.e(byteString, "<this>");
        for (int i7 = 0; i7 < byteString.getData$okio().length; i7++) {
            byte b10 = byteString.getData$okio()[i7];
            if (b10 >= 65 && b10 <= 90) {
                byte[] data$okio = byteString.getData$okio();
                byte[] bArrCopyOf = Arrays.copyOf(data$okio, data$okio.length);
                i.d(bArrCopyOf, "copyOf(this, size)");
                bArrCopyOf[i7] = (byte) (b10 + 32);
                for (int i10 = i7 + 1; i10 < bArrCopyOf.length; i10++) {
                    byte b11 = bArrCopyOf[i10];
                    if (b11 >= 65 && b11 <= 90) {
                        bArrCopyOf[i10] = (byte) (b11 + 32);
                    }
                }
                return new okio.ByteString(bArrCopyOf);
            }
        }
        return byteString;
    }

    public static final okio.ByteString commonToAsciiUppercase(okio.ByteString byteString) {
        i.e(byteString, "<this>");
        for (int i7 = 0; i7 < byteString.getData$okio().length; i7++) {
            byte b10 = byteString.getData$okio()[i7];
            if (b10 >= 97 && b10 <= 122) {
                byte[] data$okio = byteString.getData$okio();
                byte[] bArrCopyOf = Arrays.copyOf(data$okio, data$okio.length);
                i.d(bArrCopyOf, "copyOf(this, size)");
                bArrCopyOf[i7] = (byte) (b10 - 32);
                for (int i10 = i7 + 1; i10 < bArrCopyOf.length; i10++) {
                    byte b11 = bArrCopyOf[i10];
                    if (b11 >= 97 && b11 <= 122) {
                        bArrCopyOf[i10] = (byte) (b11 - 32);
                    }
                }
                return new okio.ByteString(bArrCopyOf);
            }
        }
        return byteString;
    }

    public static final byte[] commonToByteArray(okio.ByteString byteString) {
        i.e(byteString, "<this>");
        byte[] data$okio = byteString.getData$okio();
        byte[] bArrCopyOf = Arrays.copyOf(data$okio, data$okio.length);
        i.d(bArrCopyOf, "copyOf(this, size)");
        return bArrCopyOf;
    }

    public static final okio.ByteString commonToByteString(byte[] bArr, int i7, int i10) {
        i.e(bArr, "<this>");
        int iResolveDefaultParameter = SegmentedByteString.resolveDefaultParameter(bArr, i10);
        SegmentedByteString.checkOffsetAndCount(bArr.length, i7, iResolveDefaultParameter);
        return new okio.ByteString(j.E(i7, iResolveDefaultParameter + i7, bArr));
    }

    public static final String commonToString(okio.ByteString byteString) {
        i.e(byteString, "<this>");
        if (byteString.getData$okio().length == 0) {
            return "[size=0]";
        }
        int iCodePointIndexToCharIndex = codePointIndexToCharIndex(byteString.getData$okio(), 64);
        if (iCodePointIndexToCharIndex != -1) {
            String strUtf8 = byteString.utf8();
            String strSubstring = strUtf8.substring(0, iCodePointIndexToCharIndex);
            i.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            String strH = m.H(m.H(m.H(strSubstring, "\\", "\\\\"), StringUtils.LF, "\\n"), StringUtils.CR, "\\r");
            if (iCodePointIndexToCharIndex >= strUtf8.length()) {
                return "[text=" + strH + ']';
            }
            return "[size=" + byteString.getData$okio().length + " text=" + strH + "…]";
        }
        if (byteString.getData$okio().length <= 64) {
            return "[hex=" + byteString.hex() + ']';
        }
        StringBuilder sb = new StringBuilder("[size=");
        sb.append(byteString.getData$okio().length);
        sb.append(" hex=");
        int iResolveDefaultParameter = SegmentedByteString.resolveDefaultParameter(byteString, 64);
        if (iResolveDefaultParameter > byteString.getData$okio().length) {
            throw new IllegalArgumentException(("endIndex > length(" + byteString.getData$okio().length + ')').toString());
        }
        if (iResolveDefaultParameter < 0) {
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        if (iResolveDefaultParameter != byteString.getData$okio().length) {
            byteString = new okio.ByteString(j.E(0, iResolveDefaultParameter, byteString.getData$okio()));
        }
        sb.append(byteString.hex());
        sb.append("…]");
        return sb.toString();
    }

    public static final String commonUtf8(okio.ByteString byteString) {
        i.e(byteString, "<this>");
        String utf8$okio = byteString.getUtf8$okio();
        if (utf8$okio != null) {
            return utf8$okio;
        }
        String utf8String = _JvmPlatformKt.toUtf8String(byteString.internalArray$okio());
        byteString.setUtf8$okio(utf8String);
        return utf8String;
    }

    public static final void commonWrite(okio.ByteString byteString, Buffer buffer, int i7, int i10) {
        i.e(byteString, "<this>");
        i.e(buffer, "buffer");
        buffer.write(byteString.getData$okio(), i7, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int decodeHexDigit(char c5) {
        if ('0' <= c5 && c5 < ':') {
            return c5 - '0';
        }
        if ('a' <= c5 && c5 < 'g') {
            return c5 - 'W';
        }
        if ('A' <= c5 && c5 < 'G') {
            return c5 - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c5);
    }

    public static final char[] getHEX_DIGIT_CHARS() {
        return HEX_DIGIT_CHARS;
    }

    public static /* synthetic */ void getHEX_DIGIT_CHARS$annotations() {
    }

    public static final boolean commonEndsWith(okio.ByteString byteString, byte[] bArr) {
        i.e(byteString, "<this>");
        i.e(bArr, "suffix");
        return byteString.rangeEquals(byteString.size() - bArr.length, bArr, 0, bArr.length);
    }

    public static final int commonLastIndexOf(okio.ByteString byteString, byte[] bArr, int i7) {
        i.e(byteString, "<this>");
        i.e(bArr, "other");
        for (int iMin = Math.min(SegmentedByteString.resolveDefaultParameter(byteString, i7), byteString.getData$okio().length - bArr.length); -1 < iMin; iMin--) {
            if (SegmentedByteString.arrayRangeEquals(byteString.getData$okio(), iMin, bArr, 0, bArr.length)) {
                return iMin;
            }
        }
        return -1;
    }

    public static final boolean commonRangeEquals(okio.ByteString byteString, int i7, byte[] bArr, int i10, int i11) {
        i.e(byteString, "<this>");
        i.e(bArr, "other");
        return i7 >= 0 && i7 <= byteString.getData$okio().length - i11 && i10 >= 0 && i10 <= bArr.length - i11 && SegmentedByteString.arrayRangeEquals(byteString.getData$okio(), i7, bArr, i10, i11);
    }

    public static final boolean commonStartsWith(okio.ByteString byteString, byte[] bArr) {
        i.e(byteString, "<this>");
        i.e(bArr, "prefix");
        return byteString.rangeEquals(0, bArr, 0, bArr.length);
    }
}
