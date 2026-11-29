package com.opos.process.bridge.provider;

import android.text.TextUtils;
import android.util.Log;
import dc.a;

/* JADX INFO: loaded from: classes2.dex */
public class ProcessBridgeLog {
    private static final int MAX_LENGTH = 1100;
    private static final String TAG = "ProcessBridge";
    private static IProcessBridgeLog iLog;

    public static void d(String str, String str2) {
        log(3, str, str2, null);
    }

    public static void e(String str, String str2) {
        log(6, str, str2, null);
    }

    private static String getTagMessage(String str, String str2) {
        return a.f("[", str, "]:", str2);
    }

    public static void i(String str, String str2) {
        log(4, str, str2, null);
    }

    private static void log(int i9, String str, String str2, Throwable th) {
        if (iLog == null || TextUtils.isEmpty(str2)) {
            return;
        }
        String tagMessage = getTagMessage(str, str2);
        if (th != null) {
            tagMessage = tagMessage + '\n' + Log.getStackTraceString(th);
        }
        int length = tagMessage.length();
        int i10 = length / MAX_LENGTH;
        if (i10 <= 0) {
            iLog.println(i9, TAG, tagMessage);
            return;
        }
        IProcessBridgeLog iProcessBridgeLog = iLog;
        int i11 = MAX_LENGTH;
        iProcessBridgeLog.println(i9, TAG, tagMessage.substring(0, MAX_LENGTH));
        int i12 = 1;
        while (i12 < i10) {
            IProcessBridgeLog iProcessBridgeLog2 = iLog;
            int i13 = i11 + MAX_LENGTH;
            iProcessBridgeLog2.println(i9, TAG, tagMessage.substring(i11, i13));
            i12++;
            i11 = i13;
        }
        if (i11 != length) {
            iLog.println(i9, TAG, tagMessage.substring(i11, length));
        }
    }

    public static void setLog(IProcessBridgeLog iProcessBridgeLog) {
        iLog = iProcessBridgeLog;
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
