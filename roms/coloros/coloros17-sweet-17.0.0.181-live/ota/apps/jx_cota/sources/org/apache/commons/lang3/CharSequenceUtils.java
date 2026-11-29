package org.apache.commons.lang3;

/* JADX INFO: loaded from: classes.dex */
public class CharSequenceUtils {
    private static final int NOT_FOUND = -1;
    static final int TO_STRING_LIMIT = 16;

    private static boolean checkLaterThan1(CharSequence charSequence, CharSequence charSequence2, int i7, int i10) {
        int i11 = 1;
        for (int i12 = i7 - 1; i11 <= i12; i12--) {
            if (charSequence.charAt(i10 + i11) != charSequence2.charAt(i11) || charSequence.charAt(i10 + i12) != charSequence2.charAt(i12)) {
                return false;
            }
            i11++;
        }
        return true;
    }

    public static int indexOf(CharSequence charSequence, CharSequence charSequence2, int i7) {
        if (charSequence instanceof String) {
            return ((String) charSequence).indexOf(charSequence2.toString(), i7);
        }
        if (charSequence instanceof StringBuilder) {
            return ((StringBuilder) charSequence).indexOf(charSequence2.toString(), i7);
        }
        return charSequence instanceof StringBuffer ? ((StringBuffer) charSequence).indexOf(charSequence2.toString(), i7) : charSequence.toString().indexOf(charSequence2.toString(), i7);
    }

    public static int lastIndexOf(CharSequence charSequence, CharSequence charSequence2, int i7) {
        if (charSequence2 != null && charSequence != null) {
            if (charSequence2 instanceof String) {
                if (charSequence instanceof String) {
                    return ((String) charSequence).lastIndexOf((String) charSequence2, i7);
                }
                if (charSequence instanceof StringBuilder) {
                    return ((StringBuilder) charSequence).lastIndexOf((String) charSequence2, i7);
                }
                if (charSequence instanceof StringBuffer) {
                    return ((StringBuffer) charSequence).lastIndexOf((String) charSequence2, i7);
                }
            }
            int length = charSequence.length();
            int length2 = charSequence2.length();
            if (i7 > length) {
                i7 = length;
            }
            if (i7 >= 0 && length2 <= length) {
                if (length2 == 0) {
                    return i7;
                }
                if (length2 <= 16) {
                    if (charSequence instanceof String) {
                        return ((String) charSequence).lastIndexOf(charSequence2.toString(), i7);
                    }
                    if (charSequence instanceof StringBuilder) {
                        return ((StringBuilder) charSequence).lastIndexOf(charSequence2.toString(), i7);
                    }
                    if (charSequence instanceof StringBuffer) {
                        return ((StringBuffer) charSequence).lastIndexOf(charSequence2.toString(), i7);
                    }
                }
                if (i7 + length2 > length) {
                    i7 = length - length2;
                }
                char cCharAt = charSequence2.charAt(0);
                while (true) {
                    if (charSequence.charAt(i7) != cCharAt) {
                        i7--;
                        if (i7 < 0) {
                            return -1;
                        }
                    } else {
                        if (checkLaterThan1(charSequence, charSequence2, length2, i7)) {
                            return i7;
                        }
                        i7--;
                        if (i7 < 0) {
                        }
                    }
                }
            }
        }
        return -1;
    }

    public static boolean regionMatches(CharSequence charSequence, boolean z10, int i7, CharSequence charSequence2, int i10, int i11) {
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            return ((String) charSequence).regionMatches(z10, i7, (String) charSequence2, i10, i11);
        }
        int length = charSequence.length() - i7;
        int length2 = charSequence2.length() - i10;
        if (i7 < 0 || i10 < 0 || i11 < 0 || length < i11 || length2 < i11) {
            return false;
        }
        while (true) {
            int i12 = i11 - 1;
            if (i11 <= 0) {
                return true;
            }
            int i13 = i7 + 1;
            char cCharAt = charSequence.charAt(i7);
            int i14 = i10 + 1;
            char cCharAt2 = charSequence2.charAt(i10);
            if (cCharAt != cCharAt2) {
                if (!z10) {
                    return false;
                }
                char upperCase = Character.toUpperCase(cCharAt);
                char upperCase2 = Character.toUpperCase(cCharAt2);
                if (upperCase != upperCase2 && Character.toLowerCase(upperCase) != Character.toLowerCase(upperCase2)) {
                    return false;
                }
            }
            i7 = i13;
            i11 = i12;
            i10 = i14;
        }
    }

    public static CharSequence subSequence(CharSequence charSequence, int i7) {
        if (charSequence == null) {
            return null;
        }
        return charSequence.subSequence(i7, charSequence.length());
    }

    public static char[] toCharArray(CharSequence charSequence) {
        int length = StringUtils.length(charSequence);
        if (length == 0) {
            return ArrayUtils.EMPTY_CHAR_ARRAY;
        }
        if (charSequence instanceof String) {
            return ((String) charSequence).toCharArray();
        }
        char[] cArr = new char[length];
        for (int i7 = 0; i7 < length; i7++) {
            cArr[i7] = charSequence.charAt(i7);
        }
        return cArr;
    }

    public static int indexOf(CharSequence charSequence, int i7, int i10) {
        if (charSequence instanceof String) {
            return ((String) charSequence).indexOf(i7, i10);
        }
        int length = charSequence.length();
        if (i10 < 0) {
            i10 = 0;
        }
        if (i7 < 65536) {
            while (i10 < length) {
                if (charSequence.charAt(i10) == i7) {
                    return i10;
                }
                i10++;
            }
            return -1;
        }
        if (i7 <= 1114111) {
            char[] chars = Character.toChars(i7);
            while (i10 < length - 1) {
                char cCharAt = charSequence.charAt(i10);
                int i11 = i10 + 1;
                char cCharAt2 = charSequence.charAt(i11);
                if (cCharAt == chars[0] && cCharAt2 == chars[1]) {
                    return i10;
                }
                i10 = i11;
            }
        }
        return -1;
    }

    public static int lastIndexOf(CharSequence charSequence, int i7, int i10) {
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(i7, i10);
        }
        int length = charSequence.length();
        if (i10 < 0) {
            return -1;
        }
        if (i10 >= length) {
            i10 = length - 1;
        }
        if (i7 < 65536) {
            while (i10 >= 0) {
                if (charSequence.charAt(i10) == i7) {
                    return i10;
                }
                i10--;
            }
            return -1;
        }
        if (i7 <= 1114111) {
            char[] chars = Character.toChars(i7);
            if (i10 == length - 1) {
                return -1;
            }
            while (i10 >= 0) {
                char cCharAt = charSequence.charAt(i10);
                char cCharAt2 = charSequence.charAt(i10 + 1);
                if (chars[0] == cCharAt && chars[1] == cCharAt2) {
                    return i10;
                }
                i10--;
            }
        }
        return -1;
    }
}
