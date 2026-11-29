package com.heytap.baselib.utils;

import android.util.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/heytap/baselib/utils/TLog;", "", "<init>", "()V", "", "tag", "msg", "", "t", "Lkotlin/n;", "e", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "w", "i", "(Ljava/lang/String;Ljava/lang/String;)V", "d", "DEFAULT_TAG", "Ljava/lang/String;", "", "isDebug", "Z", "()Z", "setDebug", "(Z)V", "lib_utils_release"}, k = 1, mv = {1, 4, 0})
public final class TLog {
    private static final String DEFAULT_TAG = "TLog";
    public static final TLog INSTANCE = new TLog();
    private static boolean isDebug;

    private TLog() {
    }

    public static /* synthetic */ void d$default(TLog tLog, String str, String str2, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            str = DEFAULT_TAG;
        }
        tLog.d(str, str2);
    }

    public static /* synthetic */ void e$default(TLog tLog, String str, String str2, Throwable th, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            str = DEFAULT_TAG;
        }
        if ((i9 & 2) != 0) {
            str2 = "";
        }
        tLog.e(str, str2, th);
    }

    public static /* synthetic */ void i$default(TLog tLog, String str, String str2, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            str = DEFAULT_TAG;
        }
        tLog.i(str, str2);
    }

    public static /* synthetic */ void w$default(TLog tLog, String str, String str2, Throwable th, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            str = DEFAULT_TAG;
        }
        if ((i9 & 2) != 0) {
            str2 = "";
        }
        tLog.w(str, str2, th);
    }

    public final void d(String tag, String msg) {
        j.h(tag, "tag");
        j.h(msg, "msg");
        if (isDebug) {
            Log.d(tag, msg);
        }
    }

    public final void e(String tag, String msg, Throwable t4) {
        j.h(tag, "tag");
        j.h(msg, "msg");
        j.h(t4, "t");
        if (isDebug) {
            Log.e(tag, msg, t4);
        }
    }

    public final void i(String tag, String msg) {
        j.h(tag, "tag");
        j.h(msg, "msg");
        if (isDebug) {
            Log.i(tag, msg);
        }
    }

    public final boolean isDebug() {
        return isDebug;
    }

    public final void setDebug(boolean z10) {
        isDebug = z10;
    }

    public final void w(String tag, String msg, Throwable t4) {
        j.h(tag, "tag");
        j.h(msg, "msg");
        j.h(t4, "t");
        if (isDebug) {
            Log.w(tag, msg, t4);
        }
    }
}
