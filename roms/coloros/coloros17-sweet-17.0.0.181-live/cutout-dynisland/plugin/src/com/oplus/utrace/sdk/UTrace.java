package com.oplus.utrace.sdk;

import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class UTrace {
    public static final UTrace INSTANCE = new UTrace();
    private static final UTraceContext utraceContext = new UTraceContext();

    private UTrace() {
    }

    @JvmStatic
    public static final void addSpanTags(UTraceContext myCtx, Map<String, String> tags) {
        Intrinsics.checkNotNullParameter(myCtx, "myCtx");
        Intrinsics.checkNotNullParameter(tags, "tags");
    }

    @JvmStatic
    public static final void addTraceTags(UTraceContext myCtx, Map<String, String> tags) {
        Intrinsics.checkNotNullParameter(myCtx, "myCtx");
        Intrinsics.checkNotNullParameter(tags, "tags");
    }

    @JvmStatic
    public static final void clearContext() {
    }

    @JvmStatic
    public static final void end(UTraceContext myCtx) {
        Intrinsics.checkNotNullParameter(myCtx, "myCtx");
        end$default(myCtx, null, false, 6, null);
    }

    public static /* synthetic */ void end$default(UTraceContext uTraceContext, CompletionType completionType, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            completionType = CompletionType.GOAHEAD;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        end(uTraceContext, completionType, z);
    }

    @JvmStatic
    public static final void error(UTraceContext uTraceContext, int i, String errorInfo) {
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
    }

    @JvmStatic
    public static final UTraceContext getContext() {
        return utraceContext;
    }

    @JvmStatic
    public static final void setContext(UTraceContext myCtx) {
        Intrinsics.checkNotNullParameter(myCtx, "myCtx");
    }

    @JvmStatic
    public static final void setFlag(UTraceContext myCtx, int i, long j) {
        Intrinsics.checkNotNullParameter(myCtx, "myCtx");
    }

    @JvmStatic
    public static final UTraceContext start(UTraceContext uTraceContext) {
        return start$default(uTraceContext, null, null, 6, null);
    }

    public static /* synthetic */ UTraceContext start$default(UTraceContext uTraceContext, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        return start(uTraceContext, str, str2);
    }

    @JvmStatic
    public static final void end(UTraceContext myCtx, CompletionType completionType) {
        Intrinsics.checkNotNullParameter(myCtx, "myCtx");
        Intrinsics.checkNotNullParameter(completionType, "completionType");
        end$default(myCtx, completionType, false, 4, null);
    }

    @JvmStatic
    public static final void error(UTraceContext myCtx, String errorInfo) {
        Intrinsics.checkNotNullParameter(myCtx, "myCtx");
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
    }

    @JvmStatic
    public static final UTraceContext start(UTraceContext uTraceContext, String str) {
        return start$default(uTraceContext, str, null, 4, null);
    }

    @JvmStatic
    public static final void end(UTraceContext myCtx, CompletionType completionType, boolean z) {
        Intrinsics.checkNotNullParameter(myCtx, "myCtx");
        Intrinsics.checkNotNullParameter(completionType, "completionType");
    }

    @JvmStatic
    public static final UTraceContext start(UTraceContext uTraceContext, String str, String str2) {
        return utraceContext;
    }
}
