package sa;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class m extends l {
    public static String B(char[] cArr, int i7, int i10) {
        x9.b bVar = x9.e.Companion;
        int length = cArr.length;
        bVar.getClass();
        if (i7 < 0 || i10 > length) {
            StringBuilder sbR = a0.c.r("startIndex: ", i7, i10, ", endIndex: ", ", size: ");
            sbR.append(length);
            throw new IndexOutOfBoundsException(sbR.toString());
        }
        if (i7 <= i10) {
            return new String(cArr, i7, i10 - i7);
        }
        throw new IllegalArgumentException(okio.a.i("startIndex: ", i7, i10, " > endIndex: "));
    }

    public static boolean C(String str, String str2, boolean z10) {
        ka.i.e(str, "<this>");
        ka.i.e(str2, "suffix");
        return !z10 ? str.endsWith(str2) : F(str.length() - str2.length(), 0, str2.length(), str, str2, true);
    }

    public static boolean D(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equalsIgnoreCase(str2);
    }

    public static boolean E(CharSequence charSequence) {
        ka.i.e(charSequence, "<this>");
        if (charSequence.length() != 0) {
            Iterable hVar = new pa.h(0, charSequence.length() - 1, 1);
            if (!(hVar instanceof Collection) || !((Collection) hVar).isEmpty()) {
                Iterator it = hVar.iterator();
                while (it.hasNext()) {
                    if (!com.bumptech.glide.c.l(charSequence.charAt(((pa.g) it).a()))) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static final boolean F(int i7, int i10, int i11, String str, String str2, boolean z10) {
        ka.i.e(str, "<this>");
        ka.i.e(str2, "other");
        return !z10 ? str.regionMatches(i7, str2, i10, i11) : str.regionMatches(z10, i7, str2, i10, i11);
    }

    public static String G(String str, char c5, char c10) {
        ka.i.e(str, "<this>");
        String strReplace = str.replace(c5, c10);
        ka.i.d(strReplace, "replace(...)");
        return strReplace;
    }

    public static String H(String str, String str2, String str3) {
        ka.i.e(str, "<this>");
        int iN = e.N(str, str2, 0, false);
        if (iN < 0) {
            return str;
        }
        int length = str2.length();
        int i7 = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        int i10 = 0;
        do {
            sb.append((CharSequence) str, i10, iN);
            sb.append(str3);
            i10 = iN + length;
            if (iN >= str.length()) {
                break;
            }
            iN = e.N(str, str2, iN + i7, false);
        } while (iN > 0);
        sb.append((CharSequence) str, i10, str.length());
        String string = sb.toString();
        ka.i.d(string, "toString(...)");
        return string;
    }

    public static boolean I(String str, int i7, String str2, boolean z10) {
        ka.i.e(str, "<this>");
        return !z10 ? str.startsWith(str2, i7) : F(i7, 0, str2.length(), str, str2, z10);
    }

    public static boolean J(String str, String str2, boolean z10) {
        ka.i.e(str, "<this>");
        ka.i.e(str2, "prefix");
        return !z10 ? str.startsWith(str2) : F(0, 0, str2.length(), str, str2, z10);
    }
}
