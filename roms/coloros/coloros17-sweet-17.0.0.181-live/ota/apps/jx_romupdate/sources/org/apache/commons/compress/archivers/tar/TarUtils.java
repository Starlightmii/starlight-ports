package org.apache.commons.compress.archivers.tar;

import defpackage.a9;
import defpackage.c8;
import defpackage.k3;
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
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.zip.ZipEncoding;
import org.apache.commons.compress.archivers.zip.ZipEncodingHelper;
import org.apache.commons.compress.utils.CharsetNames;
import org.apache.commons.compress.utils.IOUtils;
import org.apache.commons.compress.utils.ParsingUtils;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class TarUtils {
    private static final int BYTE_MASK = 255;
    static final ZipEncoding DEFAULT_ENCODING = ZipEncodingHelper.getZipEncoding(Charset.defaultCharset());
    static final ZipEncoding FALLBACK_ENCODING = new a();

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public class a implements ZipEncoding {
        @Override // org.apache.commons.compress.archivers.zip.ZipEncoding
        public boolean canEncode(String str) {
            return true;
        }

        @Override // org.apache.commons.compress.archivers.zip.ZipEncoding
        public String decode(byte[] bArr) {
            StringBuilder sb = new StringBuilder(bArr.length);
            for (byte b : bArr) {
                if (b == 0) {
                    break;
                }
                sb.append((char) (b & 255));
            }
            return sb.toString();
        }

        @Override // org.apache.commons.compress.archivers.zip.ZipEncoding
        public ByteBuffer encode(String str) {
            int length = str.length();
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                bArr[i] = (byte) str.charAt(i);
            }
            return ByteBuffer.wrap(bArr);
        }
    }

    private TarUtils() {
    }

    public static long computeCheckSum(byte[] bArr) {
        long j = 0;
        for (byte b : bArr) {
            j += (long) (b & 255);
        }
        return j;
    }

    private static String exceptionMessage(byte[] bArr, int i, int i2, int i3, byte b) {
        String strReplace = new String(bArr, i, i2, Charset.defaultCharset()).replace("\u0000", "{NUL}");
        StringBuilder sbH = a9.h("Invalid byte ", b, " at offset ");
        sbH.append(i3 - i);
        sbH.append(" in '");
        sbH.append(strReplace);
        sbH.append("' len=");
        sbH.append(i2);
        return sbH.toString();
    }

    private static void formatBigIntegerBinary(long j, byte[] bArr, int i, int i2, boolean z) {
        byte[] byteArray = BigInteger.valueOf(j).toByteArray();
        int length = byteArray.length;
        if (length > i2 - 1) {
            throw new IllegalArgumentException("Value " + j + " is too large for " + i2 + " byte field.");
        }
        int i3 = (i2 + i) - length;
        System.arraycopy(byteArray, 0, bArr, i3, length);
        byte b = (byte) (z ? BYTE_MASK : 0);
        while (true) {
            i++;
            if (i >= i3) {
                return;
            } else {
                bArr[i] = b;
            }
        }
    }

    public static int formatCheckSumOctalBytes(long j, byte[] bArr, int i, int i2) {
        int i3 = i2 - 2;
        formatUnsignedOctalString(j, bArr, i, i3);
        bArr[i3 + i] = 0;
        bArr[(i2 - 1) + i] = 32;
        return i + i2;
    }

    private static void formatLongBinary(long j, byte[] bArr, int i, int i2, boolean z) {
        int i3 = (i2 - 1) * 8;
        long j2 = 1 << i3;
        long jAbs = Math.abs(j);
        if (jAbs < 0 || jAbs >= j2) {
            throw new IllegalArgumentException("Value " + j + " is too large for " + i2 + " byte field.");
        }
        if (z) {
            jAbs = ((jAbs ^ (j2 - 1)) + 1) | (255 << i3);
        }
        for (int i4 = (i2 + i) - 1; i4 >= i; i4--) {
            bArr[i4] = (byte) jAbs;
            jAbs >>= 8;
        }
    }

    public static int formatLongOctalBytes(long j, byte[] bArr, int i, int i2) {
        int i3 = i2 - 1;
        formatUnsignedOctalString(j, bArr, i, i3);
        bArr[i3 + i] = 32;
        return i + i2;
    }

    public static int formatLongOctalOrBinaryBytes(long j, byte[] bArr, int i, int i2) {
        byte[] bArr2;
        int i3;
        int i4;
        long j2 = i2 == 8 ? TarConstants.MAXID : TarConstants.MAXSIZE;
        boolean z = j < 0;
        if (!z && j <= j2) {
            return formatLongOctalBytes(j, bArr, i, i2);
        }
        if (i2 < 9) {
            bArr2 = bArr;
            i3 = i;
            i4 = i2;
            formatLongBinary(j, bArr2, i3, i4, z);
        } else {
            bArr2 = bArr;
            i3 = i;
            i4 = i2;
            formatBigIntegerBinary(j, bArr2, i3, i4, z);
        }
        bArr2[i3] = (byte) (z ? BYTE_MASK : CpioConstants.C_IWUSR);
        return i3 + i4;
    }

    public static int formatNameBytes(String str, byte[] bArr, int i, int i2, ZipEncoding zipEncoding) {
        int length = str.length();
        ByteBuffer byteBufferEncode = zipEncoding.encode(str);
        while (byteBufferEncode.limit() > i2 && length > 0) {
            length--;
            byteBufferEncode = zipEncoding.encode(str.substring(0, length));
        }
        int iLimit = byteBufferEncode.limit() - byteBufferEncode.position();
        System.arraycopy(byteBufferEncode.array(), byteBufferEncode.arrayOffset(), bArr, i, iLimit);
        while (iLimit < i2) {
            bArr[i + iLimit] = 0;
            iLimit++;
        }
        return i + i2;
    }

    public static int formatOctalBytes(long j, byte[] bArr, int i, int i2) {
        int i3 = i2 - 2;
        formatUnsignedOctalString(j, bArr, i, i3);
        bArr[i3 + i] = 32;
        bArr[(i2 - 1) + i] = 0;
        return i + i2;
    }

    public static void formatUnsignedOctalString(long j, byte[] bArr, int i, int i2) {
        int i3;
        int i4 = i2 - 1;
        if (j == 0) {
            i3 = i2 - 2;
            bArr[i4 + i] = TarConstants.LF_NORMAL;
        } else {
            long j2 = j;
            while (i4 >= 0 && j2 != 0) {
                bArr[i + i4] = (byte) (((byte) (7 & j2)) + TarConstants.LF_NORMAL);
                j2 >>>= 3;
                i4--;
            }
            if (j2 != 0) {
                throw new IllegalArgumentException(j + "=" + Long.toOctalString(j) + " will not fit in octal number buffer of length " + i2);
            }
            i3 = i4;
        }
        while (i3 >= 0) {
            bArr[i + i3] = TarConstants.LF_NORMAL;
            i3--;
        }
    }

    private static long parseBinaryBigInteger(byte[] bArr, int i, int i2, boolean z) {
        int i3 = i2 - 1;
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i + 1, bArr2, 0, i3);
        BigInteger bigInteger = new BigInteger(bArr2);
        if (z) {
            bigInteger = bigInteger.add(BigInteger.valueOf(-1L)).not();
        }
        if (bigInteger.bitLength() <= 63) {
            long jLongValue = bigInteger.longValue();
            return z ? -jLongValue : jLongValue;
        }
        throw new IllegalArgumentException("At offset " + i + ", " + i2 + " byte binary number exceeds maximum signed long value");
    }

    private static long parseBinaryLong(byte[] bArr, int i, int i2, boolean z) {
        if (i2 >= 9) {
            throw new IllegalArgumentException("At offset " + i + ", " + i2 + " byte binary number exceeds maximum signed long value");
        }
        long jPow = 0;
        for (int i3 = 1; i3 < i2; i3++) {
            jPow = (jPow << 8) + ((long) (bArr[i + i3] & 255));
        }
        if (z) {
            jPow = (jPow - 1) ^ (((long) Math.pow(2.0d, ((double) (i2 - 1)) * 8.0d)) - 1);
        }
        return z ? -jPow : jPow;
    }

    public static boolean parseBoolean(byte[] bArr, int i) {
        return bArr[i] == 1;
    }

    public static List<TarArchiveStructSparse> parseFromPAX01SparseHeaders(String str) throws IOException {
        ArrayList arrayList = new ArrayList();
        String[] strArrSplit = str.split(",");
        if (strArrSplit.length % 2 == 1) {
            k3.y("Corrupted TAR archive. Bad format in GNU.sparse.map PAX Header");
            return null;
        }
        for (int i = 0; i < strArrSplit.length; i += 2) {
            long longValue = ParsingUtils.parseLongValue(strArrSplit[i]);
            if (longValue < 0) {
                k3.y("Corrupted TAR archive. Sparse struct offset contains negative value");
                return null;
            }
            long longValue2 = ParsingUtils.parseLongValue(strArrSplit[i + 1]);
            if (longValue2 < 0) {
                k3.y("Corrupted TAR archive. Sparse struct numbytes contains negative value");
                return null;
            }
            arrayList.add(new TarArchiveStructSparse(longValue, longValue2));
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static String parseName(byte[] bArr, int i, int i2, ZipEncoding zipEncoding) {
        int i3 = 0;
        for (int i4 = i; i3 < i2 && bArr[i4] != 0; i4++) {
            i3++;
        }
        if (i3 <= 0) {
            return "";
        }
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i, bArr2, 0, i3);
        return zipEncoding.decode(bArr2);
    }

    public static long parseOctal(byte[] bArr, int i, int i2) {
        int i3 = i + i2;
        if (i2 < 2) {
            k3.w(a9.b("Length ", i2, " must be at least 2"));
            return 0L;
        }
        if (bArr[i] == 0) {
            return 0L;
        }
        int i4 = i;
        while (i4 < i3 && bArr[i4] == 32) {
            i4++;
        }
        byte b = bArr[i3 - 1];
        while (i4 < i3 && (b == 0 || b == 32)) {
            b = bArr[i3 - 2];
            i3--;
        }
        long j = 0;
        while (i4 < i3) {
            byte b2 = bArr[i4];
            if (b2 < 48 || b2 > 55) {
                k3.w(exceptionMessage(bArr, i, i2, i4, b2));
                return 0L;
            }
            j = (j << 3) + ((long) (b2 - 48));
            i4++;
        }
        return j;
    }

    public static long parseOctalOrBinary(byte[] bArr, int i, int i2) {
        byte b = bArr[i];
        if ((b & 128) == 0) {
            return parseOctal(bArr, i, i2);
        }
        boolean z = b == -1;
        return i2 < 9 ? parseBinaryLong(bArr, i, i2, z) : parseBinaryBigInteger(bArr, i, i2, z);
    }

    @Deprecated
    public static List<TarArchiveStructSparse> parsePAX01SparseHeaders(String str) {
        try {
            return parseFromPAX01SparseHeaders(str);
        } catch (IOException e) {
            throw new UncheckedIOException(e.getMessage(), e);
        }
    }

    public static List<TarArchiveStructSparse> parsePAX1XSparseHeaders(InputStream inputStream, int i) throws IOException {
        ArrayList arrayList = new ArrayList();
        long[] lineOfNumberForPax1X = readLineOfNumberForPax1X(inputStream);
        long j = lineOfNumberForPax1X[0];
        if (j < 0) {
            k3.y("Corrupted TAR archive. Negative value in sparse headers block");
            return null;
        }
        long j2 = lineOfNumberForPax1X[1];
        while (true) {
            long j3 = j - 1;
            if (j <= 0) {
                long j4 = i;
                c8.f(inputStream, j4 - (j2 % j4));
                return arrayList;
            }
            long[] lineOfNumberForPax1X2 = readLineOfNumberForPax1X(inputStream);
            long j5 = lineOfNumberForPax1X2[0];
            if (j5 < 0) {
                k3.y("Corrupted TAR archive. Sparse header block offset contains negative value");
                return null;
            }
            long j6 = j2 + lineOfNumberForPax1X2[1];
            long[] lineOfNumberForPax1X3 = readLineOfNumberForPax1X(inputStream);
            long j7 = lineOfNumberForPax1X3[0];
            if (j7 < 0) {
                k3.y("Corrupted TAR archive. Sparse header block numbytes contains negative value");
                return null;
            }
            j2 = j6 + lineOfNumberForPax1X3[1];
            arrayList.add(new TarArchiveStructSparse(j5, j7));
            j = j3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static Map<String, String> parsePaxHeaders(InputStream inputStream, List<TarArchiveStructSparse> list, Map<String, String> map, long j) throws IOException {
        int i;
        ?? r5;
        int i2;
        ?? r6;
        int i3;
        ?? r7;
        ?? r8;
        long j2;
        HashMap map2 = new HashMap(map);
        Map<String, String> map3 = null;
        int i4 = 0;
        ?? r9 = 0;
        int i5 = 0;
        while (true) {
            int i6 = i4;
            int i7 = i6;
            while (true) {
                i = inputStream.read();
                int i8 = -1;
                long j3 = 0;
                if (i != -1) {
                    i6++;
                    i5++;
                    if (i == 10) {
                        map3 = map3;
                        i2 = -1;
                        r5 = r9;
                        break;
                    }
                    if (i == 32) {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        while (true) {
                            i3 = inputStream.read();
                            if (i3 != i8) {
                                i6++;
                                i5++;
                                if (i5 >= 0 && (j < j3 || i5 < j)) {
                                    if (i3 == 61) {
                                        String string = byteArrayOutputStream.toString(CharsetNames.UTF_8);
                                        int i9 = i7 - i6;
                                        if (i9 > 1) {
                                            if (j >= j3 && i9 > j - ((long) i5)) {
                                                k3.y(a9.b("Paxheader value size ", i9, " exceeds size of header record"));
                                                return map3;
                                            }
                                            byte[] range = IOUtils.readRange(inputStream, i9);
                                            int length = range.length;
                                            if (length != i9) {
                                                Map<String, String> map4 = map3;
                                                k3.l("Failed to read Paxheader. Expected ", i9, " bytes, read ", length);
                                                return map4;
                                            }
                                            i5 += i9;
                                            int i10 = i9 - 1;
                                            if (range[i10] != 10) {
                                                Map<String, String> map5 = map3;
                                                k3.y("Failed to read Paxheader.Value should end with a newline");
                                                return map5;
                                            }
                                            String str = new String(range, i4, i10, StandardCharsets.UTF_8);
                                            map2.put(string, str);
                                            if (string.equals("GNU.sparse.offset")) {
                                                if (r9 != 0) {
                                                    j2 = 0;
                                                    list.add(new TarArchiveStructSparse(r9.longValue(), 0L));
                                                } else {
                                                    j2 = 0;
                                                }
                                                try {
                                                    Long lValueOf = Long.valueOf(str);
                                                    long jLongValue = lValueOf.longValue();
                                                    r8 = lValueOf;
                                                    if (jLongValue < j2) {
                                                        k3.y("Failed to read Paxheader.GNU.sparse.offset contains negative value");
                                                        return map3;
                                                    }
                                                } catch (NumberFormatException unused) {
                                                    k3.y("Failed to read Paxheader.GNU.sparse.offset contains a non-numeric value");
                                                    return map3;
                                                }
                                            } else {
                                                map3 = map3;
                                                r8 = r9;
                                            }
                                            r7 = r8;
                                            if (!string.equals("GNU.sparse.numbytes")) {
                                                break;
                                            }
                                            if (r8 == 0) {
                                                k3.y("Failed to read Paxheader.GNU.sparse.offset is expected before GNU.sparse.numbytes shows up.");
                                                return map3;
                                            }
                                            long longValue = ParsingUtils.parseLongValue(str);
                                            if (longValue < 0) {
                                                k3.y("Failed to read Paxheader.GNU.sparse.numbytes contains negative value");
                                                return map3;
                                            }
                                            list.add(new TarArchiveStructSparse(r8.longValue(), longValue));
                                            r7 = map3;
                                            break;
                                        }
                                        map2.remove(string);
                                    } else {
                                        byteArrayOutputStream.write((byte) i3);
                                        map3 = map3;
                                        i4 = 0;
                                        i8 = -1;
                                        j3 = 0;
                                    }
                                }
                            }
                            map3 = map3;
                            r7 = r9;
                            break;
                        }
                        i = i3;
                        r6 = r7;
                    } else {
                        Map<String, String> map6 = map3;
                        if (i < 48 || i > 57) {
                            k3.y("Failed to read Paxheader. Encountered a non-number while reading length");
                            return map6;
                        }
                        i7 = (i7 * 10) + (i - 48);
                        map3 = map6;
                        i4 = 0;
                    }
                } else {
                    map3 = map3;
                    r6 = r9;
                }
                i2 = -1;
                r5 = r6;
                break;
            }
            if (i == i2) {
                if (r5 != 0) {
                    list.add(new TarArchiveStructSparse(r5.longValue(), 0L));
                }
                return map2;
            }
            map3 = map3;
            i4 = 0;
            r9 = r5;
        }
    }

    public static TarArchiveStructSparse parseSparse(byte[] bArr, int i) {
        return new TarArchiveStructSparse(parseOctalOrBinary(bArr, i, 12), parseOctalOrBinary(bArr, i + 12, 12));
    }

    private static long[] readLineOfNumberForPax1X(InputStream inputStream) throws IOException {
        long j = 0;
        long j2 = 0;
        while (true) {
            int i = inputStream.read();
            if (i == 10) {
                return new long[]{j2, j + 1};
            }
            j++;
            if (i == -1) {
                k3.y("Unexpected EOF when reading parse information of 1.X PAX format");
                return null;
            }
            if (i < 48 || i > 57) {
                k3.y("Corrupted TAR archive. Non-numeric value in sparse headers block");
                return null;
            }
            j2 = (j2 * 10) + ((long) (i - 48));
        }
    }

    public static List<TarArchiveStructSparse> readSparseStructs(byte[] bArr, int i, int i2) throws IOException {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < i2; i3++) {
            try {
                TarArchiveStructSparse sparse = parseSparse(bArr, (i3 * 24) + i);
                if (sparse.getOffset() < 0) {
                    throw new IOException("Corrupted TAR archive, sparse entry with negative offset");
                }
                if (sparse.getNumbytes() < 0) {
                    throw new IOException("Corrupted TAR archive, sparse entry with negative numbytes");
                }
                arrayList.add(sparse);
            } catch (IllegalArgumentException e) {
                throw new IOException("Corrupted TAR archive, sparse entry is invalid", e);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static boolean verifyCheckSum(byte[] bArr) {
        long octal = parseOctal(bArr, TarConstants.CHKSUM_OFFSET, 8);
        long j = 0;
        long j2 = 0;
        for (int i = 0; i < bArr.length; i++) {
            byte b = bArr[i];
            if (148 <= i && i < 156) {
                b = 32;
            }
            j += (long) (b & 255);
            j2 += (long) b;
        }
        return octal == j || octal == j2;
    }

    public static String parseName(byte[] bArr, int i, int i2) {
        try {
            try {
                return parseName(bArr, i, i2, DEFAULT_ENCODING);
            } catch (IOException unused) {
                return parseName(bArr, i, i2, FALLBACK_ENCODING);
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public static int formatNameBytes(String str, byte[] bArr, int i, int i2) {
        try {
            try {
                return formatNameBytes(str, bArr, i, i2, DEFAULT_ENCODING);
            } catch (IOException unused) {
                return formatNameBytes(str, bArr, i, i2, FALLBACK_ENCODING);
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @Deprecated
    public static Map<String, String> parsePaxHeaders(InputStream inputStream, List<TarArchiveStructSparse> list, Map<String, String> map) {
        return parsePaxHeaders(inputStream, list, map, -1L);
    }
}
