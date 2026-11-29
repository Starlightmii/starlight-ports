package org.apache.commons.lang3;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class CharUtils {
    private static final String[] CHAR_STRING_ARRAY;
    public static final char CR = '\r';
    private static final char[] HEX_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final char LF = '\n';
    public static final char NUL = 0;

    static {
        String[] strArr = new String[128];
        CHAR_STRING_ARRAY = strArr;
        ArrayUtils.setAll(strArr, new e());
    }

    public static int compare(char c5, char c10) {
        return c5 - c10;
    }

    public static boolean isAscii(char c5) {
        return c5 < 128;
    }

    public static boolean isAsciiAlpha(char c5) {
        return isAsciiAlphaUpper(c5) || isAsciiAlphaLower(c5);
    }

    public static boolean isAsciiAlphaLower(char c5) {
        return c5 >= 'a' && c5 <= 'z';
    }

    public static boolean isAsciiAlphaUpper(char c5) {
        return c5 >= 'A' && c5 <= 'Z';
    }

    public static boolean isAsciiAlphanumeric(char c5) {
        return isAsciiAlpha(c5) || isAsciiNumeric(c5);
    }

    public static boolean isAsciiControl(char c5) {
        return c5 < ' ' || c5 == 127;
    }

    public static boolean isAsciiNumeric(char c5) {
        return c5 >= '0' && c5 <= '9';
    }

    public static boolean isAsciiPrintable(char c5) {
        return c5 >= ' ' && c5 < 127;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$static$0(int i7) {
        return String.valueOf((char) i7);
    }

    public static char toChar(Character ch) {
        Objects.requireNonNull(ch, "ch");
        return ch.charValue();
    }

    @Deprecated
    public static Character toCharacterObject(char c5) {
        return Character.valueOf(c5);
    }

    public static int toIntValue(char c5) {
        if (isAsciiNumeric(c5)) {
            return c5 - '0';
        }
        throw new IllegalArgumentException("The character " + c5 + " is not in the range '0' - '9'");
    }

    public static String toString(char c5) {
        String[] strArr = CHAR_STRING_ARRAY;
        return c5 < strArr.length ? strArr[c5] : String.valueOf(c5);
    }

    public static String unicodeEscaped(char c5) {
        StringBuilder sb = new StringBuilder("\\u");
        char[] cArr = HEX_DIGITS;
        sb.append(cArr[(c5 >> '\f') & 15]);
        sb.append(cArr[(c5 >> '\b') & 15]);
        sb.append(cArr[(c5 >> 4) & 15]);
        sb.append(cArr[c5 & 15]);
        return sb.toString();
    }

    public static char toChar(Character ch, char c5) {
        return ch != null ? ch.charValue() : c5;
    }

    public static Character toCharacterObject(String str) {
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        return Character.valueOf(str.charAt(0));
    }

    public static String unicodeEscaped(Character ch) {
        if (ch != null) {
            return unicodeEscaped(ch.charValue());
        }
        return null;
    }

    public static char toChar(String str) {
        Validate.notEmpty(str, "The String must not be empty", new Object[0]);
        return str.charAt(0);
    }

    public static int toIntValue(char c5, int i7) {
        return isAsciiNumeric(c5) ? c5 - '0' : i7;
    }

    public static int toIntValue(Character ch) {
        return toIntValue(toChar(ch));
    }

    public static String toString(Character ch) {
        if (ch != null) {
            return toString(ch.charValue());
        }
        return null;
    }

    public static char toChar(String str, char c5) {
        return StringUtils.isEmpty(str) ? c5 : str.charAt(0);
    }

    public static int toIntValue(Character ch, int i7) {
        return ch != null ? toIntValue(ch.charValue(), i7) : i7;
    }
}
