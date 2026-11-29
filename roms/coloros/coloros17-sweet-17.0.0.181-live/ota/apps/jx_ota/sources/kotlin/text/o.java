package kotlin.text;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Pair;

/* JADX INFO: loaded from: classes2.dex */
public abstract class o extends v {
    public static boolean Z(CharSequence charSequence, char c) {
        kotlin.jvm.internal.j.g(charSequence, "<this>");
        return e0(charSequence, c, 0, false, 2) >= 0;
    }

    public static boolean a0(CharSequence charSequence, CharSequence other) {
        kotlin.jvm.internal.j.g(charSequence, "<this>");
        kotlin.jvm.internal.j.g(other, "other");
        if (other instanceof String) {
            if (f0(charSequence, (String) other, 0, false, 2) < 0) {
                return false;
            }
        } else if (d0(charSequence, other, 0, charSequence.length(), false, false) < 0) {
            return false;
        }
        return true;
    }

    public static int b0(CharSequence charSequence) {
        kotlin.jvm.internal.j.g(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int c0(CharSequence charSequence, String string, int i9, boolean z10) {
        kotlin.jvm.internal.j.g(charSequence, "<this>");
        kotlin.jvm.internal.j.g(string, "string");
        return (z10 || !(charSequence instanceof String)) ? d0(charSequence, string, i9, charSequence.length(), z10, false) : ((String) charSequence).indexOf(string, i9);
    }

    public static final int d0(CharSequence charSequence, CharSequence charSequence2, int i9, int i10, boolean z10, boolean z11) {
        vf.a aVar;
        if (z11) {
            int iB0 = b0(charSequence);
            if (i9 > iB0) {
                i9 = iB0;
            }
            if (i10 < 0) {
                i10 = 0;
            }
            aVar = new vf.a(i9, i10, -1);
        } else {
            if (i9 < 0) {
                i9 = 0;
            }
            int length = charSequence.length();
            if (i10 > length) {
                i10 = length;
            }
            aVar = new vf.c(i9, i10, 1);
        }
        boolean z12 = charSequence instanceof String;
        int i11 = aVar.c;
        int i12 = aVar.f13465b;
        int i13 = aVar.f13464a;
        if (z12 && (charSequence2 instanceof String)) {
            if ((i11 > 0 && i13 <= i12) || (i11 < 0 && i12 <= i13)) {
                while (!v.P(0, i13, ((String) charSequence2).length(), (String) charSequence2, (String) charSequence, z10)) {
                    if (i13 != i12) {
                        i13 += i11;
                    }
                }
                return i13;
            }
        } else if ((i11 > 0 && i13 <= i12) || (i11 < 0 && i12 <= i13)) {
            while (!m0(charSequence2, 0, charSequence, i13, charSequence2.length(), z10)) {
                if (i13 != i12) {
                    i13 += i11;
                }
            }
            return i13;
        }
        return -1;
    }

    public static int e0(CharSequence charSequence, char c, int i9, boolean z10, int i10) {
        if ((i10 & 2) != 0) {
            i9 = 0;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        kotlin.jvm.internal.j.g(charSequence, "<this>");
        return (z10 || !(charSequence instanceof String)) ? g0(charSequence, new char[]{c}, i9, z10) : ((String) charSequence).indexOf(c, i9);
    }

    public static /* synthetic */ int f0(CharSequence charSequence, String str, int i9, boolean z10, int i10) {
        if ((i10 & 2) != 0) {
            i9 = 0;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return c0(charSequence, str, i9, z10);
    }

    public static final int g0(CharSequence charSequence, char[] chars, int i9, boolean z10) {
        kotlin.jvm.internal.j.g(charSequence, "<this>");
        kotlin.jvm.internal.j.g(chars, "chars");
        if (!z10 && chars.length == 1 && (charSequence instanceof String)) {
            kotlin.jvm.internal.j.g(chars, "<this>");
            int length = chars.length;
            if (length == 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            if (length != 1) {
                throw new IllegalArgumentException("Array has more than one element.");
            }
            return ((String) charSequence).indexOf(chars[0], i9);
        }
        if (i9 < 0) {
            i9 = 0;
        }
        int iB0 = b0(charSequence);
        if (i9 > iB0) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i9);
            for (char c : chars) {
                if (hg.k.k(c, cCharAt, z10)) {
                    return i9;
                }
            }
            if (i9 == iB0) {
                return -1;
            }
            i9++;
        }
    }

    public static boolean h0(CharSequence charSequence) {
        kotlin.jvm.internal.j.g(charSequence, "<this>");
        for (int i9 = 0; i9 < charSequence.length(); i9++) {
            if (!hg.k.z(charSequence.charAt(i9))) {
                return false;
            }
        }
        return true;
    }

    public static int i0(int i9, String str, String string) {
        int iB0 = (i9 & 2) != 0 ? b0(str) : 0;
        kotlin.jvm.internal.j.g(str, "<this>");
        kotlin.jvm.internal.j.g(string, "string");
        return str.lastIndexOf(string, iB0);
    }

    public static int j0(String str, char c, int i9, int i10) {
        if ((i10 & 2) != 0) {
            i9 = b0(str);
        }
        kotlin.jvm.internal.j.g(str, "<this>");
        return str.lastIndexOf(c, i9);
    }

    public static final List k0(final String str) {
        kotlin.jvm.internal.j.g(str, "<this>");
        return kotlin.sequences.n.c0(new kotlin.sequences.i(l0(str, new String[]{"\r\n", "\n", "\r"}, false, 0), new sf.b() { // from class: kotlin.text.StringsKt__StringsKt$splitToSequence$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // sf.b
            public final String invoke(vf.c it) {
                kotlin.jvm.internal.j.g(it, "it");
                return o.s0(str, it);
            }
        }));
    }

    public static e l0(String str, String[] strArr, final boolean z10, int i9) {
        o0(i9);
        final List listI = kotlin.collections.k.I(strArr);
        return new e(str, 0, i9, new sf.c() { // from class: kotlin.text.StringsKt__StringsKt$rangesDelimitedBy$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // sf.c
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke((CharSequence) obj, ((Number) obj2).intValue());
            }

            /* JADX WARN: Code duplicated, block: B:59:0x00f0 A[EDGE_INSN: B:59:0x00f0->B:60:0x00f1 BREAK  A[LOOP:0: B:31:0x007a->B:42:0x00b0]] */
            public final Pair<Integer, Integer> invoke(CharSequence $receiver, int i10) {
                Object next;
                Pair pair;
                String str2;
                Object next2;
                String str3;
                Object objH0;
                kotlin.jvm.internal.j.g($receiver, "$this$$receiver");
                List<String> list = listI;
                boolean z11 = z10;
                if (z11 || list.size() != 1) {
                    if (i10 < 0) {
                        i10 = 0;
                    }
                    vf.c cVar = new vf.c(i10, $receiver.length(), 1);
                    boolean z12 = $receiver instanceof String;
                    int i11 = cVar.c;
                    int i12 = cVar.f13465b;
                    if (!z12) {
                        if ((i11 > 0 && i10 <= i12) || (i11 < 0 && i12 <= i10)) {
                            while (true) {
                                Iterator<T> it = list.iterator();
                                do {
                                    if (!it.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it.next();
                                    str2 = (String) next;
                                } while (!o.m0(str2, 0, $receiver, i10, str2.length(), z11));
                                String str4 = (String) next;
                                if (str4 == null) {
                                    if (i10 == i12) {
                                        pair = null;
                                        break;
                                    }
                                    i10 += i11;
                                } else {
                                    pair = new Pair(Integer.valueOf(i10), str4);
                                    break;
                                }
                            }
                        } else {
                            pair = null;
                            break;
                        }
                    } else if ((i11 > 0 && i10 <= i12) || (i11 < 0 && i12 <= i10)) {
                        while (true) {
                            Iterator<T> it2 = list.iterator();
                            do {
                                if (!it2.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it2.next();
                                str3 = (String) next2;
                            } while (!v.P(0, i10, str3.length(), str3, (String) $receiver, z11));
                            String str5 = (String) next2;
                            if (str5 == null) {
                                if (i10 == i12) {
                                    pair = null;
                                    break;
                                }
                                i10 += i11;
                            } else {
                                pair = new Pair(Integer.valueOf(i10), str5);
                                break;
                            }
                        }
                    } else {
                        pair = null;
                        break;
                    }
                } else {
                    List<String> list2 = list;
                    if (list2 instanceof List) {
                        objH0 = kotlin.collections.n.H0(list2);
                    } else {
                        Iterator<T> it3 = list2.iterator();
                        if (!it3.hasNext()) {
                            throw new NoSuchElementException("Collection is empty.");
                        }
                        Object next3 = it3.next();
                        if (it3.hasNext()) {
                            throw new IllegalArgumentException("Collection has more than one element.");
                        }
                        objH0 = next3;
                    }
                    String str6 = (String) objH0;
                    int iF0 = o.f0($receiver, str6, i10, false, 4);
                    if (iF0 < 0) {
                        pair = null;
                        break;
                    }
                    pair = new Pair(Integer.valueOf(iF0), str6);
                }
                if (pair != null) {
                    return new Pair<>(pair.getFirst(), Integer.valueOf(((String) pair.getSecond()).length()));
                }
                return null;
            }
        });
    }

    public static final boolean m0(CharSequence charSequence, int i9, CharSequence other, int i10, int i11, boolean z10) {
        kotlin.jvm.internal.j.g(charSequence, "<this>");
        kotlin.jvm.internal.j.g(other, "other");
        if (i10 < 0 || i9 < 0 || i9 > charSequence.length() - i11 || i10 > other.length() - i11) {
            return false;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            if (!hg.k.k(charSequence.charAt(i9 + i12), other.charAt(i10 + i12), z10)) {
                return false;
            }
        }
        return true;
    }

    public static String n0(String str, String prefix) {
        kotlin.jvm.internal.j.g(str, "<this>");
        kotlin.jvm.internal.j.g(prefix, "prefix");
        if (!v.U(str, prefix, false)) {
            return str;
        }
        String strSubstring = str.substring(prefix.length());
        kotlin.jvm.internal.j.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final void o0(int i9) {
        if (i9 < 0) {
            throw new IllegalArgumentException(androidx.view.e.f(i9, "Limit must be non-negative, but was ").toString());
        }
    }

    public static final List p0(int i9, String str, String str2, boolean z10) {
        o0(i9);
        int length = 0;
        int iC0 = c0(str, str2, 0, z10);
        if (iC0 == -1 || i9 == 1) {
            return o9.e.E(str.toString());
        }
        boolean z11 = i9 > 0;
        int i10 = 10;
        if (z11 && i9 <= 10) {
            i10 = i9;
        }
        ArrayList arrayList = new ArrayList(i10);
        do {
            arrayList.add(str.subSequence(length, iC0).toString());
            length = str2.length() + iC0;
            if (z11 && arrayList.size() == i9 - 1) {
                break;
            }
            iC0 = c0(str, str2, length, z10);
        } while (iC0 != -1);
        arrayList.add(str.subSequence(length, str.length()).toString());
        return arrayList;
    }

    public static List q0(String str, final char[] cArr) {
        kotlin.jvm.internal.j.g(str, "<this>");
        final boolean z10 = false;
        if (cArr.length == 1) {
            return p0(0, str, String.valueOf(cArr[0]), false);
        }
        o0(0);
        kotlin.sequences.m mVar = new kotlin.sequences.m(new e(str, 0, 0, new sf.c() { // from class: kotlin.text.StringsKt__StringsKt$rangesDelimitedBy$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // sf.c
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke((CharSequence) obj, ((Number) obj2).intValue());
            }

            public final Pair<Integer, Integer> invoke(CharSequence $receiver, int i9) {
                kotlin.jvm.internal.j.g($receiver, "$this$$receiver");
                int iG0 = o.g0($receiver, cArr, i9, z10);
                if (iG0 < 0) {
                    return null;
                }
                return new Pair<>(Integer.valueOf(iG0), 1);
            }
        }));
        ArrayList arrayList = new ArrayList(kotlin.collections.p.u0(mVar));
        Iterator it = mVar.iterator();
        while (true) {
            d dVar = (d) it;
            if (!dVar.hasNext()) {
                return arrayList;
            }
            arrayList.add(s0(str, (vf.c) dVar.next()));
        }
    }

    public static List r0(String str, String[] strArr) {
        kotlin.jvm.internal.j.g(str, "<this>");
        if (strArr.length == 1) {
            String str2 = strArr[0];
            if (str2.length() != 0) {
                return p0(0, str, str2, false);
            }
        }
        kotlin.sequences.m mVar = new kotlin.sequences.m(l0(str, strArr, false, 0));
        ArrayList arrayList = new ArrayList(kotlin.collections.p.u0(mVar));
        Iterator it = mVar.iterator();
        while (true) {
            d dVar = (d) it;
            if (!dVar.hasNext()) {
                return arrayList;
            }
            arrayList.add(s0(str, (vf.c) dVar.next()));
        }
    }

    public static final String s0(CharSequence charSequence, vf.c range) {
        kotlin.jvm.internal.j.g(charSequence, "<this>");
        kotlin.jvm.internal.j.g(range, "range");
        return charSequence.subSequence(range.f13464a, range.f13465b + 1).toString();
    }

    public static String t0(String str, String delimiter) {
        kotlin.jvm.internal.j.g(delimiter, "delimiter");
        int iF0 = f0(str, delimiter, 0, false, 6);
        if (iF0 == -1) {
            return str;
        }
        String strSubstring = str.substring(delimiter.length() + iF0, str.length());
        kotlin.jvm.internal.j.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String u0(String missingDelimiterValue) {
        kotlin.jvm.internal.j.g(missingDelimiterValue, "<this>");
        kotlin.jvm.internal.j.g(missingDelimiterValue, "missingDelimiterValue");
        int iJ0 = j0(missingDelimiterValue, '.', 0, 6);
        if (iJ0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = missingDelimiterValue.substring(iJ0 + 1, missingDelimiterValue.length());
        kotlin.jvm.internal.j.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String v0(int i9, String str) {
        kotlin.jvm.internal.j.g(str, "<this>");
        if (i9 < 0) {
            throw new IllegalArgumentException(androidx.view.e.h(i9, "Requested character count ", " is less than zero.").toString());
        }
        int length = str.length();
        if (i9 > length) {
            i9 = length;
        }
        String strSubstring = str.substring(0, i9);
        kotlin.jvm.internal.j.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static CharSequence w0(String str) {
        kotlin.jvm.internal.j.g(str, "<this>");
        int length = str.length() - 1;
        int i9 = 0;
        boolean z10 = false;
        while (i9 <= length) {
            boolean z11 = hg.k.z(str.charAt(!z10 ? i9 : length));
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i9++;
            } else {
                z10 = true;
            }
        }
        return str.subSequence(i9, length + 1);
    }
}
