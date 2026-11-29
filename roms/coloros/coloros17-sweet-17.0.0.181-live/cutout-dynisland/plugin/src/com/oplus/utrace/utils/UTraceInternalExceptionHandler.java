package com.oplus.utrace.utils;

import android.content.Context;
import android.util.Log;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.utrace.lib.HLogConst;
import com.oplus.utrace.sdk.UTraceApp;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: loaded from: classes.dex */
public final class UTraceInternalExceptionHandler implements Thread.UncaughtExceptionHandler {
    public UTraceInternalExceptionHandler() {
        Context context = UTraceApp.mContext;
        if (context != null) {
            DcsWrapper.INSTANCE.init(context);
        }
    }

    private final void report(Thread thread, Throwable th) {
        Context context = UTraceApp.mContext;
        if (context == null) {
            return;
        }
        String qualifiedName = Reflection.getOrCreateKotlinClass(th.getClass()).getQualifiedName();
        if (qualifiedName == null) {
            qualifiedName = "unknown";
        }
        Pair pair = new Pair("exception_class", qualifiedName);
        String message = th.getMessage();
        if (message == null) {
            message = th.toString();
        }
        Pair pair2 = new Pair("exception_message", message);
        Pair pair3 = new Pair("callstack", AbstractC0324kl.N(th));
        Pair pair4 = new Pair("thread_name", thread.getName());
        Pair pair5 = new Pair("process_name", UtilsKt.getProcessName(context));
        Pair pair6 = new Pair("sdk_version", "2.0.48-f378a7d-20260327-022527");
        Pair pair7 = new Pair("app_name", context.getPackageName());
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "context.packageName");
        DcsWrapper.INSTANCE.report(DcsCommon.LOG_TAG_INTERNAL, DcsCommon.EVENT_ID_CAUGHT_EXCEPTION, a.K(pair, pair2, pair3, pair4, pair5, pair6, pair7, new Pair("app_version", UtilsKt.getAppVersionName(context, packageName)), new Pair("module_name", UTraceApp.moduleName), new Pair("exception_timestamp", new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date(System.currentTimeMillis())))));
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread t, Throwable e) throws Throwable {
        StackTraceElement stackTraceElement;
        Object objA;
        Intrinsics.checkNotNullParameter(t, "t");
        Intrinsics.checkNotNullParameter(e, "e");
        StackTraceElement[] stackTrace = e.getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "e.stackTrace");
        int length = stackTrace.length;
        int i = 0;
        loop0: while (true) {
            if (i >= length) {
                stackTraceElement = null;
                break;
            }
            stackTraceElement = stackTrace[i];
            String[] strArr = {"com.oplus.utrace", HLogConst.HLOG_PKG};
            for (int i2 = 0; i2 < 2; i2++) {
                String str = strArr[i2];
                String className = stackTraceElement.getClassName();
                Intrinsics.checkNotNullExpressionValue(className, "element.className");
                if (StringsKt__StringsJVMKt.startsWith$default(className, str + '.', false, 2, null)) {
                    break loop0;
                }
            }
            i++;
        }
        if (!Intrinsics.areEqual(stackTraceElement != null ? Boolean.valueOf(!Intrinsics.areEqual(stackTraceElement.getClassName(), Reflection.getOrCreateKotlinClass(SafeHandlerThread.class).getQualifiedName())) : null, Boolean.TRUE)) {
            throw e;
        }
        try {
            Logs.INSTANCE.w("UTrace.Sdk.Exception", "caught exception in thread '" + t.getName() + "': " + e, e);
            report(t, e);
            objA = Unit.a;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        if (Result.a(objA) == null || !Logs.INSTANCE.getDebuggable()) {
            return;
        }
        Log.e("UTrace.Sdk.Exception", "caught exception in uncaughtException: " + e, e);
    }
}
