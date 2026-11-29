package com.heytap.msp.ipc.client;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class MspIPCLog {
    private static final int MAX_LENGTH = 1100;
    private static IMspIPCLog iLog;

    public static void d(String str, String str2) {
        log(3, str, str2, null);
    }

    public static void e(String str, String str2) {
        log(6, str, str2, null);
    }

    public static void i(String str, String str2) {
        log(4, str, str2, null);
    }

    private static void log(int i9, String str, String str2, Throwable th) {
        if (iLog == null || TextUtils.isEmpty(str2)) {
            return;
        }
        if (th != null) {
            str2 = str2 + '\n' + Log.getStackTraceString(th);
        }
        int length = str2.length();
        int i10 = length / MAX_LENGTH;
        if (i10 <= 0) {
            iLog.println(i9, str, str2);
            return;
        }
        IMspIPCLog iMspIPCLog = iLog;
        int i11 = MAX_LENGTH;
        iMspIPCLog.println(i9, str, str2.substring(0, MAX_LENGTH));
        int i12 = 1;
        while (i12 < i10) {
            IMspIPCLog iMspIPCLog2 = iLog;
            int i13 = i11 + MAX_LENGTH;
            iMspIPCLog2.println(i9, str, str2.substring(i11, i13));
            i12++;
            i11 = i13;
        }
        if (i11 != length) {
            iLog.println(i9, str, str2.substring(i11, length));
        }
    }

    public static void setLog(IMspIPCLog iMspIPCLog) {
        iLog = iMspIPCLog;
    }

    public static void v(String str, String str2) {
        log(2, str, str2, null);
    }

    public static void w(String str, String str2) {
        log(5, str, str2, null);
    }

    public static void d(String str, String str2, Throwable th) {
        log(3, str, str2, th);
    }

    public static void e(String str, String str2, Throwable th) {
        log(6, str, str2, th);
    }

    public static void i(String str, String str2, Throwable th) {
        log(4, str, str2, th);
    }

    public static void v(String str, String str2, Throwable th) {
        log(2, str, str2, th);
    }

    public static void w(String str, String str2, Throwable th) {
        log(5, str, str2, th);
    }
}
