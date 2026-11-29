package org.apache.commons.lang3.math;

import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.Objects;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: classes.dex */
public class NumberUtils {
    public static final Long LONG_ZERO = 0L;
    public static final Long LONG_ONE = 1L;
    public static final Long LONG_MINUS_ONE = -1L;
    public static final Integer INTEGER_ZERO = 0;
    public static final Integer INTEGER_ONE = 1;
    public static final Integer INTEGER_TWO = 2;
    public static final Integer INTEGER_MINUS_ONE = -1;
    public static final Short SHORT_ZERO = 0;
    public static final Short SHORT_ONE = 1;
    public static final Short SHORT_MINUS_ONE = -1;
    public static final Byte BYTE_ZERO = (byte) 0;
    public static final Byte BYTE_ONE = (byte) 1;
    public static final Byte BYTE_MINUS_ONE = (byte) -1;
    public static final Double DOUBLE_ZERO = Double.valueOf(0.0d);
    public static final Double DOUBLE_ONE = Double.valueOf(1.0d);
    public static final Double DOUBLE_MINUS_ONE = Double.valueOf(-1.0d);
    public static final Float FLOAT_ZERO = Float.valueOf(0.0f);
    public static final Float FLOAT_ONE = Float.valueOf(1.0f);
    public static final Float FLOAT_MINUS_ONE = Float.valueOf(-1.0f);
    public static final Long LONG_INT_MAX_VALUE = 2147483647L;
    public static final Long LONG_INT_MIN_VALUE = -2147483648L;

    public static int compare(byte b10, byte b11) {
        return b10 - b11;
    }

    public static BigDecimal createBigDecimal(String str) {
        if (str == null) {
            return null;
        }
        if (StringUtils.isBlank(str)) {
            throw new NumberFormatException("A blank string is not a valid number");
        }
        return new BigDecimal(str);
    }

    public static BigInteger createBigInteger(String str) {
        int i7;
        if (str == null) {
            return null;
        }
        if (str.isEmpty()) {
            throw new NumberFormatException("An empty string is not a valid number");
        }
        int i10 = 0;
        char cCharAt = str.charAt(0);
        boolean z10 = true;
        if (cCharAt == '-') {
            i10 = 1;
        } else if (cCharAt == '+') {
            z10 = false;
            i10 = 1;
        } else {
            z10 = false;
        }
        int i11 = 16;
        if (str.startsWith("0x", i10) || str.startsWith("0X", i10)) {
            i10 += 2;
        } else if (str.startsWith("#", i10)) {
            i10++;
        } else if (!str.startsWith("0", i10) || str.length() <= (i7 = i10 + 1)) {
            i11 = 10;
        } else {
            i11 = 8;
            i10 = i7;
        }
        BigInteger bigInteger = new BigInteger(str.substring(i10), i11);
        return z10 ? bigInteger.negate() : bigInteger;
    }

    public static Double createDouble(String str) {
        if (str == null) {
            return null;
        }
        return Double.valueOf(str);
    }

    public static Float createFloat(String str) {
        if (str == null) {
            return null;
        }
        return Float.valueOf(str);
    }

    public static Integer createInteger(String str) {
        if (str == null) {
            return null;
        }
        return Integer.decode(str);
    }

    public static Long createLong(String str) {
        if (str == null) {
            return null;
        }
        return Long.decode(str);
    }

    /* JADX WARN: Code duplicated, block: B:116:0x016d A[Catch: NumberFormatException -> 0x017c, TryCatch #6 {NumberFormatException -> 0x017c, blocks: (B:114:0x0163, B:116:0x016d, B:118:0x0175), top: B:173:0x0163 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x014a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x0163 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0114, code lost:
    
        if (r5 == 'l') goto L91;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Number createNumber(java.lang.String r17) {
        /*
            Method dump skipped, instruction units count: 520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.math.NumberUtils.createNumber(java.lang.String):java.lang.Number");
    }

    private static String getMantissa(String str, int i7) {
        char cCharAt = str.charAt(0);
        return (cCharAt == '-' || cCharAt == '+') ? str.substring(1, i7) : str.substring(0, i7);
    }

    private static boolean isAllZeros(String str) {
        if (str == null) {
            return true;
        }
        for (int length = str.length() - 1; length >= 0; length--) {
            if (str.charAt(length) != '0') {
                return false;
            }
        }
        return true;
    }

    public static boolean isCreatable(String str) {
        if (StringUtils.isEmpty(str)) {
            return false;
        }
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        char c5 = charArray[0];
        boolean z10 = true;
        int i7 = (c5 == '-' || c5 == '+') ? 1 : 0;
        int i10 = i7 + 1;
        char c10 = 'F';
        if (length > i10 && charArray[i7] == '0' && !StringUtils.contains(str, 46)) {
            char c11 = charArray[i10];
            if (c11 == 'x' || c11 == 'X') {
                int i11 = i7 + 2;
                if (i11 == length) {
                    return false;
                }
                while (i11 < charArray.length) {
                    char c12 = charArray[i11];
                    if ((c12 < '0' || c12 > '9') && ((c12 < 'a' || c12 > 'f') && (c12 < 'A' || c12 > 'F'))) {
                        return false;
                    }
                    i11++;
                }
                return true;
            }
            if (Character.isDigit(c11)) {
                while (i10 < charArray.length) {
                    char c13 = charArray[i10];
                    if (c13 < '0' || c13 > '7') {
                        return false;
                    }
                    i10++;
                }
                return true;
            }
        }
        int i12 = length - 1;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        while (true) {
            boolean z15 = z10;
            if (i7 >= i12 && (i7 >= length || !z11 || z12)) {
                if (i7 >= charArray.length) {
                    if (z11 || !z12) {
                        return false;
                    }
                    return z15;
                }
                char c14 = charArray[i7];
                if (c14 >= '0' && c14 <= '9') {
                    return z15;
                }
                if (c14 != 'e' && c14 != 'E') {
                    if (c14 == '.') {
                        if (z14 || z13) {
                            return false;
                        }
                    } else if (z11 || (c14 != 'd' && c14 != 'D' && c14 != 'f' && c14 != c10)) {
                        if ((c14 == 'l' || c14 == 'L') && z12 && !z13 && !z14) {
                            return z15;
                        }
                    }
                    return z12;
                }
                return false;
            }
            char c15 = charArray[i7];
            if (c15 >= '0' && c15 <= '9') {
                z11 = false;
                z12 = z15;
            } else if (c15 == '.') {
                if (z14 || z13) {
                    break;
                }
                z14 = z15;
            } else if (c15 == 'e' || c15 == 'E') {
                if (z13 || !z12) {
                    return false;
                }
                z11 = z15;
                z13 = z11;
            } else {
                if ((c15 != '+' && c15 != '-') || !z11) {
                    return false;
                }
                z11 = false;
                z12 = false;
            }
            i7++;
            z10 = z15;
            c10 = 'F';
        }
        return false;
    }

    public static boolean isDigits(String str) {
        return StringUtils.isNumeric(str);
    }

    @Deprecated
    public static boolean isNumber(String str) {
        return isCreatable(str);
    }

    public static boolean isParsable(String str) {
        if (StringUtils.isEmpty(str) || str.charAt(str.length() - 1) == '.') {
            return false;
        }
        if (str.charAt(0) != '-') {
            return withDecimalsParsing(str, 0);
        }
        if (str.length() == 1) {
            return false;
        }
        return withDecimalsParsing(str, 1);
    }

    private static boolean isZero(String str, String str2) {
        return isAllZeros(str) && isAllZeros(str2);
    }

    public static byte max(byte b10, byte b11, byte b12) {
        if (b11 > b10) {
            b10 = b11;
        }
        return b12 > b10 ? b12 : b10;
    }

    public static byte min(byte b10, byte b11, byte b12) {
        if (b11 < b10) {
            b10 = b11;
        }
        return b12 < b10 ? b12 : b10;
    }

    public static byte toByte(String str) {
        return toByte(str, (byte) 0);
    }

    public static double toDouble(BigDecimal bigDecimal) {
        return toDouble(bigDecimal, 0.0d);
    }

    public static float toFloat(String str) {
        return toFloat(str, 0.0f);
    }

    public static int toInt(String str) {
        return toInt(str, 0);
    }

    public static long toLong(String str) {
        return toLong(str, 0L);
    }

    public static BigDecimal toScaledBigDecimal(BigDecimal bigDecimal) {
        return toScaledBigDecimal(bigDecimal, INTEGER_TWO.intValue(), RoundingMode.HALF_EVEN);
    }

    public static short toShort(String str) {
        return toShort(str, (short) 0);
    }

    private static void validateArray(Object obj) {
        Objects.requireNonNull(obj, "array");
        Validate.isTrue(Array.getLength(obj) != 0, "Array cannot be empty.", new Object[0]);
    }

    private static boolean withDecimalsParsing(String str, int i7) {
        int i10 = 0;
        while (i7 < str.length()) {
            boolean z10 = str.charAt(i7) == '.';
            if (z10) {
                i10++;
            }
            if (i10 > 1) {
                return false;
            }
            if (!z10 && !Character.isDigit(str.charAt(i7))) {
                return false;
            }
            i7++;
        }
        return true;
    }

    public static int compare(int i7, int i10) {
        if (i7 == i10) {
            return 0;
        }
        return i7 < i10 ? -1 : 1;
    }

    public static int max(int i7, int i10, int i11) {
        if (i10 > i7) {
            i7 = i10;
        }
        return i11 > i7 ? i11 : i7;
    }

    public static int min(int i7, int i10, int i11) {
        if (i10 < i7) {
            i7 = i10;
        }
        return i11 < i7 ? i11 : i7;
    }

    public static byte toByte(String str, byte b10) {
        if (str != null) {
            try {
                return Byte.parseByte(str);
            } catch (NumberFormatException unused) {
            }
        }
        return b10;
    }

    public static double toDouble(BigDecimal bigDecimal, double d) {
        return bigDecimal == null ? d : bigDecimal.doubleValue();
    }

    public static float toFloat(String str, float f2) {
        if (str != null) {
            try {
                return Float.parseFloat(str);
            } catch (NumberFormatException unused) {
            }
        }
        return f2;
    }

    public static int toInt(String str, int i7) {
        if (str != null) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException unused) {
            }
        }
        return i7;
    }

    public static long toLong(String str, long j) {
        if (str != null) {
            try {
                return Long.parseLong(str);
            } catch (NumberFormatException unused) {
            }
        }
        return j;
    }

    public static BigDecimal toScaledBigDecimal(BigDecimal bigDecimal, int i7, RoundingMode roundingMode) {
        if (bigDecimal == null) {
            return BigDecimal.ZERO;
        }
        if (roundingMode == null) {
            roundingMode = RoundingMode.HALF_EVEN;
        }
        return bigDecimal.setScale(i7, roundingMode);
    }

    public static short toShort(String str, short s9) {
        if (str != null) {
            try {
                return Short.parseShort(str);
            } catch (NumberFormatException unused) {
            }
        }
        return s9;
    }

    public static int compare(long j, long j3) {
        if (j == j3) {
            return 0;
        }
        return j < j3 ? -1 : 1;
    }

    public static long max(long j, long j3, long j4) {
        if (j3 > j) {
            j = j3;
        }
        return j4 > j ? j4 : j;
    }

    public static long min(long j, long j3, long j4) {
        if (j3 < j) {
            j = j3;
        }
        return j4 < j ? j4 : j;
    }

    public static double toDouble(String str) {
        return toDouble(str, 0.0d);
    }

    public static int compare(short s9, short s10) {
        if (s9 == s10) {
            return 0;
        }
        return s9 < s10 ? -1 : 1;
    }

    public static short max(short s9, short s10, short s11) {
        if (s10 > s9) {
            s9 = s10;
        }
        return s11 > s9 ? s11 : s9;
    }

    public static short min(short s9, short s10, short s11) {
        if (s10 < s9) {
            s9 = s10;
        }
        return s11 < s9 ? s11 : s9;
    }

    public static double toDouble(String str, double d) {
        if (str != null) {
            try {
                return Double.parseDouble(str);
            } catch (NumberFormatException unused) {
            }
        }
        return d;
    }

    public static byte max(byte... bArr) {
        validateArray(bArr);
        byte b10 = bArr[0];
        for (int i7 = 1; i7 < bArr.length; i7++) {
            byte b11 = bArr[i7];
            if (b11 > b10) {
                b10 = b11;
            }
        }
        return b10;
    }

    public static byte min(byte... bArr) {
        validateArray(bArr);
        byte b10 = bArr[0];
        for (int i7 = 1; i7 < bArr.length; i7++) {
            byte b11 = bArr[i7];
            if (b11 < b10) {
                b10 = b11;
            }
        }
        return b10;
    }

    public static BigDecimal toScaledBigDecimal(Double d) {
        return toScaledBigDecimal(d, INTEGER_TWO.intValue(), RoundingMode.HALF_EVEN);
    }

    public static BigDecimal toScaledBigDecimal(Double d, int i7, RoundingMode roundingMode) {
        if (d == null) {
            return BigDecimal.ZERO;
        }
        return toScaledBigDecimal(BigDecimal.valueOf(d.doubleValue()), i7, roundingMode);
    }

    public static double max(double... dArr) {
        validateArray(dArr);
        double d = dArr[0];
        for (int i7 = 1; i7 < dArr.length; i7++) {
            if (Double.isNaN(dArr[i7])) {
                return Double.NaN;
            }
            double d2 = dArr[i7];
            if (d2 > d) {
                d = d2;
            }
        }
        return d;
    }

    public static double min(double... dArr) {
        validateArray(dArr);
        double d = dArr[0];
        for (int i7 = 1; i7 < dArr.length; i7++) {
            if (Double.isNaN(dArr[i7])) {
                return Double.NaN;
            }
            double d2 = dArr[i7];
            if (d2 < d) {
                d = d2;
            }
        }
        return d;
    }

    public static BigDecimal toScaledBigDecimal(Float f2) {
        return toScaledBigDecimal(f2, INTEGER_TWO.intValue(), RoundingMode.HALF_EVEN);
    }

    public static BigDecimal toScaledBigDecimal(Float f2, int i7, RoundingMode roundingMode) {
        if (f2 == null) {
            return BigDecimal.ZERO;
        }
        return toScaledBigDecimal(BigDecimal.valueOf(f2.floatValue()), i7, roundingMode);
    }

    public static BigDecimal toScaledBigDecimal(String str) {
        return toScaledBigDecimal(str, INTEGER_TWO.intValue(), RoundingMode.HALF_EVEN);
    }

    public static double max(double d, double d2, double d9) {
        return Math.max(Math.max(d, d2), d9);
    }

    public static double min(double d, double d2, double d9) {
        return Math.min(Math.min(d, d2), d9);
    }

    public static BigDecimal toScaledBigDecimal(String str, int i7, RoundingMode roundingMode) {
        if (str == null) {
            return BigDecimal.ZERO;
        }
        return toScaledBigDecimal(createBigDecimal(str), i7, roundingMode);
    }

    public static float max(float... fArr) {
        validateArray(fArr);
        float f2 = fArr[0];
        for (int i7 = 1; i7 < fArr.length; i7++) {
            if (Float.isNaN(fArr[i7])) {
                return Float.NaN;
            }
            float f10 = fArr[i7];
            if (f10 > f2) {
                f2 = f10;
            }
        }
        return f2;
    }

    public static float min(float... fArr) {
        validateArray(fArr);
        float f2 = fArr[0];
        for (int i7 = 1; i7 < fArr.length; i7++) {
            if (Float.isNaN(fArr[i7])) {
                return Float.NaN;
            }
            float f10 = fArr[i7];
            if (f10 < f2) {
                f2 = f10;
            }
        }
        return f2;
    }

    public static float max(float f2, float f10, float f11) {
        return Math.max(Math.max(f2, f10), f11);
    }

    public static float min(float f2, float f10, float f11) {
        return Math.min(Math.min(f2, f10), f11);
    }

    public static int max(int... iArr) {
        validateArray(iArr);
        int i7 = iArr[0];
        for (int i10 = 1; i10 < iArr.length; i10++) {
            int i11 = iArr[i10];
            if (i11 > i7) {
                i7 = i11;
            }
        }
        return i7;
    }

    public static int min(int... iArr) {
        validateArray(iArr);
        int i7 = iArr[0];
        for (int i10 = 1; i10 < iArr.length; i10++) {
            int i11 = iArr[i10];
            if (i11 < i7) {
                i7 = i11;
            }
        }
        return i7;
    }

    public static long max(long... jArr) {
        validateArray(jArr);
        long j = jArr[0];
        for (int i7 = 1; i7 < jArr.length; i7++) {
            long j3 = jArr[i7];
            if (j3 > j) {
                j = j3;
            }
        }
        return j;
    }

    public static long min(long... jArr) {
        validateArray(jArr);
        long j = jArr[0];
        for (int i7 = 1; i7 < jArr.length; i7++) {
            long j3 = jArr[i7];
            if (j3 < j) {
                j = j3;
            }
        }
        return j;
    }

    public static short max(short... sArr) {
        validateArray(sArr);
        short s9 = sArr[0];
        for (int i7 = 1; i7 < sArr.length; i7++) {
            short s10 = sArr[i7];
            if (s10 > s9) {
                s9 = s10;
            }
        }
        return s9;
    }

    public static short min(short... sArr) {
        validateArray(sArr);
        short s9 = sArr[0];
        for (int i7 = 1; i7 < sArr.length; i7++) {
            short s10 = sArr[i7];
            if (s10 < s9) {
                s9 = s10;
            }
        }
        return s9;
    }
}
