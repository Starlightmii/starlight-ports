package com.oplus.utrace.utils;

import android.content.Context;
import com.oplus.statistics.OplusTrack;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.utrace.hlog.HLogFilesCollector;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.a;
import kotlin.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class DcsWrapper {
    private static boolean available;
    private static Context context;
    private static boolean directReport;
    public static final DcsWrapper INSTANCE = new DcsWrapper();
    private static final InterfaceC0206ge logPrefix$delegate = a.b(new Function0<String>() { // from class: com.oplus.utrace.utils.DcsWrapper$logPrefix$2
        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return TraceUtil.generateLogPrefix$utrace_sdk_log_logRelease$default(null, 1, null);
        }
    });
    private static final String[] directApps = {"com.oplus.utrace", "com.oplus.pantanal.ums"};
    private static String packageName = "";
    private static String versionName = "";

    private DcsWrapper() {
    }

    private final void setAvailable(boolean z) {
        available = z;
    }

    private final void setContext(Context context2) {
        context = context2;
    }

    private final void setPackageName(String str) {
        packageName = str;
    }

    private final void setVersionName(String str) {
        versionName = str;
    }

    public final boolean getAvailable$utrace_sdk_log_logRelease() {
        return available;
    }

    public final Context getContext$utrace_sdk_log_logRelease() {
        return context;
    }

    public final boolean getDirectReport() {
        return directReport;
    }

    public final String getLogPrefix$utrace_sdk_log_logRelease() {
        return (String) logPrefix$delegate.getValue();
    }

    public final String getPackageName$utrace_sdk_log_logRelease() {
        return packageName;
    }

    public final String getVersionName$utrace_sdk_log_logRelease() {
        return versionName;
    }

    public final void init(Context context2) {
        Object objA;
        Intrinsics.checkNotNullParameter(context2, "context");
        if (context != null) {
            return;
        }
        setContext(context2);
        String packageName2 = context2.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName2, "context.packageName");
        setPackageName(packageName2);
        setVersionName(UtilsKt.getAppVersionName(context2, packageName));
        Logs.INSTANCE.d("UTrace.Sdk.DcsWrapper", getLogPrefix$utrace_sdk_log_logRelease() + " init() packageName=" + packageName + " versionName=" + versionName + " context=" + context2);
        if (!F2.Q(directApps, packageName)) {
            directReport = false;
            setAvailable(true);
            return;
        }
        try {
            OplusTrack.init(context2);
            directReport = true;
            setAvailable(true);
            objA = Unit.a;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs.INSTANCE.w("UTrace.Sdk.DcsWrapper", INSTANCE.getLogPrefix$utrace_sdk_log_logRelease() + " init() exception=" + thA);
        }
    }

    public final void report(String logTag, String eventId, Map<String, String> data) {
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Intrinsics.checkNotNullParameter(data, "data");
        Context context2 = context;
        if (context2 == null) {
            return;
        }
        Logs logs = Logs.INSTANCE;
        if (logs.getDebuggable()) {
            logs.i("UTrace.Sdk.DcsWrapper", getLogPrefix$utrace_sdk_log_logRelease() + " report(" + logTag + ',' + eventId + ") available=" + available + " directReport=" + directReport + " data=" + data + " context=" + context);
        }
        if (available) {
            if (directReport) {
                OplusTrack.onCommon(context2, DcsCommon.APP_ID, logTag, eventId, data);
            } else {
                HLogFilesCollector.Companion.delegateReport$utrace_sdk_log_logRelease(context2, DcsCommon.APP_ID, logTag, eventId, data);
            }
        }
    }

    public final void setDirectReport(boolean z) {
        directReport = z;
    }
}
