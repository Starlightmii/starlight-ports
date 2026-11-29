package com.google.common.base;

import java.util.Collection;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class y {
    public static w A(w wVar) {
        return new Predicates$NotPredicate(wVar);
    }

    public static e0 B(com.google.common.cache.d dVar) {
        return new Suppliers$SupplierOfInstance(dVar);
    }

    public static boolean C(String str) {
        return str == null || str.isEmpty();
    }

    public static String D(String str) {
        int length = str.length();
        int i9 = 0;
        while (i9 < length) {
            char cCharAt = str.charAt(i9);
            if (cCharAt >= 'A' && cCharAt <= 'Z') {
                char[] charArray = str.toCharArray();
                while (i9 < length) {
                    char c = charArray[i9];
                    if (c >= 'A' && c <= 'Z') {
                        charArray[i9] = (char) (c ^ ' ');
                    }
                    i9++;
                }
                return String.valueOf(charArray);
            }
            i9++;
        }
        return str;
    }

    public static com.coui.appcompat.poplist.d E(Object obj) {
        return new com.coui.appcompat.poplist.d(obj.getClass().getSimpleName());
    }

    public static String F(String str) {
        int length = str.length();
        int i9 = 0;
        while (i9 < length) {
            char cCharAt = str.charAt(i9);
            if (cCharAt >= 'a' && cCharAt <= 'z') {
                char[] charArray = str.toCharArray();
                while (i9 < length) {
                    char c = charArray[i9];
                    if (c >= 'a' && c <= 'z') {
                        charArray[i9] = (char) (c ^ ' ');
                    }
                    i9++;
                }
                return String.valueOf(charArray);
            }
            i9++;
        }
        return str;
    }

    public static void G(boolean z10, String str, Object obj) {
        if (!z10) {
            throw new VerifyException(y(str, obj));
        }
    }

    public static String a(Iterable iterable, String str) {
        StringBuilder sb2 = new StringBuilder("Predicates.");
        sb2.append(str);
        sb2.append('(');
        boolean z10 = true;
        for (Object obj : iterable) {
            if (!z10) {
                sb2.append(',');
            }
            sb2.append(obj);
            z10 = false;
        }
        sb2.append(')');
        return sb2.toString();
    }

    public static w b() {
        return Predicates$ObjectPredicate.ALWAYS_TRUE.withNarrowedType();
    }

    public static String c(int i9, int i10, String str) {
        if (i9 < 0) {
            return y("%s (%s) must not be negative", str, Integer.valueOf(i9));
        }
        if (i10 >= 0) {
            return y("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i9), Integer.valueOf(i10));
        }
        throw new IllegalArgumentException(androidx.view.e.f(i10, "negative size: "));
    }

    public static void d(String str, int i9, int i10, boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException(y(str, Integer.valueOf(i9), Integer.valueOf(i10)));
        }
    }

    public static void e(String str, int i9, boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException(y(str, Integer.valueOf(i9)));
        }
    }

    public static void f(String str, boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void g(boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException();
        }
    }

    public static void h(boolean z10, String str, long j2) {
        if (!z10) {
            throw new IllegalArgumentException(y(str, Long.valueOf(j2)));
        }
    }

    public static void i(boolean z10, String str, Object obj) {
        if (!z10) {
            throw new IllegalArgumentException(y(str, obj));
        }
    }

    public static void j(boolean z10, String str, Object obj, Object obj2) {
        if (!z10) {
            throw new IllegalArgumentException(y(str, obj, obj2));
        }
    }

    public static void k(int i9, int i10) {
        String strY;
        if (i9 < 0 || i9 >= i10) {
            if (i9 < 0) {
                strY = y("%s (%s) must not be negative", "index", Integer.valueOf(i9));
            } else {
                if (i10 < 0) {
                    throw new IllegalArgumentException(androidx.view.e.f(i10, "negative size: "));
                }
                strY = y("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i9), Integer.valueOf(i10));
            }
            throw new IndexOutOfBoundsException(strY);
        }
    }

    public static void l(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(String.valueOf(str));
        }
    }

    public static void m(int i9, int i10) {
        if (i9 < 0 || i9 > i10) {
            throw new IndexOutOfBoundsException(c(i9, i10, "index"));
        }
    }

    public static void n(int i9, int i10, int i11) {
        String strC;
        if (i9 < 0 || i10 < i9 || i10 > i11) {
            if (i9 < 0 || i9 > i11) {
                strC = c(i9, i11, "start index");
            } else {
                strC = (i10 < 0 || i10 > i11) ? c(i10, i11, "end index") : y("end index (%s) must not be less than start index (%s)", Integer.valueOf(i10), Integer.valueOf(i9));
            }
            throw new IndexOutOfBoundsException(strC);
        }
    }

    public static void o(String str, int i9, boolean z10) {
        if (!z10) {
            throw new IllegalStateException(y(str, Integer.valueOf(i9)));
        }
    }

    public static void p(String str, boolean z10) {
        if (!z10) {
            throw new IllegalStateException(String.valueOf(str));
        }
    }

    public static void q(boolean z10) {
        if (!z10) {
            throw new IllegalStateException();
        }
    }

    public static void r(boolean z10, String str, long j2) {
        if (!z10) {
            throw new IllegalStateException(y(str, Long.valueOf(j2)));
        }
    }

    public static void s(boolean z10, String str, Object obj) {
        if (!z10) {
            throw new IllegalStateException(y(str, obj));
        }
    }

    public static void t(boolean z10, String str, Object obj, Object obj2) {
        if (!z10) {
            throw new IllegalStateException(y(str, obj, obj2));
        }
    }

    public static w u(w wVar, o oVar) {
        return new Predicates$CompositionPredicate(wVar, oVar, null);
    }

    public static w v(Object obj) {
        return obj == null ? Predicates$ObjectPredicate.IS_NULL.withNarrowedType() : new Predicates$IsEqualToPredicate(obj, null).withNarrowedType();
    }

    public static Object w(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        if (obj2 != null) {
            return obj2;
        }
        throw new NullPointerException("Both parameters are null");
    }

    public static w x(Collection collection) {
        return new Predicates$InPredicate(collection, null);
    }

    public static String y(String str, Object... objArr) {
        int iIndexOf;
        String strValueOf = String.valueOf(str);
        StringBuilder sb2 = new StringBuilder((objArr.length * 16) + strValueOf.length());
        int i9 = 0;
        int i10 = 0;
        while (i9 < objArr.length && (iIndexOf = strValueOf.indexOf("%s", i10)) != -1) {
            sb2.append((CharSequence) strValueOf, i10, iIndexOf);
            sb2.append(z(objArr[i9]));
            i10 = iIndexOf + 2;
            i9++;
        }
        sb2.append((CharSequence) strValueOf, i10, strValueOf.length());
        if (i9 < objArr.length) {
            String str2 = " [";
            while (i9 < objArr.length) {
                sb2.append(str2);
                sb2.append(z(objArr[i9]));
                i9++;
                str2 = ", ";
            }
            sb2.append(']');
        }
        return sb2.toString();
    }

    public static String z(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e3) {
            String str = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
            Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for " + str, (Throwable) e3);
            StringBuilder sbV = androidx.view.e.v("<", str, " threw ");
            sbV.append(e3.getClass().getName());
            sbV.append(">");
            return sbV.toString();
        }
    }
}
