package org.apache.commons.compress.utils;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import org.apache.commons.compress.archivers.ArchiveEntry;

/* JADX INFO: loaded from: classes.dex */
public class ArchiveUtils {
    private static final int MAX_SANITIZED_NAME_LENGTH = 255;

    private ArchiveUtils() {
    }

    public static boolean isArrayZero(byte[] bArr, int i7) {
        for (int i10 = 0; i10 < i7; i10++) {
            if (bArr[i10] != 0) {
                return false;
            }
        }
        return true;
    }

    @Deprecated
    public static boolean isEqual(byte[] bArr, byte[] bArr2) {
        return Arrays.equals(bArr, bArr2);
    }

    public static boolean isEqualWithNull(byte[] bArr, int i7, int i10, byte[] bArr2, int i11, int i12) {
        return isEqual(bArr, i7, i10, bArr2, i11, i12, true);
    }

    public static boolean matchAsciiBuffer(String str, byte[] bArr) {
        return matchAsciiBuffer(str, bArr, 0, bArr.length);
    }

    public static String sanitize(String str) {
        Character.UnicodeBlock unicodeBlockOf;
        char[] charArray = str.toCharArray();
        char[] cArrCopyOf = charArray.length <= MAX_SANITIZED_NAME_LENGTH ? charArray : Arrays.copyOf(charArray, MAX_SANITIZED_NAME_LENGTH);
        if (charArray.length > MAX_SANITIZED_NAME_LENGTH) {
            Arrays.fill(cArrCopyOf, 252, MAX_SANITIZED_NAME_LENGTH, '.');
        }
        StringBuilder sb = new StringBuilder();
        for (char c5 : cArrCopyOf) {
            if (Character.isISOControl(c5) || (unicodeBlockOf = Character.UnicodeBlock.of(c5)) == null || unicodeBlockOf == Character.UnicodeBlock.SPECIALS) {
                sb.append('?');
            } else {
                sb.append(c5);
            }
        }
        return sb.toString();
    }

    public static byte[] toAsciiBytes(String str) {
        return str.getBytes(StandardCharsets.US_ASCII);
    }

    public static String toAsciiString(byte[] bArr) {
        return new String(bArr, StandardCharsets.US_ASCII);
    }

    public static String toString(ArchiveEntry archiveEntry) {
        StringBuilder sb = new StringBuilder();
        sb.append(archiveEntry.isDirectory() ? 'd' : '-');
        String string = Long.toString(archiveEntry.getSize());
        sb.append(' ');
        for (int i7 = 7; i7 > string.length(); i7--) {
            sb.append(' ');
        }
        sb.append(string);
        sb.append(' ');
        sb.append(archiveEntry.getName());
        return sb.toString();
    }

    public static boolean isEqual(byte[] bArr, byte[] bArr2, boolean z10) {
        return isEqual(bArr, 0, bArr.length, bArr2, 0, bArr2.length, z10);
    }

    public static boolean matchAsciiBuffer(String str, byte[] bArr, int i7, int i10) {
        byte[] bytes = str.getBytes(StandardCharsets.US_ASCII);
        return isEqual(bytes, 0, bytes.length, bArr, i7, i10, false);
    }

    public static String toAsciiString(byte[] bArr, int i7, int i10) {
        return new String(bArr, i7, i10, StandardCharsets.US_ASCII);
    }

    public static boolean isEqual(byte[] bArr, int i7, int i10, byte[] bArr2, int i11, int i12) {
        return isEqual(bArr, i7, i10, bArr2, i11, i12, false);
    }

    public static boolean isEqual(byte[] bArr, int i7, int i10, byte[] bArr2, int i11, int i12, boolean z10) {
        int iMin = Math.min(i10, i12);
        for (int i13 = 0; i13 < iMin; i13++) {
            if (bArr[i7 + i13] != bArr2[i11 + i13]) {
                return false;
            }
        }
        if (i10 == i12) {
            return true;
        }
        if (!z10) {
            return false;
        }
        if (i10 > i12) {
            while (i12 < i10) {
                if (bArr[i7 + i12] != 0) {
                    return false;
                }
                i12++;
            }
        } else {
            while (i10 < i12) {
                if (bArr2[i11 + i10] != 0) {
                    return false;
                }
                i10++;
            }
        }
        return true;
    }
}
