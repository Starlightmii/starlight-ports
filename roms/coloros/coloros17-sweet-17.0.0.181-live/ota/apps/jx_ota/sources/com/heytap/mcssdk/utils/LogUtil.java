package com.heytap.mcssdk.utils;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class LogUtil {
    public static final String TAG = "mcssdk---";
    private static boolean sD = true;
    private static boolean sE = true;
    private static boolean sI = false;
    private static boolean sIsDebug = true;
    private static String sSeparator = "-->";
    private static boolean sV = false;
    private static boolean sW = true;
    private static String special = "MCS";

    public static void d(String str) {
        if (sD && sIsDebug) {
            Log.d(TAG, special + sSeparator + str);
        }
    }

    public static void e(Exception exc) {
        if (sE) {
            exc.printStackTrace();
        }
    }

    public static String getSeprateor() {
        return sSeparator;
    }

    public static String getSpecial() {
        return special;
    }

    public static void i(String str) {
        if (sI && sIsDebug) {
            Log.i(TAG, special + sSeparator + str);
        }
    }

    public static boolean isD() {
        return sD;
    }

    public static boolean isDebugs() {
        return sIsDebug;
    }

    public static boolean isE() {
        return sE;
    }

    public static boolean isI() {
        return sI;
    }

    public static boolean isV() {
        return sV;
    }

    public static boolean isW() {
        return sW;
    }

    public static void setD(boolean z10) {
        sD = z10;
    }

    public static void setDebugs(boolean z10) {
        sIsDebug = z10;
        boolean z11 = z10;
        sV = z11;
        sD = z11;
        sI = z11;
        sW = z11;
        sE = z11;
    }

    public static void setE(boolean z10) {
        sE = z10;
    }

    public static void setI(boolean z10) {
        sI = z10;
    }

    public static void setSeprateor(String str) {
        sSeparator = str;
    }

    public static void setSpecial(String str) {
        special = str;
    }

    public static void setV(boolean z10) {
        sV = z10;
    }

    public static void setW(boolean z10) {
        sW = z10;
    }

    public static void v(String str) {
        if (sV && sIsDebug) {
            Log.v(TAG, special + sSeparator + str);
        }
    }

    public static void w(String str) {
        if (sW && sIsDebug) {
            Log.w(TAG, special + sSeparator + str);
        }
    }

    public static void d(String str, String str2) {
        if (sD && sIsDebug) {
            Log.d(str, special + sSeparator + str2);
        }
    }

    public static void e(String str) {
        if (sE && sIsDebug) {
            Log.e(TAG, special + sSeparator + str);
        }
    }

    public static void i(String str, String str2) {
        if (sI && sIsDebug) {
            Log.i(str, special + sSeparator + str2);
        }
    }

    public static void v(String str, String str2) {
        if (sV && sIsDebug) {
            Log.v(str, special + sSeparator + str2);
        }
    }

    public static void w(String str, String str2) {
        if (sW && sIsDebug) {
            Log.w(str, special + sSeparator + str2);
        }
    }

    public static void e(String str, String str2) {
        if (sE && sIsDebug) {
            Log.e(str, special + sSeparator + str2);
        }
    }

    public static void e(String str, Throwable th) {
        if (sE) {
            Log.e(str, th.toString());
        }
    }
}
