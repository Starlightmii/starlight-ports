package com.platform.usercenter.common.util;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public class AcRefInvokeUtil {
    private static String TAG = "AcRefInvokeUtil";

    public static <T> T createObject(String str, Class<T> cls) {
        try {
            Class<?> cls2 = Class.forName(str);
            if (cls.isAssignableFrom(cls2)) {
                Method method = getMethod(cls2, "getInstance");
                if (method == null) {
                    return (T) cls2.newInstance();
                }
                method.setAccessible(true);
                return (T) method.invoke(null, null);
            }
        } catch (Exception e3) {
            AcLogUtil.e(TAG, "createObject exception " + e3);
        }
        return null;
    }

    private static Method getMethod(Class cls, String str) {
        try {
            return cls.getDeclaredMethod(str, null);
        } catch (NoSuchMethodException e3) {
            AcLogUtil.e(TAG, "getMethod exception " + e3.getMessage());
            return null;
        }
    }

    public static Method getStaticMethod(String str, String str2, Class<?>... clsArr) {
        try {
            return Class.forName(str).getMethod(str2, clsArr);
        } catch (Exception e3) {
            AcLogUtil.w(TAG, "getStaticMethod error  = " + e3);
            return null;
        }
    }
}
