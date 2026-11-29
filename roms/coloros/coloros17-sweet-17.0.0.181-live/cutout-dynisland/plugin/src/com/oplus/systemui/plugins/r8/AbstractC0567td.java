package com.oplus.systemui.plugins.r8;

import com.oplus.pantanal.log.common.ILog;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.td, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0567td {
    public static String a(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter("policyName", "key");
        if (StringsKt__StringsKt.trim((CharSequence) json).toString().length() == 0) {
            return "";
        }
        try {
            String strOptString = new JSONObject(json).optString("policyName");
            Intrinsics.checkNotNullExpressionValue(strOptString, "initDataJsonObject.optString(key)");
            return strOptString;
        } catch (Throwable th) {
            Throwable thA = Result.a(kotlin.b.a(th));
            if (thA == null) {
                return "";
            }
            ILog.DefaultImpls.w$default(Oh.b, "JsonUtils", com.heytap.log.a.h("getPolicyName error:", thA.getMessage(), ",json = ", json), false, null, false, 0, false, null, 252, null);
            return "";
        }
    }
}
