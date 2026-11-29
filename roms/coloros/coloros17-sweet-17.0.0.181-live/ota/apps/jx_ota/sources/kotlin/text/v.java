package kotlin.text;

/* JADX INFO: loaded from: classes2.dex */
public abstract class v extends u {
    public static String M(char[] cArr, int i9, int i10) {
        kotlin.collections.b bVar = kotlin.collections.e.Companion;
        int length = cArr.length;
        bVar.getClass();
        if (i9 < 0 || i10 > length) {
            StringBuilder sbT = androidx.view.e.t("startIndex: ", i9, ", endIndex: ", i10, ", size: ");
            sbT.append(length);
            throw new IndexOutOfBoundsException(sbT.toString());
        }
        if (i9 <= i10) {
            return new String(cArr, i9, i10 - i9);
        }
        throw new IllegalArgumentException(androidx.view.e.g(i9, "startIndex: ", i10, " > endIndex: "));
    }

    public static boolean N(String str, String str2, boolean z10) {
        kotlin.jvm.internal.j.g(str, "<this>");
        return !z10 ? str.endsWith(str2) : P(str.length() - str2.length(), 0, str2.length(), str, str2, true);
    }

    public static boolean O(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equalsIgnoreCase(str2);
    }

    public static final boolean P(int i9, int i10, int i11, String str, String other, boolean z10) {
        kotlin.jvm.internal.j.g(str, "<this>");
        kotlin.jvm.internal.j.g(other, "other");
        return !z10 ? str.regionMatches(i9, other, i10, i11) : str.regionMatches(z10, i9, other, i10, i11);
    }

    public static String Q(int i9, String str) {
        if (i9 < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i9 + '.').toString());
        }
        if (i9 == 0) {
            return "";
        }
        int i10 = 1;
        if (i9 == 1) {
            return str.toString();
        }
        int length = str.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = str.charAt(0);
            char[] cArr = new char[i9];
            for (int i11 = 0; i11 < i9; i11++) {
                cArr[i11] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb2 = new StringBuilder(str.length() * i9);
        if (1 <= i9) {
            while (true) {
                sb2.append((CharSequence) str);
                if (i10 == i9) {
                    break;
                }
                i10++;
            }
        }
        String string = sb2.toString();
        kotlin.jvm.internal.j.d(string);
        return string;
    }

    public static String R(String str, char c, char c4) {
        kotlin.jvm.internal.j.g(str, "<this>");
        String strReplace = str.replace(c, c4);
        kotlin.jvm.internal.j.f(strReplace, "replace(...)");
        return strReplace;
    }

    public static String S(String str, String oldValue, String newValue) {
        kotlin.jvm.internal.j.g(str, "<this>");
        kotlin.jvm.internal.j.g(oldValue, "oldValue");
        kotlin.jvm.internal.j.g(newValue, "newValue");
        int iC0 = o.c0(str, oldValue, 0, false);
        if (iC0 < 0) {
            return str;
        }
        int length = oldValue.length();
        int i9 = length >= 1 ? length : 1;
        int length2 = newValue.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb2 = new StringBuilder(length2);
        int i10 = 0;
        do {
            sb2.append((CharSequence) str, i10, iC0);
            sb2.append(newValue);
            i10 = iC0 + length;
            if (iC0 >= str.length()) {
                break;
            }
            iC0 = o.c0(str, oldValue, iC0 + i9, false);
        } while (iC0 > 0);
        sb2.append((CharSequence) str, i10, str.length());
        String string = sb2.toString();
        kotlin.jvm.internal.j.f(string, "toString(...)");
        return string;
    }

    public static boolean T(int i9, String str, String str2, boolean z10) {
        kotlin.jvm.internal.j.g(str, "<this>");
        return !z10 ? str.startsWith(str2, i9) : P(i9, 0, str2.length(), str, str2, z10);
    }

    public static boolean U(String str, String prefix, boolean z10) {
        kotlin.jvm.internal.j.g(str, "<this>");
        kotlin.jvm.internal.j.g(prefix, "prefix");
        return !z10 ? str.startsWith(prefix) : P(0, 0, prefix.length(), str, prefix, z10);
    }

    public static final Integer V(String str) {
        boolean z10;
        int i9;
        int i10;
        kotlin.jvm.internal.j.g(str, "<this>");
        hg.k.d(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i11 = 0;
        char cCharAt = str.charAt(0);
        int i12 = -2147483647;
        if (kotlin.jvm.internal.j.i(cCharAt, 48) < 0) {
            i9 = 1;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '-') {
                i12 = Integer.MIN_VALUE;
                z10 = true;
            } else {
                if (cCharAt != '+') {
                    return null;
                }
                z10 = false;
            }
        } else {
            z10 = false;
            i9 = 0;
        }
        int i13 = -59652323;
        while (i9 < length) {
            int iDigit = Character.digit((int) str.charAt(i9), 10);
            if (iDigit < 0) {
                return null;
            }
            if ((i11 < i13 && (i13 != -59652323 || i11 < (i13 = i12 / 10))) || (i10 = i11 * 10) < i12 + iDigit) {
                return null;
            }
            i11 = i10 - iDigit;
            i9++;
        }
        return z10 ? Integer.valueOf(i11) : Integer.valueOf(-i11);
    }

    public static Integer W(String str) {
        kotlin.jvm.internal.j.g(str, "<this>");
        return V(str);
    }

    public static Long X(String str) {
        boolean z10;
        kotlin.jvm.internal.j.g(str, "<this>");
        hg.k.d(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i9 = 0;
        char cCharAt = str.charAt(0);
        long j2 = -9223372036854775807L;
        if (kotlin.jvm.internal.j.i(cCharAt, 48) < 0) {
            z10 = true;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '-') {
                j2 = Long.MIN_VALUE;
                i9 = 1;
            } else {
                if (cCharAt != '+') {
                    return null;
                }
                z10 = false;
                i9 = 1;
            }
        } else {
            z10 = false;
        }
        long j3 = -256204778801521550L;
        long j4 = 0;
        long j10 = -256204778801521550L;
        while (i9 < length) {
            int iDigit = Character.digit((int) str.charAt(i9), 10);
            if (iDigit < 0) {
                return null;
            }
            if (j4 < j10) {
                if (j10 != j3) {
                    return null;
                }
                j10 = j2 / ((long) 10);
                if (j4 < j10) {
                    return null;
                }
            }
            long j11 = j4 * ((long) 10);
            long j12 = iDigit;
            if (j11 < j2 + j12) {
                return null;
            }
            j4 = j11 - j12;
            i9++;
            j3 = -256204778801521550L;
        }
        return z10 ? Long.valueOf(j4) : Long.valueOf(-j4);
    }

    public static Short Y(String str) {
        int iIntValue;
        kotlin.jvm.internal.j.g(str, "<this>");
        Integer numV = V(str);
        if (numV == null || (iIntValue = numV.intValue()) < -32768 || iIntValue > 32767) {
            return null;
        }
        return Short.valueOf((short) iIntValue);
    }
}
