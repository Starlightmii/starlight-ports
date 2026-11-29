package kotlin.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class k extends kotlin.reflect.w {
    public static List I(Object[] objArr) {
        kotlin.jvm.internal.j.g(objArr, "<this>");
        List listAsList = Arrays.asList(objArr);
        kotlin.jvm.internal.j.f(listAsList, "asList(...)");
        return listAsList;
    }

    public static boolean J(Object[] objArr, Object obj) {
        int i9;
        kotlin.jvm.internal.j.g(objArr, "<this>");
        if (obj == null) {
            int length = objArr.length;
            i9 = 0;
            while (i9 < length) {
                if (objArr[i9] != null) {
                    i9++;
                }
            }
            i9 = -1;
        } else {
            int length2 = objArr.length;
            for (int i10 = 0; i10 < length2; i10++) {
                if (obj.equals(objArr[i10])) {
                    i9 = i10;
                }
            }
            i9 = -1;
        }
        return i9 >= 0;
    }

    public static boolean K(Object[] objArr, Object[] objArr2) {
        if (objArr == objArr2) {
            return true;
        }
        if (objArr == null || objArr2 == null || objArr.length != objArr2.length) {
            return false;
        }
        int length = objArr.length;
        for (int i9 = 0; i9 < length; i9++) {
            Object obj = objArr[i9];
            Object obj2 = objArr2[i9];
            if (obj != obj2) {
                if (obj == null || obj2 == null) {
                    return false;
                }
                if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
                    if (!K((Object[]) obj, (Object[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
                    if (!Arrays.equals((byte[]) obj, (byte[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof short[]) && (obj2 instanceof short[])) {
                    if (!Arrays.equals((short[]) obj, (short[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof int[]) && (obj2 instanceof int[])) {
                    if (!Arrays.equals((int[]) obj, (int[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof long[]) && (obj2 instanceof long[])) {
                    if (!Arrays.equals((long[]) obj, (long[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof float[]) && (obj2 instanceof float[])) {
                    if (!Arrays.equals((float[]) obj, (float[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof double[]) && (obj2 instanceof double[])) {
                    if (!Arrays.equals((double[]) obj, (double[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof char[]) && (obj2 instanceof char[])) {
                    if (!Arrays.equals((char[]) obj, (char[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof boolean[]) && (obj2 instanceof boolean[])) {
                    if (!Arrays.equals((boolean[]) obj, (boolean[]) obj2)) {
                        return false;
                    }
                } else if (!obj.equals(obj2)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void L(byte[] bArr, int i9, byte[] destination, int i10, int i11) {
        kotlin.jvm.internal.j.g(bArr, "<this>");
        kotlin.jvm.internal.j.g(destination, "destination");
        System.arraycopy(bArr, i10, destination, i9, i11 - i10);
    }

    public static void M(Object[] objArr, int i9, Object[] destination, int i10, int i11) {
        kotlin.jvm.internal.j.g(objArr, "<this>");
        kotlin.jvm.internal.j.g(destination, "destination");
        System.arraycopy(objArr, i10, destination, i9, i11 - i10);
    }

    public static byte[] N(int i9, byte[] bArr, int i10) {
        kotlin.jvm.internal.j.g(bArr, "<this>");
        kotlin.reflect.w.g(i10, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i9, i10);
        kotlin.jvm.internal.j.f(bArrCopyOfRange, "copyOfRange(...)");
        return bArrCopyOfRange;
    }

    public static Object[] O(Object[] objArr, int i9, int i10) {
        kotlin.jvm.internal.j.g(objArr, "<this>");
        kotlin.reflect.w.g(i10, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i9, i10);
        kotlin.jvm.internal.j.f(objArrCopyOfRange, "copyOfRange(...)");
        return objArrCopyOfRange;
    }

    public static void P(Object[] objArr, com.google.gson.internal.b bVar, int i9, int i10) {
        kotlin.jvm.internal.j.g(objArr, "<this>");
        Arrays.fill(objArr, i9, i10, bVar);
    }

    public static ArrayList R(Object[] objArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static ArrayList S(Object[] objArr) {
        kotlin.jvm.internal.j.g(objArr, "<this>");
        return new ArrayList(new i(objArr, false));
    }
}
