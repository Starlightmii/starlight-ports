package org.apache.commons.compress.archivers.tar;

import a0.c;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.compress.archivers.zip.ZipEncoding;
import org.apache.commons.compress.archivers.zip.ZipEncodingHelper;
import org.apache.commons.compress.utils.CharsetNames;
import org.apache.commons.compress.utils.ParsingUtils;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes.dex */
public class TarUtils {
    private static final int BYTE_MASK = 255;
    static final ZipEncoding DEFAULT_ENCODING = ZipEncodingHelper.getZipEncoding(Charset.defaultCharset());
    static final ZipEncoding FALLBACK_ENCODING = new ZipEncoding() { // from class: org.apache.commons.compress.archivers.tar.TarUtils.1
        @Override // org.apache.commons.compress.archivers.zip.ZipEncoding
        public boolean canEncode(String str) {
            return true;
        }

        @Override // org.apache.commons.compress.archivers.zip.ZipEncoding
        public String decode(byte[] bArr) {
            StringBuilder sb = new StringBuilder(bArr.length);
            for (byte b10 : bArr) {
                if (b10 == 0) {
                    break;
                }
                sb.append((char) (b10 & 255));
            }
            return sb.toString();
        }

        @Override // org.apache.commons.compress.archivers.zip.ZipEncoding
        public ByteBuffer encode(String str) {
            int length = str.length();
            byte[] bArr = new byte[length];
            for (int i7 = 0; i7 < length; i7++) {
                bArr[i7] = (byte) str.charAt(i7);
            }
            return ByteBuffer.wrap(bArr);
        }
    };

    private TarUtils() {
    }

    public static long computeCheckSum(byte[] bArr) {
        long j = 0;
        for (byte b10 : bArr) {
            j += (long) (b10 & 255);
        }
        return j;
    }

    private static String exceptionMessage(byte[] bArr, int i7, int i10, int i11, byte b10) {
        String strReplace = new String(bArr, i7, i10, Charset.defaultCharset()).replace("\u0000", "{NUL}");
        StringBuilder sbS = c.s("Invalid byte ", b10, " at offset ");
        sbS.append(i11 - i7);
        sbS.append(" in '");
        sbS.append(strReplace);
        sbS.append("' len=");
        sbS.append(i10);
        return sbS.toString();
    }

    private static void formatBigIntegerBinary(long j, byte[] bArr, int i7, int i10, boolean z10) {
        byte[] byteArray = BigInteger.valueOf(j).toByteArray();
        int length = byteArray.length;
        if (length > i10 - 1) {
            throw new IllegalArgumentException("Value " + j + " is too large for " + i10 + " byte field.");
        }
        int i11 = (i10 + i7) - length;
        System.arraycopy(byteArray, 0, bArr, i11, length);
        byte b10 = (byte) (z10 ? BYTE_MASK : 0);
        while (true) {
            i7++;
            if (i7 >= i11) {
                return;
            } else {
                bArr[i7] = b10;
            }
        }
    }

    public static int formatCheckSumOctalBytes(long j, byte[] bArr, int i7, int i10) {
        int i11 = i10 - 2;
        formatUnsignedOctalString(j, bArr, i7, i11);
        bArr[i11 + i7] = 0;
        bArr[(i10 - 1) + i7] = 32;
        return i7 + i10;
    }

    private static void formatLongBinary(long j, byte[] bArr, int i7, int i10, boolean z10) {
        int i11 = (i10 - 1) * 8;
        long j3 = 1 << i11;
        long jAbs = Math.abs(j);
        if (jAbs < 0 || jAbs >= j3) {
            throw new IllegalArgumentException("Value " + j + " is too large for " + i10 + " byte field.");
        }
        if (z10) {
            jAbs = ((jAbs ^ (j3 - 1)) + 1) | (255 << i11);
        }
        for (int i12 = (i10 + i7) - 1; i12 >= i7; i12--) {
            bArr[i12] = (byte) jAbs;
            jAbs >>= 8;
        }
    }

    public static int formatLongOctalBytes(long j, byte[] bArr, int i7, int i10) {
        int i11 = i10 - 1;
        formatUnsignedOctalString(j, bArr, i7, i11);
        bArr[i11 + i7] = 32;
        return i7 + i10;
    }

    public static int formatLongOctalOrBinaryBytes(long j, byte[] bArr, int i7, int i10) {
        byte[] bArr2;
        int i11;
        int i12;
        long j3 = i10 == 8 ? TarConstants.MAXID : TarConstants.MAXSIZE;
        boolean z10 = j < 0;
        if (!z10 && j <= j3) {
            return formatLongOctalBytes(j, bArr, i7, i10);
        }
        if (i10 < 9) {
            bArr2 = bArr;
            i11 = i7;
            i12 = i10;
            formatLongBinary(j, bArr2, i11, i12, z10);
        } else {
            bArr2 = bArr;
            i11 = i7;
            i12 = i10;
            formatBigIntegerBinary(j, bArr2, i11, i12, z10);
        }
        bArr2[i11] = (byte) (z10 ? BYTE_MASK : 128);
        return i11 + i12;
    }

    public static int formatNameBytes(String str, byte[] bArr, int i7, int i10) {
        try {
            try {
                return formatNameBytes(str, bArr, i7, i10, DEFAULT_ENCODING);
            } catch (IOException unused) {
                return formatNameBytes(str, bArr, i7, i10, FALLBACK_ENCODING);
            }
        } catch (IOException e10) {
            throw new UncheckedIOException(e10);
        }
    }

    public static int formatOctalBytes(long j, byte[] bArr, int i7, int i10) {
        int i11 = i10 - 2;
        formatUnsignedOctalString(j, bArr, i7, i11);
        bArr[i11 + i7] = 32;
        bArr[(i10 - 1) + i7] = 0;
        return i7 + i10;
    }

    public static void formatUnsignedOctalString(long j, byte[] bArr, int i7, int i10) {
        int i11;
        int i12 = i10 - 1;
        if (j == 0) {
            i11 = i10 - 2;
            bArr[i12 + i7] = TarConstants.LF_NORMAL;
        } else {
            long j3 = j;
            while (i12 >= 0 && j3 != 0) {
                bArr[i7 + i12] = (byte) (((byte) (7 & j3)) + TarConstants.LF_NORMAL);
                j3 >>>= 3;
                i12--;
            }
            if (j3 != 0) {
                throw new IllegalArgumentException(j + "=" + Long.toOctalString(j) + " will not fit in octal number buffer of length " + i10);
            }
            i11 = i12;
        }
        while (i11 >= 0) {
            bArr[i7 + i11] = TarConstants.LF_NORMAL;
            i11--;
        }
    }

    private static long parseBinaryBigInteger(byte[] bArr, int i7, int i10, boolean z10) {
        int i11 = i10 - 1;
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i7 + 1, bArr2, 0, i11);
        BigInteger bigInteger = new BigInteger(bArr2);
        if (z10) {
            bigInteger = bigInteger.add(BigInteger.valueOf(-1L)).not();
        }
        if (bigInteger.bitLength() <= 63) {
            long jLongValue = bigInteger.longValue();
            return z10 ? -jLongValue : jLongValue;
        }
        throw new IllegalArgumentException("At offset " + i7 + ", " + i10 + " byte binary number exceeds maximum signed long value");
    }

    private static long parseBinaryLong(byte[] bArr, int i7, int i10, boolean z10) {
        if (i10 >= 9) {
            throw new IllegalArgumentException("At offset " + i7 + ", " + i10 + " byte binary number exceeds maximum signed long value");
        }
        long jPow = 0;
        for (int i11 = 1; i11 < i10; i11++) {
            jPow = (jPow << 8) + ((long) (bArr[i7 + i11] & 255));
        }
        if (z10) {
            jPow = (jPow - 1) ^ (((long) Math.pow(2.0d, ((double) (i10 - 1)) * 8.0d)) - 1);
        }
        return z10 ? -jPow : jPow;
    }

    public static boolean parseBoolean(byte[] bArr, int i7) {
        return bArr[i7] == 1;
    }

    public static List<TarArchiveStructSparse> parseFromPAX01SparseHeaders(String str) throws IOException {
        ArrayList arrayList = new ArrayList();
        String[] strArrSplit = str.split(",");
        if (strArrSplit.length % 2 == 1) {
            throw new IOException("Corrupted TAR archive. Bad format in GNU.sparse.map PAX Header");
        }
        for (int i7 = 0; i7 < strArrSplit.length; i7 += 2) {
            long longValue = ParsingUtils.parseLongValue(strArrSplit[i7]);
            if (longValue < 0) {
                throw new IOException("Corrupted TAR archive. Sparse struct offset contains negative value");
            }
            long longValue2 = ParsingUtils.parseLongValue(strArrSplit[i7 + 1]);
            if (longValue2 < 0) {
                throw new IOException("Corrupted TAR archive. Sparse struct numbytes contains negative value");
            }
            arrayList.add(new TarArchiveStructSparse(longValue, longValue2));
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static String parseName(byte[] bArr, int i7, int i10) {
        try {
            try {
                return parseName(bArr, i7, i10, DEFAULT_ENCODING);
            } catch (IOException unused) {
                return parseName(bArr, i7, i10, FALLBACK_ENCODING);
            }
        } catch (IOException e10) {
            throw new UncheckedIOException(e10);
        }
    }

    public static long parseOctal(byte[] bArr, int i7, int i10) {
        int i11 = i7 + i10;
        if (i10 < 2) {
            throw new IllegalArgumentException(c.l("Length ", i10, " must be at least 2"));
        }
        long j = 0;
        if (bArr[i7] == 0) {
            return 0L;
        }
        int i12 = i7;
        while (i12 < i11 && bArr[i12] == 32) {
            i12++;
        }
        byte b10 = bArr[i11 - 1];
        while (i12 < i11 && (b10 == 0 || b10 == 32)) {
            b10 = bArr[i11 - 2];
            i11--;
        }
        while (i12 < i11) {
            byte b11 = bArr[i12];
            if (b11 < 48 || b11 > 55) {
                throw new IllegalArgumentException(exceptionMessage(bArr, i7, i10, i12, b11));
            }
            j = (j << 3) + ((long) (b11 - 48));
            i12++;
        }
        return j;
    }

    public static long parseOctalOrBinary(byte[] bArr, int i7, int i10) {
        byte b10 = bArr[i7];
        if ((b10 & 128) == 0) {
            return parseOctal(bArr, i7, i10);
        }
        boolean z10 = b10 == -1;
        return i10 < 9 ? parseBinaryLong(bArr, i7, i10, z10) : parseBinaryBigInteger(bArr, i7, i10, z10);
    }

    @Deprecated
    public static List<TarArchiveStructSparse> parsePAX01SparseHeaders(String str) {
        try {
            return parseFromPAX01SparseHeaders(str);
        } catch (IOException e10) {
            throw new UncheckedIOException(e10.getMessage(), e10);
        }
    }

    public static List<TarArchiveStructSparse> parsePAX1XSparseHeaders(InputStream inputStream, int i7) throws IOException {
        ArrayList arrayList = new ArrayList();
        long[] lineOfNumberForPax1X = readLineOfNumberForPax1X(inputStream);
        long j = lineOfNumberForPax1X[0];
        if (j < 0) {
            throw new IOException("Corrupted TAR archive. Negative value in sparse headers block");
        }
        long j3 = lineOfNumberForPax1X[1];
        while (true) {
            long j4 = j - 1;
            if (j <= 0) {
                long j6 = i7;
                IOUtils.skip(inputStream, j6 - (j3 % j6));
                return arrayList;
            }
            long[] lineOfNumberForPax1X2 = readLineOfNumberForPax1X(inputStream);
            long j7 = lineOfNumberForPax1X2[0];
            if (j7 < 0) {
                throw new IOException("Corrupted TAR archive. Sparse header block offset contains negative value");
            }
            long j10 = j3 + lineOfNumberForPax1X2[1];
            long[] lineOfNumberForPax1X3 = readLineOfNumberForPax1X(inputStream);
            long j11 = lineOfNumberForPax1X3[0];
            if (j11 < 0) {
                throw new IOException("Corrupted TAR archive. Sparse header block numbytes contains negative value");
            }
            j3 = j10 + lineOfNumberForPax1X3[1];
            arrayList.add(new TarArchiveStructSparse(j7, j11));
            j = j4;
        }
    }

    @Deprecated
    public static Map<String, String> parsePaxHeaders(InputStream inputStream, List<TarArchiveStructSparse> list, Map<String, String> map) {
        return parsePaxHeaders(inputStream, list, map, -1L);
    }

    public static TarArchiveStructSparse parseSparse(byte[] bArr, int i7) {
        return new TarArchiveStructSparse(parseOctalOrBinary(bArr, i7, 12), parseOctalOrBinary(bArr, i7 + 12, 12));
    }

    private static long[] readLineOfNumberForPax1X(InputStream inputStream) throws IOException {
        long j = 0;
        long j3 = 0;
        while (true) {
            int i7 = inputStream.read();
            if (i7 == 10) {
                return new long[]{j3, j + 1};
            }
            j++;
            if (i7 == -1) {
                throw new IOException("Unexpected EOF when reading parse information of 1.X PAX format");
            }
            if (i7 < 48 || i7 > 57) {
                throw new IOException("Corrupted TAR archive. Non-numeric value in sparse headers block");
            }
            j3 = (j3 * 10) + ((long) (i7 - 48));
        }
    }

    public static List<TarArchiveStructSparse> readSparseStructs(byte[] bArr, int i7, int i10) throws IOException {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < i10; i11++) {
            try {
                TarArchiveStructSparse sparse = parseSparse(bArr, (i11 * 24) + i7);
                if (sparse.getOffset() < 0) {
                    throw new IOException("Corrupted TAR archive, sparse entry with negative offset");
                }
                if (sparse.getNumbytes() < 0) {
                    throw new IOException("Corrupted TAR archive, sparse entry with negative numbytes");
                }
                arrayList.add(sparse);
            } catch (IllegalArgumentException e10) {
                throw new IOException("Corrupted TAR archive, sparse entry is invalid", e10);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static boolean verifyCheckSum(byte[] bArr) {
        long octal = parseOctal(bArr, TarConstants.CHKSUM_OFFSET, 8);
        long j = 0;
        long j3 = 0;
        for (int i7 = 0; i7 < bArr.length; i7++) {
            byte b10 = bArr[i7];
            if (148 <= i7 && i7 < 156) {
                b10 = 32;
            }
            j += (long) (b10 & 255);
            j3 += (long) b10;
        }
        return octal == j || octal == j3;
    }

    public static Map<String, String> parsePaxHeaders(InputStream inputStream, List<TarArchiveStructSparse> list, Map<String, String> map, long j) throws IOException {
        int i7;
        int i10;
        int i11;
        long j3;
        HashMap map2 = new HashMap(map);
        int i12 = 0;
        int i13 = 0;
        Long lValueOf = null;
        while (true) {
            int i14 = i12;
            int i15 = i14;
            while (true) {
                i7 = inputStream.read();
                int i16 = -1;
                long j4 = 0;
                if (i7 != -1) {
                    i14++;
                    i13++;
                    if (i7 == 10) {
                        i10 = -1;
                        break;
                    }
                    if (i7 == 32) {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        while (true) {
                            i11 = inputStream.read();
                            if (i11 != i16) {
                                i14++;
                                i13++;
                                if (i13 >= 0 && (j < j4 || i13 < j)) {
                                    if (i11 == 61) {
                                        String string = byteArrayOutputStream.toString(CharsetNames.UTF_8);
                                        int i17 = i15 - i14;
                                        if (i17 > 1) {
                                            if (j >= j4 && i17 > j - ((long) i13)) {
                                                throw new IOException(c.l("Paxheader value size ", i17, " exceeds size of header record"));
                                            }
                                            byte[] range = org.apache.commons.compress.utils.IOUtils.readRange(inputStream, i17);
                                            int length = range.length;
                                            if (length != i17) {
                                                throw new IOException(okio.a.i("Failed to read Paxheader. Expected ", i17, length, " bytes, read "));
                                            }
                                            i13 += i17;
                                            int i18 = i17 - 1;
                                            if (range[i18] != 10) {
                                                throw new IOException("Failed to read Paxheader.Value should end with a newline");
                                            }
                                            String str = new String(range, i12, i18, StandardCharsets.UTF_8);
                                            map2.put(string, str);
                                            if (string.equals("GNU.sparse.offset")) {
                                                if (lValueOf != null) {
                                                    j3 = 0;
                                                    list.add(new TarArchiveStructSparse(lValueOf.longValue(), 0L));
                                                } else {
                                                    j3 = 0;
                                                }
                                                try {
                                                    lValueOf = Long.valueOf(str);
                                                    if (lValueOf.longValue() < j3) {
                                                        throw new IOException("Failed to read Paxheader.GNU.sparse.offset contains negative value");
                                                    }
                                                } catch (NumberFormatException unused) {
                                                    throw new IOException("Failed to read Paxheader.GNU.sparse.offset contains a non-numeric value");
                                                }
                                            }
                                            if (!string.equals("GNU.sparse.numbytes")) {
                                                break;
                                            }
                                            if (lValueOf == null) {
                                                throw new IOException("Failed to read Paxheader.GNU.sparse.offset is expected before GNU.sparse.numbytes shows up.");
                                            }
                                            long longValue = ParsingUtils.parseLongValue(str);
                                            if (longValue < 0) {
                                                throw new IOException("Failed to read Paxheader.GNU.sparse.numbytes contains negative value");
                                            }
                                            list.add(new TarArchiveStructSparse(lValueOf.longValue(), longValue));
                                            lValueOf = null;
                                            break;
                                        }
                                        map2.remove(string);
                                    } else {
                                        byteArrayOutputStream.write((byte) i11);
                                        i12 = 0;
                                        i16 = -1;
                                        j4 = 0;
                                    }
                                }
                            }
                            break;
                        }
                        i7 = i11;
                    } else {
                        if (i7 < 48 || i7 > 57) {
                            throw new IOException("Failed to read Paxheader. Encountered a non-number while reading length");
                        }
                        i15 = (i15 * 10) + (i7 - 48);
                        i12 = 0;
                    }
                }
                i10 = -1;
                break;
            }
            if (i7 == i10) {
                if (lValueOf != null) {
                    list.add(new TarArchiveStructSparse(lValueOf.longValue(), 0L));
                }
                return map2;
            }
            i12 = 0;
        }
    }

    public static int formatNameBytes(String str, byte[] bArr, int i7, int i10, ZipEncoding zipEncoding) {
        int length = str.length();
        ByteBuffer byteBufferEncode = zipEncoding.encode(str);
        while (byteBufferEncode.limit() > i10 && length > 0) {
            length--;
            byteBufferEncode = zipEncoding.encode(str.substring(0, length));
        }
        int iLimit = byteBufferEncode.limit() - byteBufferEncode.position();
        System.arraycopy(byteBufferEncode.array(), byteBufferEncode.arrayOffset(), bArr, i7, iLimit);
        while (iLimit < i10) {
            bArr[i7 + iLimit] = 0;
            iLimit++;
        }
        return i7 + i10;
    }

    public static String parseName(byte[] bArr, int i7, int i10, ZipEncoding zipEncoding) {
        int i11 = 0;
        for (int i12 = i7; i11 < i10 && bArr[i12] != 0; i12++) {
            i11++;
        }
        if (i11 > 0) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i7, bArr2, 0, i11);
            return zipEncoding.decode(bArr2);
        }
        return "";
    }
}
