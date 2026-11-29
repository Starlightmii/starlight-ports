package com.platform.usercenter.common.util;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public class AcSystemPropertyUtils {
    private static final String TAG = "AcSystemPropertyUtils";
    private static volatile Method get;

    public static String get(String str, String str2) {
        try {
            if (get == null) {
                synchronized (AcSystemPropertyUtils.class) {
                    try {
                        if (get == null) {
                            get = Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class, String.class);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return (String) get.invoke(null, str, str2);
        } catch (Throwable th2) {
            AcLogUtil.e(TAG, th2.toString());
            return str2;
        }
    }
}
