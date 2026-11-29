package sa;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class f extends com.bumptech.glide.d {
    public static String y(String str) {
        Comparable comparable;
        String strSubstring;
        ka.i.e(str, "<this>");
        List listS = e.S(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listS) {
            if (!m.E((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(x9.n.y(arrayList));
        int size = arrayList.size();
        int i7 = 0;
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            String str2 = (String) obj2;
            int length = str2.length();
            int length2 = 0;
            while (true) {
                if (length2 >= length) {
                    length2 = -1;
                    break;
                }
                if (!com.bumptech.glide.c.l(str2.charAt(length2))) {
                    break;
                }
                length2++;
            }
            if (length2 == -1) {
                length2 = str2.length();
            }
            arrayList2.add(Integer.valueOf(length2));
        }
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            comparable = (Comparable) it.next();
            while (it.hasNext()) {
                Comparable comparable2 = (Comparable) it.next();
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
        listS.size();
        int iW = x9.m.w(listS);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listS) {
            int i11 = i7 + 1;
            if (i7 < 0) {
                x9.m.x();
                throw null;
            }
            String str3 = (String) obj3;
            if ((i7 == 0 || i7 == iW) && m.E(str3)) {
                strSubstring = null;
            } else {
                ka.i.e(str3, "<this>");
                if (iIntValue < 0) {
                    throw new IllegalArgumentException(a0.c.l("Requested character count ", iIntValue, " is less than zero.").toString());
                }
                int length4 = str3.length();
                if (iIntValue <= length4) {
                    length4 = iIntValue;
                }
                strSubstring = str3.substring(length4);
                ka.i.d(strSubstring, "substring(...)");
            }
            if (strSubstring != null) {
                arrayList3.add(strSubstring);
            }
            i7 = i11;
        }
        StringBuilder sb = new StringBuilder(length3);
        x9.l.B(arrayList3, sb, StringUtils.LF, "", "", "...", null);
        String string = sb.toString();
        ka.i.d(string, "toString(...)");
        return string;
    }

    public static String z(String str) {
        ka.i.e(str, "<this>");
        if (m.E("|")) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        List listS = e.S(str);
        int length = str.length();
        listS.size();
        int iW = x9.m.w(listS);
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        for (Object obj : listS) {
            int i10 = i7 + 1;
            String strSubstring = null;
            if (i7 < 0) {
                x9.m.x();
                throw null;
            }
            String str2 = (String) obj;
            if ((i7 != 0 && i7 != iW) || !m.E(str2)) {
                int length2 = str2.length();
                int i11 = 0;
                while (true) {
                    if (i11 >= length2) {
                        i11 = -1;
                        break;
                    }
                    if (!com.bumptech.glide.c.l(str2.charAt(i11))) {
                        break;
                    }
                    i11++;
                }
                if (i11 != -1 && m.I(str2, i11, "|", false)) {
                    strSubstring = str2.substring("|".length() + i11);
                    ka.i.d(strSubstring, "substring(...)");
                }
                if (strSubstring == null) {
                    strSubstring = str2;
                }
            }
            if (strSubstring != null) {
                arrayList.add(strSubstring);
            }
            i7 = i10;
        }
        StringBuilder sb = new StringBuilder(length);
        x9.l.B(arrayList, sb, StringUtils.LF, "", "", "...", null);
        String string = sb.toString();
        ka.i.d(string, "toString(...)");
        return string;
    }
}
