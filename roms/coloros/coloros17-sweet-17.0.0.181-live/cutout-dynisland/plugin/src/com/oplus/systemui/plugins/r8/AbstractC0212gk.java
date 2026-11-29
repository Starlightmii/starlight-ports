package com.oplus.systemui.plugins.r8;

import com.oplus.pantanal.log.common.ILog;
import com.oplus.wrapper.os.Trace;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.gk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0212gk {
    public static final void a(String description) {
        Object objA;
        Intrinsics.checkNotNullParameter(description, "description");
        try {
            Trace.traceBegin(Trace.TRACE_TAG_VIEW, description);
            objA = Unit.a;
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.w$default(Oh.b, "STraceUtils", "traceBegin error:" + thA, false, null, false, 0, false, null, 252, null);
        }
    }

    public static final void b() {
        Object objA;
        try {
            Trace.traceEnd(Trace.TRACE_TAG_VIEW);
            objA = Unit.a;
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.w$default(Oh.b, "STraceUtils", "traceEnd error:" + thA, false, null, false, 0, false, null, 252, null);
        }
    }
}
