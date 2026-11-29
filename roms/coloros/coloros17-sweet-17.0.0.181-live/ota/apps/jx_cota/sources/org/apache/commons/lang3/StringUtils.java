package org.apache.commons.lang3;

import java.nio.charset.Charset;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.function.Supplier;
import java.util.regex.Pattern;
import org.apache.commons.lang3.function.Suppliers;
import org.apache.commons.lang3.function.ToBooleanBiFunction;
import org.apache.commons.lang3.stream.LangCollectors;

/* JADX INFO: loaded from: classes.dex */
public class StringUtils {
    public static final String CR = "\r";
    public static final String EMPTY = "";
    public static final int INDEX_NOT_FOUND = -1;
    public static final String LF = "\n";
    private static final int PAD_LIMIT = 8192;
    public static final String SPACE = " ";
    private static final Pattern STRIP_ACCENTS_PATTERN = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");

    public static String abbreviate(String str, int i7) {
        return abbreviate(str, "...", 0, i7);
    }

    public static String abbreviateMiddle(String str, String str2, int i7) {
        if (isAnyEmpty(str, str2) || i7 >= str.length() || i7 < str2.length() + 2) {
            return str;
        }
        int length = i7 - str2.length();
        int i10 = length / 2;
        return str.substring(0, (length % 2) + i10) + str2 + str.substring(str.length() - i10);
    }

    private static String appendIfMissing(String str, CharSequence charSequence, boolean z10, CharSequence... charSequenceArr) {
        if (str == null || isEmpty(charSequence) || endsWith(str, charSequence, z10)) {
            return str;
        }
        if (ArrayUtils.isNotEmpty(charSequenceArr)) {
            for (CharSequence charSequence2 : charSequenceArr) {
                if (endsWith(str, charSequence2, z10)) {
                    return str;
                }
            }
        }
        StringBuilder sbA = n.f.a(str);
        sbA.append(charSequence.toString());
        return sbA.toString();
    }

    public static String appendIfMissingIgnoreCase(String str, CharSequence charSequence, CharSequence... charSequenceArr) {
        return appendIfMissing(str, charSequence, true, charSequenceArr);
    }

    public static String capitalize(String str) {
        int iCodePointAt;
        int titleCase;
        int length = length(str);
        if (length == 0 || iCodePointAt == (titleCase = Character.toTitleCase((iCodePointAt = str.codePointAt(0))))) {
            return str;
        }
        int[] iArr = new int[length];
        iArr[0] = titleCase;
        int iCharCount = Character.charCount(iCodePointAt);
        int i7 = 1;
        while (iCharCount < length) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            iArr[i7] = iCodePointAt2;
            iCharCount += Character.charCount(iCodePointAt2);
            i7++;
        }
        return new String(iArr, 0, i7);
    }

    public static String center(String str, int i7) {
        return center(str, i7, ' ');
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003a  */
    public static String chomp(String str) {
        if (isEmpty(str)) {
            return str;
        }
        if (str.length() == 1) {
            char cCharAt = str.charAt(0);
            return (cCharAt == '\r' || cCharAt == '\n') ? "" : str;
        }
        int length = str.length();
        int i7 = length - 1;
        char cCharAt2 = str.charAt(i7);
        if (cCharAt2 == '\n') {
            if (str.charAt(length - 2) == '\r') {
                length -= 2;
            } else {
                length = i7;
            }
        } else if (cCharAt2 == '\r') {
            length = i7;
        }
        return str.substring(0, length);
    }

    public static String chop(String str) {
        if (str == null) {
            return null;
        }
        int length = str.length();
        if (length < 2) {
            return "";
        }
        int i7 = length - 1;
        String strSubstring = str.substring(0, i7);
        if (str.charAt(i7) == '\n') {
            int i10 = length - 2;
            if (strSubstring.charAt(i10) == '\r') {
                return strSubstring.substring(0, i10);
            }
        }
        return strSubstring;
    }

    public static int compare(String str, String str2) {
        return compare(str, str2, true);
    }

    public static int compareIgnoreCase(String str, String str2) {
        return compareIgnoreCase(str, str2, true);
    }

    public static boolean contains(CharSequence charSequence, CharSequence charSequence2) {
        return (charSequence == null || charSequence2 == null || CharSequenceUtils.indexOf(charSequence, charSequence2, 0) < 0) ? false : true;
    }

    public static boolean containsAny(CharSequence charSequence, char... cArr) {
        if (!isEmpty(charSequence) && !ArrayUtils.isEmpty(cArr)) {
            int length = charSequence.length();
            int length2 = cArr.length;
            int i7 = length - 1;
            int i10 = length2 - 1;
            for (int i11 = 0; i11 < length; i11++) {
                char cCharAt = charSequence.charAt(i11);
                for (int i12 = 0; i12 < length2; i12++) {
                    if (cArr[i12] == cCharAt) {
                        if (!Character.isHighSurrogate(cCharAt) || i12 == i10) {
                            return true;
                        }
                        if (i11 < i7 && cArr[i12 + 1] == charSequence.charAt(i11 + 1)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static boolean containsAnyIgnoreCase(CharSequence charSequence, CharSequence... charSequenceArr) {
        return containsAny(new s(1), charSequence, charSequenceArr);
    }

    public static boolean containsIgnoreCase(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence != null && charSequence2 != null) {
            int length = charSequence2.length();
            int length2 = charSequence.length() - length;
            int i7 = 0;
            while (i7 <= length2) {
                CharSequence charSequence3 = charSequence;
                CharSequence charSequence4 = charSequence2;
                if (CharSequenceUtils.regionMatches(charSequence3, true, i7, charSequence4, 0, length)) {
                    return true;
                }
                i7++;
                charSequence = charSequence3;
                charSequence2 = charSequence4;
            }
        }
        return false;
    }

    public static boolean containsNone(CharSequence charSequence, char... cArr) {
        if (charSequence != null && cArr != null) {
            int length = charSequence.length();
            int i7 = length - 1;
            int length2 = cArr.length;
            int i10 = length2 - 1;
            for (int i11 = 0; i11 < length; i11++) {
                char cCharAt = charSequence.charAt(i11);
                for (int i12 = 0; i12 < length2; i12++) {
                    if (cArr[i12] == cCharAt) {
                        if (!Character.isHighSurrogate(cCharAt) || i12 == i10) {
                            return false;
                        }
                        if (i11 < i7 && cArr[i12 + 1] == charSequence.charAt(i11 + 1)) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    public static boolean containsOnly(CharSequence charSequence, char... cArr) {
        if (cArr != null && charSequence != null) {
            if (charSequence.length() == 0) {
                return true;
            }
            if (cArr.length != 0 && indexOfAnyBut(charSequence, cArr) == -1) {
                return true;
            }
        }
        return false;
    }

    public static boolean containsWhitespace(CharSequence charSequence) {
        if (isEmpty(charSequence)) {
            return false;
        }
        int length = charSequence.length();
        for (int i7 = 0; i7 < length; i7++) {
            if (Character.isWhitespace(charSequence.charAt(i7))) {
                return true;
            }
        }
        return false;
    }

    private static void convertRemainingAccentCharacters(StringBuilder sb) {
        for (int i7 = 0; i7 < sb.length(); i7++) {
            if (sb.charAt(i7) == 321) {
                sb.setCharAt(i7, 'L');
            } else if (sb.charAt(i7) == 322) {
                sb.setCharAt(i7, 'l');
            }
        }
    }

    public static int countMatches(CharSequence charSequence, char c5) {
        if (isEmpty(charSequence)) {
            return 0;
        }
        int i7 = 0;
        for (int i10 = 0; i10 < charSequence.length(); i10++) {
            if (c5 == charSequence.charAt(i10)) {
                i7++;
            }
        }
        return i7;
    }

    public static <T extends CharSequence> T defaultIfBlank(T t9, T t10) {
        return isBlank(t9) ? t10 : t9;
    }

    public static <T extends CharSequence> T defaultIfEmpty(T t9, T t10) {
        return isEmpty(t9) ? t10 : t9;
    }

    public static String defaultString(String str) {
        return Objects.toString(str, "");
    }

    public static String deleteWhitespace(String str) {
        if (isEmpty(str)) {
            return str;
        }
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = 0;
        for (int i10 = 0; i10 < length; i10++) {
            if (!Character.isWhitespace(str.charAt(i10))) {
                cArr[i7] = str.charAt(i10);
                i7++;
            }
        }
        if (i7 == length) {
            return str;
        }
        return i7 == 0 ? "" : new String(cArr, 0, i7);
    }

    public static String difference(String str, String str2) {
        if (str == null) {
            return str2;
        }
        if (str2 == null) {
            return str;
        }
        int iIndexOfDifference = indexOfDifference(str, str2);
        return iIndexOfDifference == -1 ? "" : str2.substring(iIndexOfDifference);
    }

    public static boolean endsWith(CharSequence charSequence, CharSequence charSequence2) {
        return endsWith(charSequence, charSequence2, false);
    }

    public static boolean endsWithAny(CharSequence charSequence, CharSequence... charSequenceArr) {
        if (!isEmpty(charSequence) && !ArrayUtils.isEmpty(charSequenceArr)) {
            for (CharSequence charSequence2 : charSequenceArr) {
                if (endsWith(charSequence, charSequence2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean endsWithIgnoreCase(CharSequence charSequence, CharSequence charSequence2) {
        return endsWith(charSequence, charSequence2, true);
    }

    public static boolean equals(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence == charSequence2) {
            return true;
        }
        if (charSequence == null || charSequence2 == null || charSequence.length() != charSequence2.length()) {
            return false;
        }
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            return charSequence.equals(charSequence2);
        }
        int length = charSequence.length();
        for (int i7 = 0; i7 < length; i7++) {
            if (charSequence.charAt(i7) != charSequence2.charAt(i7)) {
                return false;
            }
        }
        return true;
    }

    public static boolean equalsAny(CharSequence charSequence, CharSequence... charSequenceArr) {
        if (ArrayUtils.isNotEmpty(charSequenceArr)) {
            for (CharSequence charSequence2 : charSequenceArr) {
                if (equals(charSequence, charSequence2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean equalsAnyIgnoreCase(CharSequence charSequence, CharSequence... charSequenceArr) {
        if (ArrayUtils.isNotEmpty(charSequenceArr)) {
            for (CharSequence charSequence2 : charSequenceArr) {
                if (equalsIgnoreCase(charSequence, charSequence2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean equalsIgnoreCase(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence == charSequence2) {
            return true;
        }
        if (charSequence == null || charSequence2 == null || charSequence.length() != charSequence2.length()) {
            return false;
        }
        return CharSequenceUtils.regionMatches(charSequence, true, 0, charSequence2, 0, charSequence.length());
    }

    @SafeVarargs
    public static <T extends CharSequence> T firstNonBlank(T... tArr) {
        if (tArr == null) {
            return null;
        }
        for (T t9 : tArr) {
            if (isNotBlank(t9)) {
                return t9;
            }
        }
        return null;
    }

    @SafeVarargs
    public static <T extends CharSequence> T firstNonEmpty(T... tArr) {
        if (tArr == null) {
            return null;
        }
        for (T t9 : tArr) {
            if (isNotEmpty(t9)) {
                return t9;
            }
        }
        return null;
    }

    public static byte[] getBytes(String str, Charset charset) {
        return str == null ? ArrayUtils.EMPTY_BYTE_ARRAY : str.getBytes(Charsets.toCharset(charset));
    }

    public static String getCommonPrefix(String... strArr) {
        if (ArrayUtils.isEmpty(strArr)) {
            return "";
        }
        int iIndexOfDifference = indexOfDifference(strArr);
        if (iIndexOfDifference != -1) {
            return iIndexOfDifference == 0 ? "" : strArr[0].substring(0, iIndexOfDifference);
        }
        String str = strArr[0];
        return str == null ? "" : str;
    }

    public static String getDigits(String str) {
        if (isEmpty(str)) {
            return str;
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder(length);
        for (int i7 = 0; i7 < length; i7++) {
            char cCharAt = str.charAt(i7);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    @Deprecated
    public static int getFuzzyDistance(CharSequence charSequence, CharSequence charSequence2, Locale locale) {
        if (charSequence == null || charSequence2 == null) {
            throw new IllegalArgumentException("Strings must not be null");
        }
        if (locale == null) {
            throw new IllegalArgumentException("Locale must not be null");
        }
        String lowerCase = charSequence.toString().toLowerCase(locale);
        String lowerCase2 = charSequence2.toString().toLowerCase(locale);
        int i7 = Integer.MIN_VALUE;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < lowerCase2.length(); i12++) {
            char cCharAt = lowerCase2.charAt(i12);
            boolean z10 = false;
            while (i11 < lowerCase.length() && !z10) {
                if (cCharAt == lowerCase.charAt(i11)) {
                    int i13 = i10 + 1;
                    if (i7 + 1 == i11) {
                        i13 = i10 + 3;
                    }
                    i10 = i13;
                    z10 = true;
                    i7 = i11;
                }
                i11++;
            }
        }
        return i10;
    }

    public static <T extends CharSequence> T getIfBlank(T t9, Supplier<T> supplier) {
        return isBlank(t9) ? (T) Suppliers.get(supplier) : t9;
    }

    public static <T extends CharSequence> T getIfEmpty(T t9, Supplier<T> supplier) {
        return isEmpty(t9) ? (T) Suppliers.get(supplier) : t9;
    }

    @Deprecated
    public static double getJaroWinklerDistance(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence == null || charSequence2 == null) {
            throw new IllegalArgumentException("Strings must not be null");
        }
        int[] iArrMatches = matches(charSequence, charSequence2);
        double d = iArrMatches[0];
        if (d == 0.0d) {
            return 0.0d;
        }
        double length = (((d - ((double) iArrMatches[1])) / d) + ((d / ((double) charSequence2.length())) + (d / ((double) charSequence.length())))) / 3.0d;
        if (length >= 0.7d) {
            length += (1.0d - length) * Math.min(0.1d, 1.0d / ((double) iArrMatches[3])) * ((double) iArrMatches[2]);
        }
        return Math.round(length * 100.0d) / 100.0d;
    }

    @Deprecated
    public static int getLevenshteinDistance(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence == null || charSequence2 == null) {
            throw new IllegalArgumentException("Strings must not be null");
        }
        int length = charSequence.length();
        int length2 = charSequence2.length();
        if (length == 0) {
            return length2;
        }
        if (length2 == 0) {
            return length;
        }
        if (length > length2) {
            length2 = charSequence.length();
            length = length2;
        } else {
            charSequence2 = charSequence;
            charSequence = charSequence2;
        }
        int[] iArr = new int[length + 1];
        for (int i7 = 0; i7 <= length; i7++) {
            iArr[i7] = i7;
        }
        for (int i10 = 1; i10 <= length2; i10++) {
            int i11 = iArr[0];
            char cCharAt = charSequence.charAt(i10 - 1);
            iArr[0] = i10;
            int i12 = 1;
            while (i12 <= length) {
                int i13 = iArr[i12];
                int i14 = i12 - 1;
                iArr[i12] = Math.min(Math.min(iArr[i14] + 1, iArr[i12] + 1), i11 + (charSequence2.charAt(i14) == cCharAt ? 0 : 1));
                i12++;
                i11 = i13;
            }
        }
        return iArr[length];
    }

    public static int indexOf(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence == null || charSequence2 == null) {
            return -1;
        }
        return CharSequenceUtils.indexOf(charSequence, charSequence2, 0);
    }

    public static int indexOfAny(CharSequence charSequence, char... cArr) {
        if (!isEmpty(charSequence) && !ArrayUtils.isEmpty(cArr)) {
            int length = charSequence.length();
            int i7 = length - 1;
            int length2 = cArr.length;
            int i10 = length2 - 1;
            for (int i11 = 0; i11 < length; i11++) {
                char cCharAt = charSequence.charAt(i11);
                for (int i12 = 0; i12 < length2; i12++) {
                    if (cArr[i12] == cCharAt && (i11 >= i7 || i12 >= i10 || !Character.isHighSurrogate(cCharAt) || cArr[i12 + 1] == charSequence.charAt(i11 + 1))) {
                        return i11;
                    }
                }
            }
        }
        return -1;
    }

    public static int indexOfAnyBut(CharSequence charSequence, char... cArr) {
        if (!isEmpty(charSequence) && !ArrayUtils.isEmpty(cArr)) {
            int length = charSequence.length();
            int i7 = length - 1;
            int length2 = cArr.length;
            int i10 = length2 - 1;
            for (int i11 = 0; i11 < length; i11++) {
                char cCharAt = charSequence.charAt(i11);
                for (int i12 = 0; i12 < length2; i12++) {
                    if (cArr[i12] != cCharAt || (i11 < i7 && i12 < i10 && Character.isHighSurrogate(cCharAt) && cArr[i12 + 1] != charSequence.charAt(i11 + 1))) {
                    }
                }
                return i11;
            }
        }
        return -1;
    }

    public static int indexOfDifference(CharSequence... charSequenceArr) {
        if (ArrayUtils.getLength(charSequenceArr) <= 1) {
            return -1;
        }
        int length = charSequenceArr.length;
        int iMin = Integer.MAX_VALUE;
        boolean z10 = true;
        int iMax = 0;
        boolean z11 = false;
        for (CharSequence charSequence : charSequenceArr) {
            if (charSequence == null) {
                z11 = true;
                iMin = 0;
            } else {
                iMin = Math.min(charSequence.length(), iMin);
                iMax = Math.max(charSequence.length(), iMax);
                z10 = false;
            }
        }
        if (z10 || (iMax == 0 && !z11)) {
            return -1;
        }
        if (iMin == 0) {
            return 0;
        }
        int i7 = -1;
        for (int i10 = 0; i10 < iMin; i10++) {
            char cCharAt = charSequenceArr[0].charAt(i10);
            for (int i11 = 1; i11 < length; i11++) {
                if (charSequenceArr[i11].charAt(i10) != cCharAt) {
                    i7 = i10;
                    break;
                }
            }
            if (i7 != -1) {
                break;
            }
        }
        return (i7 != -1 || iMin == iMax) ? i7 : iMin;
    }

    public static int indexOfIgnoreCase(CharSequence charSequence, CharSequence charSequence2) {
        return indexOfIgnoreCase(charSequence, charSequence2, 0);
    }

    public static boolean isAllBlank(CharSequence... charSequenceArr) {
        if (ArrayUtils.isEmpty(charSequenceArr)) {
            return true;
        }
        for (CharSequence charSequence : charSequenceArr) {
            if (isNotBlank(charSequence)) {
                return false;
            }
        }
        return true;
    }

    public static boolean isAllEmpty(CharSequence... charSequenceArr) {
        if (ArrayUtils.isEmpty(charSequenceArr)) {
            return true;
        }
        for (CharSequence charSequence : charSequenceArr) {
            if (isNotEmpty(charSequence)) {
                return false;
            }
        }
        return true;
    }

    public static boolean isAllLowerCase(CharSequence charSequence) {
        if (isEmpty(charSequence)) {
            return false;
        }
        int length = charSequence.length();
        for (int i7 = 0; i7 < length; i7++) {
            if (!Character.isLowerCase(charSequence.charAt(i7))) {
                return false;
            }
        }
        return true;
    }

    public static boolean isAllUpperCase(CharSequence charSequence) {
        if (isEmpty(charSequence)) {
            return false;
        }
        int length = charSequence.length();
        for (int i7 = 0; i7 < length; i7++) {
            if (!Character.isUpperCase(charSequence.charAt(i7))) {
                return false;
            }
        }
        return true;
    }

    public static boolean isAlpha(CharSequence charSequence) {
        if (isEmpty(charSequence)) {
            return false;
        }
        int length = charSequence.length();
        for (int i7 = 0; i7 < length; i7++) {
            if (!Character.isLetter(charSequence.charAt(i7))) {
                return false;
            }
        }
        return true;
    }

    public static boolean isAlphaSpace(CharSequence charSequence) {
        if (charSequence == null) {
            return false;
        }
        int length = charSequence.length();
        for (int i7 = 0; i7 < length; i7++) {
            char cCharAt = charSequence.charAt(i7);
            if (cCharAt != ' ' && !Character.isLetter(cCharAt)) {
                return false;
            }
        }
        return true;
    }

    public static boolean isAlphanumeric(CharSequence charSequence) {
        if (isEmpty(charSequence)) {
            return false;
        }
        int length = charSequence.length();
        for (int i7 = 0; i7 < length; i7++) {
            if (!Character.isLetterOrDigit(charSequence.charAt(i7))) {
                return false;
            }
        }
        return true;
    }

    public static boolean isAlphanumericSpace(CharSequence charSequence) {
        if (charSequence == null) {
            return false;
        }
        int length = charSequence.length();
        for (int i7 = 0; i7 < length; i7++) {
            char cCharAt = charSequence.charAt(i7);
            if (cCharAt != ' ' && !Character.isLetterOrDigit(cCharAt)) {
                return false;
            }
        }
        return true;
    }

    public static boolean isAnyBlank(CharSequence... charSequenceArr) {
        if (ArrayUtils.isEmpty(charSequenceArr)) {
            return false;
        }
        for (CharSequence charSequence : charSequenceArr) {
            if (isBlank(charSequence)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isAnyEmpty(CharSequence... charSequenceArr) {
        if (ArrayUtils.isEmpty(charSequenceArr)) {
            return false;
        }
        for (CharSequence charSequence : charSequenceArr) {
            if (isEmpty(charSequence)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isAsciiPrintable(CharSequence charSequence) {
        if (charSequence == null) {
            return false;
        }
        int length = charSequence.length();
        for (int i7 = 0; i7 < length; i7++) {
            if (!CharUtils.isAsciiPrintable(charSequence.charAt(i7))) {
                return false;
            }
        }
        return true;
    }

    public static boolean isBlank(CharSequence charSequence) {
        int length = length(charSequence);
        if (length == 0) {
            return true;
        }
        for (int i7 = 0; i7 < length; i7++) {
            if (!Character.isWhitespace(charSequence.charAt(i7))) {
                return false;
            }
        }
        return true;
    }

    public static boolean isEmpty(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    public static boolean isMixedCase(CharSequence charSequence) {
        if (!isEmpty(charSequence) && charSequence.length() != 1) {
            int length = charSequence.length();
            boolean z10 = false;
            boolean z11 = false;
            for (int i7 = 0; i7 < length; i7++) {
                char cCharAt = charSequence.charAt(i7);
                if (Character.isUpperCase(cCharAt)) {
                    z10 = true;
                } else if (Character.isLowerCase(cCharAt)) {
                    z11 = true;
                }
                if (z10 && z11) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isNoneBlank(CharSequence... charSequenceArr) {
        return !isAnyBlank(charSequenceArr);
    }

    public static boolean isNoneEmpty(CharSequence... charSequenceArr) {
        return !isAnyEmpty(charSequenceArr);
    }

    public static boolean isNotBlank(CharSequence charSequence) {
        return !isBlank(charSequence);
    }

    public static boolean isNotEmpty(CharSequence charSequence) {
        return !isEmpty(charSequence);
    }

    public static boolean isNumeric(CharSequence charSequence) {
        if (isEmpty(charSequence)) {
            return false;
        }
        int length = charSequence.length();
        for (int i7 = 0; i7 < length; i7++) {
            if (!Character.isDigit(charSequence.charAt(i7))) {
                return false;
            }
        }
        return true;
    }

    public static boolean isNumericSpace(CharSequence charSequence) {
        if (charSequence == null) {
            return false;
        }
        int length = charSequence.length();
        for (int i7 = 0; i7 < length; i7++) {
            char cCharAt = charSequence.charAt(i7);
            if (cCharAt != ' ' && !Character.isDigit(cCharAt)) {
                return false;
            }
        }
        return true;
    }

    public static boolean isWhitespace(CharSequence charSequence) {
        if (charSequence == null) {
            return false;
        }
        int length = charSequence.length();
        for (int i7 = 0; i7 < length; i7++) {
            if (!Character.isWhitespace(charSequence.charAt(i7))) {
                return false;
            }
        }
        return true;
    }

    public static String join(boolean[] zArr, char c5) {
        if (zArr == null) {
            return null;
        }
        return join(zArr, c5, 0, zArr.length);
    }

    public static String joinWith(String str, Object... objArr) {
        if (objArr != null) {
            return join(objArr, str);
        }
        throw new IllegalArgumentException("Object varargs must not be null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$stripAll$0(String[] strArr, String str, int i7) {
        return strip(strArr[i7], str);
    }

    public static int lastIndexOf(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence == null) {
            return -1;
        }
        return CharSequenceUtils.lastIndexOf(charSequence, charSequence2, charSequence.length());
    }

    public static int lastIndexOfAny(CharSequence charSequence, CharSequence... charSequenceArr) {
        int iLastIndexOf;
        int i7 = -1;
        if (charSequence != null && charSequenceArr != null) {
            for (CharSequence charSequence2 : charSequenceArr) {
                if (charSequence2 != null && (iLastIndexOf = CharSequenceUtils.lastIndexOf(charSequence, charSequence2, charSequence.length())) > i7) {
                    i7 = iLastIndexOf;
                }
            }
        }
        return i7;
    }

    public static int lastIndexOfIgnoreCase(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence == null || charSequence2 == null) {
            return -1;
        }
        return lastIndexOfIgnoreCase(charSequence, charSequence2, charSequence.length());
    }

    public static int lastOrdinalIndexOf(CharSequence charSequence, CharSequence charSequence2, int i7) {
        return ordinalIndexOf(charSequence, charSequence2, i7, true);
    }

    public static String left(String str, int i7) {
        if (str == null) {
            return null;
        }
        if (i7 < 0) {
            return "";
        }
        return str.length() <= i7 ? str : str.substring(0, i7);
    }

    public static String leftPad(String str, int i7) {
        return leftPad(str, i7, ' ');
    }

    public static int length(CharSequence charSequence) {
        if (charSequence == null) {
            return 0;
        }
        return charSequence.length();
    }

    public static String lowerCase(String str) {
        if (str == null) {
            return null;
        }
        return str.toLowerCase();
    }

    private static int[] matches(CharSequence charSequence, CharSequence charSequence2) {
        CharSequence charSequence3;
        CharSequence charSequence4;
        if (charSequence.length() > charSequence2.length()) {
            charSequence4 = charSequence;
            charSequence3 = charSequence2;
        } else {
            charSequence3 = charSequence;
            charSequence4 = charSequence2;
        }
        int iMax = Math.max((charSequence4.length() / 2) - 1, 0);
        int[] iArr = new int[charSequence3.length()];
        Arrays.fill(iArr, -1);
        boolean[] zArr = new boolean[charSequence4.length()];
        int i7 = 0;
        for (int i10 = 0; i10 < charSequence3.length(); i10++) {
            char cCharAt = charSequence3.charAt(i10);
            int iMin = Math.min(i10 + iMax + 1, charSequence4.length());
            for (int iMax2 = Math.max(i10 - iMax, 0); iMax2 < iMin; iMax2++) {
                if (!zArr[iMax2] && cCharAt == charSequence4.charAt(iMax2)) {
                    iArr[i10] = iMax2;
                    zArr[iMax2] = true;
                    i7++;
                    break;
                }
            }
        }
        char[] cArr = new char[i7];
        char[] cArr2 = new char[i7];
        int i11 = 0;
        for (int i12 = 0; i12 < charSequence3.length(); i12++) {
            if (iArr[i12] != -1) {
                cArr[i11] = charSequence3.charAt(i12);
                i11++;
            }
        }
        int i13 = 0;
        for (int i14 = 0; i14 < charSequence4.length(); i14++) {
            if (zArr[i14]) {
                cArr2[i13] = charSequence4.charAt(i14);
                i13++;
            }
        }
        int i15 = 0;
        for (int i16 = 0; i16 < i7; i16++) {
            if (cArr[i16] != cArr2[i16]) {
                i15++;
            }
        }
        int i17 = 0;
        for (int i18 = 0; i18 < charSequence3.length() && charSequence.charAt(i18) == charSequence2.charAt(i18); i18++) {
            i17++;
        }
        return new int[]{i7, i15 / 2, i17, charSequence4.length()};
    }

    public static String mid(String str, int i7, int i10) {
        if (str == null) {
            return null;
        }
        if (i10 < 0 || i7 > str.length()) {
            return "";
        }
        if (i7 < 0) {
            i7 = 0;
        }
        int i11 = i10 + i7;
        return str.length() <= i11 ? str.substring(i7) : str.substring(i7, i11);
    }

    public static String normalizeSpace(String str) {
        if (isEmpty(str)) {
            return str;
        }
        int length = str.length();
        char[] cArr = new char[length];
        boolean z10 = true;
        int i7 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (Character.isWhitespace(cCharAt)) {
                if (i10 == 0 && !z10) {
                    cArr[i7] = SPACE.charAt(0);
                    i7++;
                }
                i10++;
            } else {
                int i12 = i7 + 1;
                if (cCharAt == 160) {
                    cCharAt = ' ';
                }
                cArr[i7] = cCharAt;
                i10 = 0;
                i7 = i12;
                z10 = false;
            }
        }
        if (z10) {
            return "";
        }
        return new String(cArr, 0, i7 - (i10 <= 0 ? 0 : 1)).trim();
    }

    public static int ordinalIndexOf(CharSequence charSequence, CharSequence charSequence2, int i7) {
        return ordinalIndexOf(charSequence, charSequence2, i7, false);
    }

    public static String overlay(String str, String str2, int i7, int i10) {
        if (str == null) {
            return null;
        }
        if (str2 == null) {
            str2 = "";
        }
        int length = str.length();
        if (i7 < 0) {
            i7 = 0;
        }
        if (i7 > length) {
            i7 = length;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        if (i10 <= length) {
            length = i10;
        }
        if (i7 > length) {
            int i11 = length;
            length = i7;
            i7 = i11;
        }
        return str.substring(0, i7) + str2 + str.substring(length);
    }

    private static String prependIfMissing(String str, CharSequence charSequence, boolean z10, CharSequence... charSequenceArr) {
        if (str == null || isEmpty(charSequence) || startsWith(str, charSequence, z10)) {
            return str;
        }
        if (ArrayUtils.isNotEmpty(charSequenceArr)) {
            for (CharSequence charSequence2 : charSequenceArr) {
                if (startsWith(str, charSequence2, z10)) {
                    return str;
                }
            }
        }
        return charSequence.toString() + str;
    }

    public static String prependIfMissingIgnoreCase(String str, CharSequence charSequence, CharSequence... charSequenceArr) {
        return prependIfMissing(str, charSequence, true, charSequenceArr);
    }

    public static String remove(String str, char c5) {
        if (isEmpty(str) || str.indexOf(c5) == -1) {
            return str;
        }
        char[] charArray = str.toCharArray();
        int i7 = 0;
        for (char c10 : charArray) {
            if (c10 != c5) {
                charArray[i7] = c10;
                i7++;
            }
        }
        return new String(charArray, 0, i7);
    }

    @Deprecated
    public static String removeAll(String str, String str2) {
        return RegExUtils.removeAll(str, str2);
    }

    public static String removeEnd(String str, String str2) {
        return (isEmpty(str) || isEmpty(str2) || !str.endsWith(str2)) ? str : str.substring(0, str.length() - str2.length());
    }

    public static String removeEndIgnoreCase(String str, String str2) {
        return (isEmpty(str) || isEmpty(str2) || !endsWithIgnoreCase(str, str2)) ? str : str.substring(0, str.length() - str2.length());
    }

    @Deprecated
    public static String removeFirst(String str, String str2) {
        return replaceFirst(str, str2, "");
    }

    public static String removeIgnoreCase(String str, String str2) {
        return replaceIgnoreCase(str, str2, "", -1);
    }

    @Deprecated
    public static String removePattern(String str, String str2) {
        return RegExUtils.removePattern(str, str2);
    }

    public static String removeStart(String str, char c5) {
        return (!isEmpty(str) && str.charAt(0) == c5) ? str.substring(1) : str;
    }

    public static String removeStartIgnoreCase(String str, String str2) {
        return (str == null || !startsWithIgnoreCase(str, str2)) ? str : str.substring(length(str2));
    }

    public static String repeat(char c5, int i7) {
        if (i7 <= 0) {
            return "";
        }
        char[] cArr = new char[i7];
        Arrays.fill(cArr, c5);
        return new String(cArr);
    }

    public static String replace(String str, String str2, String str3) {
        return replace(str, str2, str3, -1);
    }

    @Deprecated
    public static String replaceAll(String str, String str2, String str3) {
        return RegExUtils.replaceAll(str, str2, str3);
    }

    public static String replaceChars(String str, char c5, char c10) {
        if (str == null) {
            return null;
        }
        return str.replace(c5, c10);
    }

    public static String replaceEach(String str, String[] strArr, String[] strArr2) {
        return replaceEach(str, strArr, strArr2, false, 0);
    }

    public static String replaceEachRepeatedly(String str, String[] strArr, String[] strArr2) {
        return replaceEach(str, strArr, strArr2, true, ArrayUtils.getLength(strArr));
    }

    @Deprecated
    public static String replaceFirst(String str, String str2, String str3) {
        return RegExUtils.replaceFirst(str, str2, str3);
    }

    public static String replaceIgnoreCase(String str, String str2, String str3) {
        return replaceIgnoreCase(str, str2, str3, -1);
    }

    public static String replaceOnce(String str, String str2, String str3) {
        return replace(str, str2, str3, 1);
    }

    public static String replaceOnceIgnoreCase(String str, String str2, String str3) {
        return replaceIgnoreCase(str, str2, str3, 1);
    }

    @Deprecated
    public static String replacePattern(String str, String str2, String str3) {
        return RegExUtils.replacePattern(str, str2, str3);
    }

    public static String reverse(String str) {
        if (str == null) {
            return null;
        }
        return new StringBuilder(str).reverse().toString();
    }

    public static String reverseDelimited(String str, char c5) {
        if (str == null) {
            return null;
        }
        String[] strArrSplit = split(str, c5);
        ArrayUtils.reverse(strArrSplit);
        return join(strArrSplit, c5);
    }

    public static String right(String str, int i7) {
        if (str == null) {
            return null;
        }
        if (i7 < 0) {
            return "";
        }
        return str.length() <= i7 ? str : str.substring(str.length() - i7);
    }

    public static String rightPad(String str, int i7) {
        return rightPad(str, i7, ' ');
    }

    public static String rotate(String str, int i7) {
        int i10;
        if (str == null) {
            return null;
        }
        int length = str.length();
        if (i7 == 0 || length == 0 || (i10 = i7 % length) == 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder(length);
        int i11 = -i10;
        sb.append(substring(str, i11));
        sb.append(substring(str, 0, i11));
        return sb.toString();
    }

    public static String[] split(String str) {
        return split(str, null, -1);
    }

    public static String[] splitByCharacterType(String str) {
        return splitByCharacterType(str, false);
    }

    public static String[] splitByCharacterTypeCamelCase(String str) {
        return splitByCharacterType(str, true);
    }

    public static String[] splitByWholeSeparator(String str, String str2) {
        return splitByWholeSeparatorWorker(str, str2, -1, false);
    }

    public static String[] splitByWholeSeparatorPreserveAllTokens(String str, String str2) {
        return splitByWholeSeparatorWorker(str, str2, -1, true);
    }

    private static String[] splitByWholeSeparatorWorker(String str, String str2, int i7, boolean z10) {
        if (str == null) {
            return null;
        }
        int length = str.length();
        if (length == 0) {
            return ArrayUtils.EMPTY_STRING_ARRAY;
        }
        if (str2 == null || "".equals(str2)) {
            return splitWorker(str, null, i7, z10);
        }
        int length2 = str2.length();
        ArrayList arrayList = new ArrayList();
        int iIndexOf = 0;
        int i10 = 0;
        int i11 = 0;
        while (iIndexOf < length) {
            iIndexOf = str.indexOf(str2, i10);
            if (iIndexOf > -1) {
                if (iIndexOf > i10) {
                    i11++;
                    if (i11 == i7) {
                        arrayList.add(str.substring(i10));
                    } else {
                        arrayList.add(str.substring(i10, iIndexOf));
                    }
                } else if (z10) {
                    i11++;
                    if (i11 == i7) {
                        arrayList.add(str.substring(i10));
                        iIndexOf = length;
                    } else {
                        arrayList.add("");
                    }
                }
                i10 = iIndexOf + length2;
            } else {
                arrayList.add(str.substring(i10));
            }
            iIndexOf = length;
        }
        return (String[]) arrayList.toArray(ArrayUtils.EMPTY_STRING_ARRAY);
    }

    public static String[] splitPreserveAllTokens(String str) {
        return splitWorker(str, null, -1, true);
    }

    private static String[] splitWorker(String str, char c5, boolean z10) {
        if (str == null) {
            return null;
        }
        int length = str.length();
        if (length == 0) {
            return ArrayUtils.EMPTY_STRING_ARRAY;
        }
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        boolean z11 = false;
        boolean z12 = false;
        int i10 = 0;
        while (i7 < length) {
            if (str.charAt(i7) == c5) {
                if (z11 || z10) {
                    arrayList.add(str.substring(i10, i7));
                    z11 = false;
                    z12 = true;
                }
                i10 = i7 + 1;
                i7 = i10;
            } else {
                i7++;
                z12 = false;
                z11 = true;
            }
        }
        if (z11 || (z10 && z12)) {
            arrayList.add(str.substring(i10, i7));
        }
        return (String[]) arrayList.toArray(ArrayUtils.EMPTY_STRING_ARRAY);
    }

    public static boolean startsWith(CharSequence charSequence, CharSequence charSequence2) {
        return startsWith(charSequence, charSequence2, false);
    }

    public static boolean startsWithAny(CharSequence charSequence, CharSequence... charSequenceArr) {
        if (!isEmpty(charSequence) && !ArrayUtils.isEmpty(charSequenceArr)) {
            for (CharSequence charSequence2 : charSequenceArr) {
                if (startsWith(charSequence, charSequence2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean startsWithIgnoreCase(CharSequence charSequence, CharSequence charSequence2) {
        return startsWith(charSequence, charSequence2, true);
    }

    public static String strip(String str) {
        return strip(str, null);
    }

    public static String stripAccents(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(Normalizer.normalize(str, Normalizer.Form.NFD));
        convertRemainingAccentCharacters(sb);
        return STRIP_ACCENTS_PATTERN.matcher(sb).replaceAll("");
    }

    public static String[] stripAll(String... strArr) {
        return stripAll(strArr, null);
    }

    public static String stripEnd(String str, String str2) {
        int length = length(str);
        if (length != 0) {
            if (str2 == null) {
                while (length != 0 && Character.isWhitespace(str.charAt(length - 1))) {
                    length--;
                }
            } else if (!str2.isEmpty()) {
                while (length != 0 && str2.indexOf(str.charAt(length - 1)) != -1) {
                    length--;
                }
            }
            return str.substring(0, length);
        }
        return str;
    }

    public static String stripStart(String str, String str2) {
        int length = length(str);
        if (length != 0) {
            int i7 = 0;
            if (str2 == null) {
                while (i7 != length && Character.isWhitespace(str.charAt(i7))) {
                    i7++;
                }
            } else if (!str2.isEmpty()) {
                while (i7 != length && str2.indexOf(str.charAt(i7)) != -1) {
                    i7++;
                }
            }
            return str.substring(i7);
        }
        return str;
    }

    public static String stripToEmpty(String str) {
        return str == null ? "" : strip(str, null);
    }

    public static String stripToNull(String str) {
        if (str == null) {
            return null;
        }
        String strStrip = strip(str, null);
        if (strStrip.isEmpty()) {
            return null;
        }
        return strStrip;
    }

    public static String substring(String str, int i7) {
        if (str == null) {
            return null;
        }
        if (i7 < 0) {
            i7 += str.length();
        }
        if (i7 < 0) {
            i7 = 0;
        }
        return i7 > str.length() ? "" : str.substring(i7);
    }

    public static String substringAfter(String str, int i7) {
        if (isEmpty(str)) {
            return str;
        }
        int iIndexOf = str.indexOf(i7);
        return iIndexOf == -1 ? "" : str.substring(iIndexOf + 1);
    }

    public static String substringAfterLast(String str, int i7) {
        if (isEmpty(str)) {
            return str;
        }
        int iLastIndexOf = str.lastIndexOf(i7);
        return (iLastIndexOf == -1 || iLastIndexOf == str.length() + (-1)) ? "" : str.substring(iLastIndexOf + 1);
    }

    public static String substringBefore(String str, int i7) {
        int iIndexOf;
        return (isEmpty(str) || (iIndexOf = str.indexOf(i7)) == -1) ? str : str.substring(0, iIndexOf);
    }

    public static String substringBeforeLast(String str, String str2) {
        int iLastIndexOf;
        return (isEmpty(str) || isEmpty(str2) || (iLastIndexOf = str.lastIndexOf(str2)) == -1) ? str : str.substring(0, iLastIndexOf);
    }

    public static String substringBetween(String str, String str2) {
        return substringBetween(str, str2, str2);
    }

    public static String[] substringsBetween(String str, String str2, String str3) {
        int iIndexOf;
        int i7;
        int iIndexOf2;
        if (str == null || isEmpty(str2) || isEmpty(str3)) {
            return null;
        }
        int length = str.length();
        if (length == 0) {
            return ArrayUtils.EMPTY_STRING_ARRAY;
        }
        int length2 = str3.length();
        int length3 = str2.length();
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (i10 < length - length2 && (iIndexOf = str.indexOf(str2, i10)) >= 0 && (iIndexOf2 = str.indexOf(str3, (i7 = iIndexOf + length3))) >= 0) {
            arrayList.add(str.substring(i7, iIndexOf2));
            i10 = iIndexOf2 + length2;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (String[]) arrayList.toArray(ArrayUtils.EMPTY_STRING_ARRAY);
    }

    public static String swapCase(String str) {
        if (isEmpty(str)) {
            return str;
        }
        int length = str.length();
        int[] iArr = new int[length];
        int iCharCount = 0;
        int i7 = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (Character.isUpperCase(iCodePointAt) || Character.isTitleCase(iCodePointAt)) {
                iCodePointAt = Character.toLowerCase(iCodePointAt);
            } else if (Character.isLowerCase(iCodePointAt)) {
                iCodePointAt = Character.toUpperCase(iCodePointAt);
            }
            iArr[i7] = iCodePointAt;
            iCharCount += Character.charCount(iCodePointAt);
            i7++;
        }
        return new String(iArr, 0, i7);
    }

    public static int[] toCodePoints(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        if (charSequence.length() == 0) {
            return ArrayUtils.EMPTY_INT_ARRAY;
        }
        String string = charSequence.toString();
        int iCodePointCount = string.codePointCount(0, string.length());
        int[] iArr = new int[iCodePointCount];
        int iCharCount = 0;
        for (int i7 = 0; i7 < iCodePointCount; i7++) {
            int iCodePointAt = string.codePointAt(iCharCount);
            iArr[i7] = iCodePointAt;
            iCharCount += Character.charCount(iCodePointAt);
        }
        return iArr;
    }

    public static String toEncodedString(byte[] bArr, Charset charset) {
        return new String(bArr, Charsets.toCharset(charset));
    }

    public static String toRootLowerCase(String str) {
        if (str == null) {
            return null;
        }
        return str.toLowerCase(Locale.ROOT);
    }

    public static String toRootUpperCase(String str) {
        if (str == null) {
            return null;
        }
        return str.toUpperCase(Locale.ROOT);
    }

    @Deprecated
    public static String toString(byte[] bArr, String str) {
        return new String(bArr, Charsets.toCharset(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String toStringOrEmpty(Object obj) {
        return Objects.toString(obj, "");
    }

    public static String trim(String str) {
        if (str == null) {
            return null;
        }
        return str.trim();
    }

    public static String trimToEmpty(String str) {
        return str == null ? "" : str.trim();
    }

    public static String trimToNull(String str) {
        String strTrim = trim(str);
        if (isEmpty(strTrim)) {
            return null;
        }
        return strTrim;
    }

    public static String truncate(String str, int i7) {
        return truncate(str, 0, i7);
    }

    public static String uncapitalize(String str) {
        int iCodePointAt;
        int lowerCase;
        int length = length(str);
        if (length == 0 || iCodePointAt == (lowerCase = Character.toLowerCase((iCodePointAt = str.codePointAt(0))))) {
            return str;
        }
        int[] iArr = new int[length];
        iArr[0] = lowerCase;
        int iCharCount = Character.charCount(iCodePointAt);
        int i7 = 1;
        while (iCharCount < length) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            iArr[i7] = iCodePointAt2;
            iCharCount += Character.charCount(iCodePointAt2);
            i7++;
        }
        return new String(iArr, 0, i7);
    }

    public static String unwrap(String str, char c5) {
        return (isEmpty(str) || c5 == 0 || str.length() == 1 || str.charAt(0) != c5 || str.charAt(str.length() - 1) != c5) ? str : okio.a.h(str, 1, 1);
    }

    public static String upperCase(String str) {
        if (str == null) {
            return null;
        }
        return str.toUpperCase();
    }

    public static String valueOf(char[] cArr) {
        if (cArr == null) {
            return null;
        }
        return String.valueOf(cArr);
    }

    public static String wrap(String str, char c5) {
        if (isEmpty(str) || c5 == 0) {
            return str;
        }
        return c5 + str + c5;
    }

    public static String wrapIfMissing(String str, char c5) {
        if (isEmpty(str) || c5 == 0) {
            return str;
        }
        boolean z10 = str.charAt(0) != c5;
        boolean z11 = str.charAt(str.length() - 1) != c5;
        if (!z10 && !z11) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length() + 2);
        if (z10) {
            sb.append(c5);
        }
        sb.append(str);
        if (z11) {
            sb.append(c5);
        }
        return sb.toString();
    }

    public static String abbreviate(String str, int i7, int i10) {
        return abbreviate(str, "...", i7, i10);
    }

    public static String center(String str, int i7, char c5) {
        int length;
        int length2;
        return (str == null || i7 <= 0 || (length2 = i7 - (length = str.length())) <= 0) ? str : rightPad(leftPad(str, (length2 / 2) + length, c5), i7, c5);
    }

    public static int compare(String str, String str2, boolean z10) {
        if (str == str2) {
            return 0;
        }
        if (str == null) {
            return z10 ? -1 : 1;
        }
        if (str2 == null) {
            return z10 ? 1 : -1;
        }
        return str.compareTo(str2);
    }

    public static int compareIgnoreCase(String str, String str2, boolean z10) {
        if (str == str2) {
            return 0;
        }
        if (str == null) {
            return z10 ? -1 : 1;
        }
        if (str2 == null) {
            return z10 ? 1 : -1;
        }
        return str.compareToIgnoreCase(str2);
    }

    public static boolean contains(CharSequence charSequence, int i7) {
        return !isEmpty(charSequence) && CharSequenceUtils.indexOf(charSequence, i7, 0) >= 0;
    }

    @Deprecated
    public static String defaultString(String str, String str2) {
        return Objects.toString(str, str2);
    }

    private static boolean endsWith(CharSequence charSequence, CharSequence charSequence2, boolean z10) {
        if (charSequence == null || charSequence2 == null) {
            return charSequence == charSequence2;
        }
        if (charSequence2.length() > charSequence.length()) {
            return false;
        }
        return CharSequenceUtils.regionMatches(charSequence, z10, charSequence.length() - charSequence2.length(), charSequence2, 0, charSequence2.length());
    }

    public static byte[] getBytes(String str, String str2) {
        return str == null ? ArrayUtils.EMPTY_BYTE_ARRAY : str.getBytes(Charsets.toCharsetName(str2));
    }

    public static int indexOf(CharSequence charSequence, CharSequence charSequence2, int i7) {
        if (charSequence == null || charSequence2 == null) {
            return -1;
        }
        return CharSequenceUtils.indexOf(charSequence, charSequence2, i7);
    }

    public static int indexOfIgnoreCase(CharSequence charSequence, CharSequence charSequence2, int i7) {
        if (charSequence != null && charSequence2 != null) {
            if (i7 < 0) {
                i7 = 0;
            }
            int length = (charSequence.length() - charSequence2.length()) + 1;
            if (i7 > length) {
                return -1;
            }
            if (charSequence2.length() == 0) {
                return i7;
            }
            int i10 = i7;
            while (i10 < length) {
                CharSequence charSequence3 = charSequence;
                CharSequence charSequence4 = charSequence2;
                if (CharSequenceUtils.regionMatches(charSequence3, true, i10, charSequence4, 0, charSequence2.length())) {
                    return i10;
                }
                i10++;
                charSequence = charSequence3;
                charSequence2 = charSequence4;
            }
        }
        return -1;
    }

    public static String join(boolean[] zArr, char c5, int i7, int i10) {
        if (zArr == null) {
            return null;
        }
        if (i10 - i7 <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(((zArr.length * 5) + zArr.length) - 1);
        while (i7 < i10) {
            sb.append(zArr[i7]);
            sb.append(c5);
            i7++;
        }
        return sb.substring(0, sb.length() - 1);
    }

    public static int lastIndexOf(CharSequence charSequence, CharSequence charSequence2, int i7) {
        return CharSequenceUtils.lastIndexOf(charSequence, charSequence2, i7);
    }

    public static int lastIndexOfIgnoreCase(CharSequence charSequence, CharSequence charSequence2, int i7) {
        if (charSequence != null && charSequence2 != null) {
            int length = charSequence2.length();
            int length2 = charSequence.length() - length;
            if (i7 > length2) {
                i7 = length2;
            }
            if (i7 < 0) {
                return -1;
            }
            if (length == 0) {
                return i7;
            }
            int i10 = i7;
            while (i10 >= 0) {
                CharSequence charSequence3 = charSequence;
                CharSequence charSequence4 = charSequence2;
                if (CharSequenceUtils.regionMatches(charSequence3, true, i10, charSequence4, 0, length)) {
                    return i10;
                }
                i10--;
                charSequence = charSequence3;
                charSequence2 = charSequence4;
            }
        }
        return -1;
    }

    public static String leftPad(String str, int i7, char c5) {
        if (str == null) {
            return null;
        }
        int length = i7 - str.length();
        if (length <= 0) {
            return str;
        }
        return length > 8192 ? leftPad(str, i7, String.valueOf(c5)) : repeat(c5, length).concat(str);
    }

    public static String lowerCase(String str, Locale locale) {
        if (str == null) {
            return null;
        }
        return str.toLowerCase(LocaleUtils.toLocale(locale));
    }

    private static int ordinalIndexOf(CharSequence charSequence, CharSequence charSequence2, int i7, boolean z10) {
        int length = -1;
        if (charSequence != null && charSequence2 != null && i7 > 0) {
            int i10 = 0;
            if (charSequence2.length() == 0) {
                if (z10) {
                    return charSequence.length();
                }
                return 0;
            }
            length = z10 ? charSequence.length() : -1;
            do {
                length = z10 ? CharSequenceUtils.lastIndexOf(charSequence, charSequence2, length - 1) : CharSequenceUtils.indexOf(charSequence, charSequence2, length + 1);
                if (length < 0) {
                    break;
                }
                i10++;
            } while (i10 < i7);
        }
        return length;
    }

    public static String replace(String str, String str2, String str3, int i7) {
        return replace(str, str2, str3, i7, false);
    }

    public static String replaceChars(String str, String str2, String str3) {
        if (isEmpty(str) || isEmpty(str2)) {
            return str;
        }
        if (str3 == null) {
            str3 = "";
        }
        int length = str3.length();
        int length2 = str.length();
        StringBuilder sb = new StringBuilder(length2);
        boolean z10 = false;
        for (int i7 = 0; i7 < length2; i7++) {
            char cCharAt = str.charAt(i7);
            int iIndexOf = str2.indexOf(cCharAt);
            if (iIndexOf >= 0) {
                if (iIndexOf < length) {
                    sb.append(str3.charAt(iIndexOf));
                }
                z10 = true;
            } else {
                sb.append(cCharAt);
            }
        }
        return z10 ? sb.toString() : str;
    }

    private static String replaceEach(String str, String[] strArr, String[] strArr2, boolean z10, int i7) {
        String str2;
        int length;
        if (i7 < 0) {
            HashSet hashSet = new HashSet(Arrays.asList(strArr));
            hashSet.retainAll(new HashSet(Arrays.asList(strArr2)));
            if (!hashSet.isEmpty()) {
                throw new IllegalStateException("Aborting to protect against StackOverflowError - output of one loop is the input of another");
            }
        }
        if (!isEmpty(str) && !ArrayUtils.isEmpty(strArr) && !ArrayUtils.isEmpty(strArr2) && (!ArrayUtils.isNotEmpty(strArr) || i7 != -1)) {
            int length2 = strArr.length;
            int length3 = strArr2.length;
            if (length2 != length3) {
                throw new IllegalArgumentException(okio.a.i("Search and Replace array lengths don't match: ", length2, length3, " vs "));
            }
            boolean[] zArr = new boolean[length2];
            int i10 = -1;
            int i11 = -1;
            for (int i12 = 0; i12 < length2; i12++) {
                if (!zArr[i12] && !isEmpty(strArr[i12]) && strArr2[i12] != null) {
                    int iIndexOf = str.indexOf(strArr[i12]);
                    if (iIndexOf == -1) {
                        zArr[i12] = true;
                    } else if (i10 == -1 || iIndexOf < i10) {
                        i11 = i12;
                        i10 = iIndexOf;
                    }
                }
            }
            if (i10 != -1) {
                int i13 = 0;
                for (int i14 = 0; i14 < strArr.length; i14++) {
                    if (strArr[i14] != null && (str2 = strArr2[i14]) != null && (length = str2.length() - strArr[i14].length()) > 0) {
                        i13 += length * 3;
                    }
                }
                StringBuilder sb = new StringBuilder(str.length() + Math.min(i13, str.length() / 5));
                int length4 = 0;
                while (i10 != -1) {
                    while (length4 < i10) {
                        sb.append(str.charAt(length4));
                        length4++;
                    }
                    sb.append(strArr2[i11]);
                    length4 = strArr[i11].length() + i10;
                    i10 = -1;
                    i11 = -1;
                    for (int i15 = 0; i15 < length2; i15++) {
                        if (!zArr[i15] && !isEmpty(strArr[i15]) && strArr2[i15] != null) {
                            int iIndexOf2 = str.indexOf(strArr[i15], length4);
                            if (iIndexOf2 == -1) {
                                zArr[i15] = true;
                            } else if (i10 == -1 || iIndexOf2 < i10) {
                                i11 = i15;
                                i10 = iIndexOf2;
                            }
                        }
                    }
                }
                int length5 = str.length();
                while (length4 < length5) {
                    sb.append(str.charAt(length4));
                    length4++;
                }
                String string = sb.toString();
                return !z10 ? string : replaceEach(string, strArr, strArr2, z10, i7 - 1);
            }
        }
        return str;
    }

    public static String replaceIgnoreCase(String str, String str2, String str3, int i7) {
        return replace(str, str2, str3, i7, true);
    }

    public static String rightPad(String str, int i7, char c5) {
        if (str == null) {
            return null;
        }
        int length = i7 - str.length();
        if (length <= 0) {
            return str;
        }
        return length > 8192 ? rightPad(str, i7, String.valueOf(c5)) : str.concat(repeat(c5, length));
    }

    public static String[] split(String str, char c5) {
        return splitWorker(str, c5, false);
    }

    private static String[] splitByCharacterType(String str, boolean z10) {
        if (str == null) {
            return null;
        }
        if (str.isEmpty()) {
            return ArrayUtils.EMPTY_STRING_ARRAY;
        }
        char[] charArray = str.toCharArray();
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        int type = Character.getType(charArray[0]);
        for (int i10 = 1; i10 < charArray.length; i10++) {
            int type2 = Character.getType(charArray[i10]);
            if (type2 != type) {
                if (z10 && type2 == 2 && type == 1) {
                    int i11 = i10 - 1;
                    if (i11 != i7) {
                        arrayList.add(new String(charArray, i7, i11 - i7));
                        i7 = i11;
                    }
                } else {
                    arrayList.add(new String(charArray, i7, i10 - i7));
                    i7 = i10;
                }
                type = type2;
            }
        }
        arrayList.add(new String(charArray, i7, charArray.length - i7));
        return (String[]) arrayList.toArray(ArrayUtils.EMPTY_STRING_ARRAY);
    }

    public static String[] splitByWholeSeparator(String str, String str2, int i7) {
        return splitByWholeSeparatorWorker(str, str2, i7, false);
    }

    public static String[] splitByWholeSeparatorPreserveAllTokens(String str, String str2, int i7) {
        return splitByWholeSeparatorWorker(str, str2, i7, true);
    }

    public static String[] splitPreserveAllTokens(String str, char c5) {
        return splitWorker(str, c5, true);
    }

    private static boolean startsWith(CharSequence charSequence, CharSequence charSequence2, boolean z10) {
        if (charSequence == null || charSequence2 == null) {
            return charSequence == charSequence2;
        }
        int length = charSequence2.length();
        if (length > charSequence.length()) {
            return false;
        }
        return CharSequenceUtils.regionMatches(charSequence, z10, 0, charSequence2, 0, length);
    }

    public static String strip(String str, String str2) {
        return stripEnd(stripStart(str, str2), str2);
    }

    public static String[] stripAll(String[] strArr, String str) {
        int length = ArrayUtils.getLength(strArr);
        if (length == 0) {
            return strArr;
        }
        String[] strArr2 = new String[length];
        Arrays.setAll(strArr2, new org.apache.commons.compress.harmony.pack200.j(strArr, str, 2));
        return strArr2;
    }

    public static String substringBetween(String str, String str2, String str3) {
        int iIndexOf;
        int iIndexOf2;
        if (!ObjectUtils.allNotNull(str, str2, str3) || (iIndexOf = str.indexOf(str2)) == -1 || (iIndexOf2 = str.indexOf(str3, str2.length() + iIndexOf)) == -1) {
            return null;
        }
        return str.substring(str2.length() + iIndexOf, iIndexOf2);
    }

    public static String truncate(String str, int i7, int i10) {
        if (i7 < 0) {
            throw new IllegalArgumentException("offset cannot be negative");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("maxWith cannot be negative");
        }
        if (str == null) {
            return null;
        }
        if (i7 > str.length()) {
            return "";
        }
        return str.length() > i10 ? str.substring(i7, Math.min(i10 + i7, str.length())) : str.substring(i7);
    }

    public static String upperCase(String str, Locale locale) {
        if (str == null) {
            return null;
        }
        return str.toUpperCase(LocaleUtils.toLocale(locale));
    }

    public static String abbreviate(String str, String str2, int i7) {
        return abbreviate(str, str2, 0, i7);
    }

    public static int indexOf(CharSequence charSequence, int i7) {
        if (isEmpty(charSequence)) {
            return -1;
        }
        return CharSequenceUtils.indexOf(charSequence, i7, 0);
    }

    public static int lastIndexOf(CharSequence charSequence, int i7) {
        if (isEmpty(charSequence)) {
            return -1;
        }
        return CharSequenceUtils.lastIndexOf(charSequence, i7, charSequence.length());
    }

    public static String removeStart(String str, String str2) {
        return (isEmpty(str) || isEmpty(str2) || !str.startsWith(str2)) ? str : str.substring(str2.length());
    }

    private static String replace(String str, String str2, String str3, int i7, boolean z10) {
        if (isEmpty(str) || isEmpty(str2) || str3 == null || i7 == 0) {
            return str;
        }
        if (z10) {
            str2 = str2.toLowerCase();
        }
        int i10 = 0;
        int iIndexOfIgnoreCase = z10 ? indexOfIgnoreCase(str, str2, 0) : indexOf(str, str2, 0);
        if (iIndexOfIgnoreCase == -1) {
            return str;
        }
        int length = str2.length();
        StringBuilder sb = new StringBuilder(str.length() + (Math.max(str3.length() - length, 0) * (i7 < 0 ? 16 : Math.min(i7, 64))));
        while (iIndexOfIgnoreCase != -1) {
            sb.append((CharSequence) str, i10, iIndexOfIgnoreCase);
            sb.append(str3);
            i10 = iIndexOfIgnoreCase + length;
            i7--;
            if (i7 == 0) {
                break;
            }
            iIndexOfIgnoreCase = z10 ? indexOfIgnoreCase(str, str2, i10) : indexOf(str, str2, i10);
        }
        sb.append((CharSequence) str, i10, str.length());
        return sb.toString();
    }

    public static String[] split(String str, String str2) {
        return splitWorker(str, str2, -1, false);
    }

    public static String[] splitPreserveAllTokens(String str, String str2) {
        return splitWorker(str, str2, -1, true);
    }

    public static String wrap(String str, String str2) {
        return (isEmpty(str) || isEmpty(str2)) ? str : str2.concat(str).concat(str2);
    }

    public static String abbreviate(String str, String str2, int i7, int i10) {
        if (isNotEmpty(str) && "".equals(str2) && i10 > 0) {
            return substring(str, 0, i10);
        }
        if (isAnyEmpty(str, str2)) {
            return str;
        }
        int length = str2.length();
        int i11 = length + 1;
        int i12 = length + length + 1;
        if (i10 >= i11) {
            int length2 = str.length();
            if (length2 <= i10) {
                return str;
            }
            if (i7 > length2) {
                i7 = length2;
            }
            int i13 = i10 - length;
            if (length2 - i7 < i13) {
                i7 = length2 - i13;
            }
            if (i7 <= i11) {
                return str.substring(0, i13) + str2;
            }
            if (i10 < i12) {
                throw new IllegalArgumentException(String.format("Minimum abbreviation width with offset is %d", Integer.valueOf(i12)));
            }
            if ((i10 + i7) - length < length2) {
                StringBuilder sbA = n.f.a(str2);
                sbA.append(abbreviate(str.substring(i7), str2, i13));
                return sbA.toString();
            }
            StringBuilder sbA2 = n.f.a(str2);
            sbA2.append(str.substring(length2 - i13));
            return sbA2.toString();
        }
        throw new IllegalArgumentException(String.format("Minimum abbreviation width is %d", Integer.valueOf(i11)));
    }

    public static boolean containsOnly(CharSequence charSequence, String str) {
        if (charSequence == null || str == null) {
            return false;
        }
        return containsOnly(charSequence, str.toCharArray());
    }

    public static int countMatches(CharSequence charSequence, CharSequence charSequence2) {
        int length = 0;
        if (isEmpty(charSequence) || isEmpty(charSequence2)) {
            return 0;
        }
        int i7 = 0;
        while (true) {
            int iIndexOf = CharSequenceUtils.indexOf(charSequence, charSequence2, length);
            if (iIndexOf == -1) {
                return i7;
            }
            i7++;
            length = iIndexOf + charSequence2.length();
        }
    }

    public static String[] split(String str, String str2, int i7) {
        return splitWorker(str, str2, i7, false);
    }

    public static String[] splitPreserveAllTokens(String str, String str2, int i7) {
        return splitWorker(str, str2, i7, true);
    }

    public static String substringBefore(String str, String str2) {
        if (isEmpty(str) || str2 == null) {
            return str;
        }
        if (str2.isEmpty()) {
            return "";
        }
        int iIndexOf = str.indexOf(str2);
        return iIndexOf == -1 ? str : str.substring(0, iIndexOf);
    }

    public static String center(String str, int i7, String str2) {
        if (str == null || i7 <= 0) {
            return str;
        }
        if (isEmpty(str2)) {
            str2 = SPACE;
        }
        int length = str.length();
        int i10 = i7 - length;
        return i10 <= 0 ? str : rightPad(leftPad(str, (i10 / 2) + length, str2), i7, str2);
    }

    public static int indexOf(CharSequence charSequence, int i7, int i10) {
        if (isEmpty(charSequence)) {
            return -1;
        }
        return CharSequenceUtils.indexOf(charSequence, i7, i10);
    }

    public static int lastIndexOf(CharSequence charSequence, int i7, int i10) {
        if (isEmpty(charSequence)) {
            return -1;
        }
        return CharSequenceUtils.lastIndexOf(charSequence, i7, i10);
    }

    public static String leftPad(String str, int i7, String str2) {
        if (str == null) {
            return null;
        }
        if (isEmpty(str2)) {
            str2 = SPACE;
        }
        int length = str2.length();
        int length2 = i7 - str.length();
        if (length2 <= 0) {
            return str;
        }
        if (length == 1 && length2 <= 8192) {
            return leftPad(str, i7, str2.charAt(0));
        }
        if (length2 == length) {
            return str2.concat(str);
        }
        if (length2 < length) {
            return str2.substring(0, length2).concat(str);
        }
        char[] cArr = new char[length2];
        char[] charArray = str2.toCharArray();
        for (int i10 = 0; i10 < length2; i10++) {
            cArr[i10] = charArray[i10 % length];
        }
        return new String(cArr).concat(str);
    }

    public static String repeat(String str, int i7) {
        if (str == null) {
            return null;
        }
        if (i7 <= 0) {
            return "";
        }
        int length = str.length();
        if (i7 == 1 || length == 0) {
            return str;
        }
        if (length == 1 && i7 <= 8192) {
            return repeat(str.charAt(0), i7);
        }
        int i10 = length * i7;
        if (length == 1) {
            return repeat(str.charAt(0), i7);
        }
        if (length != 2) {
            StringBuilder sb = new StringBuilder(i10);
            for (int i11 = 0; i11 < i7; i11++) {
                sb.append(str);
            }
            return sb.toString();
        }
        char cCharAt = str.charAt(0);
        char cCharAt2 = str.charAt(1);
        char[] cArr = new char[i10];
        for (int i12 = (i7 * 2) - 2; i12 >= 0; i12 -= 2) {
            cArr[i12] = cCharAt;
            cArr[i12 + 1] = cCharAt2;
        }
        return new String(cArr);
    }

    public static String rightPad(String str, int i7, String str2) {
        if (str == null) {
            return null;
        }
        if (isEmpty(str2)) {
            str2 = SPACE;
        }
        int length = str2.length();
        int length2 = i7 - str.length();
        if (length2 <= 0) {
            return str;
        }
        if (length == 1 && length2 <= 8192) {
            return rightPad(str, i7, str2.charAt(0));
        }
        if (length2 == length) {
            return str.concat(str2);
        }
        if (length2 < length) {
            return str.concat(str2.substring(0, length2));
        }
        char[] cArr = new char[length2];
        char[] charArray = str2.toCharArray();
        for (int i10 = 0; i10 < length2; i10++) {
            cArr[i10] = charArray[i10 % length];
        }
        return str.concat(new String(cArr));
    }

    public static String substring(String str, int i7, int i10) {
        if (str == null) {
            return null;
        }
        if (i10 < 0) {
            i10 += str.length();
        }
        if (i7 < 0) {
            i7 += str.length();
        }
        if (i10 > str.length()) {
            i10 = str.length();
        }
        if (i7 > i10) {
            return "";
        }
        if (i7 < 0) {
            i7 = 0;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        return str.substring(i7, i10);
    }

    public static String substringAfter(String str, String str2) {
        int iIndexOf;
        if (isEmpty(str)) {
            return str;
        }
        if (str2 == null || (iIndexOf = str.indexOf(str2)) == -1) {
            return "";
        }
        return str.substring(str2.length() + iIndexOf);
    }

    public static String prependIfMissing(String str, CharSequence charSequence, CharSequence... charSequenceArr) {
        return prependIfMissing(str, charSequence, false, charSequenceArr);
    }

    public static String substringAfterLast(String str, String str2) {
        int iLastIndexOf;
        if (isEmpty(str)) {
            return str;
        }
        return (isEmpty(str2) || (iLastIndexOf = str.lastIndexOf(str2)) == -1 || iLastIndexOf == str.length() - str2.length()) ? "" : str.substring(str2.length() + iLastIndexOf);
    }

    public static String unwrap(String str, String str2) {
        return (isEmpty(str) || isEmpty(str2) || str.length() < str2.length() * 2 || !startsWith(str, str2) || !endsWith(str, str2)) ? str : str.substring(str2.length(), str.lastIndexOf(str2));
    }

    public static boolean containsNone(CharSequence charSequence, String str) {
        if (str == null) {
            return true;
        }
        return containsNone(charSequence, str.toCharArray());
    }

    public static String remove(String str, String str2) {
        return (isEmpty(str) || isEmpty(str2)) ? str : replace(str, str2, "", -1);
    }

    public static boolean containsAny(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence2 == null) {
            return false;
        }
        return containsAny(charSequence, CharSequenceUtils.toCharArray(charSequence2));
    }

    public static int indexOfAny(CharSequence charSequence, CharSequence... charSequenceArr) {
        int iIndexOf;
        if (charSequence == null || charSequenceArr == null) {
            return -1;
        }
        int i7 = Integer.MAX_VALUE;
        for (CharSequence charSequence2 : charSequenceArr) {
            if (charSequence2 != null && (iIndexOf = CharSequenceUtils.indexOf(charSequence, charSequence2, 0)) != -1 && iIndexOf < i7) {
                i7 = iIndexOf;
            }
        }
        if (i7 == Integer.MAX_VALUE) {
            return -1;
        }
        return i7;
    }

    public static int indexOfAnyBut(CharSequence charSequence, CharSequence charSequence2) {
        if (!isEmpty(charSequence) && !isEmpty(charSequence2)) {
            int length = charSequence.length();
            int i7 = 0;
            while (i7 < length) {
                char cCharAt = charSequence.charAt(i7);
                boolean z10 = CharSequenceUtils.indexOf(charSequence2, cCharAt, 0) >= 0;
                int i10 = i7 + 1;
                if (i10 < length && Character.isHighSurrogate(cCharAt)) {
                    char cCharAt2 = charSequence.charAt(i10);
                    if (z10 && CharSequenceUtils.indexOf(charSequence2, cCharAt2, 0) < 0) {
                        return i7;
                    }
                    i7 = i10;
                } else {
                    if (!z10) {
                        return i7;
                    }
                    i7 = i10;
                }
            }
        }
        return -1;
    }

    public static int indexOfDifference(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence == charSequence2) {
            return -1;
        }
        int i7 = 0;
        if (charSequence != null && charSequence2 != null) {
            while (i7 < charSequence.length() && i7 < charSequence2.length() && charSequence.charAt(i7) == charSequence2.charAt(i7)) {
                i7++;
            }
            if (i7 >= charSequence2.length() && i7 >= charSequence.length()) {
                return -1;
            }
        }
        return i7;
    }

    public static String join(byte[] bArr, char c5) {
        if (bArr == null) {
            return null;
        }
        return join(bArr, c5, 0, bArr.length);
    }

    private static String[] splitWorker(String str, String str2, int i7, boolean z10) {
        int i10;
        boolean z11;
        boolean z12;
        int i11;
        int i12;
        boolean z13;
        boolean z14;
        int i13;
        if (str == null) {
            return null;
        }
        int length = str.length();
        if (length == 0) {
            return ArrayUtils.EMPTY_STRING_ARRAY;
        }
        ArrayList arrayList = new ArrayList();
        if (str2 == null) {
            i12 = 0;
            z13 = false;
            z14 = false;
            i13 = 0;
            int i14 = 1;
            while (i12 < length) {
                if (Character.isWhitespace(str.charAt(i12))) {
                    if (z13 || z10) {
                        int i15 = i14 + 1;
                        if (i14 == i7) {
                            i12 = length;
                            z14 = false;
                        } else {
                            z14 = true;
                        }
                        arrayList.add(str.substring(i13, i12));
                        i14 = i15;
                        z13 = false;
                    }
                    i13 = i12 + 1;
                    i12 = i13;
                } else {
                    i12++;
                    z14 = false;
                    z13 = true;
                }
            }
        } else {
            if (str2.length() == 1) {
                char cCharAt = str2.charAt(0);
                i10 = 0;
                z11 = false;
                z12 = false;
                i11 = 0;
                int i16 = 1;
                while (i10 < length) {
                    if (str.charAt(i10) == cCharAt) {
                        if (z11 || z10) {
                            int i17 = i16 + 1;
                            if (i16 == i7) {
                                i10 = length;
                                z12 = false;
                            } else {
                                z12 = true;
                            }
                            arrayList.add(str.substring(i11, i10));
                            i16 = i17;
                            z11 = false;
                        }
                        i11 = i10 + 1;
                        i10 = i11;
                    } else {
                        i10++;
                        z12 = false;
                        z11 = true;
                    }
                }
            } else {
                i10 = 0;
                z11 = false;
                z12 = false;
                i11 = 0;
                int i18 = 1;
                while (i10 < length) {
                    if (str2.indexOf(str.charAt(i10)) >= 0) {
                        if (z11 || z10) {
                            int i19 = i18 + 1;
                            if (i18 == i7) {
                                i10 = length;
                                z12 = false;
                            } else {
                                z12 = true;
                            }
                            arrayList.add(str.substring(i11, i10));
                            i18 = i19;
                            z11 = false;
                        }
                        i11 = i10 + 1;
                        i10 = i11;
                    } else {
                        i10++;
                        z12 = false;
                        z11 = true;
                    }
                }
            }
            i12 = i10;
            z13 = z11;
            z14 = z12;
            i13 = i11;
        }
        if (z13 || (z10 && z14)) {
            arrayList.add(str.substring(i13, i12));
        }
        return (String[]) arrayList.toArray(ArrayUtils.EMPTY_STRING_ARRAY);
    }

    @Deprecated
    public static String chomp(String str, String str2) {
        return removeEnd(str, str2);
    }

    public static boolean containsAny(CharSequence charSequence, CharSequence... charSequenceArr) {
        return containsAny(new s(0), charSequence, charSequenceArr);
    }

    public static String join(byte[] bArr, char c5, int i7, int i10) {
        if (bArr == null) {
            return null;
        }
        if (i10 - i7 <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        while (i7 < i10) {
            sb.append((int) bArr[i7]);
            sb.append(c5);
            i7++;
        }
        return sb.substring(0, sb.length() - 1);
    }

    public static String wrapIfMissing(String str, String str2) {
        if (isEmpty(str) || isEmpty(str2)) {
            return str;
        }
        boolean zStartsWith = str.startsWith(str2);
        boolean zEndsWith = str.endsWith(str2);
        if (zStartsWith && zEndsWith) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str2.length() + str2.length() + str.length());
        if (!zStartsWith) {
            sb.append(str2);
        }
        sb.append(str);
        if (!zEndsWith) {
            sb.append(str2);
        }
        return sb.toString();
    }

    public static String appendIfMissing(String str, CharSequence charSequence, CharSequence... charSequenceArr) {
        return appendIfMissing(str, charSequence, false, charSequenceArr);
    }

    private static boolean containsAny(ToBooleanBiFunction<CharSequence, CharSequence> toBooleanBiFunction, CharSequence charSequence, CharSequence... charSequenceArr) {
        if (!isEmpty(charSequence) && !ArrayUtils.isEmpty(charSequenceArr)) {
            for (CharSequence charSequence2 : charSequenceArr) {
                if (toBooleanBiFunction.applyAsBoolean(charSequence, charSequence2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int indexOfAny(CharSequence charSequence, String str) {
        if (isEmpty(charSequence) || isEmpty(str)) {
            return -1;
        }
        return indexOfAny(charSequence, str.toCharArray());
    }

    @Deprecated
    public static int getLevenshteinDistance(CharSequence charSequence, CharSequence charSequence2, int i7) {
        int i10;
        int length;
        CharSequence charSequence3;
        CharSequence charSequence4;
        if (charSequence == null || charSequence2 == null) {
            throw new IllegalArgumentException("Strings must not be null");
        }
        if (i7 >= 0) {
            int length2 = charSequence.length();
            int length3 = charSequence2.length();
            int i11 = -1;
            if (length2 == 0) {
                if (length3 <= i7) {
                    return length3;
                }
                return -1;
            }
            if (length3 == 0) {
                if (length2 <= i7) {
                    return length2;
                }
                return -1;
            }
            if (Math.abs(length2 - length3) > i7) {
                return -1;
            }
            if (length2 > length3) {
                length = charSequence.length();
                i10 = length3;
                charSequence4 = charSequence;
                charSequence3 = charSequence2;
            } else {
                i10 = length2;
                length = length3;
                charSequence3 = charSequence;
                charSequence4 = charSequence2;
            }
            int i12 = i10 + 1;
            int[] iArr = new int[i12];
            int[] iArr2 = new int[i12];
            int i13 = 1;
            int iMin = Math.min(i10, i7) + 1;
            for (int i14 = 0; i14 < iMin; i14++) {
                iArr[i14] = i14;
            }
            Arrays.fill(iArr, iMin, i12, Integer.MAX_VALUE);
            Arrays.fill(iArr2, Integer.MAX_VALUE);
            int i15 = 1;
            while (i15 <= length) {
                char cCharAt = charSequence4.charAt(i15 - 1);
                iArr2[0] = i15;
                int iMax = Math.max(i13, i15 - i7);
                int iMin2 = i15 > Integer.MAX_VALUE - i7 ? i10 : Math.min(i10, i15 + i7);
                if (iMax > iMin2) {
                    return i11;
                }
                if (iMax > i13) {
                    iArr2[iMax - 1] = Integer.MAX_VALUE;
                }
                while (iMax <= iMin2) {
                    int i16 = iMax - 1;
                    int i17 = i11;
                    if (charSequence3.charAt(i16) == cCharAt) {
                        iArr2[iMax] = iArr[i16];
                    } else {
                        iArr2[iMax] = Math.min(Math.min(iArr2[i16], iArr[iMax]), iArr[i16]) + 1;
                    }
                    iMax++;
                    i13 = i13;
                    i11 = i17;
                }
                int i18 = i11;
                i15++;
                int[] iArr3 = iArr2;
                iArr2 = iArr;
                iArr = iArr3;
                i11 = i18;
            }
            int i19 = i11;
            int i20 = iArr[i10];
            return i20 <= i7 ? i20 : i19;
        }
        throw new IllegalArgumentException("Threshold must not be negative");
    }

    public static String join(char[] cArr, char c5) {
        if (cArr == null) {
            return null;
        }
        return join(cArr, c5, 0, cArr.length);
    }

    public static String join(char[] cArr, char c5, int i7, int i10) {
        if (cArr == null) {
            return null;
        }
        if (i10 - i7 <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder((cArr.length * 2) - 1);
        while (i7 < i10) {
            sb.append(cArr[i7]);
            sb.append(c5);
            i7++;
        }
        return sb.substring(0, sb.length() - 1);
    }

    public static String repeat(String str, String str2, int i7) {
        if (str != null && str2 != null) {
            return removeEnd(repeat(str.concat(str2), i7), str2);
        }
        return repeat(str, i7);
    }

    public static String join(double[] dArr, char c5) {
        if (dArr == null) {
            return null;
        }
        return join(dArr, c5, 0, dArr.length);
    }

    public static String join(double[] dArr, char c5, int i7, int i10) {
        if (dArr == null) {
            return null;
        }
        if (i10 - i7 <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        while (i7 < i10) {
            sb.append(dArr[i7]);
            sb.append(c5);
            i7++;
        }
        return sb.substring(0, sb.length() - 1);
    }

    public static String join(float[] fArr, char c5) {
        if (fArr == null) {
            return null;
        }
        return join(fArr, c5, 0, fArr.length);
    }

    public static String join(float[] fArr, char c5, int i7, int i10) {
        if (fArr == null) {
            return null;
        }
        if (i10 - i7 <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        while (i7 < i10) {
            sb.append(fArr[i7]);
            sb.append(c5);
            i7++;
        }
        return sb.substring(0, sb.length() - 1);
    }

    public static String join(int[] iArr, char c5) {
        if (iArr == null) {
            return null;
        }
        return join(iArr, c5, 0, iArr.length);
    }

    public static String join(int[] iArr, char c5, int i7, int i10) {
        if (iArr == null) {
            return null;
        }
        if (i10 - i7 <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        while (i7 < i10) {
            sb.append(iArr[i7]);
            sb.append(c5);
            i7++;
        }
        return sb.substring(0, sb.length() - 1);
    }

    public static String join(Iterable<?> iterable, char c5) {
        if (iterable != null) {
            return join(iterable.iterator(), c5);
        }
        return null;
    }

    public static String join(Iterable<?> iterable, String str) {
        if (iterable != null) {
            return join(iterable.iterator(), str);
        }
        return null;
    }

    public static String join(Iterator<?> it, char c5) {
        if (it == null) {
            return null;
        }
        return !it.hasNext() ? "" : (String) org.apache.commons.lang3.stream.Streams.of(it).collect(LangCollectors.joining(toStringOrEmpty(String.valueOf(c5)), "", "", new b(6)));
    }

    public static String join(Iterator<?> it, String str) {
        if (it == null) {
            return null;
        }
        return !it.hasNext() ? "" : (String) org.apache.commons.lang3.stream.Streams.of(it).collect(LangCollectors.joining(toStringOrEmpty(str), "", "", new b(6)));
    }

    public static String join(List<?> list, char c5, int i7, int i10) {
        if (list == null) {
            return null;
        }
        if (i10 - i7 <= 0) {
            return "";
        }
        return join(list.subList(i7, i10).iterator(), c5);
    }

    public static String join(List<?> list, String str, int i7, int i10) {
        if (list == null) {
            return null;
        }
        if (i10 - i7 <= 0) {
            return "";
        }
        return join(list.subList(i7, i10).iterator(), str);
    }

    public static String join(long[] jArr, char c5) {
        if (jArr == null) {
            return null;
        }
        return join(jArr, c5, 0, jArr.length);
    }

    public static String join(long[] jArr, char c5, int i7, int i10) {
        if (jArr == null) {
            return null;
        }
        if (i10 - i7 <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        while (i7 < i10) {
            sb.append(jArr[i7]);
            sb.append(c5);
            i7++;
        }
        return sb.substring(0, sb.length() - 1);
    }

    public static String join(Object[] objArr, char c5) {
        if (objArr == null) {
            return null;
        }
        return join(objArr, c5, 0, objArr.length);
    }

    public static String join(Object[] objArr, char c5, int i7, int i10) {
        return join(objArr, String.valueOf(c5), i7, i10);
    }

    public static String join(Object[] objArr, String str) {
        if (objArr != null) {
            return join(objArr, toStringOrEmpty(str), 0, objArr.length);
        }
        return null;
    }

    public static String join(Object[] objArr, String str, int i7, int i10) {
        if (objArr != null) {
            return (String) org.apache.commons.lang3.stream.Streams.of(objArr).skip(i7).limit(Math.max(0, i10 - i7)).collect(LangCollectors.joining(str, "", "", new b(6)));
        }
        return null;
    }

    public static String join(short[] sArr, char c5) {
        if (sArr == null) {
            return null;
        }
        return join(sArr, c5, 0, sArr.length);
    }

    public static String join(short[] sArr, char c5, int i7, int i10) {
        if (sArr == null) {
            return null;
        }
        if (i10 - i7 <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        while (i7 < i10) {
            sb.append((int) sArr[i7]);
            sb.append(c5);
            i7++;
        }
        return sb.substring(0, sb.length() - 1);
    }

    @SafeVarargs
    public static <T> String join(T... tArr) {
        return join(tArr, (String) null);
    }
}
