package org.apache.commons.io;

import java.io.File;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes.dex */
public class FilenameUtils {
    private static final int BASE_16 = 16;
    private static final String EMPTY_STRING = "";
    public static final char EXTENSION_SEPARATOR = '.';
    private static final int IPV4_MAX_OCTET_VALUE = 255;
    private static final Pattern IPV4_PATTERN;
    private static final int IPV6_MAX_HEX_DIGITS_PER_GROUP = 4;
    private static final int IPV6_MAX_HEX_GROUPS = 8;
    private static final int MAX_UNSIGNED_SHORT = 65535;
    private static final int NOT_FOUND = -1;
    private static final char OTHER_SEPARATOR;
    private static final Pattern REG_NAME_PART_PATTERN;
    private static final char SYSTEM_NAME_SEPARATOR;
    private static final char UNIX_NAME_SEPARATOR = '/';
    private static final char WINDOWS_NAME_SEPARATOR = '\\';
    private static final String[] EMPTY_STRING_ARRAY = new String[0];
    public static final String EXTENSION_SEPARATOR_STR = Character.toString('.');

    static {
        char c5 = File.separatorChar;
        SYSTEM_NAME_SEPARATOR = c5;
        OTHER_SEPARATOR = flipSeparator(c5);
        IPV4_PATTERN = Pattern.compile("^(\\d{1,3})\\.(\\d{1,3})\\.(\\d{1,3})\\.(\\d{1,3})$");
        REG_NAME_PART_PATTERN = Pattern.compile("^[a-zA-Z0-9][a-zA-Z0-9-]*$");
    }

    public static String concat(String str, String str2) {
        int prefixLength = getPrefixLength(str2);
        if (prefixLength < 0) {
            return null;
        }
        if (prefixLength > 0) {
            return normalize(str2);
        }
        if (str == null) {
            return null;
        }
        int length = str.length();
        if (length == 0) {
            return normalize(str2);
        }
        if (isSeparator(str.charAt(length - 1))) {
            return normalize(str + str2);
        }
        return normalize(str + '/' + str2);
    }

    public static boolean directoryContains(String str, String str2) {
        if (isEmpty(str) || isEmpty(str2)) {
            return false;
        }
        IOCase iOCase = IOCase.SYSTEM;
        if (iOCase.checkEquals(str, str2)) {
            return false;
        }
        char separator = toSeparator(str.charAt(0) == '/');
        if (str.charAt(str.length() - 1) != separator) {
            str = str + separator;
        }
        return iOCase.checkStartsWith(str2, str);
    }

    private static String doGetFullPath(String str, boolean z10) {
        int prefixLength;
        if (str == null || (prefixLength = getPrefixLength(str)) < 0) {
            return null;
        }
        if (prefixLength >= str.length()) {
            return z10 ? getPrefix(str) : str;
        }
        int iIndexOfLastSeparator = indexOfLastSeparator(str);
        if (iIndexOfLastSeparator < 0) {
            return str.substring(0, prefixLength);
        }
        int i7 = iIndexOfLastSeparator + (z10 ? 1 : 0);
        if (i7 == 0) {
            i7++;
        }
        return str.substring(0, i7);
    }

    private static String doGetPath(String str, int i7) {
        int prefixLength;
        if (str == null || (prefixLength = getPrefixLength(str)) < 0) {
            return null;
        }
        int iIndexOfLastSeparator = indexOfLastSeparator(str);
        int i10 = i7 + iIndexOfLastSeparator;
        return (prefixLength >= str.length() || iIndexOfLastSeparator < 0 || prefixLength >= i10) ? "" : requireNonNullChars(str.substring(prefixLength, i10));
    }

    private static String doNormalize(String str, char c5, boolean z10) {
        boolean z11;
        if (str == null) {
            return null;
        }
        requireNonNullChars(str);
        int length = str.length();
        if (length == 0) {
            return str;
        }
        int prefixLength = getPrefixLength(str);
        if (prefixLength < 0) {
            return null;
        }
        int i7 = length + 2;
        char[] cArr = new char[i7];
        str.getChars(0, str.length(), cArr, 0);
        char cFlipSeparator = flipSeparator(c5);
        for (int i10 = 0; i10 < i7; i10++) {
            if (cArr[i10] == cFlipSeparator) {
                cArr[i10] = c5;
            }
        }
        if (cArr[length - 1] != c5) {
            cArr[length] = c5;
            length++;
            z11 = false;
        } else {
            z11 = true;
        }
        int i11 = prefixLength != 0 ? prefixLength : 1;
        while (i11 < length) {
            if (cArr[i11] == c5) {
                int i12 = i11 - 1;
                if (cArr[i12] == c5) {
                    System.arraycopy(cArr, i11, cArr, i12, length - i11);
                    length--;
                    i11--;
                }
            }
            i11++;
        }
        int i13 = prefixLength + 1;
        int i14 = i13;
        while (i14 < length) {
            if (cArr[i14] == c5) {
                int i15 = i14 - 1;
                if (cArr[i15] == '.' && (i14 == i13 || cArr[i14 - 2] == c5)) {
                    if (i14 == length - 1) {
                        z11 = true;
                    }
                    System.arraycopy(cArr, i14 + 1, cArr, i15, length - i14);
                    length -= 2;
                    i14--;
                }
            }
            i14++;
        }
        int i16 = prefixLength + 2;
        int i17 = i16;
        while (i17 < length) {
            if (cArr[i17] == c5 && cArr[i17 - 1] == '.' && cArr[i17 - 2] == '.' && (i17 == i16 || cArr[i17 - 3] == c5)) {
                if (i17 == i16) {
                    return null;
                }
                if (i17 == length - 1) {
                    z11 = true;
                }
                int i18 = i17 - 4;
                while (true) {
                    if (i18 < prefixLength) {
                        int i19 = i17 + 1;
                        System.arraycopy(cArr, i19, cArr, prefixLength, length - i17);
                        length -= i19 - prefixLength;
                        i17 = i13;
                        break;
                    }
                    if (cArr[i18] == c5) {
                        int i20 = i18 + 1;
                        System.arraycopy(cArr, i17 + 1, cArr, i20, length - i17);
                        length -= i17 - i18;
                        i17 = i20;
                        break;
                    }
                    i18--;
                }
            }
            i17++;
        }
        if (length <= 0) {
            return "";
        }
        if (length <= prefixLength) {
            return new String(cArr, 0, length);
        }
        return (z11 && z10) ? new String(cArr, 0, length) : new String(cArr, 0, length - 1);
    }

    public static boolean equals(String str, String str2) {
        return equals(str, str2, false, IOCase.SENSITIVE);
    }

    public static boolean equalsNormalized(String str, String str2) {
        return equals(str, str2, true, IOCase.SENSITIVE);
    }

    public static boolean equalsNormalizedOnSystem(String str, String str2) {
        return equals(str, str2, true, IOCase.SYSTEM);
    }

    public static boolean equalsOnSystem(String str, String str2) {
        return equals(str, str2, false, IOCase.SYSTEM);
    }

    public static char flipSeparator(char c5) {
        if (c5 == '/') {
            return '\\';
        }
        if (c5 == '\\') {
            return '/';
        }
        throw new IllegalArgumentException(String.valueOf(c5));
    }

    private static int getAdsCriticalOffset(String str) {
        int iLastIndexOf = str.lastIndexOf(SYSTEM_NAME_SEPARATOR);
        int iLastIndexOf2 = str.lastIndexOf(OTHER_SEPARATOR);
        if (iLastIndexOf != -1) {
            return iLastIndexOf2 == -1 ? iLastIndexOf + 1 : Math.max(iLastIndexOf, iLastIndexOf2) + 1;
        }
        if (iLastIndexOf2 == -1) {
            return 0;
        }
        return iLastIndexOf2 + 1;
    }

    public static String getBaseName(String str) {
        return removeExtension(getName(str));
    }

    public static String getExtension(String str) {
        if (str == null) {
            return null;
        }
        int iIndexOfExtension = indexOfExtension(str);
        return iIndexOfExtension == -1 ? "" : str.substring(iIndexOfExtension + 1);
    }

    public static String getFullPath(String str) {
        return doGetFullPath(str, true);
    }

    public static String getFullPathNoEndSeparator(String str) {
        return doGetFullPath(str, false);
    }

    public static String getName(String str) {
        if (str == null) {
            return null;
        }
        return requireNonNullChars(str).substring(indexOfLastSeparator(str) + 1);
    }

    public static String getPath(String str) {
        return doGetPath(str, 1);
    }

    public static String getPathNoEndSeparator(String str) {
        return doGetPath(str, 0);
    }

    public static String getPrefix(String str) {
        int prefixLength;
        if (str == null || (prefixLength = getPrefixLength(str)) < 0) {
            return null;
        }
        if (prefixLength <= str.length()) {
            return requireNonNullChars(str.substring(0, prefixLength));
        }
        requireNonNullChars(str);
        return str.concat("/");
    }

    public static int getPrefixLength(String str) {
        if (str == null) {
            return -1;
        }
        int length = str.length();
        if (length == 0) {
            return 0;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt == ':') {
            return -1;
        }
        if (length == 1) {
            if (cCharAt == '~') {
                return 2;
            }
            return isSeparator(cCharAt) ? 1 : 0;
        }
        if (cCharAt == '~') {
            int iIndexOf = str.indexOf(47, 1);
            int iIndexOf2 = str.indexOf(92, 1);
            if (iIndexOf == -1 && iIndexOf2 == -1) {
                return length + 1;
            }
            if (iIndexOf == -1) {
                iIndexOf = iIndexOf2;
            }
            if (iIndexOf2 == -1) {
                iIndexOf2 = iIndexOf;
            }
            return Math.min(iIndexOf, iIndexOf2) + 1;
        }
        char cCharAt2 = str.charAt(1);
        if (cCharAt2 == ':') {
            char upperCase = Character.toUpperCase(cCharAt);
            if (upperCase < 'A' || upperCase > 'Z') {
                return upperCase == '/' ? 1 : -1;
            }
            if (length != 2 || FileSystem.getCurrent().supportsDriveLetter()) {
                return (length == 2 || !isSeparator(str.charAt(2))) ? 2 : 3;
            }
            return 0;
        }
        if (!isSeparator(cCharAt) || !isSeparator(cCharAt2)) {
            return isSeparator(cCharAt) ? 1 : 0;
        }
        int iIndexOf3 = str.indexOf(47, 2);
        int iIndexOf4 = str.indexOf(92, 2);
        if ((iIndexOf3 != -1 || iIndexOf4 != -1) && iIndexOf3 != 2 && iIndexOf4 != 2) {
            if (iIndexOf3 == -1) {
                iIndexOf3 = iIndexOf4;
            }
            if (iIndexOf4 == -1) {
                iIndexOf4 = iIndexOf3;
            }
            int iMin = Math.min(iIndexOf3, iIndexOf4);
            int i7 = iMin + 1;
            if (isValidHostName(str.substring(2, iMin))) {
                return i7;
            }
        }
        return -1;
    }

    public static int indexOfExtension(String str) {
        if (str == null) {
            return -1;
        }
        if (isSystemWindows() && str.indexOf(58, getAdsCriticalOffset(str)) != -1) {
            throw new IllegalArgumentException("NTFS ADS separator (':') in file name is forbidden.");
        }
        int iLastIndexOf = str.lastIndexOf(46);
        if (indexOfLastSeparator(str) > iLastIndexOf) {
            return -1;
        }
        return iLastIndexOf;
    }

    public static int indexOfLastSeparator(String str) {
        if (str == null) {
            return -1;
        }
        return Math.max(str.lastIndexOf(47), str.lastIndexOf(92));
    }

    private static boolean isEmpty(String str) {
        return str == null || str.isEmpty();
    }

    public static boolean isExtension(String str, Collection<String> collection) {
        if (str == null) {
            return false;
        }
        requireNonNullChars(str);
        if (collection == null || collection.isEmpty()) {
            return indexOfExtension(str) == -1;
        }
        return collection.contains(getExtension(str));
    }

    private static boolean isIPv4Address(String str) {
        Matcher matcher = IPV4_PATTERN.matcher(str);
        if (!matcher.matches() || matcher.groupCount() != 4) {
            return false;
        }
        for (int i7 = 1; i7 <= 4; i7++) {
            String strGroup = matcher.group(i7);
            if (Integer.parseInt(strGroup) > IPV4_MAX_OCTET_VALUE) {
                return false;
            }
            if (strGroup.length() > 1 && strGroup.startsWith("0")) {
                return false;
            }
        }
        return true;
    }

    private static boolean isIPv6Address(String str) {
        boolean zContains = str.contains("::");
        if (zContains && str.indexOf("::") != str.lastIndexOf("::")) {
            return false;
        }
        if ((str.startsWith(":") && !str.startsWith("::")) || (str.endsWith(":") && !str.endsWith("::"))) {
            return false;
        }
        String[] strArrSplit = str.split(":");
        if (zContains) {
            ArrayList arrayList = new ArrayList(Arrays.asList(strArrSplit));
            if (str.endsWith("::")) {
                arrayList.add("");
            } else if (str.startsWith("::") && !arrayList.isEmpty()) {
                arrayList.remove(0);
            }
            strArrSplit = (String[]) arrayList.toArray(EMPTY_STRING_ARRAY);
        }
        if (strArrSplit.length > 8) {
            return false;
        }
        int i7 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            String str2 = strArrSplit[i11];
            if (str2.isEmpty()) {
                i10++;
                if (i10 > 1) {
                    return false;
                }
            } else {
                if (i11 == strArrSplit.length - 1 && str2.contains(".")) {
                    if (!isIPv4Address(str2)) {
                        return false;
                    }
                    i7 += 2;
                    i10 = 0;
                } else {
                    if (str2.length() > 4) {
                        return false;
                    }
                    try {
                        int i12 = Integer.parseInt(str2, 16);
                        if (i12 < 0 || i12 > 65535) {
                            return false;
                        }
                        i10 = 0;
                    } catch (NumberFormatException unused) {
                    }
                }
            }
            i7++;
        }
        return i7 <= 8 && (i7 >= 8 || zContains);
    }

    private static boolean isRFC3986HostName(String str) {
        String[] strArrSplit = str.split("\\.", -1);
        int i7 = 0;
        while (i7 < strArrSplit.length) {
            if (strArrSplit[i7].isEmpty()) {
                return i7 == strArrSplit.length - 1;
            }
            if (!REG_NAME_PART_PATTERN.matcher(strArrSplit[i7]).matches()) {
                return false;
            }
            i7++;
        }
        return true;
    }

    private static boolean isSeparator(char c5) {
        return c5 == '/' || c5 == '\\';
    }

    public static boolean isSystemWindows() {
        return SYSTEM_NAME_SEPARATOR == '\\';
    }

    private static boolean isValidHostName(String str) {
        return isIPv6Address(str) || isRFC3986HostName(str);
    }

    public static String normalize(String str) {
        return doNormalize(str, SYSTEM_NAME_SEPARATOR, true);
    }

    public static String normalizeNoEndSeparator(String str) {
        return doNormalize(str, SYSTEM_NAME_SEPARATOR, false);
    }

    public static String removeExtension(String str) {
        if (str == null) {
            return null;
        }
        requireNonNullChars(str);
        int iIndexOfExtension = indexOfExtension(str);
        return iIndexOfExtension == -1 ? str : str.substring(0, iIndexOfExtension);
    }

    private static String requireNonNullChars(String str) {
        if (str.indexOf(0) < 0) {
            return str;
        }
        throw new IllegalArgumentException("Null character present in file/path name. There are no known legitimate use cases for such data, but several injection attacks may use it");
    }

    public static String separatorsToSystem(String str) {
        return FileSystem.getCurrent().normalizeSeparators(str);
    }

    public static String separatorsToUnix(String str) {
        return FileSystem.LINUX.normalizeSeparators(str);
    }

    public static String separatorsToWindows(String str) {
        return FileSystem.WINDOWS.normalizeSeparators(str);
    }

    public static String[] splitOnTokens(String str) {
        if (str.indexOf(63) == -1 && str.indexOf(42) == -1) {
            return new String[]{str};
        }
        char[] charArray = str.toCharArray();
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int length = charArray.length;
        int i7 = 0;
        char c5 = 0;
        while (i7 < length) {
            char c10 = charArray[i7];
            if (c10 == '?' || c10 == '*') {
                if (sb.length() != 0) {
                    arrayList.add(sb.toString());
                    sb.setLength(0);
                }
                if (c10 == '?') {
                    arrayList.add("?");
                } else if (c5 != '*') {
                    arrayList.add("*");
                }
            } else {
                sb.append(c10);
            }
            i7++;
            c5 = c10;
        }
        if (sb.length() != 0) {
            arrayList.add(sb.toString());
        }
        return (String[]) arrayList.toArray(EMPTY_STRING_ARRAY);
    }

    private static char toSeparator(boolean z10) {
        return z10 ? '/' : '\\';
    }

    public static boolean wildcardMatch(String str, String str2) {
        return wildcardMatch(str, str2, IOCase.SENSITIVE);
    }

    public static boolean wildcardMatchOnSystem(String str, String str2) {
        return wildcardMatch(str, str2, IOCase.SYSTEM);
    }

    public static boolean equals(String str, String str2, boolean z10, IOCase iOCase) {
        if (str == null || str2 == null) {
            return str == null && str2 == null;
        }
        if (z10 && ((str = normalize(str)) == null || (str2 = normalize(str2)) == null)) {
            return false;
        }
        return IOCase.value(iOCase, IOCase.SENSITIVE).checkEquals(str, str2);
    }

    public static String normalize(String str, boolean z10) {
        return doNormalize(str, toSeparator(z10), true);
    }

    public static String normalizeNoEndSeparator(String str, boolean z10) {
        return doNormalize(str, toSeparator(z10), false);
    }

    public static boolean wildcardMatch(String str, String str2, IOCase iOCase) {
        if (str == null && str2 == null) {
            return true;
        }
        if (str != null && str2 != null) {
            IOCase iOCaseValue = IOCase.value(iOCase, IOCase.SENSITIVE);
            String[] strArrSplitOnTokens = splitOnTokens(str2);
            ArrayDeque arrayDeque = new ArrayDeque(strArrSplitOnTokens.length);
            boolean z10 = false;
            int length = 0;
            int i7 = 0;
            do {
                if (!arrayDeque.isEmpty()) {
                    int[] iArr = (int[]) arrayDeque.pop();
                    i7 = iArr[0];
                    length = iArr[1];
                    z10 = true;
                }
                while (i7 < strArrSplitOnTokens.length) {
                    if (strArrSplitOnTokens[i7].equals("?")) {
                        length++;
                        if (length > str.length()) {
                            break;
                        }
                        z10 = false;
                        i7++;
                    } else {
                        if (strArrSplitOnTokens[i7].equals("*")) {
                            if (i7 == strArrSplitOnTokens.length - 1) {
                                length = str.length();
                            }
                            z10 = true;
                        } else if (z10) {
                            length = iOCaseValue.checkIndexOf(str, length, strArrSplitOnTokens[i7]);
                            if (length == -1) {
                                break;
                            }
                            int iCheckIndexOf = iOCaseValue.checkIndexOf(str, length + 1, strArrSplitOnTokens[i7]);
                            if (iCheckIndexOf >= 0) {
                                arrayDeque.push(new int[]{i7, iCheckIndexOf});
                            }
                            length = strArrSplitOnTokens[i7].length() + length;
                            z10 = false;
                        } else {
                            if (!iOCaseValue.checkRegionMatches(str, length, strArrSplitOnTokens[i7])) {
                                break;
                            }
                            length = strArrSplitOnTokens[i7].length() + length;
                            z10 = false;
                        }
                        i7++;
                    }
                }
                if (i7 == strArrSplitOnTokens.length && length == str.length()) {
                    return true;
                }
            } while (!arrayDeque.isEmpty());
        }
        return false;
    }

    public static boolean isExtension(String str, String str2) {
        if (str == null) {
            return false;
        }
        requireNonNullChars(str);
        if (isEmpty(str2)) {
            return indexOfExtension(str) == -1;
        }
        return getExtension(str).equals(str2);
    }

    public static boolean isExtension(String str, String... strArr) {
        if (str == null) {
            return false;
        }
        requireNonNullChars(str);
        if (strArr == null || strArr.length == 0) {
            return indexOfExtension(str) == -1;
        }
        String extension = getExtension(str);
        Stream streamOf = Stream.of((Object[]) strArr);
        Objects.requireNonNull(extension);
        return streamOf.anyMatch(new org.apache.commons.compress.archivers.zip.d(extension, 1));
    }
}
