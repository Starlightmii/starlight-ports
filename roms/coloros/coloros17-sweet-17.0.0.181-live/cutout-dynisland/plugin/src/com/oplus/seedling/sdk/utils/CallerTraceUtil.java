package com.oplus.seedling.sdk.utils;

import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.plugins.r8.Oh;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class CallerTraceUtil {
    public static final CallerTraceUtil INSTANCE = new CallerTraceUtil();
    private static final int NUM_5 = 5;
    private static final String TAG = "CallerTraceUtil";

    private CallerTraceUtil() {
    }

    @JvmStatic
    private static final String getCaller(String str, StackTraceElement[] stackTraceElementArr, int i) {
        Object objA;
        if (stackTraceElementArr == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append("\n");
        try {
            int iMin = Math.min(stackTraceElementArr.length, i);
            for (int i2 = 0; i2 < iMin; i2++) {
                sb.append(stackTraceElementArr[i2]);
                sb.append("\n");
            }
            objA = Unit.a;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.e$default(Oh.b, TAG, "getCaller error:" + thA, false, null, false, 0, false, null, 252, null);
        }
        sb.append("\n");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
        return string;
    }

    @JvmStatic
    public static final String getCallerTrace(String tag, StackTraceElement[] stackTraceElementArr) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return getCaller(tag, stackTraceElementArr, 5);
    }
}
