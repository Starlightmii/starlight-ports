package sa;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class e extends m {
    public static boolean K(CharSequence charSequence, char c5) {
        ka.i.e(charSequence, "<this>");
        return O(charSequence, c5, 0, 2) >= 0;
    }

    public static boolean L(String str, String str2) {
        ka.i.e(str, "<this>");
        return P(str, str2, 0, 2) >= 0;
    }

    public static int M(CharSequence charSequence) {
        ka.i.e(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int N(CharSequence charSequence, String str, int i7, boolean z10) {
        ka.i.e(charSequence, "<this>");
        ka.i.e(str, "string");
        if (!z10 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(str, i7);
        }
        int length = charSequence.length();
        if (i7 < 0) {
            i7 = 0;
        }
        int length2 = charSequence.length();
        if (length > length2) {
            length = length2;
        }
        pa.h hVar = new pa.h(i7, length, 1);
        boolean z11 = charSequence instanceof String;
        int i10 = hVar.f8307c;
        int i11 = hVar.f8306b;
        int i12 = hVar.f8305a;
        if (!z11 || str == null) {
            boolean z12 = z10;
            if ((i10 <= 0 || i12 > i11) && (i10 >= 0 || i11 > i12)) {
                return -1;
            }
            while (true) {
                CharSequence charSequence2 = charSequence;
                boolean z13 = z12;
                z12 = z13;
                if (U(str, 0, charSequence2, i12, str.length(), z13)) {
                    return i12;
                }
                if (i12 == i11) {
                    return -1;
                }
                i12 += i10;
                charSequence = charSequence2;
            }
        } else {
            if ((i10 <= 0 || i12 > i11) && (i10 >= 0 || i11 > i12)) {
                return -1;
            }
            int i13 = i12;
            while (true) {
                String str2 = str;
                boolean z14 = z10;
                if (m.F(0, i13, str.length(), str2, (String) charSequence, z14)) {
                    return i13;
                }
                if (i13 == i11) {
                    return -1;
                }
                i13 += i10;
                str = str2;
                z10 = z14;
            }
        }
    }

    public static int O(CharSequence charSequence, char c5, int i7, int i10) {
        if ((i10 & 2) != 0) {
            i7 = 0;
        }
        ka.i.e(charSequence, "<this>");
        return !(charSequence instanceof String) ? Q(charSequence, new char[]{c5}, i7, false) : ((String) charSequence).indexOf(c5, i7);
    }

    public static /* synthetic */ int P(CharSequence charSequence, String str, int i7, int i10) {
        if ((i10 & 2) != 0) {
            i7 = 0;
        }
        return N(charSequence, str, i7, false);
    }

    public static final int Q(CharSequence charSequence, char[] cArr, int i7, boolean z10) {
        ka.i.e(charSequence, "<this>");
        if (!z10 && cArr.length == 1 && (charSequence instanceof String)) {
            int length = cArr.length;
            if (length == 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            if (length != 1) {
                throw new IllegalArgumentException("Array has more than one element.");
            }
            return ((String) charSequence).indexOf(cArr[0], i7);
        }
        if (i7 < 0) {
            i7 = 0;
        }
        pa.g it = new pa.h(i7, M(charSequence), 1).iterator();
        while (it.f8310c) {
            int iA = it.a();
            char cCharAt = charSequence.charAt(iA);
            for (char c5 : cArr) {
                if (com.bumptech.glide.c.d(c5, cCharAt, z10)) {
                    return iA;
                }
            }
        }
        return -1;
    }

    public static int R(String str, char c5, int i7, int i10) {
        if ((i10 & 2) != 0) {
            i7 = M(str);
        }
        ka.i.e(str, "<this>");
        return str.lastIndexOf(c5, i7);
    }

    public static final List S(String str) {
        ka.i.e(str, "<this>");
        return ra.g.p(new ra.l(T(str, new String[]{"\r\n", StringUtils.LF, StringUtils.CR}), new kotlinx.coroutines.sync.h(1, str)));
    }

    public static ra.l T(String str, String[] strArr) {
        return new ra.l(str, new n(1, x9.j.z(strArr)));
    }

    public static final boolean U(String str, int i7, CharSequence charSequence, int i10, int i11, boolean z10) {
        ka.i.e(str, "<this>");
        ka.i.e(charSequence, "other");
        if (i10 >= 0 && i7 >= 0 && i7 <= str.length() - i11 && i10 <= charSequence.length() - i11) {
            for (int i12 = 0; i12 < i11; i12++) {
                if (com.bumptech.glide.c.d(str.charAt(i7 + i12), charSequence.charAt(i10 + i12), z10)) {
                }
            }
            return true;
        }
        return false;
    }

    public static String V(String str, String str2) {
        ka.i.e(str, "<this>");
        ka.i.e(str2, "prefix");
        if (!Z(str, str2)) {
            return str;
        }
        String strSubstring = str.substring(str2.length());
        ka.i.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final List W(String str, String str2) {
        int iN = N(str, str2, 0, false);
        if (iN == -1) {
            return t2.d.n(str.toString());
        }
        ArrayList arrayList = new ArrayList(10);
        int length = 0;
        do {
            arrayList.add(str.subSequence(length, iN).toString());
            length = str2.length() + iN;
            iN = N(str, str2, length, false);
        } while (iN != -1);
        arrayList.add(str.subSequence(length, str.length()).toString());
        return arrayList;
    }

    public static List X(String str, char[] cArr) {
        ka.i.e(str, "<this>");
        if (cArr.length == 1) {
            return W(str, String.valueOf(cArr[0]));
        }
        ra.j jVar = new ra.j(new ra.l(str, new n(0, cArr)));
        ArrayList arrayList = new ArrayList(x9.n.y(jVar));
        Iterator it = jVar.iterator();
        while (true) {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                return arrayList;
            }
            arrayList.add(a0(str, (pa.h) bVar.next()));
        }
    }

    public static List Y(String str, String[] strArr) {
        ka.i.e(str, "<this>");
        if (strArr.length == 1) {
            String str2 = strArr[0];
            if (str2.length() != 0) {
                return W(str, str2);
            }
        }
        ra.j jVar = new ra.j(T(str, strArr));
        ArrayList arrayList = new ArrayList(x9.n.y(jVar));
        Iterator it = jVar.iterator();
        while (true) {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                return arrayList;
            }
            arrayList.add(a0(str, (pa.h) bVar.next()));
        }
    }

    public static boolean Z(String str, String str2) {
        ka.i.e(str, "<this>");
        ka.i.e(str2, "prefix");
        return m.J(str, str2, false);
    }

    public static final String a0(String str, pa.h hVar) {
        ka.i.e(str, "<this>");
        ka.i.e(hVar, "range");
        return str.subSequence(hVar.f8305a, hVar.f8306b + 1).toString();
    }

    public static String b0(String str, String str2) {
        ka.i.e(str2, "delimiter");
        int iP = P(str, str2, 0, 6);
        if (iP == -1) {
            return str;
        }
        String strSubstring = str.substring(str2.length() + iP, str.length());
        ka.i.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String c0(String str) {
        ka.i.e(str, "<this>");
        ka.i.e(str, "missingDelimiterValue");
        int iR = R(str, '.', 0, 6);
        if (iR == -1) {
            return str;
        }
        String strSubstring = str.substring(iR + 1, str.length());
        ka.i.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String d0(int i7, String str) {
        ka.i.e(str, "<this>");
        if (i7 < 0) {
            throw new IllegalArgumentException(a0.c.l("Requested character count ", i7, " is less than zero.").toString());
        }
        int length = str.length();
        if (i7 > length) {
            i7 = length;
        }
        String strSubstring = str.substring(0, i7);
        ka.i.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static CharSequence e0(String str) {
        ka.i.e(str, "<this>");
        int length = str.length() - 1;
        int i7 = 0;
        boolean z10 = false;
        while (i7 <= length) {
            boolean zL = com.bumptech.glide.c.l(str.charAt(!z10 ? i7 : length));
            if (z10) {
                if (!zL) {
                    break;
                }
                length--;
            } else if (zL) {
                i7++;
            } else {
                z10 = true;
            }
        }
        return str.subSequence(i7, length + 1);
    }
}
