package com.oplus.utrace.utils;

import android.content.Context;
import android.os.Handler;
import com.oplus.systemui.plugins.common.track.c;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.utrace.sdk.UTraceApp;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.a;
import kotlin.b;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class TraceUtil {
    public static final TraceUtil INSTANCE = new TraceUtil();
    private static final InterfaceC0206ge commonThread$delegate = a.b(new Function0<SafeHandlerThread>() { // from class: com.oplus.utrace.utils.TraceUtil$commonThread$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final SafeHandlerThread invoke() {
            return TraceUtil.newHandlerThread$utrace_sdk_log_logRelease("UTrace.Sdk.CommonLooper");
        }
    });

    private TraceUtil() {
    }

    @JvmStatic
    public static final Pair<String, String> generateFileNamePrefix$utrace_sdk_log_logRelease(Context context, String moduleName) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Regex regex = new Regex("[^0-9a-zA-Z]+");
        String processName = UtilsKt.getProcessName(context);
        if (StringsKt.o(':', processName)) {
            strSubstring = processName.substring(StringsKt.w(':', processName) + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
            if (StringsKt.isBlank(strSubstring)) {
                strSubstring = "unknown";
            }
        } else {
            strSubstring = "main";
        }
        return new Pair<>(regex.replace(strSubstring, "_"), regex.replace(F2.S("_", new String[]{context.getPackageName(), moduleName}), "_"));
    }

    public static /* synthetic */ Pair generateFileNamePrefix$utrace_sdk_log_logRelease$default(Context context, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = UTraceApp.moduleName;
        }
        return generateFileNamePrefix$utrace_sdk_log_logRelease(context, str);
    }

    @JvmStatic
    public static final String generateLogPrefix$utrace_sdk_log_logRelease(Object obj) {
        return "[" + UTraceApp.moduleName + '|' + UtilsKt.getProcessName(UTraceApp.mContext) + ']';
    }

    public static /* synthetic */ String generateLogPrefix$utrace_sdk_log_logRelease$default(Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = null;
        }
        return generateLogPrefix$utrace_sdk_log_logRelease(obj);
    }

    @JvmStatic
    public static final SafeHandlerThread newHandlerThread$utrace_sdk_log_logRelease(String name) {
        Object objA;
        Intrinsics.checkNotNullParameter(name, "name");
        try {
            SafeHandlerThread safeHandlerThread = new SafeHandlerThread(name);
            safeHandlerThread.setExceptionHandler(new UTraceInternalExceptionHandler());
            safeHandlerThread.start();
            objA = safeHandlerThread;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        boolean z = objA instanceof Result.Failure;
        Object obj = objA;
        if (z) {
            obj = null;
        }
        return (SafeHandlerThread) obj;
    }

    @JvmStatic
    public static final void quit$utrace_sdk_log_logRelease() {
        Handler handler;
        TraceUtil traceUtil = INSTANCE;
        SafeHandlerThread commonThread = traceUtil.getCommonThread();
        if (commonThread != null && (handler = commonThread.getHandler()) != null) {
            handler.removeCallbacksAndMessages(null);
        }
        SafeHandlerThread commonThread2 = traceUtil.getCommonThread();
        if (commonThread2 != null) {
            commonThread2.quit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runSafeThread$lambda$6(Function0 block) {
        Object objA;
        Intrinsics.checkNotNullParameter(block, "$block");
        try {
            block.invoke();
            objA = Unit.a;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs.INSTANCE.e("UTrace.Sdk.Utils", "runSafeThread exception=" + thA);
        }
    }

    @JvmStatic
    public static final void runSafeThread$utrace_sdk_log_logRelease(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        new Thread(new c(block, 1)).start();
    }

    public final SafeHandlerThread getCommonThread() {
        return (SafeHandlerThread) commonThread$delegate.getValue();
    }
}
