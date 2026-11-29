package com.heytap.mspsdk.util;

import android.annotation.SuppressLint;
import com.heytap.mspsdk.log.MspLog;

/* JADX INFO: loaded from: classes.dex */
public class SystemPropertyReflect {
    private static final String TAG = "SystemPropertyReflect";
    private static Class<?> sClassSystemProperties;

    @SuppressLint({"PrivateApi"})
    private static Class<?> findClass() {
        try {
            return Class.forName("android.os.SystemProperties");
        } catch (ClassNotFoundException e3) {
            MspLog.w(TAG, e3.getMessage());
            return null;
        }
    }

    public static String get(String str) {
        if (isClassLoad()) {
            return null;
        }
        try {
            return (String) sClassSystemProperties.getMethod("get", String.class).invoke(null, str);
        } catch (Throwable th) {
            MspLog.w(TAG, th.getMessage());
            return null;
        }
    }

    public static boolean getBoolean(String str, boolean z10) {
        if (!isClassLoad()) {
            return z10;
        }
        try {
            return ((Boolean) sClassSystemProperties.getMethod("getBoolean", String.class, Long.TYPE).invoke(null, str, Boolean.valueOf(z10))).booleanValue();
        } catch (Throwable th) {
            MspLog.w(TAG, th.getMessage());
            return z10;
        }
    }

    public static int getInt(String str, int i9) {
        if (!isClassLoad()) {
            return i9;
        }
        try {
            return ((Integer) sClassSystemProperties.getMethod("getInt", String.class, Integer.TYPE).invoke(null, str, Integer.valueOf(i9))).intValue();
        } catch (Throwable th) {
            MspLog.w(TAG, th.getMessage());
            return i9;
        }
    }

    public static long getLong(String str, long j2) {
        if (!isClassLoad()) {
            return j2;
        }
        try {
            return ((Long) sClassSystemProperties.getMethod("getLong", String.class, Long.TYPE).invoke(null, str, Long.valueOf(j2))).longValue();
        } catch (Throwable th) {
            MspLog.w(TAG, th.getMessage());
            return j2;
        }
    }

    private static boolean isClassLoad() {
        if (sClassSystemProperties != null) {
            return true;
        }
        Class<?> clsFindClass = findClass();
        sClassSystemProperties = clsFindClass;
        return clsFindClass != null;
    }

    public static void set(String str, String str2) {
        if (isClassLoad()) {
            try {
                sClassSystemProperties.getMethod("set", String.class, String.class).invoke(null, str, str2);
            } catch (Throwable th) {
                MspLog.w(TAG, th.getMessage());
            }
        }
    }

    public static String get(String str, String str2) {
        if (!isClassLoad()) {
            return str2;
        }
        try {
            return (String) sClassSystemProperties.getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Throwable th) {
            MspLog.w(TAG, th.getMessage());
            return str2;
        }
    }
}
