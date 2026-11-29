package com.oplus.utrace.sdk;

import android.net.Uri;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class UTraceCompat {
    public static final UTraceCompat INSTANCE = new UTraceCompat();
    private static final JSONObject jsonStr = new JSONObject();
    private static final UTraceContext utraceContext = null;

    private UTraceCompat() {
    }

    public static /* synthetic */ UTraceContext readFromBundle$default(UTraceCompat uTraceCompat, Bundle bundle, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        if ((i & 4) != 0) {
            str2 = "";
        }
        return uTraceCompat.readFromBundle(bundle, str, str2);
    }

    public static /* synthetic */ UTraceContext readFromUri$default(UTraceCompat uTraceCompat, Uri uri, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        if ((i & 4) != 0) {
            str2 = "";
        }
        return uTraceCompat.readFromUri(uri, str, str2);
    }

    public static /* synthetic */ Bundle writeToBundle$default(UTraceCompat uTraceCompat, UTraceContext uTraceContext, Bundle bundle, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "";
        }
        if ((i & 8) != 0) {
            str2 = "";
        }
        return uTraceCompat.writeToBundle(uTraceContext, bundle, str, str2);
    }

    public static /* synthetic */ Uri.Builder writeToUri$default(UTraceCompat uTraceCompat, UTraceContext uTraceContext, Uri.Builder builder, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "";
        }
        if ((i & 8) != 0) {
            str2 = "";
        }
        return uTraceCompat.writeToUri(uTraceContext, builder, str, str2);
    }

    public final UTraceContext readFromBundle(Bundle bundle, String legacyKey, String newKey) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(legacyKey, "legacyKey");
        Intrinsics.checkNotNullParameter(newKey, "newKey");
        return utraceContext;
    }

    public final UTraceContext readFromJsonString(String jsonString) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        return utraceContext;
    }

    public final UTraceContext readFromUri(Uri uri, String legacyKey, String newKey) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(legacyKey, "legacyKey");
        Intrinsics.checkNotNullParameter(newKey, "newKey");
        return utraceContext;
    }

    public final Bundle writeToBundle(UTraceContext ctx, Bundle bundle, String legacyKey, String newKey) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(legacyKey, "legacyKey");
        Intrinsics.checkNotNullParameter(newKey, "newKey");
        return bundle;
    }

    public final String writeToJsonString(UTraceContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        String string = jsonStr.toString();
        Intrinsics.checkNotNullExpressionValue(string, "jsonStr.toString()");
        return string;
    }

    public final Uri.Builder writeToUri(UTraceContext ctx, Uri.Builder uriBuilder, String legacyKey, String newKey) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(uriBuilder, "uriBuilder");
        Intrinsics.checkNotNullParameter(legacyKey, "legacyKey");
        Intrinsics.checkNotNullParameter(newKey, "newKey");
        return uriBuilder;
    }
}
