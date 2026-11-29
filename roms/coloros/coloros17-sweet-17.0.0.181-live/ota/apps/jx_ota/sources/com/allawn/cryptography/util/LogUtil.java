package com.allawn.cryptography.util;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class LogUtil {
    private static final boolean DEVELOP_MODE;
    private static final boolean QE_LOG_ON;
    private static final boolean QE_LOG_ON_MTK;
    private static final String TAG = "crypto-android-sdk";

    static {
        boolean z10 = getBoolean("persist.sys.assert.panic", false);
        QE_LOG_ON = z10;
        boolean z11 = getBoolean("persist.sys.assert.enable", false);
        QE_LOG_ON_MTK = z11;
        DEVELOP_MODE = z10 || z11;
    }

    public static void d(String str, String str2) {
        if (DEVELOP_MODE) {
            Log.d(TAG, str + ":" + str2);
        }
    }

    public static void e(String str, String str2) {
        Log.e(TAG, str + ":" + str2);
    }

    private static boolean getBoolean(String str, boolean z10) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            Object objInvoke = cls.getMethod("getBoolean", String.class, Boolean.TYPE).invoke(cls, str, Boolean.valueOf(z10));
            return objInvoke != null ? ((Boolean) objInvoke).booleanValue() : z10;
        } catch (Exception e3) {
            e3.printStackTrace();
            return z10;
        }
    }

    public static void i(String str, String str2) {
        if (DEVELOP_MODE) {
            Log.i(TAG, str + ":" + str2);
        }
    }

    public static void v(String str, String str2) {
        if (DEVELOP_MODE) {
            Log.v(TAG, str + ":" + str2);
        }
    }

    public static void w(String str, String str2) {
        Log.w(TAG, str + ":" + str2);
    }
}
