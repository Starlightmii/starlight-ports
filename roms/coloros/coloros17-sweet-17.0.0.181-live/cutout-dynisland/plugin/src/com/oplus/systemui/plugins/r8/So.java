package com.oplus.systemui.plugins.r8;

import com.oplus.pantanal.plugin.PluginFileUtilsKt;
import com.oplus.utrace.sdk.CompletionType;
import com.oplus.utrace.sdk.UTrace;
import com.oplus.utrace.sdk.UTraceContext;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class So {
    public static final LinkedHashMap a = new LinkedHashMap();
    public static final boolean b = true;

    public static void a() {
        CompletionType type = CompletionType.GOAHEAD;
        Intrinsics.checkNotNullParameter("tranceNode_A_4000", "key");
        Intrinsics.checkNotNullParameter(type, "type");
        UTraceContext uTraceContextB = b("tranceNode_A_4000");
        if (!c(uTraceContextB)) {
            Ze.f("UTraceIntentUtils", "call end(),isUTraceAvailable false");
            return;
        }
        if (uTraceContextB != null) {
            UTrace.end(uTraceContextB, type, false);
        }
        ThreadLocal threadLocal = (ThreadLocal) a.get("tranceNode_A_4000");
        if (threadLocal == null) {
            return;
        }
        threadLocal.remove();
    }

    public static final UTraceContext b(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        LinkedHashMap linkedHashMap = a;
        ThreadLocal threadLocal = (ThreadLocal) linkedHashMap.get(key);
        if (threadLocal == null) {
            threadLocal = new ThreadLocal();
            linkedHashMap.put(key, threadLocal);
        }
        return (UTraceContext) threadLocal.get();
    }

    public static final boolean c(UTraceContext uTraceContext) {
        if (uTraceContext == null) {
            Ze.e("UTraceIntentUtils", "call isUTraceAvailable(),UTraceContext is null!");
        }
        return b && uTraceContext != null && Intrinsics.areEqual(com.pantanal.server.content.utils.b.a("com.pantanal.server.utrace.switch", PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON), PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON);
    }

    public static final void d(String str, UTraceContext uTraceContext) {
        if (c(uTraceContext)) {
            LinkedHashMap linkedHashMap = a;
            ThreadLocal threadLocal = (ThreadLocal) linkedHashMap.get(str);
            if (threadLocal == null) {
                threadLocal = new ThreadLocal();
                linkedHashMap.put(str, threadLocal);
            }
            threadLocal.set(uTraceContext);
        }
    }

    public static final void e(UTraceContext uTraceContext, int i, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Ze.f("UTraceIntentUtils", Intrinsics.stringPlus("StaticSDK_UTrace start spanName:", Integer.valueOf(i)));
        if (!b || !Intrinsics.areEqual(com.pantanal.server.content.utils.b.a("com.pantanal.server.utrace.switch", PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON), PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON)) {
            Ze.f("UTraceIntentUtils", "call start(),isUTraceAvailable false");
            return;
        }
        if (uTraceContext != null) {
            d(key, UTrace.start(uTraceContext, null, String.valueOf(i)));
            return;
        }
        UTraceContext uTraceContextB = b(key);
        if (uTraceContextB == null) {
            return;
        }
        d(key, UTrace.start(uTraceContextB, null, String.valueOf(i)));
    }
}
