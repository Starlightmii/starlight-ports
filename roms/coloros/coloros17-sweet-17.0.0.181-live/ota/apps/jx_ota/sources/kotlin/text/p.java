package kotlin.text;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes2.dex */
public abstract class p extends w {
    public static String I(String str) {
        int length;
        Comparable comparable;
        kotlin.jvm.internal.j.g(str, "<this>");
        List listK0 = o.k0(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listK0) {
            if (!o.h0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.p.u0(arrayList));
        Iterator it = arrayList.iterator();
        while (true) {
            length = 0;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            int length2 = str2.length();
            while (true) {
                if (length >= length2) {
                    length = -1;
                    break;
                }
                if (!hg.k.z(str2.charAt(length))) {
                    break;
                }
                length++;
            }
            if (length == -1) {
                length = str2.length();
            }
            arrayList2.add(Integer.valueOf(length));
        }
        Iterator it2 = arrayList2.iterator();
        if (it2.hasNext()) {
            comparable = (Comparable) it2.next();
            while (it2.hasNext()) {
                Comparable comparable2 = (Comparable) it2.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
        } else {
            comparable = null;
        }
        Integer num = (Integer) comparable;
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listK0.size();
        StringsKt__IndentKt$getIndentFunction$1 stringsKt__IndentKt$getIndentFunction$1 = StringsKt__IndentKt$getIndentFunction$1.INSTANCE;
        int iR0 = kotlin.collections.o.r0(listK0);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listK0) {
            int i9 = length + 1;
            if (length < 0) {
                kotlin.collections.o.t0();
                throw null;
            }
            String str3 = (String) obj2;
            if ((length == 0 || length == iR0) && o.h0(str3)) {
                str3 = null;
            } else {
                kotlin.jvm.internal.j.g(str3, "<this>");
                if (iIntValue < 0) {
                    throw new IllegalArgumentException(androidx.view.e.h(iIntValue, "Requested character count ", " is less than zero.").toString());
                }
                int length4 = str3.length();
                if (iIntValue <= length4) {
                    length4 = iIntValue;
                }
                String strSubstring = str3.substring(length4);
                kotlin.jvm.internal.j.f(strSubstring, "substring(...)");
                String str4 = (String) stringsKt__IndentKt$getIndentFunction$1.invoke((Object) strSubstring);
                if (str4 != null) {
                    str3 = str4;
                }
            }
            if (str3 != null) {
                arrayList3.add(str3);
            }
            length = i9;
        }
        StringBuilder sb2 = new StringBuilder(length3);
        kotlin.collections.n.B0(arrayList3, sb2, "\n", "", "", -1, "...", null);
        String string = sb2.toString();
        kotlin.jvm.internal.j.f(string, "toString(...)");
        return string;
    }

    public static String J(String str) {
        kotlin.jvm.internal.j.g(str, "<this>");
        if (o.h0("|")) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        List listK0 = o.k0(str);
        int length = str.length();
        listK0.size();
        StringsKt__IndentKt$getIndentFunction$1 stringsKt__IndentKt$getIndentFunction$1 = StringsKt__IndentKt$getIndentFunction$1.INSTANCE;
        int iR0 = kotlin.collections.o.r0(listK0);
        ArrayList arrayList = new ArrayList();
        int i9 = 0;
        for (Object obj : listK0) {
            int i10 = i9 + 1;
            String strSubstring = null;
            if (i9 < 0) {
                kotlin.collections.o.t0();
                throw null;
            }
            String str2 = (String) obj;
            if ((i9 != 0 && i9 != iR0) || !o.h0(str2)) {
                int length2 = str2.length();
                int i11 = 0;
                while (true) {
                    if (i11 >= length2) {
                        i11 = -1;
                        break;
                    }
                    if (!hg.k.z(str2.charAt(i11))) {
                        break;
                    }
                    i11++;
                }
                if (i11 != -1 && v.T(i11, str2, "|", false)) {
                    strSubstring = str2.substring("|".length() + i11);
                    kotlin.jvm.internal.j.f(strSubstring, "substring(...)");
                }
                if (strSubstring == null || (strSubstring = (String) stringsKt__IndentKt$getIndentFunction$1.invoke((Object) strSubstring)) == null) {
                    strSubstring = str2;
                }
            }
            if (strSubstring != null) {
                arrayList.add(strSubstring);
            }
            i9 = i10;
        }
        StringBuilder sb2 = new StringBuilder(length);
        kotlin.collections.n.B0(arrayList, sb2, "\n", "", "", -1, "...", null);
        String string = sb2.toString();
        kotlin.jvm.internal.j.f(string, "toString(...)");
        return string;
    }
}
