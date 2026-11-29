package com.oplus.systemui.plugins.common.util;

import android.app.Notification;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import com.oplus.wrapper.os.SystemProperties;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static final boolean a = SystemProperties.getBoolean("persist.debug.parse.dump_extra", false);

    public static JSONObject a(StatusBarNotification statusBarNotification, String str) {
        Bundle bundle;
        String string;
        Notification notification = statusBarNotification.getNotification();
        if (notification == null || (bundle = notification.extras) == null || (string = bundle.getString(str)) == null || StringsKt.isBlank(string)) {
            return null;
        }
        try {
            return new JSONObject(string);
        } catch (JSONException e) {
            o.B("EntryData", "LiveAlertOptionsHelper", com.heytap.log.a.h("getJsonExtra: failed to parse JSON for key '", str, "': ", e.getMessage()), 8);
            return null;
        }
    }

    public static void b(JSONObject jSONObject, JSONObject jSONObject2, Function1 function1) {
        Iterator<String> itKeys;
        if (jSONObject2 == null || (itKeys = jSONObject2.keys()) == null) {
            return;
        }
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                if (jSONObject.has(next)) {
                    Intrinsics.checkNotNull(next);
                    if (((Boolean) function1.invoke(next)).booleanValue()) {
                    }
                }
                jSONObject.put(next, jSONObject2.get(next));
            } catch (JSONException e) {
                o.B("EntryData", "LiveAlertOptionsHelper", com.heytap.log.a.h("mergeConfigsWithFallback: failed to merge key '", next, "': ", e.getMessage()), 8);
            }
        }
    }

    public static JSONObject c(StatusBarNotification sbn, boolean z) throws JSONException {
        JSONObject jSONObject;
        Map mapD;
        Map mapD2;
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        JSONObject jSONObjectA = a(sbn, "oplusLiveAlertAppConfig");
        JSONObject jSONObjectA2 = a(sbn, "oplusLiveAlertOptions");
        if (jSONObjectA != null || jSONObjectA2 != null) {
            if (jSONObjectA == null) {
                jSONObject = jSONObjectA2;
            } else if (jSONObjectA2 == null) {
                jSONObject = jSONObjectA;
            } else {
                try {
                    jSONObject = new JSONObject(jSONObjectA.toString());
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("extensibleActionMap");
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectA2.optJSONObject("extensibleActionMap");
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = jSONObjectOptJSONObject2;
                    } else {
                        b(jSONObjectOptJSONObject, jSONObjectOptJSONObject2, new com.oplus.systemui.livealert.classic.origin.g(21, z));
                    }
                    jSONObject.put("extensibleActionMap", jSONObjectOptJSONObject);
                    b(jSONObject, jSONObjectA2, new com.oplus.systemui.livealert.classic.origin.m(8));
                } catch (JSONException e) {
                    com.heytap.log.a.q(8, "mergeConfigsWithFallback: failed to copy appConfig: ", e.getMessage(), "EntryData", "LiveAlertOptionsHelper");
                    jSONObject = jSONObjectA;
                }
            }
            if (jSONObject != null) {
                if (!z && jSONObjectA2 != null) {
                    try {
                        if (jSONObjectA2.has("dataSourcePkgName")) {
                            jSONObject.put("dataSourcePkgName", jSONObjectA2.get("dataSourcePkgName"));
                        }
                    } catch (JSONException e2) {
                        o.B("EntryData", "LiveAlertOptionsHelper", "parseLiveAlertOptions: failed to override fields: " + e2.getMessage(), 8);
                    }
                }
                if (a) {
                    o.d("EntryData", "LiveAlertOptionsHelper", "dumpOptions, hasPermission=" + z + ", sbn=" + sbn.getKey(), null, 8);
                    if (jSONObjectA != null && (mapD2 = d(jSONObjectA)) != null) {
                        for (Map.Entry entry : mapD2.entrySet()) {
                            o.d("EntryData", "LiveAlertOptionsHelper", "appConfig[" + ((String) entry.getKey()) + "] = " + entry.getValue(), null, 8);
                        }
                    }
                    if (jSONObjectA2 != null && (mapD = d(jSONObjectA2)) != null) {
                        for (Map.Entry entry2 : mapD.entrySet()) {
                            o.d("EntryData", "LiveAlertOptionsHelper", "laOptions[" + ((String) entry2.getKey()) + "] = " + entry2.getValue(), null, 8);
                        }
                    }
                    Map mapD3 = d(jSONObject);
                    if (mapD3 != null) {
                        for (Map.Entry entry3 : mapD3.entrySet()) {
                            o.d("EntryData", "LiveAlertOptionsHelper", "options[" + ((String) entry3.getKey()) + "] = " + entry3.getValue(), null, 8);
                        }
                    }
                    Bundle bundle = sbn.getNotification().extras;
                    if (bundle != null) {
                        Set<String> setKeySet = bundle.keySet();
                        Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
                        for (String str : setKeySet) {
                            o.d("EntryData", "LiveAlertOptionsHelper", "extra[" + str + "] = " + bundle.get(str), null, 8);
                        }
                    }
                }
                Bundle bundle2 = sbn.getNotification().extras;
                String string = bundle2 != null ? bundle2.getString("dataSourcePkgName") : null;
                if (z && string != null && !StringsKt.isBlank(string)) {
                    try {
                        jSONObject.put("dataSourcePkgName", string);
                    } catch (JSONException e3) {
                        o.B("EntryData", "LiveAlertOptionsHelper", "overridePackageIfNeeded: failed to set package name: " + e3.getMessage(), 8);
                    }
                }
                return jSONObject;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.LinkedHashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.Result$Failure] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public static Map d(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        ?? linkedHashMap = new LinkedHashMap();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = jSONObject.opt(next);
                if (objOpt != null) {
                    linkedHashMap.put(next, objOpt);
                }
            }
        } catch (Throwable th) {
            linkedHashMap = kotlin.b.a(th);
        }
        Throwable thA = Result.a(linkedHashMap);
        if (thA != null) {
            o.B("EntryData", "LiveAlertOptionsHelper", "toMap: failed to convert JSONObject to Map: " + thA.getMessage(), 8);
        }
        boolean z = linkedHashMap instanceof Result.Failure;
        ?? r0 = linkedHashMap;
        if (z) {
            r0 = 0;
        }
        return (Map) r0;
    }
}
