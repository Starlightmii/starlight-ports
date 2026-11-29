package com.oplus.seedling.sdk.seedling;

import kotlin.Result;
import kotlin.b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;
import pantanal.foundation.utils.RequiresVersionSdk;
import pantanal.foundation.utils.VersionSdk;

/* JADX INFO: loaded from: classes.dex */
public final class SeedlingIntentKt {
    @RequiresVersionSdk(version = VersionSdk.SDK_1_0_30)
    public static final String getPolicyName(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (StringsKt__StringsKt.trim((CharSequence) str).toString().length() == 0) {
            return "";
        }
        try {
            String strOptString = new JSONObject(str).optString("policyName");
            Intrinsics.checkNotNullExpressionValue(strOptString, "initDataJsonObject.optString(key)");
            return strOptString;
        } catch (Throwable th) {
            Result.a(b.a(th));
            return "";
        }
    }
}
