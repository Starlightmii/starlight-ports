package com.oplus.thirdkit.sdk.util;

import android.os.SystemProperties;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class LogUtil {
    private static final String TAG = "ThirdKitSDK";
    private static final boolean mLogSwitch = SystemProperties.getBoolean("persist.sys.assert.panic", false);

    public static void d(String str, String str2) {
        if (mLogSwitch) {
            Log.d(TAG, str + ": " + str2);
        }
    }

    public static void e(String str, String str2) {
        if (mLogSwitch) {
            Log.e(TAG, str + ": " + str2);
        }
    }

    public static void i(String str, String str2) {
        if (mLogSwitch) {
            Log.i(TAG, str + ": " + str2);
        }
    }

    public static void w(String str, String str2) {
        if (mLogSwitch) {
            Log.w(TAG, str + ": " + str2);
        }
    }
}
