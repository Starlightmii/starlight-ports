package com.oplus.systemui.plugins.r8;

import android.net.Uri;
import com.oplus.pantanal.plugin.PluginFileUtilsKt;
import com.oplus.utrace.sdk.CompletionType;
import com.oplus.utrace.sdk.UTrace;
import com.oplus.utrace.sdk.UTraceCompat;
import com.oplus.utrace.sdk.UTraceContext;
import com.pantanal.server.content.utils.UTraceUtils$ErrorType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class Uo {
    public static final /* synthetic */ int a = 0;

    static {
        new LinkedHashMap();
    }

    public static final void a(UTraceContext uTraceContext, Map tags) {
        Intrinsics.checkNotNullParameter(tags, "tags");
        if (h(uTraceContext) && uTraceContext != null) {
            UTrace.addSpanTags(uTraceContext, tags);
            Ze.a("UTraceUtils", "[addSpanTags]  tags:" + tags + ", uTraceContext:" + uTraceContext);
        }
    }

    public static final void b(UTraceContext uTraceContext, Map tags) {
        Intrinsics.checkNotNullParameter(tags, "tags");
        if (uTraceContext == null) {
            return;
        }
        UTrace.addTraceTags(uTraceContext, tags);
        Ze.e("UTraceUtils", "[addTraceTags] tags:" + tags + ", uTraceContext:" + uTraceContext);
    }

    public static final Uri c(UTraceContext uTraceContext, Uri uri) {
        UTraceContext uTraceContext2;
        Uri resultUri;
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (!h(uTraceContext)) {
            return uri;
        }
        if (uTraceContext == null) {
            uTraceContext2 = uTraceContext;
            resultUri = uri;
        } else {
            Uri.Builder builder = uri.buildUpon();
            UTraceCompat uTraceCompat = UTraceCompat.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(builder, "builder");
            uTraceContext2 = uTraceContext;
            resultUri = UTraceCompat.writeToUri$default(uTraceCompat, uTraceContext2, builder, "UTranceCtx", null, 8, null).build();
        }
        Ze.e("UTraceUtils", "[appendTraceContextToUri] uTraceContext:" + uTraceContext2 + ", uri:" + uri + ", resultUri:" + resultUri);
        Intrinsics.checkNotNullExpressionValue(resultUri, "resultUri");
        return resultUri;
    }

    public static final Uri d(UTraceContext uTraceContext, Uri uri, int i) {
        UTraceContext uTraceContext2;
        Uri resultUri;
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (!h(uTraceContext)) {
            Uri uriBuild = uri.buildUpon().appendQueryParameter("platformVersion", String.valueOf(i)).build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "uri.buildUpon()\n        …rsion.toString()).build()");
            return uriBuild;
        }
        if (uTraceContext == null) {
            resultUri = uri.buildUpon().appendQueryParameter("platformVersion", String.valueOf(i)).build();
            uTraceContext2 = uTraceContext;
        } else {
            Uri.Builder builder = uri.buildUpon();
            builder.appendQueryParameter("platformVersion", String.valueOf(i));
            UTraceCompat uTraceCompat = UTraceCompat.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(builder, "builder");
            uTraceContext2 = uTraceContext;
            resultUri = UTraceCompat.writeToUri$default(uTraceCompat, uTraceContext2, builder, "UTranceCtx", null, 8, null).build();
        }
        Ze.a("UTraceUtils", "[appendTraceContextToUri] uTraceContext:" + uTraceContext2 + ", uri:" + uri + ", resultUri:" + resultUri);
        Intrinsics.checkNotNullExpressionValue(resultUri, "resultUri");
        return resultUri;
    }

    public static void e(UTraceContext uTraceContext) {
        CompletionType completionType = CompletionType.GOAHEAD;
        synchronized (Uo.class) {
            Intrinsics.checkNotNullParameter(completionType, "completionType");
            if (h(uTraceContext)) {
                if (uTraceContext != null) {
                    UTrace.end$default(uTraceContext, completionType, false, 4, null);
                    Ze.a("UTraceUtils", Intrinsics.stringPlus("[end] uTraceContext:", uTraceContext));
                }
            }
        }
    }

    public static void f(UTraceContext uTraceContext, UTraceUtils$ErrorType errorType, String errorInfo, int i) {
        String str;
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        Intrinsics.checkNotNullParameter("", "methodName");
        Intrinsics.checkNotNullParameter("", "className");
        if (h(uTraceContext)) {
            if (To.a[errorType.ordinal()] == 1) {
                str = errorType.name() + ":::" + errorInfo;
            } else {
                str = errorType.name() + ':' + errorInfo;
            }
            if (uTraceContext != null) {
                UTrace.error(uTraceContext, i, str);
            }
            Ze.a("UTraceUtils", "[error]  errorCode:" + i + ", errorType:" + errorType + ", uTraceContext:" + uTraceContext + ", errorInfo:" + errorInfo);
        }
    }

    public static final UTraceContext g(Uri uri) {
        Ze.a("UTraceUtils", Intrinsics.stringPlus("[getCtxFromUri] uri:", uri));
        if (uri != null) {
            UTraceContext fromUri$default = UTraceCompat.readFromUri$default(UTraceCompat.INSTANCE, uri, "UTranceCtx", null, 4, null);
            Ze.a("UTraceUtils", Intrinsics.stringPlus("[getCtxFromUri] uTraceContext:", fromUri$default));
            if (h(fromUri$default)) {
                return fromUri$default;
            }
        }
        return null;
    }

    public static final boolean h(UTraceContext uTraceContext) {
        return uTraceContext != null && Intrinsics.areEqual(com.pantanal.server.content.utils.b.a("com.pantanal.server.utrace.switch", PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON), PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON);
    }

    public static final synchronized UTraceContext i(String traceNode, UTraceContext uTraceContext) {
        Intrinsics.checkNotNullParameter(traceNode, "traceNode");
        UTraceContext uTraceContextStart$default = null;
        if (!h(uTraceContext)) {
            return null;
        }
        if (uTraceContext != null) {
            uTraceContextStart$default = UTrace.start$default(uTraceContext, null, traceNode, 2, null);
            Ze.a("UTraceUtils", "[start] traceNode:" + traceNode + ", innerCtx:" + uTraceContext);
        }
        return uTraceContextStart$default;
    }
}
