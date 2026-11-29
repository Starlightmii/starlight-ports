package com.oplus.systemui.plugins.r8;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import com.oplus.utrace.sdk.ULog;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class Ze {
    public static final kotlinx.coroutines.android.a a;
    public static boolean b;
    public static boolean c;
    public static int d;

    static {
        Uri.parse("content://com.oplus.pantanal.ums.decision/log_switch_status");
        R8 r8 = R8.a;
        a = Nf.a;
        new C0642w4(new Handler(Looper.getMainLooper()), 3);
        b = true;
        d = 2;
        c = true;
    }

    public static final void a(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (d <= 3) {
            if (!c) {
                ULog.d(Intrinsics.stringPlus("StaticSDK.", tag), message + ",in version 1.1.48-beta949a1af-SNAPSHOT");
                return;
            }
            ULog.d(Intrinsics.stringPlus("StaticSDK.", tag), "(" + ((Object) Thread.currentThread().getName()) + ')' + message + ",in version 1.1.48-beta949a1af-SNAPSHOT");
        }
    }

    public static final void b(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (b) {
            if (!c) {
                ULog.d(Intrinsics.stringPlus("StaticSDK.", tag), message);
                return;
            }
            ULog.d(Intrinsics.stringPlus("StaticSDK.", tag), "(" + ((Object) Thread.currentThread().getName()) + ')' + message);
        }
    }

    public static final void c(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (d <= 6) {
            if (!c) {
                ULog.e(Intrinsics.stringPlus("StaticSDK.", tag), message + ",in version 1.1.48-beta949a1af-SNAPSHOT");
                return;
            }
            ULog.e(Intrinsics.stringPlus("StaticSDK.", tag), "(" + ((Object) Thread.currentThread().getName()) + ')' + message + ",in version 1.1.48-beta949a1af-SNAPSHOT");
        }
    }

    public static final void d(String tag, String message, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (d <= 6) {
            if (!c) {
                ULog.e(Intrinsics.stringPlus("StaticSDK.", tag), message + ",in version 1.1.48-beta949a1af-SNAPSHOT", th);
                return;
            }
            ULog.e(Intrinsics.stringPlus("StaticSDK.", tag), "(" + ((Object) Thread.currentThread().getName()) + ')' + message + ",in version 1.1.48-beta949a1af-SNAPSHOT", th);
        }
    }

    public static final void e(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (d <= 4) {
            if (!c) {
                ULog.i(Intrinsics.stringPlus("StaticSDK.", tag), message + ",in version 1.1.48-beta949a1af-SNAPSHOT");
                return;
            }
            ULog.i(Intrinsics.stringPlus("StaticSDK.", tag), "(" + ((Object) Thread.currentThread().getName()) + ')' + message + ",in version 1.1.48-beta949a1af-SNAPSHOT");
        }
    }

    public static final void f(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (d <= 2) {
            if (!c) {
                ULog.v(Intrinsics.stringPlus("StaticSDK.", tag), message + ",in version 1.1.48-beta949a1af-SNAPSHOT");
                return;
            }
            ULog.v(Intrinsics.stringPlus("StaticSDK.", tag), "(" + ((Object) Thread.currentThread().getName()) + ')' + message + ",in version 1.1.48-beta949a1af-SNAPSHOT");
        }
    }

    public static final void g(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (d <= 5) {
            if (!c) {
                ULog.w(Intrinsics.stringPlus("StaticSDK.", tag), message + ",in version 1.1.48-beta949a1af-SNAPSHOT");
                return;
            }
            ULog.w(Intrinsics.stringPlus("StaticSDK.", tag), "(" + ((Object) Thread.currentThread().getName()) + ')' + message + ",in version 1.1.48-beta949a1af-SNAPSHOT");
        }
    }
}
