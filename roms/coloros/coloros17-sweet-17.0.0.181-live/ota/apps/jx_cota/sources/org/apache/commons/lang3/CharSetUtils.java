package org.apache.commons.lang3;

/* JADX INFO: loaded from: classes.dex */
public class CharSetUtils {
    public static boolean containsAny(String str, String... strArr) {
        if (!StringUtils.isEmpty(str) && !deepEmpty(strArr)) {
            CharSet charSet = CharSet.getInstance(strArr);
            for (char c5 : str.toCharArray()) {
                if (charSet.contains(c5)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int count(String str, String... strArr) {
        if (StringUtils.isEmpty(str) || deepEmpty(strArr)) {
            return 0;
        }
        CharSet charSet = CharSet.getInstance(strArr);
        int i7 = 0;
        for (char c5 : str.toCharArray()) {
            if (charSet.contains(c5)) {
                i7++;
            }
        }
        return i7;
    }

    private static boolean deepEmpty(String[] strArr) {
        return org.apache.commons.lang3.stream.Streams.of(strArr).allMatch(new a(1));
    }

    public static String delete(String str, String... strArr) {
        return (StringUtils.isEmpty(str) || deepEmpty(strArr)) ? str : modify(str, strArr, false);
    }

    public static String keep(String str, String... strArr) {
        if (str == null) {
            return null;
        }
        return (str.isEmpty() || deepEmpty(strArr)) ? "" : modify(str, strArr, true);
    }

    private static String modify(String str, String[] strArr, boolean z10) {
        CharSet charSet = CharSet.getInstance(strArr);
        StringBuilder sb = new StringBuilder(str.length());
        for (char c5 : str.toCharArray()) {
            if (charSet.contains(c5) == z10) {
                sb.append(c5);
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004e A[PHI: r5
      0x004e: PHI (r5v2 java.lang.Character) = (r5v1 java.lang.Character), (r5v4 java.lang.Character), (r5v1 java.lang.Character) binds: [B:10:0x002c, B:21:0x004a, B:17:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    public static String squeeze(String str, String... strArr) {
        if (StringUtils.isEmpty(str) || deepEmpty(strArr)) {
            return str;
        }
        CharSet charSet = CharSet.getInstance(strArr);
        StringBuilder sb = new StringBuilder(str.length());
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        char c5 = charArray[0];
        sb.append(c5);
        Character chValueOf = null;
        Character chValueOf2 = null;
        for (int i7 = 1; i7 < length; i7++) {
            char c10 = charArray[i7];
            if (c10 != c5) {
                sb.append(c10);
                c5 = c10;
            } else if (chValueOf == null || c10 != chValueOf.charValue()) {
                if (chValueOf2 != null && c10 == chValueOf2.charValue()) {
                    sb.append(c10);
                    c5 = c10;
                } else if (charSet.contains(c10)) {
                    chValueOf = Character.valueOf(c10);
                } else {
                    chValueOf2 = Character.valueOf(c10);
                    sb.append(c10);
                    c5 = c10;
                }
            }
        }
        return sb.toString();
    }
}
