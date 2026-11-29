package org.apache.commons.lang3.text;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class WordUtils {
    public static String capitalize(String str) {
        return capitalize(str, null);
    }

    public static String capitalizeFully(String str) {
        return capitalizeFully(str, null);
    }

    public static boolean containsAllWords(CharSequence charSequence, CharSequence... charSequenceArr) {
        if (StringUtils.isEmpty(charSequence) || ArrayUtils.isEmpty(charSequenceArr)) {
            return false;
        }
        for (CharSequence charSequence2 : charSequenceArr) {
            if (StringUtils.isBlank(charSequence2)) {
                return false;
            }
            if (!Pattern.compile(".*\\b" + ((Object) charSequence2) + "\\b.*").matcher(charSequence).matches()) {
                return false;
            }
        }
        return true;
    }

    public static String initials(String str) {
        return initials(str, null);
    }

    private static boolean isDelimiter(char c5, char[] cArr) {
        return cArr == null ? Character.isWhitespace(c5) : ArrayUtils.contains(cArr, c5);
    }

    public static String swapCase(String str) {
        if (StringUtils.isEmpty(str)) {
            return str;
        }
        char[] charArray = str.toCharArray();
        boolean zIsWhitespace = true;
        for (int i7 = 0; i7 < charArray.length; i7++) {
            char c5 = charArray[i7];
            if (Character.isUpperCase(c5) || Character.isTitleCase(c5)) {
                charArray[i7] = Character.toLowerCase(c5);
            } else {
                if (!Character.isLowerCase(c5)) {
                    zIsWhitespace = Character.isWhitespace(c5);
                } else if (zIsWhitespace) {
                    charArray[i7] = Character.toTitleCase(c5);
                } else {
                    charArray[i7] = Character.toUpperCase(c5);
                }
            }
            zIsWhitespace = false;
        }
        return new String(charArray);
    }

    public static String uncapitalize(String str) {
        return uncapitalize(str, null);
    }

    public static String wrap(String str, int i7) {
        return wrap(str, i7, null, false);
    }

    public static String capitalize(String str, char... cArr) {
        int length = cArr == null ? -1 : cArr.length;
        if (StringUtils.isEmpty(str) || length == 0) {
            return str;
        }
        char[] charArray = str.toCharArray();
        boolean z10 = true;
        for (int i7 = 0; i7 < charArray.length; i7++) {
            char c5 = charArray[i7];
            if (isDelimiter(c5, cArr)) {
                z10 = true;
            } else if (z10) {
                charArray[i7] = Character.toTitleCase(c5);
                z10 = false;
            }
        }
        return new String(charArray);
    }

    public static String capitalizeFully(String str, char... cArr) {
        return (StringUtils.isEmpty(str) || (cArr == null ? -1 : cArr.length) == 0) ? str : capitalize(str.toLowerCase(), cArr);
    }

    public static String initials(String str, char... cArr) {
        if (StringUtils.isEmpty(str)) {
            return str;
        }
        if (cArr != null && cArr.length == 0) {
            return "";
        }
        int length = str.length();
        char[] cArr2 = new char[(length / 2) + 1];
        boolean z10 = true;
        int i7 = 0;
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (isDelimiter(cCharAt, cArr)) {
                z10 = true;
            } else if (z10) {
                cArr2[i7] = cCharAt;
                i7++;
                z10 = false;
            }
        }
        return new String(cArr2, 0, i7);
    }

    public static String uncapitalize(String str, char... cArr) {
        int length = cArr == null ? -1 : cArr.length;
        if (StringUtils.isEmpty(str) || length == 0) {
            return str;
        }
        char[] charArray = str.toCharArray();
        boolean z10 = true;
        for (int i7 = 0; i7 < charArray.length; i7++) {
            char c5 = charArray[i7];
            if (isDelimiter(c5, cArr)) {
                z10 = true;
            } else if (z10) {
                charArray[i7] = Character.toLowerCase(c5);
                z10 = false;
            }
        }
        return new String(charArray);
    }

    public static String wrap(String str, int i7, String str2, boolean z10) {
        return wrap(str, i7, str2, z10, StringUtils.SPACE);
    }

    public static String wrap(String str, int i7, String str2, boolean z10, String str3) {
        int iStart;
        if (str == null) {
            return null;
        }
        if (str2 == null) {
            str2 = System.lineSeparator();
        }
        if (i7 < 1) {
            i7 = 1;
        }
        if (StringUtils.isBlank(str3)) {
            str3 = StringUtils.SPACE;
        }
        Pattern patternCompile = Pattern.compile(str3);
        int length = str.length();
        StringBuilder sb = new StringBuilder(length + 32);
        int iEnd = 0;
        while (iEnd < length) {
            int i10 = iEnd + i7;
            Matcher matcher = patternCompile.matcher(str.substring(iEnd, Math.min((int) Math.min(2147483647L, ((long) i10) + 1), length)));
            if (!matcher.find()) {
                iStart = -1;
            } else if (matcher.start() == 0) {
                iEnd += matcher.end();
            } else {
                iStart = matcher.start() + iEnd;
            }
            if (length - iEnd <= i7) {
                break;
            }
            while (matcher.find()) {
                iStart = matcher.start() + iEnd;
            }
            if (iStart >= iEnd) {
                sb.append((CharSequence) str, iEnd, iStart);
                sb.append(str2);
            } else if (z10) {
                sb.append((CharSequence) str, iEnd, i10);
                sb.append(str2);
                iEnd = i10;
            } else {
                Matcher matcher2 = patternCompile.matcher(str.substring(i10));
                if (matcher2.find()) {
                    iStart = matcher2.start() + iEnd + i7;
                }
                if (iStart >= 0) {
                    sb.append((CharSequence) str, iEnd, iStart);
                    sb.append(str2);
                } else {
                    sb.append((CharSequence) str, iEnd, str.length());
                    iEnd = length;
                }
            }
            iEnd = iStart + 1;
        }
        sb.append((CharSequence) str, iEnd, str.length());
        return sb.toString();
    }
}
