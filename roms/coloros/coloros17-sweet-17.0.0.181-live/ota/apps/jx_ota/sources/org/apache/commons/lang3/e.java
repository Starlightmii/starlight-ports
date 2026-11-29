package org.apache.commons.lang3;

import java.lang.reflect.Array;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f12358a = new char[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object[] f12359b = new Object[0];
    public static final String[] c = new String[0];
    public static final Type[] d = new Type[0];

    public static boolean a(Object[] objArr, Object obj) {
        int iMax;
        if (objArr == null) {
            iMax = -1;
        } else {
            iMax = Math.max(0, 0);
            if (obj == null) {
                while (iMax < objArr.length) {
                    if (objArr[iMax] != null) {
                        iMax++;
                    }
                }
                iMax = -1;
            } else {
                while (iMax < objArr.length) {
                    if (!obj.equals(objArr[iMax])) {
                        iMax++;
                    }
                }
                iMax = -1;
            }
        }
        return iMax != -1;
    }

    public static int b(Object obj) {
        if (obj != null) {
            return Array.getLength(obj);
        }
        return 0;
    }

    public static boolean c(Object obj) {
        return b(obj) == 0;
    }
}
